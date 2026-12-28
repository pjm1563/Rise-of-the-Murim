package kr.wuxia.client;

import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.particle.ParticleEffect;
import static net.minecraft.particle.ParticleTypes.*;
import static kr.wuxia.Wire.Motion.*;

/** Cosmetic only. A single server cue drives the local trail for each observer. */
final class ArtEffects {
    static void draw(AbstractClientPlayerEntity p,int kind,int tick){
        double t=(tick+1.0)/MotionTrack.duration(kind);
        double yaw=Math.toRadians(p.getYaw());
        ParticleEffect fx=switch(kind){
            case SNOW,26->SNOWFLAKE;
            case EMBER,28->FLAME;
            case ROAR,27->CLOUD;
            case kr.wuxia.Wire.Motion.RAIN,25->HAPPY_VILLAGER;
            case SPRING->HEART;
            case IRON,24->WAX_ON;
            case 22->CHERRY_LEAVES;
            case 23->CRIMSON_SPORE;
            case 29->WITCH;
            default->ELECTRIC_SPARK;
        };
        int count=switch(kind){case SPRING->1;case ROAR,24,27,29,30->10;default->3;};
        if(kind==SPRING&&tick%3!=0)return;
        for(int i=0;i<count;i++){
            double a=yaw,r=.65,h=1,vy=.01;
            switch(kind){
                case SNOW,26 -> {a+=(t-.5)*2.1;r=.8+3*t+.23*i;h=.45+t;}
                case EMBER,23 -> {a+=Math.PI*(2*t+i*2.0/3);r=1+2*t;h=.65+.38*Math.sin(a);}
                case ROAR,24,27,29,30 -> {a+=i*.62832+t*2;r=.6+4*t;h=kind==30?3*(1-t):kind==29?.95:.2;vy=kind==29?.05:.01;}
                case kr.wuxia.Wire.Motion.RAIN,22,25 -> {a+=(i-1)*.28;r=.6+4*t;h=1.4+.22*Math.sin(t*6);}
                case SPRING,IRON -> {a+=t*9+i*2.094;h=.1+1.85*t;}
                case 28 -> {a+=(i-1)*.12;r=.8+5*t;h=1.2+.5*Math.sin(8*t);}
                default -> {a+=Math.sin(t*8)*.46;r=1+i*.15;h=1.9-t*1.6;}
            }
            p.getWorld().addParticle(fx,p.getX()-Math.sin(a)*r,p.getY()+h,p.getZ()+Math.cos(a)*r,0,vy,0);
        }
    }
}
