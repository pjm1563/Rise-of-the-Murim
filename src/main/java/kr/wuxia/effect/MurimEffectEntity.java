package kr.wuxia.effect;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.world.World;

public final class MurimEffectEntity extends Entity {
    private static final TrackedData<Integer> TYPE=DataTracker.registerData(MurimEffectEntity.class,TrackedDataHandlerRegistry.INTEGER);
    private static final TrackedData<Float> SCALE=DataTracker.registerData(MurimEffectEntity.class,TrackedDataHandlerRegistry.FLOAT);

    public MurimEffectEntity(EntityType<? extends MurimEffectEntity> type,World world){
        super(type,world);
        noClip=true;
        setSilent(true);
        setNoGravity(true);
    }

    @Override protected void initDataTracker(DataTracker.Builder b){
        b.add(TYPE,0);
        b.add(SCALE,1f);
    }
    void configure(MurimEffectType kind,float scale){
        dataTracker.set(TYPE,kind.ordinal());
        dataTracker.set(SCALE,scale);
    }
    public MurimEffectType kind(){return MurimEffectType.byId(dataTracker.get(TYPE));}
    public float scale(){return dataTracker.get(SCALE);}
    public float progress(float delta){return Math.clamp((age+delta)/kind().form.life,0f,1f);}
    @Override public void tick(){
        if(age>=kind().form.life)discard();
    }
    @Override public boolean isAttackable(){return false;}
    @Override public boolean isPushable(){return false;}
    @Override public boolean isCollidable(){return false;}
    @Override public boolean canHit(){return false;}
    @Override public boolean shouldRender(double distance){return distance<96*96;}
    @Override protected void writeCustomDataToNbt(NbtCompound nbt){}
    @Override protected void readCustomDataFromNbt(NbtCompound nbt){}
}
