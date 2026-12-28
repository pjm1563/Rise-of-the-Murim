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
    // One target may be struck once per cast, even where the fan overlaps.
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
    private double remaining;
    private boolean dead;
    Bolt(ServerPlayerEntity p,Gear.Spec spec){
        this(p,spec,0,null,spec.power(),new Volley());
    }
    Bolt(ServerPlayerEntity p,Gear.Spec spec,float yawOffset,Technique technique,float power,Volley volley){
        this.volley=volley;
        this.spec=spec;this.technique=technique;this.power=power;
        remaining=technique==null?48:technique.range;
        pos=last=p.getEyePos();
        velocity=p.getRotationVec(1).rotateY(yawOffset).multiply(technique!=null?technique.speed:spec.type()==4?1.35:.85);
        maxHits=technique!=null&&(technique.effect==Technique.Effect.PIERCE||technique.effect==Technique.Effect.ICE)?3:
            spec.type()==4||spec==Combat.PALM?1:Math.min(3,1+Wuxia.get(p).data.rank()/2);
    }
    @Override public boolean test(Entity e){
        if(!(e instanceof HostileEntity || e instanceof Actors.Friend f && f.dummy())||!e.isAlive())return false;
        for(int i=0;i<volley.size;i++)if(volley.targets[i]==e.getId())return false;
        return true;
    }
    boolean discard(){dead=true;return false;}
    boolean tick(ServerPlayerEntity owner,Wuxia.Session s){
        if(dead||age++>=MAX_AGE||!owner.isAlive())return discard();
        var world=owner.getServerWorld();double speed=velocity.length();
        Vec3d end=pos.add(remaining<speed?velocity.multiply(remaining/speed):velocity);
        remaining-=speed;
        if(!world.getChunkManager().isChunkLoaded(MathHelper.floor(end.x)>>4,MathHelper.floor(end.z)>>4))return discard();
        var wall=world.raycast(new RaycastContext(pos,end,RaycastContext.ShapeType.COLLIDER,RaycastContext.FluidHandling.NONE,owner));
        if(wall.getType()!=HitResult.Type.MISS)end=wall.getPos();
        Box bounds=new Box(pos,end).expand(.22);
        while(count<maxHits){
            var hit=ProjectileUtil.getEntityCollision(world,owner,pos,end,bounds,this,.18f);
            if(hit==null)break;
            LivingEntity target=(LivingEntity)hit.getEntity();volley.targets[volley.size++]=target.getId();count++;
            if(technique!=null)technique.strike(owner,target,spec,power);
            else if(Combat.hit(owner,target,spec,power)){
                if(spec.type()==4 && (spec==Arts.NEEDLE||owner.getRandom().nextFloat()<(s.data.sect==4?.55f:.35f)))
                    target.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON,s.data.sect==8?120:60,s.data.passive()==23?1:0));
            }
            if(count>=maxHits)return discard();
        }
        if(wall.getType()!=HitResult.Type.MISS||remaining<=0)return discard();
        pos=end;
        if(last.squaredDistanceTo(pos)>=1){
            MurimEffectType type=technique!=null?technique.fx:spec==Arts.NEEDLE?SKILL_RAIN:spec==Combat.PALM?SKILL_PALM:spec.cold()?SLASH_FROST:SLASH_NORMAL;
            float yaw=(float)Math.toDegrees(Math.atan2(-velocity.x,velocity.z));
            float pitch=(float)Math.toDegrees(Math.atan2(-velocity.y,velocity.horizontalLength()));
            MurimEffectManager.spawn(type,world,pos,yaw,pitch,spec.type()==4?.95:1.32);
            last=pos;
        }
        return true;
    }
}
