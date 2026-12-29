package kr.wuxia.client;

import kr.wuxia.Gear;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.item.*;
import static kr.wuxia.Wire.Motion.*;

public final class MotionTrack {
    public interface Owner { MotionTrack wuxia$track(); }
    public static final int GUARD=11;
    private int start,kind,chain,lastSwing=-100;
    private int attack=-100,beat;
    void comboCue(int action,int age){attack=age;beat=(action-60)%3;}
    public float bladeTime(AbstractClientPlayerEntity p,float delta){return (p.age-attack+delta)*.05f;}
    public int beat(){return beat;}
    public int extension(int age){
        int elapsed=age-attack;
        return elapsed<2||elapsed>9?0:elapsed<4||elapsed>6?1:2;
    }
    public float punch(AbstractClientPlayerEntity p,float delta,int arm){
        float t=p.age-attack+delta;
        if(t>12)return p.getHandSwingProgress(delta)*(arm==0?1:0);
        int first=beat==1?1:0;
        if(arm!=first&&kr.wuxia.Grip.of(p.getMainHandStack())==kr.wuxia.Grip.FIST)return 0;
        return Math.max(0,1-Math.abs(t-(arm==first?4:6))*.25f);
    }
    private float previousSwing;
    private Item previousItem,drawn;
    private int equipped=-100;
    public float raise(AbstractClientPlayerEntity p,float delta){
        return 1-smooth((p.age-equipped+delta)/(Gear.form(p.getMainHandStack())==HEAVY?9f:5f));
    }
    private boolean grounded,started;
    private double lastY;
    private float air,run,land,vertical,stepPhase,walking;
    public float bob,sway;
    private void travel(AbstractClientPlayerEntity p){
        float dy=started?(float)(p.getY()-lastY):0;
        boolean ground=p.isOnGround();
        if(started&&ground&&!grounded&&vertical<-.12f)land=Math.min(1,-vertical*2.8f);
        lastY=p.getY();started=true;grounded=ground;
        vertical=MathHelper.clamp(dy,-.6f,.6f);
        boolean normal=!p.isTouchingWater()&&!p.hasVehicle()&&!p.isClimbing()&&!p.getAbilities().flying&&!p.isFallFlying();
        float speed=Math.min(1,p.limbAnimator.getSpeed());
        walking+=(normal&&ground?speed-walking:-walking)*.4f;
        air+=((normal&&!ground?1:0)-air)*.45f;
        run+=((p.isSprinting()?walking:0)-run)*.4f;
        land*=normal?.73f:0;
        stepPhase+=walking*.62f;
        bob=.021f*walking*MathHelper.sin(stepPhase*2)-.075f*land+.035f*air;
        sway=.029f*walking*MathHelper.cos(stepPhase);
    }
    public void gait(net.minecraft.client.render.entity.model.PlayerEntityModel<?> m,AbstractClientPlayerEntity p,float stride,float amount,float time,int action){
        if(p.hasVehicle()||p.isClimbing()||p.isTouchingWater()||p.getAbilities().flying)return;
        float walk=Math.min(1,amount),wave=MathHelper.cos(stride*.6662f);
        float side=wave*walk*(1-air),dip=land*.4f;
        float crouch=p.isSneaking()?1:0;
        float breathe=MathHelper.sin(time*.095f)*.022f*(1-walk);
        boolean rest=action==0&&!p.isUsingItem()&&m.handSwingProgress<=0;
        float freedom=rest?1:.32f;
        m.body.pitch+=freedom*(.34f*run+dip+.13f*air+breathe);
        m.body.yaw+=freedom*side*(.12f+.14f*run);
        m.head.pitch-=freedom*(.12f*run+.38f*dip);
        m.body.pivotY+=land*1.3f;m.head.pivotY+=land*1.3f;
        m.rightArm.pivotY+=land*1.3f;m.leftArm.pivotY+=land*1.3f;
        float strideKick=.22f*run+.21f*crouch;
        m.rightLeg.pitch+=side*strideKick-air*(.65f+vertical*.72f)+dip;
        m.leftLeg.pitch-=side*strideKick-air*(.32f-vertical*.7f)-dip;
        m.rightLeg.roll+=.09f*air+.1f*dip;m.leftLeg.roll-=.09f*air+.1f*dip;
        if(rest){
            float spread=air*(.88f-vertical*.65f);
            m.rightArm.pitch+=.58f*run-.29f*side-.36f*air+breathe;
            m.leftArm.pitch+=.58f*run+.29f*side-.36f*air+breathe;
            m.rightArm.roll+=spread+run*.22f+dip*.48f;
            m.leftArm.roll-=spread+run*.22f+dip*.48f;
            m.rightArm.pivotZ+=side*1.4f;m.leftArm.pivotZ-=side*1.4f;
        }
    }
    void tick(AbstractClientPlayerEntity p){
        BattleLayer.sync(p);
        travel(p);
        var held=p.getMainHandStack();
        if(drawn!=held.getItem()){drawn=held.getItem();equipped=p.age;attack=-100;}
        float swing=p.getHandSwingProgress(1);
        if(p.preferredHand==net.minecraft.util.Hand.OFF_HAND||Gear.form(held)==0)swing=0;
        if(swing>0&&(previousSwing<=0||swing<previousSwing)){
            chain=previousItem==held.getItem()&&p.age-lastSwing<=40?(chain+1)%3:0;
            previousItem=held.getItem();lastSwing=p.age;
        }
        previousSwing=swing;
    }
    public boolean drawingArms;
    public float pitch,yaw,roll,twist,off,lean,step,reach,weight;
    private ItemStack prop=ItemStack.EMPTY;
    public void start(int action,int tick,int rawId){
        kind=action;start=tick;
        if(action>=HEAVY&&action<=DOWNCUT){
            attack=tick;beat=action-HEAVY;kind=0;
        }
        prop=rawId>0 && Item.byRawId(rawId) instanceof Gear g?g.getDefaultStack():ItemStack.EMPTY;
    }
    public ItemStack display(int tick,ItemStack held){
        return !prop.isEmpty() && tick>=start && tick-start<duration(kind)?prop:held;
    }
    public static int duration(int k){
        return switch(k){case HEAVY,BACKSWING->21;case DOWNCUT->24;case UPCUT,SILK->15;case TWIN,BELL,LAUNCHER->10;case SABER->16;case READ,DRINK->18;case LEAP,STAFF,PALM->13;case SWORD->11;
            case DASH,FIST,STAR->9;case DART,PARRY->7;
            case SPEAR,RAIN,PRESS->10;case 22,23,24,25,26,27,28,29,30,SIGIL->14;case GLAIVE,EMBER->16;case SNOW,ROAR->12;case SPRING,IRON->18;default->0;};
    }
    public int sample(AbstractClientPlayerEntity player,float delta,float swing){
        int weapon=Gear.form(player.getMainHandStack());
        boolean block=Gear.guarding(player);
        float actionTime=player.age-attack+delta;
        if(actionTime>=0&&actionTime<11&&weapon!=0&&!block){
            combo(weapon,beat,actionTime/11f,Gear.tempo(player.getMainHandStack()));
            return weapon;
        }
        float age=(player.age-start)+delta;
        int len=duration(kind);
        if(age>=0 && age<len && ((kind>STAFF&&kind<SPEAR)||(kind>=SNOW&&kind<SIGIL)||kind==weapon||(weapon==HEAVY&&(kind==BACKSWING||kind==DOWNCUT))||(kind==PRESS&&weapon==SIGIL)) && (!block||kind==PARRY)){
            pose(kind,age/len,true);
            if(kind==weapon)grip(player);
            return kind;
        }
        if(block){pose(GUARD,Math.min(1,(player.getItemUseTime()+delta)/3f),true);return GUARD;}
        if(weapon==HEAVY&&!player.isUsingItem()){
            if(swing>0)pose(HEAVY+chain,swing,false);else pose(HEAVY,0,false);
            return HEAVY;
        }
        if(weapon==0||swing<=0||player.isUsingItem())return 0;
        combo(weapon,chain,swing,Gear.tempo(player.getMainHandStack()));
        grip(player);
        return weapon;
    }
    private void grip(AbstractClientPlayerEntity player){
        float angle=Gear.grip(player.getMainHandStack())*weight;
        roll+=angle;yaw+=angle*.5f;pitch-=angle*.6f;
        twist-=angle*.32f;step+=angle*.26f;
    }
    private static float smooth(float n){
        n=MathHelper.clamp(n,0,1);return n*n*(3-2*n);
    }
    void combo(int form,int beat,float time,float tempo){
        float t=time+(.13f*(tempo-1.6f))*MathHelper.sin(time*3.141593f);
        pose(form,t,false);
        float hit=smooth((t-.25f)/.26f)*weight;
        if(beat==0&&form==SABER){
            pitch+=.96f*hit-.24f*weight;
            roll+=.17f*weight-.26f*hit;
        }
        if(beat==1){
            yaw=-yaw;roll=-roll;twist=-twist;
            switch(form){
                case SWORD,SABER,GLAIVE -> {pitch+=.48f*weight-1.03f*hit;roll+=.3f*weight;}
                case STAFF,SPEAR -> {yaw+=1.6f*hit-.5f*weight;reach*=.55f;roll+=.65f*hit;}
                case FIST -> {pitch-=.42f*hit;yaw+=1.18f*hit;lean+=.13f*weight;}
                case DART,STAR -> {pitch+=.68f*weight;reach+=.15f*hit;}
            }
        }else if(beat==2){
            switch(form){
                case SWORD -> {pitch=-2.35f*weight+2.0f*hit;roll=.17f*weight-.27f*hit;yaw=.35f*weight-.58f*hit;reach=.62f*hit;lean=.43f*hit;}
                case SPEAR -> {yaw=.18f*weight;roll=.1f*weight;reach=.96f*hit;pitch=-1.26f*weight;lean=.36f*hit;}
                case SABER,GLAIVE,STAFF -> {pitch=-2.46f*weight+1.7f*hit;roll=.25f*weight;twist*=.46f;lean=.43f*hit;off=1.52f*weight;}
                case FIST -> {pitch=.32f*weight-1.98f*hit;reach=.61f*hit;lean=.4f*weight-.52f*hit;}
                case DART,STAR -> {roll+=1.13f*weight-1.85f*hit;reach=.79f*hit;twist*=1.5f;}
            }
        }
        if(beat==0&&form==SWORD){
            pitch=-1.32f*weight+1.08f*hit;
            yaw=.81f*weight-1.89f*hit;
            roll=.82f*weight-1.75f*hit;
        }
        step+=(beat==1?-.27f:.34f)*hit;
    }
    public void pose(int k,float t,boolean skill){
        k=switch(k){case 22->SWORD;case 23,27->EMBER;case 24,29->ROAR;case 25->RAIN;
            case 26->SNOW;case 28->PALM;case 30->SIGIL;default->k;};
        float prep=switch(k){case HEAVY,BACKSWING,DOWNCUT->.33f;case SIGIL->.17f;case SABER,GLAIVE,EMBER->.36f;case DART,STAR,RAIN->.16f;
            case SPRING,IRON->.42f;default->.24f;};
        float raise=smooth(t/prep),strike=smooth((t-prep)/.24f),release=smooth((t-prep-.24f)/(.76f-prep));
        float w=raise-release,drive=strike-release,wind=raise-strike;
        weight=w;pitch=yaw=roll=twist=off=lean=step=reach=0;
        switch(k){
            case SWORD -> {pitch=-1.3f*wind-.85f*drive;yaw=-.62f*wind+1.15f*drive;roll=.54f*wind-.72f*drive;
                twist=.38f*wind-.46f*drive;reach=.38f*drive;off=.42f*w;}
            case SABER -> {pitch=-1.23f*w;yaw=-1.12f*wind+1.43f*drive;roll=1.08f*wind-.94f*drive;
                twist=.65f*wind-.68f*drive;lean=.26f*drive;off=.83f*w;reach=.25f*drive;}
            case FIST -> {pitch=-.38f*wind-1.25f*drive;yaw=.42f*w;roll=-.24f*w;twist=.4f*wind-.4f*drive;
                off=1.28f*w;reach=.55f*drive-.08f*wind;lean=.23f*drive;}
            case PALM -> {pitch=-.85f*wind-1.52f*drive;yaw=.88f*wind-.12f*drive;roll=-.9f*wind+.24f*drive;
                twist=.51f*wind-.43f*drive;off=1.14f*w;lean=.28f*drive;reach=.64f*drive-.19f*wind;}
            case STAFF -> {pitch=-.68f*wind-1.1f*drive;yaw=.42f*w;roll=.8f*w;twist=.54f*wind-.52f*drive;
                off=1.05f*w;reach=.61f*drive-.14f*wind;lean=.32f*drive;}
            case DART -> {pitch=-2.08f*wind-1.13f*drive;yaw=-.48f*wind+.54f*drive;roll=.6f*wind-.38f*drive;
                off=.83f*w;twist=.36f*wind-.27f*drive;reach=.46f*drive;}
            case SPEAR -> {pitch=-.8f*wind-1.37f*drive;yaw=.23f*w;roll=.15f*w;
                twist=.76f*wind-.58f*drive;off=1.23f*w;reach=.93f*drive-.29f*wind;lean=.4f*drive;}
            case GLAIVE -> {pitch=-1.85f*wind-.76f*drive;yaw=-1.1f*wind+1.26f*drive;
                roll=1.16f*wind-.85f*drive;off=1.4f*w;twist=.71f*wind-.81f*drive;reach=.42f*drive;lean=.28f*drive;}
            case STAR -> {pitch=-.92f*w;yaw=1.23f*wind-.64f*drive;roll=-1.2f*wind+.87f*drive;
                off=.52f*w;twist=-.49f*wind+.58f*drive;reach=.6f*drive;}
            case PRESS -> {pitch=-.77f*wind-1.48f*drive;yaw=.58f*wind-.13f*drive;roll=-.38f*wind+.07f*drive;
                twist=.27f*wind-.3f*drive;off=1.12f*w;reach=.83f*drive-.12f*wind;lean=.24f*drive;step=.24f*drive;}
            case HEAVY,BACKSWING,DOWNCUT -> {
                float direction=k==BACKSWING?-1:1;
                pitch=-1.02f-.24f*wind+.08f*drive;
                yaw=-.62f+direction*(.58f*wind-.62f*drive);
                roll=.05f+direction*(.26f*wind-.18f*drive);
                twist=direction*(.64f*wind-.65f*drive);step=.46f*drive-.24f*wind;
                if(k==DOWNCUT){pitch=-1.02f-1.34f*wind+.7f*drive;yaw=-.5f;roll=.09f;twist=.22f*wind-.27f*drive;}
                reach=.34f*drive;lean=.34f*drive-.12f*wind;off=1.43f;weight=1;
                return;
            }
            case SIGIL -> {pitch=-1.02f*wind-1.23f*drive;yaw=1.16f*wind-1.17f*drive;roll=.94f*wind-.82f*drive;
                twist=.58f*wind-.61f*drive;off=.85f*w;reach=.63f*drive;step=.36f*drive;lean=.21f*drive;}
            case UPCUT -> {
                float hold=smooth((t-.5f)/.2f)*w;
                pitch=-.27f*wind-2.24f*drive+1.08f*hold;yaw=.62f*wind-.79f*drive;
                roll=.83f*wind-.61f*drive;twist=.48f*wind-.61f*drive;lean=.25f*wind;off=1.13f*w;
            }
            case SILK -> {pitch=-1.29f*w+.34f*MathHelper.sin(t*12)*w;yaw=1.28f*wind-1.43f*drive;
                roll=MathHelper.sin(t*10)*w;twist=.47f*wind-.64f*drive;reach=.28f*w;off=.4f*w;}
            case TWIN -> {pitch=-1.52f*w;yaw=.85f*wind-1.13f*drive;off=1.1f*w;roll=.91f*wind-.88f*drive;
                twist=.56f*wind-.52f*drive;reach=.44f*drive;}
            case BELL -> {pitch=-1.92f*wind-.91f*drive;roll=.53f*wind-.71f*drive;twist=-.25f*drive;off=.99f*w;}
            case LAUNCHER -> {pitch=-1.29f*w;yaw=-.43f*wind;roll=.56f*w;off=1.2f*w;reach=.7f*drive;twist=-.32f*w;}
            case SNOW -> {pitch=-1.9f*wind-.83f*drive;yaw=-1.25f*wind+1.45f*drive;roll=.88f*wind-1.14f*drive;
                twist=.65f*wind-.81f*drive;off=.69f*w;reach=.42f*drive;step=.54f*drive;}
            case EMBER -> {pitch=-1.3f*w;yaw=1.38f*wind-1.51f*drive;roll=-1.25f*wind+1.43f*drive;
                twist=-.93f*wind+1.04f*drive;off=1.26f*w;lean=.31f*drive;step=-.58f*drive;}
            case ROAR -> {pitch=-.46f*wind-1.36f*drive;yaw=.69f*wind-.76f*drive;roll=-.77f*drive;
                off=1.3f*w;lean=-.14f*wind+.38f*drive;reach=.72f*drive;step=.46f*w;}
            case RAIN -> {pitch=-2.3f*wind-1.26f*drive;yaw=-.68f*wind+.26f*drive;roll=.81f*wind-.81f*drive;
                off=1.12f*wind;twist=.5f*wind-.48f*drive;reach=.65f*drive;lean=.24f*drive;}
            case SPRING -> {pitch=-.73f*wind-1.85f*drive;yaw=.62f*w;roll=-.46f*drive;off=-pitch;lean=-.08f*w;}
            case IRON -> {pitch=-1.62f*wind-.83f*drive;yaw=.92f*wind+.23f*drive;roll=-.74f*wind+.32f*drive;
                off=-pitch;step=.48f*drive;lean=.16f*drive;}
            case DASH -> {pitch=.92f*w;off=1.64f*w;step=.86f*w;lean=.5f*w;roll=.26f*w;reach=-.18f*w;}
            case LEAP -> {pitch=-.86f*w;off=.78f*w;roll=1.3f*w;step=-.92f*w;lean=.16f*w;}
            case READ,DRINK -> {pitch=(k==READ?-1.12f:-1.86f)*w;yaw=.57f*w;roll=-.34f*w;
                off=(k==READ?1.36f:.4f)*w;lean=(k==READ?.13f:-.14f)*w;reach=-.08f*w;}
            case GUARD,PARRY -> {float recoil=k==PARRY?wind:0;
                weight=k==GUARD?smooth(t):1;pitch=-1.12f*weight-.32f*recoil;yaw=.72f*weight;
                roll=-.96f*weight;twist=.26f*weight;off=1.42f*weight;reach=.08f*weight-.24f*recoil;}
        }
        if(!skill){pitch*=.73f;yaw*=.76f;roll*=.75f;reach*=.7f;twist*=.68f;}
    }
}
