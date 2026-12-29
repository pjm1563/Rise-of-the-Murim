package kr.wuxia.mixin;

import kr.wuxia.client.MotionTrack;
import kr.wuxia.client.JointRig;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value=PlayerEntityModel.class,priority=950)
abstract class PoseMixin implements JointRig.Owner {
    @Override public JointRig wuxia$segments(){return wuxia$rig;}
    @Shadow @Final private boolean thinArms;
    @Unique private JointRig wuxia$rig;
    @Inject(method="getBodyParts",at=@At("RETURN"),cancellable=true)
    private void wuxia$parts(CallbackInfoReturnable<Iterable<ModelPart>> ci){
        if(wuxia$rig!=null&&wuxia$rig.active)ci.setReturnValue(wuxia$rig.body(ci.getReturnValue()));
    }
    @Inject(method="setArmAngle",at=@At("TAIL"))
    private void wuxia$wrist(Arm arm,MatrixStack matrices,CallbackInfo ci){
        if(wuxia$rig!=null&&wuxia$rig.active)wuxia$rig.hold(arm,matrices);
    }
    @Inject(method="setAngles(Lnet/minecraft/entity/LivingEntity;FFFFF)V",at=@At("TAIL"))
    private void wuxia$pose(LivingEntity entity,float stride,float amount,float time,float headYaw,float headPitch,CallbackInfo ci){
        if(wuxia$rig!=null)wuxia$rig.active=false;
        if(!(entity instanceof AbstractClientPlayerEntity p)||p.isSleeping()||p.isFallFlying()||p.isSwimming())return;
        var m=(PlayerEntityModel<?>)(Object)this;
        var a=((MotionTrack.Owner)p).wuxia$track();
        if(a.drawingArms)return;
        int kind=a.sample(p,time-p.age,p.preferredHand==Hand.OFF_HAND?0:m.handSwingProgress);
        var layer=kr.wuxia.client.BattleLayer.get(p);
        if(layer!=null&&layer.isActive()&&kind!=kr.wuxia.Wire.Motion.HEAVY)kind=0;
        else if(time>0&&kr.wuxia.Grip.of(p.getMainHandStack())!=null){
            if(kind==0)kr.wuxia.client.BattleLayer.stance(m,p,stride,amount);
            a.gait(m,p,stride,amount,time,kind);
        }
        if(wuxia$rig==null)wuxia$rig=new JointRig(m,thinArms);
        if(wuxia$rig.pose(m,p,time-p.age,stride,amount,kind,a))return;
        if(kind==0){
            m.jacket.copyTransform(m.body);m.hat.copyTransform(m.head);
            m.rightSleeve.copyTransform(m.rightArm);m.leftSleeve.copyTransform(m.leftArm);
            m.rightPants.copyTransform(m.rightLeg);m.leftPants.copyTransform(m.leftLeg);
            return;
        }
        int sign=p.getMainArm()==Arm.RIGHT?1:-1;
        var arm=sign>0?m.rightArm:m.leftArm;var other=sign>0?m.leftArm:m.rightArm;
        arm.pitch=arm.pitch*(1-a.weight)+a.pitch-.24f*a.weight;
        arm.roll=arm.roll*(1-a.weight)+sign*a.roll;
        arm.yaw=arm.yaw*(1-a.weight)+sign*a.yaw;
        float socket=5*net.minecraft.util.math.MathHelper.sin(a.twist);
        arm.pivotZ+=socket-2*a.reach;
        other.pivotZ-=socket;
        if(p.getOffHandStack().isEmpty()){
            other.pitch=other.pitch*(1-a.weight)-a.off;
            other.yaw=-sign*a.off*.39f;other.roll=-sign*a.roll*.4f;
        }
        if(kr.wuxia.Gear.form(p.getMainHandStack())==kr.wuxia.Wire.Motion.HEAVY&&p.getOffHandStack().isEmpty()){
            arm.pivotX=-sign*5*net.minecraft.util.math.MathHelper.cos(a.twist);
            other.pivotX=-arm.pivotX;
            arm.pivotZ=socket-a.reach;
            other.pivotZ=-socket;
            var grip=new org.joml.Vector3f(-sign,10,1.55f).rotateX(arm.pitch).rotateY(arm.yaw).rotateZ(arm.roll);
            grip.add(arm.pivotX-other.pivotX,arm.pivotY-other.pivotY,arm.pivotZ-other.pivotZ);
            other.yaw=0;
            other.pitch=(float)Math.atan2(grip.z,grip.y);
            other.roll=-(float)Math.atan2(grip.x,Math.hypot(grip.y,grip.z));
            float adjust=net.minecraft.util.math.MathHelper.clamp(1-10.3f/Math.max(1,grip.length()),-.135f,.135f);
            other.pivotX+=grip.x*adjust;other.pivotY+=grip.y*adjust;other.pivotZ+=grip.z*adjust;
        }
        m.body.yaw+=sign*a.twist;m.body.pitch+=a.lean;
        if(!p.hasVehicle()){m.rightLeg.pitch+=a.step*sign;m.leftLeg.pitch-=a.step*sign;}
        m.jacket.copyTransform(m.body);
        m.rightSleeve.copyTransform(m.rightArm);m.leftSleeve.copyTransform(m.leftArm);
        m.rightPants.copyTransform(m.rightLeg);m.leftPants.copyTransform(m.leftLeg);
        wuxia$rig.follow(m,p,a);
    }
}
