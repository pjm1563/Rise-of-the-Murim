package kr.wuxia;

import java.util.Locale;
import kr.wuxia.effect.*;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.*;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.*;
import net.minecraft.world.RaycastContext;
import static kr.wuxia.Wuxia.*;
import static kr.wuxia.effect.MurimEffectType.*;

public enum TalismanType {
    FIRE(TALISMAN_FIRE,3.5,3,1,9,12,42),
    ICE(TALISMAN_ICE,3,4,1,7,12,50),
    LIGHTNING(TALISMAN_THUNDER,3,16,1,13,15,60),
    BINDING(TALISMAN_BIND,2.5,4,4,3,14,68),
    DETONATION(TALISMAN_DETONATE,4,15,3,5,18,78),
    HEALING(TALISMAN_HEAL,4,4,1,8,16,90);

    final MurimEffectType fx;
    final double radius;
    final int delay,pulses,power,cost,cooldown;
    TalismanType(MurimEffectType fx,double radius,int delay,int pulses,int power,int cost,int cooldown){
        this.fx=fx;this.radius=radius;this.delay=delay;this.pulses=pulses;
        this.power=power;this.cost=cost;this.cooldown=cooldown;
    }
    static TalismanType byKey(String key){
        return valueOf(key.substring(0,key.length()-"_talisman".length()).toUpperCase(Locale.ROOT));
    }
    Gear.Spec spec(){return new Gear.Spec(5,3,1.6,.08,1.5,0,0,0,cost,cooldown,power,false,false);}
    static boolean enemy(LivingEntity e){return e instanceof HostileEntity||e instanceof Actors.Friend f&&f.dummy();}
    static boolean ally(ServerPlayerEntity owner,LivingEntity e){
        return e==owner||e instanceof ServerPlayerEntity p&&!p.isSpectator()&&Social.allies(owner,p);
    }
    static void attach(ServerPlayerEntity p,Technique move,Gear.Spec spec,float value,LivingEntity target,Vec3d pos){
        var cast=new Cast(move,spec,value,target,pos,p.getYaw());
        get(p).seal=cast;
        cast.mark(p);
    }
    static final class Cast {
        private final TalismanType type;
        private final Technique move;
        private final Gear.Spec spec;
        private final float value,yaw;
        private final LivingEntity target;
        private Vec3d center;
        private int timer,remaining;
        Cast(Technique move,Gear.Spec spec,float value,LivingEntity target,Vec3d pos,float yaw){
            this.move=move;this.spec=spec;this.value=value;this.target=target;this.yaw=yaw;
            type=byKey(move.name());center=pos;timer=type.delay;remaining=type.pulses;
        }
        void mark(ServerPlayerEntity p){
            MurimEffectManager.spawn(TALISMAN_ATTACH,p.getWorld(),center,yaw,0,1.15);
        }
        boolean tick(ServerPlayerEntity p){
            var w=p.getServerWorld();
            if(!p.isAlive()||p.isSpectator())return false;
            if(target!=null&&target.isAlive()&&!target.isRemoved()&&target.getWorld()==w){
                var next=target.getBoundingBox().getCenter();
                if(next.squaredDistanceTo(center)>64)return false;
                center=next;
            }
            if(!w.getChunkManager().isChunkLoaded(MathHelper.floor(center.x)>>4,MathHelper.floor(center.z)>>4))return false;
            if(--timer>0){
                if(timer%7==0)mark(p);
                return true;
            }
            double r=type.radius;
            Vec3d base=target==null?center:center.add(0,-target.getHeight()*.5,0);
            MurimEffectManager.spawn(type.fx,w,base,yaw,0,r*2);
            if(type==LIGHTNING)MurimEffectManager.spawn(TALISMAN_THUNDER_BOLT,w,center.add(0,1.6,0),yaw,90,2.4);
            if(type==DETONATION)MurimEffectManager.spawn(SLASH_CRITICAL,w,center,yaw,0,2.15);
            Practice.area(p,center,r,r,180);
            int hits=0;
            if(type==HEALING&&eligible(p,p)) {heal(p,p);hits++;}
            for(var e:w.getEntitiesByClass(LivingEntity.class,new Box(center,center).expand(r),e->e!=p&&e.isAlive())){
                if(!eligible(p,e))continue;
                if(type==HEALING){
                    if(!ally(p,e))continue;
                    heal(p,e);
                }else{
                    if(!enemy(e)||!Combat.hit(p,e,spec,value,"@"+move.name(),type.fx))continue;
                    switch(type){
                        case FIRE->e.setOnFireFor(4);
                        case ICE->{e.setFrozenTicks(Math.max(120,e.getFrozenTicks()));slow(e,60,8);}
                        case LIGHTNING->{slow(e,32,5);weak(e,80);}
                        case BINDING->{slow(e,36,8);weak(e,50);}
                        default->{}
                    }
                }
                if(++hits>=12)break;
            }
            if(hits==0)Practice.report(p,"@"+move.name(),type.fx,target!=null?target:p,0,type==HEALING);
            get(p).sound.play(p,center,type==HEALING?ModSounds.JADE:ModSounds.HIT,.85f);
            timer=12;
            return --remaining>0;
        }
        boolean eligible(ServerPlayerEntity p,LivingEntity e){
            if(!e.isAlive()||e.getWorld()!=p.getWorld())return false;
            Vec3d point=e.getBoundingBox().getCenter();
            if(point.squaredDistanceTo(center)>type.radius*type.radius)return false;
            return p.getWorld().raycast(new RaycastContext(center,point,RaycastContext.ShapeType.COLLIDER,
                RaycastContext.FluidHandling.NONE,p)).getType()==HitResult.Type.MISS;
        }
        void heal(ServerPlayerEntity p,LivingEntity e){
            float before=e.getHealth();
            e.heal(value);
            e.addStatusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION,160,0,false,false,true));
            Practice.report(p,"@"+move.name(),type.fx,e,e.getHealth()-before,true);
        }
        void weak(LivingEntity e,int ticks){
            e.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS,ticks,1,false,false,true));
        }
        void slow(LivingEntity e,int ticks,int level){
            e.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS,ticks,level,false,false,true));
        }
    }
}
