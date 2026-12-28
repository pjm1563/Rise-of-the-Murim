package kr.wuxia.mixin;

import kr.wuxia.client.MotionTrack;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import static kr.wuxia.Wire.Motion.*;

@Mixin(HeldItemRenderer.class)
abstract class HandMixin {
    @ModifyVariable(method="renderFirstPersonItem",at=@At("HEAD"),argsOnly=true,ordinal=3)
    private float wuxia$steady(float equip,AbstractClientPlayerEntity p,float delta,float pitch,Hand hand,
                               float swing,ItemStack stack,float original,MatrixStack matrices,VertexConsumerProvider vertices,int light){
        if(hand!=Hand.MAIN_HAND||stack.getItem()!=p.getMainHandStack().getItem()||kr.wuxia.Gear.form(stack)==0)return equip;
        return equip*.15f;
    }
    @ModifyVariable(method="renderFirstPersonItem",at=@At("HEAD"),argsOnly=true)
    private ItemStack wuxia$prop(ItemStack stack,AbstractClientPlayerEntity p,float delta,float pitch,Hand hand,
                                  float swing,ItemStack original,float equip,MatrixStack matrices,VertexConsumerProvider vertices,int light){
        if(hand!=Hand.MAIN_HAND || p.isUsingItem())return stack;
        return ((MotionTrack.Owner)p).wuxia$track().display(p.age,stack);
    }
    @Inject(method="renderFirstPersonItem",at=@At(value="INVOKE",ordinal=1,
        target="Lnet/minecraft/client/render/item/HeldItemRenderer;renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/render/model/json/ModelTransformationMode;ZLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V"))
    private void wuxia$hand(AbstractClientPlayerEntity p,float delta,float pitch,Hand hand,float swing,ItemStack stack,
                            float equip,MatrixStack matrices,VertexConsumerProvider vertices,int light,CallbackInfo ci){
        if(hand!=Hand.MAIN_HAND)return;
        var a=((MotionTrack.Owner)p).wuxia$track();
        int kind=a.sample(p,delta,swing);
        if(kind==0 || (kind!=READ && kind!=DRINK && stack.getItem()!=p.getMainHandStack().getItem()))return;
        int side=p.getMainArm()==Arm.RIGHT?1:-1;
        boolean blocking=kind==MotionTrack.GUARD||kind==PARRY;
        float x=blocking?-.37f*a.weight:-.21f*a.yaw;
        float y=blocking?.23f*a.weight:(kind==DRINK||kind==READ?.32f*a.weight:-.1f*a.pitch);
        matrices.translate(side*x,y,-a.reach*.65f);
        float rx=(kind==DRINK?.62f:-.43f)*a.pitch,ry=-side*.55f*a.yaw,rz=side*(blocking?.94f*a.weight:.73f*a.roll);
        matrices.peek().getPositionMatrix().rotateXYZ(rx,ry,rz);
        matrices.peek().getNormalMatrix().rotateXYZ(rx,ry,rz);
    }
}
