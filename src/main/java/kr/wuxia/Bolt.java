package kr.wuxia;

import kr.wuxia.effect.MurimEffectManager;
import kr.wuxia.effect.MurimEffectType;
import static kr.wuxia.effect.MurimEffectType.*;

import net.minecraft.entity.*;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.entity.effect.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.*;
import net.minecraft.world.RaycastContext;
import java.util.function.Predicate;

final class Bolt implements Predicate<Entity> {
    static final int MAX_ACTIVE_PER_OWNER=3, MAX_AGE=32;

    static final class Volley {
        final int[] targets=new int[3*MAX_ACTIVE_PER_OWNER];
        int size;
    }
    private final Volley volley;
    private int age,count;
    private final int maxHits;
    private final Vec3d velocity;
    private Vec3d pos,last;
    private final Gear.Spec spec;
    private final Technique technique;
    private final float power;
    private final ServerPlayerEntity caster;
    private double remaining;
    private boolean dead;
    private StarProjectile star;
    Vec3d position(){return pos;}
    Vec3d speed(){return velocity;}
    void launch(){
        if(technique==Technique.shuriken||technique==Technique.fan)star=StarProjectile.fire(caster,this);
    }
    boolean update(ServerPlayerEntity p,Wuxia.Session s){return star==null?tick(p,s):!dead&&!star.isRemoved();}

    Bolt(ServerPlayerEntity p,Gear.Spec spec){
        this(p,spec,0,null,spec.power(),new Volley());
    }
    Bolt(ServerPlayerEntity p,Gear.Spec spec,float yawOffset,Technique technique,float power,Volley volley){
        this.volley=volley;caster=p;
        this.spec=spec;this.technique=technique;this.power=power;
        remaining=technique==null?48:technique.range;
        pos=last=FocusPoint.hand(p,false);
        velocity=p.getRotationVec(1).rotateY(yawOffset).multiply(technique!=null?technique.speed:spec.type()==4?1.35:.85);
        maxHits=technique==Technique.dagger?2:technique!=null&&(technique.effect==Technique.Effect.PIERCE||technique.effect==Technique.Effect.ICE)?3:
            spec.type()==4||spec==Combat.PALM?1:Math.min(3,1+Wuxia.get(p).data.rank()/2);
    }
    @Override public boolean test(Entity e){
        if(technique==Technique.healing_talisman&&e instanceof ServerPlayerEntity ally&&e.isAlive()&&TalismanType.ally(caster,ally))return true;
        if(!(e instanceof HostileEntity || e instanceof Actors.Friend f && f.dummy())||!e.isAlive())return false;
        for(int i=0;i<volley.size;i++)if(volley.targets[i]==e.getId())return false;
        return true;
    }
    boolean discard(){dead=true;return false;}
    boolean tick(ServerPlayerEntity owner,Wuxia.Session s){
        if(dead||age++>=MAX_AGE||!owner.isAlive()||owner.isRemoved()||owner.isSpectator())return discard();
        var world=owner.getServerWorld();double speed=velocity.length();
        Vec3d end=pos.add(remaining<speed?velocity.multiply(remaining/speed):velocity);
        remaining-=speed;
        if(world.getChunkManager().getWorldChunk(MathHelper.floor(end.x)>>4,MathHelper.floor(end.z)>>4)==null)return discard();
        var wall=world.raycast(new RaycastContext(pos,end,RaycastContext.ShapeType.COLLIDER,RaycastContext.FluidHandling.NONE,owner));
        if(wall.getType()!=HitResult.Type.MISS)end=wall.getPos();
        Box bounds=new Box(pos,end).expand(.22);
        Practice.trace(owner,bounds);
        boolean seal=technique!=null&&technique.effect==Technique.Effect.SEAL;
        float yaw=(float)Math.toDegrees(Math.atan2(-velocity.x,velocity.z));
        float pitch=(float)Math.toDegrees(Math.atan2(-velocity.y,velocity.horizontalLength()));
        if(technique==Technique.dagger||technique==Technique.shuriken||technique==Technique.fan){
            var trail=technique==Technique.dagger?TRAIL_DAGGER:TRAIL_SHURIKEN;
            MurimEffectManager.spawn(trail,world,pos.lerp(end,.5),yaw,pitch,.85);
        }
        while(count<maxHits){
            var hit=ProjectileUtil.getEntityCollision(world,owner,pos,end,bounds,this,.18f);
            if(hit==null)break;
            LivingEntity target=(LivingEntity)hit.getEntity();volley.targets[volley.size++]=target.getId();count++;
            if(seal){
                TalismanType.attach(owner,technique,spec,power,TalismanType.Contact.body(owner,target));
                return discard();
            }
            if(technique!=null)technique.strike(owner,target,spec,power);
            else if(Combat.hit(owner,target,spec,power,spec==Arts.NEEDLE?"취우독침":spec==Combat.PALM?"혈염장":"검기",
                    spec==Arts.NEEDLE?SKILL_RAIN:spec==Combat.PALM?SKILL_PALM:SLASH_NORMAL)){
                if(spec.type()==4 && (spec==Arts.NEEDLE||owner.getRandom().nextFloat()<(s.data.sect==4?.55f:.35f)))
                    target.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON,s.data.sect==8?120:60,s.data.passive()==23?1:0,false,false,true));
            }
            if(count>=maxHits)return discard();
        }
        if(wall.getType()!=HitResult.Type.MISS||remaining<=0){
            if(seal){
                var hit=wall.getType()==HitResult.Type.MISS?new TalismanType.Contact(null,end,yaw+180,0):TalismanType.Contact.surface(wall,yaw);
                TalismanType.attach(owner,technique,spec,power,hit);
            }
            return discard();
        }
        pos=end;
        if(star==null&&last.squaredDistanceTo(pos)>=1){
            MurimEffectType type=seal?TALISMAN_FLIGHT:technique!=null?technique.fx:spec==Arts.NEEDLE?SKILL_RAIN:spec==Combat.PALM?SKILL_PALM:spec.cold()?SLASH_FROST:SLASH_NORMAL;
            if(seal||type==SKILL_BARRAGE||type==THROW_SHADOW||type==THROW_VIPER||type==THROW_SOUL||type==THROW_DAGGER||type==THROW_SHURIKEN){
                String prop=seal?technique.name():type==SKILL_BARRAGE||type==THROW_SOUL?"poison_needle":
                    type==THROW_SHURIKEN?"shuriken":type==THROW_SHADOW?"flying_dart":technique.name();
                MurimEffectManager.spawn(type,world,pos,yaw,pitch,.78,Gear.item(prop).getDefaultStack(),-1,seal||type==SKILL_BARRAGE?5:4);
            }else MurimEffectManager.spawn(type,world,pos,yaw,pitch,spec.type()==4?.95:1.32);
            last=pos;
        }
        return true;
    }
}
