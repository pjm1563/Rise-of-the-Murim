package kr.wuxia;

import kr.wuxia.effect.MurimEffectManager;
import kr.wuxia.effect.MurimEffectType;
import static kr.wuxia.effect.MurimEffectType.*;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import net.minecraft.component.type.*;
import net.minecraft.entity.*;
import net.minecraft.entity.attribute.*;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.world.World;
import static kr.wuxia.Wuxia.*;
import static net.minecraft.entity.attribute.EntityAttributes.*;
import static net.minecraft.entity.attribute.EntityAttributeModifier.Operation.*;

public final class Gear extends Item {
    record Spec(int type,double damage,double speed,double chance,double mult,double movement,double hp,
                double armor,int cost,int cool,float power,boolean wood,boolean cold){}
    static final Map<String,Item> ALL=new LinkedHashMap<>();
    private static final java.util.Map<Spec,String> KEYS=new java.util.IdentityHashMap<>();
    static String weaponKey(Spec spec){return KEYS.get(spec);}
    final String key,kind;
    final Spec spec;
    final Technique technique;
    public static Item item(String k){return Objects.requireNonNull(ALL.get(k),k);}
    static boolean equipped(PlayerEntity p,EquipmentSlot slot,String k){return p.getEquippedStack(slot).isOf(item(k));}
    static boolean jade(PlayerEntity p){return equipped(p,EquipmentSlot.OFFHAND,"jade_talisman");}
    static int cost(ServerPlayerEntity p){
        if(!(p.getMainHandStack().getItem() instanceof Gear g)||g.spec==null)return 0;
        int amount=g.spec.type==3?12:g.spec.cost;
        return lineage(get(p).data.sect)==g.spec.type && equipped(p,EquipmentSlot.CHEST,"sect_robe")?Math.round(amount*.9f):amount;
    }
    static Spec weapon(String k,String kind){
        return switch(k){
            case "war_fan" -> new Spec(1,5,1.82,.15,1.6,.05,0,0,9,26,6,false,false);
            case "chain_whip" -> new Spec(3,6,1.35,.1,1.65,0,0,0,0,0,4,false,false);
            case "black_iron_greatsword" -> new Spec(1,11,.88,.08,1.85,0,6,2,20,78,15,false,false);
            case "sundering_sword" -> new Spec(1,10,1.05,.11,1.8,0,4,1,18,63,12,false,false);
            case "glacier_dragon_sword" -> new Spec(1,8,1.72,.16,1.75,.04,0,0,14,46,9,false,true);
            case "brahma_bell" -> new Spec(4,4,1.5,.08,1.6,0,0,1,14,52,7,false,false);
            case "venom_dagger" -> new Spec(4,6,1.95,.17,1.65,.04,0,0,9,30,7,false,false);
            case "shadow_dart" -> new Spec(4,4,2.2,.17,1.7,.06,0,0,9,22,6,false,false);
            case "soul_launcher" -> new Spec(4,3,2.35,.12,1.65,.04,0,0,11,27,5,false,false);
            case "crescent_saber" -> new Spec(2,8,1.52,.13,1.85,.03,2,0,14,54,10,false,false);
            case "flowing_sword" -> new Spec(1,7,1.94,.13,1.65,.07,0,0,12,43,8,false,false);
            case "twin_swords" -> new Spec(1,6,2.22,.21,1.75,.06,0,0,12,30,7,false,false);
            case "dagger" -> new Spec(4,6,1.85,.13,1.65,.03,0,0,11,24,9,false,false);
            case "shuriken" -> new Spec(4,3,2.5,.12,1.6,.07,0,0,4,10,4,false,false);
            case "formation_talisman","thunderstrike_talisman","fire_talisman","ice_talisman","lightning_talisman","binding_talisman","detonation_talisman","healing_talisman" -> TalismanType.byKey(k).spec();
            case "thunder_talisman" -> new Spec(5,3,1.7,.1,1.55,0,0,0,10,36,7,false,false);
            case "ward_talisman" -> new Spec(5,3.5,1.6,.08,1.5,0,0,1,14,80,6,false,false);
            case "moonfall_sword" -> new Spec(1,7,1.75,.14,1.7,.04,0,0,13,46,6.5f,false,true);
            case "sunfire_saber" -> new Spec(2,9,1.15,.09,1.85,0,2,0,17,76,11,false,false);
            case "tiger_knuckle" -> new Spec(3,5,2.1,.16,1.55,.03,0,2,0,0,3,false,false);
            case "storm_spear" -> new Spec(3,6,1.65,.11,1.65,.05,0,0,0,0,4,false,false);
            case "eclipse_glaive" -> new Spec(3,8,1.32,.09,1.7,0,2,1,0,0,5,false,false);
            case "lotus_dart" -> new Spec(4,4,2.2,.21,1.75,.07,0,0,9,21,5,false,false);
            case "wooden_sword" -> new Spec(1,3,1.6,.05,1.5,0,0,0,12,36,5,true,false);
            case "qinggang_sword","azure_steel_sword" -> new Spec(1,6.5,1.65,.12,1.65,.05,0,0,10,50,5.5f,false,false);
            case "xuanming_sword" -> new Spec(1,8.5,1.65,.15,1.8,.06,0,0,12,50,7,false,true);
            case "overlord_saber","dragon_slayer_saber" -> new Spec(2,8,1.25,.10,1.75,0,4,0,15,80,10,false,false);
            case "vajra_gauntlet","vajra_knuckle" -> new Spec(3,5.5,1.85,.14,1.6,0,6,2,0,0,3,false,false);
            case "bamboo_sword" -> new Spec(1,8,1.87,.18,1.86,.07,0,0,13,38,10,false,false);
            case "sunset_saber" -> new Spec(2,10,1.21,.12,1.92,0,2,1,18,68,13,false,false);
            case "heaven_sword" -> new Spec(1,10,1.7,.20,2,.08,0,0,14,40,10,false,false);
            default -> switch(kind){
                case "sword" -> new Spec(1,5,1.6,.08,1.6,0,0,0,12,36,6,false,false);
                case "saber" -> new Spec(2,6,1.35,.08,1.6,0,0,0,15,65,8,false,false);
                case "fist","staff" -> new Spec(3,4,1.8,.1,1.6,0,0,0,0,0,2,false,k.equals("ice_soul_knuckle"));
                case "dart" -> new Spec(4,4.5,2,.18,1.8,.08,0,0,8,24,4.5f,false,false);
                default -> null;
            };
        };
    }
    static void mod(AttributeModifiersComponent.Builder b,RegistryEntry<EntityAttribute> attr,String id,double amount,
                    AttributeModifierSlot slot,boolean ratio){
        if(amount!=0)b.add(attr,new EntityAttributeModifier(Wuxia.id(id),amount,ratio?ADD_MULTIPLIED_BASE:ADD_VALUE),slot);
    }
    static Settings settings(Spec w,String k){
        var b=AttributeModifiersComponent.builder();
        if(w!=null){
            var slot=AttributeModifierSlot.MAINHAND;
            mod(b,GENERIC_ATTACK_DAMAGE,"weapon",w.damage,slot,false);
            mod(b,GENERIC_ATTACK_SPEED,"rate",w.speed-4,slot,false);
            mod(b,GENERIC_MOVEMENT_SPEED,"stride",w.movement,slot,true);
            mod(b,GENERIC_MAX_HEALTH,"weapon_hp",w.hp,slot,false);
            mod(b,GENERIC_ARMOR,"guard",w.armor,slot,false);
        }else if(k.equals("jade_talisman"))mod(b,GENERIC_MAX_HEALTH,"jade",4,AttributeModifierSlot.OFFHAND,false);
        if(w!=null)return new Settings().maxDamage(Grip.classify(k,w.type()).durability).attributeModifiers(b.build());
        return new Settings().maxCount(k.endsWith("_talisman")||k.equals("sect_compass")?1:64).attributeModifiers(b.build());
    }
    Gear(String k,String kind,Spec spec){
        super(kind.equals("manual")?settings(spec,k).component(Manual.DATA,new Manual(Manual.number(k),0)):settings(spec,k));key=k;this.kind=kind;this.spec=spec;
        if(spec!=null)KEYS.put(spec,k);
        technique=spec==null?null:Technique.valueOf(k);
    }
    public static int style(ItemStack stack){
        if(!(stack.getItem() instanceof Gear g)||g.spec==null)return 0;
        return g.spec.type==5?Wire.Motion.SIGIL:g.kind.equals("staff")?Wire.Motion.STAFF:g.spec.type;
    }
    public static int form(ItemStack stack){
        if(!(stack.getItem() instanceof Gear g))return 0;
        if(g.key.equals("black_iron_greatsword")||g.key.equals("sundering_sword"))return Wire.Motion.HEAVY;
        if(g.key.equals("crescent_saber"))return Wire.Motion.UPCUT;
        if(g.key.equals("flowing_sword"))return Wire.Motion.SILK;
        if(g.key.equals("twin_swords"))return Wire.Motion.TWIN;
        if(g.key.equals("brahma_bell"))return Wire.Motion.BELL;
        if(g.key.equals("soul_launcher"))return Wire.Motion.LAUNCHER;
        if(g.key.endsWith("_spear"))return Wire.Motion.SPEAR;
        if(g.key.endsWith("_glaive"))return Wire.Motion.GLAIVE;
        if(g.key.equals("lotus_dart")||g.key.equals("plum_shuriken")||g.key.equals("shuriken"))return Wire.Motion.STAR;
        return style(stack);
    }

    public static float grip(ItemStack stack){
        if(!(stack.getItem() instanceof Gear g)||g.technique==null)return 0;
        return switch(g.technique){
            case dagger->-.39f;
            case shuriken->.42f;
            case formation_talisman,thunderstrike_talisman,fire_talisman,ice_talisman,lightning_talisman,binding_talisman,detonation_talisman,healing_talisman->(TalismanType.byKey(g.key).ordinal()-2.5f)*.13f;
            case wooden_sword,traveler_staff,flying_dart,iron_knuckle->0;
            case plum_blossom_sword,lotus_dart,vajra_knuckle,blood_demon_saber->.32f;
            case xuanming_sword,heaven_net_needle,ice_soul_knuckle,black_moon_saber->-.31f;
            case heaven_sword,shaolin_demon_staff,vajra_gauntlet,thunder_talisman->.46f;
            case moonfall_sword,eclipse_glaive,overlord_saber,tiger_knuckle->-.47f;
            case qinggang_sword,storm_spear,poison_needle,broad_saber->.18f;
            case azure_steel_sword,white_flower_spear,dragon_slayer_saber->-.16f;
            case iron_wuxia_sword,ward_talisman,plum_shuriken->-.22f;
            case purple_qi_sword,sunfire_saber,azure_dragon_glaive->.56f;
            default->0;
        };
    }
    public static float tempo(ItemStack stack){
        return stack.getItem() instanceof Gear g&&g.spec!=null?(float)g.spec.speed:1.6f;
    }
    public static boolean guarding(LivingEntity e){
        return e.isUsingItem() && e.getActiveHand()==Hand.MAIN_HAND && style(e.getActiveItem())!=0;
    }
    @Override public int getMaxUseTime(ItemStack stack,LivingEntity user){return spec!=null?72000:switch(Grip.meal(stack)){case "drink"->32;case "food"->28;case "pill"->21;default->0;};
    }
    @Override public UseAction getUseAction(ItemStack stack){
        return switch(Grip.meal(stack)){case "drink"->UseAction.DRINK;case "pill","food"->UseAction.EAT;default->UseAction.NONE;};
    }
    @Override public ItemStack finishUsing(ItemStack stack,World w,LivingEntity user){
        if(user instanceof ServerPlayerEntity p&&!Grip.meal(stack).isEmpty())consume(p,stack);
        return stack;
    }
    static final class Garment extends ArmorItem {
        private final String key;
        Garment(String k,Type t,Settings settings){super(ArmorMaterials.LEATHER,t,settings);key=k;}
        @Override public void appendTooltip(ItemStack stack,TooltipContext c,List<Text> lines,TooltipType t){
            lines.add(Text.translatable("tip.wuxia_rpg."+key));
        }
    }
    static Item garment(String k){
        var t=k.endsWith("helmet")?ArmorItem.Type.HELMET:k.endsWith("leggings")?ArmorItem.Type.LEGGINGS:
            k.endsWith("boots")?ArmorItem.Type.BOOTS:ArmorItem.Type.CHESTPLATE;
        var set=new Settings().maxCount(1);
        var b=AttributeModifiersComponent.builder();
        if(k.equals("sect_robe")){
            mod(b,GENERIC_MAX_HEALTH,"robe_hp",6,AttributeModifierSlot.CHEST,false);
            mod(b,GENERIC_ARMOR,"robe_armor",4,AttributeModifierSlot.CHEST,false);
            set.attributeModifiers(b.build());
        }else if(k.equals("qingfeng_boots")||k.equals("qianzhi_boots")){
            boolean high=k.startsWith("qianzhi");var slot=AttributeModifierSlot.FEET;
            mod(b,GENERIC_MOVEMENT_SPEED,"run",high?.20:.15,slot,true);
            mod(b,GENERIC_JUMP_STRENGTH,"leap",high?.35:.25,slot,true);
            mod(b,GENERIC_FALL_DAMAGE_MULTIPLIER,"fall",high?-.5:-.35,slot,true);
            set.attributeModifiers(b.build());
        }
        return new Garment(k,t,set);
    }
    static void register(){
        try(var in=new BufferedReader(new InputStreamReader(Objects.requireNonNull(Gear.class.getResourceAsStream("/catalog.tsv")),StandardCharsets.UTF_8))){
            String line;
            while((line=in.readLine())!=null){
                String[] row=line.split("\\t");String k=row[0],kind=row[1];
                Item v=kind.equals("robe")?garment(k):new Gear(k,kind,weapon(k,kind));
                ALL.put(k,Registry.register(Registries.ITEM,id(k),v));
            }
        }catch(IOException e){throw new UncheckedIOException(e);}
    }
    static void registerGroup(){
        var group=net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup.builder()
            .displayName(Text.translatable("itemGroup.wuxia_rpg.armory"))
            .icon(()->item("moonfall_sword").getDefaultStack())
            .entries((context,entries)->{
                for(String kind:List.of("sword","saber","staff","fist","dart","sigil","manual","robe","charm","pill","special","material"))
                    for(var value:ALL.values()){
                        if(kind.equals(value instanceof Gear g?g.kind:"robe"))entries.add(value);
                    }
                for(int grade=1;grade<=4;grade++)
                    for(var value:ALL.values())if(value instanceof Gear g&&g.kind.equals("manual"))entries.add(Manual.stack(g.key,grade));
                for(var r:Brews.potions.values()){
                    entries.add(r.bottle(Items.POTION));entries.add(r.bottle(Items.SPLASH_POTION));entries.add(r.bottle(Items.LINGERING_POTION));
                }
                entries.add(Relics.altar);entries.add(Relics.seal);entries.add(Relics.furnace);
            }).build();
        Registry.register(Registries.ITEM_GROUP,id("armory"),group);
    }
    @Override public void appendTooltip(ItemStack stack,TooltipContext c,List<Text> lines,TooltipType type){
        if(spec!=null)lines.add(Text.literal("§6치명타 "+Math.round(100*spec.chance)+"% × "+spec.mult+
            (spec.cost>0?(spec.type==5?"  §d영력 ":"  §b내공 ")+spec.cost+" · "+(spec.cool/20f)+"초":"  §e3연타 충격")));
        if(kind.equals("manual")){
            var manual=stack.getOrDefault(Manual.DATA,new Manual(Manual.number(key),0));
            lines.add(Text.literal(Manual.NAMES[manual.grade()]+" §7· 우클릭 학습 · 높은 등급으로 승급"));
            int n=manual.art();
            String tip=n==5||n==6?"지속 시간 증가":n==9?"축지 비용 추가 감소":Arts.passive(n)?"장착 무공 위력 +"+(manual.grade()*2)+"%":
                (n==15?"저항 지속 시간":n==14?"회복량":"위력")+" +"+Manual.bonus(manual.grade())+"%";
            lines.add(Text.literal("§e"+tip));
        }
        var raw=Elixir.input(stack);
        if(raw!=null)lines.add(Text.literal("§6화로 · 용광로  "+raw.ticks+"틱 ("+(raw.ticks/20)+"초)"));
        if(form(stack)==Wire.Motion.HEAVY)lines.add(Text.literal("§6보조 손을 비우면 양손으로 잡습니다."));
        Grip.tooltip(stack,lines);
        if(!kind.equals("material")||key.equals("black_water_fang"))lines.add(Text.translatable("tip.wuxia_rpg."+key));
        if(spec!=null)lines.add(Text.literal("§b"+technique.title+" · "+(technique.shots==0?"범위":technique.shots+"갈래")+
            " "+technique.range+"칸"+(spec.type==3?" · 내공 12 · 3초":"")));
        if(technique!=null&&technique.effect==Technique.Effect.SEAL)
            lines.add(Text.literal("§aY 또는 허공 우클릭 · 투척   §6대상·블록 우클릭 · 부착"));
        if(spec!=null&&Grip.of(stack)!=Grip.STAR&&Grip.of(stack)!=Grip.TALISMAN)
            lines.add(Text.literal("§7"+(Grip.of(stack)==Grip.FAN||Grip.of(stack)==Grip.DAGGER?"잠행 + ":"")+"우클릭 유지 · 전방 방어 (처음 5틱 패링)"));
    }
    @Override public boolean hasGlint(ItemStack stack){
        return key.equals("black_water_fang")||key.equals("poison_skill_slab")||key.equals("tang_medal")||super.hasGlint(stack);
    }
    @Override public TypedActionResult<ItemStack> use(World w,PlayerEntity user,Hand hand){
        var stack=user.getStackInHand(hand);
        if(hand!=Hand.MAIN_HAND||kind.equals("material")||kind.equals("charm"))return TypedActionResult.pass(stack);
        var grip=Grip.of(stack);
        if(grip==Grip.STAR&&Grip.empty(stack)){
            if(user instanceof ServerPlayerEntity p){
                if(user.isSneaking()&&(p.isCreative()||p.getInventory().main.stream().anyMatch(it->it.isOf(Items.IRON_INGOT)))){
                    if(!p.isCreative())p.getInventory().main.stream().filter(it->it.isOf(Items.IRON_INGOT)).findFirst().orElseThrow().decrement(1);
                    stack.setDamage(0);msg(p,"§b암기 재장전 완료");
                }else msg(p,"§e잔탄 없음 · 철괴를 들고 웅크려 우클릭");
            }
            return TypedActionResult.consume(stack);
        }
        if(!Grip.meal(stack).isEmpty()||grip!=null&&grip!=Grip.STAR&&grip!=Grip.TALISMAN&&
                (user.isSneaking()||grip!=Grip.FAN&&grip!=Grip.DAGGER)){
            user.setCurrentHand(hand);
            return TypedActionResult.consume(stack);
        }
        if(user instanceof ServerPlayerEntity p && !p.isSpectator()){
            if(spec!=null)Combat.cast(p,spec);
            else consume(p,stack);
        }
        return TypedActionResult.success(stack,w.isClient());
    }
    static boolean cleanse(PlayerEntity p){
        return p.hasStatusEffect(StatusEffects.NAUSEA)||p.hasStatusEffect(StatusEffects.POISON);
    }
    static void quick(ServerPlayerEntity p,int action){
        var d=get(p).data;
        if(d.school==0){msg(p,"§e먼저 무공 계열을 선택하세요.");return;}
        var inv=p.getInventory();ItemStack hp=ItemStack.EMPTY,qi=ItemStack.EMPTY;
        Item ointment=item("wound_ointment"),pill=item("clear_mind_pill");
        for(int i=0;i<inv.size();i++){
            var stack=inv.getStack(i);
            if(stack.isOf(ointment))hp=stack;
            else if(stack.isOf(pill))qi=stack;
            if((action==8||!hp.isEmpty())&&(action==7||!qi.isEmpty()))break;
        }
        if(action==14){
            float lost=p.getMaxHealth()-p.getHealth();
            int missing=d.cap()-d.qi;boolean poison=cleanse(p);
            boolean heal=lost>0&&!hp.isEmpty(),mind=(missing>0||poison)&&!qi.isEmpty();
            if(lost<=0&&missing<=0&&!poison){msg(p,"§a회복이 필요하지 않습니다.");return;}
            if(!heal&&!mind){msg(p,"§e필요한 회복약이 없습니다.");return;}
            long now=clock(p);
            if(heal&&mind){
                if(d.healEnd>now||d.mindEnd>now)heal=d.healEnd<=d.mindEnd;
                else heal=p.getHealth()<=6||(!poison&&(lost>=8||missing<35));
            }
            action=heal?7:8;
        }
        var stack=action==7?hp:qi;
        if(stack.isEmpty()){msg(p,action==7?"§e금창약이 없습니다.":"§e청심환이 없습니다.");return;}
        ((Gear)stack.getItem()).consume(p,stack);
    }
    static void cycle(ServerPlayerEntity p){
        var inv=p.getInventory();
        for(int offset=1;offset<9;offset++){
            int slot=(inv.selectedSlot+offset)%9;
            if(inv.getStack(slot).getItem() instanceof Gear g&&g.spec!=null){
                inv.selectedSlot=slot;
                p.networkHandler.sendPacket(new net.minecraft.network.packet.s2c.play.UpdateSelectedSlotS2CPacket(slot));
                return;
            }
        }
    }
    static void drawTraits(ServerPlayerEntity p){
        var s=get(p);var d=s.data;
        if(d.traits!=0||d.choices!=0){msg(p,"§eK에서 체질을 확인하세요.");return;}
        if(!Social.pay(p,"constitution_ticket",5)){msg(p,"§e체질 뽑기권 5장이 필요합니다.");return;}
        while(Integer.bitCount(d.choices)<5)d.choices|=1<<p.getRandom().nextInt(8);
        d.markDirty();s.dirty=true;msg(p,"§6체질 다섯 개 중 둘을 선택하세요.");
    }
    void consume(ServerPlayerEntity p,ItemStack stack){
        if(Elixir.input(stack)!=null){msg(p,"§e미정련 영단은 화로나 용광로에서 정련하세요.");return;}
        if(key.equals("constitution_ticket")){drawTraits(p);return;}
        var s=get(p);var d=s.data;long now=clock(p);
        if(key.equals("selection_book")){Social.guide(p);return;}
        if(key.equals("sect_compass")){if(d.school>0)Hint.request(p,d.school==5?9:d.school+(p.isSneaking()?4:0));return;}
        if(d.school==0){msg(p,"§e먼저 /wuxia guide 로 계열을 선택하세요.");return;}
        var pill=Elixir.find(key);
        if(pill!=null){pill.take(p,stack);return;}
        if(kind.equals("manual")){
            if(!Manual.learn(p,this,stack))return;
        }else switch(key){
            case "poison_skill_slab"->{
                if(d.school!=4){msg(p,"§e암기 계열 전용 석판입니다.");return;}
                give(p,"jade_rain_manual");
            }
            case "tang_medal"->{d.contribution+=5;msg(p,"§6사천당가 공훈 · 공헌도 +5");}
            case "encounter_scroll"->{
                if(!Combat.ready(p,s,d.scrollEnd,0)||!Hint.request(p,0))return;
                d.scrollEnd=now+200;
            }
            case "wound_ointment"->{
                if(p.getHealth()>=p.getMaxHealth()){msg(p,"§a체력이 가득 찼습니다.");return;}
                if(!Combat.ready(p,s,d.healEnd,0))return;
                p.heal(8);d.healEnd=now+100;msg(p,"§a금창약 · 체력 회복");
            }
            case "clear_mind_pill"->{
                if(d.qi>=d.cap()&&!cleanse(p)){msg(p,"§a내공이 가득 찼습니다.");return;}
                if(!Combat.ready(p,s,d.mindEnd,0))return;
                d.energy(d.qi+35);p.removeStatusEffect(StatusEffects.NAUSEA);p.removeStatusEffect(StatusEffects.POISON);
                d.mindEnd=now+120;msg(p,"§b청심환 · 내공 회복 및 정화");
            }
            case "immortal_pill","immortal_elixir","thousand_year_lingzhi","immortal_peach"->{
                if(d.pills>=3){msg(p,"§c영약 복용 한도 3회에 도달했습니다.");return;}
                d.pills++;restore(p,d);p.setHealth(p.getMaxHealth());d.energy(d.cap());
            }
            case "thousand_year_snow_ginseng"->{if(d.bonus>=30)return;d.bonus+=10;d.energy(d.cap());}
            case "dragon_blood_pill"->{if(d.herbs>=2)return;d.herbs++;restore(p,d);}
            case "antidote_pill"->{p.removeStatusEffect(StatusEffects.POISON);p.removeStatusEffect(StatusEffects.WITHER);}
            case "soul_return_pill"->{p.setHealth(p.getMaxHealth());d.energy(d.cap());}
            case "dumpling"->{p.getHungerManager().add(6,.55f);p.heal(4);}
            case "jerky"->{p.getHungerManager().add(4,.7f);d.energy(d.qi+12);}
            case "rice_wine"->{p.removeStatusEffect(StatusEffects.POISON);d.energy(d.qi+24);}
            case "enlightenment_tea"->d.teaEnd=now+6000;
            default->{return;}
        }
        d.markDirty();s.dirty=true;
        if(!p.isUsingItem())Wire.cue(p,kind.equals("manual")||key.equals("encounter_scroll")?Wire.Motion.READ:Wire.Motion.DRINK,Item.getRawId(this));
        if(!key.equals("encounter_scroll"))stack.decrementUnlessCreative(1,p);
        MurimEffectType fx=switch(key){
            case "dragon_blood_pill"->ELIXIR_BLOOD;
            case "thousand_year_snow_ginseng"->ELIXIR_ICE;
            case "immortal_elixir","immortal_pill"->ELIXIR_BREAKTHROUGH;
            default->kind.equals("manual")||key.equals("encounter_scroll")?SKILL_MANUAL:ELIXIR_RECOVERY;
        };
        if(kind.equals("pill"))FocusPoint.aura(p,fx);
        else MurimEffectManager.spawn(fx,p.getWorld(),p.getPos(),p.getYaw(),0,1.9);
        s.sound.play(p,p.getPos(),ModSounds.JADE,1.2f);
    }
    static void restore(ServerPlayerEntity p,Profile d){
        adjust(p,GENERIC_MAX_HEALTH,"elixir",4*d.pills+2*d.marrow+2*d.rank()+(d.has(3)?4:0));
        adjust(p,GENERIC_ATTACK_DAMAGE,"blood",d.herbs+d.marrow);
    }
    static void adjust(ServerPlayerEntity p,RegistryEntry<EntityAttribute> attr,String key,int amount){
        var a=p.getAttributeInstance(attr);var id=id(key);
        if(a==null)return;
        var old=a.getModifier(id);
        if(old!=null&&old.value()==amount)return;
        if(old!=null)a.removeModifier(id);
        if(amount!=0)a.addTemporaryModifier(new EntityAttributeModifier(id,amount,ADD_VALUE));
    }
    @Override public boolean postHit(ItemStack stack,LivingEntity target,LivingEntity attacker){
        if(attacker instanceof ServerPlayerEntity p && spec!=null){
            FocusPoint.swing(p,this,false,0,false);
            var s=get(p);
            if(form(stack)==Wire.Motion.HEAVY){
                if(clock(p)-s.lastHeavy>42)s.heavyBeat=0;
                s.lastHeavy=clock(p);
                Wire.cue(p,Wire.Motion.HEAVY+s.heavyBeat);
                s.heavyBeat=(s.heavyBeat+1)%3;
            }
            if(spec.type==3){
                if(clock(p)-s.lastCombo>40)s.combo=0;
                s.lastCombo=clock(p);
                if(++s.combo==3){s.combo=0;if(s.data.passive()==29)s.data.energy(s.data.qi+4);target.takeKnockback(.8,p.getX()-target.getX(),p.getZ()-target.getZ());Wire.cue(p,form(stack));}
            }
            Practice.report(p,"@"+key,spec.type<=2?technique.fx:s.critical?SLASH_CRITICAL:SLASH_SPARK,target,target instanceof Actors.Friend?s.melee:s.before-Practice.health(target),false);
            Combat.success(p,target,s.melee,s.critical,spec,technique.fx);
            Grip.spend(p,1,false);
        }
        return true;
    }
    public static void beginMelee(Object attacker,Entity target){
        if(attacker instanceof ServerPlayerEntity p&&target instanceof LivingEntity e&&p.getMainHandStack().getItem() instanceof Gear g&&g.spec!=null)
            get(p).before=Practice.health(e);
    }
    public static float melee(Object attacker,float damage){
        if(attacker instanceof ServerPlayerEntity p && p.getMainHandStack().getItem() instanceof Gear g && g.spec!=null){
            var s=Wuxia.get(p);
            s.critical=Combat.crit(p,g.spec);
            s.melee=Combat.power(p,g.spec,damage,s.critical);
            if(g.spec.type()==3 && s.combo==2 && Wuxia.clock(p)-s.lastCombo<=40)s.melee+=g.spec.power();
            return s.melee;
        }
        return damage;
    }
}
