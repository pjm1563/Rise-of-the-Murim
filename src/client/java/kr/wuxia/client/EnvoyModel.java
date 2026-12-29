package kr.wuxia.client;

import kr.wuxia.Actors;
import kr.wuxia.Wuxia;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Identifier;

final class EnvoyModel<T extends MobEntity> extends BipedEntityModel<T> {
    private static final Identifier[] skins={skin("plum"),skin("blood"),skin("frost"),skin("jade")};
    static Identifier skin(String name){return Wuxia.id("textures/entity/envoy_"+name+".png");}
    static Identifier skin(Actors.Friend f,Identifier fallback){return f.district()<0?fallback:skins[f.district()];}
    static void box(ModelPartData root,String name,float x,float y,float z,int w,int h,int d,float tilt,int uv){
        root.addChild(name,ModelPartBuilder.create().uv(uv,0).cuboid(-w*.5f,-h*.5f,-d*.5f,w,h,d),ModelTransform.of(x,y,z,0,0,tilt));
    }
    static ModelPart create(){
        var root=BipedEntityModel.getModelData(Dilation.NONE,0).getRoot();
        var head=root.getChild("head");
        for(int i=0;i<4;i++){
            var crown=head.addChild("district"+i,ModelPartBuilder.create(),ModelTransform.NONE);
            box(crown,"band",0,-7,0,9,2,9,0,16);
            box(crown,"stone",0,-7,-5,2,2,1,.78f,48);
            if(i==0){
                box(crown,"bun",0,-10,2,4,5,4,0,18);
                box(crown,"pin",0,-10,1,12,1,1,-.18f,34);
                for(int n=0;n<5;n++)box(crown,"petal"+n,4+1.5f*(float)Math.cos(n*1.257),-10+1.5f*(float)Math.sin(n*1.257),-1,2,2,1,n,48);
            }else if(i==1){
                for(int s:new int[]{-1,1}){
                    box(crown,"horn"+s,4*s,-10,0,2,6,3,.55f*s,34);
                    box(crown,"tip"+s,6*s,-13,0,1,3,2,.2f*s,48);
                    box(crown,"guard"+s,4*s,-2,-3,2,6,3,.1f*s,34);
                }
            }else if(i==2){
                for(int n=-2;n<=2;n++)box(crown,"ice"+n,n*2,-9,-2,2,8-2*Math.abs(n),2,n*.2f,48);
                for(int s:new int[]{-1,1})box(crown,"veil"+s,4*s,0,3,2,12,3,.08f*s,34);
            }else{
                box(crown,"brim",0,-7,0,14,1,14,0,0);
                box(crown,"cap",0,-9,0,8,4,8,0,24);
                box(crown,"top",0,-12,0,3,2,3,0,48);
                for(int s:new int[]{-1,1})box(crown,"cord"+s,6*s,-3,-1,1,8,1,0,48);
            }
        }
        var robe=root.getChild("body").addChild("dress",ModelPartBuilder.create(),ModelTransform.NONE);
        box(robe,"sash",0,10,0,9,2,5,0,34);
        box(robe,"seal",0,10,-3,2,2,1,.78f,48);
        for(int s:new int[]{-1,1}){
            box(robe,"sleeve"+s,4*s,1,0,4,2,6,s*.2f,34);
            box(robe,"skirt"+s,2*s,14,0,4,7,5,-s*.06f,34);
        }
        return root.createPart(64,64);
    }
    EnvoyModel(){super(create());}
    @Override public void setAngles(T e,float limb,float speed,float age,float headYaw,float pitch){
        super.setAngles(e,limb,speed,age,headYaw,pitch);
        int n=e instanceof Actors.Friend f?f.district():-1;
        for(int i=0;i<4;i++)head.getChild("district"+i).visible=i==n;
        hat.visible=n<0;
        body.getChild("dress").visible=n>=0;
        if(n>=0){
            rightArm.pitch=-.73f+.035f*(float)Math.sin(age*.08);leftArm.pitch=-.9f;
            rightArm.roll=.31f;leftArm.roll=-.36f;
            rightArm.yaw=-.55f;leftArm.yaw=.58f;
        }
    }
}
