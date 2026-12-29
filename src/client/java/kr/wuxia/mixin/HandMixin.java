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
    @Inject(method="renderFirstPersonItem",at=@At("HEAD"),cancellable=true)
    private void wuxia$heavy(AbstractClientPlayerEntity p,float delta,float pitch,Hand hand,float swing,ItemStack stack,
                             float equip,MatrixStack m,VertexConsumerProvider out,int light,CallbackInfo ci){
        if(hand!=Hand.MAIN_HAND||kr.wuxia.Gear.form(stack)!=HEAVY||!p.getMainHandStack().isOf(stack.getItem())||
            !p.getOffHandStack().isEmpty()||p.isInvisible())return;
        var track=((MotionTrack.Owner)p).wuxia$track();
        int kind=track.sample(p,delta,swing);
        if(kind==0||kind==READ||kind==DRINK)return;
        var client=net.minecraft.client.MinecraftClient.getInstance();
        if(!(client.getEntityRenderDispatcher().getRenderer(p) instanceof net.minecraft.client.render.entity.PlayerEntityRenderer renderer))return;
        int sign=p.getMainArm()==Arm.RIGHT?1:-1;
        boolean guard=kind==MotionTrack.GUARD||kind==PARRY;
        float yaw=sign*track.twist;
        float lift=-(track.pitch+1.02f);
        var hilt=new org.joml.Vector3f(sign*.105f+.47f*yaw+track.sway,-.19f+lift*.13f+track.bob,-.91f-track.reach*.24f);
        var rotation=new org.joml.Quaternionf().rotateY(-yaw).rotateZ(guard?sign*1.31f:-sign*.33f-yaw*1.57f)
            .rotateX(-.81f+lift*.93f).rotateY(sign*.54f);
        for(int arm:new int[]{sign,-sign}){
            var grip=new org.joml.Vector3f(0,arm==sign?.012f:-.211f,0).rotate(rotation).add(hilt);
            var direction=new org.joml.Vector3f(grip).sub(arm*.52f,-.58f,.05f);
            m.push();m.translate(grip.x,grip.y,grip.z);
            m.multiply(new org.joml.Quaternionf().rotationTo(new org.joml.Vector3f(0,1,0),new org.joml.Vector3f(direction).normalize()));
            m.scale(1,direction.length()+.12f,1);
            m.translate(arm*.375f,-.653f,0);
            track.drawingArms=true;
            try{
                if(arm==1)renderer.renderRightArm(m,out,light,p);else renderer.renderLeftArm(m,out,light,p);
            }finally{track.drawingArms=false;}
            m.pop();
        }
        m.push();m.translate(hilt.x,hilt.y,hilt.z);m.multiply(rotation);
        client.getItemRenderer().renderItem(stack,net.minecraft.client.render.model.json.ModelTransformationMode.NONE,light,
            net.minecraft.client.render.OverlayTexture.DEFAULT_UV,m,out,p.getWorld(),p.getId());
        m.pop();
        ci.cancel();
    }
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
        if(kr.wuxia.Gear.form(stack)!=0)matrices.translate(a.sway,a.bob,0);
        if(kind==0 || (kind!=READ && kind!=DRINK && stack.getItem()!=p.getMainHandStack().getItem()))return;
        int side=p.getMainArm()==Arm.RIGHT?1:-1;
        boolean blocking=kind==MotionTrack.GUARD||kind==PARRY;
        float x=kind==SIGIL?.45f*a.yaw:blocking?-.37f*a.weight:-.21f*a.yaw;
        float y=blocking?.23f*a.weight:(kind==DRINK||kind==READ?.32f*a.weight:-.1f*a.pitch);
        matrices.translate(side*x,y,-a.reach*.65f);
        float rx=(kind==DRINK?.62f:-.43f)*a.pitch,ry=-side*(kind==SIGIL?1.08f:.55f)*a.yaw,rz=side*(blocking?.94f*a.weight:.73f*a.roll);
        matrices.peek().getPositionMatrix().rotateXYZ(rx,ry,rz);
        matrices.peek().getNormalMatrix().rotateXYZ(rx,ry,rz);
    }
}
