package kr.wuxia;

import java.util.*;
import kr.wuxia.effect.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.entity.*;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.*;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.math.*;
import net.minecraft.world.*;
import static kr.wuxia.Wuxia.*;

final class Hunt {
    static final boolean enabled=Boolean.getBoolean("murim.hunt");
    private static final String[] drops={"black_water_fang","poison_skill_slab","tang_medal"};
    private final Set<Integer> seen=new HashSet<>();
    private Actors.Enemy snake;
    private int dead=-1,lunges,fog,lateFog;
    private boolean hit,poison,bite,phase,run,jump;
    private List<ServerPlayerEntity> team;
    private static void check(boolean ok,String key){
        if(!ok)throw new IllegalStateException("HUNT_FAIL "+key);
    }
    private void prep(ServerWorld w,int y){
        w.getGameRules().get(GameRules.DO_MOB_SPAWNING).set(false,w.getServer());
        var group=new LinkedHashSet<UUID>();
        for(var p:team){
            group.add(p.getUuid());Social.parties.put(p.getUuid(),group);
            p.changeGameMode(GameMode.SURVIVAL);
            p.clearStatusEffects();p.getInventory().clear();p.setHealth(p.getMaxHealth());
            var s=get(p);s.data.choose(1);s.data.join(1);s.data.energy(60);s.dirty=true;
            p.setStackInHand(Hand.MAIN_HAND,Gear.item("heaven_sword").getDefaultStack());
        }
        team.getFirst().teleport(w,.5,y,-6,0,0);
        team.getLast().teleport(w,-5.5,y,0,-91,5);
    }
    private void fight(ServerWorld w,int y){
        for(var p:team){
            check(get(p).data.journal.active==5,"missing contract "+p.getName().getString());
            p.equipStack(EquipmentSlot.HEAD,Items.DIAMOND_HELMET.getDefaultStack());
            p.equipStack(EquipmentSlot.CHEST,Items.DIAMOND_CHESTPLATE.getDefaultStack());
            p.equipStack(EquipmentSlot.LEGS,Items.DIAMOND_LEGGINGS.getDefaultStack());
            p.equipStack(EquipmentSlot.FEET,Items.DIAMOND_BOOTS.getDefaultStack());
            p.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION,1200,2,false,false,true));
            p.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE,1200,0,false,false,true));
            p.teleport(w,p==team.getFirst()?-.8:1.8,y,-3.5,0,0);
        }
        snake=Actors.ENEMIES.get("black_water_serpent").create(w);
        snake.refreshPositionAndAngles(.5,y,8.5,180,0);
        check(w.spawnEntity(snake)&&!snake.isAiDisabled()&&snake.getHealth()==260,"spawn");
        System.out.println("HUNT_START "+snake.getId()+" HP "+snake.getHealth());
    }
    private void observe(ServerWorld w,int t){
        boolean enraged=snake.getAttributeValue(EntityAttributes.GENERIC_MOVEMENT_SPEED)>.34;
        if(enraged&&!phase){
            check(snake.getHealth()<=130,"premature phase");
            System.out.println("HUNT_PHASE "+t+" HP "+snake.getHealth());phase=true;
        }
        for(var e:w.getEntitiesByClass(MurimEffectEntity.class,snake.getBoundingBox().expand(16),e->true)){
            if(!seen.add(e.getId()))continue;
            if(e.kind()==MurimEffectType.TRAIL_VENOM)lunges++;
            else if(e.kind()==MurimEffectType.SKILL_FOG){fog++;if(phase)lateFog++;}
            else continue;
            System.out.println("HUNT_MOVE "+t+" "+e.kind()+" HP "+snake.getHealth());
        }
        for(var p:team){
            check(p.isAlive()&&!p.isCreative()&&!p.isSpectator(),"survival");
            hit|=p.getHealth()<p.getMaxHealth();
            poison|=p.hasStatusEffect(StatusEffects.POISON);
            bite|=snake.getAttacking()==p&&p.hasStatusEffect(StatusEffects.POISON);
        }
        if(t%40==0)System.out.println("HUNT_HP "+t+" "+snake.getHealth()+" "+team.getFirst().getHealth()+" "+team.getLast().getHealth());
    }
    private void loot(ServerWorld w,boolean picked){
        var items=w.getEntitiesByClass(ItemEntity.class,snake.getBoundingBox().expand(16),e->true);
        for(String key:drops){
            var item=Gear.item(key);
            int ground=items.stream().filter(e->e.getStack().isOf(item)).mapToInt(e->e.getStack().getCount()).sum();
            int held=team.stream().mapToInt(p->p.getInventory().count(item)).sum();
            System.out.println("HUNT_DROP "+key+" ground "+ground+" held "+held);
            check(ground+held==1&&(!picked||held==1),key);
        }
    }
    boolean tick(Field f,ServerWorld w,int y,int t,ServerPlayerEntity a,ServerPlayerEntity b){
        if(t==-40){team=List.of(a,b);prep(w,y);}
        if(t==0)f.slate(700,"board");
        if(t==65)f.slate(701,"run");
        if(t>65&&t<130){run|=a.isSprinting();jump|=a.getY()>y+.45;}
        if(t==130){fight(w,y);f.slate(702,""+snake.getId());}
        if(t<130)return false;
        check(t<1170,"timeout");
        if(dead<0){
            observe(w,t);
            if(snake.isAlive())return false;
            dead=t;
            System.out.println("HUNT_KILL "+t+" sprint "+run+" jump "+jump+" lunges "+lunges+" fog "+fog+" late "+lateFog+" poison "+poison+" phase "+phase+" bite "+bite+" damage "+hit);
            check(run&&jump&&lunges>0&&fog>0&&lateFog>0&&phase&&hit&&bite&&poison,"attacks");
            for(var p:team){
                var j=get(p).data.journal;
                System.out.println("HUNT_CREDIT "+p.getName().getString()+" mastery "+j.score("heaven_sword")+" count "+j.count);
                check(j.count==1&&snake.recent(p)&&j.score("heaven_sword")>0,"credit");
            }
            loot(w,false);
            f.slate(703,"drops");
        }
        int age=t-dead;
        if(age==34){
            for(var p:team)p.teleport(w,snake.getX()+(p==a?-.3:.3),snake.getY(),snake.getZ(),0,60);
        }
        if(age==68){
            loot(w,true);check(snake.isRemoved(),"removal");f.slate(704,"reward");
        }
        if(age<150)return false;
        for(var p:team){
            var j=get(p).data.journal;
            check(j.active==0&&j.cooldown[4]>clock(p)&&p.getInventory().count(Gear.item("marrow_pill"))==1,"reward");
        }
        System.out.println("HUNT_OK 2 players, 3 drops collected, 2 single claims");
        return true;
    }
}
