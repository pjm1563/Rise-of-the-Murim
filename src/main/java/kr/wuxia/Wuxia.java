package kr.wuxia;

import kr.wuxia.effect.MurimEffectManager;
import static kr.wuxia.effect.MurimEffectType.*;

import java.util.*;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.*;
import net.fabricmc.fabric.api.entity.event.v1.*;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.*;
import net.minecraft.text.Text;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.util.math.*;
import net.minecraft.world.World;

public final class Wuxia implements ModInitializer {
    public static Identifier id(String name){return Identifier.of("wuxia_rpg",name);}
    public static final String[] SECTS={"무소속","화산파","마교","소림사","사천당가","북해빙궁","풍운도문","개방","오독교","무당파","벽력당","모용세가","천음사"};
    public static int lineage(int sect){return sect==12?4:sect>=10?1:sect==9?5:sect==0?0:1+(sect-1)%4;}
    static final String[] START={"","wooden_sword","broad_saber","iron_knuckle","flying_dart","thunder_talisman"};
    static final String[] MANUAL={"","plum_sword_art_manual","black_moon_slash_manual","vajra_fist_manual","heaven_mountain_dart_manual","tao_manual"};
    static final Map<UUID,Session> ONLINE=new HashMap<>();
    static long clock(ServerPlayerEntity p){return p.getServer().getOverworld().getTime();}
    static Session get(ServerPlayerEntity p){
        UUID id=p.getUuid();
        var state=ONLINE.get(id);
        if(state==null){state=new Session(Profile.of(p));ONLINE.put(id,state);}
        return state;
    }
    static final class Session {
        final Profile data;
        final Kata kata=new Kata();
        final SoundHelper sound=new SoundHelper();
        final Bolt[] bolts=new Bolt[Bolt.MAX_ACTIVE_PER_OWNER];
        long counterEnd,trainingEnd,lastHeavy;
        int heavyBeat;
        long nextInput, nextMarker, nextGuide, nextTravel, nextPreview, lastCombo, nextNpc,nextGuard;
        int trader=-1;
        boolean debug;
        float before;
        TalismanType.Cast seal;
        int combo, dash, extra, lastQi=-1,lastXp=-1,lastSect=-1,lastSchool=-1,lastFlags=-1,lastCost=-1,lastMax=-1,lastSpirit=-1,lastSlots=-1,lastChoices=-1,lastTraits=-1,lastBlessings=-1;
        Wire.Ledger ledger;
        long lastBooks=-1;
        long lastMove=-1,lastAttack=-1;
        boolean meditating, dirty=true;
        boolean critical;
        float melee;
        int lastRank=-1,checkedXp=-1;
        double trailX,trailY,trailZ,medX,medZ;
        Session(Profile data){this.data=data;}
        void sync(ServerPlayerEntity p,long now,boolean force){
            Profile d=data;
            var journal=d.journal.snapshot(p,now,ledger);
            if(force||!journal.equals(ledger)){ledger=journal;Wire.send(p,journal);}
            int cost=Gear.cost(p),flags=(d.skills<<1)|(meditating?1:0),max=d.cap();
            if(!force && d.qi==lastQi && max==lastMax && d.xp==lastXp && d.sect==lastSect && d.school==lastSchool
                && d.spirit==lastSpirit&&d.blessings==lastBlessings&&d.traits==lastTraits&&d.choices==lastChoices
                && d.books==lastBooks && d.slots==lastSlots && flags==lastFlags && cost==lastCost && lastMove==d.moveEnd && lastAttack==d.attackEnd)return;
            lastQi=d.qi;lastXp=d.xp;lastMax=max;lastSchool=d.school;lastSect=d.sect;lastCost=cost;
            lastSpirit=d.spirit;lastBlessings=d.blessings;lastChoices=d.choices;lastTraits=d.traits;
            lastBooks=d.books;lastSlots=d.slots;lastFlags=flags;lastMove=d.moveEnd;lastAttack=d.attackEnd;
            Wire.send(p,new Wire.Hud(d.qi,max,d.xp,d.school,d.sect,(int)Math.max(0,d.attackEnd-now),
                      (int)Math.max(0,d.moveEnd-now),cost,flags,d.books,d.slots,d.spirit,d.spiritCap(),d.blessings,d.choices,d.traits));
        }
        void step(ServerPlayerEntity p,long now){
            kata.tick(p,now);
            Elixir.step(p);
            if((p.age+p.getId())%20==0)Wonders.nearby(p,this);
            for(int i=0;i<bolts.length;i++)if(bolts[i]!=null&&!bolts[i].update(p,this))bolts[i]=null;
            if(seal!=null&&!seal.tick(p))seal=null;
            if(p.isOnGround())extra=0;
            if(dash>0)Combat.trail(p,this);
            if(checkedXp!=data.xp){
                checkedXp=data.xp;int rank=data.rank();
                if(lastRank!=rank){
                    if(lastRank>=0&&rank>lastRank){
                        MurimEffectManager.spawn(ELIXIR_BREAKTHROUGH,p.getWorld(),p.getPos(),0,0,1.7);
                        sound.play(p,p.getPos(),ModSounds.JADE,1.15f);
                        p.sendMessage(Text.literal("§6✦ 경지 돌파 · 수련점 +"+(rank-lastRank)+"  §f수련창에서 강화하세요."));
                    }
                    lastRank=rank;Gear.restore(p,data);dirty=true;
                }
            }
            if(meditating && (p.hurtTime>0 || p.isSprinting() || Math.abs(p.getX()-medX)+Math.abs(p.getZ()-medZ)>.15))meditating=false;
            if(meditating)data.journal.focus(p);
            int phase=p.age+p.getId();
            if(phase%20==0 && data.school!=0){
                data.spirit(data.spirit+1+(data.has(6)?1:0)+(data.passive()==33?2:0)+(meditating?4:0));
                data.energy(data.qi+1+(data.has(5)?1:0)+((data.blessings&4)!=0?1:0)+(data.passive()==41?2:data.passive()==8?1:0)+Profile.tier(data.skills,1)+(meditating?6:0)+(data.sect==2?1:0));
                if((data.books&32)!=0&&p.isTouchingWater()&&p.isSprinting()&&!p.isSubmergedInWater()){
                    p.addStatusEffect(new net.minecraft.entity.effect.StatusEffectInstance(net.minecraft.entity.effect.StatusEffects.DOLPHINS_GRACE,30,0,false,false));
                }
                if(meditating)MurimEffectManager.spawn(SKILL_MEDITATE,p.getWorld(),p.getPos(),0,0,1.8);
                if(data.sect>0 && Gear.equipped(p,EquipmentSlot.CHEST,"sect_robe") && p.isSprinting())
                    MurimEffectManager.spawn(switch(data.sect){
                        case 1->SKILL_BLOSSOMS;case 2->SKILL_SCYTHE;case 3->SKILL_CHIME;
                        case 10->TRAIL_FLASH;case 11->SLASH_RIVER;case 12->SKILL_CHIME;
                        case 4,8->TRAIL_VENOM;case 5->TRAIL_FROST;case 9->TALISMAN_FLIGHT;
                        default->TRAIL_DASH;},p.getWorld(),p.getPos(),p.getYaw(),0,.75);
            }
            if(phase%10==0||dirty){sync(p,now,false);dirty=false;}
        }
    }
    static void attach(ServerPlayerEntity p,boolean join){
        ONLINE.remove(p.getUuid());
        var s=get(p);s.sync(p,clock(p),true);
        Wire.send(p,new Wire.Ranks(s.data.grades.clone()));
        Wire.send(p,new Wire.Marker("",0,true));
        s.data.spots.forEach((k,v)->{if(v.dim().equals(dim(p))&&!k.equals("back"))Wire.send(p,new Wire.Marker(k,v.pos(),false));});
        if(join&&!s.data.issued){
            p.getInventory().offerOrDrop(new ItemStack(Gear.item("constitution_ticket"),5));
            s.data.issued=true;s.data.markDirty();
        }
        if(join && s.data.school==0 && !p.getInventory().contains(new ItemStack(Gear.item("selection_book"))))give(p,"selection_book");
    }
    static String dim(ServerPlayerEntity p){return p.getWorld().getRegistryKey().getValue().toString();}
    static void mark(ServerPlayerEntity p,String key,BlockPos pos){
        if(get(p).data.remember(key,new Profile.Spot(dim(p),pos.asLong())))Wire.send(p,new Wire.Marker(key,pos.asLong(),false));
    }
    static void give(ServerPlayerEntity p,String key){p.getInventory().offerOrDrop(new ItemStack(Gear.item(key)));}
    static void msg(ServerPlayerEntity p,String text){p.sendMessage(Text.literal(text),true);}
    static void input(ServerPlayerEntity p,int action){
        if(!p.isAlive()||p.isSpectator()||p.isRemoved())return;
        var s=get(p);long now=clock(p);
        if(action==205){s.kata.begin(p);return;}
        if(action==209){s.kata.evade(p);return;}
        if(now<s.nextInput)return;
        s.nextInput=now+3;
        if((action>=1&&action<=4)||action==19){
            if(action==19)action=5;
            if(!s.data.choose(action)){msg(p,"§c이미 계열을 선택했습니다.");return;}
            give(p,START[action]);give(p,MANUAL[action]);give(p,"sect_compass");
            p.sendMessage(Text.literal("§6무소속으로 강호에 첫발을 내디뎠습니다. 비급을 읽고 문파 나침반을 사용하세요."));
            Hint.request(p,action==5?9:action);
        } else if(action==5) Combat.dash(p,s);
        else if(action==6 && s.data.school!=0){
            s.meditating=!s.meditating;s.medX=p.getX();s.medZ=p.getZ();
            msg(p,s.meditating?"§b운기조식 · 움직이거나 피격되면 해제됩니다.":"§7운기조식 종료");
        } else if(action==7||action==8)Gear.quick(p,action);
        else if(action==9)Combat.jump(p,s);
        else if(action==10)Gear.cycle(p);
        else if(action>=11&&action<=13){
            if(!s.data.train(action-11)){msg(p,"§e강화 조건을 확인하세요.");return;}
            MurimEffectManager.spawn(SKILL_CENTRAL,p.getWorld(),p.getPos(),0,0,2.6);
            s.sound.play(p,p.getPos(),ModSounds.JADE,1.3f);
        }else if(action==14)Gear.quick(p,14);
        else if(action==15)Combat.cast(p,Combat.PALM);
        else if(action==16||action==17)Arts.cast(p,s,action-16);
        else if(action==18&&!p.isUsingItem()&&!p.isSleeping()&&p.getMainHandStack().getItem() instanceof Gear g&&g.spec!=null)Combat.cast(p,g.spec);
        else if(action>=20&&action<=31&&p.isCreative())enter(p,action-19,p.getBlockPos());
        else if(action>=32&&action<140){
            if(!s.data.equip((action-32)/36,(action-32)%36))return;
            s.sound.play(p,p.getPos(),ModSounds.JADE,1.15f);
        }else if(action>=140&&action<204){
            int pair=action-140;
            if(!s.data.pick((1<<(pair/8))|(1<<(pair%8))))return;
            Gear.restore(p,s.data);
            MurimEffectManager.spawn(SKILL_MANUAL,p.getWorld(),p.getPos(),0,0,2);
        }else if(action>=236&&action<254){
            if(!s.data.equip((action-236)/6,36+(action-236)%6))return;
            s.dirty=true;
        }else if(action==204)Gear.drawTraits(p);
        else if(action>=228&&action<236)Hint.request(p,Wonders.FIRST+action-228);
        else if(action>=220&&action<227)Market.purchase(p,action-220);
        else if(action>=210&&action<210+Market.routes())Hint.tradingRoute(p,action-210);
        else if(action>=206&&action<=208)Hint.request(p,16+action-206);
        else return;
        s.dirty=true;
    }
    static boolean enter(ServerPlayerEntity p,int school,BlockPos pos){
        var s=get(p);
        if(school>0&&school<=12&&s.data.sect==0&&lineage(school)==s.data.school&&!s.data.hasSpace(Hint.POINTS[school>=10?Wonders.FIRST+school-9:school])){
            msg(p,"§e지도 공간이 부족합니다. /delhome 으로 거점을 삭제하세요.");return false;
        }
        if(school<=0||school>12||!s.data.join(school)){
            msg(p,s.data.sect!=0?"§e이미 문파에 입문했습니다.":"§c선택한 무공 계열과 일치해야 합니다.");return false;
        }
        ItemStack robe=new ItemStack(Gear.item("sect_robe"));
        robe.set(net.minecraft.component.DataComponentTypes.CUSTOM_MODEL_DATA,new net.minecraft.component.type.CustomModelDataComponent(school==9?0:school>=10?school-5:lineage(school)));
        robe.set(net.minecraft.component.DataComponentTypes.CUSTOM_NAME,Text.literal(SECTS[school]+" 제식 도포"));
        p.getInventory().offerOrDrop(robe);
        if(!p.isCreative()||!pos.equals(p.getBlockPos()))mark(p,Hint.POINTS[school>=10?Wonders.FIRST+school-9:school],pos);
        if(school==9)give(p,"ward_talisman");
        if(school>=10)give(p,switch(school){case 10->"sundering_sword";case 11->"glacier_dragon_sword";default->"brahma_bell";});
        give(p,Arts.get(Arts.secret(school)).item());give(p,Arts.get(Arts.secret(school)+1).item());
        s.dirty=true;
        msg(p,"§6✦ "+SECTS[school]+" 입문을 축하합니다!");
        MurimEffectManager.spawn(SKILL_MANUAL,p.getWorld(),p.getPos(),0,0,1.6);
        s.sound.play(p,p.getPos(),ModSounds.JADE,1f);return true;
    }
    @Override public void onInitialize(){
        ModSounds.init(); Elixir.register(); Manual.register(); MurimEffectManager.register(); Gear.register(); Brews.register(); TalismanType.register(); WildLoot.register(); Relics.register(); Gear.registerGroup(); Actors.register(); SectStructure.register(); RegionalFlora.register(); Wire.register(); Kata.register(); StarProjectile.register();
        CommandRegistrationCallback.EVENT.register((dispatcher,access,env)->{Social.register(dispatcher);Practice.register(dispatcher);});
        ServerPlayConnectionEvents.JOIN.register((handler,sender,server)->attach(handler.player,true));
        ServerPlayConnectionEvents.DISCONNECT.register((handler,server)->{
            var id=handler.player.getUuid();Travel.cancel(id);ONLINE.remove(id);Social.leave(id);Hint.cancel(id);
        });
        ServerEntityWorldChangeEvents.AFTER_PLAYER_CHANGE_WORLD.register((p,from,to)->{
            Hint.cancel(p.getUuid());Social.cancel(p.getUuid());attach(p,false);
        });
        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer,newPlayer,alive)->attach(newPlayer,false));
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity,src,amount)->{
            if(entity instanceof ServerPlayerEntity p){
                if(src.getAttacker() instanceof ServerPlayerEntity a && Social.allies(a,p))return false;
                if(get(p).kata.evadeEnd>clock(p)&&!src.isIn(net.minecraft.registry.tag.DamageTypeTags.BYPASSES_INVULNERABILITY))return false;
                get(p).meditating=false;
                if(Arts.counter(p,src.getAttacker()))return false;
                if(Combat.guard(p,src,amount))return false;
            }
            return true;
        });
        ServerLivingEntityEvents.AFTER_DEATH.register((entity,src)->{
            if(entity instanceof Actors.Enemy enemy)Journal.killed(enemy,src.getAttacker() instanceof ServerPlayerEntity killer?killer:null);
            if(entity instanceof Actors.Enemy serpent&&serpent.is("black_water_serpent"))
                kr.wuxia.effect.MurimEffectManager.spawn(kr.wuxia.effect.MurimEffectType.SKILL_MIASMA,entity.getWorld(),entity.getPos(),0,0,3.2);
            if(entity instanceof Actors.Enemy mob && src.getAttacker() instanceof ServerPlayerEntity p)
                Social.reward(p,mob.boss());
        });
        ServerTickEvents.START_SERVER_TICK.register(Travel::startTick);
        ServerTickEvents.END_SERVER_TICK.register(server->{
            long now=server.getOverworld().getTime();
            var list=server.getPlayerManager().getPlayerList();
            for(int i=0;i<list.size();i++){
                var p=list.get(i);
                if(p.isAlive()&&!p.isSpectator())get(p).step(p,now);
                else{
                    var s=get(p);s.seal=null;s.kata.cancel();
                    java.util.Arrays.fill(s.bolts,null);
                }
            }
            kr.wuxia.effect.EffectBatch.flush();
            Travel.tick(server);
            if(now%3==0&&(!Travel.busy()||now%30==0))Hint.pump(server);
            Travel.endTick();
            if(now%20==0)Social.expire(now);
        });
        Benchmark.register();
        ServerLifecycleEvents.SERVER_STOPPED.register(server->{ONLINE.clear();Social.reset();Hint.reset();Travel.reset();kr.wuxia.effect.EffectBatch.reset();});
    }
}
