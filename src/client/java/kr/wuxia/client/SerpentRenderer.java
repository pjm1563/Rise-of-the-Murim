package kr.wuxia.client;

import kr.wuxia.Actors;
import net.minecraft.block.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.*;
import net.minecraft.client.render.entity.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;

final class SerpentRenderer extends EntityRenderer<Actors.Enemy> {
    SerpentRenderer(EntityRendererFactory.Context ctx){super(ctx);shadowRadius=1.35f;}
    @Override public Identifier getTexture(Actors.Enemy e){return Identifier.ofVanilla("textures/block/obsidian.png");}
    private void cube(MatrixStack m,VertexConsumerProvider out,int light,Block skin,float x,float y,float z,float w,float h,float d){
        m.push();
        m.translate(x-w*.5f,y-h*.5f,z-d*.5f);
        m.scale(w,h,d);
        MinecraftClient.getInstance().getBlockRenderManager().renderBlockAsEntity(skin.getDefaultState(),m,out,light,OverlayTexture.DEFAULT_UV);
        m.pop();
    }
    @Override public void render(Actors.Enemy e,float yaw,float delta,MatrixStack m,VertexConsumerProvider out,int light){
        float t=(e.age+delta)*.15f;
        float attack=Math.max(e.getHandSwingProgress(delta),Math.min(1,(float)e.getVelocity().horizontalLength()*2));
        float lift=.11f*(float)Math.sin(t);
        m.push();
        m.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-yaw));
        if(e.deathTime>0)m.scale(1,Math.max(.08f,1-e.deathTime*.05f),1);
        for(int i=16;i>=0;i--){
            float f=i/16f,s=.97f-.71f*f*f,phase=t-i*.48f;
            float x=(float)Math.sin(phase)*(.08f+f*1.13f);
            float y=s*.48f+Math.max(0,1-i*.21f)*(1.36f+lift);
            float z=.27f-i*.34f+attack*.5f*Math.max(0,1-i*.18f);
            m.push();m.translate(x,y,z);
            m.multiply(RotationAxis.POSITIVE_Y.rotation((float)Math.cos(phase)*f*.91f));
            cube(m,out,light,Blocks.OBSIDIAN,0,0,0,s,s,.67f);
            cube(m,out,light,Blocks.DARK_PRISMARINE,0,-s*.24f,0,s*1.03f,s*.14f,.52f);
            cube(m,out,light,Blocks.POLISHED_BLACKSTONE,0,s*.49f,0,s*.63f,s*.23f,.37f);
            m.pop();
        }
        m.translate(0,1.91f+lift,.34f+attack*.5f);
        m.multiply(RotationAxis.POSITIVE_X.rotationDegrees(e.getPitch()*.48f));
        cube(m,out,light,Blocks.OBSIDIAN,0,.15f,.27f,1.45f,.62f,1.21f);
        cube(m,out,light,Blocks.POLISHED_BLACKSTONE,0,.1f,.86f,1.14f,.43f,.62f);
        for(int side:new int[]{-1,1}){
            cube(m,out,0xf000f0,Blocks.LIME_CONCRETE,side*.61f,.18f,.87f,.24f,.14f,.08f);
            cube(m,out,light,Blocks.QUARTZ_BLOCK,side*.43f,-.26f,.98f,.16f,.46f,.17f);
            cube(m,out,light,Blocks.BONE_BLOCK,side*.43f,-.5f,.95f,.085f,.16f,.1f);
            cube(m,out,light,Blocks.POLISHED_BLACKSTONE,side*.63f,.37f,.67f,.36f,.19f,.52f);
        }
        m.multiply(RotationAxis.POSITIVE_X.rotationDegrees(9+31*attack+lift*32));
        cube(m,out,light,Blocks.OBSIDIAN,0,-.39f,.57f,1.01f,.23f,1.14f);
        cube(m,out,light,Blocks.CRIMSON_HYPHAE,0,-.24f,.57f,.86f,.09f,1.07f);
        cube(m,out,light,Blocks.RED_CONCRETE,0,-.17f,1,.08f,.05f,.84f);
        m.pop();
        super.render(e,yaw,delta,m,out,light);
    }
}
