package kr.wuxia;

import java.util.Locale;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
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
    HEALING(TALISMAN_HEAL,4,4,1,8,16,90),
    FORMATION(TALISMAN_FORMATION,4.5,6,3,4,17,80),
    THUNDERSTRIKE(TALISMAN_STRIKE,3.5,10,2,8,18,80);

    public static final int BIND_TICKS=36;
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
    private static double reachLimit(ServerPlayerEntity p){
        double reach=p.getBlockInteractionRange()+.01;
        return reach*reach;
    }
    static boolean enemy(LivingEntity e){return e instanceof HostileEntity||e instanceof Actors.Friend f&&f.dummy();}
    static boolean ally(ServerPlayerEntity owner,LivingEntity e){
        return e==owner||e instanceof ServerPlayerEntity p&&!p.isSpectator()&&Social.allies(owner,p);
    }
    record Contact(LivingEntity target,Vec3d center,float yaw,float pitch){
        static Contact body(ServerPlayerEntity p,LivingEntity target){
            var center=target.getBoundingBox().getCenter();
            var toward=p.getPos().subtract(center);
            return new Contact(target,center,(float)Math.toDegrees(Math.atan2(-toward.x,toward.z)),0);
        }
        static Contact surface(BlockHitResult hit,float yaw){
            var face=hit.getSide();
            boolean horizontal=face.getAxis().isHorizontal();
            return new Contact(null,hit.getPos().add(Vec3d.of(face.getVector()).multiply(.06)),
                horizontal?face.asRotation():yaw,horizontal?0:-90*face.getOffsetY());
        }
    }
    static Gear held(PlayerEntity p,Hand hand){
        if(hand!=Hand.MAIN_HAND||p.isSpectator()||p.isSneaking()||!p.isAlive()||p.isUsingItem()||p.isSleeping())return null;
        return p.getMainHandStack().getItem() instanceof Gear g&&g.technique!=null&&g.technique.effect==Technique.Effect.SEAL?g:null;
    }
    static ActionResult onBlock(PlayerEntity player,Hand hand,BlockHitResult hit){
        var g=held(player,hand);
        if(g==null)return ActionResult.PASS;
        if(player instanceof ServerPlayerEntity p){
            var eyes=p.getEyePos();var end=hit.getPos();
            if(!Double.isFinite(end.lengthSquared())||eyes.squaredDistanceTo(end)>reachLimit(p))return ActionResult.FAIL;
            var ray=p.getWorld().raycast(new RaycastContext(eyes,end.add(end.subtract(eyes).normalize().multiply(.03)),
                RaycastContext.ShapeType.COLLIDER,RaycastContext.FluidHandling.NONE,p));
            if(ray.getType()!=HitResult.Type.BLOCK||!ray.getBlockPos().equals(hit.getBlockPos())||ray.getSide()!=hit.getSide()||
                    ray.getPos().squaredDistanceTo(end)>.01)return ActionResult.FAIL;
            Combat.cast(p,g.spec,Contact.surface(ray,p.getYaw()));
        }
        return ActionResult.SUCCESS;
    }
    static ActionResult onBody(PlayerEntity player,Hand hand,LivingEntity target){
        var g=held(player,hand);
        if(g==null||!target.isAlive()||(!enemy(target)&&!(g.technique==Technique.healing_talisman&&target instanceof PlayerEntity)))return ActionResult.PASS;
        if(player instanceof ServerPlayerEntity p){
            double reach=p.getEntityInteractionRange();
            var box=target.getBoundingBox();
            var eye=p.getEyePos();
            var closest=new Vec3d(Math.clamp(eye.x,box.minX,box.maxX),Math.clamp(eye.y,box.minY,box.maxY),Math.clamp(eye.z,box.minZ,box.maxZ));
            if(target==p||target.getWorld()!=p.getWorld()||closest.squaredDistanceTo(eye)>reach*reach||
                !p.canSee(target)||target instanceof PlayerEntity&&!ally(p,target))return ActionResult.FAIL;
            Combat.cast(p,g.spec,Contact.body(p,target));
        }
        return ActionResult.SUCCESS;
    }
    static void register(){
        UseBlockCallback.EVENT.register((player,level,hand,hit)->onBlock(player,hand,hit));
        UseEntityCallback.EVENT.register((player,level,hand,target,hit)->
            target instanceof LivingEntity e?onBody(player,hand,e):ActionResult.PASS);
    }
    static void attach(ServerPlayerEntity p,Technique move,Gear.Spec spec,float value,Contact hit){
        var cast=new Cast(move,spec,value,hit.target,hit.center,p.getYaw());
        get(p).seal=cast;
        var item=Gear.item(move.name()).getDefaultStack();
        var mark=hit.center;
        if(hit.target!=null)mark=mark.add(Vec3d.fromPolar(0,hit.yaw).multiply(hit.target.getWidth()*.5+.06));
        get(p).sound.play(p,mark,ModSounds.SEAL,1);
        MurimEffectManager.spawn(TALISMAN_ATTACH,p.getWorld(),mark,hit.yaw,hit.pitch,1.15,
            item,hit.target==null?-1:hit.target.getId(),Math.max(TALISMAN_ATTACH.form.life,cast.type.delay+(cast.type.pulses-1)*12+2));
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
        boolean tick(ServerPlayerEntity p){
            var w=p.getServerWorld();
            if(!p.isAlive()||p.isSpectator())return false;
            if(target!=null){
                if(target.isRemoved()||!target.isAlive()||target.getWorld()!=w||target.isSpectator())return false;
                var next=target.getBoundingBox().getCenter();
                if(next.squaredDistanceTo(center)>64)return false;
                center=next;
            }
            if(w.getChunkManager().getWorldChunk(MathHelper.floor(center.x)>>4,MathHelper.floor(center.z)>>4)==null)return false;
            if(--timer>0)return true;
            double r=type.radius;
            Vec3d base=target==null?center:center.add(0,-target.getHeight()*.5,0);
            MurimEffectManager.spawn(type.fx,w,base,yaw,0,r*2);
            if(type==LIGHTNING||type==THUNDERSTRIKE)MurimEffectManager.spawn(TALISMAN_THUNDER_BOLT,w,center.add(0,1.6,0),yaw,90,2.4);
            if(type==DETONATION)MurimEffectManager.spawn(SLASH_CRITICAL,w,center,yaw,0,2.15);
            Practice.area(p,center,r,r,180);
            int hits=0;
            var bound=type==BINDING||type==FORMATION?new java.util.ArrayList<Integer>(4):null;
            if(type==HEALING&&eligible(p,p)) {heal(p,p);hits++;}
            for(var e:w.getEntitiesByClass(LivingEntity.class,new Box(center,center).expand(r),e->e!=p&&e.isAlive()&&(type==HEALING?ally(p,e):enemy(e)))){
                if(!eligible(p,e))continue;
                if(type==HEALING){
                    heal(p,e);
                }else{
                    if(!Combat.hit(p,e,spec,value,"@"+move.name(),type.fx))continue;
                    switch(type){
                        case FIRE->e.setOnFireFor(4);
                        case ICE->{e.setFrozenTicks(Math.max(120,e.getFrozenTicks()));slow(e,60,8);}
                        case LIGHTNING,THUNDERSTRIKE->{slow(e,32,5);weak(e,80);}
                        case BINDING,FORMATION->{
                            slow(e,BIND_TICKS,8);weak(e,50);
                            if(e.isAlive()&&e.hasStatusEffect(StatusEffects.SLOWNESS))bound.add(e.getId());
                        }
                        default->{}
                    }
                }
                if(++hits>=12)break;
            }
            if(bound!=null&&!bound.isEmpty()){
                var packet=new Wire.Bonds(w.getRegistryKey().getValue(),base,type==FORMATION,bound);
                for(var viewer:net.fabricmc.fabric.api.networking.v1.PlayerLookup.around(w,base,32))Wire.send(viewer,packet);
            }
            if(hits==0)Practice.report(p,"@"+move.name(),type.fx,target!=null?target:p,0,type==HEALING);
            get(p).sound.play(p,center,ModSounds.art(type.fx),1+(type.pulses-remaining)*.07f);
            if(type==ICE)MurimEffectManager.spawn(SKILL_FROST_LOTUS,w,base,yaw,0,r);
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
