package kr.wuxia.mixin;

import kr.wuxia.client.BattleLayer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
abstract class ImpactMixin {
    @Inject(method="tiltViewWhenHurt",at=@At("HEAD"))
    private void wuxia$impact(MatrixStack m,float delta,CallbackInfo ci){
        float v=BattleLayer.shake;
        if(v>.035f)m.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(v*(float)Math.cos(8*v+delta)*1.24f));
    }
}
