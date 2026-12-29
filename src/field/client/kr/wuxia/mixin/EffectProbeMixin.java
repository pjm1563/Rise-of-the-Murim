package kr.wuxia.mixin;

import kr.wuxia.client.Film;
import kr.wuxia.effect.MurimEffectEntity;
import kr.wuxia.effect.MurimEffectRenderer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value=MurimEffectRenderer.class,remap=false)
abstract class EffectProbeMixin {
    @Inject(method="render(Lkr/wuxia/effect/MurimEffectEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",at=@At("RETURN"))
    private void drawn(MurimEffectEntity e,float yaw,float delta,MatrixStack m,VertexConsumerProvider out,int light,CallbackInfo ci){
        Film.effect(e.kind().name());
        if(e.captive()!=null&&e.age>=9)Film.effect("BOUND_"+e.kind().name());
    }
}
