package kr.wuxia.client;

import kr.wuxia.Actors;
import kr.wuxia.Wuxia;
import net.minecraft.client.model.*;
import net.minecraft.client.render.*;
import net.minecraft.client.render.entity.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;

final class ChampionRenderer extends EntityRenderer<Actors.Enemy> {
    private final ModelPart root,body,head,left,right,cloak,footA,footB;
    private final Identifier texture;
    private final boolean frost;
    private static ModelPartBuilder box(int bank,float x,float y,float z,int w,int h,int d){
        return ModelPartBuilder.create().uv(0,bank*32).cuboid(x,y,z,w,h,d);
    }
    private static void piece(ModelPartData p,String id,int bank,float x,float y,float z,int w,int h,int d,float roll){
        p.addChild(id,box(bank,-w*.5f,-h*.5f,-d*.5f,w,h,d),ModelTransform.of(x,y,z,0,0,roll));
    }
    ChampionRenderer(EntityRendererFactory.Context c,boolean ice){
        super(c);frost=ice;shadowRadius=.95f;
        texture=Wuxia.id("textures/entity/"+(ice?"frost_warden":"scarlet_regent")+".png");
        var base=new ModelData().getRoot();
        var chest=base.addChild("chest",box(0,-8,-15,-4,16,16,8),ModelTransform.pivot(0,-17,0));
        var skull=chest.addChild("skull",box(0,-5,-9,-5,10,10,10),ModelTransform.pivot(0,-16,0));
        piece(skull,"visor",1,0,-7,-5,12,2,2,0);
        piece(skull,"mask",1,0,-2,-5,3,5,2,0);
        piece(skull,"crown",2,0,-10,0,12,3,11,0);
        piece(skull,"crest",3,0,-11,-6,3,3,2,.785f);
        piece(chest,"sash",1,0,-1,0,18,3,10,0);
        piece(chest,"jade",3,0,-1,-5,4,4,2,.785f);
        piece(chest,"clasp",1,0,-11,-5,6,6,2,.785f);
        piece(chest,"gem",3,0,-11,-6,4,4,1,.785f);
        var cape=chest.addChild("cape",box(2,-8,0,0,16,21,1),ModelTransform.pivot(0,-15,4));
        piece(cape,"trim",1,0,21,0,17,2,1,0);
        for(int s:new int[]{-1,1}){
            piece(skull,"eye"+s,3,s*2.7f,-4.9f,-5.25f,3,1,1,-s*.16f);
            piece(skull,"cheek"+s,2,5*s,-2,-3,2,8,6,-s*.19f);
            piece(skull,"fang"+s,1,3*s,-1,-5.7f,1,4,1,s*.27f);
            piece(skull,"horn"+s,1,s*6,-12,0,3,7,3,s*.64f);
            piece(skull,"tip"+s,3,s*8,-16,0,2,ice?7:4,2,s*.22f);
            if(ice)piece(skull,"tiara"+s,3,s*2,-13,-2,2,7,2,s*.17f);
            else piece(skull,"ribbon"+s,2,s*5,-7,8,2,3,13,s*.42f);
            for(int j=0;j<3;j++){
                piece(chest,"rib"+s+j,j%2==0?1:2,s*5,-13+3*j,-4.55f,7,2,2,-s*.35f);
                piece(cape,"tail"+s+j,2,s*(2+3*j),22-j,0,3,10-j*2,1,-s*.09f);
            }
            var leg=base.addChild("boot"+s,box(0,-3,0,-3,6,16,6),ModelTransform.pivot(4*s,-16,0));
            piece(leg,"toe",1,0,14,-1,7,3,9,0);
            piece(leg,"knee",1,0,8,-3,5,5,2,.78f);
            piece(leg,"skirt",2,0,3,-4,7,10,1,-s*.1f);
            piece(leg,"hem",1,0,8,-4,7,1,1,-s*.1f);
            var arm=chest.addChild("arm"+s,box(0,-3,-3,-3,6,17,6),ModelTransform.pivot(11*s,-12,0));
            for(int j=0;j<3;j++){
                piece(arm,"scale"+j,j==1?1:2,s*(1+j*.45f),-3+j*2,0,9,3,10,-s*.22f);
                piece(arm,"flame"+j,j==0?1:3,s*(3+j),-5,-4+j*4,2,ice?8:5,2,s*.42f);
            }
            piece(arm,"wrist",1,0,9,0,7,6,7,0);
            piece(arm,"band",2,0,9,0,8,2,8,0);
            var weapon=arm.addChild("weapon",box(1,-1,-1,-4,2,2,9),ModelTransform.pivot(0,13,0));
            if(s>0){
                piece(weapon,"guard",1,0,0,-5,3,10,3,0);
                piece(weapon,"steel",ice?3:0,0,0,-16,2,ice?3:6,21,0);
                piece(weapon,"edge",3,0,ice?0:3,-17,1,2,23,0);
                piece(weapon,"point",3,0,0,-28,1,2,5,0);
                for(int j=0;j<4;j++)piece(weapon,"rune"+j,1,1,0,-8-j*4,1,2,2,.785f);
                if(ice)for(int n:new int[]{-1,1})piece(weapon,"barb"+n,3,0,3*n,-22,2,2,9,0);
            }else{
                piece(weapon,"buckler",2,-2,0,-3,ice?12:9,ice?14:10,2,.78f);
                piece(weapon,"rim",1,-2,0,-4,8,8,1,.78f);
                piece(weapon,"seal",3,-2,0,-5,5,5,1,.78f);
            }
        }
        root=base.createPart(64,128);
        body=root.getChild("chest");head=body.getChild("skull");
        left=body.getChild("arm-1");right=body.getChild("arm1");cloak=body.getChild("cape");
        footA=root.getChild("boot-1");footB=root.getChild("boot1");
    }
    @Override public Identifier getTexture(Actors.Enemy e){return texture;}
    @Override public void render(Actors.Enemy e,float yaw,float delta,MatrixStack m,VertexConsumerProvider out,int light){
        int action=e.posture();float t=e.poseAge(delta);
        float clock=(e.age+delta)*.16f;
        float gait=Math.clamp((float)e.getVelocity().horizontalLength()*4,0,.59f)*MathHelper.sin(clock*2);
        float guard=action==2?Math.clamp(Math.min(t,32-t)/5f,0f,1f):0;
        float skill=action==4?Math.clamp(Math.min(t/20,(44-t)/12),0f,1f):0;
        float hurt=Math.max(0,(e.hurtTime-delta)/10f);
        float draw=action==1?Math.clamp(t/8,0f,1f)-Math.clamp((t-9)/5,0f,1f):0;
        float cleave=action==1?Math.clamp((t-9)/5,0f,1f)-Math.clamp((t-15)/9,0f,1f):0;
        float slam=action==4?Math.clamp((t-24)/5,0f,1f)-Math.clamp((t-31)/12,0f,1f):0;
        body.yaw=draw*.82f-cleave*1.12f+guard*.46f;
        body.pitch=.04f+guard*.22f+cleave*.32f+slam*.5f-hurt*.34f;
        body.pivotY=-17+MathHelper.sin(clock)*.22f+guard*1.8f;
        left.pitch=-.27f-gait-guard*1.14f-skill*2.43f+slam*1.42f;
        left.yaw=.18f+guard*.55f;left.roll=-.22f-skill*.37f;
        right.pitch=-.32f+gait*.6f-1.73f*draw+.13f*cleave-guard-.83f*skill+slam;
        right.yaw=-.32f-draw*.7f+1.36f*cleave;right.roll=.18f+guard*1.11f+.49f*draw;
        head.yaw=-body.yaw*.76f;head.pitch=-body.pitch*.72f-hurt*.42f-skill*.35f;
        cloak.pitch=.22f+Math.abs(gait)+skill*.73f+MathHelper.cos(clock)*.09f;
        footA.pitch=gait-.21f*guard;footB.pitch=-gait+.26f*cleave;
        m.push();
        m.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-yaw));
        m.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(Math.min(90,e.deathTime*6)));
        m.scale(1,-1,-1);
        root.render(m,out.getBuffer(RenderLayer.getEntityCutoutNoCull(texture)),light,OverlayTexture.getUv(0,e.hurtTime>0));
        m.pop();super.render(e,yaw,delta,m,out,light);
    }
}
