package kr.wuxia;

import net.minecraft.entity.Entity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.*;
import net.minecraft.util.math.Vec3d;

public final class SoundHelper {
    SoundHelper(){}
    private long next;
    public void play(Entity source,Vec3d at,SoundEvent sound,float pitch){
        if(!(source.getWorld() instanceof ServerWorld w)||w.getTime()<next)return;
        next=w.getTime()+4;
        w.playSound(null,at.x,at.y,at.z,sound,SoundCategory.PLAYERS,.55f,pitch);
    }
}
