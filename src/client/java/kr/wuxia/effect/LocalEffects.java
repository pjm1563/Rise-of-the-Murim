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
                add(w,mark.entity(w));
            }
        });
        ClientPlayNetworking.registerGlobalReceiver(kr.wuxia.Wire.Bonds.ID,(v,c)->{
            var w=c.client().world;
            if(w==null||!w.getRegistryKey().getValue().equals(v.dimension()))return;
            var type=v.formation()?MurimEffectType.TALISMAN_FORMATION:MurimEffectType.TALISMAN_BIND;
            for(int id:v.targets()){
                if(!(w.getEntityById(id) instanceof net.minecraft.entity.LivingEntity target)||!target.isAlive()
                    ||target.squaredDistanceTo(v.origin())>100)continue;
                MurimEffectEntity chain=null;
                for(var e:live)if(!e.isRemoved()&&e.captive()==target&&e.kind()==type){chain=e;break;}
                if(chain==null){
                    chain=new MurimEffectEntity(MurimEffectManager.ENTITY,w);
                    chain.configure(type,v.formation()?4.5f:2.5f);
                    chain.bind(target,v.origin());
                    add(w,chain);
                }else chain.bind(target,v.origin());
            }
        });
        ClientTickEvents.END_WORLD_TICK.register(LocalEffects::expire);
        ClientPlayConnectionEvents.DISCONNECT.register((h,c)->live.clear());
    }
    private static void add(ClientWorld w,MurimEffectEntity e){
        while(live.size()>=LIMIT)live.removeFirst().discard();
        do{
            if(nextId>=-500_000_000)nextId=-1_000_000_000;
            e.setId(nextId++);
        }while(w.getEntityById(e.getId())!=null);
        w.addEntity(e);
        live.addLast(e);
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
