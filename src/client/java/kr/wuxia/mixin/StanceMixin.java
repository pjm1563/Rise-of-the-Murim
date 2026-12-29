package kr.wuxia.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import kr.wuxia.Grip;
import kr.wuxia.client.MotionTrack;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntityRenderer.class)
abstract class StanceMixin {
    @ModifyExpressionValue(method="render(Lnet/minecraft/entity/LivingEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
        at=@At(value="INVOKE",target="Lnet/minecraft/util/math/MathHelper;lerpAngleDegrees(FFF)F",ordinal=0))
    private float wuxia$faceTarget(float body,LivingEntity entity,float yaw,float delta){
        if(!(entity instanceof AbstractClientPlayerEntity player)||Grip.of(player.getMainHandStack())==null||
                player.isUsingItem()||player.hasVehicle()||player.isSleeping()||player.isFallFlying()||
                player.isInSwimmingPose()||player.isClimbing()||player.isTouchingWater()||!player.isAlive())return body;
        var motion=((MotionTrack.Owner)player).wuxia$track();
        float head=MathHelper.lerpAngleDegrees(delta,player.prevHeadYaw,player.headYaw);
        float difference=MathHelper.wrapDegrees(head-body);
        float limit=10+Math.min(1,player.limbAnimator.getSpeed())*18;
        return body+(difference-MathHelper.clamp(difference,-limit,limit))*(1-motion.raise(player,delta));
    }
}
