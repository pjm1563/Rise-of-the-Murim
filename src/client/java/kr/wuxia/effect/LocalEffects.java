package kr.wuxia.effect;

import java.util.ArrayDeque;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.world.ClientWorld;

public final class LocalEffects {
    private static final int LIMIT=384;
    private static final ArrayDeque<MurimEffectEntity> live=new ArrayDeque<>();
    private static int nextId=-1_000_000_000;
    private LocalEffects(){}
    public static void register(){
        ClientPlayNetworking.registerGlobalReceiver(EffectBatch.ID,(v,c)->{
            var w=c.client().world;
            if(w==null||!w.getRegistryKey().getValue().equals(v.dimension()))return;
            for(var mark:v.marks()){
                if(!w.getChunkManager().isChunkLoaded(((int)Math.floor(mark.pos().x))>>4,((int)Math.floor(mark.pos().z))>>4))continue;
                while(live.size()>=LIMIT)live.removeFirst().discard();
                var e=mark.entity(w);
                do{
                    if(nextId>=-500_000_000)nextId=-1_000_000_000;
                    e.setId(nextId++);
                }while(w.getEntityById(e.getId())!=null);
                w.addEntity(e);
                live.addLast(e);
            }
        });
        ClientTickEvents.END_WORLD_TICK.register(LocalEffects::expire);
        ClientPlayConnectionEvents.DISCONNECT.register((h,c)->live.clear());
    }
    private static void expire(ClientWorld world){
        live.removeIf(e->{
            if(e.getWorld()!=world||e.isRemoved())return true;
            if(!world.getChunkManager().isChunkLoaded(e.getChunkPos().x,e.getChunkPos().z)){
                e.discard();return true;
            }
            return false;
        });
    }
}
