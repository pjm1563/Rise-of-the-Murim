package kr.wuxia.client;

import kr.wuxia.*;
import net.minecraft.client.render.*;
import net.minecraft.client.render.entity.*;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;

public final class StarRenderer extends EntityRenderer<StarProjectile> {
    public StarRenderer(EntityRendererFactory.Context context){super(context);}
    @Override public Identifier getTexture(StarProjectile p){return Wuxia.id("textures/item/shuriken.png");}
    @Override public void render(StarProjectile p,float yaw,float delta,MatrixStack m,VertexConsumerProvider out,int light){
        m.push();
        m.multiply(RotationAxis.POSITIVE_X.rotationDegrees(79));
        m.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(56*(p.age+delta)));
        m.scale(.49f,.49f,.49f);
        net.minecraft.client.MinecraftClient.getInstance().getItemRenderer().renderItem(Gear.item("shuriken").getDefaultStack(),
            ModelTransformationMode.NONE,light,OverlayTexture.DEFAULT_UV,m,out,p.getWorld(),p.getId());
        m.pop();
    }
}
