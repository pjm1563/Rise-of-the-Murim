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

public final class JointRig {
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
        final ModelPart upper,lower;
        Section(boolean arm,boolean slim,boolean left,boolean coat){
            int x=arm?left?coat?48:32:40:left?coat?0:16:0;
            int v=left?48:coat?32:16;
            int w=arm&&slim?3:4;
            float dx=arm?left?-1:1-w:-2;
            int start=arm?-2:0;
            var base=new ModelData().getRoot();
            var add=new Dilation(coat?.25f:0);
            var a=base.addChild("a",ModelPartBuilder.create().uv(x,v).cuboid(dx,start,-2,w,6,4,add),ModelTransform.NONE);
            a.addChild("b",ModelPartBuilder.create().uv(x,v+6).cuboid(dx,0,-2,w,6,4,add),ModelTransform.pivot(0,6+start,0));
            upper=base.createPart(64,64).getChild("a");lower=upper.getChild("b");
        }
        void copy(ModelPart original,Section pose){
            upper.copyTransform(original);upper.visible=original.visible;
            lower.copyTransform(pose.lower);
        }
    }
    private final Section[] limbs=new Section[8];
    private final Quaternionf[] hands={new Quaternionf(),new Quaternionf()};
    private final List<ModelPart> display=new ArrayList<>(10);
    private final IdentityHashMap<ModelPart,Section> replacements=new IdentityHashMap<>();
    private boolean mirrored;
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
        limbs[idx].lower.rotate(m);
        m.translate(0,-.25,0);
        double u=(idx==0?-1:1)/16.0;
        m.translate(u,.625,-.125);m.multiply(hands[idx]);m.translate(-u,-.625,.125);
    }
    private boolean paired;
    public void pose(PlayerEntityModel<?> m,AbstractClientPlayerEntity p,float delta,int kind,MotionTrack track){
        active=false;
        var item=p.getMainHandStack();
        Grip grip=Grip.of(item);
        if(grip==null||p.isUsingItem()||p.hasVehicle()||p.isClimbing()||p.isTouchingWater()||p.isSneaking()||p.isInSwimmingPose())return;
        float elapsed=track.bladeTime(p,delta);
        boolean attacking=elapsed>=0&&elapsed<.55f;
        if(!attacking&&kind!=0)return;
        boolean heavy=Gear.form(item)==Wire.Motion.HEAVY;
        if(heavy||grip!=Grip.SWORD&&grip!=Grip.SABER&&grip!=Grip.DUAL&&grip!=Grip.DAGGER)return;
        var data=clips.get(clip(grip,false,attacking?track.beat():0));
        if(data==null)return;
        active=true;mirrored=p.getMainArm()==Arm.LEFT;
        paired=grip==Grip.DUAL&&p.getOffHandStack().isEmpty();
        float t=attacking?elapsed:0,breath=attacking?0:MathHelper.sin((p.age+delta)*.13f)*.025f;
        int sign=mirrored?-1:1;
        for(int i=0;i<4;i++){
            int physical=mirrored?i^1:i;
            var part=switch(physical){case 0->m.rightArm;case 1->m.leftArm;case 2->m.rightLeg;default->m.leftLeg;};
            int b=switch(i){case 0->3;case 1->8;case 2->6;default->11;};
            var a=limbs[physical];
            boolean free=i!=1||p.getOffHandStack().isEmpty();
            if(free&&(i<2||attacking)){
                float walk=attacking?0:Math.min(.35f,p.limbAnimator.getSpeed()*.35f);
                part.pitch=MathHelper.lerp(walk,-angle(data[b],t,1)+breath,part.pitch);
                part.yaw=-sign*angle(data[b],t,2);part.roll=sign*angle(data[b],t,3);
            }
            a.lower.pitch=free&&(i<2||attacking)?-angle(data[b+1],t,1):0;
            a.upper.copyTransform(part);a.upper.visible=part.visible;
            if(i<2)hands[physical].rotationZYX(sign*angle(data[b+2],t,3),-sign*angle(data[b+2],t,2),-angle(data[b+2],t,1));
        }
        m.rightSleeve.copyTransform(m.rightArm);m.leftSleeve.copyTransform(m.leftArm);
        m.rightPants.copyTransform(m.rightLeg);m.leftPants.copyTransform(m.leftLeg);
        limbs[4].copy(m.rightSleeve,limbs[0]);limbs[5].copy(m.leftSleeve,limbs[1]);
        limbs[6].copy(m.rightPants,limbs[2]);limbs[7].copy(m.leftPants,limbs[3]);
    }
}
