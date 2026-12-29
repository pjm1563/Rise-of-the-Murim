package kr.wuxia.client;

import kr.wuxia.*;
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.minecraft.client.render.entity.model.*;
import net.minecraft.client.render.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.*;
import net.minecraft.item.*;
import net.minecraft.util.Identifier;
import net.minecraft.client.model.*;
import net.minecraft.util.math.MathHelper;

final class Clothes implements ArmorRenderer {
    private final Identifier texture;
    private final String style;
    private final Clothes[] alternatives;
    private BipedEntityModel<LivingEntity> model;
    private ModelPart left,right;
    static BipedEntityModel<LivingEntity> bake(EquipmentSlot slot,String style){
        ModelPartData root=BipedEntityModel.getModelData(new Dilation(slot==EquipmentSlot.LEGS?.43f:.85f),0).getRoot();
        if(slot==EquipmentSlot.HEAD){
            var head=root.addChild("head",ModelPartBuilder.create().uv(0,0).cuboid(-4,-7,-4,8,2,8,new Dilation(.55f))
                .uv(34,0).cuboid(-1,-7.5f,-4.9f,2,3,1).uv(26,0).cuboid(-1.5f,-10,-1.5f,3,2,3),ModelTransform.NONE);
            if(style.equals("hermit_set"))
                head.addChild("brim",ModelPartBuilder.create().uv(0,0).cuboid(-7,-.5f,-5,14,1,10),ModelTransform.pivot(0,-7.1f,0));
            if(style.equals("shaolin_set"))
                for(int j=-2;j<=2;j++)head.addChild("bead"+j,ModelPartBuilder.create().uv(34,0).cuboid(-.7f,-.7f,-.7f,1.4f,1.4f,1.4f),
                    ModelTransform.of(j*1.46f,-8.1f+Math.abs(j)*.35f,-4.1f,0,0,.7853982f));
            for(int sign:new int[]{-1,1}){
                head.addChild("cheek"+sign,ModelPartBuilder.create().uv(26,0).cuboid(-.62f,0,-1.5f,1.24f,4,3),
                    ModelTransform.pivot(4.27f*sign,-5.6f,-1.7f));
                if(style.equals("demonic_set")||style.equals("tang_set")){
                    boolean horn=style.equals("demonic_set");
                    float h=horn?4.4f:2.7f;
                    head.addChild("crest"+sign,ModelPartBuilder.create().uv(26,0).cuboid(-.62f,-h,-.64f,1.24f,h,1.28f)
                        .uv(34,0).cuboid(-.41f,-h-.71f,-.44f,.82f,.94f,.88f),
                        ModelTransform.of(3.64f*sign,-6.94f,-1.67f,0,0,sign*(horn?.3926991f:.7853982f)));
                }
                if(style.equals("huashan_set"))
                    head.addChild("petal"+sign,ModelPartBuilder.create().uv(34,0).cuboid(-.83f,-2.73f,-.51f,1.66f,2.73f,1.02f),
                        ModelTransform.of(sign*.61f,-7.02f,-4.3f,0,0,.7853982f*sign));
            }
        }
        for(int sign:new int[]{-1,1}){
            String side=sign<0?"right":"left";
            if(slot==EquipmentSlot.CHEST){
                var fabric=new Dilation(.65f);
                var shoulder=root.addChild(side+"_arm",ModelPartBuilder.create().uv(40,16).mirrored(sign>0)
                    .cuboid(sign-2,-2,-2,4,6,4,fabric),ModelTransform.pivot(sign*5,2,0));
                var elbow=shoulder.addChild("hinge",ModelPartBuilder.create().uv(40,22).mirrored(sign>0)
                    .cuboid(-2,0,-2,4,4,4,fabric),ModelTransform.pivot(sign,4,0));
                elbow.addChild("palm",ModelPartBuilder.create().uv(40,26).mirrored(sign>0)
                    .cuboid(-2,0,-2,4,2,4,fabric),ModelTransform.pivot(0,4,0));
                if(style.equals("demonic_set"))
                    root.getChild(side+"_arm").addChild("spike",ModelPartBuilder.create().uv(34,0).cuboid(-.72f,-3,-.8f,1.44f,3,1.6f),
                        ModelTransform.of(sign*1.67f,-2,0,0,0,.7853982f*sign));
                if(style.equals("hermit_set"))
                    root.getChild(side+"_arm").addChild("mantle",ModelPartBuilder.create().uv(0,0).cuboid(-3,-1,-3,6,3,6),
                        ModelTransform.pivot(sign,-1.94f,0));
                if(style.equals("tang_set"))
                    for(int j=0;j<3;j++)root.getChild(side+"_arm").addChild("needle"+j,ModelPartBuilder.create().uv(34,0)
                        .cuboid(-.21f,-1.5f,-.32f,.42f,3,.64f),ModelTransform.pivot(sign+j-.95f,3,-2.94f));
                elbow.addChild("cuff",ModelPartBuilder.create().uv(0,0)
                    .cuboid(-3,0,-3,6,4,6,new Dilation(.16f)),ModelTransform.pivot(0,.24f,0));
                root.getChild("body").addChild(side+"_panel",ModelPartBuilder.create().uv(26,0)
                    .cuboid(-2,0,0,4,7,1),ModelTransform.pivot(2.1f*sign,10.8f,2.85f));
                root.getChild("body").addChild(side+"_sash",ModelPartBuilder.create().uv(38,0)
                    .cuboid(-.5f,0,-1,1,5,1),ModelTransform.pivot(.65f*sign,9,-2.83f));
            }else if(slot==EquipmentSlot.LEGS){
                var cloth=new Dilation(.43f);
                var thigh=root.addChild(side+"_leg",ModelPartBuilder.create().uv(0,16).mirrored(sign>0)
                    .cuboid(-2,0,-2,4,6,4,cloth),ModelTransform.pivot(sign*1.9f,12,0));
                thigh.addChild("hinge",ModelPartBuilder.create().uv(0,22).mirrored(sign>0)
                    .cuboid(-2,0,-2,4,6,4,cloth),ModelTransform.pivot(0,6,0));
            }else if(slot==EquipmentSlot.FEET){
                var thigh=root.addChild(side+"_leg",ModelPartBuilder.create(),ModelTransform.pivot(sign*1.9f,12,0));
                var leg=thigh.addChild("hinge",ModelPartBuilder.create().uv(0,21)
                    .cuboid(-2,-1,-2,4,7,4,new Dilation(.85f)),ModelTransform.pivot(0,6,0));
                leg.addChild("wing",ModelPartBuilder.create().uv(26,0).cuboid(-.5f,-3,0,1,3,4)
                    .uv(39,0).cuboid(-.48f,-4,3,1,2,2),ModelTransform.pivot(sign*2.8f,3,.4f));
                leg.addChild("toe",ModelPartBuilder.create().uv(0,0).cuboid(-2,0,-1,4,2,2),ModelTransform.pivot(0,4,-2.5f));
            }
        }
        if(slot==EquipmentSlot.CHEST && style.equals("shaolin_set"))
            for(int j=-3;j<=3;j++)root.getChild("body").addChild("prayer_bead"+j,ModelPartBuilder.create().uv(34,0)
                .cuboid(-.48f,-.48f,-.48f,.96f,.96f,.96f),ModelTransform.pivot(j,5-Math.abs(j)*.68f,-3.18f));
        return new BipedEntityModel<>(root.createPart(64,32));
    }
    private Clothes(String key){
        this(key,key);
    }
    private Clothes(String key,String style){
        this.style=style;
        texture=Wuxia.id("textures/models/armor/"+key+"_layer_1.png");
        alternatives=key.equals("sect_robe")?new Clothes[]{
            new Clothes("sect_robe_1","huashan_set"),new Clothes("sect_robe_2","demonic_set"),
            new Clothes("sect_robe_3","shaolin_set"),new Clothes("sect_robe_4","tang_set"),
            new Clothes("sect_robe_5","demonic_set"),new Clothes("sect_robe_6","hermit_set"),new Clothes("sect_robe_7","shaolin_set")}:null;
    }
    static void register(){
        for(String key:new String[]{"sect_robe","qingfeng_boots","qianzhi_boots"})
            ArmorRenderer.register(new Clothes(key),Gear.item(key));
        for(String sect:new String[]{"huashan","demonic","shaolin","tang","hermit"}){
            for(String piece:new String[]{"helmet","chestplate","leggings","boots"})
                ArmorRenderer.register(new Clothes(sect+"_set"),Gear.item(sect+"_"+piece));
        }
    }
    public void render(MatrixStack matrices,VertexConsumerProvider vertices,ItemStack stack,LivingEntity e,
                       EquipmentSlot slot,int light,BipedEntityModel<LivingEntity> base){
        if(alternatives!=null){
            var data=stack.get(net.minecraft.component.DataComponentTypes.CUSTOM_MODEL_DATA);
            if(data!=null && data.value()>0 && data.value()<=alternatives.length){
                alternatives[data.value()-1].render(matrices,vertices,stack,e,slot,light,base);
                return;
            }
        }
        boolean robe=slot==EquipmentSlot.CHEST;
        if(model==null){
            model=bake(slot,style);
            if(robe||slot==EquipmentSlot.FEET){
                left=robe?model.body.getChild("left_panel"):model.leftLeg.getChild("hinge").getChild("wing");
                right=robe?model.body.getChild("right_panel"):model.rightLeg.getChild("hinge").getChild("wing");
                if(!robe)left.visible=right.visible=!style.endsWith("_set");
            }
        }
        base.copyBipedStateTo(model);model.setVisible(false);
        var rig=base instanceof JointRig.Owner owner?owner.wuxia$segments():null;
        if(robe){
            JointRig.dress(model.rightArm,0,rig);
            JointRig.dress(model.leftArm,1,rig);
        }else if(slot==EquipmentSlot.LEGS||slot==EquipmentSlot.FEET){
            JointRig.dress(model.rightLeg,2,rig);
            JointRig.dress(model.leftLeg,3,rig);
        }
        float stride=Math.min(.96f,Math.abs(base.rightLeg.pitch-base.leftLeg.pitch)*.42f);
        float flutter=MathHelper.sin((e.age+e.getId())*.31f)*.055f;
        if(robe){
            model.body.visible=model.leftArm.visible=model.rightArm.visible=true;
            left.pitch=.18f+stride+flutter+Math.max(0,base.leftLeg.pitch)*.6f;
            right.pitch=.18f+stride-flutter+Math.max(0,base.rightLeg.pitch)*.6f;
            left.roll=-.06f-stride*.15f;right.roll=-left.roll;
            var l=model.body.getChild("left_sash");var r=model.body.getChild("right_sash");
            l.roll=-.23f-flutter;r.roll=.23f-flutter;
            l.pitch=-.23f+Math.min(0,base.leftLeg.pitch);r.pitch=-.23f+Math.min(0,base.rightLeg.pitch);
        }else if(slot==EquipmentSlot.FEET){
            model.leftLeg.visible=model.rightLeg.visible=true;
            left.pitch=right.pitch=(e.isOnGround()?-.35f+.44f*stride:.42f)+flutter;
            left.roll=.25f+stride*.32f;right.roll=-left.roll;
        }else if(slot==EquipmentSlot.HEAD)model.head.visible=true;
        else model.leftLeg.visible=model.rightLeg.visible=true;
        ArmorRenderer.renderPart(matrices,vertices,light,stack,model,texture);
    }
}
