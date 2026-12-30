package kr.wuxia.client;

import com.google.gson.Gson;
import java.io.*;
import java.util.*;
import kr.wuxia.*;
import net.minecraft.client.model.*;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;
import net.minecraft.util.math.MathHelper;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class JointRig {
    public interface Owner { JointRig wuxia$segments(); }
    public static void dress(ModelPart upper,int index,JointRig rig){
        var lower=upper.getChild("hinge");
        var pose=rig!=null&&rig.active?rig.limbs[index]:null;
        if(pose==null)lower.resetTransform();else lower.copyTransform(pose.lower);
        if(index<2){
            var glove=lower.getChild("palm");
            if(pose==null)glove.resetTransform();else glove.copyTransform(pose.palm);
        }
    }
    private static final float RAD=(float)Math.PI/180;
    private static final Map<String,float[][][]> clips=load();
    private static Map<String,float[][][]> load(){
        try(var in=new InputStreamReader(Objects.requireNonNull(JointRig.class.getResourceAsStream("/assets/wuxia_rpg/blade_tracks.json")),java.nio.charset.StandardCharsets.UTF_8)){
            return new Gson().fromJson(in,new com.google.gson.reflect.TypeToken<Map<String,float[][][]>>(){}.getType());
        }catch(IOException ex){throw new UncheckedIOException(ex);}
    }
    public static String clip(Grip grip,boolean heavy,int index){
        return (heavy?"heavy":grip.key)+switch(index){case 1->"_second";case 2->"_third";default->"_first";};
    }
    public static float angle(float[][] row,float time,int axis){
        int n=0;
        while(n<row.length-2&&row[n+1][0]<time)n++;
        float t=Math.clamp((time-row[n][0])/(row[n+1][0]-row[n][0]),0,1);
        float a=row[Math.max(0,n-1)][axis],b=row[n][axis],c=row[n+1][axis],d=row[Math.min(n+2,row.length-1)][axis];
        return RAD*.5f*(2*b+t*((c-a)+t*((2*a-5*b+4*c-d)+t*(3*b-a-3*c+d))));
    }
    private static final class Section {
        final ModelPart upper,lower,palm;
        final float center;
        Section(boolean arm,boolean slim,boolean left,boolean coat){
            int x=arm?left?coat?48:32:40:left?coat?0:16:0;
            int v=left?48:coat?32:16;
            int w=arm&&slim?3:4;
            float dx=arm?left?-1:1-w:-2;
            center=dx+w*.5f;
            int start=arm?-2:0;
            var root=new ModelData().getRoot();
            var dilation=new Dilation(coat?.25f:0);
            var a=root.addChild("upper",ModelPartBuilder.create().uv(x,v).cuboid(dx,start,-2,w,6,4,dilation),ModelTransform.NONE);
            var b=a.addChild("lower",ModelPartBuilder.create().uv(x,v+6).cuboid(-w*.5f,0,-2,w,arm?4:6,4,dilation),ModelTransform.pivot(center,6+start,0));
            if(arm)b.addChild("palm",ModelPartBuilder.create().uv(x,v+10).cuboid(-w*.5f,0,-2,w,2,4,dilation),ModelTransform.pivot(0,4,0));
            upper=root.createPart(64,64).getChild("upper");
            lower=upper.getChild("lower");
            palm=arm?lower.getChild("palm"):null;
        }
        void copy(ModelPart original,Section pose){
            upper.copyTransform(original);upper.visible=original.visible;
            lower.copyTransform(pose.lower);
            if(palm!=null)palm.copyTransform(pose.palm);
        }
        void wrist(float pitch,float yaw,float roll){
            palm.pitch=MathHelper.clamp(pitch*.36f,-.46f,.46f);
            palm.yaw=yaw*.55f;palm.roll=roll*.66f;
        }
    }
    private final Section[] limbs=new Section[8];
    private final Quaternionf[] hands={new Quaternionf(),new Quaternionf()};
    private final List<ModelPart> display=new ArrayList<>(12);
    private final IdentityHashMap<ModelPart,Section> replacements=new IdentityHashMap<>();
    private boolean mirrored,paired;
    public boolean active;
    public JointRig(PlayerEntityModel<?> model,boolean slim){
        ModelPart[] targets={model.rightArm,model.leftArm,model.rightLeg,model.leftLeg,model.rightSleeve,model.leftSleeve,model.rightPants,model.leftPants};
        for(int i=0;i<8;i++){
            limbs[i]=new Section((i&2)==0,slim,(i&1)==1,i>=4);
            replacements.put(targets[i],limbs[i]);
        }
    }
    public Iterable<ModelPart> body(Iterable<ModelPart> original){
        display.clear();
        for(var part:original){
            var section=replacements.get(part);
            display.add(section==null?part:section.upper);
        }
        return display;
    }
    public void hold(Arm arm,MatrixStack m){
        int idx=arm==Arm.RIGHT?0:1;
        if((idx==0)==mirrored&&!paired)return;
        var limb=limbs[idx];
        limb.lower.rotate(m);
        limb.palm.rotate(m);
        m.translate(0,.125,-.125);
        m.multiply(hands[idx]);
        m.translate((idx==0?1:-1)/16.0,-.625,.125);
    }
    private final Quaternionf chain=new Quaternionf(),upperRotation=new Quaternionf();
    private final Vector3f hold=new Vector3f(),jointAxis=new Vector3f(),elbowDir=new Vector3f(),elbowPos=new Vector3f(),temp=new Vector3f();
    private void orient(ModelPart p,Quaternionf q){
        var v=q.normalize().getEulerAnglesZYX(temp);
        p.pitch=v.x;p.yaw=v.y;p.roll=v.z;
    }
    private void support(int sign){
        var lead=limbs[mirrored?1:0];var rear=limbs[mirrored?0:1];
        var a=lead.upper;var b=rear.upper;
        var q=chain.rotationZYX(a.roll,a.yaw,a.pitch);
        var grip=hold.set(lead.center,4,0).rotate(q);
        q.rotateZYX(lead.lower.roll,lead.lower.yaw,lead.lower.pitch);
        grip.add(temp.set(0,4,0).rotate(q));
        q.rotateZYX(lead.palm.roll,lead.palm.yaw,lead.palm.pitch);
        grip.add(temp.set(0,1,-1).rotate(q));
        grip.add(temp.set(sign*1.1f,0,2.45f).rotate(q.mul(hands[mirrored?1:0])));
        grip.add(a.pivotX-b.pivotX,a.pivotY-b.pivotY,a.pivotZ-b.pivotZ);
        float len=grip.length();
        if(len<.001f)return;
        var axis=jointAxis.set(grip).div(len);
        float pull=Math.clamp(len-10,.0f,1.35f);
        b.pivotX+=axis.x*pull;b.pivotY+=axis.y*pull;b.pivotZ+=axis.z*pull;
        float reach=Math.clamp(len-pull,2.3f,9.98f);
        float h=16+rear.center*rear.center;
        float along=(reach*reach+h-36)/(2*reach);
        var bend=elbowDir.set(sign*.68f,1,.26f);
        bend.fma(-bend.dot(axis),axis);
        if(bend.lengthSquared()<.00001f)bend.set(0,0,1).cross(axis);
        var elbow=elbowPos.set(axis).mul(along).fma((float)Math.sqrt(Math.max(0,h-along*along)),bend.normalize());
        var upper=upperRotation.rotationTo(temp.set(rear.center,4,0),elbow);
        orient(b,upper);
        var forearm=hold.set(axis).mul(reach).sub(elbow).rotate(upper.conjugate());
        orient(rear.lower,chain.rotationTo(temp.set(0,1,0),forearm));
        rear.palm.pitch=0;rear.palm.yaw=0;rear.palm.roll=0;
    }
    public boolean pose(PlayerEntityModel<?> m,AbstractClientPlayerEntity p,float delta,float stride,float amount,int kind,MotionTrack track){
        active=false;
        var item=p.getMainHandStack();
        Grip grip=Grip.of(item);
        var test=kr.wuxia.effect.LocalEffects.pose(p.getId());
        if(test!=null)grip=test;
        if(grip==null||p.isUsingItem()||p.hasVehicle()||p.isClimbing()||p.isTouchingWater()||p.isSneaking()||p.isInSwimmingPose()||p.isSpectator())return false;
        float elapsed=track.bladeTime(p,delta);
        boolean attacking=elapsed>=0&&elapsed<.55f;
        boolean heavy=Gear.form(item)==Wire.Motion.HEAVY;
        if(!attacking&&kind!=0&&!(heavy&&kind==Wire.Motion.HEAVY))return false;
        var data=clips.get(clip(grip,heavy,attacking?track.beat():0));
        if(data==null)return false;
        active=true;mirrored=p.getMainArm()==Arm.LEFT;
        boolean freeHand=p.getOffHandStack().isEmpty();
        paired=grip.paired()&&freeHand;
        float t=attacking?elapsed:0;
        float breath=attacking?0:MathHelper.sin((p.age+delta)*.13f)*.022f;
        float draw=attacking?0:track.raise(p,delta);
        float walk=Math.min(1,amount)*(attacking?.28f:1);
        float gait=stride*.6662f;
        int sign=mirrored?-1:1;
        float twist=-sign*(angle(data[0],t,2)+angle(data[1],t,2));
        float shoulder=twist*.72f+MathHelper.cos(gait)*walk*.13f;
        if(!attacking)m.body.yaw=shoulder;
        else if(heavy){m.body.yaw=twist;m.body.pitch=-angle(data[1],t,1);}
        for(int i=0;i<4;i++){
            int physical=mirrored?i^1:i;
            var part=switch(physical){case 0->m.rightArm;case 1->m.leftArm;case 2->m.rightLeg;default->m.leftLeg;};
            int b=switch(i){case 0->3;case 1->8;case 2->6;default->11;};
            var limb=limbs[physical];
            int side=physical%2==0?1:-1;
            float wave=side*MathHelper.cos(gait)*walk;
            boolean arm=i<2;
            boolean free=i!=1||freeHand;
            if(free){
                float swing=arm?wave*(heavy?.035f:.17f):-wave*(p.isSprinting()?1.02f:.78f);
                part.pitch=-angle(data[b],t,1)+swing+(arm?breath+.36f*draw:0);
                part.yaw=-sign*angle(data[b],t,2);
                part.roll=sign*angle(data[b],t,3);
            }
            var lower=limb.lower;
            lower.pitch=free?-angle(data[b+1],t,1):0;
            lower.yaw=free?-sign*angle(data[b+1],t,2):0;
            lower.roll=free?sign*angle(data[b+1],t,3):0;
            if(arm){
                if(free){
                    part.pivotX=-side*5*MathHelper.cos(shoulder);
                    part.pivotZ=side*5*MathHelper.sin(shoulder);
                    lower.pitch-=.09f*walk+.18f*draw+breath;
                }
                float wrist=free?-angle(data[b+2],t,1)-draw*.23f:0;
                float yaw=free?-sign*angle(data[b+2],t,2):0;
                float roll=free?sign*angle(data[b+2],t,3):0;
                limb.wrist(wrist,yaw,roll);
                hands[physical].rotationZYX(limb.palm.roll,limb.palm.yaw,limb.palm.pitch).conjugate().rotateZYX(roll,yaw,wrist);
            }else{
                float lift=Math.max(0,-side*MathHelper.sin(gait))*walk;
                float knee=lift*(p.isSprinting()?.9f:.55f)+Math.max(0,-track.bob)*2.1f;
                lower.pitch=Math.clamp(lower.pitch+knee,0,1.43f);
                part.pitch-=knee*.54f;
                part.yaw+=twist*.21f;
            }
            limb.upper.copyTransform(part);limb.upper.visible=part.visible;
        }
        if(heavy&&freeHand){
            support(sign);
            (mirrored?m.rightArm:m.leftArm).copyTransform(limbs[mirrored?0:1].upper);
        }
        finish(m);
        return true;
    }
    public void follow(PlayerEntityModel<?> m,AbstractClientPlayerEntity p,MotionTrack motion){
        var grip=Grip.of(p.getMainHandStack());
        if(grip==null||p.hasVehicle()||p.isClimbing()||p.isTouchingWater()||p.isInSwimmingPose()||p.isSpectator()
            ||p.isUsingItem()&&!Gear.guarding(p))return;
        active=true;mirrored=p.getMainArm()==Arm.LEFT;
        paired=grip.paired()&&p.getOffHandStack().isEmpty();
        float weight=Math.min(1,Math.abs(motion.weight));
        for(int i=0;i<4;i++){
            var part=switch(i){case 0->m.rightArm;case 1->m.leftArm;case 2->m.rightLeg;default->m.leftLeg;};
            var limb=limbs[i];
            var lower=limb.lower;lower.resetTransform();
            if(i<2){
                boolean primary=(i==1)==mirrored;
                boolean free=primary||p.getOffHandStack().isEmpty();
                float flex=Gear.guarding(p)?.94f:grip==Grip.TALISMAN?.76f:grip==Grip.FIST?.7f:.53f;
                lower.pitch=free?-flex*(1-.65f*weight):0;
                part.pitch-=lower.pitch*.62f;
                float roll=primary?motion.roll*.22f:0;
                limb.wrist(primary?weight*.41f:0,0,roll);
                hands[i].identity();
            }else{
                lower.pitch=.16f+weight*.16f+(p.isSneaking()?.47f:0);
                part.pitch-=lower.pitch*.5f;
            }
            limb.upper.copyTransform(part);limb.upper.visible=part.visible;
        }
        finish(m);
    }
    private void finish(PlayerEntityModel<?> m){
        m.jacket.copyTransform(m.body);m.hat.copyTransform(m.head);
        m.rightSleeve.copyTransform(m.rightArm);m.leftSleeve.copyTransform(m.leftArm);
        m.rightPants.copyTransform(m.rightLeg);m.leftPants.copyTransform(m.leftLeg);
        limbs[4].copy(m.rightSleeve,limbs[0]);limbs[5].copy(m.leftSleeve,limbs[1]);
        limbs[6].copy(m.rightPants,limbs[2]);limbs[7].copy(m.leftPants,limbs[3]);
    }
}
