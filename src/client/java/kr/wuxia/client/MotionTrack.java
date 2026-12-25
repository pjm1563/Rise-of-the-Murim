package kr.wuxia.client;

import kr.wuxia.Gear;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.item.*;
import static kr.wuxia.Wire.Motion.*;

public final class MotionTrack {
    public interface Owner { MotionTrack wuxia$track(); }
    public static final int GUARD=11;
    private int start,kind;
    public float pitch,yaw,roll,twist,off,lean,step,reach,weight;
    private ItemStack prop=ItemStack.EMPTY;
    public void start(int action,int tick,int rawId){
        kind=action;start=tick;
        prop=rawId>0 && Item.byRawId(rawId) instanceof Gear g?g.getDefaultStack():ItemStack.EMPTY;
    }
    public ItemStack display(int tick,ItemStack held){
        return !prop.isEmpty() && tick>=start && tick-start<duration(kind)?prop:held;
    }
    public static int duration(int k){
        return switch(k){case SABER->16;case READ,DRINK->18;case LEAP,STAFF,PALM->13;case SWORD->11;
            case DASH,FIST->9;case DART,PARRY->7;default->0;};
    }
    public int sample(AbstractClientPlayerEntity player,float delta,float swing){
        int weapon=Gear.style(player.getMainHandStack());
        boolean block=Gear.guarding(player);
        float age=(player.age-start)+delta;
        int len=duration(kind);
        if(age>=0 && age<len && (kind>STAFF || kind==weapon) && (!block||kind==PARRY)){
            pose(kind,age/len,true);
            return kind;
        }
        if(block){pose(GUARD,Math.min(1,(player.getItemUseTime()+delta)/3f),true);return GUARD;}
        if(weapon==0||swing<=0||player.isUsingItem())return 0;
        pose(weapon,swing,false);return weapon;
    }
    private static float smooth(float n){
        n=MathHelper.clamp(n,0,1);return n*n*(3-2*n);
    }
    public void pose(int k,float t,boolean skill){
        float prep=k==SABER?.36f:k==DART?.16f:.24f;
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
