package kr.wuxia.mixin;

import kr.wuxia.client.Film;
import kr.wuxia.client.JointRig;
import kr.wuxia.client.MotionTrack;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value=JointRig.class,remap=false)
abstract class JointProbeMixin {
    @Inject(method="pose",at=@At("RETURN"))
    private void check(PlayerEntityModel<?> model,AbstractClientPlayerEntity player,float delta,float stride,float amount,
                       int kind,MotionTrack motion,CallbackInfoReturnable<Boolean> ci){
        if(ci.getReturnValueZ())Film.joints((JointRig)(Object)this,model,player,motion.bladeTime(player,delta));
    }
}
