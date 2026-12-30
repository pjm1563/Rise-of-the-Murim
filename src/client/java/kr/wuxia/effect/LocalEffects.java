package kr.wuxia.effect;

import java.util.ArrayDeque;
import java.util.IdentityHashMap;
import net.minecraft.entity.LivingEntity;
import kr.wuxia.Grip;
import kr.wuxia.Wire;
import kr.wuxia.Actors;
import net.minecraft.text.Text;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.world.ClientWorld;

public final class LocalEffects {
    private static final int LIMIT=384;
    private static final ArrayDeque<MurimEffectEntity> live=new ArrayDeque<>();
    private static final IdentityHashMap<LivingEntity,MurimEffectEntity> bound=new IdentityHashMap<>(),formations=new IdentityHashMap<>();
    private static void unlink(MurimEffectEntity e){
        var target=e.captive();
        if(target!=null)(e.kind()==MurimEffectType.TALISMAN_FORMATION?formations:bound).remove(target,e);
    }
    private static int nextId=-1_000_000_000;
    private static final ArrayDeque<MurimEffectEntity> samples=new ArrayDeque<>();
    private static int trial,actor,frames,peak,cues;
    private static Grip pose;
    private static long started;
    private static ClientWorld scene;
    public static int population(){return live.size()+samples.size();}
    public static Grip pose(int id){return trial!=0&&actor==id?pose:null;}
    public static Grip action(int id,int action){
        if(trial==0||actor!=id)return null;
        cues++;
        return pose=Grip.ALL[(action-60)/3];
    }
    private static void reset(){
        for(var e:samples){unlink(e);if(!e.isRemoved())e.discard();}
        samples.clear();scene=null;pose=null;trial=actor=frames=peak=cues=0;
    }
    private LocalEffects(){}
    public static void register(){
        WorldRenderEvents.END.register(ctx->{if(trial!=0)frames++;});
        ClientPlayNetworking.registerGlobalReceiver(Wire.Trial.ID,(v,c)->{
            if(v.id()>0){
                reset();
                trial=v.id();actor=v.actor();started=System.nanoTime();scene=c.client().world;
            }else if(trial!=0&&-v.id()==trial){
                double seconds=Math.max(.001,(System.nanoTime()-started)/1e9);
                String report=String.format(java.util.Locale.ROOT,"시험 %d · %.2f초 · %.1f FPS · 로컬 효과 최대 %d · 모션 %d",
                    trial,seconds,frames/seconds,peak,cues);
                reset();
                System.out.println("BENCH_CLIENT "+report);
                if(c.client().player!=null)c.client().player.sendMessage(Text.literal(report),false);
            }
        });
        ClientPlayNetworking.registerGlobalReceiver(EffectBatch.ID,(v,c)->{
            var w=c.client().world;
            if(w==null||!w.getRegistryKey().getValue().equals(v.dimension()))return;
            if(v.run()!=0&&v.run()!=trial)return;
            for(var mark:v.marks()){
                if(!w.getChunkManager().isChunkLoaded(((int)Math.floor(mark.pos().x))>>4,((int)Math.floor(mark.pos().z))>>4))continue;
                var e=mark.entity(w);e.run=v.run();add(w,e);
            }
        });
        ClientPlayNetworking.registerGlobalReceiver(kr.wuxia.Wire.Bonds.ID,(v,c)->{
            var w=c.client().world;
            if(w==null||!w.getRegistryKey().getValue().equals(v.dimension()))return;
            var type=v.formation()?MurimEffectType.TALISMAN_FORMATION:MurimEffectType.TALISMAN_BIND;
            for(int id:v.targets()){
                if(!(w.getEntityById(id) instanceof net.minecraft.entity.LivingEntity target)||!target.isAlive()
                    ||target.squaredDistanceTo(v.origin())>100)continue;
                var index=v.formation()?formations:bound;
                boolean testing=target.getType()==Actors.TARGET;
                if(testing&&trial==0)continue;
                var chain=index.get(target);
                if(chain==null||chain.isRemoved()){
                    chain=new MurimEffectEntity(MurimEffectManager.ENTITY,w);
                    chain.configure(type,v.formation()?4.5f:2.5f);
                    if(testing)chain.run=trial;
                    chain.bind(target,v.origin());
                    add(w,chain);index.put(target,chain);
                }else chain.bind(target,v.origin());
            }
        });
        ClientTickEvents.END_WORLD_TICK.register(LocalEffects::expire);
        ClientPlayConnectionEvents.DISCONNECT.register((h,c)->{reset();live.clear();bound.clear();formations.clear();});
    }
    private static void add(ClientWorld w,MurimEffectEntity e){
        var queue=e.run==0?live:samples;
        int limit=e.run==0?LIMIT:256;
        while(queue.size()>=limit){
            var expired=queue.removeFirst();unlink(expired);expired.discard();
        }
        do{
            if(nextId>=-500_000_000)nextId=-1_000_000_000;
            e.setId(nextId++);
        }while(w.getEntityById(e.getId())!=null);
        w.addEntity(e);
        queue.addLast(e);
        if(e.run!=0)peak=Math.max(peak,queue.size());
    }
    private static void expire(ClientWorld world){
        if(trial!=0&&(world!=scene||System.nanoTime()-started>30_000_000_000L))reset();
        expire(live,world);
        if(!samples.isEmpty())expire(samples,world);
    }
    private static void expire(ArrayDeque<MurimEffectEntity> queue,ClientWorld world){
        queue.removeIf(e->{
            if(!e.isRemoved()&&e.getWorld()==world&&world.getChunkManager().isChunkLoaded(e.getChunkPos().x,e.getChunkPos().z))return false;
            unlink(e);
            if(!e.isRemoved())e.discard();
            return true;
        });
    }
}
