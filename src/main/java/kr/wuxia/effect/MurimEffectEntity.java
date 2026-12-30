package kr.wuxia.effect;

import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.world.World;

public final class MurimEffectEntity extends Entity {
    private static final TrackedData<Integer> TYPE=DataTracker.registerData(MurimEffectEntity.class,TrackedDataHandlerRegistry.INTEGER);
    private static final TrackedData<Float> SCALE=DataTracker.registerData(MurimEffectEntity.class,TrackedDataHandlerRegistry.FLOAT);

    private static final TrackedData<ItemStack> SEAL=DataTracker.registerData(MurimEffectEntity.class,TrackedDataHandlerRegistry.ITEM_STACK);
    private static final TrackedData<Integer> ANCHOR=DataTracker.registerData(MurimEffectEntity.class,TrackedDataHandlerRegistry.INTEGER);
    private static final TrackedData<Byte> STROKE=DataTracker.registerData(MurimEffectEntity.class,TrackedDataHandlerRegistry.BYTE);
    private static final TrackedData<Integer> LIFE=DataTracker.registerData(MurimEffectEntity.class,TrackedDataHandlerRegistry.INTEGER);

    public MurimEffectEntity(EntityType<? extends MurimEffectEntity> type,World world){
        super(type,world);
        noClip=true;
        setSilent(true);
        setNoGravity(true);
    }

    @Override protected void initDataTracker(DataTracker.Builder b){
        b.add(TYPE,0);
        b.add(SCALE,1f);
        b.add(SEAL,ItemStack.EMPTY);
        b.add(ANCHOR,-1);
        b.add(LIFE,0);
        b.add(STROKE,(byte)0);
    }
    void pin(ItemStack item,int anchor,int life){
        dataTracker.set(SEAL,item.copy());
        dataTracker.set(ANCHOR,anchor);
        dataTracker.set(LIFE,Math.clamp(life,1,80));
    }
    public int stroke(){return dataTracker.get(STROKE);}
    void stroke(int value){dataTracker.set(STROKE,(byte)value);}
    public ItemStack seal(){return dataTracker.get(SEAL);}
    private net.minecraft.entity.LivingEntity captive;
    int run;
    private int tightened;
    public net.minecraft.entity.LivingEntity captive(){return captive;}
    public int tightened(){return tightened;}
    void bind(net.minecraft.entity.LivingEntity target,Vec3d origin){
        captive=target;
        tightened=age;
        refreshPositionAndAngles(origin.x,origin.y,origin.z,0,0);
    }
    private int life(){
        if(captive!=null)return tightened+kr.wuxia.TalismanType.BIND_TICKS;
        int limit=dataTracker.get(LIFE);
        return limit>0?limit:kind().form.life;
    }
    void configure(MurimEffectType kind,float scale){
        dataTracker.set(TYPE,kind.ordinal());
        dataTracker.set(SCALE,scale);
    }
    public MurimEffectType kind(){return MurimEffectType.byId(dataTracker.get(TYPE));}
    public float scale(){return dataTracker.get(SCALE);}
    public float progress(float delta){return Math.clamp((age+delta)/life(),0f,1f);}
    @Override public void tick(){
        if(age>=life()){discard();return;}
        if(captive!=null){
            if(captive.isRemoved()||!captive.isAlive()||captive.isSpectator()||captive.getWorld()!=getWorld()
                ||squaredDistanceTo(captive)>100)discard();
            return;
        }
        int id=dataTracker.get(ANCHOR);
        if(id<0)return;
        var anchor=getWorld().getEntityById(id);
        if(anchor==null||!anchor.isAlive()||squaredDistanceTo(anchor)>100){discard();return;}
        double r=anchor.getWidth()*.5+.06;
        float yaw=getYaw()*((float)Math.PI/180f);
        var box=anchor.getBoundingBox();
        setPosition((box.minX+box.maxX)*.5-net.minecraft.util.math.MathHelper.sin(yaw)*r,
            (box.minY+box.maxY)*.5,(box.minZ+box.maxZ)*.5+net.minecraft.util.math.MathHelper.cos(yaw)*r);
    }
    @Override public boolean isAttackable(){return false;}
    @Override public boolean isPushable(){return false;}
    @Override public boolean isCollidable(){return false;}
    @Override public boolean canHit(){return false;}
    @Override public boolean shouldRender(double distance){return distance<32*32;}
    @Override protected void writeCustomDataToNbt(NbtCompound nbt){}
    @Override protected void readCustomDataFromNbt(NbtCompound nbt){}
}
