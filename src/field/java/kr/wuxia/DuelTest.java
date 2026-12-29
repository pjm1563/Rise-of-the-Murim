package kr.wuxia;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.structure.StructurePlacementData;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameMode;

final class DuelTest {
    private final BurstTrial trial=new BurstTrial();
    private Actors.Enemy boss;
    private int seen;
    private boolean acquired;
    private float minimum;
    boolean tick(Field f,int time,int y,ServerPlayerEntity p,LivingEntity dummy){
        var w=p.getServerWorld();
        var viewer=f.viewer();
        if(time>=440){
            if(time==440){
                p.changeGameMode(GameMode.SPECTATOR);
                p.clearStatusEffects();p.extinguish();
                for(int i=0;i<4;i++){
                    var elder=Actors.FRIENDS.get("sect_master_npc").create(w);
                    var n=new net.minecraft.nbt.NbtCompound();n.putInt("School",106+i);
                    elder.readCustomDataFromNbt(n);
                    elder.refreshPositionAndAngles(3.1-i*1.75,y,3,180,0);
                    elder.setBodyYaw(180);elder.setHeadYaw(180);
                    if(elder.district()!=i||!w.spawnEntity(elder))throw new IllegalStateException("elder "+i);
                }
                Field.look(p,new Vec3d(.5,y+1.3,-2.3),new Vec3d(.5,y+1.25,3));
                Field.look(viewer,new Vec3d(-3.5,y+1.8,-.5),new Vec3d(.2,y+1.2,3));
                f.slate(-1,"load");
            }
            if(time==472)f.slate(823,"elders");
            if(time==562){
                var at=new BlockPos(-23,y+9,-23);
                var fort=w.getStructureTemplateManager().getTemplate(Wuxia.id("jianghu_fortress")).orElseThrow();
                if(!fort.place(w,at,at,new StructurePlacementData(),w.getRandom(),2))throw new IllegalStateException("fort placement");
                Field.look(p,new Vec3d(14,y+41,36),new Vec3d(0,y+22,-3));
                Field.look(viewer,new Vec3d(-6,y+18,15),new Vec3d(0,y+23,-12));
                f.slate(-1,"load");
            }
            if(time==632)f.slate(822,"jianghu_fortress");
            return time>=732&&trial.step(f,time-732,p);
        }
        int t=time%220;
        boolean frost=time>=220;
        String key=frost?"frost_warden":"scarlet_regent";
        if(t==0){
            dummy.discard();seen=0;acquired=false;
            p.teleport(w,.5,y,.5,0,2);p.extinguish();p.clearStatusEffects();
            p.setHealth(p.getMaxHealth());minimum=p.getHealth();
            p.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE,230,3,false,false,true));
            p.setStackInHand(Hand.MAIN_HAND,Gear.item("iron_wuxia_sword").getDefaultStack());
            Field.look(viewer,new Vec3d(-4.2,y+2.15,1.35),new Vec3d(.5,y+1.45,1.55));
            boss=Actors.ENEMIES.get(key).create(w);
            boss.refreshPositionAndAngles(.5,y,2.98,180,0);
            w.spawnEntity(boss);f.slate(frost?821:820,key);
        }
        if(t==23)acquired=(boss.getTarget()==p)!=frost;
        seen|=1<<boss.posture();
        if(boss.hurtTime>0)seen|=8;
        minimum=Math.min(minimum,p.getHealth());
        if(t==219){
            System.out.println("CHAMPION "+key+" aggro="+acquired+" mask="+seen+" hp="+boss.getHealth()+" actor="+minimum);
            boss.discard();
        }
        return false;
    }
}
