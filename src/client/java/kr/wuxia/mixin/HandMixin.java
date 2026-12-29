package kr.wuxia.mixin;

import kr.wuxia.client.MotionTrack;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.*;
import net.minecraft.util.math.RotationAxis;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import static kr.wuxia.Wire.Motion.*;

@Mixin(HeldItemRenderer.class)
abstract class HandMixin {
    @Inject(method="renderFirstPersonItem",at=@At("HEAD"),cancellable=true)
    private void wuxia$pair(AbstractClientPlayerEntity p,float delta,float pitch,Hand hand,float swing,ItemStack stack,
                            float equip,MatrixStack m,VertexConsumerProvider out,int light,CallbackInfo ci){
        if(hand!=Hand.MAIN_HAND||!stack.isOf(p.getMainHandStack().getItem()))return;
        var grip=kr.wuxia.Grip.of(stack);
        boolean paired=grip!=null&&grip.paired();
        var meal=p.isUsingItem()&&p.getActiveHand()==hand?kr.wuxia.Grip.meal(stack):"";
        if(!paired&&meal.isEmpty())return;
        ci.cancel();
        var track=((MotionTrack.Owner)p).wuxia$track();
        int count=paired&&p.getOffHandStack().isEmpty()?2:1;
        for(int i=0;i<count;i++){
            int sign=(p.getMainArm()==Arm.RIGHT?1:-1)*(i==0?1:-1);
            m.push();
            if(paired){
                boolean fist=grip==kr.wuxia.Grip.FIST;
                float strike=track.punch(p,delta,i);
                float guard=kr.wuxia.Gear.guarding(p)?1:0;
                m.translate(sign*(.46+(fist?0:.15)-strike*.25-guard*.13)+track.sway,(fist?-.31:-.36)+track.bob+.11*strike+.15*guard-equip*.47,-.72-strike*.36);
                m.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(sign*(fist?12:21)*strike));
                m.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-strike*(fist?11:55)));
            }else{
                float t=Math.min(1,(p.getItemUseTime()+delta)/stack.getMaxUseTime(p));
                float lift=Math.min(1,Math.min(t*3.7f,(1-t)*6));
                lift=lift*lift*(3-2*lift);
                boolean drink=meal.equals("drink");
                float chew=meal.equals("food")?.032f*lift*(float)Math.cos(6*Math.PI*t):0;
                m.translate(sign*(.48-.42*lift),-.41+.19*lift+chew,-.78+.24*lift);
                m.multiply(RotationAxis.POSITIVE_X.rotationDegrees(lift*(drink?84:meal.equals("pill")?34:18)));
                m.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(-sign*lift*16));
            }
            ((HeldItemRenderer)(Object)this).renderItem(p,stack,sign==1?net.minecraft.client.render.model.json.ModelTransformationMode.FIRST_PERSON_RIGHT_HAND:net.minecraft.client.render.model.json.ModelTransformationMode.FIRST_PERSON_LEFT_HAND,sign<0,m,out,light);
            m.pop();
        }
    }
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
        var hilt=new org.joml.Vector3f(sign*.235f+.36f*yaw+track.sway,-.31f+lift*.11f+track.bob,-.91f-track.reach*.24f);
        var rotation=new org.joml.Quaternionf().rotateY(-yaw).rotateZ(guard?sign*1.31f:-sign*.16f-yaw*1.22f)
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
    @com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod(method="renderFirstPersonItem")
    private void wuxia$held(AbstractClientPlayerEntity p,float delta,float pitch,Hand hand,float swing,ItemStack stack,
                             float equip,MatrixStack matrices,VertexConsumerProvider vertices,int light,
                             com.llamalad7.mixinextras.injector.wrapoperation.Operation<Void> next){
        if(hand==Hand.MAIN_HAND){
            if(stack.isOf(p.getMainHandStack().getItem())&&kr.wuxia.Gear.form(stack)!=0)equip*=.15f;
            if(!p.isUsingItem())stack=((MotionTrack.Owner)p).wuxia$track().display(p.age,stack);
        }
        var grip=kr.wuxia.Grip.of(stack);
        boolean pair=grip==kr.wuxia.Grip.DUAL;
        boolean blade=pair||grip==kr.wuxia.Grip.SWORD||grip==kr.wuxia.Grip.SABER
            ||stack.isIn(net.minecraft.registry.tag.ItemTags.SWORDS);
        if(!blade){
            next.call(p,delta,pitch,hand,swing,stack,equip,matrices,vertices,light);
            return;
        }
        int side=(p.getMainArm()==Arm.RIGHT?1:-1)*(hand==Hand.MAIN_HAND?1:-1);
        boolean heavy=kr.wuxia.Gear.form(stack)==HEAVY;
        float scale=pair?.78f:heavy?.84f:.73f;
        var window=net.minecraft.client.MinecraftClient.getInstance().getWindow();
        float aspect=(float)window.getFramebufferWidth()/Math.max(1,window.getFramebufferHeight());
        float edge=Math.clamp((aspect-1.33f)*.2f,-.15f,.09f);
        matrices.push();
        try{
            matrices.translate(pair?0:side*(heavy?.065f:.56f*(1-scale)+edge),
                heavy?-.105f:pair?-.125f:-.52f*(1-scale)-.080f,-.72f*(1-scale));
            matrices.scale(scale,scale,scale);
            if(hand==Hand.MAIN_HAND&&blade&&!heavy&&!p.isUsingItem()){
                var motion=((MotionTrack.Owner)p).wuxia$track();
                float sec=motion.bladeTime(p,delta);
                float pass=sec>=0&&sec<.55f?Math.max(0,1-Math.abs(sec-.19f)/.09f):0;
                float draw=motion.raise(p,delta);
                matrices.translate(side*(.035f+.15f*pass),-.043f-.14f*draw,-.06f);
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(side*(4-13*draw)));
                if(grip!=null&&sec>=0&&sec<.55f)swing*=.33f;
            }
            next.call(p,delta,pitch,hand,swing,stack,equip,matrices,vertices,light);
        }finally{matrices.pop();}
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
