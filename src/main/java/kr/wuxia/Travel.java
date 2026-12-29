package kr.wuxia;

import java.util.*;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ChunkTicketType;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import static kr.wuxia.Wuxia.*;

final class Travel {
    private static final ChunkTicketType<Integer> TICKET=ChunkTicketType.create("murim_travel",Integer::compare,1300);
    private static final Map<UUID,Travel> queue=new LinkedHashMap<>();
    private static Travel preview;
    private static long nextStart,tickStart,lastArrival=-1;
    private static int pressure;
    private final ServerPlayerEntity owner;
    private final ServerWorld from,to;
    private final BlockPos position;
    private final net.minecraft.util.math.Vec3d origin;
    private final ChunkPos chunk;
    private final long requested;
    private boolean loading;
    private int deferrals;
    private Travel(ServerPlayerEntity p,ServerWorld w,BlockPos pos){
        origin=p.getPos();owner=p;from=p.getServerWorld();to=w;position=pos;chunk=new ChunkPos(pos);requested=clock(p);
    }
    static void startTick(MinecraftServer server){
        tickStart=System.nanoTime();
        if(pressure>0)pressure--;
    }
    static void endTick(){tickStart=0;}
    static boolean busy(){return pressure>0||tickStart!=0&&System.nanoTime()-tickStart>32_000_000L;}
    private boolean ready(){
        var manager=to.getChunkManager();
        if(manager.getWorldChunk(chunk.x,chunk.z)==null)return false;
        for(int x=chunk.x-1;x<=chunk.x+1;x++)for(int z=chunk.z-1;z<=chunk.z+1;z++){
            if(x==chunk.x&&z==chunk.z)continue;
            if(manager.getWorldChunk(x,z)==null)return false;
        }
        return true;
    }
    static void prepare(ServerPlayerEntity p,Profile.Spot dest){
        if(dest==null||preview!=null||!queue.isEmpty()||busy())return;
        long now=clock(p);
        var state=get(p);
        if(now<nextStart||now<state.nextPreview||now<state.nextTravel)return;
        var pos=BlockPos.fromLong(dest.pos());
        for(var w:p.getServer().getWorlds())if(w.getRegistryKey().getValue().toString().equals(dest.dim())){
            if(!w.getWorldBorder().contains(pos))return;
            var t=new Travel(p,w,pos);
            if(t.ready())return;
            state.nextPreview=now+160;
            preview=t;t.load();
            return;
        }
    }
    private static void clearPreview(){
        if(preview==null)return;
        preview.release();
        preview=null;
    }
    static void forgetPreview(ServerPlayerEntity p){
        if(preview!=null&&preview.owner==p)clearPreview();
    }
    static void request(ServerPlayerEntity p,ServerWorld w,BlockPos pos){
        if(queue.containsKey(p.getUuid())){msg(p,"§e이미 이동을 준비 중입니다.");return;}
        var t=new Travel(p,w,pos);
        if(t.ready()&&queue.isEmpty()&&!busy()&&lastArrival!=t.requested){
            forgetPreview(p);t.arrive();return;
        }
        if(queue.size()>=16){msg(p,"§e이동이 혼잡합니다. 잠시 후 다시 시도하세요.");return;}
        if(preview!=null&&preview.owner==p&&preview.to==w&&preview.chunk.equals(t.chunk)){
            preview=null;t.loading=true;
        }else if(preview!=null)clearPreview();
        queue.put(p.getUuid(),t);
        p.sendMessage(net.minecraft.text.Text.literal("§b목적지를 준비합니다. 4블록 밖으로 움직이면 취소됩니다.")
            .append(Social.link("이동 취소","/tpcancel")));
    }
    private void arrive(){
        lastArrival=clock(owner);
        if(Social.arrive(owner,to,position))get(owner).nextTravel=requested+60;
    }
    static boolean pending(UUID id){return queue.containsKey(id);}
    static void cancel(UUID id){
        if(preview!=null&&id.equals(preview.owner.getUuid()))clearPreview();
        var t=queue.remove(id);
        if(t!=null)t.release();
    }
    private void load(){
        to.getChunkManager().addTicket(TICKET,chunk,1,owner.getId());
        loading=true;
        nextStart=clock(owner)+4;
    }
    private void release(){
        if(loading)to.getChunkManager().removeTicket(TICKET,chunk,1,owner.getId());
        loading=false;
    }
    private boolean valid(MinecraftServer server){
        var p=owner;
        return server.getPlayerManager().getPlayer(p.getUuid())==p&&p.isAlive()&&!p.isSpectator()&&!p.isRemoved()
            &&p.getWorld()==from&&to.getWorldBorder().contains(position)&&p.squaredDistanceTo(origin)<=16;
    }
    static void tick(MinecraftServer server){
        if(tickStart!=0&&System.nanoTime()-tickStart>40_000_000L)pressure=3;
        long now=server.getOverworld().getTime();
        if(preview!=null&&(!preview.valid(server)||now-preview.requested>=160))clearPreview();
        if(queue.isEmpty())return;
        int running=0;
        boolean arrived=lastArrival==now;
        var it=queue.values().iterator();
        while(it.hasNext()){
            Travel t=it.next();var p=t.owner;
            if(!t.valid(server)||now-t.requested>=1100){
                if(server.getPlayerManager().getPlayer(p.getUuid())==p)msg(p,"§7이동이 취소되었습니다.");
            }else if(!arrived&&t.ready()){
                if(busy()&&++t.deferrals<4){
                    if(t.loading)running++;
                    continue;
                }
                it.remove();
                try{t.arrive();}finally{t.release();}
                arrived=true;
                continue;
            }else{
                if(!t.loading&&running<2&&!arrived&&now>=nextStart&&(!busy()||running==0&&now-t.requested>=5))t.load();
                if(t.loading)running++;
                continue;
            }
            t.release();it.remove();
        }
    }
    static void reset(){queue.clear();preview=null;nextStart=tickStart=0;pressure=0;lastArrival=-1;}
}
