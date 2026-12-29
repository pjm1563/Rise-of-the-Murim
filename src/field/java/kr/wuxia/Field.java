package kr.wuxia;

import java.util.*;
import kr.wuxia.effect.*;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.*;
import net.minecraft.block.*;
import net.minecraft.network.*;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.server.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Hand;
import net.minecraft.util.math.*;
import net.minecraft.world.*;
import static kr.wuxia.Wuxia.*;

public final class Field implements ModInitializer {
    public record Slate(int index,String name) implements CustomPayload {
        public static final Id<Slate> ID=new Id<>(id("test_slate"));
        static final PacketCodec<RegistryByteBuf,Slate> CODEC=PacketCodec.of((v,b)->{
            b.writeInt(v.index);b.writeString(v.name);
        },b->new Slate(b.readInt(),b.readString()));
        public Id<Slate> getId(){return ID;}
    }
    public record Ready() implements CustomPayload {
        public static final Id<Ready> ID=new Id<>(id("test_ready"));
        public Id<Ready> getId(){return ID;}
    }
    private static final boolean gallery=Boolean.getBoolean("murim.gallery");
    private static final MurimEffectType[] FX=MurimEffectType.values();
    private static final boolean tour=Boolean.getBoolean("murim.tour");
    private final Set<String> ready=new HashSet<>();
    private final List<Gear> weapons=new ArrayList<>();
    private static final int[] ARTS={10,11,12,13,14,15,16,18,20,22,24,26,28,30,32,7};
    private final BlockPos[] altars=new BlockPos[4+Market.TOWNS.length];
    private int time=-1,index,until,site;
    private ServerPlayerEntity actor,viewer;
    private int y;
    private long warmup;
    ServerPlayerEntity viewer(){return viewer;}
    static void look(ServerPlayerEntity p,Vec3d eye,Vec3d focus){
        var d=focus.subtract(eye);
        float yaw=(float)Math.toDegrees(Math.atan2(-d.x,d.z)),pitch=(float)Math.toDegrees(Math.atan2(-d.y,d.horizontalLength()));
        p.teleport(p.getServerWorld(),eye.x,eye.y-1.62,eye.z,yaw,pitch);
    }
    private void stage(ServerWorld w){
        y=w.getTopY(Heightmap.Type.WORLD_SURFACE,0,0)+6;
        w.setTimeOfDay(1500);
        w.getGameRules().get(GameRules.DO_DAYLIGHT_CYCLE).set(false,w.getServer());
        w.setWeather(60000,0,false,false);
        actor.changeGameMode(GameMode.CREATIVE);viewer.changeGameMode(GameMode.SPECTATOR);
        for(int x=-12;x<=12;x++)for(int z=-10;z<=14;z++){
            double r=Math.hypot(x,z-1);
            boolean rim=x*x==144||z==-10||z==14;
            Block tile=r>5&&r<6?Blocks.POLISHED_BLACKSTONE_BRICKS:r<5?Blocks.SMOOTH_STONE:Blocks.SPRUCE_PLANKS;
            w.setBlockState(new BlockPos(x,y-1,z),tile.getDefaultState(),2);
            for(int h=0;h<=6;h++){
                Block b=Blocks.AIR;
                if(rim&&h==0)b=Blocks.DARK_OAK_FENCE;
                if(rim&&x%4==0&&(z-2)%4==0&&h<=2)b=h==2?Blocks.LANTERN:Blocks.STRIPPED_DARK_OAK_LOG;
                if(x==8&&z>=-7&&z<=9){
                    if(h<4)b=z%4==0?Blocks.STRIPPED_MANGROVE_LOG:h==0?Blocks.STONE_BRICKS:Blocks.SMOOTH_SANDSTONE;
                    if(h==4)b=Blocks.DEEPSLATE_TILE_SLAB;
                }
                for(int tree:new int[]{-6,8})if(x>=3){
                    if(x==6&&z==tree&&h<5)b=Blocks.CHERRY_LOG;
                    if(h>=3&&Math.abs(x-6)+Math.abs(z-tree)+Math.abs(h-4)<4)b=Blocks.CHERRY_LEAVES.getDefaultState().getBlock();
                }
                if(b!=Blocks.AIR||!w.isAir(new BlockPos(x,y+h,z)))
                    w.setBlockState(new BlockPos(x,y+h,z),b==Blocks.CHERRY_LEAVES?b.getDefaultState().with(LeavesBlock.PERSISTENT,true):b.getDefaultState(),2);
            }
        }
        actor.teleport(w,.5,y,.5,0,6);
        look(viewer,new Vec3d(-2.6,y+1.53,2.66),new Vec3d(.5,y+1.03,1.75));
        dummy=Actors.FRIENDS.get("training_dummy").create(w);
        dummy.refreshPositionAndAngles(.5,y,3.15,180,0);w.spawnEntity(dummy);
        for(var i:Gear.ALL.values())if(i instanceof Gear g&&g.spec!=null)weapons.add(g);
        if(weapons.size()!=55)throw new IllegalStateException("armory changed");
        System.out.println("ARENA "+y+" "+weapons.size());
    }
    private final Dojo dojo=new Dojo();
    private final Hunt hunt=new Hunt();
    void slate(int i,String title){
        var card=new Slate(i,title);
        Wire.send(actor,card);if(viewer!=actor)Wire.send(viewer,card);
        System.out.println("TAKE "+i+" "+title+" "+System.currentTimeMillis());
    }
    private net.minecraft.entity.LivingEntity dummy,target;
    private int began;
    private float afterMelee;
    private void combat(int i){
        boolean arm=i<33||i>=49&&i<57||i>=63;
        int art=arm?0:i==57?35:i>=58?10:ARTS[i-33];
        int slot=art==35?1:0;
        int indexOfWeapon=i<33?i:i==69?37:i==70?40:i>=63?i-28:i-16;
        var g=arm?weapons.get(indexOfWeapon):(Gear)Gear.item(art==35?"shuriken":START[art==7?2:Math.max(1,Arts.get(art).school())]);
        var s=get(actor);var d=s.data;
        d.school=g.spec.type();d.sect=art>=16&&art<=33?Arts.sect(art):d.school==5?9:d.school;d.slots=0;
        d.books=(1L<<35)-1;d.xp=i<49?80:0;d.attackEnd=0;d.energy(d.cap());d.spirit(d.spiritCap());
        Arrays.fill(s.bolts,null);s.seal=null;
        actor.clearStatusEffects();actor.setHealth(i==56||i==68||i==70?6:art==14?10:actor.getMaxHealth());
        if(i>=49){
            var w=actor.getServerWorld();
            if(i==49){
                dummy.discard();
                w.getGameRules().get(GameRules.NATURAL_REGENERATION).set(false,w.getServer());
                actor.changeGameMode(GameMode.SURVIVAL);
            }
            actor.teleport(w,.5,y,.5,0,i==68?48:6);
            if(i==69)w.setBlockState(new BlockPos(0,y+1,3),Blocks.STONE_BRICKS.getDefaultState());
            if(i==70){
                w.setBlockState(new BlockPos(0,y+1,3),Blocks.AIR.getDefaultState());
                viewer.changeGameMode(GameMode.SURVIVAL);
                viewer.teleport(w,.5,y,3,180,12);
                viewer.setHealth(5);
                var group=new LinkedHashSet<>(List.of(actor.getUuid(),viewer.getUuid()));
                for(var id:group)Social.parties.put(id,group);
            }
            var mob=Actors.ENEMIES.get("bandit_warrior").create(w);
            mob.setAiDisabled(true);
            mob.getAttributeInstance(net.minecraft.entity.attribute.EntityAttributes.GENERIC_MAX_HEALTH).setBaseValue(300);
            mob.getAttributeInstance(net.minecraft.entity.attribute.EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE).setBaseValue(1);
            mob.setHealth(300);
            mob.refreshPositionAndAngles(i==69?1.7:i==70?6:.5,y,i==69?2.3:3,180,0);
            w.spawnEntity(mob);target=mob;afterMelee=300;began=time;
            if(art!=0){
                int grade=i==57?2:i-58;
                if(i==57||i==58)d.books&=~(1L<<art);
                var stack=Manual.stack(Arts.get(art).item(),grade);
                actor.setStackInHand(Hand.MAIN_HAND,stack);
                stack.use(w,actor,Hand.MAIN_HAND);
                if((d.books&(1L<<art))==0||d.grade(art)!=grade)throw new IllegalStateException("learn "+i);
            }
        }
        if(art>=10&&!d.equip(slot,art))throw new IllegalStateException("equip "+art);
        actor.setStackInHand(Hand.MAIN_HAND,g.getDefaultStack());s.dirty=true;
        slate(i,arm?g.key:art==7?"blood_flame_palm_manual":Arts.get(art).item());
    }
    private void measure(int i){
        float melee=300-afterMelee,skill=afterMelee-target.getHealth();
        System.out.println("HP_CHECK "+i+" "+melee+" "+skill+" "+actor.getHealth()+" "+actor.getAbsorptionAmount());
        if(i==70){
            System.out.println("ALLY_CHECK "+viewer.getHealth()+" "+viewer.getAbsorptionAmount());
            viewer.changeGameMode(GameMode.SPECTATOR);
            Social.leave(actor.getUuid());Social.leave(viewer.getUuid());
        }
        target.discard();target=null;
    }
    private BlockPos locate(ServerWorld w,int i){
        String name=Hint.POINTS[i==0?9:15+i];
        var key=id(name);
        var found=w.locateStructure(TagKey.of(RegistryKeys.STRUCTURE,key),BlockPos.ORIGIN,24,false);
        if(found==null)throw new IllegalStateException("not located "+name);
        var start=w.getChunk(found).getStructureStart(w.getRegistryManager().get(RegistryKeys.STRUCTURE).get(key));
        if(start==null||!start.hasChildren())throw new IllegalStateException("no start "+name+" "+found);
        var box=start.getBoundingBox();
        System.out.println("START "+name+" "+found+" "+box);
        if(i>=4){
            for(var pos:BlockPos.iterate(box.getMinX(),box.getMinY(),box.getMinZ(),box.getMaxX(),box.getMaxY(),box.getMaxZ())){
                if(w.getBlockState(pos).isOf(Blocks.LECTERN)){
                    System.out.println("NATURAL "+name+" "+w.getSeed()+" "+pos.toShortString());
                    return box.getCenter();
                }
            }
            throw new IllegalStateException("no village "+name);
        }
        for(var pos:BlockPos.iterate(box.getMinX(),box.getMinY(),box.getMinZ(),box.getMaxX(),box.getMaxY(),box.getMaxZ())){
            var state=w.getBlockState(pos);
            if(state.isOf(Relics.altar)&&state.get(Relics.SCHOOL)==9+i){
                if(i>0){
                    if(tour)actor.changeGameMode(GameMode.CREATIVE);
                    Relics.altar.onUse(state,w,pos,actor,null);
                    if(tour)actor.changeGameMode(GameMode.SPECTATOR);
                    if((get(actor).data.blessings&(1<<(i-1)))==0)throw new IllegalStateException("no boon");
                }
                System.out.println("NATURAL "+name+" "+w.getSeed()+" "+pos.toShortString()+" "+state+" boons="+get(actor).data.blessings);
                return pos.toImmutable();
            }
        }
        throw new IllegalStateException("missing altar "+name);
    }
    private void camera(int i,int t){
        var center=altars[i].toCenterPos();
        double a=.65+Math.clamp(t/84.,0,1)*1.5;
        double radius=i==3?3.8:i>=4?27:i==0?20:21;
        var eye=center.add(Math.cos(a)*radius,i==3?1.3:i>=4?20:i==0?11:10,Math.sin(a)*radius);
        look(viewer,eye,center.add(0,i==1||i==2?-5:1,0));
    }
    private static final boolean alchemy=Boolean.getBoolean("murim.alchemy");
    private final net.minecraft.block.entity.AbstractFurnaceBlockEntity[] ovens=new net.minecraft.block.entity.AbstractFurnaceBlockEntity[10];
    private final net.minecraft.item.ItemStack[] doses=new net.minecraft.item.ItemStack[5];
    private final Elixir[] order={Elixir.RESTORATION,Elixir.SOLAR,Elixir.FROST,Elixir.BLOOD,Elixir.MARROW};
    private void laboratory(ServerWorld w,int t){
        if(t<0)return;
        if(t==0){
            dummy.discard();
            w.getGameRules().get(GameRules.NATURAL_REGENERATION).set(false,w.getServer());
            actor.changeGameMode(GameMode.SURVIVAL);
            viewer.changeGameMode(GameMode.CREATIVE);
            viewer.teleport(w,-2.5,y,.5,0,12);
            for(int i=0;i<10;i++){
                var pos=new BlockPos(i%5-2,y,i<5?2:3);
                w.setBlockState(pos,(i<5?Blocks.FURNACE:Blocks.BLAST_FURNACE).getDefaultState());
                var oven=(net.minecraft.block.entity.AbstractFurnaceBlockEntity)w.getBlockEntity(pos);
                ovens[i]=oven;
                oven.setStack(0,Gear.item(Elixir.values()[i%5].raw).getDefaultStack());
                oven.setStack(1,new net.minecraft.item.ItemStack(net.minecraft.item.Items.COAL,5));
            }
        }
        if(t<=2400){
            for(int i=0;i<10;i++){
                var pill=Elixir.values()[i%5];
                var result=ovens[i].getStack(2);
                if(t<pill.ticks&&!result.isEmpty())throw new IllegalStateException("early output "+i+" "+t);
                if(t==pill.ticks){
                    if(!result.isOf(Gear.item(pill.key))||result.getCount()!=1||!ovens[i].getStack(0).isEmpty())
                        throw new IllegalStateException("wrong output "+i+" "+t);
                    System.out.println("LIVE_COOK "+i+" "+pill.key+" "+t);
                }
            }
        }
        if(t==10||t==90||t==2330){
            int scene=t==10?300:t==90?301:302;
            int slot=t==10?0:9;
            slate(scene,scene==300?"furnace":scene==301?"blast_furnace":"finish");
            actor.openHandledScreen(ovens[slot]);
            viewer.openHandledScreen(ovens[t==2330?4:slot]);
        }
        if(t==170||t==2410){
            actor.closeHandledScreen();viewer.closeHandledScreen();
            slate(-1,"wait");
        }
        if(t==2412){
            for(int i=0;i<10;i++){
                if(i<5)doses[i]=ovens[i].removeStack(2);
                ovens[i].clear();w.setBlockState(ovens[i].getPos(),Blocks.AIR.getDefaultState());
            }
            viewer.changeGameMode(GameMode.SPECTATOR);
            look(viewer,new Vec3d(-2.6,y+1.53,2.66),new Vec3d(.5,y+1.03,1.45));
            actor.teleport(w,.5,y,.5,0,6);
            actor.clearStatusEffects();actor.setHealth(4);
            var d=get(actor).data;d.energy(0);d.xp=0;d.skills=0;d.sect=0;
        }
        if(t<2440)return;
        int scene=(t-2440)/80,phase=(t-2440)%80;
        if(scene>=5){
            if(phase==0)slate(-1,"expire");
            if(t==3110){
                var blood=actor.hasStatusEffect(Elixir.BLOOD.effect);
                System.out.println("BLOOD_END "+blood+" "+actor.getHealth()+" "+actor.getAttributeValue(net.minecraft.entity.attribute.EntityAttributes.GENERIC_ATTACK_DAMAGE));
                slate(-2,"done");ready.clear();System.out.println("FIELD_DONE");
            }
            return;
        }
        Elixir pill=order[scene];
        var s=get(actor);var d=s.data;
        if(phase==0){
            int school=scene==1?2:scene==3?4:1;
            d.school=school;d.books=(1L<<school)|(1L<<10)|(1L<<11);d.slots=0;d.attackEnd=0;
            if(scene==1||scene==2)d.equip(0,scene==1?11:10);
            if(scene>0)d.energy(d.cap());
            actor.setStackInHand(Hand.MAIN_HAND,doses[pill.ordinal()]);s.dirty=true;
            slate(310+scene,pill.key);
        }
        if(phase==32){
            boolean buff=pill.effect==null||actor.hasStatusEffect(pill.effect);
            System.out.println("LIVE_PILL "+scene+" "+actor.getMainHandStack().isEmpty()+" "+buff+" "+actor.getHealth()+" "+d.qi+" "+d.cap()+" "+actor.getArmor()+" "+actor.getMaxHealth()+" "+actor.getAttributeValue(net.minecraft.entity.attribute.EntityAttributes.GENERIC_ATTACK_DAMAGE));
            if(scene>=1&&scene<=3){
                var mob=Actors.ENEMIES.get("bandit_warrior").create(w);
                mob.setAiDisabled(true);
                mob.refreshPositionAndAngles(.5,y,3,180,0);w.spawnEntity(mob);target=mob;
                actor.setStackInHand(Hand.MAIN_HAND,Gear.item(scene==1?"broad_saber":scene==2?"wooden_sword":"dagger").getDefaultStack());
            }
        }
        if(phase==72&&target!=null){
            System.out.println("LIVE_ART "+scene+" "+(target.getMaxHealth()-target.getHealth())+" "+actor.getHealth());
            target.discard();target=null;
        }
    }
    private static final boolean regions=Boolean.getBoolean("murim.regions");
    private RegionalOdds odds;
    private BlockPos plaza;
    private int district;
    private Hint.Search search;
    private BlockPos arrival;
    private long deadline;
    private Actors.Friend elder;
    private void district(ServerWorld w,int t){
        if(t<0)return;
        if(viewer.isDisconnected())throw new IllegalStateException("witness disconnected");
        if(district==Region.ALL.length){
            slate(-2,"done");ready.clear();System.out.println("FIELD_DONE");return;
        }
        var r=Region.ALL[district];
        int route=Market.TOWNS.length+district;
        if(t==0){
            actor.changeGameMode(GameMode.SPECTATOR);viewer.changeGameMode(GameMode.SPECTATOR);
            var key=id(r.village);
            if(arrival==null){
                if(search==null)search=new Hint.Search(Market.FIRST_SITE+route,false,BlockPos.ORIGIN,w);
                arrival=search.scan(w);
                if(arrival==null){
                    if(!search.more())throw new IllegalStateException("not located "+key);
                    until=time+1;return;
                }
                System.out.println("ROUTE "+r+" candidates="+search.tested);
                search=null;
                var sky=arrival.withY(260).toCenterPos();
                look(actor,sky,sky.add(0,-10,1));
                look(viewer,sky.add(2,0,0),sky.add(2,-10,1));
                deadline=System.nanoTime()+125_000_000_000L;
                until=time+10;return;
            }
            for(int dx=-2;dx<=2;dx++)for(int dz=-2;dz<=2;dz++){
                if(!w.getChunkManager().isChunkLoaded((arrival.getX()>>4)+dx,(arrival.getZ()>>4)+dz)){
                    if(System.nanoTime()>deadline)throw new IllegalStateException("unloaded "+arrival+" "+dx+" "+dz);
                    until=time+5;return;
                }
            }
            var found=arrival;
            arrival=null;
            var start=w.getChunk(found).getStructureStart(w.getRegistryManager().get(RegistryKeys.STRUCTURE).get(key));
            if(start==null||!start.hasChildren())throw new IllegalStateException("no start "+found);
            var box=start.getChildren().getFirst().getBoundingBox();
            plaza=box.getCenter().withY(box.getMinY()+1);
            var center=plaza.toCenterPos();
            int caches=0,herbs=0;
            for(var pos:BlockPos.iterate(box.getMinX(),plaza.getY(),box.getMinZ(),box.getMaxX(),plaza.getY(),box.getMaxZ())){
                var state=w.getBlockState(pos);
                if(state.isOf(RegionalFlora.HERBS.get(r)))herbs++;
                if(!state.isOf(Blocks.CHEST))continue;
                var chest=(net.minecraft.block.entity.ChestBlockEntity)w.getBlockEntity(pos);
                if(chest==null||chest.getLootTable()==null||!chest.getLootTable().getValue().equals(id("chests/"+r.village)))
                    throw new IllegalStateException("wrong table "+r+" "+pos);
                chest.generateLoot(actor);
                int n=chest.count(Gear.item(r.herb));
                chest.generateLoot(viewer);
                if(n<1||n>3||chest.count(Gear.item(r.herb))!=n)throw new IllegalStateException("chest refill "+pos);
                caches++;
            }
            var biome=w.getBiome(plaza);
            System.out.println("NATURAL "+r+" "+w.getSeed()+" "+plaza.toShortString()+" "+biome.getKey().orElseThrow().getValue()+" chests="+caches+" plants="+herbs+" "+box);
            if(caches!=2||herbs==0||!biome.matchesKey(r.key))throw new IllegalStateException("village contents "+key);
            look(actor,center.add(0,26,23),center);look(viewer,center.add(23,23,-16),center);
            odds=new RegionalOdds(w,r,plaza);
        }
        if(t==194&&System.nanoTime()<warmup){until++;return;}
        if(t>=10&&t<210)odds.sample();
        if(t==125){
            var traders=w.getEntitiesByClass(Actors.Friend.class,new Box(plaza).expand(24),f->f.school==101+route);
            if(traders.size()!=1)throw new IllegalStateException("elders "+r+" "+traders.size());
            elder=traders.getFirst();
            int wild=0;
            for(int dx=-48;dx<=48;dx++)for(int dz=-48;dz<=48;dz++){
                if(Math.abs(dx)<=18&&Math.abs(dz)<=18)continue;
                int x=plaza.getX()+dx,z=plaza.getZ()+dz;
                if(!w.getChunkManager().isChunkLoaded(x>>4,z>>4))continue;
                var terrain=new BlockPos(x,w.getTopY(Heightmap.Type.WORLD_SURFACE,x,z)-1,z);
                if(w.getBlockState(terrain).isOf(RegionalFlora.HERBS.get(r))&&w.getBiome(terrain).matchesKey(r.key))wild++;
            }
            System.out.println("WILD_HERBS "+r+" "+wild);
            var center=plaza.toCenterPos();
            var d=center.subtract(elder.getPos()).multiply(1,0,1).normalize();
            var side=new Vec3d(-d.z,0,d.x);
            look(actor,center.add(d.multiply(24)).add(side.multiply(11)).add(0,27,0),center.add(0,1.5,0));
            look(viewer,center.add(d.multiply(-15)).add(side.multiply(18)).add(0,33,0),center);
            if(natural){
                var side=new Vec3d(-direction.z,0,direction.x);
                if(index==7){
                    look(actor,center.add(direction.multiply(-35)).add(side.multiply(13)).add(0,32,0),center.add(0,13,0));
                    look(viewer,center.add(direction.multiply(-12)).add(0,10,0),center.add(direction.multiply(13)).add(0,14,0));
                }else{
                    var point=center.add(0,index==1?2.6:15.6,0);
                    look(actor,point.add(direction.multiply(9)).add(0,2,0),point);
                    look(viewer,point.add(direction.multiply(-4.4)).add(side.multiply(1.2)),point);
                }
            }
            warmup=System.nanoTime()+(natural?8_000_000_000L:24_000_000_000L);
        }
        if(t==195)slate(400+district,r.village);
        if(t==260){
            slate(-1,"enter");
            odds.report();
            var d=plaza.toCenterPos().subtract(elder.getPos()).multiply(1,0,1).normalize();
            var side=new Vec3d(-d.z,0,d.x);
            for(var p:List.of(actor,viewer)){
                var eye=elder.getPos().add(d.multiply(1.9)).add(side.multiply(p==actor?-.78:.78)).add(0,1.62,0);
                look(p,eye,elder.getEyePos());
                p.changeGameMode(GameMode.SURVIVAL);
                p.getInventory().clear();
                p.getInventory().setStack(7,new net.minecraft.item.ItemStack(Gear.item("silver_tael"),12));
                p.getInventory().setStack(8,new net.minecraft.item.ItemStack(Gear.item("gold_tael"),2));
                p.currentScreenHandler.sendContentUpdates();
            }
        }
        if(t==295)slate(410+district,Integer.toString(elder.getId()));
        if(t==390){
            for(var p:List.of(actor,viewer)){
                var inv=p.getInventory();
                var item=p==actor?r.herb:r.books.get(1);
                int silver=inv.count(Gear.item("silver_tael")),gold=inv.count(Gear.item("gold_tael"));
                System.out.println("LIVE_TRADE "+r+" "+p.getGameProfile().getName()+" "+item+" "+inv.count(Gear.item(item))+" "+silver+" "+gold);
                if(inv.count(Gear.item(item))!=1||silver!=(p==actor?9:12)||gold!=(p==actor?2:1))throw new IllegalStateException("purchase "+r);
            }
            slate(-1,"travel");district++;until=time+1;
        }
    }
    private static final boolean martial=Boolean.getBoolean("murim.martial"),wonders=Boolean.getBoolean("murim.wonders");
    private static final String[] ARMS={"black_iron_greatsword","formation_talisman","thunderstrike_talisman","sundering_sword",
        "glacier_dragon_sword","brahma_bell","venom_dagger","crescent_saber","flowing_sword","twin_swords","soul_launcher","shadow_dart","black_iron_greatsword"};
    private void martial(ServerWorld w,int t){
        if(t<0)return;
        if(index==ARMS.length){slate(-2,"done");ready.clear();System.out.println("FIELD_DONE");return;}
        if(t==0){
            if(index==0){dummy.discard();actor.changeGameMode(GameMode.SURVIVAL);}
            var g=(Gear)Gear.item(ARMS[index]);
            int art=switch(index){case 3->36;case 4->38;case 5->40;case 6->22;default->0;};
            var s=get(actor);var d=s.data;
            d.school=g.spec.type();d.sect=Arts.sect(art);d.slots=0;
            var robe=Gear.item("sect_robe").getDefaultStack();
            int style=switch(index){case 0,3,12->5;case 4,8->6;case 5->7;case 6,9,10,11->4;default->0;};
            robe.set(net.minecraft.component.DataComponentTypes.CUSTOM_MODEL_DATA,new net.minecraft.component.type.CustomModelDataComponent(style));
            actor.equipStack(net.minecraft.entity.EquipmentSlot.CHEST,robe);
            d.books=1L<<Arts.foundation(d.school);d.attackEnd=0;d.energy(d.cap());d.spirit(d.spiritCap());
            actor.teleport(w,.5,y,.5,0,5);
            if(art>0){
                var page=Manual.stack(Arts.get(art).item(),1);
                actor.setStackInHand(Hand.MAIN_HAND,page);
                page.use(w,actor,Hand.MAIN_HAND);
                if(!d.equip(0,art))throw new IllegalStateException("learn "+art);
            }
            actor.setStackInHand(Hand.MAIN_HAND,g.getDefaultStack());s.dirty=true;
            double z=switch(index){case 1,3,6,10,11->7;case 2,12->2.85;default->3.68;};
            var mob=Actors.ENEMIES.get(index==11?"black_water_serpent":"bandit_warrior").create(w);
            mob.setAiDisabled(true);
            mob.getAttributeInstance(net.minecraft.entity.attribute.EntityAttributes.GENERIC_MAX_HEALTH).setBaseValue(300);
            mob.getAttributeInstance(net.minecraft.entity.attribute.EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE).setBaseValue(1);
            mob.setHealth(300);mob.refreshPositionAndAngles(.5,y,z,180,0);w.spawnEntity(mob);target=mob;
            look(viewer,new Vec3d(z>5?-5.5:-3.45,y+1.85,z>5?5:3.1),new Vec3d(.5,y+1.15,z*.52));
        }
        if(t==21)slate(500+index,ARMS[index]);
        if(t==(index==12?123:89)){
            System.out.println("MARTIAL_HIT "+index+" "+ARMS[index]+" "+(300-target.getHealth()));
            if(target.getHealth()>=300)throw new IllegalStateException("no damage "+ARMS[index]);
            target.discard();target=null;slate(-1,"stage");index++;until=time+1;
        }
    }
    private void wonders(ServerWorld w,int t){
        if(t<0)return;
        boolean natural=Boolean.getBoolean("murim.remote");
        if(natural){if(index==0)index=1;if(index>=3&&index<7)index=7;}
        if(index==8){slate(-2,"done");ready.clear();System.out.println("FIELD_DONE");return;}
        String key=Hint.POINTS[Wonders.FIRST+index];
        if(t==0){
            actor.changeGameMode(GameMode.SPECTATOR);viewer.changeGameMode(GameMode.SPECTATOR);
            if(arrival==null){
                if(search==null)search=new Hint.Search(Wonders.FIRST+index,false,BlockPos.ORIGIN,w);
                arrival=search.scan(w);
                if(arrival==null){
                    if(!search.more())throw new IllegalStateException("not found "+key);
                    until=time+1;return;
                }
                System.out.println("ROUTE "+key+" candidates="+search.tested);
                search=null;
                var sky=arrival.withY(260).toCenterPos();
                look(actor,sky,sky.add(0,-10,1));look(viewer,sky.add(2,0,0),sky.add(2,-10,1));
                deadline=System.nanoTime()+125_000_000_000L;until=time+10;return;
            }
            for(int x=-3;x<=3;x++)for(int z=-3;z<=3;z++)
                if(!w.getChunkManager().isChunkLoaded((arrival.getX()>>4)+x,(arrival.getZ()>>4)+z)){
                    if(System.nanoTime()>deadline)throw new IllegalStateException("unloaded "+arrival);
                    until=time+5;return;
                }
            var start=w.getChunk(arrival).getStructureStart(w.getRegistryManager().get(RegistryKeys.STRUCTURE).get(id(key)));
            if(start==null||!start.hasChildren())throw new IllegalStateException("no start "+key);
            var box=start.getChildren().getFirst().getBoundingBox();
            var center=box.getCenter().withY(box.getMinY()).toCenterPos();
            int h=new int[]{1,3,14,34,1,22,1,1}[index];
            plaza=null;
            for(var pos:BlockPos.iterate(box.getMinX(),box.getMinY()+h,box.getMinZ(),box.getMaxX(),box.getMinY()+h,box.getMaxZ())){
                var state=w.getBlockState(pos);
                if(state.contains(Relics.SCHOOL)&&state.get(Relics.SCHOOL)==13+index){plaza=pos.toImmutable();break;}
            }
            if(plaza==null)throw new IllegalStateException("altar missing "+key);
            var focus=plaza.toCenterPos();
            var direction=center.subtract(focus).multiply(1,0,1).normalize();
            look(actor,focus.add(direction.multiply(6)).add(0,2.4,0),focus.add(0,.85,0));
            if(index==0){
                look(actor,center.add(-5,3,-6),center.add(0,2,0));
                look(viewer,center.add(6,6,10),center.add(0,2,0));
            }else{
                if(index==4)look(actor,focus.add(0,2.1,0),center.add(0,3,0));
                if(index==2)look(actor,center.add(direction.multiply(-6)).add(0,16,0),center.add(0,15,0));
                look(viewer,center.add(20,h+31,30),center.add(0,h+2,0));
            }
            if(natural){
                var side=new Vec3d(-direction.z,0,direction.x);
                if(index==7){
                    look(actor,center.add(direction.multiply(-35)).add(side.multiply(13)).add(0,32,0),center.add(0,13,0));
                    look(viewer,center.add(direction.multiply(-12)).add(0,10,0),center.add(direction.multiply(13)).add(0,14,0));
                }else{
                    var point=center.add(0,index==1?2.6:15.6,0);
                    look(actor,point.add(direction.multiply(9)).add(0,2,0),point);
                    look(viewer,point.add(direction.multiply(-4.4)).add(side.multiply(1.2)),point);
                }
            }
            warmup=System.nanoTime()+(natural?8_000_000_000L:24_000_000_000L);
            arrival=null;
        }
        if(t==74&&System.nanoTime()<warmup){until++;return;}
        if(t==75){
            var bounds=new Box(plaza).expand(48);
            var npc=w.getEntitiesByClass(Actors.Friend.class,bounds,f->f.school>=1&&f.school<=12);
            int expected=switch(index){case 1->10;case 2->11;case 3->12;case 5->9;case 7->4;default->0;};
            if(expected>0&&npc.stream().noneMatch(f->f.school==expected))throw new IllegalStateException("master "+key);
            if(index==4&&w.getEntitiesByClass(Actors.Enemy.class,bounds,e->e.is("black_water_serpent")).isEmpty())throw new IllegalStateException("serpent");
            if(natural&&index!=7){
                String id=index==1?"scarlet_regent":"frost_warden";
                var found=w.getEntitiesByClass(Actors.Enemy.class,bounds,e->e.is(id)&&e.isAlive());
                if(found.size()!=1)throw new IllegalStateException("boss count "+id+" "+found.size());
                var e=found.getFirst();
                if(!w.isSpaceEmpty(e,e.getBoundingBox()))throw new IllegalStateException("boss obstructed "+id);
                System.out.println("NATURAL_BOSS "+id+" "+e.getBlockPos().toShortString()+" hp="+e.getHealth());
                double yaw=Math.toRadians(e.getYaw());
                look(viewer,e.getPos().add(-4.7*Math.sin(yaw),1.9,4.7*Math.cos(yaw)),e.getPos().add(0,1.6,0));
            }
            System.out.println("NATURAL_WONDER "+key+" "+plaza.toShortString()+" masters="+npc.size());
            slate(600+index,key);
        }
        if(t==(natural?175:130)){slate(-1,"travel");index++;until=time+1;}
    }
    private final Journey journey=new Journey();
    private void step(MinecraftServer server){
        if(ready.size()<(tour?1:2))return;
        ServerWorld w=server.getOverworld();
        if(++time==0){
            if(Boolean.getBoolean("murim.remote")){
                if(!server.isDedicated())throw new IllegalStateException("expected dedicated");
                System.out.println("DEDICATED "+server.getCurrentPlayerCount()+" seed "+w.getSeed());
            }
            actor=server.getPlayerManager().getPlayer("Swordsman");
            viewer=server.getPlayerManager().getPlayer("Witness");
            if(!Journey.mode.isEmpty()){
                if(!Journey.remote)viewer=actor;
                else viewer.changeGameMode(GameMode.SPECTATOR);
            }
            else if(regions||wonders){
                w.setTimeOfDay(2400);w.setWeather(60000,0,false,false);
                w.getGameRules().get(GameRules.DO_DAYLIGHT_CYCLE).set(false,server);
                w.getGameRules().get(GameRules.DO_MOB_SPAWNING).set(false,server);
            }else if(gallery){
                viewer=actor;
                stage(w);
                look(viewer,new Vec3d(-2.8,y+2.25,5.55),new Vec3d(.5,y+.85,3.15));
            }else if(tour){
                viewer=actor;
                viewer.changeGameMode(GameMode.SPECTATOR);
                w.setTimeOfDay(1800);
                w.getGameRules().get(GameRules.DO_DAYLIGHT_CYCLE).set(false,w.getServer());
                w.setWeather(60000,0,false,false);
                index=71;
            }else{
                stage(w);
                if(Boolean.getBoolean("murim.focus"))index=49;
            }
            until=70;
        }
        if(!Journey.mode.isEmpty()){
            if(Journey.remote&&time<660){
                journey.crossing(this,actor,time);
                return;
            }
            if(journey.tick(actor,Journey.remote?time-660:time)){
                slate(-2,"done");ready.clear();System.out.println("FIELD_DONE");
            }
            return;
        }
        if(Dojo.enabled){
            if(time==16)look(viewer,new Vec3d(-1.46,y+1.36,2.41),new Vec3d(.5,y+1.08,1.05));
            if(dojo.tick(this,time-70,y,actor,dummy)){
                slate(-2,"done");ready.clear();System.out.println("FIELD_DONE");
            }
            return;
        }
        if(Hunt.enabled){
            if(time==1)dummy.discard();
            if(hunt.tick(this,w,y,time-70,actor,viewer)){
                slate(-2,"done");ready.clear();System.out.println("FIELD_DONE");
            }
            return;
        }
        if(martial){martial(w,time-until);return;}
        if(wonders){wonders(w,time-until);return;}
        if(regions){district(w,time-until);return;}
        if(alchemy){laboratory(w,time-70);return;}
        if(target!=null&&index<=57&&time==began+36)afterMelee=target.getHealth();
        if(time<until)return;
        if(target!=null)measure(index-1);
        if(gallery){
            if(index==FX.length){
                slate(-2,"done");ready.clear();System.out.println("FIELD_DONE");return;
            }
            var kind=FX[index];
            boolean floor=switch(kind.form){case WAVE,PULSE,RISE,SEAL,AURA->true;default->false;};
            if(time==until)slate(200+index,kind.name());
            if(time==until+3){
                var pos=new Vec3d(.5,y+(floor?0:1.07),floor?3.15:3.68);
                if(!MurimEffectManager.spawn(kind,w,pos,45,0,floor?3.6:1.6))throw new IllegalStateException(kind.name());
            }
            if(time>=until+32){index++;until=time+1;}
            return;
        }
        if(index<71){
            combat(index);until=time+(index<33?65:index<49?41:index<57?100:index<63?48:76);index++;return;
        }
        if(!Boolean.getBoolean("murim.duel")&&site<altars.length){
            if(altars[site]==null){
                slate(-1,"loading");
                try{altars[site]=locate(w,site);}
                catch(IllegalStateException ex){
                    System.out.println("SITE_FAILED "+ex.getMessage());
                    site++;until=time+2;return;
                }
                camera(site,0);
                warmup=System.nanoTime()+18_000_000_000L;
                until=time+130;return;
            }
            if(System.nanoTime()<warmup){until=time+1;return;}
            int t=time-until;
            if(t==0&&site>=4){
                var traders=w.getEntitiesByClass(Actors.Friend.class,new Box(altars[site]).expand(20),f->f.school==101+site-4);
                System.out.println("TRADERS "+site+" "+traders.size());
                if(traders.size()!=2)System.out.println("SITE_FAILED village traders "+site);
            }
            if(t==0)slate(100+site,Hint.POINTS[site==0?9:15+site]);
            if(t<86){camera(site,t);return;}
            site++;until=time+1;return;
        }
        slate(-2,"done");ready.clear();System.out.println("FIELD_DONE");
    }
    @Override public void onInitialize(){
        PayloadTypeRegistry.playS2C().register(Slate.ID,Slate.CODEC);
        PayloadTypeRegistry.playC2S().register(Ready.ID,PacketCodec.unit(new Ready()));
        ServerPlayNetworking.registerGlobalReceiver(Ready.ID,(v,ctx)->{
            String name=ctx.player().getGameProfile().getName();
            if("Swordsman".equals(name)||"Witness".equals(name))ready.add(name);
            System.out.println("READY "+name);
        });
        if(Journey.remote)net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents.CHUNK_LOAD.register((w,c)->{
            if(time>=90&&time<600&&w.getRegistryKey()==World.OVERWORLD)journey.loaded.add(c.getPos().toLong());
        });
        if(!Journey.mode.isEmpty())ServerTickEvents.START_SERVER_TICK.register(s->journey.start=System.nanoTime());
        ServerTickEvents.END_SERVER_TICK.register(this::step);
    }
}
