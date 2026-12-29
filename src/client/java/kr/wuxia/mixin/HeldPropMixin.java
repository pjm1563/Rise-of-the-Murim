package kr.wuxia.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import kr.wuxia.client.MotionTrack;
import net.minecraft.client.render.entity.feature.HeldItemFeatureRenderer;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(HeldItemFeatureRenderer.class)
abstract class HeldPropMixin {
    @ModifyExpressionValue(method="render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/entity/LivingEntity;FFFFFF)V",
        at=@At(value="INVOKE",target="Lnet/minecraft/entity/LivingEntity;getOffHandStack()Lnet/minecraft/item/ItemStack;"))
    private ItemStack wuxia$pair(ItemStack actual,@Local(argsOnly=true) LivingEntity e){
        var grip=kr.wuxia.Grip.of(e.getMainHandStack());
        return actual.isEmpty()&&grip!=null&&grip.paired()&&e instanceof MotionTrack.Owner?e.getMainHandStack():actual;
    }
    @ModifyExpressionValue(method="render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/entity/LivingEntity;FFFFFF)V",
        at=@At(value="INVOKE",target="Lnet/minecraft/entity/LivingEntity;getMainHandStack()Lnet/minecraft/item/ItemStack;"))
    private ItemStack wuxia$display(ItemStack stack,@Local(argsOnly=true) LivingEntity e){
        return !e.isUsingItem() && e instanceof MotionTrack.Owner o ? o.wuxia$track().display(e.age,stack):stack;
    }
}
