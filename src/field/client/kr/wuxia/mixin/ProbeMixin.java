package kr.wuxia.mixin;

import kr.wuxia.client.MotionTrack;
import kr.wuxia.client.Film;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;

@Mixin(value=MotionTrack.class,remap=false)
abstract class ProbeMixin {
    @Inject(method="start",at=@At("TAIL"))
    private void received(int kind,int tick,int raw,CallbackInfo ci){
        Film.observe(kind,false);
    }
    @Inject(method="sample",at=@At("RETURN"))
    private void sampled(AbstractClientPlayerEntity player,float delta,float swing,CallbackInfoReturnable<Integer> ci){
        if(ci.getReturnValueI()!=0&&player.getGameProfile().getName().equals("Swordsman"))
            Film.observe(ci.getReturnValueI(),true);
        Film.body(player,ci.getReturnValueI());
    }
}
