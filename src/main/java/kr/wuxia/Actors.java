package kr.wuxia;

import kr.wuxia.effect.MurimEffectManager;
import static kr.wuxia.effect.MurimEffectType.*;

import java.util.*;
import net.fabricmc.fabric.api.biome.v1.*;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.boss.*;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.*;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.*;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.util.math.*;
import net.minecraft.world.*;
import static kr.wuxia.Wuxia.*;
import static net.minecraft.entity.attribute.EntityAttributes.*;

public final class Actors {
    public static final Map<String,EntityType<Friend>> FRIENDS=new LinkedHashMap<>();
    public static final Map<String,EntityType<Enemy>> ENEMIES=new LinkedHashMap<>();
    public static final EntityType<Friend> TARGET=EntityType.Builder.<Friend>create(Friend::new,SpawnGroup.MISC)
        .dimensions(.6f,1.9f).maxTrackingRange(2).disableSaving().disableSummon().build();
    static boolean audience(ServerWorld w,Entity e){
        for(var p:w.getPlayers())if(p.squaredDistanceTo(e)<1024)return true;
        return false;
    }
    static void register(){
        Registry.register(Registries.ENTITY_TYPE,id("benchmark_dummy"),TARGET);
        FabricDefaultAttributeRegistry.register(TARGET,MobEntity.createMobAttributes()
            .add(GENERIC_MAX_HEALTH,40).add(GENERIC_MOVEMENT_SPEED,0).add(GENERIC_KNOCKBACK_RESISTANCE,1));
        for(String k:new String[]{"sect_master_npc","wuxia_merchant_npc","blacksmith_npc","training_dummy"}){
            EntityType<Friend> type=EntityType.Builder.<Friend>create(Friend::new,SpawnGroup.MISC).dimensions(.6f,1.9f).maxTrackingRange(6).build();
            FRIENDS.put(k,Registry.register(Registries.ENTITY_TYPE,id(k),type));
            FabricDefaultAttributeRegistry.register(type,MobEntity.createMobAttributes().add(GENERIC_MAX_HEALTH,40)
                .add(GENERIC_ATTACK_DAMAGE,0).add(GENERIC_MOVEMENT_SPEED,0).add(GENERIC_FOLLOW_RANGE,12).add(GENERIC_KNOCKBACK_RESISTANCE,1));
        }
        enemy("bandit_warrior",24,4,.25,8,3);enemy("demonic_footman",36,6,.29,6,2);
        enemy("rogue_assassin",28,5,.28,5,2);enemy("tomb_guardian",45,7,.19,0,1);
        enemy("black_water_serpent",260,10,.28,0,1);
        enemy("scarlet_regent",310,9,.26,0,1);enemy("frost_warden",360,10,.22,0,1);
        enemy("frost_beast",32,5,.31,6,3);enemy("boss_demonic_leader",250,10,.26,0,1);
    }
    static void enemy(String k,int hp,int atk,double speed,int weight,int group){
        boolean champion=k.equals("scarlet_regent")||k.equals("frost_warden");
        EntityType<Enemy> type=EntityType.Builder.<Enemy>create(Enemy::new,SpawnGroup.MONSTER).dimensions(k.equals("black_water_serpent")?2.45f:champion?1.28f:.65f,k.equals("black_water_serpent")?2.5f:champion?3.15f:1.95f)
            .maxTrackingRange(8).build();
        ENEMIES.put(k,Registry.register(Registries.ENTITY_TYPE,id(k),type));
        var a=HostileEntity.createHostileAttributes().add(GENERIC_MAX_HEALTH,hp).add(GENERIC_ATTACK_DAMAGE,atk)
            .add(GENERIC_MOVEMENT_SPEED,speed).add(GENERIC_FOLLOW_RANGE,28);
        if(champion)a.add(GENERIC_ARMOR,k.equals("scarlet_regent")?7:10).add(GENERIC_KNOCKBACK_RESISTANCE,.85);
        if(k.equals("black_water_serpent"))a.add(GENERIC_ARMOR,6).add(GENERIC_KNOCKBACK_RESISTANCE,.65);
        if(k.equals("tomb_guardian"))a.add(GENERIC_ARMOR,10).add(GENERIC_KNOCKBACK_RESISTANCE,.85);
        FabricDefaultAttributeRegistry.register(type,a);
        if(weight>0){
            SpawnRestriction.register(type,SpawnLocationTypes.ON_GROUND,Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,HostileEntity::canSpawnInDark);
            BiomeModifications.addSpawn(BiomeSelectors.tag(TagKey.of(RegistryKeys.BIOME,id("spawns/"+k))),SpawnGroup.MONSTER,type,weight,1,group);
        }
    }
    public static final class Friend extends PathAwareEntity {
        private static final net.minecraft.entity.data.TrackedData<Integer> DISTRICT=net.minecraft.entity.data.DataTracker.registerData(Friend.class,net.minecraft.entity.data.TrackedDataHandlerRegistry.INTEGER);
        @Override protected void initDataTracker(net.minecraft.entity.data.DataTracker.Builder b){
            super.initDataTracker(b);b.add(DISTRICT,-1);
        }
        public int district(){return dataTracker.get(DISTRICT);}
        int school;long lastTraining;
        public Friend(EntityType<? extends Friend> type,World w){super(type,w);setPersistent();setAiDisabled(true);}
        public boolean dummy(){return school<200&&getType()==FRIENDS.get("training_dummy");}
        @Override public boolean canHit(){return school<210&&super.canHit();}
        @Override public void tick(){
            super.tick();
            if(school>=210&&!isInvisible())setInvisible(true);
            if(school>=210&&school<218&&(age+getId())%24==0&&getWorld() instanceof ServerWorld w&&audience(w,this)){
                var pos=getPos().add(0,.65,0);
                if(school==211)MurimEffectManager.spawn(SKILL_RELIC,w,pos,0,0,1.8,Gear.item("sword_flight_manual").getDefaultStack(),-1,24);
                else MurimEffectManager.spawn(school==214?SKILL_MIASMA:school==210?ELIXIR_ICE:SKILL_CLOUD,w,pos,age,0,school==215?17:5);
            }
        }
        @Override public boolean isPushable(){return false;}
        @Override public boolean damage(DamageSource src,float amount){
            if(getType()==TARGET)return false;
            if(dummy()&&src.getAttacker() instanceof ServerPlayerEntity p){
                msg(p,"§e목인 피해 "+Math.round(amount*10)/10f);
                if(clock(p)>=lastTraining){get(p).data.gain(1);lastTraining=clock(p)+30;}
                return true;
            }
            return false;
        }
        @Override public void writeCustomDataToNbt(NbtCompound n){super.writeCustomDataToNbt(n);n.putInt("School",school);}
        @Override public void readCustomDataFromNbt(NbtCompound n){super.readCustomDataFromNbt(n);school=n.getInt("School");
            dataTracker.set(DISTRICT,switch(school){
                case 1,10,106->0;case 2,107->1;case 5,11,102,108->2;case 3,4,6,7,8,9,12,101,103,104,105,109->3;default->-1;
            });
            if(school>=210){setInvisible(true);setNoGravity(true);noClip=true;}}
        @Override protected ActionResult interactMob(PlayerEntity user,Hand hand){
            if(getType()==TARGET)return ActionResult.PASS;
            if(user instanceof ServerPlayerEntity p && hand==Hand.MAIN_HAND && !p.isSpectator()){
                if(school>=200)return ActionResult.PASS;
                if(dummy())msg(p,"§e무기로 타격해 피해량과 숙련도를 확인하세요.");
                else if(getType()==FRIENDS.get("sect_master_npc")){
                    if(Market.elder(school)){
                        var s=get(p);
                        if(clock(p)>=s.nextNpc&&p.squaredDistanceTo(this)<=36&&p.canSee(this)){
                            s.nextNpc=clock(p)+10;
                            Market.open(p,this,false);
                        }
                    }else if(school>0&&school<=12&&get(p).data.sect==school&&p.isSneaking()){
                        var d=get(p).data;
                        for(int id=Arts.secret(school);id<=Arts.secret(school)+1;id++){
                            var manual=Arts.get(id).item();
                            if((d.books&(1L<<id))==0&&!p.getInventory().contains(Gear.item(manual).getDefaultStack()))give(p,manual);
                        }
                    }else if(get(p).data.sect!=0)msg(p,"§6"+SECTS[get(p).data.sect]+" · 수련과 토벌로 다음 경지에 도전하세요.");
                    else enter(p,school,getBlockPos());
                }else Social.shop(p,this,getType()==FRIENDS.get("blacksmith_npc"));
            }
            return ActionResult.SUCCESS;
        }
    }
    public static final class Enemy extends HostileEntity {
        private static final net.minecraft.entity.data.TrackedData<Integer> POSE=net.minecraft.entity.data.DataTracker.registerData(Enemy.class,net.minecraft.entity.data.TrackedDataHandlerRegistry.INTEGER);
        private Champion duel;
        @Override protected void initDataTracker(net.minecraft.entity.data.DataTracker.Builder b){
            super.initDataTracker(b);b.add(POSE,0);
        }
        public int posture(){return dataTracker.get(POSE)&7;}
        public float poseAge(float delta){return Math.max(0,((int)getWorld().getTime()-(dataTracker.get(POSE)>>>3)&0x1fffffff)+delta);}
        void pose(int value){dataTracker.set(POSE,((int)getWorld().getTime()<<3)|value);}
        public boolean frost(){return is("frost_warden");}
        boolean champion(){return frost()||is("scarlet_regent");}
        private ServerBossBar bar;
        private Map<UUID,Integer> fighters;
        boolean recent(ServerPlayerEntity p){return fighters!=null&&age-fighters.getOrDefault(p.getUuid(),-1000)<=600;}
        @Override public boolean damage(DamageSource source,float amount){
            if(duel!=null&&duel.blocks(source)){
                amount*=.22f;
                sounds.play(this,getPos(),ModSounds.GUARD,.88f);
            }
            boolean ok=super.damage(source,amount);
            if(ok&&amount>0&&duel!=null&&source.getAttacker() instanceof ServerPlayerEntity p)duel.hit(p);
            if(ok&&amount>0&&is("black_water_serpent")&&source.getAttacker() instanceof ServerPlayerEntity p){
                if(fighters==null)fighters=new HashMap<>();
                fighters.values().removeIf(t->age-t>600);
                fighters.put(p.getUuid(),age);
            }
            return ok;
        }
        private int next,retreat,venomEnd;
        private boolean phase;
        final SoundHelper sounds=new SoundHelper();
        public Enemy(EntityType<? extends Enemy> type,World w){
            super(type,w);
            if(champion()){duel=new Champion(this);setPersistent();}
            if(boss())bar=new ServerBossBar(getName(),frost()?BossBar.Color.BLUE:is("black_water_serpent")?BossBar.Color.GREEN:BossBar.Color.RED,BossBar.Style.NOTCHED_10);
        }
        boolean is(String key){return getType()==ENEMIES.get(key);}
        boolean boss(){return champion()||is("boss_demonic_leader")||is("black_water_serpent");}
        @Override protected void initGoals(){
            goalSelector.add(1,new SwimGoal(this));
            if(champion())return;
            goalSelector.add(2,new MeleeAttackGoal(this,1.08,false));
            goalSelector.add(5,new WanderAroundFarGoal(this,.75));
            targetSelector.add(1,new ActiveTargetGoal<>(this,PlayerEntity.class,true));
        }
        @Override public void onStartedTrackingBy(ServerPlayerEntity p){super.onStartedTrackingBy(p);if(bar!=null)bar.addPlayer(p);}
        @Override public void onStoppedTrackingBy(ServerPlayerEntity p){super.onStoppedTrackingBy(p);if(bar!=null)bar.removePlayer(p);}
        @Override public void writeCustomDataToNbt(NbtCompound n){super.writeCustomDataToNbt(n);if(phase)n.putBoolean("Phase2",true);}
        @Override public void readCustomDataFromNbt(NbtCompound n){
            super.readCustomDataFromNbt(n);phase=n.getBoolean("Phase2");if(phase&&boss())getAttributeInstance(GENERIC_MOVEMENT_SPEED).setBaseValue(.35);
        }
        @Override public boolean tryAttack(Entity target){
            boolean ok=super.tryAttack(target);
            if(ok && target instanceof LivingEntity v && is("frost_beast"))v.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS,60,1,false,false,true));
            if(ok&&is("black_water_serpent")&&target instanceof LivingEntity v)
                v.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON,90,1,false,false,true));
            return ok;
        }
        @Override public void tick(){
            super.tick();
            if(!(getWorld() instanceof ServerWorld w)||!isAlive())return;
            if(bar!=null&&(age&3)==0)bar.setPercent(MathHelper.clamp(getHealth()/getMaxHealth(),0,1));
            if(((Staggered)(Object)this).wuxia$stunned())return;
            if(duel!=null){if(!isAiDisabled())duel.tick(w);return;}
            if(is("black_water_serpent")&&(age+getId())%14==0&&audience(w,this))
                MurimEffectManager.spawn(SKILL_MIASMA,w,getPos().add(0,1.15,0),getYaw(),0,2.7);
            if(is("black_water_serpent")&&!phase&&getHealth()<=getMaxHealth()*.5f){
                phase=true;getAttributeInstance(GENERIC_MOVEMENT_SPEED).setBaseValue(.35);
                next=Math.min(next,age+15);
                MurimEffectManager.spawn(SKILL_MIASMA,w,getPos(),getYaw(),0,4.8);
            }
            if(age<venomEnd&&(venomEnd-age)%3==0){
                var v=getVelocity();
                MurimEffectManager.spawn(TRAIL_VENOM,w,getPos().add(0,1.12,0),
                    (float)Math.toDegrees(Math.atan2(-v.x,v.z)),0,1.28,net.minecraft.item.ItemStack.EMPTY,-1,10);
            }
            LivingEntity t=getTarget();
            if(t==null||!t.isAlive()||age<next||((age+getId())%5)!=0)return;
            next=age+10;
            double dist=squaredDistanceTo(t);
            if(dist>400 || !canSee(t))return;
            Vec3d toward=t.getPos().subtract(getPos()).normalize();
            if(is("black_water_serpent")){
                if(dist>16){
                    next=age+(phase?29:45);venomEnd=age+13;
                    sounds.play(this,getPos(),ModSounds.HEAVY,.72f);
                    addVelocity(toward.multiply(phase?1.45:1.12).add(0,.36,0));
                    MurimEffectManager.spawn(TRAIL_VENOM,w,getEyePos().add(toward.multiply(.85)),
                        (float)Math.toDegrees(Math.atan2(-toward.x,toward.z)),
                        (float)Math.toDegrees(Math.atan2(-toward.y,toward.horizontalLength())),2.2,net.minecraft.item.ItemStack.EMPTY,-1,16);
                }else{
                    next=age+(phase?48:72);
                    MurimEffectManager.spawn(SKILL_FOG,w,getPos(),getYaw(),0,10);
                    for(var p:w.getPlayers())
                        if(!p.isSpectator()&&!p.isCreative()&&squaredDistanceTo(p)<25&&canSee(p)&&p.damage(getDamageSources().mobAttack(this),phase?9:6))
                            p.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON,80,phase?1:0,false,false,true));
                }
                if(dist<=16)sounds.play(this,getPos(),ModSounds.VENOM,.68f);return;
            }
            if(boss()&&!phase&&getHealth()<=125){
                phase=true;getAttributeInstance(GENERIC_MOVEMENT_SPEED).setBaseValue(.35);
                for(int i:new int[]{-1,1}){
                    Enemy e=ENEMIES.get("demonic_footman").create(w);
                    if(e!=null){e.refreshPositionAndAngles(getX()+i,getY(),getZ(),0,0);e.setTarget(t);w.spawnEntity(e);}
                }
            }
            if(boss()||is("tomb_guardian")){
                next=age+(phase?45:75);
                double radius=phase?5:3.5;
                for(var p:w.getPlayers()){
                    if(p.isSpectator()||squaredDistanceTo(p)>=radius*radius||
                        (!phase&&p.getPos().subtract(getPos()).dotProduct(toward)<=0)||!canSee(p))continue;
                    if(p.damage(getDamageSources().mobAttack(this),boss()?10:7))
                        p.takeKnockback(1,getX()-p.getX(),getZ()-p.getZ());
                }
                MurimEffectManager.spawn(SKILL_DEMON,w,getPos(),getYaw(),0,2*radius);
                if(boss()&&!phase)shoot(w,t,false);
            }else if(is("rogue_assassin")){
                next=age+50;if(dist<36)addVelocity(toward.multiply(-.58));shoot(w,t,true);
            }else if(is("bandit_warrior")&&getHealth()<9&&retreat==0){
                addVelocity(toward.multiply(-.65));retreat=1;next=age+18;
            }else if(dist>=4&&dist<=81){
                next=age+55;addVelocity(toward.multiply(.76).add(0,is("frost_beast")?.45:.12,0));
                MurimEffectManager.spawn(is("frost_beast")?SKILL_NORTH:SKILL_STEP,w,getPos(),getYaw(),0,1.8);
            }else return;
            sounds.play(this,getPos(),boss()?ModSounds.CRUSH:is("rogue_assassin")?ModSounds.DART:ModSounds.CUT,.78f);
        }
        private void shoot(ServerWorld world,LivingEntity target,boolean poison){
            Vec3d delta=target.getEyePos().subtract(getEyePos());int steps=Math.min(20,(int)delta.length());
            for(int i=1;i<=steps;i+=2)MurimEffectManager.spawn(poison?TRAIL_VENOM:SKILL_PALM,world,
                getEyePos().add(delta.multiply((double)i/steps)),getYaw(),getPitch(),1.25);
            if(target.damage(getDamageSources().mobAttack(this),poison?5:10)&&poison)
                target.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON,60,0,false,false,true));
        }
    }
}
