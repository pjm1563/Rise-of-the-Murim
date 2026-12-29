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
    private static final ChunkTicketType<Integer> TICKET=ChunkTicketType.create("murim_travel",Integer::compare,1200);
    private static final Map<UUID,Travel> queue=new LinkedHashMap<>();
    private static final ChunkTicketType<Integer> PREVIEW=ChunkTicketType.create("murim_home",Integer::compare,160);
    private static Travel preview;
    private static long nextPreview;
    private final ServerPlayerEntity owner;
    private final ServerWorld from,to;
    private final BlockPos position;
    private final net.minecraft.util.math.Vec3d origin;
    private final ChunkPos chunk;
    private final long deadline;
    private boolean loading;
    private Travel(ServerPlayerEntity p,ServerWorld w,BlockPos pos){
        origin=p.getPos();owner=p;from=p.getServerWorld();to=w;position=pos;chunk=new ChunkPos(pos);deadline=clock(p)+1100;
    }
    private boolean ready(){
        var manager=to.getChunkManager();
        if(!manager.isChunkLoaded(chunk.x,chunk.z))return false;
        for(int x=chunk.x-1;x<=chunk.x+1;x++)for(int z=chunk.z-1;z<=chunk.z+1;z++)
            if(manager.getWorldChunk(x,z)==null)return false;
        return true;
    }
    static void prepare(ServerPlayerEntity p,Profile.Spot dest){
        if(dest==null||preview!=null||!queue.isEmpty()||clock(p)<nextPreview||clock(p)<get(p).nextTravel)return;
        var pos=BlockPos.fromLong(dest.pos());
        for(var w:p.getServer().getWorlds())if(w.getRegistryKey().getValue().toString().equals(dest.dim())){
            if(!w.getWorldBorder().contains(pos))return;
            var t=new Travel(p,w,pos);
            if(t.ready())return;
            nextPreview=clock(p)+160;
            preview=t;
            w.getChunkManager().addTicket(PREVIEW,t.chunk,1,p.getId());
            return;
        }
    }
    private static void clearPreview(){
        if(preview==null)return;
        preview.to.getChunkManager().removeTicket(PREVIEW,preview.chunk,1,preview.owner.getId());
        preview=null;
    }
    static void request(ServerPlayerEntity p,ServerWorld w,BlockPos pos){
        if(queue.containsKey(p.getUuid())){msg(p,"§e이미 이동을 준비 중입니다.");return;}
        var t=new Travel(p,w,pos);
        if(t.ready()){Social.arrive(p,w,pos);if(preview!=null&&preview.owner==p)clearPreview();return;}
        if(queue.size()>=16){msg(p,"§e이동이 혼잡합니다. 잠시 후 다시 시도하세요.");return;}
        if(queue.size()<2)t.load();
        queue.put(p.getUuid(),t);
        if(queue.size()>=2||preview!=null&&preview.owner==p)clearPreview();
        p.sendMessage(net.minecraft.text.Text.literal("§b목적지를 준비합니다. 4블록 밖으로 움직이면 취소됩니다.")
            .append(Social.link("이동 취소","/tpcancel")));
    }
    static void cancel(UUID id){
        if(preview!=null&&id.equals(preview.owner.getUuid()))clearPreview();
        var t=queue.remove(id);
        if(t!=null)t.release();
    }
    private void load(){
        to.getChunkManager().addTicket(TICKET,chunk,1,owner.getId());
        loading=true;
    }
    private void release(){
        if(loading)to.getChunkManager().removeTicket(TICKET,chunk,1,owner.getId());
    }
    static void tick(MinecraftServer server){
        if(preview!=null){
            var p=preview.owner;
            if(server.getPlayerManager().getPlayer(p.getUuid())!=p||!p.isAlive()||p.getWorld()!=preview.from||clock(p)>=nextPreview)clearPreview();
        }
        if(queue.isEmpty())return;
        int running=0;
        var it=queue.values().iterator();
        while(it.hasNext()){
            Travel t=it.next();var p=t.owner;
            boolean connected=server.getPlayerManager().getPlayer(p.getUuid())==p;
            if(!connected||!p.isAlive()||p.getWorld()!=t.from||clock(p)>=t.deadline||
                    !t.to.getWorldBorder().contains(t.position)||p.squaredDistanceTo(t.origin)>16){
                if(connected)msg(p,"§7이동이 취소되었습니다.");
            }else if(t.ready()){
                Social.arrive(p,t.to,t.position);
            }else{
                if(running++<2&&!t.loading)t.load();
                continue;
            }
            t.release();it.remove();
        }
    }
    static void reset(){queue.clear();preview=null;nextPreview=0;}
}
