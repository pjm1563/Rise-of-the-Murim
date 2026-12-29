package kr.wuxia.mixin;

import kr.wuxia.Grip;
import kr.wuxia.client.BattleLayer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemRenderer.class)
abstract class BladeMixin {
    @Inject(method="renderItem(Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/render/model/json/ModelTransformationMode;ZLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;IILnet/minecraft/client/render/model/BakedModel;)V",at=@At("HEAD"),cancellable=true)
    private void wuxia$blade(ItemStack stack,ModelTransformationMode mode,boolean left,MatrixStack m,VertexConsumerProvider v,int light,int overlay,BakedModel model,CallbackInfo ci){
        if(Grip.of(stack)!=Grip.DUAL)return;
        switch(mode){
            case FIRST_PERSON_LEFT_HAND,FIRST_PERSON_RIGHT_HAND,THIRD_PERSON_LEFT_HAND,THIRD_PERSON_RIGHT_HAND->{
                var single=MinecraftClient.getInstance().getBakedModelManager().getModel(BattleLayer.TWIN);
                if(single==model)return;
                ci.cancel();
                ((ItemRenderer)(Object)this).renderItem(stack,mode,left,m,v,light,overlay,single);
            }
            default->{}
        }
    }
}
