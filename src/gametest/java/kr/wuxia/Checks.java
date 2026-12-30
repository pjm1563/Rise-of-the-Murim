package kr.wuxia;

import net.fabricmc.fabric.api.gametest.v1.FabricGameTest;
import net.minecraft.test.*;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.registry.*;
import net.minecraft.entity.attribute.EntityAttributes;

public class Checks implements FabricGameTest {
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void championDrops(TestContext ctx){
        var w=ctx.getWorld();
        for(String key:new String[]{"scarlet_regent","frost_warden"}){
            var mob=Actors.ENEMIES.get(key).create(w);
            var loot=w.getServer().getReloadableRegistries().getLootTable(RegistryKey.of(RegistryKeys.LOOT_TABLE,Wuxia.id("entities/"+key)));
            var params=new net.minecraft.loot.context.LootContextParameterSet.Builder(w)
                .add(net.minecraft.loot.context.LootContextParameters.ORIGIN,mob.getPos())
                .add(net.minecraft.loot.context.LootContextParameters.THIS_ENTITY,mob)
                .add(net.minecraft.loot.context.LootContextParameters.DAMAGE_SOURCE,w.getDamageSources().generic())
                .build(net.minecraft.loot.context.LootContextTypes.ENTITY);
            var herb=Gear.item(mob.frost()?"frost_jade":"plum_essence");
            var pill=Gear.item(mob.frost()?"glacial_pill":"solar_pill");
            var blade=Gear.item(mob.frost()?"glacier_dragon_sword":"sundering_sword");
            int pills=0,blades=0;
            for(long i=1;i<=4096;i++){
                boolean gold=false,material=false;
                for(var stack:loot.generateLoot(params,i)){
                    if(stack.isOf(herb))material=stack.getCount()>=2&&stack.getCount()<=4;
                    if(stack.isOf(Gear.item("gold_tael")))gold=stack.getCount()==1;
                    if(stack.isOf(pill))pills++;
                    if(stack.isOf(blade))blades++;
                }
                ctx.assertTrue(gold&&material,"missing guaranteed loot "+key);
            }
            System.out.println("CHAMPION_LOOT "+key+" 4096 "+pills+" "+blades);
            ctx.assertTrue(pills>=1228&&pills<=1639&&blades>=164&&blades<=328,key+" drop rate");
        }
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void equipmentRules(TestContext ctx){
        var w=ctx.getWorld();var hand=net.minecraft.util.Hand.MAIN_HAND;
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Arms"));
        var d=Wuxia.get(p).data;d.choose(4);d.books=16;
        int count=0;var kinds=java.util.EnumSet.noneOf(Grip.class);
        for(var item:Gear.ALL.values()){
            if(!(item instanceof Gear g)||g.spec==null)continue;
            var stack=item.getDefaultStack();var grip=Grip.of(stack);
            ctx.assertTrue(grip!=null&&stack.getMaxDamage()==grip.durability&&stack.isIn(grip.tag),"grip and component "+g.key);
            kinds.add(grip);count++;
        }
        ctx.assertTrue(count==57&&kinds.size()==10,"all groups");
        var star=Gear.item("shuriken").getDefaultStack();
        p.setStackInHand(hand,star);star.setDamage(99);
        var s=Wuxia.get(p);
        Combat.cast(p,((Gear)star.getItem()).spec);
        ctx.assertTrue(star.getCount()==1&&Grip.empty(star)&&s.bolts[0]!=null,"last shot keeps item");
        int before=d.qi;d.attackEnd=0;
        Combat.cast(p,((Gear)star.getItem()).spec);
        ctx.assertTrue(d.qi==before&&d.attackEnd==0,"empty clip");
        p.getInventory().setStack(2,net.minecraft.item.Items.IRON_INGOT.getDefaultStack());p.setSneaking(true);
        star.use(w,p,hand);p.setSneaking(false);
        ctx.assertTrue(star.getDamage()==0&&p.getInventory().count(net.minecraft.item.Items.IRON_INGOT)==0,"reload");
        var paper=Gear.item("fire_talisman").getDefaultStack();
        p.setStackInHand(hand,paper);Grip.spend(p,1,false);ctx.assertTrue(paper.getDamage()==0,"free paper melee");
        Grip.spend(p,1,true);ctx.assertTrue(paper.getDamage()==1,"seal wear");
        var meal=Gear.item("dumpling").getDefaultStack();
        p.setStackInHand(hand,meal);p.setHealth(5);meal.use(w,p,hand);
        ctx.assertTrue(p.isUsingItem()&&meal.getCount()==1&&p.getHealth()==5,"no instant eat");
        p.stopUsingItem();ctx.assertTrue(meal.getCount()==1&&p.getHealth()==5,"cancelled bite");
        meal.finishUsing(w,p);
        ctx.assertTrue(meal.isEmpty()&&p.getHealth()==9,"food completion");
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void dualContact(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Twin"));
        p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(2,1,1)),0,0);
        var s=Wuxia.get(p);s.data.choose(1);
        var weapon=Gear.item("twin_swords").getDefaultStack();p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,weapon);
        var e=Actors.ENEMIES.get("bandit_warrior").create(w);
        e.setPosition(p.getPos().add(0,0,2));e.setAiDisabled(true);w.spawnEntity(e);
        long now=Wuxia.clock(p);float hp=e.getHealth();s.kata.begin(p);s.kata.tick(p,now+3);
        ctx.assertTrue(e.getHealth()==hp,"windup");
        s.kata.tick(p,now+4);float first=e.getHealth();
        ctx.assertTrue(first<hp&&weapon.getDamage()==1,"right edge");
        s.kata.tick(p,now+6);
        ctx.assertTrue(e.getHealth()<first&&weapon.getDamage()==1,"left edge with one durability");
        e.discard();Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void cancelCombat(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Cancel"));
        p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(2,1,1)),0,0);
        var s=Wuxia.get(p);s.data.choose(1);
        var weapon=Gear.item("twin_swords").getDefaultStack();
        p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,weapon);
        var mob=Actors.ENEMIES.get("bandit_warrior").create(w);
        mob.setPosition(p.getPos().add(0,0,2));mob.setAiDisabled(true);w.spawnEntity(mob);
        float hp=mob.getHealth();
        long now=Wuxia.clock(p);
        s.kata.begin(p);s.kata.cancel();
        s.kata.tick(p,now+4);s.kata.tick(p,now+6);
        ctx.assertTrue(mob.getHealth()==hp&&weapon.getDamage()==0,"cancelled combo");
        var paper=(Gear)Gear.item("binding_talisman");
        TalismanType.attach(p,paper.technique,paper.spec,8,TalismanType.Contact.body(p,mob));
        ctx.assertTrue(s.seal!=null,"mark on body");
        mob.discard();
        ctx.assertTrue(!s.seal.tick(p),"end mark on removed body");
        var path=new Combat.PathCheck(p);
        var box=p.getBoundingBox();
        ctx.assertTrue(path.loaded(box)&&path.loaded(box),"loaded and cached");
        var far=box.offset(100000,0,100000);
        ctx.assertTrue(!path.loaded(far)&&!path.loaded(far)&&path.loaded(box),"no forced terrain load or false cache hit");
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void contracts(TestContext ctx){
        var w=ctx.getWorld();var regs=w.getRegistryManager();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Pilgrim"));
        var d=Wuxia.get(p).data;var j=d.journal;
        ctx.assertTrue(Journal.act(p,"take",1)==0&&d.choose(1),"choose a discipline first");
        ctx.assertTrue(Journal.act(p,"take",1)==1&&Journal.act(p,"take",3)==0,"one active contract");
        ctx.assertTrue(Journal.act(p,"claim",1)==0&&Journal.act(p,"cancel",1)==1,"no early rewards");
        var bandit=Actors.ENEMIES.get("bandit_warrior").create(w);
        Journal.killed(bandit,p);
        ctx.assertTrue(j.count==0&&Journal.act(p,"take",1)==1,"optional");
        for(int i=0;i<5;i++)Journal.killed(bandit,p);
        ctx.assertTrue(j.count==4&&Journal.act(p,"cancel",1)==0,"cap");
        ctx.assertTrue(Journal.act(p,"claim",1)==1&&Journal.act(p,"claim",1)==0&&Journal.act(p,"take",1)==0,"cooldown");
        ctx.assertTrue(p.getInventory().count(Gear.item("silver_tael"))==4&&d.contribution==2&&d.xp==12,"single payout");
        Journal.act(p,"take",2);
        for(int i=0;i<599;i++)j.focus(p);
        ctx.assertTrue(j.count==29&&Journal.act(p,"claim",2)==0,"meditation time");
        j.focus(p);
        ctx.assertTrue(Journal.act(p,"claim",2)==1&&Journal.act(p,"take",3)==1,"meditation");
        j.visit(p,6);j.visit(p,6);
        var copy=Profile.read(d.writeNbt(new NbtCompound(),regs),regs).journal;
        ctx.assertTrue(copy.active==3&&copy.count==1&&copy.visited==64&&copy.cooldown[0]==Wuxia.clock(p)+24000,"restore");
        j.visit(p,7);
        ctx.assertTrue(Journal.act(p,"claim",3)==1&&p.getInventory().count(Gear.item("gold_tael"))==1,"two distinct shrines");
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void districtQuests(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Wayfarer"));
        var d=Wuxia.get(p).data;var j=d.journal;d.choose(1);
        for(int id=6;id<=9;id++){
            var job=Journal.Job.byId(id);
            ctx.assertTrue(Journal.act(p,"take",id)==1&&Journal.act(p,"claim",id)==0,"request "+id);
            if(id==6){j.visit(p,1);ctx.assertTrue(j.count==0,"wrong village");j.visit(p,7);}
            else if(id<9){
                var target=Actors.ENEMIES.get(id==7?"scarlet_regent":"frost_warden").create(w);
                Journal.killed(target,null);ctx.assertTrue(j.count==0,"unattributed death");
                Journal.killed(target,p);
            }else{
                for(int i=0;i<7;i++){j.visit(p,i);j.visit(p,i);}
                var saved=Profile.read(d.writeNbt(new NbtCompound(),w.getRegistryManager()),w.getRegistryManager()).journal;
                ctx.assertTrue(saved.count==7&&saved.visited==127,"distinct locations after save");
                j.visit(p,7);
            }
            int old=p.getInventory().count(Gear.item(job.item));
            ctx.assertTrue(j.snapshot(p,Wuxia.clock(p)).count()==job.target&&Journal.act(p,"claim",id)==1,"claim "+id);
            ctx.assertTrue(p.getInventory().count(Gear.item(job.item))==old+job.amount&&Journal.act(p,"claim",id)==0&&Journal.act(p,"take",id)==0,"no duplicate reward "+id);
        }
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void mastery(TestContext ctx){
        var w=ctx.getWorld();var regs=w.getRegistryManager();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Pupil"));
        var d=Wuxia.get(p).data;var j=d.journal;d.choose(1);
        var spec=((Gear)Gear.item("heaven_sword")).spec;
        var other=((Gear)Gear.item("qinggang_sword")).spec;
        var dummy=Actors.FRIENDS.get("training_dummy").create(w);
        var hostile=Actors.ENEMIES.get("bandit_warrior").create(w);
        Journal.act(p,"take",4);
        j.weapons.put("heaven_sword",10);
        j.practice(p,dummy,spec);
        ctx.assertTrue(j.score("heaven_sword")==10&&j.count==0&&j.factor(other)==1,"dummy cap");
        float damage=Combat.power(p,spec,10,false);
        ctx.assertTrue(Math.abs(damage-10.2)<.001,"rank bonus");
        var trained=Profile.read(d.writeNbt(new NbtCompound(),regs),regs).journal;
        trained.practice(p,hostile,spec);trained.practice(p,hostile,spec);
        ctx.assertTrue(trained.score("heaven_sword")==11&&trained.count==1,"one hit per window");
        j.weapons.put("heaven_sword",999);j.weapons.put("invalid",42);
        var capped=Profile.read(d.writeNbt(new NbtCompound(),regs),regs).journal;
        ctx.assertTrue(capped.score("heaven_sword")==300&&capped.score("invalid")==0&&Math.abs(capped.factor(spec)-1.1)<.001,"max rank");
        for(var job:Journal.JOBS)ctx.assertTrue(Gear.item(job.item)!=null,"registered reward "+job);
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void directionalGuard(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Guard"));
        var mob=net.minecraft.entity.EntityType.ZOMBIE.create(w);
        var state=Wuxia.get(p);
        p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(1,1,1)),0,0);
        p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,new net.minecraft.item.ItemStack(Gear.item("vajra_gauntlet")));
        p.getMainHandStack().use(w,p,net.minecraft.util.Hand.MAIN_HAND);
        ctx.assertTrue(Gear.guarding(p),"use starts guard");
        mob.setPosition(p.getPos().add(0,0,-2));
        ctx.assertTrue(!Combat.guard(p,w.getDamageSources().mobAttack(mob),4),"exposed rear");
        mob.setPosition(p.getPos().add(0,0,2));
        ctx.assertTrue(Combat.guard(p,w.getDamageSources().mobAttack(mob),4)&&state.data.qi==54,"frontal parry");
        ctx.assertTrue(!Combat.guard(p,w.getDamageSources().mobAttack(mob),4),"parry cooldown");
        state.nextGuard=0;state.data.energy(5);
        ctx.assertTrue(!Combat.guard(p,w.getDamageSources().mobAttack(mob),4),"guard cost");
        p.stopUsingItem();ctx.assertTrue(!Gear.guarding(p),"released");
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void gearAndMovement(TestContext ctx){
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(ctx.getWorld());
        p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(1,1,1)),0,0);
        var s=Wuxia.get(p);
        s.data.school=1;s.data.books=2;s.data.attackEnd=0;s.data.energy(60);
        p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,new net.minecraft.item.ItemStack(Gear.item("xuanming_sword")));
        var g=(Gear)p.getMainHandStack().getItem();
        Combat.cast(p,g.spec);
        ctx.assertTrue(s.data.qi==48 && s.bolts[0]!=null,"frost qi");
        Combat.cast(p,g.spec);
        ctx.assertTrue(s.data.qi==48 && s.bolts[1]==null,"cooldown");
        for(int i=0;i<4;i++){s.data.attackEnd=0;Combat.cast(p,g.spec);}
        ctx.assertTrue(s.data.qi==24 && s.bolts[2]!=null,"3-owner cap");
        for(int i=0;i<=Bolt.MAX_AGE;i++)s.step(p,Wuxia.clock(p));
        ctx.assertTrue(s.bolts[0]==null,"projectile retirement");
        s.data.energy(0);s.data.attackEnd=0;Combat.cast(p,g.spec);
        ctx.assertTrue(s.bolts[0]==null,"cannot fire on empty");
        Wuxia.ONLINE.remove(p.getUuid());
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void partyAndGear(TestContext ctx){
        var w=ctx.getWorld();
        var a=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Host"));
        var b=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Member"));
        Social.execute(a,"party","create");
        Social.invites.put(b.getUuid(),new Social.Request(a.getUuid(),false,Wuxia.clock(b)+1200));
        Social.execute(b,"party","accept");
        ctx.assertTrue(Social.allies(a,b),"party acceptance");
        Social.execute(a,"party","leave");
        ctx.assertTrue(!Social.allies(a,b)&&Social.parties.get(b.getUuid()).getFirst().equals(b.getUuid()),"succession");
        Social.leave(b.getUuid());
        var mods=Gear.item("qianzhi_boots").getComponents().get(net.minecraft.component.DataComponentTypes.ATTRIBUTE_MODIFIERS);
        ctx.assertTrue(mods!=null&&mods.modifiers().size()==3,"boot attributes");
        var scan=new Hint.Search(1,false,a);
        var points=new java.util.HashSet<BlockPos>();
        for(int i=0;i<81;i++)points.add(scan.next());
        ctx.assertTrue(points.size()==81 && scan.spacing==768,"bounded spiral");
        Wuxia.ONLINE.remove(a.getUuid());Wuxia.ONLINE.remove(b.getUuid());
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void allTemplates(TestContext ctx){
        var world=ctx.getWorld();int count=0;
        for(var id:world.getRegistryManager().get(RegistryKeys.STRUCTURE).getIds()){
            if(!id.getNamespace().equals("wuxia_rpg"))continue;
            var nbt=world.getStructureTemplateManager().getTemplate(id).orElseThrow();
            ctx.assertTrue(nbt.getSize().getX()>0,id.toString());
            count++;
        }
        ctx.assertTrue(count==46,"all sites");
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void persistence(TestContext ctx){
        var d=new Profile();var regs=ctx.getWorld().getRegistryManager();
        ctx.assertTrue(d.writeNbt(new NbtCompound(),regs).isEmpty(),"defaults");
        d.energy(60);ctx.assertTrue(!d.isDirty(),"energy no-op");
        ctx.assertTrue(d.choose(1)&&!d.choose(2)&&!d.join(2)&&d.join(1)&&!d.join(1),"one choice and matching sect");
        d.energy(45);d.setDirty(false);d.energy(45);ctx.assertTrue(!d.isDirty(),"dirty");
        var spot=new Profile.Spot("minecraft:overworld",BlockPos.ORIGIN.asLong());
        d.remember("home",spot);d.setDirty(false);d.remember("home",spot);
        ctx.assertTrue(!d.isDirty(),"marker no-op");
        var copy=Profile.read(d.writeNbt(new NbtCompound(),regs),regs);
        ctx.assertTrue(copy.qi==45&&copy.school==1&&copy.sect==1&&spot.equals(copy.spots.get("home")),"roundtrip");
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void training(TestContext ctx){
        var d=new Profile();d.gain(12);
        ctx.assertTrue(!d.train(0)&&d.choose(1)&&d.train(0),"spent only after choosing");
        d.setDirty(false);
        ctx.assertTrue(!d.train(0)&&!d.train(3)&&!d.train(-1)&&!d.isDirty(),"invalid training");
        d.gain(238);
        ctx.assertTrue(d.train(0)&&!d.train(0)&&d.train(1)&&d.train(2)&&d.train(2)&&!d.train(1),"tier and point caps");
        var regs=ctx.getWorld().getRegistryManager();
        var n=d.writeNbt(new NbtCompound(),regs);var copy=Profile.read(n,regs);
        var h=new Wire.Hud(60,210,250,1,0,0,0,0,1|(copy.skills<<1));
        ctx.assertTrue(h.skills()==d.skills&&Profile.dashCost(h.skills())==11&&Profile.points(250,d.skills)==0,"profile and HUD");
        n.putInt("u",3);ctx.assertTrue(Profile.read(n,regs).skills==0,"bad tier");
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void recovery(TestContext ctx){
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(ctx.getWorld(),new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Potion"));
        var d=Wuxia.get(p).data;d.choose(1);
        var hp=new net.minecraft.item.ItemStack(Gear.item("wound_ointment"),2);
        var qi=new net.minecraft.item.ItemStack(Gear.item("clear_mind_pill"),2);
        hp.set(net.minecraft.component.DataComponentTypes.CUSTOM_NAME,net.minecraft.text.Text.literal("Test"));
        p.getInventory().setStack(1,hp);p.getInventory().setStack(2,qi);
        Gear.quick(p,7);Gear.quick(p,8);Gear.quick(p,14);
        ctx.assertTrue(hp.getCount()==2&&qi.getCount()==2,"no waste");
        d.energy(5);p.setHealth(5);Gear.quick(p,14);
        ctx.assertTrue(p.getHealth()==13&&hp.getCount()==1&&d.qi==5,"critical HP");
        Gear.quick(p,14);Gear.quick(p,14);
        ctx.assertTrue(d.qi==40&&hp.getCount()==1&&qi.getCount()==1,"fallback and cooldown");
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void palm(TestContext ctx){
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(ctx.getWorld(),new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Palm"));
        var s=Wuxia.get(p);s.data.choose(2);p.setHealth(20);
        Combat.cast(p,Combat.PALM);ctx.assertTrue(s.bolts[0]==null,"locked palm");
        s.data.books=128;p.setHealth(2);Combat.cast(p,Combat.PALM);
        ctx.assertTrue(s.bolts[0]==null&&s.data.qi==60,"avoid lethal cost");
        p.setHealth(20);Combat.cast(p,Combat.PALM);Combat.cast(p,Combat.PALM);
        ctx.assertTrue(s.bolts[0]!=null&&s.bolts[1]==null&&p.getHealth()==18&&s.data.qi==42,"palm cost and cooldown");
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void loadout(TestContext ctx){
        var d=new Profile();d.choose(1);
        ctx.assertTrue(!d.equip(0,10),"unknown art");
        d.books=(1<<10)|(1<<11)|(1<<8)|(1<<9)|(1<<14);
        ctx.assertTrue(!d.equip(0,10),"requires sword foundation");
        d.books|=2;
        ctx.assertTrue(!d.equip(0,11)&&!d.equip(2,10)&&!d.equip(0,8)&&!d.equip(3,10),"validation");
        ctx.assertTrue(d.equip(0,10)&&d.equip(1,10)&&Arts.at(d.slots,0)==0,"move between slots");
        ctx.assertTrue(d.equip(0,14)&&d.equip(2,9)&&d.dashCost()==12,"passive");
        var regs=ctx.getWorld().getRegistryManager();
        var n=d.writeNbt(new NbtCompound(),regs);
        ctx.assertTrue(Profile.read(n,regs).slots==d.slots,"loadout round trip");
        n.putInt("arts",0x3ffff);
        ctx.assertTrue(Profile.read(n,regs).slots==0,"invalid saved arts");
        n.remove("arts");
        var old=Profile.read(n,regs);
        ctx.assertTrue(old.slots==0&&old.books==d.books&&old.school==1,"legacy profile");
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void equippedArts(TestContext ctx){
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(ctx.getWorld(),new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Rain"));
        var s=Wuxia.get(p);var d=s.data;d.choose(4);d.books=(1<<4)|(1<<13)|(1<<14)|(1<<15);
        d.equip(0,13);d.equip(1,14);
        Arts.cast(p,s,0);Arts.cast(p,s,1);
        ctx.assertTrue(d.qi==60,"no use without weapon or missing HP");
        p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,Gear.item("lotus_dart").getDefaultStack());
        Arts.cast(p,s,0);
        ctx.assertTrue(d.qi==46&&s.bolts[2]!=null,"three needles");
        p.setHealth(5);Arts.cast(p,s,1);
        ctx.assertTrue(p.getHealth()==5&&d.qi==46,"shared cooldown");
        d.attackEnd=0;Arts.cast(p,s,1);
        ctx.assertTrue(p.getHealth()==11&&d.qi==24,"healing");
        d.attackEnd=0;d.equip(1,15);Arts.cast(p,s,1);
        ctx.assertTrue(d.qi==5&&p.hasStatusEffect(net.minecraft.entity.effect.StatusEffects.RESISTANCE),"iron skin");
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void constitution(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Ticket"));
        var d=Wuxia.get(p).data;
        var tickets=Gear.item("constitution_ticket");
        p.getInventory().setStack(1,new net.minecraft.item.ItemStack(tickets,4));
        Gear.drawTraits(p);
        ctx.assertTrue(p.getInventory().count(tickets)==4&&d.choices==0,"no partial spend");
        p.getInventory().setStack(2,tickets.getDefaultStack());
        Gear.drawTraits(p);
        int offered=d.choices;
        ctx.assertTrue(p.getInventory().count(tickets)==0&&Integer.bitCount(offered)==5,"5 distinct draws");
        var regs=w.getRegistryManager();var copy=Profile.read(d.writeNbt(new NbtCompound(),regs),regs);
        int first=Integer.lowestOneBit(offered),pair=first|Integer.lowestOneBit(offered^first);
        ctx.assertTrue(copy.choices==offered&&!copy.pick(first)&&!copy.pick(255^offered)&&copy.pick(pair)&&!copy.pick(pair),"locked pair");
        copy.choose(5);copy.join(9);copy.books=(1L<<34)|(1L<<33)|(1L<<32);
        ctx.assertTrue(copy.equip(0,32)&&copy.equip(2,33),"taoist loadout");
        copy.spirit(7);copy.blessings=7;
        var saved=Profile.read(copy.writeNbt(new NbtCompound(),regs),regs);
        ctx.assertTrue(saved.traits==pair&&saved.choices==0&&saved.passive()==33&&saved.spirit==7&&saved.blessings==7,"saved spirits");
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void weaponDamage(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Techniques"));
        p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(2,1,1)),0,0);
        var s=Wuxia.get(p);var d=s.data;
        int tested=0;
        for(var item:Gear.ALL.values()){
            if(!(item instanceof Gear g)||g.spec==null||g.technique.effect==Technique.Effect.SEAL)continue;
            var mob=Actors.ENEMIES.get("bandit_warrior").create(w);
            mob.setPosition(p.getPos().add(0,0,1.8));w.spawnEntity(mob);
            float start=mob.getHealth();
            d.school=g.spec.type();d.books=1L<<Arts.foundation(d.school);d.attackEnd=0;d.xp=0;
            d.energy(60);d.spirit(40);
            p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,g.getDefaultStack());
            Combat.cast(p,g.spec);
            for(int i=0;i<5;i++){
                for(int b=0;b<s.bolts.length;b++)if(s.bolts[b]!=null&&!s.bolts[b].tick(p,s))s.bolts[b]=null;
            }
            float delta=start-mob.getHealth();
            float base=g.spec.power()+(d.school==3?4:0);
            ctx.assertTrue(delta>=base-.01&&delta<=base*g.spec.mult()+.02,"weapon "+g.key+" damage "+delta+" base "+base);
            ctx.assertTrue(d.school==5?d.spirit<40&&d.qi==60:d.spirit==40&&d.qi<60,g.key+" resource");
            if(g.key.equals("bamboo_sword"))ctx.assertTrue(mob.hasStatusEffect(net.minecraft.entity.effect.StatusEffects.SLOWNESS),"bamboo snare");
            if(g.key.equals("sunset_saber"))ctx.assertTrue(mob.isOnFire(),"sunset burn");
            if(g.key.equals("poison_needle"))ctx.assertTrue(mob.hasStatusEffect(net.minecraft.entity.effect.StatusEffects.POISON),"poison");
            if(g.spec.cold())ctx.assertTrue(mob.hasStatusEffect(net.minecraft.entity.effect.StatusEffects.SLOWNESS),"frost");
            System.out.println("DAMAGE_OK "+g.key+" "+delta);
            java.util.Arrays.fill(s.bolts,null);mob.discard();tested++;
        }
        long weapons=Gear.ALL.values().stream().filter(item->item instanceof Gear g&&g.spec!=null).count();
        ctx.assertTrue(tested>=49&&tested+TalismanType.values().length==weapons,"weapon coverage "+tested+"/"+weapons);
        var unique=java.util.EnumSet.noneOf(kr.wuxia.effect.MurimEffectType.class);
        for(var item:Gear.ALL.values())if(item instanceof Gear g&&g.spec!=null)
            ctx.assertTrue(unique.add(g.technique.fx),"shared weapon effect "+g.key);
        var poisoned=Actors.ENEMIES.get("bandit_warrior").create(w);
        poisoned.setPosition(p.getPos().add(0,0,1.8));w.spawnEntity(poisoned);
        poisoned.addStatusEffect(new net.minecraft.entity.effect.StatusEffectInstance(net.minecraft.entity.effect.StatusEffects.POISON,60,0));
        d.school=4;d.books=16;d.attackEnd=0;d.xp=0;
        var lotus=(Gear)Gear.item("lotus_dart");
        p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,lotus.getDefaultStack());
        Combat.cast(p,lotus.spec);
        for(int i=0;i<3;i++)for(var b:s.bolts)if(b!=null)b.tick(p,s);
        ctx.assertTrue(poisoned.getMaxHealth()-poisoned.getHealth()>=9,"venom bonus on pre-poisoned enemy");
        poisoned.discard();
        var wall=p.getBlockPos().add(0,1,1);
        w.setBlockState(wall,net.minecraft.block.Blocks.STONE.getDefaultState());
        var protectedMob=Actors.ENEMIES.get("bandit_warrior").create(w);
        protectedMob.setPosition(p.getPos().add(0,0,2.8));w.spawnEntity(protectedMob);
        var bolt=new Bolt(p,((Gear)Gear.item("qinggang_sword")).spec);
        for(int i=0;i<6;i++)bolt.tick(p,s);
        ctx.assertTrue(protectedMob.getHealth()==protectedMob.getMaxHealth(),"no damage through wall");
        w.removeBlock(wall,false);protectedMob.discard();
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void sectDamage(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Sect"));
        p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(2,1,1)),0,0);
        var s=Wuxia.get(p);var d=s.data;
        for(int sect=1;sect<=12;sect++){
            int school=Wuxia.lineage(sect),book=Arts.secret(sect);
            p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(2,1,1)),0,0);
            d.school=school;d.sect=0;d.books=(1L<<Arts.foundation(school))|(3L<<book);d.slots=0;
            ctx.assertTrue(!d.equip(0,book)&&d.join(sect)&&d.equip(0,book)&&d.equip(2,book+1),"sect "+sect);
            p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,Gear.item(Wuxia.START[school]).getDefaultStack());
            var mob=Actors.ENEMIES.get("bandit_warrior").create(w);
            mob.setPosition(p.getPos().add(0,0,1.8));w.spawnEntity(mob);
            d.attackEnd=0;d.energy(60);d.spirit(40);
            Arts.cast(p,s,0);
            for(int b=0;b<s.bolts.length;b++)if(s.bolts[b]!=null)for(int tick=0;tick<4;tick++)s.bolts[b].tick(p,s);
            ctx.assertTrue(mob.getHealth()<mob.getMaxHealth()&&d.attackEnd>Wuxia.clock(p),"sect hit "+sect);
            if(sect==4)ctx.assertTrue(mob.getStatusEffect(net.minecraft.entity.effect.StatusEffects.POISON).getAmplifier()==1,"venom synergy");
            System.out.println("SECT_OK "+sect+" "+(mob.getMaxHealth()-mob.getHealth()));
            java.util.Arrays.fill(s.bolts,null);mob.discard();
        }
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void fieldTraining(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Field"));
        p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(2,1,1)),0,0);
        var s=Wuxia.get(p);var d=s.data;
        for(int school=1;school<=4;school++){
            int id=school+9;
            d.school=school;d.books=(1L<<school)|(1L<<id);d.attackEnd=0;d.energy(60);
            p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,Gear.item(Wuxia.START[school]).getDefaultStack());
            ctx.assertTrue(d.equip(0,id),"equip school art");
            var mob=Actors.ENEMIES.get("bandit_warrior").create(w);
            mob.setPosition(p.getPos().add(0,0,1.8));w.spawnEntity(mob);
            Arts.cast(p,s,0);
            for(var b:s.bolts)if(b!=null)for(int tick=0;tick<4;tick++)b.tick(p,s);
            ctx.assertTrue(mob.getHealth()<mob.getMaxHealth()&&d.qi==60-Arts.get(id).cost(),"school art "+school);
            System.out.println("ART_OK "+id+" "+(mob.getMaxHealth()-mob.getHealth()));
            mob.discard();java.util.Arrays.fill(s.bolts,null);
        }
        for(int site=10;site<=12;site++){
            var altar=Relics.altar;
            var state=altar.getDefaultState().with(Relics.SCHOOL,site);
            altar.onUse(state,w,p.getBlockPos(),p,null);
            altar.onUse(state,w,p.getBlockPos(),p,null);
        }
        ctx.assertTrue(d.blessings==7&&d.spiritCap()==60&&d.spirit==60,"one boon per landscape");
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void fullMap(TestContext ctx){
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(ctx.getWorld(),new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Home"));
        var d=Wuxia.get(p).data;
        for(String k:Hint.POINTS)d.remember(k,Social.point(p));
        ctx.assertTrue(!Hint.request(p,0)&&!Hint.queue.containsKey(p.getUuid()),"no duplicate scroll search");
        for(int i=d.spots.size();i<64;i++)Social.execute(p,"sethome","h"+i);
        ctx.assertTrue(Social.execute(p,"homes","")==1&&Social.execute(p,"sethome","full")==0,"home limit");
        ctx.assertTrue(Social.execute(p,"delhome","missing")==0&&Social.execute(p,"sethome","h63")==1,"existing only");
        ctx.assertTrue(d.remember("back",Social.point(p))&&d.spots.size()==65,"reserved return");
        var regs=ctx.getWorld().getRegistryManager();
        ctx.assertTrue(Profile.read(d.writeNbt(new NbtCompound(),regs),regs).spots.size()==65,"return roundtrip");
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void regionalClimate(TestContext ctx){
        var w=ctx.getWorld();
        var source=w.getChunkManager().getChunkGenerator().getBiomeSource();
        var list=w.getRegistryManager().get(RegistryKeys.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST).get(net.minecraft.util.Identifier.ofVanilla("overworld"));
        var biomes=list.getEntries().getEntries().stream().map(pair->pair.getSecond()).distinct().toList();
        System.out.println("CLIMATE source="+source.getClass()+" size="+biomes.size());
        for(var r:Region.ALL){
            boolean present=biomes.stream().anyMatch(b->b.matchesKey(r.key));
            System.out.println("CLIMATE "+r.key.getValue()+" "+present);
            ctx.assertTrue(present,"missing from overworld "+r.key);
        }
        ctx.assertTrue(biomes.stream().anyMatch(b->b.matchesKey(net.minecraft.world.biome.BiomeKeys.PLAINS)),"lost vanilla plains");
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void elderMarket(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Pupil"));
        p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(1,1,1)),0,0);
        var inv=p.getInventory();
        for(var r:Region.ALL){
            int route=Market.TOWNS.length+r.ordinal();
            var npc=Actors.FRIENDS.get("sect_master_npc").create(w);
            npc.school=101+route;npc.setPosition(p.getPos().add(0,0,2));w.spawnEntity(npc);
            var offers=Market.offers(route,false);
            ctx.assertTrue(offers.size()==7&&Market.offers(route,true).isEmpty()&&Hint.POINTS[Market.FIRST_SITE+route].equals(r.village),"route "+route);
            Market.open(p,npc,false);
            ctx.assertTrue(!Market.purchase(p,7)&&!Market.purchase(p,-1),"elder invalid index");
            for(int i=0;i<offers.size();i++){
                var row=offers.get(i);
                var currency=Gear.item(row.currency());
                inv.clear();
                inv.setStack(1,new net.minecraft.item.ItemStack(currency,row.price()-1));
                ctx.assertTrue(!Market.purchase(p,i)&&inv.count(currency)==row.price()-1,"insufficient funds");
                inv.setStack(1,new net.minecraft.item.ItemStack(currency,row.price()+1));
                npc.setPosition(p.getPos().add(0,0,8));
                ctx.assertTrue(!Market.purchase(p,i)&&inv.count(currency)==row.price()+1,"out of reach");
                npc.setPosition(p.getPos().add(0,0,2));
                for(int slot=0;slot<36;slot++)if(slot!=1)inv.setStack(slot,new net.minecraft.item.ItemStack(net.minecraft.item.Items.STONE,64));
                ctx.assertTrue(!Market.purchase(p,i)&&inv.count(currency)==row.price()+1,"no room");
                inv.removeStack(0);
                ctx.assertTrue(Market.purchase(p,i)&&inv.count(currency)==1&&inv.count(row.product().getItem())==1,row.item());
                if(i>=3)ctx.assertTrue(inv.getStack(0).get(Manual.DATA).equals(new Manual(Manual.number(r.books.get(i-3)),0)),"elder grade");
            }
            npc.discard();
            ctx.assertTrue(!Market.purchase(p,0),"removed elder");
            System.out.println("ELDER_OK "+r+" "+offers.size());
        }
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void trade(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Buyer"));
        p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(1,1,1)),0,0);
        var inv=p.getInventory();
        int total=0;
        for(int region=0;region<Market.TOWNS.length;region++)for(boolean forge:new boolean[]{false,true}){
            var npc=Actors.FRIENDS.get(forge?"blacksmith_npc":"wuxia_merchant_npc").create(w);
            npc.school=101+region;npc.setPosition(p.getPos().add(0,0,2));w.spawnEntity(npc);
            Market.open(p,npc,forge);
            var offers=Market.offers(region,forge);
            ctx.assertTrue(!Market.purchase(p,7)&&!Market.purchase(p,-1),"bad index");
            for(int i=0;i<offers.size();i++){
                var row=offers.get(i);
                var currency=Gear.item(row.currency());
                inv.clear();
                ctx.assertTrue(!Market.purchase(p,i),"insufficient funds");
                inv.setStack(1,new net.minecraft.item.ItemStack(currency,row.price()+1));
                npc.setPosition(p.getPos().add(0,0,8));
                ctx.assertTrue(!Market.purchase(p,i)&&inv.count(currency)==row.price()+1,"out of reach");
                npc.setPosition(p.getPos().add(0,0,2));
                ctx.assertTrue(Market.purchase(p,i)&&inv.count(currency)==1&&inv.count(Gear.item(row.item()))==1,row.item());
                total++;
            }
            npc.discard();
        }
        ctx.assertTrue(total==70,"regional price lists");
        System.out.println("TRADE_OK "+total);
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void wildIngredients(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Forager"));
        var pos=ctx.getAbsolutePos(new BlockPos(1,1,1));
        for(var r:Region.ALL){
            var block=RegionalFlora.HERBS.get(r);
            var drops=net.minecraft.block.Block.getDroppedStacks(block.getDefaultState(),w,pos,null,p,net.minecraft.item.ItemStack.EMPTY);
            ctx.assertTrue(drops.size()==1&&drops.getFirst().isOf(Gear.item(r.herb)),"ingredient "+r);
        }
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void sectChests(TestContext ctx){
        var w=ctx.getWorld();
        var params=new net.minecraft.loot.context.LootContextParameterSet.Builder(w)
            .add(net.minecraft.loot.context.LootContextParameters.ORIGIN,net.minecraft.util.math.Vec3d.ZERO)
            .build(net.minecraft.loot.context.LootContextTypes.CHEST);
        String[][] sites={{"huashan_sect"},{"demonic_citadel"},{"north_palace","ice_cavern"},{"inn"}};
        for(var r:Region.ALL){
            var names=new java.util.ArrayList<>(java.util.List.of(sites[r.ordinal()]));
            names.add(r.village);
            for(String name:names){
                var key=RegistryKey.of(RegistryKeys.LOOT_TABLE,Wuxia.id("chests/"+name));
                var table=w.getServer().getReloadableRegistries().getLootTable(key);
                int manuals=0;
                for(long seed=1;seed<=2000;seed++){
                    int herbs=0,books=0;
                    for(var stack:table.generateLoot(params,seed)){
                        var item=Registries.ITEM.getId(stack.getItem()).getPath();
                        if(item.equals(r.herb))herbs+=stack.getCount();
                        if(item.endsWith("_manual")){
                            var m=stack.get(Manual.DATA);
                            ctx.assertTrue(r.books.contains(item)&&m!=null&&m.art()==Manual.number(item),"foreign book "+name+" "+item);
                            books++;manuals++;
                        }
                        for(var other:Region.ALL)if(other!=r)ctx.assertTrue(!item.equals(other.herb)&&!item.equals(other.secondary),"foreign ingredient "+name);
                    }
                    ctx.assertTrue(books<=1&&herbs>=1&&herbs<=3,"chest "+name);
                }
                ctx.assertTrue(manuals>10&&manuals<90,"unexpected rates "+name+" "+manuals);
                System.out.println("SECT_CHEST "+name+" "+manuals);
            }
        }
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void wildChests(TestContext ctx){
        var w=ctx.getWorld();
        var params=new net.minecraft.loot.context.LootContextParameterSet.Builder(w)
            .add(net.minecraft.loot.context.LootContextParameters.ORIGIN,net.minecraft.util.math.Vec3d.ZERO)
            .build(net.minecraft.loot.context.LootContextTypes.CHEST);
        var names=new java.util.TreeSet<>(WildLoot.CAVES);
        names.addAll(WildLoot.WILD);names.add("village/village_plains_house");
        int totalBooks=0;
        for(String name:names){
            var key=RegistryKey.of(RegistryKeys.LOOT_TABLE,net.minecraft.util.Identifier.ofVanilla("chests/"+name));
            var loot=w.getServer().getReloadableRegistries().getLootTable(key);
            int pills=0,manuals=0,coins=0,vanilla=0;
            for(int seed=1;seed<=400;seed++){
                for(var stack:loot.generateLoot(params,(long)seed)){
                    var id=Registries.ITEM.getId(stack.getItem());
                    if(!id.getNamespace().equals("wuxia_rpg")){vanilla++;continue;}
                    switch(id.getPath()){
                        case "clear_mind_pill","immortal_elixir","dragon_blood_pill","immortal_pill"->pills++;
                        case "basic_qi_manual","martial_manual","step_swiftness_manual","snow_arc_manual","ember_wheel_manual",
                             "lion_roar_manual","jade_rain_manual","spring_breath_manual","iron_skin_manual","whirlwind_manual"->{
                            var m=stack.get(Manual.DATA);
                            ctx.assertTrue(m!=null&&m.art()==Manual.number(id.getPath()),"manual data "+id);
                            manuals++;totalBooks++;
                        }
                        case "copper_coin"->{coins++;ctx.assertTrue(stack.getCount()>=2&&stack.getCount()<=6,"coins");}
                        default->ctx.assertTrue(false,"unexpected loot "+id);
                    }
                }
            }
            System.out.println("CHEST_OK "+name+" "+pills+" "+manuals+" "+coins+" "+vanilla);
            boolean cave=WildLoot.CAVES.contains(name);
            ctx.assertTrue(vanilla>0,"vanilla items "+name);
            if(name.startsWith("village/"))ctx.assertTrue(pills+manuals+coins==0,"unmodified control");
            else ctx.assertTrue(Math.abs(pills-(cave?72:48))<35&&manuals<30&&Math.abs(coins-160)<50,name);
        }
        ctx.assertTrue(totalBooks>60&&totalBooks<190,"manual total "+totalBooks);
        ctx.complete();
    }
    private static void fly(net.minecraft.server.network.ServerPlayerEntity p,int ticks){
        var s=Wuxia.get(p);
        for(int t=0;t<ticks;t++)for(int b=0;b<s.bolts.length;b++)
            if(s.bolts[b]!=null&&!s.bolts[b].tick(p,s))s.bolts[b]=null;
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void thrown(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Throw"));
        p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(2,1,1)),0,0);
        var s=Wuxia.get(p);var d=s.data;
        d.school=4;d.books=16;d.energy(60);
        var dagger=(Gear)Gear.item("dagger");
        var star=(Gear)Gear.item("shuriken");
        p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,dagger.getDefaultStack());
        var mobs=new net.minecraft.entity.LivingEntity[3];
        for(int i=0;i<3;i++){
            var e=Actors.ENEMIES.get("bandit_warrior").create(w);
            e.setPosition(p.getPos().add(0,0,1+i*1.12));w.spawnEntity(e);mobs[i]=e;
        }
        Combat.cast(p,dagger.spec);fly(p,4);
        for(int i=0;i<3;i++){
            var e=mobs[i];float loss=e.getMaxHealth()-e.getHealth();
            ctx.assertTrue(i<2?loss>=9:loss==0,"pierce "+i+" "+loss);
            e.discard();
        }
        p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,star.getDefaultStack());
        d.attackEnd=0;
        Combat.cast(p,star.spec);
        ctx.assertTrue(java.util.Arrays.stream(s.bolts).filter(java.util.Objects::nonNull).count()==1,"untrained");
        java.util.Arrays.fill(s.bolts,null);
        var book=Manual.stack("whirlwind_manual",2);
        p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,book);
        book.use(w,p,net.minecraft.util.Hand.MAIN_HAND);
        ctx.assertTrue(d.equip(1,35)&&d.grade(35)==2,"shuriken art");
        var saved=Profile.read(d.writeNbt(new NbtCompound(),w.getRegistryManager()),w.getRegistryManager());
        ctx.assertTrue(saved.grade(35)==2&&Arts.at(saved.slots,1)==35,"slot persistence");
        var e=Actors.ENEMIES.get("bandit_warrior").create(w);
        e.setPosition(p.getPos().add(0,0,1.12));w.spawnEntity(e);
        p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,star.getDefaultStack());
        d.attackEnd=0;Combat.cast(p,star.spec);
        ctx.assertTrue(java.util.Arrays.stream(s.bolts).allMatch(java.util.Objects::nonNull),"fan");
        fly(p,12);
        float loss=e.getMaxHealth()-e.getHealth();
        ctx.assertTrue(loss>=4.5&&loss<=7.21,"overlap "+loss);
        ctx.assertTrue(!Combat.hit(p,e,star.spec,1,"test",Technique.shuriken.fx)&&e.getMaxHealth()-e.getHealth()==loss,"invulnerability");
        e.discard();
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void talismans(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Seals"));
        p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(2,1,1)),0,0);
        var s=Wuxia.get(p);var d=s.data;
        d.school=5;d.books=1L<<34;
        for(var type:TalismanType.values()){
            var g=(Gear)Gear.item(type.name().toLowerCase(java.util.Locale.ROOT)+"_talisman");
            var e=Actors.ENEMIES.get("bandit_warrior").create(w);
            e.setPosition(p.getPos().add(0,0,1.8));w.spawnEntity(e);
            p.setHealth(4);d.xp=0;d.spirit(40);d.attackEnd=0;
            p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,g.getDefaultStack());
            Combat.cast(p,g.spec);fly(p,4);
            ctx.assertTrue(s.seal!=null&&d.spirit==40-type.cost,"attach "+type);
            for(int i=1;i<type.delay;i++)ctx.assertTrue(s.seal.tick(p),"expired "+type);
            ctx.assertTrue(e.getHealth()==e.getMaxHealth()&&p.getHealth()==4,"premature "+type);
            ctx.assertTrue(s.seal.tick(p)==(type.pulses>1),"pulses "+type);
            float loss=e.getMaxHealth()-e.getHealth();
            if(type==TalismanType.HEALING){
                ctx.assertTrue(loss==0&&p.getHealth()==12&&p.getAbsorptionAmount()>=4,"heal and shield");
                var other=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Ally"));
                ctx.assertTrue(!TalismanType.ally(p,other),"nonmember");
                Social.parties.put(p.getUuid(),new java.util.LinkedHashSet<>(java.util.List.of(p.getUuid(),other.getUuid())));
                ctx.assertTrue(TalismanType.ally(p,other),"member");
                other.setHealth(3);s.seal.heal(p,other);
                ctx.assertTrue(other.getHealth()==11&&other.getAbsorptionAmount()>=4,"party shield");
                Social.leave(p.getUuid());
            }else{
                ctx.assertTrue(loss>=type.power-.01&&loss<=type.power*1.5+.01,"seal damage "+type+" "+loss);
                if(type==TalismanType.FIRE)ctx.assertTrue(e.isOnFire(),"flame");
                if(type==TalismanType.ICE)ctx.assertTrue(e.getFrozenTicks()>0,"freeze");
                if(type==TalismanType.LIGHTNING||type==TalismanType.BINDING)
                    ctx.assertTrue(e.hasStatusEffect(net.minecraft.entity.effect.StatusEffects.WEAKNESS)&&
                        e.hasStatusEffect(net.minecraft.entity.effect.StatusEffects.SLOWNESS),"status "+type);
            }
            System.out.println("SEAL_OK "+type+" "+loss+" "+p.getHealth());
            s.seal=null;e.discard();
        }
        var wall=p.getBlockPos().add(0,1,1);
        w.setBlockState(wall,net.minecraft.block.Blocks.STONE.getDefaultState());
        var e=Actors.ENEMIES.get("bandit_warrior").create(w);
        e.setPosition(p.getPos().add(0,0,2.8));w.spawnEntity(e);
        var seal=(Gear)Gear.item("fire_talisman");
        p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,seal.getDefaultStack());d.attackEnd=0;d.spirit(40);
        Combat.cast(p,seal.spec);fly(p,3);
        ctx.assertTrue(s.seal!=null,"wall attachment");
        for(int i=0;i<TalismanType.FIRE.delay;i++)s.seal.tick(p);
        ctx.assertTrue(e.getHealth()==e.getMaxHealth(),"damage behind wall");
        e.discard();s.seal=null;
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void directSeal(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Sealer"));
        p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(2,1,1)),0,0);
        var hand=net.minecraft.util.Hand.MAIN_HAND;
        var s=Wuxia.get(p);var d=s.data;
        var g=(Gear)Gear.item("binding_talisman");
        p.setStackInHand(hand,g.getDefaultStack());
        d.school=5;d.spirit(40);
        var mob=Actors.ENEMIES.get("bandit_warrior").create(w);
        mob.setAiDisabled(true);mob.setPosition(p.getPos().add(0,0,2.6));w.spawnEntity(mob);
        TalismanType.onBody(p,hand,mob);
        ctx.assertTrue(s.seal==null&&d.spirit==40,"locked school");
        d.books=1L<<34;
        p.setSneaking(true);
        ctx.assertTrue(TalismanType.onBody(p,hand,mob)==net.minecraft.util.ActionResult.PASS,"guard");
        p.setSneaking(false);
        TalismanType.onBody(p,net.minecraft.util.Hand.OFF_HAND,mob);
        ctx.assertTrue(s.seal==null,"offhand");
        mob.setPosition(p.getPos().add(0,0,7));
        TalismanType.onBody(p,hand,mob);
        ctx.assertTrue(s.seal==null&&d.spirit==40,"out of reach");
        mob.setPosition(p.getPos().add(0,0,2.6));
        var pos=p.getBlockPos().add(0,1,1);
        w.setBlockState(pos,net.minecraft.block.Blocks.STONE.getDefaultState());
        TalismanType.onBody(p,hand,mob);
        ctx.assertTrue(s.seal==null&&d.spirit==40,"target behind wall");
        var ray=w.raycast(new net.minecraft.world.RaycastContext(p.getEyePos(),pos.toCenterPos(),
            net.minecraft.world.RaycastContext.ShapeType.COLLIDER,net.minecraft.world.RaycastContext.FluidHandling.NONE,p));
        var forged=new net.minecraft.util.hit.BlockHitResult(ray.getPos(),ray.getSide().getOpposite(),pos,false);
        TalismanType.onBlock(p,hand,forged);
        ctx.assertTrue(s.seal==null&&d.spirit==40,"wrong face");
        TalismanType.onBlock(p,hand,ray);
        ctx.assertTrue(s.seal!=null&&d.spirit==26&&java.util.Arrays.stream(s.bolts).allMatch(java.util.Objects::isNull),"direct wall");
        var original=s.seal;
        Combat.cast(p,g.spec);TalismanType.onBlock(p,hand,ray);
        ctx.assertTrue(s.seal==original&&d.spirit==26&&java.util.Arrays.stream(s.bolts).allMatch(java.util.Objects::isNull),"shared cooldown");
        for(int t=0;t<4;t++)s.seal.tick(p);
        ctx.assertTrue(mob.getHealth()==mob.getMaxHealth(),"closed wall");
        w.setBlockState(pos,net.minecraft.block.Blocks.AIR.getDefaultState());
        s.seal=null;d.attackEnd=0;d.spirit(0);
        TalismanType.onBody(p,hand,mob);
        ctx.assertTrue(s.seal==null,"empty spirit");
        d.spirit(40);
        TalismanType.onBody(p,hand,mob);
        ctx.assertTrue(s.seal!=null&&d.spirit==26&&java.util.Arrays.stream(s.bolts).allMatch(java.util.Objects::isNull),"direct target");
        var marks=w.getEntitiesByClass(kr.wuxia.effect.MurimEffectEntity.class,mob.getBoundingBox().expand(.8),e->e.seal().isOf(g));
        ctx.assertTrue(!marks.isEmpty(),"paper model");
        var mark=marks.getFirst();double old=mark.getX();
        mob.setPosition(mob.getPos().add(1,0,0));mark.tick();
        ctx.assertTrue(Math.abs(mark.getX()-old-1)<.01,"paper follows target");
        for(int t=0;t<4;t++)s.seal.tick(p);
        ctx.assertTrue(mob.getHealth()<mob.getMaxHealth(),"binding damage");
        mob.discard();mark.tick();ctx.assertTrue(mark.isRemoved(),"anchor cleanup");
        s.seal=null;
        System.out.println("DIRECT_OK wall body tracking cooldown guard");
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void gradedManuals(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Reader"));
        var d=Wuxia.get(p).data;d.school=1;d.books=2;
        int[] percent={100,110,125,145,175};
        ctx.assertTrue(Profile.dashCost(0,0,0,4)==Profile.dashCost(0)&&
            Profile.dashCost(0,9<<12,0,4)==Profile.dashCost(0)-7,"equipped dash grade");
        for(int i=0;i<5;i++){
            var stack=Manual.stack("snow_arc_manual",i);
            var data=stack.encode(w.getRegistryManager());
            var loaded=net.minecraft.item.ItemStack.fromNbt(w.getRegistryManager(),data).orElseThrow();
            p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,loaded);
            loaded.use(w,p,net.minecraft.util.Hand.MAIN_HAND);
            ctx.assertTrue(d.grade(10)==i&&d.equip(0,10)&&Manual.power(d,10,100)==percent[i],"grade "+i);
        }
        var wrong=Manual.stack("snow_arc_manual",1);wrong.set(Manual.DATA,new Manual(11,4));
        ctx.assertTrue(!Manual.learn(p,(Gear)wrong.getItem(),wrong),"forged manual");
        var low=Manual.stack("snow_arc_manual",0);
        Manual.learn(p,(Gear)low.getItem(),low);
        var nbt=d.writeNbt(new NbtCompound(),w.getRegistryManager());
        var loaded=Profile.read(nbt,w.getRegistryManager());
        ctx.assertTrue(loaded.grade(10)==4&&Arts.at(loaded.slots,0)==10,"no downgrade");
        nbt.remove("grades");
        var old=Profile.read(nbt,w.getRegistryManager());
        ctx.assertTrue(old.grade(10)==0&&Arts.at(old.slots,0)==10,"legacy loadout");
        var kits=Practice.kits();
        var pages=new java.util.HashSet<Manual>();
        int weapons=0,pills=0;
        for(var kit:kits){
            var container=kit.get(net.minecraft.component.DataComponentTypes.CONTAINER);
            for(var stack:container.iterateNonEmpty()){
                if(stack.getItem() instanceof Gear g){
                    if(g.kind.equals("manual"))pages.add(stack.get(Manual.DATA));
                    if(g.spec!=null)weapons++;
                    if(g.kind.equals("pill"))pills++;
                }
            }
        }
        ctx.assertTrue(kits.size()==15&&weapons==57&&pills==24&&pages.size()==210,"contents "+weapons+" "+pills+" "+pages.size());
        var commands=w.getServer().getCommandManager();
        commands.executeWithPrefix(p.getCommandSource().withLevel(0),"murim testall");
        ctx.assertTrue(p.getInventory().main.stream().noneMatch(st->st.contains(net.minecraft.component.DataComponentTypes.CONTAINER)),"permission");
        commands.executeWithPrefix(p.getCommandSource().withLevel(2),"murim testall");
        ctx.assertTrue(p.getInventory().main.stream().filter(st->st.contains(net.minecraft.component.DataComponentTypes.CONTAINER)).count()==15,"operator grant");
        int filled=(int)p.getInventory().main.stream().filter(st->!st.isEmpty()).count();
        ctx.assertTrue(Practice.grant(p)==1&&Practice.grant(p)==0&&p.getInventory().main.stream().filter(st->!st.isEmpty()).count()==filled+15,"full inventory");
        System.out.println("MANUAL_OK "+pages.size()+" KITS "+kits.size());
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void crafting(TestContext ctx){
        var w=ctx.getWorld();
        String[] names={"wooden_sword","iron_wuxia_sword","broad_saber","traveler_staff","white_flower_spear",
            "iron_knuckle","flying_dart","thunder_talisman","ward_talisman","dagger","shuriken","fire_talisman",
            "ice_talisman","lightning_talisman","binding_talisman","detonation_talisman","healing_talisman"};
        String[] grids={"  P P ST ","  I I SL "," II IIS  ","  S S ST ","  I STS  ","NNNILI   ","  N N F  "," R CAC T "," G TAT R ",
            " I NS    "," N NIN N "," B TAT R "," W TAT R "," C TAT R "," E TAT R "," U TAT R "," H TAT R "};
        var ids="PSINTLFRACGBWEUH";
        var materials="oak_planks stick iron_ingot iron_nugget string leather feather redstone paper copper_ingot gold_nugget blaze_powder snowball ender_pearl gunpowder honeycomb".split(" ");
        for(int i=0;i<names.length;i++){
            var stacks=new java.util.ArrayList<net.minecraft.item.ItemStack>();
            for(char letter:grids[i].toCharArray()){
                stacks.add(letter==' '?net.minecraft.item.ItemStack.EMPTY:Registries.ITEM.get(
                    net.minecraft.util.Identifier.ofVanilla(materials[ids.indexOf(letter)])).getDefaultStack());
            }
            var input=net.minecraft.recipe.input.CraftingRecipeInput.create(3,3,stacks);
            var result=w.getRecipeManager().getFirstMatch(net.minecraft.recipe.RecipeType.CRAFTING,input,w).orElseThrow();
            ctx.assertTrue(result.id().equals(Wuxia.id(names[i]))&&result.value().craft(input,w.getRegistryManager()).isOf(Gear.item(names[i])),names[i]);
            System.out.println("CRAFT_OK "+names[i]);
        }
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void alchemyRecipes(TestContext ctx){
        var w=ctx.getWorld();
        String[] ingredients={"thousand_year_lingzhi honey_bottle wheat","plum_essence blaze_powder honey_bottle",
            "blood_lotus demonic_blood_crystal ghast_tear","thousand_year_snow_ginseng frost_jade snowball",
            "white_jade thousand_year_lingzhi blood_lotus amethyst_shard"};
        var here=ctx.getAbsolutePos(new BlockPos(2,1,2));
        for(var pill:Elixir.values()){
            var stacks=new java.util.ArrayList<net.minecraft.item.ItemStack>();
            for(String name:ingredients[pill.ordinal()].split(" ")){
                var material=Gear.ALL.getOrDefault(name,Registries.ITEM.get(net.minecraft.util.Identifier.ofVanilla(name)));
                stacks.add(material.getDefaultStack());
            }
            var input=net.minecraft.recipe.input.CraftingRecipeInput.create(stacks.size()==4?2:3,stacks.size()==4?2:1,stacks);
            var recipe=w.getRecipeManager().getFirstMatch(net.minecraft.recipe.RecipeType.CRAFTING,input,w).orElseThrow();
            var raw=recipe.value().craft(input,w.getRegistryManager());
            ctx.assertTrue(Elixir.input(raw)==pill&&raw.getCount()==1,"knead "+pill);
            for(var block:new net.minecraft.block.Block[]{net.minecraft.block.Blocks.FURNACE,net.minecraft.block.Blocks.BLAST_FURNACE}){
                w.setBlockState(here,block.getDefaultState());
                var oven=(net.minecraft.block.entity.AbstractFurnaceBlockEntity)w.getBlockEntity(here);
                oven.setStack(0,raw.copy());
                oven.setStack(1,new net.minecraft.item.ItemStack(net.minecraft.item.Items.COAL,5));
                for(int t=1;t<pill.ticks;t++)net.minecraft.block.entity.AbstractFurnaceBlockEntity.tick(w,here,w.getBlockState(here),oven);
                ctx.assertTrue(oven.getStack(2).isEmpty()&&oven.getStack(0).isOf(raw.getItem()),"early "+pill+" "+block);
                net.minecraft.block.entity.AbstractFurnaceBlockEntity.tick(w,here,w.getBlockState(here),oven);
                ctx.assertTrue(oven.getStack(0).isEmpty()&&oven.getStack(2).isOf(Gear.item(pill.key))&&oven.getStack(2).getCount()==1,
                    "late "+pill+" "+block);
                System.out.println("COOK_OK "+pill+" "+block+" "+pill.ticks);
                oven.clear();w.setBlockState(here,net.minecraft.block.Blocks.AIR.getDefaultState());
            }
        }
        ctx.complete();
    }

    @GameTest(templateName=EMPTY_STRUCTURE)
    public void alchemyDoses(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Alchemist"));
        p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(1,1,1)),0,0);
        var d=Wuxia.get(p).data;
        d.choose(1);d.energy(0);p.setHealth(3);
        for(var pill:Elixir.values()){
            var raw=Gear.item(pill.raw).getDefaultStack();
            ((Gear)raw.getItem()).consume(p,raw);
            ctx.assertTrue(raw.getCount()==1&&d.restorations==0&&d.marrow==0&&p.getHealth()==3,"raw "+pill);
        }
        double attack=p.getAttributeValue(EntityAttributes.GENERIC_ATTACK_DAMAGE);
        var recovery=new net.minecraft.item.ItemStack(Gear.item(Elixir.RESTORATION.key),4);
        var marrow=new net.minecraft.item.ItemStack(Gear.item(Elixir.MARROW.key),4);
        for(int i=0;i<4;i++){
            ((Gear)recovery.getItem()).consume(p,recovery);
            if(i==0)ctx.assertTrue(p.getHealth()==15&&d.qi==40&&d.cap()==70,"restoration");
            ((Gear)marrow.getItem()).consume(p,marrow);
        }
        Gear.restore(p,d);
        ctx.assertTrue(recovery.getCount()==1&&marrow.getCount()==1&&d.cap()==90&&p.getMaxHealth()==26&&
            p.getAttributeValue(EntityAttributes.GENERIC_ATTACK_DAMAGE)==attack+3,"permanent caps");
        var copy=Profile.read(d.writeNbt(new NbtCompound(),w.getRegistryManager()),w.getRegistryManager());
        ctx.assertTrue(copy.cap()==90&&copy.marrow==3,"save bonuses");
        for(var pill:new Elixir[]{Elixir.SOLAR,Elixir.FROST,Elixir.BLOOD}){
            var doses=new net.minecraft.item.ItemStack(Gear.item(pill.key),2);
            ((Gear)doses.getItem()).consume(p,doses);((Gear)doses.getItem()).consume(p,doses);
            ctx.assertTrue(doses.getCount()==1&&p.hasStatusEffect(pill.effect),"no duplicate "+pill);
            if(pill!=Elixir.BLOOD){
                var active=pill==Elixir.SOLAR?Technique.fire_talisman:Technique.ice_talisman;
                var other=pill==Elixir.FROST?Technique.fire_talisman:Technique.ice_talisman;
                ctx.assertTrue(p.hasStatusEffect(net.minecraft.entity.effect.StatusEffects.FIRE_RESISTANCE)&&
                    Elixir.amplify(p,active.fx,10)==13&&Elixir.amplify(p,other.fx,10)==10,"element "+pill);
                if(pill==Elixir.FROST)ctx.assertTrue(p.getArmor()==4,"ice armor");
            }else{
                ctx.assertTrue(Math.abs(Elixir.amplify(p,Technique.dagger.fx,10)-13.5)<.01&&
                    Math.abs(p.getAttributeValue(EntityAttributes.GENERIC_ATTACK_DAMAGE)-(attack+3)*1.35)<.001,"blood attack");
            }
            p.clearStatusEffects();
            ctx.assertTrue(!Elixir.blood(p)&&p.getArmor()==0&&p.getAttributeValue(EntityAttributes.GENERIC_ATTACK_DAMAGE)==attack+3,"cleanup");
        }
        var seen=new java.util.HashSet<String>();
        for(var kit:Practice.kits())for(var stack:kit.get(net.minecraft.component.DataComponentTypes.CONTAINER).iterateNonEmpty())
            if(stack.getItem() instanceof Gear g&&Elixir.find(g.key)!=null)seen.add(g.key);
        ctx.assertTrue(seen.size()==10,"testall");
        System.out.println("PILLS_OK 10 cap="+d.cap()+" maxHp="+p.getMaxHealth());
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void combatSoundChannels(TestContext ctx){
        var sounds=new SoundHelper();
        ctx.assertTrue(sounds.reserve(100,ModSounds.STEEL)&&sounds.reserve(100,ModSounds.HIT),"swing and impact");
        ctx.assertTrue(!sounds.reserve(100,ModSounds.CRITICAL)&&!sounds.reserve(101,ModSounds.STEEL),"crowd cap");
        ctx.assertTrue(sounds.reserve(102,ModSounds.TWIN)&&sounds.reserve(102,ModSounds.SEAL),"seal attaches");
        ctx.assertTrue(sounds.reserve(106,ModSounds.CHAIN)&&sounds.reserve(106,ModSounds.CRUSH),"delayed pulse");
        for(var type:TalismanType.values())ctx.assertTrue(ModSounds.art(type.fx)!=ModSounds.CUT,"talisman sound "+type);
        for(var item:Gear.ALL.values())if(item instanceof Gear gear&&gear.spec!=null){
            var grip=Grip.classify(gear.key,gear.spec.type());
            ctx.assertTrue(ModSounds.swing(grip,gear.technique)!=null&&ModSounds.cast(gear,grip)!=null,"audio "+gear.key);
        }
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void compactCombatData(TestContext ctx){
        var reg=ctx.getWorld().getRegistryManager();
        var profile=new Profile();
        profile.books=1L<<3;
        var empty=profile.writeNbt(new net.minecraft.nbt.NbtCompound(),reg);
        ctx.assertTrue(!empty.contains("questTimers")&&!empty.contains("grades")&&!empty.contains("weapons"),"omit defaults");
        profile.grades[3]=4;
        profile.journal.cooldown[2]=791;
        var data=profile.writeNbt(new net.minecraft.nbt.NbtCompound(),reg);
        ctx.assertTrue(data.getLongArray("questTimers").length==3&&data.getByteArray("grades").length==4,"trim suffix");
        var saved=Profile.read(data,reg);
        ctx.assertTrue(saved.grade(3)==4&&saved.journal.cooldown[2]==791&&saved.journal.cooldown[3]==0,"restore sparse arrays");
        var buf=new net.minecraft.network.RegistryByteBuf(io.netty.buffer.Unpooled.buffer(),reg);
        try{
            Wire.Ranks.CODEC.encode(buf,new Wire.Ranks(profile.grades));
            ctx.assertTrue(buf.readableBytes()==5&&java.util.Arrays.equals(profile.grades,Wire.Ranks.CODEC.decode(buf).values()),"sparse rank packet");
        }finally{buf.release();}
        var forward=new net.minecraft.util.math.Vec3d(0,0,1);
        ctx.assertTrue(Technique.scythe.inArc(new net.minecraft.util.math.Vec3d(2,0,0),forward)
            &&!Technique.scythe.inArc(forward.negate(),forward)&&!Technique.scythe.inArc(forward.multiply(6),forward),"combat cone");
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void brewing(TestContext ctx){
        var tester=net.fabricmc.fabric.api.entity.FakePlayer.get(ctx.getWorld(),new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Apothecary"));
        var registry=ctx.getWorld().getBrewingRecipeRegistry();
        var contents=net.minecraft.component.DataComponentTypes.POTION_CONTENTS;
        ctx.assertTrue(Brews.potions.size()==12,"brews");
        for(var r:Brews.potions.values()){
            var input=net.minecraft.component.type.PotionContentsComponent.createStack(net.minecraft.item.Items.POTION,r.input());
            var potion=registry.craft(r.ingredient().getDefaultStack(),input);
            ctx.assertTrue(potion.get(contents).potion().orElseThrow().equals(r.potion()),"recipe "+r.name());
            var splash=registry.craft(net.minecraft.item.Items.GUNPOWDER.getDefaultStack(),potion);
            var cloud=registry.craft(net.minecraft.item.Items.DRAGON_BREATH.getDefaultStack(),splash);
            ctx.assertTrue(splash.isOf(net.minecraft.item.Items.SPLASH_POTION)&&cloud.isOf(net.minecraft.item.Items.LINGERING_POTION)
                &&cloud.get(contents).potion().orElseThrow().equals(r.potion()),"carriers "+r.name());
            tester.clearStatusEffects();
            var dose=r.bottle(net.minecraft.item.Items.POTION);
            dose.finishUsing(ctx.getWorld(),tester);
            var effects=r.potion().value().getEffects();
            ctx.assertTrue(!effects.isEmpty()&&tester.getStatusEffects().size()==effects.size(),"active "+r.name());
            for(var expected:effects){
                var actual=tester.getStatusEffect(expected.getEffectType());
                ctx.assertTrue(actual!=null&&actual.getAmplifier()==expected.getAmplifier()&&actual.getDuration()==expected.getDuration(),"potency "+r.name());
            }
        }
        tester.clearStatusEffects();
        Wuxia.ONLINE.remove(tester.getUuid());
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void bindingPacket(TestContext ctx){
        var w=ctx.getWorld();
        var ids=new java.util.ArrayList<Integer>();
        for(int id=1;id<=12;id++)ids.add(103*id);
        var packet=new Wire.Bonds(w.getRegistryKey().getValue(),new net.minecraft.util.math.Vec3d(-4.25,90,17.125),false,ids);
        ids.clear();
        var b=new net.minecraft.network.RegistryByteBuf(io.netty.buffer.Unpooled.buffer(),w.getRegistryManager());
        try{
            Wire.Bonds.CODEC.encode(b,packet);
            ctx.assertTrue(packet.targets().size()==12&&packet.equals(Wire.Bonds.CODEC.decode(b))&&!b.isReadable(),"bound target packet");
            b.clear();b.writeIdentifier(packet.dimension());b.writeDouble(0);b.writeDouble(0);b.writeDouble(0);b.writeBoolean(true);b.writeByte(13);
            try{Wire.Bonds.CODEC.decode(b);ctx.assertTrue(false,"binding overflow");}
            catch(IllegalArgumentException expected){}
        }finally{b.release();}
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void effectPackets(TestContext ctx){
        var world=ctx.getWorld();
        var pos=ctx.getAbsolutePos(new BlockPos(2,1,2)).toCenterPos();
        var marks=new java.util.ArrayList<kr.wuxia.effect.EffectBatch.Mark>();
        for(int i=0;i<kr.wuxia.effect.EffectBatch.MAX;i++)
            marks.add(new kr.wuxia.effect.EffectBatch.Mark(kr.wuxia.effect.MurimEffectType.SLASH_BAMBOO,
                pos.add(i/64.0,.25,-.5),-73.6f,11.3f,.81f,i%7-3));
        var batch=new kr.wuxia.effect.EffectBatch(world.getRegistryKey().getValue(),marks);
        marks.clear();
        var buffer=new net.minecraft.network.RegistryByteBuf(io.netty.buffer.Unpooled.buffer(),world.getRegistryManager());
        try{
            kr.wuxia.effect.EffectBatch.CODEC.encode(buffer,batch);
            ctx.assertTrue(buffer.readableBytes()<2560,"compressed 96 marks");
            var packet=kr.wuxia.effect.EffectBatch.CODEC.decode(buffer);
            ctx.assertTrue(packet.equals(batch)&&buffer.readableBytes()==0,"batch round trip");
            var e=packet.marks().getFirst().entity(world);
            ctx.assertTrue(e.stroke()==-3&&Math.abs(e.getX()-pos.x)<.0001&&!e.canHit(),"local shape");
            buffer.clear();buffer.writeIdentifier(batch.dimension());buffer.writeVarInt(0);buffer.writeByte(97);
            try{kr.wuxia.effect.EffectBatch.CODEC.decode(buffer);ctx.assertTrue(false,"oversized packet");}
            catch(IllegalArgumentException expected){}
        }finally{buffer.release();}
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void effectLifecycle(TestContext ctx){
        var world=ctx.getWorld();
        var here=ctx.getAbsolutePos(new BlockPos(2,1,2)).toCenterPos();
        var kinds=kr.wuxia.effect.MurimEffectType.values();
        var box=new net.minecraft.util.math.Box(here,here).expand(.5);
        for(var kind:kinds){
            ctx.assertTrue(kr.wuxia.effect.MurimEffectManager.spawn(kind,world,here,63,-12,1.25),kind.name());
            ctx.assertTrue(kind.form.cell>=0&&kind.form.cell<8&&kind.form.life>0,kind.name());
        }
        var entities=world.getEntitiesByClass(kr.wuxia.effect.MurimEffectEntity.class,box,e->true);
        ctx.assertTrue(entities.size()==kinds.length,"one instance per effect");
        for(var e:entities){
            ctx.assertTrue(!e.canHit()&&!e.isAttackable()&&!e.isCollidable()&&e.scale()==1.25f&&e.getYaw()==63&&e.getPitch()==-12,"noncombat effect");
            e.age=e.kind().form.life;
            e.tick();
            ctx.assertTrue(e.isRemoved(),"expiry "+e.kind());
        }
        ctx.assertTrue(!kr.wuxia.effect.MurimEffectManager.spawn(kinds[0],world,here,0,0,Double.NaN),"reject NaN");
        System.out.println("EFFECTS_OK "+kinds.length);
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void wonderRewards(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Wanderer"));
        var s=Wuxia.get(p);var d=s.data;
        d.choose(1);
        for(int i=0;i<8;i++){
            s.trainingEnd=0;
            Wonders.train(p,i,p.getBlockPos());
            int xp=d.xp;
            Wonders.train(p,i,p.getBlockPos());
            ctx.assertTrue(xp==d.xp&&(d.wonders&(1<<i))!=0&&d.spots.containsKey(Hint.POINTS[Wonders.FIRST+i]),"first visit "+i);
        }
        ctx.assertTrue(Profile.read(d.writeNbt(new NbtCompound(),w.getRegistryManager()),w.getRegistryManager()).wonders==255,"discoveries");
        var boss=Actors.ENEMIES.get("black_water_serpent").create(w);
        var key=RegistryKey.of(RegistryKeys.LOOT_TABLE,Wuxia.id("entities/black_water_serpent"));
        var loot=w.getServer().getReloadableRegistries().getLootTable(key);
        var params=new net.minecraft.loot.context.LootContextParameterSet.Builder(w)
            .add(net.minecraft.loot.context.LootContextParameters.ORIGIN,boss.getPos())
            .add(net.minecraft.loot.context.LootContextParameters.THIS_ENTITY,boss)
            .add(net.minecraft.loot.context.LootContextParameters.DAMAGE_SOURCE,w.getDamageSources().playerAttack(p))
            .build(net.minecraft.loot.context.LootContextTypes.ENTITY);
        var drops=loot.generateLoot(params,12345L);
        for(var item:new String[]{"black_water_fang","poison_skill_slab","tang_medal"})
            ctx.assertTrue(drops.stream().anyMatch(st->st.isOf(Gear.item(item))&&st.hasGlint()),"serpent drop "+item);
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void newSectArts(TestContext ctx){
        var w=ctx.getWorld();
        for(int sect=10;sect<=12;sect++){
            var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Visitor"+sect));
            p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(2,1,1)),0,0);
            var s=Wuxia.get(p);var d=s.data;
            int id=Arts.secret(sect);
            d.choose(Wuxia.lineage(sect));d.books=1L<<Arts.foundation(d.school);
            var stack=Manual.stack(Arts.get(id).item(),3);
            ctx.assertTrue(!Manual.learn(p,(Gear)stack.getItem(),stack),"require sect");
            ctx.assertTrue(Wuxia.enter(p,sect,p.getBlockPos()),"enter "+sect);
            for(int i=0;i<2;i++){
                var page=Manual.stack(Arts.get(id+i).item(),3);
                p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,page);
                page.use(w,p,net.minecraft.util.Hand.MAIN_HAND);
                s.nextInput=0;
                Wuxia.input(p,236+6*(i*2)+id+i-36);
            }
            var saved=Profile.read(d.writeNbt(new NbtCompound(),w.getRegistryManager()),w.getRegistryManager());
            ctx.assertTrue(saved.grade(id)==3&&Arts.at(saved.slots,0)==id&&saved.passive()==id+1,"saved manual slots "+sect);
            var e=Actors.ENEMIES.get("bandit_warrior").create(w);
            e.setPosition(p.getPos().add(0,0,2));w.spawnEntity(e);
            if(sect==11){
                p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,Gear.item("glacier_dragon_sword").getDefaultStack());
                s.counterEnd=Wuxia.clock(p)+30;d.energy(20);
                ctx.assertTrue(Arts.counter(p,e)&&e.getHealth()<24&&d.qi==28&&!Arts.counter(p,e),"single counter");
            }
            if(sect==12){
                Technique.sonic.strike(p,e,((Gear)Gear.item("brahma_bell")).spec,6);
                var stun=(Staggered)(Object)e;
                ctx.assertTrue(stun.wuxia$stunned(),"stun start");e.age+=40;
                ctx.assertTrue(!stun.wuxia$stunned(),"stun end");
            }
            e.discard();Wuxia.ONLINE.remove(p.getUuid());
        }
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void arsenalRecipes(TestContext ctx){
        var w=ctx.getWorld();
        String[] names={"black_iron_greatsword","sundering_sword","glacier_dragon_sword","brahma_bell","venom_dagger","shadow_dart","soul_launcher","formation_talisman","thunderstrike_talisman","crescent_saber","flowing_sword","twin_swords"};
        String[] grids={" B  B CSC"," O FBFCSC"," J  I GSG"," S CGCCIC"," X VI  S "," I INI L ","NNNCVCLLL"," GPPRPPG "," QRPPQRP ","  I IIGSR","  Q IWWS ","I IIWIS S"};
        var ids="BXVJWISCFOGNLPQR";
        var materials="wuxia_rpg:black_iron_ingot wuxia_rpg:black_water_fang wuxia_rpg:viper_venom_sac wuxia_rpg:frost_jade wuxia_rpg:white_jade minecraft:iron_ingot minecraft:stick minecraft:copper_ingot minecraft:blaze_powder minecraft:obsidian minecraft:gold_ingot minecraft:iron_nugget minecraft:leather minecraft:paper minecraft:amethyst_shard minecraft:redstone".split(" ");
        for(int i=0;i<names.length;i++){
            var stacks=new java.util.ArrayList<net.minecraft.item.ItemStack>();
            for(char letter:grids[i].toCharArray()){
                stacks.add(letter==' '?net.minecraft.item.ItemStack.EMPTY:Registries.ITEM.get(
                    net.minecraft.util.Identifier.of(materials[ids.indexOf(letter)])).getDefaultStack());
            }
            var input=net.minecraft.recipe.input.CraftingRecipeInput.create(3,3,stacks);
            var result=w.getRecipeManager().getFirstMatch(net.minecraft.recipe.RecipeType.CRAFTING,input,w).orElseThrow();
            ctx.assertTrue(result.id().equals(Wuxia.id(names[i]))&&result.value().craft(input,w.getRegistryManager()).isOf(Gear.item(names[i])),names[i]);
            System.out.println("CRAFT_OK "+names[i]);
        }
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void registries(TestContext ctx){
        var w=ctx.getWorld();
        for(String site:Hint.POINTS){
            ctx.assertTrue(w.getStructureTemplateManager().getTemplate(Wuxia.id(site)).isPresent(),site);
            ctx.assertTrue(w.getRegistryManager().get(RegistryKeys.STRUCTURE).containsId(Wuxia.id(site)),"worldgen "+site);
        }
        ctx.assertTrue(Gear.ALL.size()==175,"catalog");
        for(var type:Actors.FRIENDS.values()){
            var npc=type.create(w);ctx.assertTrue(npc!=null&&npc.getMaxHealth()==40,"npc");
        }
        for(var type:Actors.ENEMIES.values()){
            var mob=type.create(w);ctx.assertTrue(mob!=null&&mob.getAttributeValue(EntityAttributes.GENERIC_ATTACK_DAMAGE)>0,"enemy");
            if(mob.boss())ctx.assertTrue(mob.getMaxHealth()==(mob.is("black_water_serpent")?260:mob.frost()?360:mob.champion()?310:250),"boss health "+type);
        }
        ctx.complete();
    }
}
