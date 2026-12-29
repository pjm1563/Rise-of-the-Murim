package kr.wuxia;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Arm;
import net.minecraft.util.math.*;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.RaycastContext;
import kr.wuxia.effect.*;
import static kr.wuxia.effect.MurimEffectType.*;

public final class FocusPoint {
    public static Vec3d abdomen(PlayerEntity p){return p.getPos().add(0,p.getHeight()*.55,0);}
    static Vec3d hand(PlayerEntity p,boolean other){
        int sign=(p.getMainArm()==Arm.RIGHT?1:-1)*(other?-1:1);
        Vec3d side=Vec3d.fromPolar(0,p.bodyYaw+90);
        Vec3d down=Vec3d.fromPolar(p.getPitch()+90,p.getYaw());
        return clear(p,p.getEyePos().add(side.multiply(.24*sign)).add(down.multiply(.23)).add(p.getRotationVec(1).multiply(.26)));
    }
    static Vec3d clear(PlayerEntity p,Vec3d end){
        var clip=p.getWorld().raycast(new RaycastContext(p.getEyePos(),end,RaycastContext.ShapeType.COLLIDER,RaycastContext.FluidHandling.NONE,p));
        return clip.getType()==HitResult.Type.MISS?end:clip.getPos().lerp(p.getEyePos(),.045);
    }
    static Vec3d tip(PlayerEntity p,Grip kind,boolean left){
        double range=switch(kind){
            case FIST->1.36;case SPEAR->3.75;case WHIP->4.5;case TALISMAN,STAR->.64;
            case DAGGER->1.35;case DUAL->1.62;default->1.93;
        };
        return clear(p,hand(p,left).add(p.getRotationVec(1).multiply(range-.26)));
    }
    static void swing(PlayerEntity p,Gear g,boolean left,int step,boolean follow){
        var k=Grip.of(p.getMainHandStack());if(k==null)return;
        var w=p.getWorld();Vec3d a=hand(p,left),b=tip(p,k,left);
        float y=p.getYaw(),r=p.getPitch();
        if(k==Grip.WHIP){
            var side=Vec3d.fromPolar(0,y+90);
            for(int i=1;i<9;i++){
                double u=i/9d;
                var q=a.lerp(b,u).add(side.multiply(.48*Math.sin(u*Math.PI*2))).add(0,.26*Math.sin(u*Math.PI),0);
                MurimEffectManager.spawn(TRAIL_DAGGER,w,clear(p,q),y+(float)(34*Math.cos(u*Math.PI*2)),r,.62);
            }
            Wuxia.get((net.minecraft.server.network.ServerPlayerEntity)p).sound.play(p,b,ModSounds.HIT,1.65f);
        }else if(k==Grip.FAN){
            for(int i:new int[]{-1,1})MurimEffectManager.spawn(SLASH_SILK,w,clear(p,a.add(b.subtract(a).rotateY(.46f*i))),y-26*i,r,1.32);
        }
        int direction=(p.getMainArm()==Arm.RIGHT?1:-1)*(step==1?-1:1)*(follow?-1:1);
        int stroke=switch(k){
            case SWORD,SABER,DUAL,DAGGER,FAN,WHIP->1+step;
            case FIST->4+step;
            case SPEAR->7+step;
            default->0;
        };
        MurimEffectManager.swing(k==Grip.TALISMAN?TALISMAN_FLIGHT:g.technique.fx,w,b,y,r,
            k==Grip.FIST?1.25:k==Grip.TALISMAN?.8:k==Grip.DAGGER?1.16:k==Grip.DUAL?1.43:1.65,direction*stroke);
    }
    static void aura(PlayerEntity p,MurimEffectType fx){
        MurimEffectManager.spawn(fx,p.getWorld(),abdomen(p),p.getYaw(),0,1.45);
        MurimEffectManager.spawn(ELIXIR_RECOVERY,p.getWorld(),p.getPos(),p.getYaw(),0,1.95);
    }
}
