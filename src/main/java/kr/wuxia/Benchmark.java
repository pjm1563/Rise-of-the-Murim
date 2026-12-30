package kr.wuxia;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.*;
import java.util.concurrent.atomic.LongAdder;
import kr.wuxia.effect.*;
import static kr.wuxia.effect.MurimEffectType.*;
import net.fabricmc.fabric.api.event.lifecycle.v1.*;
import net.minecraft.entity.*;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import static net.minecraft.server.command.CommandManager.*;

final class Benchmark {
    private static final Logger LOG=LoggerFactory.getLogger("wuxia_rpg/benchmark");
    private static final long SECOND=1_000_000_000L;
    private static final Technique[] ARTS={Technique.blossoms,Technique.scythe,Technique.vajra_gauntlet,Technique.barrage,Technique.array,
        Technique.storm_spear,Technique.glacier_dragon_sword,Technique.war_fan,Technique.chain_whip,Technique.twin_swords,Technique.fog,Technique.chime};
    private static final MurimEffectType[] AREA={TALISMAN_BIND,SKILL_FOG,TALISMAN_THUNDER,SKILL_NORTH,SKILL_CHIME,TALISMAN_HEAL};
    private static volatile Benchmark active;
    private static int sequence;
    private static long followTime,followHeap;
    private static UUID followPlayer;
    private final ServerPlayerEntity owner;
    private final ServerWorld world;
    private final Vec3d origin;
    private final int intensity,id;
    private final List<Actors.Friend> targets=new ArrayList<>();
    private final ArrayList<Entity> transientEntities=new ArrayList<>();
    private final List<ServerPlayerEntity> viewers=new ArrayList<>();
    private final LongAdder bytes=new LongAdder(),packets=new LongAdder();
    private final List<java.lang.management.GarbageCollectorMXBean> collectors=java.lang.management.ManagementFactory.getGarbageCollectorMXBeans();
    private long gcCount,gcMs;
    private void readGc(int sign){
        for(var collector:collectors){
            gcCount+=sign*Math.max(0,collector.getCollectionCount());
            gcMs+=sign*Math.max(0,collector.getCollectionTime());
        }
    }
    private long start,sampleAt,totalNs,maxNs,heapStart,heapMax,tests,hits,created,encodes;
    private int ticks,sampleTicks,activeFx,peakFx,peakShots;
    private double minTps=20;

    static LiteralArgumentBuilder<ServerCommandSource> command(){
        return literal("benchmark").requires(s->s.hasPermissionLevel(2))
            .then(literal("full").then(argument("intensity",IntegerArgumentType.integer(1,3))
                .executes(c->begin(c.getSource().getPlayerOrThrow(),IntegerArgumentType.getInteger(c,"intensity")))))
            .then(literal("clean").executes(c->clean(c.getSource())));
    }
    private Benchmark(ServerPlayerEntity p,int level){
        owner=p;world=p.getServerWorld();origin=p.getPos();intensity=level;
        id=sequence=sequence==Integer.MAX_VALUE?1:sequence+1;
    }
    static void register(){
        ServerTickEvents.START_SERVER_TICK.register(Benchmark::startTick);
        ServerTickEvents.END_SERVER_TICK.register(Benchmark::endTick);
        ServerLifecycleEvents.SERVER_STOPPING.register(server->{
            if(active!=null)active.finish("서버 종료");
            followPlayer=null;
        });
    }
    static boolean running(){return active!=null;}
    static void traffic(int size){
        Benchmark b=active;
        if(b!=null){b.bytes.add(size);b.packets.increment();}
    }
    private static long heap(){
        var r=Runtime.getRuntime();
        return r.totalMemory()-r.freeMemory();
    }
    private static double mib(long value){return value/1048576d;}
    private static int begin(ServerPlayerEntity p,int level){
        if(active!=null){Wuxia.msg(p,"§e이미 부하 시험이 진행 중입니다.");return 0;}
        if(!p.isAlive()||p.isSpectator()){Wuxia.msg(p,"§e살아 있는 플레이어로 실행하세요.");return 0;}
        var b=new Benchmark(p,level);
        for(int x=-1;x<=1;x++)for(int z=-1;z<=1;z++){
            var q=p.getBlockPos().add(x*8,0,z*8);
            if(!b.world.getWorldBorder().contains(q)||b.world.getChunkManager().getWorldChunk(q.getX()>>4,q.getZ()>>4)==null){
                Wuxia.msg(p,"§e주변 청크가 준비된 장소에서 실행하세요.");return 0;
            }
        }
        followPlayer=null;
        active=b;
        b.readGc(-1);
        b.heapStart=b.heapMax=heap();
        b.tell("강도 "+level+" · 목인 "+(6<<(level-1))+"기 · 10초 · 중단 /murim benchmark clean");
        return 1;
    }
    private static int clean(ServerCommandSource source){
        if(active==null){
            source.sendFeedback(()->Text.literal("시험 객체 0 · 사용 힙 "+Math.round(mib(heap()))+" MiB"),false);
            return 1;
        }
        active.finish("수동 정리");
        source.sendFeedback(()->Text.literal("시험 중단 및 전용 객체 정리 완료"),false);
        return 1;
    }
    private void tell(String text){
        LOG.info("[{}] {}",id,text);
        if(!owner.isRemoved())owner.sendMessage(Text.literal("§6[무림 시험 "+id+"] §f"+text));
    }
    private boolean valid(){
        return !owner.isRemoved()&&owner.isAlive()&&!owner.isSpectator()&&owner.getWorld()==world&&owner.squaredDistanceTo(origin)<=16*16;
    }
    private static long tickAt;
    private static void startTick(MinecraftServer server){
        Benchmark b=active;
        if(b==null)return;
        tickAt=System.nanoTime();
        if(!b.valid()){b.finish("이탈");return;}
        try{
            if(b.start==0){
                b.start=b.sampleAt=tickAt;
                b.setup();
            }
            b.exercise();
        }catch(RuntimeException ex){
            LOG.error("Benchmark failed",ex);b.finish("오류");
        }
    }
    private static void endTick(MinecraftServer server){
        Benchmark b=active;
        if(b!=null&&b.start!=0){
            b.count();
            long now=System.nanoTime(),ns=now-tickAt;
            b.totalNs+=ns;b.maxNs=Math.max(b.maxNs,ns);b.ticks++;b.sampleTicks++;
            b.heapMax=Math.max(b.heapMax,heap());
            if(now-b.sampleAt>=SECOND){
                double tps=Math.min(20,b.sampleTicks*1e9/(now-b.sampleAt));
                b.minTps=Math.min(b.minTps,tps);
                b.owner.sendMessage(Text.literal(String.format(Locale.ROOT,
                    "§6부하 %d/10초 §f%.1f TPS · %.2f ms · 힙 %+.1f MiB · 효과 %d",
                    Math.min(10,(now-b.start)/SECOND),tps,ns/1e6,mib(heap()-b.heapStart),b.activeFx)),true);
                b.sampleTicks=0;b.sampleAt=now;
            }
            if(now-b.start>=10*SECOND)b.finish("완료");
        }
        if(followPlayer!=null&&System.nanoTime()>=followTime){
            long used=heap();
            String line=String.format(Locale.ROOT,"정리 2초 후 힙 %.1f MiB · 정리 직후 대비 %+.1f MiB",mib(used),mib(used-followHeap));
            LOG.info(line);
            var p=server.getPlayerManager().getPlayer(followPlayer);
            if(p!=null)p.sendMessage(Text.literal(line));
            followPlayer=null;
        }
    }
    private void setup(){
        for(var p:world.getPlayers())if(p.squaredDistanceTo(origin)<=32*32){
            viewers.add(p);Wire.send(p,new Wire.Trial(id,owner.getId()));
        }
        int count=6<<(intensity-1);
        for(int i=0;i<count;i++){
            double a=Math.PI*2*i/count,r=3+i%3;
            var dummy=Actors.TARGET.create(world);
            if(dummy==null)throw new IllegalStateException("dummy");
            dummy.refreshPositionAndAngles(origin.x+Math.sin(a)*r,origin.y,origin.z+Math.cos(a)*r,180-(float)Math.toDegrees(a),0);
            dummy.setNoGravity(true);dummy.noClip=true;dummy.setSilent(true);
            if(!world.spawnEntity(dummy))throw new IllegalStateException("spawn");
            targets.add(dummy);
        }
    }
    private void spawn(Entity e){
        if(world.spawnEntity(e)){transientEntities.add(e);created++;}
    }
    private void broadcast(net.minecraft.network.packet.CustomPayload packet){
        for(var p:viewers)if(!p.isRemoved()&&p.getWorld()==world&&p.squaredDistanceTo(origin)<=32*32)Wire.send(p,packet);
    }
    private void exercise(){
        int n=targets.size();
        int every=10-intensity*2;
        if(ticks%every==0)broadcast(new Wire.Motion(owner.getId(),60+ticks/every%30,0));
        var marks=new ArrayList<EffectBatch.Mark>(n);
        for(int i=0;i<n;i++){
            var target=targets.get(i);
            if(target.isRemoved())continue;
            var pos=target.getPos();
            float yaw=(ticks*7+i*31)%360;
            var fx=ARTS[(i+ticks)%ARTS.length].fx;
            int beat=(ticks+i)%3+1;
            marks.add(new EffectBatch.Mark(fx,pos.add(0,.91,0),yaw,0,.94f,i%2==0?beat:-beat));
            if((ticks+i)%6==0){
                var area=AREA[(i+ticks/6)%AREA.length];
                spawn(new EffectBatch.Mark(area,pos,yaw,0,2.25f,0).entity(world));
            }
            if((ticks+i)%5==0)spawn(StarProjectile.sample(world,origin.add(0,1,0),pos.subtract(origin).multiply(.1)));
        }
        if(!marks.isEmpty())broadcast(new EffectBatch(world.getRegistryKey().getValue(),marks,id));
        if(ticks%12==0){
            for(int offset=0;offset<n;offset+=12){
                var ids=new ArrayList<Integer>();
                for(int i=offset;i<Math.min(offset+12,n);i++)ids.add(targets.get(i).getId());
                broadcast(new Wire.Bonds(world.getRegistryKey().getValue(),origin,false,ids));
            }
        }
        for(int i=0;i<intensity;i++){
            var art=ARTS[(ticks+i)%ARTS.length];
            var pos=targets.get((ticks+i)%n).getPos();
            double reach=Math.min(6,art.range);
            var forward=pos.subtract(origin).normalize();
            var end=origin.add(forward.multiply(reach));
            for(var target:world.getEntitiesByClass(Actors.Friend.class,new Box(origin,origin).expand(reach),e->e.getType()==Actors.TARGET)){
                tests++;
                if(target.squaredDistanceTo(origin)>reach*reach)continue;
                if(art.shots>0){
                    if(target.getBoundingBox().expand(.25).raycast(origin,end).isEmpty())continue;
                }else if(!art.inArc(target.getPos().subtract(origin),forward))continue;
                hits++;
                target.setHealth(target.getHealth()<=2?target.getMaxHealth():target.getHealth()-1);
            }
        }
        if(ticks%10==0){
            var reg=world.getRegistryManager();
            for(int i=0;i<intensity;i++){
                var nbt=Wuxia.get(owner).data.writeNbt(new NbtCompound(),reg);
                Profile.read(nbt,reg);
                encodes++;
            }
        }
    }
    private void count(){
        transientEntities.removeIf(Entity::isRemoved);
        activeFx=0;
        for(var e:transientEntities)if(e instanceof MurimEffectEntity)activeFx++;
        peakFx=Math.max(peakFx,activeFx);
        peakShots=Math.max(peakShots,transientEntities.size()-activeFx);
    }
    private void finish(String reason){
        if(active!=this)return;
        active=null;
        long now=System.nanoTime();
        long elapsed=Math.max(1,now-start);
        readGc(1);
        long used=heap();
        int removed=0;
        for(var e:transientEntities)if(!e.isRemoved()){e.discard();removed++;}
        for(var e:targets)if(!e.isRemoved()){e.discard();removed++;}
        int remaining=0;
        for(var e:transientEntities)if(!e.isRemoved())remaining++;
        for(var e:targets)if(!e.isRemoved())remaining++;
        transientEntities.clear();targets.clear();
        for(var p:viewers)if(!p.isRemoved())Wire.send(p,new Wire.Trial(-id,owner.getId()));
        viewers.clear();
        if(ticks>0){
            if(sampleTicks>0&&(now-sampleAt>=SECOND/2||sampleTicks==ticks))minTps=Math.min(minTps,sampleTicks*1e9/Math.max(1,now-sampleAt));
            tell(String.format(Locale.ROOT,"%s · 강도 %d · %.2f초 %d틱 · TPS 최저 %.2f 평균 %.2f · MSPT 평균 %.2f 최대 %.2f",
                reason,intensity,elapsed/1e9,ticks,minTps,Math.min(20,ticks*1e9/elapsed),totalNs/1e6/ticks,maxNs/1e6));
            tell(String.format(Locale.ROOT,"힙 증감 %+.1f MiB · 최고 %.1f MiB · 서버 효과 종료 시 %d 최대 %d · 투사체 최대 %d",
                mib(used-heapStart),mib(heapMax),activeFx,peakFx,peakShots));
            tell("모드 통신 "+packets.sum()+"건 "+bytes.sum()+" B · 판정 "+hits+"/"+tests+" · NBT 왕복 "+encodes+" · 생성 "+created+" · GC "+gcCount+"회 "+gcMs+" ms");
        }
        followTime=System.nanoTime()+2*SECOND;followHeap=heap();followPlayer=owner.getUuid();
        tell("BENCH_CLEAN "+reason+" · 제거 "+removed+" · 잔여 "+remaining+" · 힙 "+Math.round(mib(followHeap))+" MiB");
    }
}
