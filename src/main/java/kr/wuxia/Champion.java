package kr.wuxia;

import kr.wuxia.effect.MurimEffectManager;
import static kr.wuxia.effect.MurimEffectType.*;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

final class Champion {
    private final Actors.Enemy boss;
    private int time,sequence,next,hidden;
    private Vec3d aim=Vec3d.ZERO;
    Champion(Actors.Enemy boss){this.boss=boss;}
    private boolean valid(ServerPlayerEntity p){
        return p.isAlive()&&!p.isRemoved()&&!p.isCreative()&&!p.isSpectator()&&p.getWorld()==boss.getWorld()&&boss.squaredDistanceTo(p)<=1024;
    }
    boolean blocks(DamageSource source){
        if(boss.posture()!=2||source.getPosition()==null||source.isIn(net.minecraft.registry.tag.DamageTypeTags.BYPASSES_SHIELD))return false;
        return source.getPosition().subtract(boss.getPos()).dotProduct(aim)>0;
    }
    private void set(int action){
        time=0;boss.pose(action);boss.getNavigation().stop();
    }
    void hit(ServerPlayerEntity p){
        if(!valid(p))return;
        if(boss.getTarget()==null)boss.setTarget(p);
        if(boss.posture()==0){set(3);next=boss.age+8;}
        if(boss.posture()==2)MurimEffectManager.spawn(SLASH_SPARK,boss.getWorld(),boss.getEyePos().add(aim),boss.getYaw(),0,1.4);
    }
    void tick(ServerWorld w){
        if(!(boss.getTarget() instanceof ServerPlayerEntity p)||!valid(p)||hidden>80){
            if(boss.posture()!=0)set(0);
            boss.setTarget(null);hidden=0;sequence=0;
            if(!boss.frost()&&boss.age%8==0){
                double nearest=18*18;
                for(var candidate:w.getPlayers()){
                    double d=boss.squaredDistanceTo(candidate);
                    if(valid(candidate)&&d<=nearest&&boss.canSee(candidate)){boss.setTarget(candidate);nearest=d;}
                }
            }
            return;
        }
        hidden=boss.canSee(p)?0:hidden+1;
        var delta=p.getPos().subtract(boss.getPos());
        boolean ice=boss.frost();
        if(boss.posture()==0){
            boss.getLookControl().lookAt(p,30,30);
            if(hidden>0||delta.lengthSquared()>9&&sequence!=2){
                if(boss.age%8==0)boss.getNavigation().startMovingTo(p,1.18);
                return;
            }
            if(boss.age<next)return;
            aim=new Vec3d(delta.x,0,delta.z).normalize();
            float yaw=(float)Math.toDegrees(Math.atan2(-aim.x,aim.z));
            boss.setYaw(yaw);boss.setBodyYaw(yaw);boss.setHeadYaw(yaw);
            set(switch(sequence){case 1->2;case 2->4;default->1;});
            sequence=(sequence+1)%4;
        }
        int pose=boss.posture();
        time++;
        var pos=boss.getPos();
        if(pose==1&&time==12){
            boss.sounds.play(boss,pos,ModSounds.HEAVY,ice?1.12f:.87f);
            MurimEffectManager.swing(ice?SLASH_GLACIAL:SLASH_SUNDER,w,pos.add(aim.multiply(2.15)).add(0,1.3,0),boss.getYaw(),0,2.15,ice?3:1);
            for(var player:w.getPlayers())if(valid(player)&&boss.squaredDistanceTo(player)<=15.21&&
                player.getPos().subtract(pos).normalize().dotProduct(aim)>.35&&boss.canSee(player))boss.tryAttack(player);
        }
        if(pose==2&&time==1)MurimEffectManager.spawn(SKILL_IRON,w,pos,boss.getYaw(),0,3);
        if(pose==4){
            if(time==1){
                boss.sounds.play(boss,pos,ModSounds.BELL,ice?1.25f:.76f);
                MurimEffectManager.spawn(ice?TALISMAN_ICE:TALISMAN_FIRE,w,pos,boss.getYaw(),0,11);
            }
            if(time==28){
                boss.sounds.play(boss,pos,ice?ModSounds.FROST:ModSounds.BLAST,.82f);
                MurimEffectManager.spawn(ice?SKILL_FROST_LOTUS:SLASH_QUAKE,w,pos,boss.getYaw(),0,10.8);
                MurimEffectManager.spawn(ice?SKILL_NORTH:SKILL_VOLCANIC,w,pos,boss.getYaw(),0,11);
                for(var player:w.getPlayers()){
                    if(!valid(player)||boss.squaredDistanceTo(player)>30.25||!boss.canSee(player))continue;
                    if(!player.damage(boss.getDamageSources().mobAttack(boss),ice?9:12))continue;
                    if(ice)player.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS,65,2,false,false,true));
                    else player.setOnFireFor(3);
                }
            }
        }
        if(time>=switch(pose){case 1->24;case 2->32;case 3->7;default->44;}){
            set(0);next=boss.age+(pose==3?2:8);
        }
    }
}
