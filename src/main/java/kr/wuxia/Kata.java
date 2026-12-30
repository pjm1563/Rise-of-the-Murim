package kr.wuxia;

import java.util.*;
import net.minecraft.entity.*;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.*;
import net.minecraft.util.math.Vec3d;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import kr.wuxia.effect.MurimEffectManager;
import static kr.wuxia.effect.MurimEffectType.*;
import static kr.wuxia.Wuxia.*;

final class Kata {
    private final Set<Integer> firstHits=new HashSet<>();
    private ItemStack weapon=ItemStack.EMPTY;
    private Grip grip;
    private int step;
    private long start=-100,ready,firstAt;
    private boolean active,paid;
    long evadeEnd;
    void cancel(){
        active=false;
        weapon=ItemStack.EMPTY;
        firstHits.clear();
        evadeEnd=0;
        start=-100;
    }
    static void register(){
        AttackEntityCallback.EVENT.register((p,w,hand,target,hit)->{
            if(hand!=Hand.MAIN_HAND||p.isSpectator()||Grip.of(p.getMainHandStack())==null||!valid(target))return ActionResult.PASS;
            if(p instanceof ServerPlayerEntity user){
                get(user).kata.begin(user);
                return ActionResult.FAIL;
            }
            return ActionResult.PASS;
        });
    }
    static boolean valid(Entity e){return e instanceof HostileEntity||e instanceof Actors.Friend f&&f.dummy();}
    void begin(ServerPlayerEntity p){
        var held=p.getMainHandStack();var kind=Grip.of(held);long now=clock(p);
        if(kind==null||p.isSpectator()||!p.isAlive()||p.isSleeping()||p.isUsingItem()||now<ready||now<evadeEnd||active)return;
        step=held==weapon&&now-start<=23?(step+1)%3:0;
        weapon=held;grip=kind;start=now;active=true;paid=false;firstHits.clear();
        int interval=Math.clamp(Math.round(13/Gear.tempo(held)),6,15);
        ready=now+Math.max(grip==Grip.DUAL||grip==Grip.WHIP?7:6,interval);
        if(Gear.form(held)==Wire.Motion.HEAVY)Wire.cue(p,Wire.Motion.HEAVY+step);
        else Wire.cue(p,60+grip.ordinal()*3+step);
        if(grip==Grip.FIST&&step==2){
            p.addVelocity(Vec3d.fromPolar(0,p.getYaw()).multiply(.49));p.velocityModified=true;
        }
    }
    void tick(ServerPlayerEntity p,long now){
        if(!active)return;
        long t=now-start;
        if(t>6||weapon!=p.getMainHandStack()||weapon.isEmpty()||p.isUsingItem()||!p.isAlive()||p.isSleeping()){
            active=false;return;
        }
        if(t!=4&&t!=6)return;
        boolean follow=t==6;
        active=!follow&&(grip==Grip.DUAL||grip==Grip.WHIP);
        var g=(Gear)weapon.getItem();
        FocusPoint.swing(p,g,grip==Grip.DUAL&&(step==1)!=follow||grip==Grip.FIST&&step==1,step,follow);
        double reach=grip.reach;
        if(Gear.form(weapon)==Wire.Motion.HEAVY)reach=3.8;
        var eye=p.getEyePos();var front=p.getRotationVec(1);
        var box=p.getBoundingBox().expand(reach);
        var targets=p.getWorld().getOtherEntities(p,box,e->e.isAlive()&&valid(e)&&!e.isSpectator());
        if(targets.size()>1)targets.sort(Comparator.comparingDouble(p::squaredDistanceTo));
        var spearTip=grip==Grip.SPEAR?eye.add(front.multiply(reach)):null;
        Practice.area(p,p.getPos(),reach,reach,grip.arc);
        float damage=(float)p.getAttributeValue(EntityAttributes.GENERIC_ATTACK_DAMAGE);
        int hits=0;
        for(Entity e:targets){
            var target=(LivingEntity)e;
            var delta=e.getBoundingBox().getCenter().subtract(eye);
            double width=e.getWidth()*.5;
            double forward=front.dotProduct(delta);
            if(e.getBoundingBox().squaredMagnitude(eye)>reach*reach||forward<-.05)continue;
            if(forward+width<grip.cosArc*delta.length())continue;
            if(spearTip!=null&&e.getBoundingBox().expand(.32).raycast(eye,spearTip).isEmpty())continue;
            if(!p.canSee(e))continue;
            float base=damage*(step==2?1.22f:1);
            if(grip==Grip.DAGGER&&target.getRotationVec(1).dotProduct(delta.normalize())>.55)base*=1.55f;
            if(grip==Grip.DUAL||grip==Grip.WHIP)base*=follow?.55f:.69f;
            boolean own=target.getAttacker()==p&&now-firstAt==2&&firstHits.contains(e.getId());
            int immunity=target.timeUntilRegen;
            if(own)target.timeUntilRegen=0;
            boolean dealt;
            try{dealt=Combat.hit(p,target,g.spec,base,"@"+g.key,g.technique.fx);}
            finally{if(own)target.timeUntilRegen=Math.max(immunity,target.timeUntilRegen);}
            if(!dealt)continue;
            if(!follow){firstAt=now;firstHits.add(e.getId());}
            if(grip==Grip.WHIP&&follow){
                target.addVelocity(delta.normalize().multiply(-.63).add(0,.16,0));target.velocityModified=true;
                if(target instanceof Staggered m)m.wuxia$stun(8);
            }
            if(grip==Grip.FIST&&step==2){target.addVelocity(0,.43,0);target.velocityModified=true;}
            if(++hits>=(grip==Grip.FIST||grip==Grip.DAGGER?1:6))break;
        }
        if(!follow&&grip==Grip.FAN&&step==2)g.technique.launch(p,g.spec,damage*.65f);
        if(hits>0){
            Wire.cue(p,92);
            if(!paid){Grip.spend(p,1,false);paid=true;}
        }
    }
    void evade(ServerPlayerEntity p){
        var s=get(p);var d=s.data;
        if(Grip.of(p.getMainHandStack())==null||p.hasVehicle()||!p.isOnGround()||p.isUsingItem()||
                !Combat.ready(p,s,d.moveEnd,12))return;
        long now=clock(p);active=false;evadeEnd=now+6;ready=now+9;d.moveEnd=now+32;d.energy(d.qi-12);s.dirty=true;
        var direction=Vec3d.fromPolar(0,p.getYaw()+(p.isSneaking()?180:0));
        p.addVelocity(direction.multiply(1.08).add(0,.13,0));p.velocityModified=true;
        MurimEffectManager.spawn(TRAIL_DASH,p.getWorld(),FocusPoint.abdomen(p),p.getYaw(),0,1.55);
        Wire.cue(p,91);s.sound.play(p,p.getPos(),ModSounds.DASH,1.25f);
    }
}
