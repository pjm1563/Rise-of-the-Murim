package kr.wuxia;

import net.minecraft.entity.Entity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.*;
import net.minecraft.util.math.Vec3d;
import net.minecraft.particle.ParticleEffect;

public final class SoundHelper {
    SoundHelper(){}
    private long next;
    public void play(Entity source,Vec3d at,SoundEvent sound,float pitch){
        if(!(source.getWorld() instanceof ServerWorld w)||w.getTime()<next)return;
        next=w.getTime()+4;
        w.playSound(null,at.x,at.y,at.z,sound,SoundCategory.PLAYERS,.55f,pitch);
    }
    static void burst(ServerWorld w,Vec3d at,ParticleEffect fx,int count){
        w.spawnParticles(fx,at.x,at.y,at.z,Math.clamp(count,1,6),.23,.14,.23,.045);
    }
    static void ring(ServerWorld w,Vec3d at,ParticleEffect fx,double radius){
        for(int i=0;i<6;i++){
            double a=i*Math.PI/3;
            w.spawnParticles(fx,at.x+Math.cos(a)*radius,at.y+.12,at.z+Math.sin(a)*radius,0,
                Math.cos(a),.22,Math.sin(a),.07);
        }
    }
}
