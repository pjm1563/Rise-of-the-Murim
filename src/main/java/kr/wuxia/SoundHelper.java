package kr.wuxia;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.*;
import net.minecraft.util.math.Vec3d;

public final class SoundHelper {
    SoundHelper(){}
    private long nextMove,nextImpact,nextRitual;
    boolean reserve(long now,SoundEvent sound){
        if(sound==ModSounds.HIT||sound==ModSounds.CRITICAL||sound==ModSounds.CRUSH){
            if(now<nextImpact)return false;
            nextImpact=now+3;
        }else if(sound==ModSounds.SEAL||sound==ModSounds.PARRY||sound==ModSounds.GUARD){
            if(now<nextRitual)return false;
            nextRitual=now+2;
        }else{
            if(now<nextMove)return false;
            nextMove=now+2;
        }
        return true;
    }
    public void play(Entity source,Vec3d at,SoundEvent sound,float pitch){
        if(!(source.getWorld() instanceof ServerWorld w)||!reserve(w.getTime(),sound))return;
        float volume=sound==ModSounds.SEAL?.32f:sound==ModSounds.HIT?.41f:sound==ModSounds.PARRY?.64f:.53f;
        var category=source instanceof PlayerEntity?SoundCategory.PLAYERS:SoundCategory.HOSTILE;
        w.playSound(null,at.x,at.y,at.z,sound,category,volume,pitch);
    }
}
