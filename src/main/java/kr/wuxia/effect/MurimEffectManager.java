package kr.wuxia.effect;

import kr.wuxia.Wuxia;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public final class MurimEffectManager {
    private MurimEffectManager(){}
    public static final EntityType<MurimEffectEntity> ENTITY=EntityType.Builder
        .<MurimEffectEntity>create(MurimEffectEntity::new,SpawnGroup.MISC)
        .dimensions(.01f,.01f).disableSaving().disableSummon()
        .maxTrackingRange(2).trackingTickInterval(20).build();

    public static void register(){
        Registry.register(Registries.ENTITY_TYPE,Wuxia.id("murim_effect"),ENTITY);
    }
    public static boolean spawn(MurimEffectType type,World level,Vec3d pos,float yaw,float pitch,double scale){
        return spawn(type,level,pos,yaw,pitch,scale,ItemStack.EMPTY,-1,0);
    }
    public static boolean spawn(MurimEffectType type,World level,Vec3d pos,float yaw,float pitch,double scale,ItemStack item,int anchor,int life){
        return create(type,level,pos,yaw,pitch,scale,item,anchor,life,0);
    }
    public static boolean swing(MurimEffectType type,World level,Vec3d pos,float yaw,float pitch,double scale,int stroke){
        return create(type,level,pos,yaw,pitch,scale,ItemStack.EMPTY,-1,0,stroke);
    }
    private static boolean create(MurimEffectType type,World level,Vec3d pos,float yaw,float pitch,double scale,ItemStack item,int anchor,int life,int stroke){
        if(!(level instanceof ServerWorld world)||type==null||pos==null||!Double.isFinite(pos.lengthSquared())
            ||!Float.isFinite(yaw)||!Float.isFinite(pitch)||!Double.isFinite(scale)||scale<=0)return false;
        var mark=new EffectBatch.Mark(type,pos,yaw,pitch,Math.clamp((float)scale,.025f,24f),stroke);
        if(item.isEmpty()&&anchor<0&&life==0&&(type==MurimEffectType.SLASH_QUAKE
            ||type==MurimEffectType.SKILL_FROST_LOTUS||type==MurimEffectType.ELIXIR_MERIDIANS||switch(type.form){
            case STREAK,SPARK,HIT,SHARD,STAR,NEEDLE,ARC,SWEEP->true;
            default->stroke!=0;
        })&&EffectBatch.queue(world,mark))return true;
        var entity=mark.entity(world);
        if(!item.isEmpty())entity.pin(item,anchor,life);
        return world.spawnEntity(entity);
    }
}
