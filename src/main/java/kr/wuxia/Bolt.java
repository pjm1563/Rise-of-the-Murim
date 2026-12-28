package kr.wuxia;

import net.minecraft.entity.*;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.entity.effect.*;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.*;
import net.minecraft.world.RaycastContext;
import java.util.function.Predicate;

final class Bolt implements Predicate<Entity> {
    static final int MAX_ACTIVE_PER_OWNER=3, MAX_AGE=32;
    private final int[] hits=new int[3];
    private int age,count;
    private final int maxHits;
    private final Vec3d velocity;
    private Vec3d pos,last;
    private final Gear.Spec spec;
    private boolean dead;
    Bolt(ServerPlayerEntity p,Gear.Spec spec){
        this(p,spec,0);
    }
    Bolt(ServerPlayerEntity p,Gear.Spec spec,float yawOffset){
        this.spec=spec; pos=last=p.getEyePos();velocity=p.getRotationVec(1).rotateY(yawOffset).multiply(spec.type()==4?1.35:.85);
        maxHits=spec.type()==4||spec==Combat.PALM?1:Math.min(3,1+Wuxia.get(p).data.rank()/2);
    }
    @Override public boolean test(Entity e){
        if(!(e instanceof HostileEntity || e instanceof Actors.Friend f && f.dummy())||!e.isAlive())return false;
        for(int i=0;i<count;i++)if(hits[i]==e.getId())return false;
        return true;
    }
    boolean discard(){dead=true;return false;}
    boolean tick(ServerPlayerEntity owner,Wuxia.Session s){
        if(dead||age++>=MAX_AGE||!owner.isAlive())return discard();
        var world=owner.getServerWorld();Vec3d end=pos.add(velocity);
        if(!world.getChunkManager().isChunkLoaded(MathHelper.floor(end.x)>>4,MathHelper.floor(end.z)>>4))return discard();
        var wall=world.raycast(new RaycastContext(pos,end,RaycastContext.ShapeType.COLLIDER,RaycastContext.FluidHandling.NONE,owner));
        if(wall.getType()!=HitResult.Type.MISS)end=wall.getPos();
        Box bounds=new Box(pos,end).expand(.22);
        while(count<maxHits){
            var hit=ProjectileUtil.getEntityCollision(world,owner,pos,end,bounds,this,.18f);
            if(hit==null)break;
            LivingEntity target=(LivingEntity)hit.getEntity();hits[count++]=target.getId();
            if(Combat.hit(owner,target,spec,spec.power())){
                if(spec.type()==4 && (spec==Arts.NEEDLE||owner.getRandom().nextFloat()<(s.data.sect==4?.55f:.35f)))
                    target.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON,60,0));
            }
            if(count>=maxHits)return discard();
        }
        if(wall.getType()!=HitResult.Type.MISS)return discard();
        pos=end;
        if(last.squaredDistanceTo(pos)>=1){
            SoundHelper.burst(world,pos,spec==Arts.NEEDLE?ParticleTypes.HAPPY_VILLAGER:spec==Combat.PALM?ParticleTypes.FLAME:spec.cold()?ParticleTypes.SNOWFLAKE:spec.type()==4?ParticleTypes.ENCHANTED_HIT:ParticleTypes.END_ROD,2);
            last=pos;
        }
        return true;
    }
}
