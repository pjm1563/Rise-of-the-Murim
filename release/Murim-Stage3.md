# Rise of the Murim 0.7.0 · 연단술

Minecraft Java 1.21.1, Java 21, Fabric Loader 0.20.1에서 서버와 모든 클라이언트의 모드 JAR을 함께 교체한다. 기존 무공·문파·영약 데이터는 유지된다.

## 조합과 정련

1. 아래 표의 재료를 각각 한 개씩 조합한다. 위치나 순서는 자유다. 미정련 영단은 먹을 수 없다.
2. 화로나 용광로의 윗칸에 미정련 영단, 아랫칸에 연료를 넣는다. 입력 아이템에 마우스를 올리면 서버가 동기화한 남은 시간과 틱이 보인다. 연료가 없거나 결과 칸이 막히면 툴팁에 안내가 붙는다.
3. 결과 칸에서 완성품을 꺼낸다. 무공 계열을 고른 뒤 주 손에 들고 우클릭하면 복용한다. 생존에서는 성공할 때만 한 개가 소모된다. 단축 회복은 기존 금창약과 청심환을 사용한다.

| 완성품 | 미정련 반죽 재료 | 화로와 용광로 | 주재료를 구할 수 있는 곳 |
|---|---|---:|---|
| 소환단 | 천년영지 · 꿀이 든 병 · 밀 | 1,200틱 · 60초 | 영지 군락, 대나무 동굴 |
| 화양단 | 매화 꽃잎 정수 · 블레이즈 가루 · 꿀이 든 병 | 1,500틱 · 75초 | 화산파 산문 |
| 혈마단 | 혈련 · 마교 혈정 · 가스트 눈물 | 1,800틱 · 90초 | 혈련 군락, 마교 제단과 본산 |
| 한빙단 | 만년설삼 · 한옥 · 눈덩이 | 2,100틱 · 105초 | 설삼 군락, 한옥 광맥과 빙굴 |
| 세수단 | 백옥 · 천년영지 · 혈련 · 자수정 조각 | 2,400틱 · 120초 | 백옥 광맥, 영지·혈련 군락 |

시간은 초당 20틱 기준이다. 서버 틱이 느려지거나 청크가 멈추면 실제 대기 시간이 달라진다. 시간은 아이템에 저장하지 않는다. 연료 부족과 결과 칸 막힘에 따른 진행도 변화는 게임의 제련 규칙을 따른다. 두 설비의 정련 시간은 같으며 연료 소모량은 다를 수 있다. 기존 전용 연단로의 금창약·청심환·선단 교환은 그대로 유지된다.

## 복용 효과

| 영단 | 복용 효과 | 전용 이펙트 |
|---|---|---|
| 소환단 | 체력 12와 내공 40 즉시 회복. 최초 3회까지 최대 내공 +10씩, 총 +30 | `ELIXIR_RECOVERY` |
| 화양단 | 60초간 화염 무공 피해 +30%, 화염 저항 | `ELIXIR_FIRE` |
| 혈마단 | 20초간 근접 공격력과 공격 무공 피해 +35%, 무림 치명타 확률 +25%p. 생존에서는 2초마다 체력 1 소모, 최소 1 유지 | `ELIXIR_BLOOD` |
| 한빙단 | 60초간 빙결 무공 피해 +30%, 방어력 +4, 화염 저항 | `ELIXIR_ICE` |
| 세수단 | 기본 공격력 +1, 최대 체력 +2와 체력 2 회복. 최대 3회, 영구 합계 공격력 +3과 최대 체력 +6 | `ELIXIR_BREAKTHROUGH` |

- 화양단은 용염, 적양, 혈염장, 홍련도륜과 화염부의 직접 피해를 강화한다. 발화 후속 피해는 그대로다.
- 한빙단은 현명, 빙월쌍섬, 빙혼, 빙백검강, 설화검결과 빙결부의 직접 피해를 강화한다.
- 세 가지 일시 효과는 서로 공존한다. 혈마단과 해당 속성 보정은 곱해서 적용한다. 같은 약효가 남아 있을 때는 동일 영단을 소모하지 않는다. 우유로 일시 효과를 해제할 수 있다.
- 소환단과 세수단의 상한은 기존 영약의 증가분과 별도로 저장된다. 소환단은 3회 이후에도 체력이나 내공이 부족하면 회복약으로 쓸 수 있다.
- 크리에이티브의 **무림 · 병기와 비급** 탭에서 미정련·완성품 10종을 찾을 수 있다. 권한 레벨 2 이상이면 가방 13칸을 비우고 `/murim testall`을 실행한다. 녹색 영약 상자에 기존 11종과 신규 10종이 함께 들어 있다.

## 0.7.0 검사 기록

[서버·클라이언트 검사](https://github.com/pjm1563/Rise-of-the-Murim/actions/runs/52359713061)에서 서버 GameTest 26건과 클라이언트 모델 150종을 확인했다. 미정련 영단 5종의 조합 결과를 화로와 용광로에 각각 넣어 마지막 한 틱 전과 정련 완료 시점의 입력·결과 칸을 대조했다. 최대 내공, 기본 공격력, 최대 체력의 3회 상한과 플레이어 저장, 중복 복용 차단, 미정련 상태의 복용 방지, 시험 상자 내용도 확인했다.

[멀티플레이 검사](https://github.com/pjm1563/Rise-of-the-Murim/actions/runs/52359712664)에서는 같은 컴퓨터에 띄운 Java 클라이언트 두 개가 첫 클라이언트의 통합 서버에 루프백으로 접속했다. 실제 화로 5개와 용광로 5개를 동시에 가동했다. 두 화면에서 정련 시간 툴팁이 줄어드는지, 서버가 지정한 틱에 정확히 한 개를 완성하는지 검사했다. 두 번째 플레이어는 복용 장면에서 관전자로 전환했다. 외부 전용 서버에서의 지연이나 다인 부하는 측정하지 않았다.

| 복용 후 무공 | 기본 피해 | 액션바 직접 피해 |
|---|---:|---:|
| 화양단 · 홍련도륜 | 10 | 13.0 |
| 한빙단 · 설화검결 | 9 | 11.7 |
| 혈마단 · 유성단검 | 9 | 20.0 |

직접 피해는 해당 녹화에서의 액션바 표시다. 치명타와 소수점 반올림에 따라 달라질 수 있다. 발화와 중독의 후속 피해는 제외했다. 두 클라이언트에서 복용 모션과 다섯 오라가 그려졌다. 혈마단의 20초 동안 체력 10이 소모됐고 효과가 끝난 후 세수단의 영구 보너스가 유지됐다.

게임 JAR SHA-256  0376510cfd217419f3fb857ffb53d89e3d0d409f48e205f2c3bdb6675274657e

## src/main/java/kr/wuxia/Elixir.java

```java
package kr.wuxia;

import java.util.HashMap;
import java.util.Map;
import kr.wuxia.effect.MurimEffectManager;
import kr.wuxia.effect.MurimEffectType;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.*;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import static kr.wuxia.Wuxia.*;
import static kr.wuxia.effect.MurimEffectType.*;

public enum Elixir {
    RESTORATION("restoration_pill",1200,ELIXIR_RECOVERY),
    SOLAR("solar_pill",1500,ELIXIR_FIRE),
    BLOOD("blood_fiend_pill",1800,ELIXIR_BLOOD),
    FROST("glacial_pill",2100,ELIXIR_ICE),
    MARROW("marrow_pill",2400,ELIXIR_BREAKTHROUGH);

    private static final Map<String,Elixir> ITEMS=new HashMap<>();
    public final String key,raw;
    public final int ticks;
    public final MurimEffectType fx;
    RegistryEntry<StatusEffect> effect;

    Elixir(String key,int ticks,MurimEffectType fx){
        this.key=key;this.raw="unrefined_"+key;this.ticks=ticks;this.fx=fx;
    }
    private static final class Essence extends StatusEffect {
        Essence(int color){super(StatusEffectCategory.BENEFICIAL,color);}
    }
    static void register(){
        for(var v:values()){
            ITEMS.put(v.key,v);ITEMS.put(v.raw,v);
        }
        SOLAR.effect=Registry.registerReference(Registries.STATUS_EFFECT,id("solar"),new Essence(0xff812f));
        BLOOD.effect=Registry.registerReference(Registries.STATUS_EFFECT,id("blood_fiend"),new Essence(0xce1840)
            .addAttributeModifier(EntityAttributes.GENERIC_ATTACK_DAMAGE,id("blood_fiend"),.35,EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
        FROST.effect=Registry.registerReference(Registries.STATUS_EFFECT,id("glacial"),new Essence(0x66dcff)
            .addAttributeModifier(EntityAttributes.GENERIC_ARMOR,id("glacial"),4,EntityAttributeModifier.Operation.ADD_VALUE));
    }
    static Elixir find(String key){return ITEMS.get(key);}
    public static Elixir input(ItemStack stack){
        if(stack.isEmpty()||!(stack.getItem() instanceof Gear g))return null;
        var item=find(g.key);
        return item!=null&&item.raw.equals(g.key)?item:null;
    }
    static boolean blood(ServerPlayerEntity p){return p.hasStatusEffect(BLOOD.effect);}
    static float amplify(ServerPlayerEntity p,MurimEffectType type,float damage){
        boolean elemental=switch(type){
            case SLASH_DRAGON,SLASH_SUN,SKILL_PALM,SKILL_EMBER,TALISMAN_FIRE->p.hasStatusEffect(SOLAR.effect);
            case SLASH_FROST,SLASH_MOON,SLASH_ICE_FIST,SKILL_GLACIER,SKILL_SNOW,TALISMAN_ICE->p.hasStatusEffect(FROST.effect);
            default->false;
        };
        return damage*(elemental?1.3f:1f)*(blood(p)?1.35f:1f);
    }
    static void step(ServerPlayerEntity p){
        var debt=p.getStatusEffect(BLOOD.effect);
        if(debt!=null&&debt.getDuration()%40==1&&p.getHealth()>1&&!p.isCreative()){
            p.setHealth(Math.max(1,p.getHealth()-1));
            MurimEffectManager.spawn(ELIXIR_BLOOD,p.getWorld(),p.getPos().add(0,.95,0),p.getYaw(),0,.64);
        }
    }
    void take(ServerPlayerEntity p,ItemStack stack){
        if(!stack.isOf(Gear.item(key))||stack.isEmpty()||!p.isAlive()||p.isSpectator())return;
        var s=get(p);var d=s.data;
        if(effect!=null&&p.hasStatusEffect(effect)){msg(p,"§e같은 영단의 약효가 남아 있습니다.");return;}
        float hp=p.getHealth();
        String line;
        switch(this){
            case RESTORATION -> {
                if(d.restorations>=3&&d.qi>=d.cap()&&hp>=p.getMaxHealth()){
                    msg(p,"§e내공과 체력이 가득 찼습니다.");return;
                }
                int before=d.qi;
                boolean grow=d.restorations<3;
                if(grow)d.restorations++;
                d.energy(d.qi+40);p.heal(12);
                line="회복 "+Math.round(p.getHealth()-hp)+" · 내공 +"+(d.qi-before)+(grow?" · 상한 +10":"");
            }
            case MARROW -> {
                if(d.marrow>=3){msg(p,"§e세수단 복용 한도 3회에 도달했습니다.");return;}
                d.marrow++;Gear.restore(p,d);p.heal(2);
                line="공격력 +1 · 최대 체력 +2 ("+d.marrow+"/3)";
            }
            case SOLAR,FROST -> {
                p.addStatusEffect(new StatusEffectInstance(effect,1200,0,false,false,true));
                p.addStatusEffect(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE,1200,0,false,false,true));
                line=(this==SOLAR?"화염 무공 +30%":"빙결 무공 +30% · 방어 +4")+" · 화염 저항 60초";
            }
            case BLOOD -> {
                p.addStatusEffect(new StatusEffectInstance(effect,400,0,false,false,true));
                line="공격 +35% · 치명타 +25%p · 2초마다 체력 −1";
            }
            default -> throw new IllegalStateException();
        }
        var item=stack.getItem();
        Wire.cue(p,Wire.Motion.DRINK,Item.getRawId(item));
        stack.decrementUnlessCreative(1,p);
        d.markDirty();s.dirty=true;
        MurimEffectManager.spawn(fx,p.getWorld(),p.getPos().add(0,this==BLOOD?1:0,0),p.getYaw(),0,2.15);
        s.sound.play(p,p.getPos(),ModSounds.JADE,1.1f+ordinal()*.08f);
        p.sendMessage(Text.literal("§6[").append(item.getName()).append(" §7| §b"+fx.name()+" §7| §a"+line+
            " §7| §fHP "+Math.round(p.getHealth())+"§6]"),true);
    }
}
```

## src/main/java/kr/wuxia/Gear.java

```java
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
            case "dagger" -> new Spec(4,6,1.85,.13,1.65,.03,0,0,11,24,9,false,false);
            case "shuriken" -> new Spec(4,3,2.5,.12,1.6,.07,0,0,4,10,4,false,false);
            case "fire_talisman","ice_talisman","lightning_talisman","binding_talisman","detonation_talisman","healing_talisman" -> TalismanType.byKey(k).spec();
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
        return new Settings().maxCount(w!=null||k.endsWith("_talisman")||k.equals("sect_compass")?1:64).attributeModifiers(b.build());
    }
    Gear(String k,String kind,Spec spec){
        super(kind.equals("manual")?settings(spec,k).component(Manual.DATA,new Manual(Manual.number(k),0)):settings(spec,k));key=k;this.kind=kind;this.spec=spec;
        technique=spec==null?null:Technique.valueOf(k);
    }
    public static int style(ItemStack stack){
        if(!(stack.getItem() instanceof Gear g)||g.spec==null)return 0;
        return g.spec.type==5?Wire.Motion.SIGIL:g.kind.equals("staff")?Wire.Motion.STAFF:g.spec.type;
    }
    public static int form(ItemStack stack){
        if(!(stack.getItem() instanceof Gear g))return 0;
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
            case fire_talisman,ice_talisman,lightning_talisman,binding_talisman,detonation_talisman,healing_talisman->(TalismanType.byKey(g.key).ordinal()-2.5f)*.13f;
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
    @Override public int getMaxUseTime(ItemStack stack,LivingEntity user){return spec!=null?72000:0;}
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
        if(!kind.equals("material"))lines.add(Text.translatable("tip.wuxia_rpg."+key));
        if(spec!=null)lines.add(Text.literal("§b"+technique.title+" · "+(technique.shots==0?"범위":technique.shots+"갈래")+
            " "+technique.range+"칸"+(spec.type==3?" · 내공 12 · 3초":"")));
        if(technique!=null&&technique.effect==Technique.Effect.SEAL)
            lines.add(Text.literal("§aY 또는 허공 우클릭 · 투척   §6대상·블록 우클릭 · 부착"));
        if(spec!=null)lines.add(Text.literal("§7잠행 + 우클릭 유지 · 전방 방어 (내공 6)"));
    }
    @Override public TypedActionResult<ItemStack> use(World w,PlayerEntity user,Hand hand){
        var stack=user.getStackInHand(hand);
        if(hand!=Hand.MAIN_HAND||kind.equals("material")||kind.equals("charm"))return TypedActionResult.pass(stack);
        if(spec!=null && (user.isSneaking() || spec.type==3)){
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
            case "enlightenment_tea"->d.teaEnd=now+6000;
            default->{return;}
        }
        d.markDirty();s.dirty=true;
        Wire.cue(p,kind.equals("manual")||key.equals("encounter_scroll")?Wire.Motion.READ:Wire.Motion.DRINK,Item.getRawId(this));
        if(!key.equals("encounter_scroll"))stack.decrementUnlessCreative(1,p);
        MurimEffectType fx=switch(key){
            case "dragon_blood_pill"->ELIXIR_BLOOD;
            case "thousand_year_snow_ginseng"->ELIXIR_ICE;
            case "immortal_elixir","immortal_pill"->ELIXIR_BREAKTHROUGH;
            default->kind.equals("manual")||key.equals("encounter_scroll")?SKILL_MANUAL:ELIXIR_RECOVERY;
        };
        MurimEffectManager.spawn(fx,p.getWorld(),fx==ELIXIR_BLOOD?p.getPos().add(0,1,0):p.getPos(),p.getYaw(),0,1.9);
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
            if(spec.type()<=2)MurimEffectManager.spawn(technique.fx,p.getWorld(),p.getPos().add(0,1,0).add(p.getRotationVec(1).multiply(1.5)),p.getYaw(),p.getPitch(),1.35);
            var s=get(p);
            if(spec.type==3){
                if(clock(p)-s.lastCombo>40)s.combo=0;
                s.lastCombo=clock(p);
                if(++s.combo==3){s.combo=0;if(s.data.passive()==29)s.data.energy(s.data.qi+4);target.takeKnockback(.8,p.getX()-target.getX(),p.getZ()-target.getZ());Wire.cue(p,form(stack));}
            }
            Practice.report(p,"@"+key,spec.type<=2?technique.fx:s.critical?SLASH_CRITICAL:SLASH_SPARK,target,target instanceof Actors.Friend?s.melee:s.before-Practice.health(target),false);
            Combat.success(p,target,s.melee,s.critical,spec);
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
```

## src/main/java/kr/wuxia/Combat.java

```java
package kr.wuxia;

import kr.wuxia.effect.MurimEffectManager;
import static kr.wuxia.effect.MurimEffectType.*;

import net.minecraft.entity.*;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.effect.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.*;
import static kr.wuxia.Wuxia.*;

final class Combat {
    static final Gear.Spec PALM=new Gear.Spec(7,0,0,.05,1.5,0,0,0,18,100,9,false,false);
    static boolean guard(ServerPlayerEntity p,net.minecraft.entity.damage.DamageSource src,float amount){
        if(amount<=0 || !Gear.guarding(p) || src.isIn(net.minecraft.registry.tag.DamageTypeTags.BYPASSES_SHIELD)
            || !(src.getSource() instanceof LivingEntity || src.isIn(net.minecraft.registry.tag.DamageTypeTags.IS_PROJECTILE)))return false;
        var from=src.getPosition();
        if(from==null)return false;
        var s=get(p);long now=clock(p);
        if(now<s.nextGuard || s.data.qi<(s.data.passive()==21?3:6))return false;
        double dx=from.x-p.getX(),dz=from.z-p.getZ();
        Vec3d front=Vec3d.fromPolar(0,p.getYaw());
        double dot=dx*front.x+dz*front.z;
        if(dot<=0 || dot*dot<.25*(dx*dx+dz*dz))return false;
        int cost=s.data.passive()==21?3:6;
        s.nextGuard=now+12;s.data.energy(s.data.qi-cost);s.dirty=true;
        MurimEffectManager.spawn(SLASH_SPARK,p.getWorld(),p.getEyePos().add(front.multiply(.7)),p.getYaw(),0,1);
        s.sound.play(p,p.getPos(),ModSounds.HIT,1.5f);
        Wire.cue(p,Wire.Motion.PARRY);msg(p,"§b✦ 막기 · 내공 −"+cost);return true;
    }
    static boolean ready(ServerPlayerEntity p,Session s,long end,int cost){
        long left=end-clock(p);
        if(left>0){long d=(left+1)/2;msg(p,"§e재사용 대기: "+d/10+"."+d%10+"초");return false;}
        if(s.data.qi<cost){msg(p,"§c내공이 부족합니다.");return false;}
        return true;
    }
    static boolean readyResource(ServerPlayerEntity p,Session s,int amount,boolean spirit){
        if(!ready(p,s,s.data.attackEnd,spirit?0:amount))return false;
        if(spirit&&s.data.spirit<amount){msg(p,"§d영력이 부족합니다.");return false;}
        return true;
    }
    static void cast(ServerPlayerEntity p,Gear.Spec spec){cast(p,spec,null);}
    static void cast(ServerPlayerEntity p,Gear.Spec spec,TalismanType.Contact contact){
        var s=get(p);var d=s.data;
        boolean palm=spec==PALM;
        if(palm){
            if(p.isUsingItem()||p.isSleeping())return;
            if(d.school==0||(d.books&128)==0){msg(p,"§e혈염장 비급을 먼저 읽으세요.");return;}
            if(p.getHealth()<=2){msg(p,"§c혈염장을 펼칠 체력이 부족합니다.");return;}
        }else if(d.school!=spec.type() || (d.books & (1L<<Arts.foundation(spec.type())))==0){msg(p,"§e해당 계열의 입문 비급을 먼저 읽으세요.");return;}
        int cost=palm?spec.cost():Gear.cost(p);
        if(!readyResource(p,s,cost,spec.type()==5))return;
        if(palm){
            int slot=0;while(slot<s.bolts.length&&s.bolts[slot]!=null)slot++;
            if(slot==s.bolts.length)return;
            s.bolts[slot]=new Bolt(p,spec,0,null,Manual.power(d,7,spec.power()),new Bolt.Volley());
            p.setHealth(p.getHealth()-2);
        }else{
            if(!(p.getMainHandStack().getItem() instanceof Gear weapon)||weapon.spec!=spec)return;
            float power=spec.type()==3?spec.power()+4:spec.power();
            power=Manual.power(d,Arts.foundation(d.school),power);
            if(weapon.technique==Technique.shuriken)power*=1+Manual.bonus(d.grade(35))/200f;
            if(contact!=null){
                if(weapon.technique.effect!=Technique.Effect.SEAL||s.seal!=null)return;
                TalismanType.attach(p,weapon.technique,spec,power,contact);
            }else if(!weapon.technique.launch(p,spec,power))return;
            Manual.aura(p,Math.max(Manual.foundation(d),weapon.technique==Technique.shuriken?d.grade(35):0));
        }
        if(spec.type()==5)d.spirit(d.spirit-cost);else d.energy(d.qi-cost);
        d.attackEnd=clock(p)+(spec.type()==3?60:spec.cool());s.dirty=true;
        Wire.cue(p,contact!=null?Wire.Motion.PRESS:palm?Wire.Motion.PALM:Gear.form(p.getMainHandStack()));
        if(palm)MurimEffectManager.spawn(SKILL_PALM,p.getWorld(),p.getEyePos().add(p.getRotationVec(1)),p.getYaw(),p.getPitch(),1.1);
        else if(contact==null&&p.getMainHandStack().getItem() instanceof Gear g&&g.technique.shots>0)
            MurimEffectManager.spawn(g.technique.effect==Technique.Effect.SEAL?TALISMAN_FLIGHT:g.technique.fx,p.getWorld(),p.getEyePos().add(p.getRotationVec(1).multiply(1.25)),p.getYaw(),p.getPitch(),1.12);
        s.sound.play(p,p.getPos(),ModSounds.CUT,spec.type()==2?.78f:1.08f);
    }
    static boolean crit(ServerPlayerEntity p,Gear.Spec w){
        return p.getRandom().nextDouble()<w.chance()+(Gear.jade(p)?.06:0)+(Elixir.blood(p)?.25:0);
    }
    static float power(ServerPlayerEntity p,Gear.Spec w,float base,boolean critical){
        var d=get(p).data;
        if(d.has(0))base++;
        if(d.passive()==19&&p.getHealth()<=p.getMaxHealth()*.5f)base+=2;
        return (float)((base+d.rank()*.45+Profile.tier(d.skills,0)*.75)*(critical?Math.min(2.2,w.mult()+(Gear.jade(p)?.15:0)):1));
    }
    static int conditionBonus(Profile d,LivingEntity target){
        return (d.passive()==25&&target.hasStatusEffect(StatusEffects.SLOWNESS))||
               (d.passive()==31&&target.hasStatusEffect(StatusEffects.POISON))?2:0;
    }
    static boolean hit(ServerPlayerEntity p,LivingEntity target,Gear.Spec spec,float base,String name,kr.wuxia.effect.MurimEffectType fx){
        if(target instanceof ServerPlayerEntity other && Social.allies(p,other))return false;
        base+=conditionBonus(get(p).data,target);
        boolean critical=crit(p,spec);
        float damage=Elixir.amplify(p,fx,power(p,spec,base,critical));
        float before=Practice.health(target);
        if(!target.damage(p.getDamageSources().playerAttack(p),damage)){
            Practice.report(p,name,fx,target,0,false);
            return false;
        }
        Practice.report(p,name,fx,target,target instanceof Actors.Friend?damage:before-Practice.health(target),false);
        success(p,target,damage,critical,spec);
        return true;
    }
    static void success(ServerPlayerEntity p,LivingEntity target,float damage,boolean crit,Gear.Spec spec){
        var s=get(p);var d=s.data;long now=clock(p);
        if(crit&&d.passive()==17)d.energy(d.qi+2);
        if(crit && Gear.jade(p)&&now>=d.jadeEnd){d.energy(d.qi+2);d.jadeEnd=now+30;d.markDirty();}
        if(!(target instanceof Actors.Friend)){
            d.gain((now<d.teaEnd?2:1)+(spec.wood()&&p.getRandom().nextInt(10)==0?1:0));
        }
        if(spec.cold())target.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS,60,1,false,false,true));
        if(spec==PALM){target.setOnFireFor(3);MurimEffectManager.spawn(SKILL_VOLCANIC,p.getWorld(),target.getPos(),0,0,2.2);}
        var at=target.getPos().add(0,target.getHeight()*.55,0);
        MurimEffectManager.spawn(crit?SLASH_CRITICAL:SLASH_SPARK,p.getWorld(),at,p.getYaw(),0,crit?.96:.56);
        s.sound.play(p,at,ModSounds.HIT,crit?1.22f:1f);

    }
    static void dash(ServerPlayerEntity p,Session s){
        int cost=s.data.dashCost();
        if(s.data.school==0||p.hasVehicle()||p.isSleeping()||p.isUsingItem()||!ready(p,s,s.data.moveEnd,cost))return;
        double range=Gear.equipped(p,EquipmentSlot.FEET,"qianzhi_boots")?8:Gear.equipped(p,EquipmentSlot.FEET,"qingfeng_boots")?7:6;
        Vec3d start=p.getPos(),v=Vec3d.fromPolar(0,p.getYaw());var w=p.getServerWorld();
        int steps=0;
        for(int i=1;i<=range*4;i++){
            var delta=v.multiply(i*.25);var box=p.getBoundingBox().offset(delta);
            if(!w.getWorldBorder().contains(box)||!w.getChunkManager().isChunkLoaded(MathHelper.floor(start.x+delta.x)>>4,MathHelper.floor(start.z+delta.z)>>4)||!w.isSpaceEmpty(p,box))break;
            steps=i;
        }
        if(steps<3){msg(p,"§e길이 막혔습니다.");return;}
        s.data.energy(s.data.qi-cost);s.data.moveEnd=clock(p)+(s.data.passive()==27?20:40);
        MurimEffectManager.spawn(SKILL_STEP,w,start,p.getYaw(),0,1.1);
        for(int i=4;i<steps;i+=4)MurimEffectManager.spawn(TRAIL_DASH,w,start.add(v.multiply(i*.25)).add(0,.65,0),p.getYaw(),0,1);
        var end=start.add(v.multiply(steps*.25));p.requestTeleport(end.x,end.y,end.z);
        MurimEffectManager.spawn(SKILL_STEP,w,end,p.getYaw(),0,1.9);s.sound.play(p,end,ModSounds.DASH,1);
        Wire.cue(p,Wire.Motion.DASH);
        msg(p,"§b✦ [축지법] §f바람을 가릅니다!");
    }
    static void jump(ServerPlayerEntity p,Session s){
        if(p.isOnGround()||p.hasVehicle()||p.isFallFlying()||p.isTouchingWater()||p.getAbilities().flying||s.extra!=0)return;
        boolean fly=(s.data.books&64)!=0 && p.isSneaking();
        boolean cliff=(s.data.blessings&2)!=0;
        if(!fly&&!cliff&&(s.data.books&32)==0)return;
        int cost=fly?28:10;
        if(!ready(p,s,s.data.moveEnd,cost))return;
        s.extra=1;s.data.energy(s.data.qi-cost);s.data.moveEnd=clock(p)+(fly?200:50);
        p.addVelocity(0,Math.max(0,.58-p.getVelocity().y),0);p.velocityModified=true;p.fallDistance=0;
        if(fly||cliff)p.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOW_FALLING,fly?120+10*s.data.grade(6):50+5*s.data.grade(5),0,false,false,true));
        s.dash=18;s.trailX=p.getX();s.trailY=p.getY();s.trailZ=p.getZ();
        MurimEffectManager.spawn(SKILL_STEP,p.getWorld(),p.getPos(),p.getYaw(),0,1.2);s.sound.play(p,p.getPos(),ModSounds.DASH,1.25f);
        Wire.cue(p,Wire.Motion.LEAP);
        msg(p,fly?"§b✦ 어검비행":cliff?"§b✦ 낙엽보":"§b✦ 답설무흔");
    }
    static void trail(ServerPlayerEntity p,Session s){
        s.dash--;
        if(p.squaredDistanceTo(s.trailX,s.trailY,s.trailZ)<1)return;
        s.trailX=p.getX();s.trailY=p.getY();s.trailZ=p.getZ();
        MurimEffectManager.spawn(Gear.equipped(p,EquipmentSlot.FEET,"qianzhi_boots")?TRAIL_FROST:TRAIL_DASH,p.getWorld(),p.getPos(),p.getYaw(),-60,.8);
    }
}
```

## src/main/java/kr/wuxia/Profile.java

```java
package kr.wuxia;

import net.minecraft.nbt.*;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.world.PersistentState;
import java.util.*;

public final class Profile extends PersistentState {
    static final Type<Profile> TYPE=new Type<>(Profile::new, Profile::read, null);
    static Profile of(ServerPlayerEntity p) {
        return p.getServer().getOverworld().getPersistentStateManager().getOrCreate(TYPE,"wuxia_rpg_"+p.getUuidAsString());
    }
    public static final int[] CAPS={60,80,105,135,170,210};
    static final int[] LEVELS={0,12,35,80,150,250};
    public int qi=60, xp, skills, school, sect, pills, contribution, bonus, herbs;
    int restorations,marrow;
    public long books;
    final byte[] grades=new byte[Manual.COUNT];
    int grade(int book){
        return book>0&&book<grades.length&&(books&(1L<<book))!=0?grades[book]:0;
    }
    int spirit=40,blessings,choices,traits;
    boolean issued;
    public static final String[] TRAITS={"천무지체","태음지체","영맥지체","금강지체","비연지체","순양지체","구음지체","무골"};
    public static final String[] BENEFITS={"피해 +1","내공 상한 +20","영력 상한 +20","체력 +4","축지 비용 −3","초당 내공 +1","초당 영력 +1","숙련 획득 +1"};
    boolean has(int index){return (traits&(1<<index))!=0;}
    int spiritCap(){return 40+(has(2)?20:0)+((blessings&1)!=0?20:0);}
    void spirit(int value){
        int next=Math.clamp(value,0,spiritCap());
        if(next!=spirit){spirit=next;markDirty();}
    }
    boolean pick(int mask){
        if(traits!=0||Integer.bitCount(mask)!=2||(mask&choices)!=mask)return false;
        traits=mask;choices=0;markDirty();return true;
    }
    int slots;
    int passive(){return Arts.at(slots,2);}
    public static int dashCost(int skills,int slots,int traits,int grade){
        return Math.max(1,dashCost(skills)-(Arts.at(slots,2)==9?3+grade:0)-((traits&16)!=0?3:0));
    }
    int dashCost(){return dashCost(skills,slots,traits,grade(9));}
    boolean equip(int slot,int book){
        if(slot<0||slot>2||school==0)return false;
        if(book!=0&&(!Arts.unlocked(book,school,sect,books)||(slot==2)!=Arts.passive(book)))return false;
        if(book!=0&&slot<2&&Arts.at(slots,1-slot)==book)slots&=~(63<<(6*(1-slot)));
        slots=(slots&~(63<<(6*slot)))|(book<<(6*slot));
        markDirty();return true;
    }
    long attackEnd, moveEnd, healEnd, mindEnd, scrollEnd, teaEnd, jadeEnd;
    final Map<String,Spot> spots=new LinkedHashMap<>();
    public record Spot(String dim, long pos) {}
    public static int rank(int xp){int i=0;while(i<5&&xp>=LEVELS[i+1])i++;return i;}
    int rank(){return rank(xp);}
    public static int threshold(int rank){return LEVELS[rank];}
    public static int tier(int skills,int branch){return (skills>>(branch*2))&3;}
    public static int points(int xp,int skills){return rank(xp)-tier(skills,0)-tier(skills,1)-tier(skills,2);}
    public static int dashCost(int skills){return 15-2*tier(skills,2);}
    boolean train(int branch){
        if(school==0||branch<0||branch>2||tier(skills,branch)>=2||points(xp,skills)<=0)return false;
        skills+=1<<(branch*2);markDirty();return true;
    }
    int cap(){return CAPS[rank()]+bonus+10*restorations+(has(1)?20:0);}
    void energy(int v){int q=Math.clamp(v,0,cap()); if(q!=qi){qi=q;markDirty();}}
    void gain(int v){if(v>0 && xp<1000000){xp=Math.min(1000000,xp+v+(has(7)?1:0));markDirty();}}
    boolean choose(int n){if(n<1||n>5||school!=0)return false;school=n;markDirty();return true;}
    boolean join(int n){if(n<1||n>9||Wuxia.lineage(n)!=school||sect!=0)return false;sect=n;markDirty();return true;}
    boolean hasSpace(String key){
        return spots.containsKey(key)||key.equals("back")||spots.size()<(spots.containsKey("back")?65:64);
    }
    boolean remember(String name,Spot pos){
        if(pos.equals(spots.get(name)) || !hasSpace(name))return false;
        spots.put(name,pos);markDirty();return true;
    }
    boolean forget(String key){if(spots.remove(key)==null)return false;markDirty();return true;}
    static Profile read(NbtCompound n, RegistryWrapper.WrapperLookup lookup) {
        var p=new Profile();
        p.qi=n.contains("q")?n.getInt("q"):60;p.xp=n.getInt("x");p.school=n.getInt("s");p.sect=n.getInt("f");
        p.pills=n.getInt("p");p.books=n.getLong("b");p.contribution=n.getInt("c");p.bonus=n.getInt("m");p.herbs=n.getInt("h");
        p.restorations=Math.clamp(n.getInt("restorations"),0,3);
        p.marrow=Math.clamp(n.getInt("marrow"),0,3);
        p.issued=n.getBoolean("issued");
        p.blessings=n.getInt("blessings")&7;
        p.traits=n.getInt("traits")&255;p.choices=n.getInt("choices")&255;
        if(Integer.bitCount(p.traits)!=2)p.traits=0;
        if(p.traits!=0||Integer.bitCount(p.choices)!=5)p.choices=0;
        if(n.contains("spirit"))p.spirit=Math.clamp(n.getInt("spirit"),0,p.spiritCap());
        var levels=n.getByteArray("grades");
        for(int i=1;i<Math.min(levels.length,p.grades.length);i++)
            if((p.books&(1L<<i))!=0&&levels[i]>0&&levels[i]<5)p.grades[i]=levels[i];
        int saved=n.getInt("arts");
        for(int slot=0;slot<3;slot++){
            int book=Arts.at(saved,slot);
            if(book!=0)p.equip(slot,book);
        }
        p.setDirty(false);
        p.attackEnd=n.getLong("a");p.moveEnd=n.getLong("d");p.healEnd=n.getLong("w");p.mindEnd=n.getLong("i");
        p.scrollEnd=n.getLong("r");p.teaEnd=n.getLong("t");p.jadeEnd=n.getLong("j");
        int skills=n.getInt("u");
        if(skills>=0&&skills<64&&points(p.xp,skills)>=0&&tier(skills,0)<3&&tier(skills,1)<3&&tier(skills,2)<3)p.skills=skills;
        NbtCompound places=n.getCompound("loc");
        for(String k:places.getKeys()){
            var v=places.getCompound(k);
            if(p.hasSpace(k))p.spots.put(k,new Spot(v.contains("d")?v.getString("d"):"minecraft:overworld",v.getLong("p")));
        }
        return p;
    }
    private static void put(NbtCompound n,String k,int v){if(v!=0)n.putInt(k,v);}
    private static void expiry(NbtCompound n,String k,long v){if(v>0)n.putLong(k,v);}
    @Override public NbtCompound writeNbt(NbtCompound n, RegistryWrapper.WrapperLookup lookup){
        if(qi!=60)n.putInt("q",qi);
        put(n,"x",xp);put(n,"s",school);put(n,"f",sect);put(n,"p",pills);if(books!=0){n.putLong("b",books);n.putByteArray("grades",grades.clone());}
        put(n,"restorations",restorations);put(n,"marrow",marrow);
        if(issued)n.putBoolean("issued",true);
        if(spirit!=40)n.putInt("spirit",spirit);
        put(n,"choices",choices);put(n,"traits",traits);put(n,"blessings",blessings);
        put(n,"arts",slots);put(n,"u",skills);put(n,"c",contribution);put(n,"m",bonus);put(n,"h",herbs);
        expiry(n,"a",attackEnd);expiry(n,"d",moveEnd);expiry(n,"w",healEnd);expiry(n,"i",mindEnd);
        expiry(n,"r",scrollEnd);expiry(n,"t",teaEnd);expiry(n,"j",jadeEnd);
        if(!spots.isEmpty()){
            var places=new NbtCompound();
            spots.forEach((k,v)->{
                var t=new NbtCompound();
                if(!v.dim.equals("minecraft:overworld"))t.putString("d",v.dim);
                t.putLong("p",v.pos);places.put(k,t);
            });
            n.put("loc",places);
        }
        return n;
    }
}
```

## src/main/java/kr/wuxia/Wuxia.java

```java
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
    public static final String[] SECTS={"무소속","화산파","마교","소림사","당가","북해빙궁","풍운도문","개방","오독교","무당파"};
    public static int lineage(int sect){return sect==9?5:sect==0?0:1+(sect-1)%4;}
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
        final SoundHelper sound=new SoundHelper();
        final Bolt[] bolts=new Bolt[Bolt.MAX_ACTIVE_PER_OWNER];
        long nextInput, nextMarker, nextGuide, nextTravel, lastCombo, nextNpc,nextGuard;
        int trader=-1;
        boolean debug;
        float before;
        TalismanType.Cast seal;
        int combo, dash, extra, lastQi=-1,lastXp=-1,lastSect=-1,lastSchool=-1,lastFlags=-1,lastCost=-1,lastMax=-1,lastSpirit=-1,lastSlots=-1,lastChoices=-1,lastTraits=-1,lastBlessings=-1;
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
            Elixir.step(p);
            for(int i=0;i<bolts.length;i++)if(bolts[i]!=null&&!bolts[i].tick(p,this))bolts[i]=null;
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
            int phase=p.age+p.getId();
            if(phase%20==0 && data.school!=0){
                data.spirit(data.spirit+1+(data.has(6)?1:0)+(data.passive()==33?2:0)+(meditating?4:0));
                data.energy(data.qi+1+(data.has(5)?1:0)+((data.blessings&4)!=0?1:0)+(data.passive()==8?1:0)+Profile.tier(data.skills,1)+(meditating?6:0)+(data.sect==2?1:0));
                if((data.books&32)!=0&&p.isTouchingWater()&&p.isSprinting()&&!p.isSubmergedInWater()){
                    p.addStatusEffect(new net.minecraft.entity.effect.StatusEffectInstance(net.minecraft.entity.effect.StatusEffects.DOLPHINS_GRACE,30,0,false,false));
                }
                if(meditating)MurimEffectManager.spawn(SKILL_MEDITATE,p.getWorld(),p.getPos(),0,0,1.8);
                if(data.sect>0 && Gear.equipped(p,EquipmentSlot.CHEST,"sect_robe") && p.isSprinting())
                    MurimEffectManager.spawn(switch(data.sect){
                        case 1->SKILL_BLOSSOMS;case 2->SKILL_SCYTHE;case 3->SKILL_CHIME;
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
        else if(action>=20&&action<=28&&p.isCreative())enter(p,action-19,p.getBlockPos());
        else if(action>=32&&action<140){
            if(!s.data.equip((action-32)/36,(action-32)%36))return;
            s.sound.play(p,p.getPos(),ModSounds.JADE,1.15f);
        }else if(action>=140&&action<204){
            int pair=action-140;
            if(!s.data.pick((1<<(pair/8))|(1<<(pair%8))))return;
            Gear.restore(p,s.data);
            MurimEffectManager.spawn(SKILL_MANUAL,p.getWorld(),p.getPos(),0,0,2);
        }else if(action==204)Gear.drawTraits(p);
        else if(action>=220&&action<227)Market.purchase(p,action-220);
        else if(action>=210&&action<210+Market.TOWNS.length)Hint.tradingRoute(p,action-210);
        else if(action>=206&&action<=208)Hint.request(p,16+action-206);
        else return;
        s.dirty=true;
    }
    static boolean enter(ServerPlayerEntity p,int school,BlockPos pos){
        var s=get(p);
        if(school>0&&school<=9&&s.data.sect==0&&lineage(school)==s.data.school&&!s.data.hasSpace(Hint.POINTS[school])){
            msg(p,"§e지도 공간이 부족합니다. /delhome 으로 거점을 삭제하세요.");return false;
        }
        if(school<=0||school>9||!s.data.join(school)){
            msg(p,s.data.sect!=0?"§e이미 문파에 입문했습니다.":"§c선택한 무공 계열과 일치해야 합니다.");return false;
        }
        ItemStack robe=new ItemStack(Gear.item("sect_robe"));
        robe.set(net.minecraft.component.DataComponentTypes.CUSTOM_MODEL_DATA,new net.minecraft.component.type.CustomModelDataComponent(school==9?0:lineage(school)));
        robe.set(net.minecraft.component.DataComponentTypes.CUSTOM_NAME,Text.literal(SECTS[school]+" 제식 도포"));
        p.getInventory().offerOrDrop(robe);
        if(!p.isCreative()||!pos.equals(p.getBlockPos()))mark(p,Hint.POINTS[school],pos);
        if(school==9)give(p,"ward_talisman");
        give(p,Arts.get(14+2*school).item());give(p,Arts.get(15+2*school).item());
        s.dirty=true;
        msg(p,"§6✦ "+SECTS[school]+" 입문을 축하합니다!");
        MurimEffectManager.spawn(SKILL_MANUAL,p.getWorld(),p.getPos(),0,0,1.6);
        s.sound.play(p,p.getPos(),ModSounds.JADE,1f);return true;
    }
    @Override public void onInitialize(){
        ModSounds.init(); Elixir.register(); Manual.register(); MurimEffectManager.register(); Gear.register(); TalismanType.register(); WildLoot.register(); Relics.register(); Gear.registerGroup(); Actors.register(); SectStructure.register(); Wire.register();
        CommandRegistrationCallback.EVENT.register((dispatcher,access,env)->{Social.register(dispatcher);Practice.register(dispatcher);});
        ServerPlayConnectionEvents.JOIN.register((handler,sender,server)->attach(handler.player,true));
        ServerPlayConnectionEvents.DISCONNECT.register((handler,server)->{
            var id=handler.player.getUuid();ONLINE.remove(id);Social.leave(id);Hint.cancel(id);
        });
        ServerEntityWorldChangeEvents.AFTER_PLAYER_CHANGE_WORLD.register((p,from,to)->{
            Hint.cancel(p.getUuid());Social.cancel(p.getUuid());attach(p,false);
        });
        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer,newPlayer,alive)->attach(newPlayer,false));
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity,src,amount)->{
            if(entity instanceof ServerPlayerEntity p){
                if(src.getAttacker() instanceof ServerPlayerEntity a && Social.allies(a,p))return false;
                get(p).meditating=false;
                if(Combat.guard(p,src,amount))return false;
            }
            return true;
        });
        ServerLivingEntityEvents.AFTER_DEATH.register((entity,src)->{
            if(entity instanceof Actors.Enemy mob && src.getAttacker() instanceof ServerPlayerEntity p)
                Social.reward(p,mob.boss());
        });
        ServerTickEvents.END_SERVER_TICK.register(server->{
            long now=server.getOverworld().getTime();
            var list=server.getPlayerManager().getPlayerList();
            for(int i=0;i<list.size();i++){
                var p=list.get(i);
                if(p.isAlive()&&!p.isSpectator())get(p).step(p,now);
                else{
                    var s=get(p);s.seal=null;
                    java.util.Arrays.fill(s.bolts,null);
                }
            }
            if(now%3==0)Hint.pump(server);
            if(now%20==0)Social.expire(now);
        });
        ServerLifecycleEvents.SERVER_STOPPED.register(server->{ONLINE.clear();Social.reset();Hint.reset();});
    }
}
```

## src/main/java/kr/wuxia/Practice.java

```java
package kr.wuxia;

import com.mojang.brigadier.CommandDispatcher;
import java.util.*;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.*;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.*;
import kr.wuxia.effect.MurimEffectType;
import static kr.wuxia.Wuxia.*;
import static net.minecraft.server.command.CommandManager.literal;

final class Practice {
    static void register(CommandDispatcher<ServerCommandSource> dispatcher){
        dispatcher.register(literal("murim")
            .then(literal("testall").requires(src->src.hasPermissionLevel(2)).executes(c->grant(c.getSource().getPlayerOrThrow())))
            .then(literal("hitbox")
                .executes(c->{var p=c.getSource().getPlayerOrThrow();return debug(p,!get(p).debug);})
                .then(literal("on").executes(c->debug(c.getSource().getPlayerOrThrow(),true)))
                .then(literal("off").executes(c->debug(c.getSource().getPlayerOrThrow(),false)))));
    }
    static int debug(ServerPlayerEntity p,boolean active){
        get(p).debug=active;
        if(!active)Wire.send(p,new Wire.Bounds(new Box(BlockPos.ORIGIN),0,0,-1));
        msg(p,active?"§b투사체 §c대상 §a범위 §e각도":"§7타격 판정 표시 끔");
        return 1;
    }
    static void trace(ServerPlayerEntity p,Box box){
        if(get(p).debug)Wire.send(p,new Wire.Bounds(box,0,0,0));
    }
    static void area(ServerPlayerEntity p,Vec3d center,double radius,double height,double halfAngle){
        if(get(p).debug)Wire.send(p,new Wire.Bounds(new Box(center,center).expand(radius,height,radius),p.getYaw(),(float)halfAngle,2));
    }
    static float health(LivingEntity e){return e.getHealth()+e.getAbsorptionAmount();}
    static void report(ServerPlayerEntity p,String label,MurimEffectType fx,LivingEntity e,float amount,boolean heal){
        if(get(p).debug)Wire.send(p,new Wire.Bounds(e.getBoundingBox(),0,0,1));
        boolean dummy=e instanceof Actors.Friend f&&f.dummy();
        String number=String.format(Locale.ROOT,"%.1f",Math.max(0,amount));
        String left=String.format(Locale.ROOT,"%.1f",e.getHealth());
        var name=label.startsWith("@")?Gear.item(label.substring(1)).getName():Text.literal(label);
        p.sendMessage(Text.literal("§6[").append(name).append(" §7| §b"+fx.name()+" §7| "+
            (heal?"§a회복 ":"§c"+(dummy?"목인 ":"피해 "))+number+" §7| §fHP "+left+"§6]"),true);
    }
    private static void pack(List<ItemStack> boxes,String title,Item box,List<ItemStack> items){
        for(int i=0;i<items.size();i+=27){
            ItemStack stack=box.getDefaultStack();
            stack.set(DataComponentTypes.CUSTOM_NAME,Text.literal(title+" "+(1+i/27)));
            stack.set(DataComponentTypes.CONTAINER,ContainerComponent.fromStacks(items.subList(i,Math.min(i+27,items.size()))));
            boxes.add(stack);
        }
    }
    static List<ItemStack> kits(){
        List<ItemStack> boxes=new ArrayList<>(),arms=new ArrayList<>(),pills=new ArrayList<>();
        List<String> books=new ArrayList<>();
        for(Item value:Gear.ALL.values())if(value instanceof Gear g){
            if(g.spec!=null)arms.add(value.getDefaultStack());
            if(g.kind.equals("manual"))books.add(g.key);
            if(g.kind.equals("pill"))pills.add(value.getDefaultStack());
        }
        pack(boxes,"무림 병기와 부적",Items.BLACK_SHULKER_BOX,arms);
        pack(boxes,"영약 · 미정련과 완성 영단",Items.GREEN_SHULKER_BOX,pills);
        Item[] dyes={Items.WHITE_SHULKER_BOX,Items.CYAN_SHULKER_BOX,Items.PURPLE_SHULKER_BOX,Items.YELLOW_SHULKER_BOX,Items.RED_SHULKER_BOX};
        for(int grade=0;grade<5;grade++){
            List<ItemStack> pages=new ArrayList<>();
            for(String key:books)pages.add(Manual.stack(key,grade));
            pack(boxes,Manual.NAMES[grade]+" 비급",dyes[grade],pages);
        }
        return boxes;
    }
    static int grant(ServerPlayerEntity p){
        var boxes=kits();
        if(p.getInventory().main.stream().filter(ItemStack::isEmpty).count()<boxes.size()){
            msg(p,"§e시험 상자를 받으려면 가방 "+boxes.size()+"칸이 비어 있어야 합니다.");return 0;
        }
        for(var box:boxes)p.getInventory().insertStack(box);
        msg(p,"§a무림 시험 상자 "+boxes.size()+"개 지급 · /murim hitbox");
        return 1;
    }
}
```

## src/client/java/kr/wuxia/client/RefiningTooltip.java

```java
package kr.wuxia.client;

import java.util.Locale;
import kr.wuxia.Elixir;
import kr.wuxia.Gear;
import kr.wuxia.mixin.FurnaceProgress;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.AbstractFurnaceScreenHandler;
import net.minecraft.text.Text;

final class RefiningTooltip {
    static void register(){
        ItemTooltipCallback.EVENT.register((stack,context,type,lines)->{
            var pill=Elixir.input(stack);
            if(pill==null)return;
            var player=MinecraftClient.getInstance().player;
            if(player==null||!(player.currentScreenHandler instanceof AbstractFurnaceScreenHandler handler)||
                    handler.getSlot(0).getStack()!=stack)return;
            var state=((FurnaceProgress)handler).wuxia$progress();
            int total=state.get(3)>0?state.get(3):pill.ticks;
            int left=Math.clamp(total-state.get(2),0,total);
            int seconds=(left+19)/20;
            var output=handler.getSlot(2).getStack();
            var result=Gear.item(pill.key).getDefaultStack();
            boolean blocked=!output.isEmpty()&&(!ItemStack.areItemsAndComponentsEqual(output,result)||output.getCount()>=output.getMaxCount());
            String delay=blocked?" §c· 결과 칸 비우기":state.get(0)<=0?" §e· 연료 필요":"";
            lines.add(Text.literal(String.format(Locale.ROOT,"§b정련 남음 %d:%02d §7(%d틱)%s",seconds/60,seconds%60,left,delay)));
        });
    }
}
```

## src/client/java/kr/wuxia/client/WuxiaClient.java

```java
package kr.wuxia.client;

import kr.wuxia.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.*;
import net.fabricmc.fabric.api.client.rendering.v1.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.*;
import net.minecraft.entity.*;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import org.lwjgl.glfw.GLFW;

public final class WuxiaClient implements ClientModInitializer {
    static KeyBinding dash,map,rest,heal,qi,cycle,settings,training,quick,palm,first,second,weapon;
    static Wire.Hud snapshot;
    static byte[] grades=new byte[Manual.COUNT];
    static int cooldown,move,elapsed;
    static boolean jumped;
    static String label="";
    static final Atlas atlas=new Atlas();
    static KeyBinding key(String id,int code){return KeyBindingHelper.registerKeyBinding(new KeyBinding("key.wuxia_rpg."+id,code,"category.wuxia_rpg"));}
    static void send(int n){if(ClientPlayNetworking.canSend(Wire.Input.ID))ClientPlayNetworking.send(new Wire.Input(n));}
    static String time(int ticks){int t=(ticks+1)/2;return t==0?"준비":t/10+"."+t%10+"초";}
    static void refresh(){
        var v=snapshot;if(v==null)return;
        int dashCost=Profile.dashCost(v.skills(),v.slots(),v.traits(),grades[9]);
        label=weapon.getBoundKeyLocalizedText().getString()+" "+v.cost()+(Options.hideTimers?"":" "+time(cooldown))+
            "   "+dash.getBoundKeyLocalizedText().getString()+" "+dashCost+(Options.hideTimers?"":" "+time(move));
    }
    static void hud(DrawContext d,MinecraftClient c,int x){
        var v=snapshot;var p=c.player;var font=c.textRenderer;
        Ink.frame(d,x,8,156,91);
        d.drawTextWithShadow(font,TrainingScreen.RANK[Profile.rank(v.xp())]+"  ·  "+Wuxia.SECTS[v.sect()],x+10,15,Ink.GOLD);
        if((v.flags()&1)!=0)d.drawTextWithShadow(font,"운기",x+120,15,Ink.JADE);
        gauge(d,c,x,29,"체력",(int)Math.ceil(p.getHealth()),(int)Math.ceil(p.getMaxHealth()),0xffdb6356);
        gauge(d,c,x,41,"내공",v.qi(),v.max(),0xff53c2a6);
        gauge(d,c,x,53,"영력",v.spirit(),v.spiritMax(),0xffa191e6);
        d.drawTextWithShadow(font,font.trimToWidth(label,138),x+9,67,Ink.PAPER);
        for(int slot=0;slot<2;slot++){
            var art=Arts.get(Arts.at(v.slots(),slot));
            String key=(slot==0?first:second).getBoundKeyLocalizedText().getString();
            d.drawTextWithShadow(font,font.trimToWidth(key+" "+(art==null?"─":art.name()),67),x+9+slot*70,81,art==null?Ink.MUTED:Ink.GOLD);
        }
    }
    static void gauge(DrawContext d,MinecraftClient c,int x,int y,String name,int value,int max,int color){
        d.drawTextWithShadow(c.textRenderer,name,x+9,y,Ink.PAPER);
        Ink.bar(d,x+34,y+2,65,value,max,color);
        String amount=value+"/"+max;
        d.drawTextWithShadow(c.textRenderer,amount,x+146-c.textRenderer.getWidth(amount),y,Ink.PAPER);
    }
    @Override public void onInitializeClient(){
        HitboxView.register();RefiningTooltip.register();
        ClientPlayNetworking.registerGlobalReceiver(Wire.Ranks.ID,(v,c)->{
            if(v.values().length==Manual.COUNT){grades=v.values();refresh();}
        });
        EntityRendererRegistry.register(kr.wuxia.effect.MurimEffectManager.ENTITY,kr.wuxia.effect.MurimEffectRenderer::new);
        Options.load();settings=key("settings",GLFW.GLFW_KEY_O);
        dash=key("dash",GLFW.GLFW_KEY_R);map=key("map",GLFW.GLFW_KEY_M);
        training=key("training",GLFW.GLFW_KEY_K);quick=key("quick",GLFW.GLFW_KEY_J);palm=key("palm",GLFW.GLFW_KEY_Z);
        first=key("first",GLFW.GLFW_KEY_X);second=key("second",GLFW.GLFW_KEY_C);weapon=key("weapon",GLFW.GLFW_KEY_Y);
        cycle=key("cycle",GLFW.GLFW_KEY_B);
        rest=key("rest",GLFW.GLFW_KEY_V);heal=key("heal",GLFW.GLFW_KEY_G);qi=key("qi",GLFW.GLFW_KEY_H);
        ClientPlayNetworking.registerGlobalReceiver(Wire.Hud.ID,(h,c)->{
            if(h.flags()==128){c.client().setScreen(new Choose());return;}
            boolean draw=h.choices()!=0&&(snapshot==null||snapshot.choices()==0);
            snapshot=h;cooldown=h.attack();move=h.move();refresh();
            if(draw&&c.client().currentScreen==null)c.client().setScreen(new TrainingScreen(3));
        });
        ClientPlayNetworking.registerGlobalReceiver(Wire.Stall.ID,(m,c)->{
            if(!Market.offers(m.region(),m.forge()).isEmpty())c.client().setScreen(new StallScreen(m));
        });
        ClientPlayNetworking.registerGlobalReceiver(Wire.Marker.ID,(m,c)->atlas.marker(m));
        ClientPlayNetworking.registerGlobalReceiver(Wire.Motion.ID,(m,c)->{
            var world=c.client().world;
            if(world!=null && world.getEntityById(m.actor()) instanceof net.minecraft.client.network.AbstractClientPlayerEntity p)
                ((MotionTrack.Owner)p).wuxia$track().start(m.kind(),p.age,m.prop());
        });
        ClientPlayConnectionEvents.DISCONNECT.register((h,c)->{atlas.clear();snapshot=null;grades=new byte[Manual.COUNT];HitboxView.clear();label="";jumped=false;});
        ClientTickEvents.END_CLIENT_TICK.register(c->{
            if(c.player==null||c.world==null)return;
            if(cooldown>0||move>0){cooldown=Math.max(0,cooldown-1);move=Math.max(0,move-1);
                if(!Options.hideTimers && ((elapsed&1)==0||cooldown+move==0))refresh();}
            for(var p:c.world.getPlayers()){
                if(c.player.squaredDistanceTo(p)<=48*48)((MotionTrack.Owner)p).wuxia$track().tick(p);
            }
            if(++elapsed%10==0)atlas.sample(c);
            boolean jump=c.options.jumpKey.isPressed();
            if(c.currentScreen==null){
                if(dash.wasPressed())send(5);
                if(rest.wasPressed())send(6);
                if(heal.wasPressed())send(7);
                if(qi.wasPressed())send(8);
                if(cycle.wasPressed())send(10);
                if(quick.wasPressed())send(14);
                if(palm.wasPressed())send(15);
                if(first.wasPressed())send(16);
                if(second.wasPressed())send(17);
                if(weapon.wasPressed())send(18);
                if(training.wasPressed()&&snapshot!=null)c.setScreen(snapshot.choices()!=0?new TrainingScreen(3):snapshot.school()==0?new Choose():new TrainingScreen());
                if(map.wasPressed())c.setScreen(new Atlas.Full());
                if(settings.wasPressed())c.setScreen(new Options());
                if(jump&&!jumped&&!c.player.isOnGround())send(9);
            }
            jumped=jump;
        });
        HudRenderCallback.EVENT.register((draw,delta)->{
            var c=MinecraftClient.getInstance();
            if(c.player==null||snapshot==null||c.options.hudHidden||c.currentScreen!=null)return;
            if(c.player.isSpectator())return;
            int space=0;
            for(var effect:c.player.getStatusEffects()){
                if(effect.shouldShowIcon())space=Math.max(space,effect.getEffectType().value().isBeneficial()?20:46);
            }
            if(space>0&&c.isDemo())space+=15;
            boolean right=!Options.hideMap&&Options.left;
            draw.getMatrices().push();
            if(right)draw.getMatrices().translate(0,space,0);
            hud(draw,c,right?draw.getScaledWindowWidth()-164:8);
            draw.getMatrices().pop();
            if(!Options.hideMap){
                int top=11+(Options.left?0:space);
                int r=Math.min(Options.radius,Math.max(16,(draw.getScaledWindowHeight()-top-44)/2));
                atlas.draw(draw,c,Options.left?r+10:draw.getScaledWindowWidth()-r-10,r+top,r,4);
            }
        });
        Actors.FRIENDS.forEach((k,t)->EntityRendererRegistry.register(t,c->new Human<Actors.Friend>(c,k)));
        Actors.ENEMIES.forEach((k,t)->EntityRendererRegistry.register(t,c->new Human<Actors.Enemy>(c,k)));
        Clothes.register();
    }
    static class Human<T extends net.minecraft.entity.mob.MobEntity> extends MobEntityRenderer<T,BipedEntityModel<T>> {
        final Identifier skin;
        Human(net.minecraft.client.render.entity.EntityRendererFactory.Context c,String key){
            super(c,new BipedEntityModel<>(c.getPart(EntityModelLayers.ZOMBIE)),.45f);
            skin=Wuxia.id("textures/entity/"+key+".png");
        }
        @Override public Identifier getTexture(T entity){return skin;}
    }
    static final class Choose extends Screen {
        Choose(){super(Text.literal("첫 무공을 선택하세요"));}
        @Override protected void init(){
            String[] names={"검법  ·  화산파 / 북해빙궁","도법  ·  마교 / 풍운도문","권법  ·  소림사 / 개방","암기  ·  당가 / 오독교","부적술  ·  무당파"};
            for(int i=0;i<5;i++){
                int n=i+1;
                addDrawableChild(new Ink.Button(width/2-94,height/2-58+24*i,188,20,names[i],()->{send(n==5?19:n);close();}));
            }
        }
        @Override public void renderBackground(DrawContext d,int x,int y,float delta){
            d.fill(0,0,width,height,0xb0071016);
            Ink.frame(d,width/2-148,height/2-94,296,188);
        }
        @Override public void render(DrawContext d,int x,int y,float delta){
            super.render(d,x,y,delta);
            d.drawCenteredTextWithShadow(textRenderer,title,width/2,height/2-79,0xffffdc93);
            d.drawCenteredTextWithShadow(textRenderer,"선택은 한 번만 가능합니다. 입문 전까지는 무소속입니다.",width/2,height/2+70,0xffd0deda);
        }
        @Override public boolean shouldPause(){return false;}
    }
}
```

## src/client/java/kr/wuxia/mixin/FurnaceProgress.java

```java
package kr.wuxia.mixin;

import net.minecraft.screen.AbstractFurnaceScreenHandler;
import net.minecraft.screen.PropertyDelegate;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AbstractFurnaceScreenHandler.class)
public interface FurnaceProgress {
    @Accessor("propertyDelegate")
    PropertyDelegate wuxia$progress();
}
```

## src/client/resources/wuxia_rpg.client.mixins.json

```json
{
  "required": true,
  "package": "kr.wuxia.mixin",
  "compatibilityLevel": "JAVA_21",
  "client": [
    "MotionPlayerMixin",
    "PoseMixin",
    "HandMixin",
    "HeldPropMixin",
    "FurnaceProgress"
  ],
  "injectors": {
    "defaultRequire": 1
  }
}
```

## src/main/resources/assets/wuxia_rpg/models/item/unrefined_restoration_pill.json

```json
{
  "textures": {
    "0": "wuxia_rpg:item/unrefined_restoration_pill",
    "particle": "#0"
  },
  "texture_size": [
    16,
    16
  ],
  "gui_light": "front",
  "display": {
    "firstperson_righthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "firstperson_lefthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_righthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_lefthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "gui": {
      "rotation": [
        0,
        -22.5,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1.02,
        1.02,
        1.02
      ]
    },
    "ground": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        2,
        0
      ],
      "scale": [
        0.4,
        0.4,
        0.4
      ]
    },
    "fixed": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1,
        1,
        1
      ]
    }
  },
  "elements": [
    {
      "name": "받침",
      "from": [
        4.0,
        1.8,
        5.0
      ],
      "to": [
        12.0,
        2.8,
        11.0
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "약접시",
      "from": [
        3.0,
        2.65,
        4.5
      ],
      "to": [
        13.0,
        3.65,
        11.5
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "전면 금테",
      "from": [
        2.8,
        3.22,
        11.37
      ],
      "to": [
        13.2,
        3.82,
        11.83
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "약초 반죽",
      "from": [
        4.1,
        3.6,
        5.2
      ],
      "to": [
        11.9,
        7.6,
        10.8
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "반죽 윗면",
      "from": [
        5.3,
        7.3,
        5.5
      ],
      "to": [
        11.3,
        9.1,
        10.5
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "약성 심재",
      "from": [
        6.25,
        8.6,
        6.2
      ],
      "to": [
        9.75,
        10.5,
        9.8
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "묶음끈",
      "from": [
        7.54,
        3.55,
        10.695
      ],
      "to": [
        8.46,
        9.25,
        11.165
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          8,
          6.4,
          10.93
        ],
        "axis": "z",
        "angle": 22.5
      }
    },
    {
      "name": "약엽 -1",
      "from": [
        3.0,
        6.0,
        6.75
      ],
      "to": [
        5.2,
        12.0,
        9.25
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          4.1,
          9,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "잎맥 -1",
      "from": [
        3.8,
        6.7,
        9.18
      ],
      "to": [
        4.3,
        11.7,
        9.54
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          4.05,
          9.2,
          9.36
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "가루 -1",
      "from": [
        5.2,
        5.3,
        10.75
      ],
      "to": [
        6.4,
        6.5,
        11.13
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          5.8,
          5.9,
          10.94
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "약엽 1",
      "from": [
        10.8,
        6.0,
        6.75
      ],
      "to": [
        13.0,
        12.0,
        9.25
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          11.9,
          9,
          8
        ],
        "axis": "z",
        "angle": -45
      }
    },
    {
      "name": "잎맥 1",
      "from": [
        11.7,
        6.7,
        9.18
      ],
      "to": [
        12.2,
        11.7,
        9.54
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          11.95,
          9.2,
          9.36
        ],
        "axis": "z",
        "angle": -45
      }
    },
    {
      "name": "가루 1",
      "from": [
        9.6,
        5.3,
        10.75
      ],
      "to": [
        10.8,
        6.5,
        11.13
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          10.2,
          5.9,
          10.94
        ],
        "axis": "z",
        "angle": 45
      }
    }
  ]
}
```

## src/main/resources/assets/wuxia_rpg/models/item/restoration_pill.json

```json
{
  "textures": {
    "0": "wuxia_rpg:item/restoration_pill",
    "particle": "#0"
  },
  "texture_size": [
    16,
    16
  ],
  "gui_light": "front",
  "display": {
    "firstperson_righthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "firstperson_lefthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_righthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_lefthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "gui": {
      "rotation": [
        0,
        -22.5,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1.02,
        1.02,
        1.02
      ]
    },
    "ground": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        2,
        0
      ],
      "scale": [
        0.4,
        0.4,
        0.4
      ]
    },
    "fixed": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1,
        1,
        1
      ]
    }
  },
  "elements": [
    {
      "name": "받침",
      "from": [
        4.0,
        1.8,
        5.0
      ],
      "to": [
        12.0,
        2.8,
        11.0
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "약접시",
      "from": [
        3.0,
        2.65,
        4.5
      ],
      "to": [
        13.0,
        3.65,
        11.5
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "전면 금테",
      "from": [
        2.8,
        3.22,
        11.37
      ],
      "to": [
        13.2,
        3.82,
        11.83
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단심",
      "from": [
        3.6,
        5.82,
        5.0
      ],
      "to": [
        12.4,
        11.82,
        11.0
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "환체",
      "from": [
        5.0,
        4.42,
        5.15
      ],
      "to": [
        11.0,
        13.22,
        10.85
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "주옥",
      "from": [
        4.125,
        4.945,
        5.5
      ],
      "to": [
        11.875,
        12.695,
        10.5
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "광택",
      "from": [
        4.655,
        10.88,
        10.99
      ],
      "to": [
        6.305,
        11.72,
        11.27
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          5.48,
          11.3,
          11.13
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "영롱",
      "from": [
        6.19,
        11.91,
        10.8
      ],
      "to": [
        6.93,
        12.65,
        11.08
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "옥좌",
      "from": [
        5.5,
        3.705,
        5.5
      ],
      "to": [
        10.5,
        4.655,
        10.5
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "호광 -1",
      "from": [
        2.125,
        6.73,
        7.7
      ],
      "to": [
        2.675,
        11.83,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          2.4,
          9.28,
          8
        ],
        "axis": "z",
        "angle": 22.5
      }
    },
    {
      "name": "성광 -1",
      "from": [
        3.25,
        12.93,
        7.73
      ],
      "to": [
        4.55,
        14.23,
        8.27
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          3.9,
          13.58,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "호광 1",
      "from": [
        13.325,
        6.73,
        7.7
      ],
      "to": [
        13.875,
        11.83,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          13.6,
          9.28,
          8
        ],
        "axis": "z",
        "angle": -22.5
      }
    },
    {
      "name": "성광 1",
      "from": [
        11.45,
        12.93,
        7.73
      ],
      "to": [
        12.75,
        14.23,
        8.27
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          12.1,
          13.58,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "단문 0-2",
      "from": [
        7.505,
        10.225,
        11.01
      ],
      "to": [
        8.495,
        11.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 1-2",
      "from": [
        7.505,
        9.225,
        11.01
      ],
      "to": [
        8.495,
        10.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 1-3",
      "from": [
        8.505,
        9.225,
        11.01
      ],
      "to": [
        9.495,
        10.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 2-0",
      "from": [
        5.505,
        8.225,
        11.01
      ],
      "to": [
        6.495,
        9.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 2-1",
      "from": [
        6.505,
        8.225,
        11.01
      ],
      "to": [
        7.495,
        9.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 2-2",
      "from": [
        7.505,
        8.225,
        11.01
      ],
      "to": [
        8.495,
        9.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 2-3",
      "from": [
        8.505,
        8.225,
        11.01
      ],
      "to": [
        9.495,
        9.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 2-4",
      "from": [
        9.505,
        8.225,
        11.01
      ],
      "to": [
        10.495,
        9.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 3-1",
      "from": [
        6.505,
        7.225,
        11.01
      ],
      "to": [
        7.495,
        8.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 3-2",
      "from": [
        7.505,
        7.225,
        11.01
      ],
      "to": [
        8.495,
        8.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 4-2",
      "from": [
        7.505,
        6.225,
        11.01
      ],
      "to": [
        8.495,
        7.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/recipe/unrefined_restoration_pill.json

```json
{
  "type": "minecraft:crafting_shapeless",
  "category": "misc",
  "ingredients": [
    {
      "item": "wuxia_rpg:thousand_year_lingzhi"
    },
    {
      "item": "minecraft:honey_bottle"
    },
    {
      "item": "minecraft:wheat"
    }
  ],
  "result": {
    "id": "wuxia_rpg:unrefined_restoration_pill",
    "count": 1
  }
}
```

## src/main/resources/data/wuxia_rpg/recipe/restoration_pill_from_smelting.json

```json
{
  "type": "minecraft:smelting",
  "category": "misc",
  "ingredient": {
    "item": "wuxia_rpg:unrefined_restoration_pill"
  },
  "result": {
    "id": "wuxia_rpg:restoration_pill",
    "count": 1
  },
  "experience": 1.0,
  "cookingtime": 1200
}
```

## src/main/resources/data/wuxia_rpg/recipe/restoration_pill_from_blasting.json

```json
{
  "type": "minecraft:blasting",
  "category": "misc",
  "ingredient": {
    "item": "wuxia_rpg:unrefined_restoration_pill"
  },
  "result": {
    "id": "wuxia_rpg:restoration_pill",
    "count": 1
  },
  "experience": 1.0,
  "cookingtime": 1200
}
```

## src/main/resources/data/wuxia_rpg/advancement/recipes/unrefined_restoration_pill.json

```json
{
  "parent": "minecraft:recipes/root",
  "rewards": {
    "recipes": [
      "wuxia_rpg:unrefined_restoration_pill"
    ]
  },
  "criteria": {
    "material": {
      "trigger": "minecraft:inventory_changed",
      "conditions": {
        "items": [
          {
            "items": "wuxia_rpg:thousand_year_lingzhi"
          }
        ]
      }
    }
  }
}
```

## src/main/resources/data/wuxia_rpg/advancement/recipes/restoration_pill_from_smelting.json

```json
{
  "parent": "minecraft:recipes/root",
  "rewards": {
    "recipes": [
      "wuxia_rpg:restoration_pill_from_smelting"
    ]
  },
  "criteria": {
    "material": {
      "trigger": "minecraft:inventory_changed",
      "conditions": {
        "items": [
          {
            "items": "wuxia_rpg:unrefined_restoration_pill"
          }
        ]
      }
    }
  }
}
```

## src/main/resources/data/wuxia_rpg/advancement/recipes/restoration_pill_from_blasting.json

```json
{
  "parent": "minecraft:recipes/root",
  "rewards": {
    "recipes": [
      "wuxia_rpg:restoration_pill_from_blasting"
    ]
  },
  "criteria": {
    "material": {
      "trigger": "minecraft:inventory_changed",
      "conditions": {
        "items": [
          {
            "items": "wuxia_rpg:unrefined_restoration_pill"
          }
        ]
      }
    }
  }
}
```

## src/main/resources/assets/wuxia_rpg/models/item/unrefined_solar_pill.json

```json
{
  "textures": {
    "0": "wuxia_rpg:item/unrefined_solar_pill",
    "particle": "#0"
  },
  "texture_size": [
    16,
    16
  ],
  "gui_light": "front",
  "display": {
    "firstperson_righthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "firstperson_lefthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_righthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_lefthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "gui": {
      "rotation": [
        0,
        -22.5,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1.02,
        1.02,
        1.02
      ]
    },
    "ground": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        2,
        0
      ],
      "scale": [
        0.4,
        0.4,
        0.4
      ]
    },
    "fixed": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1,
        1,
        1
      ]
    }
  },
  "elements": [
    {
      "name": "받침",
      "from": [
        4.0,
        1.8,
        5.0
      ],
      "to": [
        12.0,
        2.8,
        11.0
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "약접시",
      "from": [
        3.0,
        2.65,
        4.5
      ],
      "to": [
        13.0,
        3.65,
        11.5
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "전면 금테",
      "from": [
        2.8,
        3.22,
        11.37
      ],
      "to": [
        13.2,
        3.82,
        11.83
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "약초 반죽",
      "from": [
        4.1,
        3.6,
        5.2
      ],
      "to": [
        11.9,
        7.6,
        10.8
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "반죽 윗면",
      "from": [
        5.3,
        7.3,
        5.5
      ],
      "to": [
        11.3,
        9.1,
        10.5
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "약성 심재",
      "from": [
        6.25,
        8.6,
        6.2
      ],
      "to": [
        9.75,
        10.5,
        9.8
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "묶음끈",
      "from": [
        7.54,
        3.55,
        10.695
      ],
      "to": [
        8.46,
        9.25,
        11.165
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          8,
          6.4,
          10.93
        ],
        "axis": "z",
        "angle": 22.5
      }
    },
    {
      "name": "약엽 -1",
      "from": [
        3.0,
        6.0,
        6.75
      ],
      "to": [
        5.2,
        12.0,
        9.25
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          4.1,
          9,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "잎맥 -1",
      "from": [
        3.8,
        6.7,
        9.18
      ],
      "to": [
        4.3,
        11.7,
        9.54
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          4.05,
          9.2,
          9.36
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "가루 -1",
      "from": [
        5.2,
        5.3,
        10.75
      ],
      "to": [
        6.4,
        6.5,
        11.13
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          5.8,
          5.9,
          10.94
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "약엽 1",
      "from": [
        10.8,
        6.0,
        6.75
      ],
      "to": [
        13.0,
        12.0,
        9.25
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          11.9,
          9,
          8
        ],
        "axis": "z",
        "angle": -45
      }
    },
    {
      "name": "잎맥 1",
      "from": [
        11.7,
        6.7,
        9.18
      ],
      "to": [
        12.2,
        11.7,
        9.54
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          11.95,
          9.2,
          9.36
        ],
        "axis": "z",
        "angle": -45
      }
    },
    {
      "name": "가루 1",
      "from": [
        9.6,
        5.3,
        10.75
      ],
      "to": [
        10.8,
        6.5,
        11.13
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          10.2,
          5.9,
          10.94
        ],
        "axis": "z",
        "angle": 45
      }
    }
  ]
}
```

## src/main/resources/assets/wuxia_rpg/models/item/solar_pill.json

```json
{
  "textures": {
    "0": "wuxia_rpg:item/solar_pill",
    "particle": "#0"
  },
  "texture_size": [
    16,
    16
  ],
  "gui_light": "front",
  "display": {
    "firstperson_righthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "firstperson_lefthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_righthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_lefthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "gui": {
      "rotation": [
        0,
        -22.5,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1.02,
        1.02,
        1.02
      ]
    },
    "ground": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        2,
        0
      ],
      "scale": [
        0.4,
        0.4,
        0.4
      ]
    },
    "fixed": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1,
        1,
        1
      ]
    }
  },
  "elements": [
    {
      "name": "받침",
      "from": [
        4.0,
        1.8,
        5.0
      ],
      "to": [
        12.0,
        2.8,
        11.0
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "약접시",
      "from": [
        3.0,
        2.65,
        4.5
      ],
      "to": [
        13.0,
        3.65,
        11.5
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "전면 금테",
      "from": [
        2.8,
        3.22,
        11.37
      ],
      "to": [
        13.2,
        3.82,
        11.83
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단심",
      "from": [
        3.6,
        5.82,
        5.0
      ],
      "to": [
        12.4,
        11.82,
        11.0
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "환체",
      "from": [
        5.0,
        4.42,
        5.15
      ],
      "to": [
        11.0,
        13.22,
        10.85
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "주옥",
      "from": [
        4.125,
        4.945,
        5.5
      ],
      "to": [
        11.875,
        12.695,
        10.5
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "광택",
      "from": [
        4.655,
        10.88,
        10.99
      ],
      "to": [
        6.305,
        11.72,
        11.27
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          5.48,
          11.3,
          11.13
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "영롱",
      "from": [
        6.19,
        11.91,
        10.8
      ],
      "to": [
        6.93,
        12.65,
        11.08
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "옥좌",
      "from": [
        5.5,
        3.705,
        5.5
      ],
      "to": [
        10.5,
        4.655,
        10.5
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "호광 -1",
      "from": [
        2.125,
        6.73,
        7.7
      ],
      "to": [
        2.675,
        11.83,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          2.4,
          9.28,
          8
        ],
        "axis": "z",
        "angle": 22.5
      }
    },
    {
      "name": "성광 -1",
      "from": [
        3.25,
        12.93,
        7.73
      ],
      "to": [
        4.55,
        14.23,
        8.27
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          3.9,
          13.58,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "호광 1",
      "from": [
        13.325,
        6.73,
        7.7
      ],
      "to": [
        13.875,
        11.83,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          13.6,
          9.28,
          8
        ],
        "axis": "z",
        "angle": -22.5
      }
    },
    {
      "name": "성광 1",
      "from": [
        11.45,
        12.93,
        7.73
      ],
      "to": [
        12.75,
        14.23,
        8.27
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          12.1,
          13.58,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "단문 0-3",
      "from": [
        8.505,
        10.225,
        11.01
      ],
      "to": [
        9.495,
        11.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 1-2",
      "from": [
        7.505,
        9.225,
        11.01
      ],
      "to": [
        8.495,
        10.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 1-3",
      "from": [
        8.505,
        9.225,
        11.01
      ],
      "to": [
        9.495,
        10.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 2-0",
      "from": [
        5.505,
        8.225,
        11.01
      ],
      "to": [
        6.495,
        9.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 2-2",
      "from": [
        7.505,
        8.225,
        11.01
      ],
      "to": [
        8.495,
        9.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 2-4",
      "from": [
        9.505,
        8.225,
        11.01
      ],
      "to": [
        10.495,
        9.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 3-0",
      "from": [
        5.505,
        7.225,
        11.01
      ],
      "to": [
        6.495,
        8.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 3-1",
      "from": [
        6.505,
        7.225,
        11.01
      ],
      "to": [
        7.495,
        8.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 3-2",
      "from": [
        7.505,
        7.225,
        11.01
      ],
      "to": [
        8.495,
        8.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 3-3",
      "from": [
        8.505,
        7.225,
        11.01
      ],
      "to": [
        9.495,
        8.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 3-4",
      "from": [
        9.505,
        7.225,
        11.01
      ],
      "to": [
        10.495,
        8.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 4-1",
      "from": [
        6.505,
        6.225,
        11.01
      ],
      "to": [
        7.495,
        7.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 4-2",
      "from": [
        7.505,
        6.225,
        11.01
      ],
      "to": [
        8.495,
        7.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 4-3",
      "from": [
        8.505,
        6.225,
        11.01
      ],
      "to": [
        9.495,
        7.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/recipe/unrefined_solar_pill.json

```json
{
  "type": "minecraft:crafting_shapeless",
  "category": "misc",
  "ingredients": [
    {
      "item": "wuxia_rpg:plum_essence"
    },
    {
      "item": "minecraft:blaze_powder"
    },
    {
      "item": "minecraft:honey_bottle"
    }
  ],
  "result": {
    "id": "wuxia_rpg:unrefined_solar_pill",
    "count": 1
  }
}
```

## src/main/resources/data/wuxia_rpg/recipe/solar_pill_from_smelting.json

```json
{
  "type": "minecraft:smelting",
  "category": "misc",
  "ingredient": {
    "item": "wuxia_rpg:unrefined_solar_pill"
  },
  "result": {
    "id": "wuxia_rpg:solar_pill",
    "count": 1
  },
  "experience": 1.0,
  "cookingtime": 1500
}
```

## src/main/resources/data/wuxia_rpg/recipe/solar_pill_from_blasting.json

```json
{
  "type": "minecraft:blasting",
  "category": "misc",
  "ingredient": {
    "item": "wuxia_rpg:unrefined_solar_pill"
  },
  "result": {
    "id": "wuxia_rpg:solar_pill",
    "count": 1
  },
  "experience": 1.0,
  "cookingtime": 1500
}
```

## src/main/resources/data/wuxia_rpg/advancement/recipes/unrefined_solar_pill.json

```json
{
  "parent": "minecraft:recipes/root",
  "rewards": {
    "recipes": [
      "wuxia_rpg:unrefined_solar_pill"
    ]
  },
  "criteria": {
    "material": {
      "trigger": "minecraft:inventory_changed",
      "conditions": {
        "items": [
          {
            "items": "wuxia_rpg:plum_essence"
          }
        ]
      }
    }
  }
}
```

## src/main/resources/data/wuxia_rpg/advancement/recipes/solar_pill_from_smelting.json

```json
{
  "parent": "minecraft:recipes/root",
  "rewards": {
    "recipes": [
      "wuxia_rpg:solar_pill_from_smelting"
    ]
  },
  "criteria": {
    "material": {
      "trigger": "minecraft:inventory_changed",
      "conditions": {
        "items": [
          {
            "items": "wuxia_rpg:unrefined_solar_pill"
          }
        ]
      }
    }
  }
}
```

## src/main/resources/data/wuxia_rpg/advancement/recipes/solar_pill_from_blasting.json

```json
{
  "parent": "minecraft:recipes/root",
  "rewards": {
    "recipes": [
      "wuxia_rpg:solar_pill_from_blasting"
    ]
  },
  "criteria": {
    "material": {
      "trigger": "minecraft:inventory_changed",
      "conditions": {
        "items": [
          {
            "items": "wuxia_rpg:unrefined_solar_pill"
          }
        ]
      }
    }
  }
}
```

## src/main/resources/assets/wuxia_rpg/models/item/unrefined_blood_fiend_pill.json

```json
{
  "textures": {
    "0": "wuxia_rpg:item/unrefined_blood_fiend_pill",
    "particle": "#0"
  },
  "texture_size": [
    16,
    16
  ],
  "gui_light": "front",
  "display": {
    "firstperson_righthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "firstperson_lefthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_righthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_lefthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "gui": {
      "rotation": [
        0,
        -22.5,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1.02,
        1.02,
        1.02
      ]
    },
    "ground": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        2,
        0
      ],
      "scale": [
        0.4,
        0.4,
        0.4
      ]
    },
    "fixed": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1,
        1,
        1
      ]
    }
  },
  "elements": [
    {
      "name": "받침",
      "from": [
        4.0,
        1.8,
        5.0
      ],
      "to": [
        12.0,
        2.8,
        11.0
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "약접시",
      "from": [
        3.0,
        2.65,
        4.5
      ],
      "to": [
        13.0,
        3.65,
        11.5
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "전면 금테",
      "from": [
        2.8,
        3.22,
        11.37
      ],
      "to": [
        13.2,
        3.82,
        11.83
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "약초 반죽",
      "from": [
        4.1,
        3.6,
        5.2
      ],
      "to": [
        11.9,
        7.6,
        10.8
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "반죽 윗면",
      "from": [
        5.3,
        7.3,
        5.5
      ],
      "to": [
        11.3,
        9.1,
        10.5
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "약성 심재",
      "from": [
        6.25,
        8.6,
        6.2
      ],
      "to": [
        9.75,
        10.5,
        9.8
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "묶음끈",
      "from": [
        7.54,
        3.55,
        10.695
      ],
      "to": [
        8.46,
        9.25,
        11.165
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          8,
          6.4,
          10.93
        ],
        "axis": "z",
        "angle": 22.5
      }
    },
    {
      "name": "약엽 -1",
      "from": [
        3.0,
        6.0,
        6.75
      ],
      "to": [
        5.2,
        12.0,
        9.25
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          4.1,
          9,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "잎맥 -1",
      "from": [
        3.8,
        6.7,
        9.18
      ],
      "to": [
        4.3,
        11.7,
        9.54
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          4.05,
          9.2,
          9.36
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "가루 -1",
      "from": [
        5.2,
        5.3,
        10.75
      ],
      "to": [
        6.4,
        6.5,
        11.13
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          5.8,
          5.9,
          10.94
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "약엽 1",
      "from": [
        10.8,
        6.0,
        6.75
      ],
      "to": [
        13.0,
        12.0,
        9.25
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          11.9,
          9,
          8
        ],
        "axis": "z",
        "angle": -45
      }
    },
    {
      "name": "잎맥 1",
      "from": [
        11.7,
        6.7,
        9.18
      ],
      "to": [
        12.2,
        11.7,
        9.54
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          11.95,
          9.2,
          9.36
        ],
        "axis": "z",
        "angle": -45
      }
    },
    {
      "name": "가루 1",
      "from": [
        9.6,
        5.3,
        10.75
      ],
      "to": [
        10.8,
        6.5,
        11.13
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          10.2,
          5.9,
          10.94
        ],
        "axis": "z",
        "angle": 45
      }
    }
  ]
}
```

## src/main/resources/assets/wuxia_rpg/models/item/blood_fiend_pill.json

```json
{
  "textures": {
    "0": "wuxia_rpg:item/blood_fiend_pill",
    "particle": "#0"
  },
  "texture_size": [
    16,
    16
  ],
  "gui_light": "front",
  "display": {
    "firstperson_righthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "firstperson_lefthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_righthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_lefthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "gui": {
      "rotation": [
        0,
        -22.5,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1.02,
        1.02,
        1.02
      ]
    },
    "ground": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        2,
        0
      ],
      "scale": [
        0.4,
        0.4,
        0.4
      ]
    },
    "fixed": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1,
        1,
        1
      ]
    }
  },
  "elements": [
    {
      "name": "받침",
      "from": [
        4.0,
        1.8,
        5.0
      ],
      "to": [
        12.0,
        2.8,
        11.0
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "약접시",
      "from": [
        3.0,
        2.65,
        4.5
      ],
      "to": [
        13.0,
        3.65,
        11.5
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "전면 금테",
      "from": [
        2.8,
        3.22,
        11.37
      ],
      "to": [
        13.2,
        3.82,
        11.83
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단심",
      "from": [
        3.6,
        5.82,
        5.0
      ],
      "to": [
        12.4,
        11.82,
        11.0
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "환체",
      "from": [
        5.0,
        4.42,
        5.15
      ],
      "to": [
        11.0,
        13.22,
        10.85
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "주옥",
      "from": [
        4.125,
        4.945,
        5.5
      ],
      "to": [
        11.875,
        12.695,
        10.5
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "광택",
      "from": [
        4.655,
        10.88,
        10.99
      ],
      "to": [
        6.305,
        11.72,
        11.27
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          5.48,
          11.3,
          11.13
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "영롱",
      "from": [
        6.19,
        11.91,
        10.8
      ],
      "to": [
        6.93,
        12.65,
        11.08
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "옥좌",
      "from": [
        5.5,
        3.705,
        5.5
      ],
      "to": [
        10.5,
        4.655,
        10.5
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "호광 -1",
      "from": [
        2.125,
        6.73,
        7.7
      ],
      "to": [
        2.675,
        11.83,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          2.4,
          9.28,
          8
        ],
        "axis": "z",
        "angle": 22.5
      }
    },
    {
      "name": "성광 -1",
      "from": [
        3.25,
        12.93,
        7.73
      ],
      "to": [
        4.55,
        14.23,
        8.27
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          3.9,
          13.58,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "호광 1",
      "from": [
        13.325,
        6.73,
        7.7
      ],
      "to": [
        13.875,
        11.83,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          13.6,
          9.28,
          8
        ],
        "axis": "z",
        "angle": -22.5
      }
    },
    {
      "name": "성광 1",
      "from": [
        11.45,
        12.93,
        7.73
      ],
      "to": [
        12.75,
        14.23,
        8.27
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          12.1,
          13.58,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "단문 0-2",
      "from": [
        7.505,
        10.225,
        11.01
      ],
      "to": [
        8.495,
        11.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 1-1",
      "from": [
        6.505,
        9.225,
        11.01
      ],
      "to": [
        7.495,
        10.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 1-2",
      "from": [
        7.505,
        9.225,
        11.01
      ],
      "to": [
        8.495,
        10.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 1-3",
      "from": [
        8.505,
        9.225,
        11.01
      ],
      "to": [
        9.495,
        10.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 2-0",
      "from": [
        5.505,
        8.225,
        11.01
      ],
      "to": [
        6.495,
        9.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 2-1",
      "from": [
        6.505,
        8.225,
        11.01
      ],
      "to": [
        7.495,
        9.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 2-2",
      "from": [
        7.505,
        8.225,
        11.01
      ],
      "to": [
        8.495,
        9.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 2-3",
      "from": [
        8.505,
        8.225,
        11.01
      ],
      "to": [
        9.495,
        9.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 2-4",
      "from": [
        9.505,
        8.225,
        11.01
      ],
      "to": [
        10.495,
        9.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 3-0",
      "from": [
        5.505,
        7.225,
        11.01
      ],
      "to": [
        6.495,
        8.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 3-1",
      "from": [
        6.505,
        7.225,
        11.01
      ],
      "to": [
        7.495,
        8.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 3-3",
      "from": [
        8.505,
        7.225,
        11.01
      ],
      "to": [
        9.495,
        8.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 3-4",
      "from": [
        9.505,
        7.225,
        11.01
      ],
      "to": [
        10.495,
        8.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 4-1",
      "from": [
        6.505,
        6.225,
        11.01
      ],
      "to": [
        7.495,
        7.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 4-2",
      "from": [
        7.505,
        6.225,
        11.01
      ],
      "to": [
        8.495,
        7.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 4-3",
      "from": [
        8.505,
        6.225,
        11.01
      ],
      "to": [
        9.495,
        7.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/recipe/unrefined_blood_fiend_pill.json

```json
{
  "type": "minecraft:crafting_shapeless",
  "category": "misc",
  "ingredients": [
    {
      "item": "wuxia_rpg:blood_lotus"
    },
    {
      "item": "wuxia_rpg:demonic_blood_crystal"
    },
    {
      "item": "minecraft:ghast_tear"
    }
  ],
  "result": {
    "id": "wuxia_rpg:unrefined_blood_fiend_pill",
    "count": 1
  }
}
```

## src/main/resources/data/wuxia_rpg/recipe/blood_fiend_pill_from_smelting.json

```json
{
  "type": "minecraft:smelting",
  "category": "misc",
  "ingredient": {
    "item": "wuxia_rpg:unrefined_blood_fiend_pill"
  },
  "result": {
    "id": "wuxia_rpg:blood_fiend_pill",
    "count": 1
  },
  "experience": 1.0,
  "cookingtime": 1800
}
```

## src/main/resources/data/wuxia_rpg/recipe/blood_fiend_pill_from_blasting.json

```json
{
  "type": "minecraft:blasting",
  "category": "misc",
  "ingredient": {
    "item": "wuxia_rpg:unrefined_blood_fiend_pill"
  },
  "result": {
    "id": "wuxia_rpg:blood_fiend_pill",
    "count": 1
  },
  "experience": 1.0,
  "cookingtime": 1800
}
```

## src/main/resources/data/wuxia_rpg/advancement/recipes/unrefined_blood_fiend_pill.json

```json
{
  "parent": "minecraft:recipes/root",
  "rewards": {
    "recipes": [
      "wuxia_rpg:unrefined_blood_fiend_pill"
    ]
  },
  "criteria": {
    "material": {
      "trigger": "minecraft:inventory_changed",
      "conditions": {
        "items": [
          {
            "items": "wuxia_rpg:blood_lotus"
          }
        ]
      }
    }
  }
}
```

## src/main/resources/data/wuxia_rpg/advancement/recipes/blood_fiend_pill_from_smelting.json

```json
{
  "parent": "minecraft:recipes/root",
  "rewards": {
    "recipes": [
      "wuxia_rpg:blood_fiend_pill_from_smelting"
    ]
  },
  "criteria": {
    "material": {
      "trigger": "minecraft:inventory_changed",
      "conditions": {
        "items": [
          {
            "items": "wuxia_rpg:unrefined_blood_fiend_pill"
          }
        ]
      }
    }
  }
}
```

## src/main/resources/data/wuxia_rpg/advancement/recipes/blood_fiend_pill_from_blasting.json

```json
{
  "parent": "minecraft:recipes/root",
  "rewards": {
    "recipes": [
      "wuxia_rpg:blood_fiend_pill_from_blasting"
    ]
  },
  "criteria": {
    "material": {
      "trigger": "minecraft:inventory_changed",
      "conditions": {
        "items": [
          {
            "items": "wuxia_rpg:unrefined_blood_fiend_pill"
          }
        ]
      }
    }
  }
}
```

## src/main/resources/assets/wuxia_rpg/models/item/unrefined_glacial_pill.json

```json
{
  "textures": {
    "0": "wuxia_rpg:item/unrefined_glacial_pill",
    "particle": "#0"
  },
  "texture_size": [
    16,
    16
  ],
  "gui_light": "front",
  "display": {
    "firstperson_righthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "firstperson_lefthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_righthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_lefthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "gui": {
      "rotation": [
        0,
        -22.5,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1.02,
        1.02,
        1.02
      ]
    },
    "ground": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        2,
        0
      ],
      "scale": [
        0.4,
        0.4,
        0.4
      ]
    },
    "fixed": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1,
        1,
        1
      ]
    }
  },
  "elements": [
    {
      "name": "받침",
      "from": [
        4.0,
        1.8,
        5.0
      ],
      "to": [
        12.0,
        2.8,
        11.0
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "약접시",
      "from": [
        3.0,
        2.65,
        4.5
      ],
      "to": [
        13.0,
        3.65,
        11.5
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "전면 금테",
      "from": [
        2.8,
        3.22,
        11.37
      ],
      "to": [
        13.2,
        3.82,
        11.83
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "약초 반죽",
      "from": [
        4.1,
        3.6,
        5.2
      ],
      "to": [
        11.9,
        7.6,
        10.8
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "반죽 윗면",
      "from": [
        5.3,
        7.3,
        5.5
      ],
      "to": [
        11.3,
        9.1,
        10.5
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "약성 심재",
      "from": [
        6.25,
        8.6,
        6.2
      ],
      "to": [
        9.75,
        10.5,
        9.8
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "묶음끈",
      "from": [
        7.54,
        3.55,
        10.695
      ],
      "to": [
        8.46,
        9.25,
        11.165
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          8,
          6.4,
          10.93
        ],
        "axis": "z",
        "angle": 22.5
      }
    },
    {
      "name": "약엽 -1",
      "from": [
        3.0,
        6.0,
        6.75
      ],
      "to": [
        5.2,
        12.0,
        9.25
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          4.1,
          9,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "잎맥 -1",
      "from": [
        3.8,
        6.7,
        9.18
      ],
      "to": [
        4.3,
        11.7,
        9.54
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          4.05,
          9.2,
          9.36
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "가루 -1",
      "from": [
        5.2,
        5.3,
        10.75
      ],
      "to": [
        6.4,
        6.5,
        11.13
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          5.8,
          5.9,
          10.94
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "약엽 1",
      "from": [
        10.8,
        6.0,
        6.75
      ],
      "to": [
        13.0,
        12.0,
        9.25
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          11.9,
          9,
          8
        ],
        "axis": "z",
        "angle": -45
      }
    },
    {
      "name": "잎맥 1",
      "from": [
        11.7,
        6.7,
        9.18
      ],
      "to": [
        12.2,
        11.7,
        9.54
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          11.95,
          9.2,
          9.36
        ],
        "axis": "z",
        "angle": -45
      }
    },
    {
      "name": "가루 1",
      "from": [
        9.6,
        5.3,
        10.75
      ],
      "to": [
        10.8,
        6.5,
        11.13
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          10.2,
          5.9,
          10.94
        ],
        "axis": "z",
        "angle": 45
      }
    }
  ]
}
```

## src/main/resources/assets/wuxia_rpg/models/item/glacial_pill.json

```json
{
  "textures": {
    "0": "wuxia_rpg:item/glacial_pill",
    "particle": "#0"
  },
  "texture_size": [
    16,
    16
  ],
  "gui_light": "front",
  "display": {
    "firstperson_righthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "firstperson_lefthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_righthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_lefthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "gui": {
      "rotation": [
        0,
        -22.5,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1.02,
        1.02,
        1.02
      ]
    },
    "ground": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        2,
        0
      ],
      "scale": [
        0.4,
        0.4,
        0.4
      ]
    },
    "fixed": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1,
        1,
        1
      ]
    }
  },
  "elements": [
    {
      "name": "받침",
      "from": [
        4.0,
        1.8,
        5.0
      ],
      "to": [
        12.0,
        2.8,
        11.0
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "약접시",
      "from": [
        3.0,
        2.65,
        4.5
      ],
      "to": [
        13.0,
        3.65,
        11.5
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "전면 금테",
      "from": [
        2.8,
        3.22,
        11.37
      ],
      "to": [
        13.2,
        3.82,
        11.83
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단심",
      "from": [
        3.6,
        5.82,
        5.0
      ],
      "to": [
        12.4,
        11.82,
        11.0
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "환체",
      "from": [
        5.0,
        4.42,
        5.15
      ],
      "to": [
        11.0,
        13.22,
        10.85
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "주옥",
      "from": [
        4.125,
        4.945,
        5.5
      ],
      "to": [
        11.875,
        12.695,
        10.5
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "광택",
      "from": [
        4.655,
        10.88,
        10.99
      ],
      "to": [
        6.305,
        11.72,
        11.27
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          5.48,
          11.3,
          11.13
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "영롱",
      "from": [
        6.19,
        11.91,
        10.8
      ],
      "to": [
        6.93,
        12.65,
        11.08
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "옥좌",
      "from": [
        5.5,
        3.705,
        5.5
      ],
      "to": [
        10.5,
        4.655,
        10.5
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "호광 -1",
      "from": [
        2.125,
        6.73,
        7.7
      ],
      "to": [
        2.675,
        11.83,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          2.4,
          9.28,
          8
        ],
        "axis": "z",
        "angle": 22.5
      }
    },
    {
      "name": "성광 -1",
      "from": [
        3.25,
        12.93,
        7.73
      ],
      "to": [
        4.55,
        14.23,
        8.27
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          3.9,
          13.58,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "호광 1",
      "from": [
        13.325,
        6.73,
        7.7
      ],
      "to": [
        13.875,
        11.83,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          13.6,
          9.28,
          8
        ],
        "axis": "z",
        "angle": -22.5
      }
    },
    {
      "name": "성광 1",
      "from": [
        11.45,
        12.93,
        7.73
      ],
      "to": [
        12.75,
        14.23,
        8.27
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          12.1,
          13.58,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "단문 0-0",
      "from": [
        5.505,
        10.225,
        11.01
      ],
      "to": [
        6.495,
        11.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 0-2",
      "from": [
        7.505,
        10.225,
        11.01
      ],
      "to": [
        8.495,
        11.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 0-4",
      "from": [
        9.505,
        10.225,
        11.01
      ],
      "to": [
        10.495,
        11.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 1-1",
      "from": [
        6.505,
        9.225,
        11.01
      ],
      "to": [
        7.495,
        10.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 1-2",
      "from": [
        7.505,
        9.225,
        11.01
      ],
      "to": [
        8.495,
        10.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 1-3",
      "from": [
        8.505,
        9.225,
        11.01
      ],
      "to": [
        9.495,
        10.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 2-0",
      "from": [
        5.505,
        8.225,
        11.01
      ],
      "to": [
        6.495,
        9.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 2-1",
      "from": [
        6.505,
        8.225,
        11.01
      ],
      "to": [
        7.495,
        9.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 2-2",
      "from": [
        7.505,
        8.225,
        11.01
      ],
      "to": [
        8.495,
        9.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 2-3",
      "from": [
        8.505,
        8.225,
        11.01
      ],
      "to": [
        9.495,
        9.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 2-4",
      "from": [
        9.505,
        8.225,
        11.01
      ],
      "to": [
        10.495,
        9.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 3-1",
      "from": [
        6.505,
        7.225,
        11.01
      ],
      "to": [
        7.495,
        8.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 3-2",
      "from": [
        7.505,
        7.225,
        11.01
      ],
      "to": [
        8.495,
        8.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 3-3",
      "from": [
        8.505,
        7.225,
        11.01
      ],
      "to": [
        9.495,
        8.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 4-0",
      "from": [
        5.505,
        6.225,
        11.01
      ],
      "to": [
        6.495,
        7.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 4-2",
      "from": [
        7.505,
        6.225,
        11.01
      ],
      "to": [
        8.495,
        7.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 4-4",
      "from": [
        9.505,
        6.225,
        11.01
      ],
      "to": [
        10.495,
        7.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/recipe/unrefined_glacial_pill.json

```json
{
  "type": "minecraft:crafting_shapeless",
  "category": "misc",
  "ingredients": [
    {
      "item": "wuxia_rpg:thousand_year_snow_ginseng"
    },
    {
      "item": "wuxia_rpg:frost_jade"
    },
    {
      "item": "minecraft:snowball"
    }
  ],
  "result": {
    "id": "wuxia_rpg:unrefined_glacial_pill",
    "count": 1
  }
}
```

## src/main/resources/data/wuxia_rpg/recipe/glacial_pill_from_smelting.json

```json
{
  "type": "minecraft:smelting",
  "category": "misc",
  "ingredient": {
    "item": "wuxia_rpg:unrefined_glacial_pill"
  },
  "result": {
    "id": "wuxia_rpg:glacial_pill",
    "count": 1
  },
  "experience": 1.0,
  "cookingtime": 2100
}
```

## src/main/resources/data/wuxia_rpg/recipe/glacial_pill_from_blasting.json

```json
{
  "type": "minecraft:blasting",
  "category": "misc",
  "ingredient": {
    "item": "wuxia_rpg:unrefined_glacial_pill"
  },
  "result": {
    "id": "wuxia_rpg:glacial_pill",
    "count": 1
  },
  "experience": 1.0,
  "cookingtime": 2100
}
```

## src/main/resources/data/wuxia_rpg/advancement/recipes/unrefined_glacial_pill.json

```json
{
  "parent": "minecraft:recipes/root",
  "rewards": {
    "recipes": [
      "wuxia_rpg:unrefined_glacial_pill"
    ]
  },
  "criteria": {
    "material": {
      "trigger": "minecraft:inventory_changed",
      "conditions": {
        "items": [
          {
            "items": "wuxia_rpg:thousand_year_snow_ginseng"
          }
        ]
      }
    }
  }
}
```

## src/main/resources/data/wuxia_rpg/advancement/recipes/glacial_pill_from_smelting.json

```json
{
  "parent": "minecraft:recipes/root",
  "rewards": {
    "recipes": [
      "wuxia_rpg:glacial_pill_from_smelting"
    ]
  },
  "criteria": {
    "material": {
      "trigger": "minecraft:inventory_changed",
      "conditions": {
        "items": [
          {
            "items": "wuxia_rpg:unrefined_glacial_pill"
          }
        ]
      }
    }
  }
}
```

## src/main/resources/data/wuxia_rpg/advancement/recipes/glacial_pill_from_blasting.json

```json
{
  "parent": "minecraft:recipes/root",
  "rewards": {
    "recipes": [
      "wuxia_rpg:glacial_pill_from_blasting"
    ]
  },
  "criteria": {
    "material": {
      "trigger": "minecraft:inventory_changed",
      "conditions": {
        "items": [
          {
            "items": "wuxia_rpg:unrefined_glacial_pill"
          }
        ]
      }
    }
  }
}
```

## src/main/resources/assets/wuxia_rpg/models/item/unrefined_marrow_pill.json

```json
{
  "textures": {
    "0": "wuxia_rpg:item/unrefined_marrow_pill",
    "particle": "#0"
  },
  "texture_size": [
    16,
    16
  ],
  "gui_light": "front",
  "display": {
    "firstperson_righthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "firstperson_lefthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_righthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_lefthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "gui": {
      "rotation": [
        0,
        -22.5,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1.02,
        1.02,
        1.02
      ]
    },
    "ground": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        2,
        0
      ],
      "scale": [
        0.4,
        0.4,
        0.4
      ]
    },
    "fixed": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1,
        1,
        1
      ]
    }
  },
  "elements": [
    {
      "name": "받침",
      "from": [
        4.0,
        1.8,
        5.0
      ],
      "to": [
        12.0,
        2.8,
        11.0
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "약접시",
      "from": [
        3.0,
        2.65,
        4.5
      ],
      "to": [
        13.0,
        3.65,
        11.5
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "전면 금테",
      "from": [
        2.8,
        3.22,
        11.37
      ],
      "to": [
        13.2,
        3.82,
        11.83
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "약초 반죽",
      "from": [
        4.1,
        3.6,
        5.2
      ],
      "to": [
        11.9,
        7.6,
        10.8
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "반죽 윗면",
      "from": [
        5.3,
        7.3,
        5.5
      ],
      "to": [
        11.3,
        9.1,
        10.5
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "약성 심재",
      "from": [
        6.25,
        8.6,
        6.2
      ],
      "to": [
        9.75,
        10.5,
        9.8
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "묶음끈",
      "from": [
        7.54,
        3.55,
        10.695
      ],
      "to": [
        8.46,
        9.25,
        11.165
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          8,
          6.4,
          10.93
        ],
        "axis": "z",
        "angle": 22.5
      }
    },
    {
      "name": "약엽 -1",
      "from": [
        3.0,
        6.0,
        6.75
      ],
      "to": [
        5.2,
        12.0,
        9.25
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          4.1,
          9,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "잎맥 -1",
      "from": [
        3.8,
        6.7,
        9.18
      ],
      "to": [
        4.3,
        11.7,
        9.54
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          4.05,
          9.2,
          9.36
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "가루 -1",
      "from": [
        5.2,
        5.3,
        10.75
      ],
      "to": [
        6.4,
        6.5,
        11.13
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          5.8,
          5.9,
          10.94
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "약엽 1",
      "from": [
        10.8,
        6.0,
        6.75
      ],
      "to": [
        13.0,
        12.0,
        9.25
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          11.9,
          9,
          8
        ],
        "axis": "z",
        "angle": -45
      }
    },
    {
      "name": "잎맥 1",
      "from": [
        11.7,
        6.7,
        9.18
      ],
      "to": [
        12.2,
        11.7,
        9.54
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          11.95,
          9.2,
          9.36
        ],
        "axis": "z",
        "angle": -45
      }
    },
    {
      "name": "가루 1",
      "from": [
        9.6,
        5.3,
        10.75
      ],
      "to": [
        10.8,
        6.5,
        11.13
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          10.2,
          5.9,
          10.94
        ],
        "axis": "z",
        "angle": 45
      }
    }
  ]
}
```

## src/main/resources/assets/wuxia_rpg/models/item/marrow_pill.json

```json
{
  "textures": {
    "0": "wuxia_rpg:item/marrow_pill",
    "particle": "#0"
  },
  "texture_size": [
    16,
    16
  ],
  "gui_light": "front",
  "display": {
    "firstperson_righthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "firstperson_lefthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_righthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_lefthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "gui": {
      "rotation": [
        0,
        -22.5,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1.02,
        1.02,
        1.02
      ]
    },
    "ground": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        2,
        0
      ],
      "scale": [
        0.4,
        0.4,
        0.4
      ]
    },
    "fixed": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1,
        1,
        1
      ]
    }
  },
  "elements": [
    {
      "name": "받침",
      "from": [
        4.0,
        1.8,
        5.0
      ],
      "to": [
        12.0,
        2.8,
        11.0
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "약접시",
      "from": [
        3.0,
        2.65,
        4.5
      ],
      "to": [
        13.0,
        3.65,
        11.5
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "전면 금테",
      "from": [
        2.8,
        3.22,
        11.37
      ],
      "to": [
        13.2,
        3.82,
        11.83
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단심",
      "from": [
        3.6,
        5.82,
        5.0
      ],
      "to": [
        12.4,
        11.82,
        11.0
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "환체",
      "from": [
        5.0,
        4.42,
        5.15
      ],
      "to": [
        11.0,
        13.22,
        10.85
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "주옥",
      "from": [
        4.125,
        4.945,
        5.5
      ],
      "to": [
        11.875,
        12.695,
        10.5
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "광택",
      "from": [
        4.655,
        10.88,
        10.99
      ],
      "to": [
        6.305,
        11.72,
        11.27
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          5.48,
          11.3,
          11.13
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "영롱",
      "from": [
        6.19,
        11.91,
        10.8
      ],
      "to": [
        6.93,
        12.65,
        11.08
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "옥좌",
      "from": [
        5.5,
        3.705,
        5.5
      ],
      "to": [
        10.5,
        4.655,
        10.5
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "호광 -1",
      "from": [
        2.125,
        6.73,
        7.7
      ],
      "to": [
        2.675,
        11.83,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          2.4,
          9.28,
          8
        ],
        "axis": "z",
        "angle": 22.5
      }
    },
    {
      "name": "성광 -1",
      "from": [
        3.25,
        12.93,
        7.73
      ],
      "to": [
        4.55,
        14.23,
        8.27
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          3.9,
          13.58,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "호광 1",
      "from": [
        13.325,
        6.73,
        7.7
      ],
      "to": [
        13.875,
        11.83,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          13.6,
          9.28,
          8
        ],
        "axis": "z",
        "angle": -22.5
      }
    },
    {
      "name": "성광 1",
      "from": [
        11.45,
        12.93,
        7.73
      ],
      "to": [
        12.75,
        14.23,
        8.27
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          12.1,
          13.58,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "단문 0-2",
      "from": [
        7.505,
        10.225,
        11.01
      ],
      "to": [
        8.495,
        11.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 1-1",
      "from": [
        6.505,
        9.225,
        11.01
      ],
      "to": [
        7.495,
        10.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 1-3",
      "from": [
        8.505,
        9.225,
        11.01
      ],
      "to": [
        9.495,
        10.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 2-0",
      "from": [
        5.505,
        8.225,
        11.01
      ],
      "to": [
        6.495,
        9.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 2-2",
      "from": [
        7.505,
        8.225,
        11.01
      ],
      "to": [
        8.495,
        9.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 2-4",
      "from": [
        9.505,
        8.225,
        11.01
      ],
      "to": [
        10.495,
        9.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 3-1",
      "from": [
        6.505,
        7.225,
        11.01
      ],
      "to": [
        7.495,
        8.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 3-3",
      "from": [
        8.505,
        7.225,
        11.01
      ],
      "to": [
        9.495,
        8.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "단문 4-2",
      "from": [
        7.505,
        6.225,
        11.01
      ],
      "to": [
        8.495,
        7.215,
        11.25
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/recipe/unrefined_marrow_pill.json

```json
{
  "type": "minecraft:crafting_shapeless",
  "category": "misc",
  "ingredients": [
    {
      "item": "wuxia_rpg:white_jade"
    },
    {
      "item": "wuxia_rpg:thousand_year_lingzhi"
    },
    {
      "item": "wuxia_rpg:blood_lotus"
    },
    {
      "item": "minecraft:amethyst_shard"
    }
  ],
  "result": {
    "id": "wuxia_rpg:unrefined_marrow_pill",
    "count": 1
  }
}
```

## src/main/resources/data/wuxia_rpg/recipe/marrow_pill_from_smelting.json

```json
{
  "type": "minecraft:smelting",
  "category": "misc",
  "ingredient": {
    "item": "wuxia_rpg:unrefined_marrow_pill"
  },
  "result": {
    "id": "wuxia_rpg:marrow_pill",
    "count": 1
  },
  "experience": 1.0,
  "cookingtime": 2400
}
```

## src/main/resources/data/wuxia_rpg/recipe/marrow_pill_from_blasting.json

```json
{
  "type": "minecraft:blasting",
  "category": "misc",
  "ingredient": {
    "item": "wuxia_rpg:unrefined_marrow_pill"
  },
  "result": {
    "id": "wuxia_rpg:marrow_pill",
    "count": 1
  },
  "experience": 1.0,
  "cookingtime": 2400
}
```

## src/main/resources/data/wuxia_rpg/advancement/recipes/unrefined_marrow_pill.json

```json
{
  "parent": "minecraft:recipes/root",
  "rewards": {
    "recipes": [
      "wuxia_rpg:unrefined_marrow_pill"
    ]
  },
  "criteria": {
    "material": {
      "trigger": "minecraft:inventory_changed",
      "conditions": {
        "items": [
          {
            "items": "wuxia_rpg:white_jade"
          }
        ]
      }
    }
  }
}
```

## src/main/resources/data/wuxia_rpg/advancement/recipes/marrow_pill_from_smelting.json

```json
{
  "parent": "minecraft:recipes/root",
  "rewards": {
    "recipes": [
      "wuxia_rpg:marrow_pill_from_smelting"
    ]
  },
  "criteria": {
    "material": {
      "trigger": "minecraft:inventory_changed",
      "conditions": {
        "items": [
          {
            "items": "wuxia_rpg:unrefined_marrow_pill"
          }
        ]
      }
    }
  }
}
```

## src/main/resources/data/wuxia_rpg/advancement/recipes/marrow_pill_from_blasting.json

```json
{
  "parent": "minecraft:recipes/root",
  "rewards": {
    "recipes": [
      "wuxia_rpg:marrow_pill_from_blasting"
    ]
  },
  "criteria": {
    "material": {
      "trigger": "minecraft:inventory_changed",
      "conditions": {
        "items": [
          {
            "items": "wuxia_rpg:unrefined_marrow_pill"
          }
        ]
      }
    }
  }
}
```

## src/main/resources/catalog.tsv

```tsv
black_iron_ore	material
black_iron_ingot	material
meteor_iron_ore	material
meteor_iron_ingot	material
white_jade	material
frost_jade	material
refining_stone	material
viper_venom_sac	material
demonic_blood_crystal	material
ancient_martial_token	material
plum_essence	material
blood_lotus	material
copper_coin	material
silver_tael	material
gold_tael	material
thousand_year_snow_ginseng	pill
thousand_year_lingzhi	pill
dragon_blood_pill	pill
immortal_peach	pill
wound_ointment	pill
clear_mind_pill	pill
soul_return_pill	pill
antidote_pill	pill
enlightenment_tea	pill
basic_qi_manual	manual
step_swiftness_manual	manual
tread_snow_no_trace_manual	manual
sword_flight_manual	manual
plum_sword_art_manual	manual
black_moon_slash_manual	manual
heaven_mountain_dart_manual	manual
vajra_fist_manual	manual
blood_flame_palm_manual	manual
azure_jade_pendant	charm
crimson_jade_pendant	charm
ward_talisman	sigil
thunder_talisman	sigil
spirit_bell	charm
lightness_charm	charm
wooden_sword	sword
iron_wuxia_sword	sword
plum_blossom_sword	sword
azure_steel_sword	sword
purple_qi_sword	sword
heaven_sword	sword
broad_saber	saber
black_moon_saber	saber
blood_demon_saber	saber
dragon_slayer_saber	saber
traveler_staff	staff
shaolin_demon_staff	staff
white_flower_spear	staff
azure_dragon_glaive	staff
flying_dart	dart
poison_needle	dart
plum_shuriken	dart
heaven_net_needle	dart
iron_knuckle	fist
vajra_knuckle	fist
ice_soul_knuckle	fist
huashan_helmet	robe
huashan_chestplate	robe
huashan_leggings	robe
huashan_boots	robe
shaolin_helmet	robe
shaolin_chestplate	robe
shaolin_leggings	robe
shaolin_boots	robe
tang_helmet	robe
tang_chestplate	robe
tang_leggings	robe
tang_boots	robe
demonic_helmet	robe
demonic_chestplate	robe
demonic_leggings	robe
demonic_boots	robe
hermit_helmet	robe
hermit_chestplate	robe
hermit_leggings	robe
hermit_boots	robe
qinggang_sword	sword
xuanming_sword	sword
overlord_saber	saber
vajra_gauntlet	fist
sect_robe	robe
qingfeng_boots	robe
qianzhi_boots	robe
jade_talisman	charm
encounter_scroll	special
seal_talisman	special
faction_token	material
immortal_pill	pill
immortal_elixir	pill
martial_manual	manual
selection_book	special
sect_compass	special
moonfall_sword	sword
sunfire_saber	saber
tiger_knuckle	fist
lotus_dart	dart
storm_spear	staff
eclipse_glaive	staff
snow_arc_manual	manual
ember_wheel_manual	manual
lion_roar_manual	manual
jade_rain_manual	manual
spring_breath_manual	manual
iron_skin_manual	manual
constitution_ticket	special
tao_manual	manual
plum_rain_manual	manual
plum_heart_manual	manual
blood_scythe_manual	manual
demon_heart_manual	manual
vajra_chime_manual	manual
lotus_heart_manual	manual
venom_burst_manual	manual
toxin_heart_manual	manual
glacier_manual	manual
frost_heart_manual	manual
wind_reap_manual	manual
wind_heart_manual	manual
dragon_roar_manual	manual
winding_heart_manual	manual
miasma_manual	manual
viper_heart_manual	manual
thunder_array_manual	manual
spirit_heart_manual	manual
dagger	dart
shuriken	dart
fire_talisman	sigil
ice_talisman	sigil
lightning_talisman	sigil
binding_talisman	sigil
detonation_talisman	sigil
healing_talisman	sigil
whirlwind_manual	manual
unrefined_restoration_pill	pill
restoration_pill	pill
unrefined_solar_pill	pill
solar_pill	pill
unrefined_blood_fiend_pill	pill
blood_fiend_pill	pill
unrefined_glacial_pill	pill
glacial_pill	pill
unrefined_marrow_pill	pill
marrow_pill	pill
```

## src/main/resources/fabric.mod.json

```json
{
  "schemaVersion": 1,
  "id": "wuxia_rpg",
  "version": "0.7.0",
  "name": "Rise of the Murim",
  "environment": "*",
  "entrypoints": {
    "main": [
      "kr.wuxia.Wuxia"
    ],
    "client": [
      "kr.wuxia.client.WuxiaClient"
    ]
  },
  "depends": {
    "java": ">=21",
    "minecraft": "=1.21.1",
    "fabricloader": ">=0.20.1",
    "fabric-api": ">=0.116.19"
  },
  "mixins": [
    "wuxia_rpg.mixins.json",
    {
      "config": "wuxia_rpg.client.mixins.json",
      "environment": "client"
    }
  ],
  "breaks": {
    "murim": "*"
  }
}
```

## src/main/resources/assets/wuxia_rpg/lang/ko_kr.json

```json
{
  "item.wuxia_rpg.black_iron_ore": "현철 원석",
  "item.wuxia_rpg.black_iron_ingot": "현철 주괴",
  "item.wuxia_rpg.meteor_iron_ore": "운철 원석",
  "item.wuxia_rpg.meteor_iron_ingot": "운철 주괴",
  "item.wuxia_rpg.white_jade": "백옥",
  "item.wuxia_rpg.frost_jade": "한옥",
  "item.wuxia_rpg.refining_stone": "정화석",
  "item.wuxia_rpg.viper_venom_sac": "독사 독낭",
  "item.wuxia_rpg.demonic_blood_crystal": "마교 혈정",
  "item.wuxia_rpg.ancient_martial_token": "고대 무사 패찰",
  "item.wuxia_rpg.plum_essence": "매화 꽃잎 정수",
  "item.wuxia_rpg.blood_lotus": "혈련",
  "item.wuxia_rpg.copper_coin": "동전",
  "item.wuxia_rpg.silver_tael": "은자",
  "item.wuxia_rpg.gold_tael": "금자",
  "item.wuxia_rpg.thousand_year_snow_ginseng": "만년설삼",
  "tip.wuxia_rpg.thousand_year_snow_ginseng": "최대 내공 +10 · 최대 3회",
  "item.wuxia_rpg.thousand_year_lingzhi": "천년영지",
  "tip.wuxia_rpg.thousand_year_lingzhi": "최대 HP +4 · 체력·내공 완전 회복 · 합산 3회",
  "item.wuxia_rpg.dragon_blood_pill": "용혈단",
  "tip.wuxia_rpg.dragon_blood_pill": "공격력 +1 · 최대 2회",
  "item.wuxia_rpg.immortal_peach": "선도 복숭아",
  "tip.wuxia_rpg.immortal_peach": "최대 HP +4 · 체력·내공 완전 회복 · 합산 3회",
  "item.wuxia_rpg.wound_ointment": "금창약",
  "tip.wuxia_rpg.wound_ointment": "즉시 HP +8 · 5초",
  "item.wuxia_rpg.clear_mind_pill": "청심환",
  "tip.wuxia_rpg.clear_mind_pill": "내공 +35 및 해독 · 6초",
  "item.wuxia_rpg.soul_return_pill": "환혼단",
  "tip.wuxia_rpg.soul_return_pill": "강호의 장비",
  "item.wuxia_rpg.antidote_pill": "해독단",
  "tip.wuxia_rpg.antidote_pill": "강호의 장비",
  "item.wuxia_rpg.enlightenment_tea": "오도차",
  "tip.wuxia_rpg.enlightenment_tea": "강호의 장비",
  "item.wuxia_rpg.basic_qi_manual": "기초 내공심법서",
  "tip.wuxia_rpg.basic_qi_manual": "심법 · 초당 내공 회복 +1 · 습득 후 K에서 장착",
  "item.wuxia_rpg.step_swiftness_manual": "축지보",
  "tip.wuxia_rpg.step_swiftness_manual": "심법 · 축지 비용 −3 · 습득 후 K에서 장착",
  "item.wuxia_rpg.tread_snow_no_trace_manual": "답설무흔",
  "tip.wuxia_rpg.tread_snow_no_trace_manual": "우클릭으로 습득 · 같은 비급은 숙련 +4",
  "item.wuxia_rpg.sword_flight_manual": "어검비행",
  "tip.wuxia_rpg.sword_flight_manual": "우클릭으로 습득 · 같은 비급은 숙련 +4",
  "item.wuxia_rpg.plum_sword_art_manual": "매화검결 초식",
  "tip.wuxia_rpg.plum_sword_art_manual": "우클릭으로 습득 · 같은 비급은 숙련 +4",
  "item.wuxia_rpg.black_moon_slash_manual": "흑월참",
  "tip.wuxia_rpg.black_moon_slash_manual": "우클릭으로 습득 · 같은 비급은 숙련 +4",
  "item.wuxia_rpg.heaven_mountain_dart_manual": "천산비표술",
  "tip.wuxia_rpg.heaven_mountain_dart_manual": "우클릭으로 습득 · 같은 비급은 숙련 +4",
  "item.wuxia_rpg.vajra_fist_manual": "금강권",
  "tip.wuxia_rpg.vajra_fist_manual": "우클릭으로 습득 · 같은 비급은 숙련 +4",
  "item.wuxia_rpg.blood_flame_palm_manual": "혈염장",
  "tip.wuxia_rpg.blood_flame_palm_manual": "혈염장 · 체력 2와 내공 18 소모 · 발화 3초 · 대기 5초",
  "item.wuxia_rpg.azure_jade_pendant": "청옥패",
  "tip.wuxia_rpg.azure_jade_pendant": "강호의 장비",
  "item.wuxia_rpg.crimson_jade_pendant": "적혈옥패",
  "tip.wuxia_rpg.crimson_jade_pendant": "강호의 장비",
  "item.wuxia_rpg.ward_talisman": "호신부",
  "tip.wuxia_rpg.ward_talisman": "근접 결계 · 밀치기와 저항",
  "item.wuxia_rpg.thunder_talisman": "벽력부",
  "tip.wuxia_rpg.thunder_talisman": "뇌전 두 갈래 · 약화",
  "item.wuxia_rpg.spirit_bell": "영수 방울",
  "tip.wuxia_rpg.spirit_bell": "강호의 장비",
  "item.wuxia_rpg.lightness_charm": "경공 신발 부적",
  "tip.wuxia_rpg.lightness_charm": "강호의 장비",
  "item.wuxia_rpg.wooden_sword": "목검",
  "tip.wuxia_rpg.wooden_sword": "초심자의 검로와 보법 · 숙련 획득 기대값 +10%",
  "item.wuxia_rpg.iron_wuxia_sword": "철검",
  "tip.wuxia_rpg.iron_wuxia_sword": "강호의 장비",
  "item.wuxia_rpg.plum_blossom_sword": "매화검",
  "tip.wuxia_rpg.plum_blossom_sword": "강호의 장비",
  "item.wuxia_rpg.azure_steel_sword": "청강검",
  "tip.wuxia_rpg.azure_steel_sword": "강호의 장비",
  "item.wuxia_rpg.purple_qi_sword": "자하검",
  "tip.wuxia_rpg.purple_qi_sword": "강호의 장비",
  "item.wuxia_rpg.heaven_sword": "의천검",
  "tip.wuxia_rpg.heaven_sword": "강호의 장비",
  "item.wuxia_rpg.broad_saber": "대도",
  "tip.wuxia_rpg.broad_saber": "강호의 장비",
  "item.wuxia_rpg.black_moon_saber": "흑월도",
  "tip.wuxia_rpg.black_moon_saber": "강호의 장비",
  "item.wuxia_rpg.blood_demon_saber": "혈마도",
  "tip.wuxia_rpg.blood_demon_saber": "강호의 장비",
  "item.wuxia_rpg.dragon_slayer_saber": "도룡도",
  "tip.wuxia_rpg.dragon_slayer_saber": "강호의 장비",
  "item.wuxia_rpg.traveler_staff": "행자봉",
  "tip.wuxia_rpg.traveler_staff": "강호의 장비",
  "item.wuxia_rpg.shaolin_demon_staff": "소림제마봉",
  "tip.wuxia_rpg.shaolin_demon_staff": "강호의 장비",
  "item.wuxia_rpg.white_flower_spear": "백화창",
  "tip.wuxia_rpg.white_flower_spear": "강호의 장비",
  "item.wuxia_rpg.azure_dragon_glaive": "청룡언월도",
  "tip.wuxia_rpg.azure_dragon_glaive": "강호의 장비",
  "item.wuxia_rpg.flying_dart": "비표",
  "tip.wuxia_rpg.flying_dart": "비황암기통 · 투척 4.5 · 확률 중독",
  "item.wuxia_rpg.poison_needle": "독침",
  "tip.wuxia_rpg.poison_needle": "강호의 장비",
  "item.wuxia_rpg.plum_shuriken": "매화수리검",
  "tip.wuxia_rpg.plum_shuriken": "강호의 장비",
  "item.wuxia_rpg.heaven_net_needle": "천라지망침",
  "tip.wuxia_rpg.heaven_net_needle": "강호의 장비",
  "item.wuxia_rpg.iron_knuckle": "철권갑",
  "tip.wuxia_rpg.iron_knuckle": "강호의 장비",
  "item.wuxia_rpg.vajra_knuckle": "금강권갑",
  "tip.wuxia_rpg.vajra_knuckle": "강호의 장비",
  "item.wuxia_rpg.ice_soul_knuckle": "한빙권갑",
  "tip.wuxia_rpg.ice_soul_knuckle": "강호의 장비",
  "item.wuxia_rpg.huashan_helmet": "화산파 도포 · 관",
  "tip.wuxia_rpg.huashan_helmet": "강호의 장비",
  "item.wuxia_rpg.huashan_chestplate": "화산파 도포 · 상의",
  "tip.wuxia_rpg.huashan_chestplate": "강호의 장비",
  "item.wuxia_rpg.huashan_leggings": "화산파 도포 · 하의",
  "tip.wuxia_rpg.huashan_leggings": "강호의 장비",
  "item.wuxia_rpg.huashan_boots": "화산파 도포 · 신발",
  "tip.wuxia_rpg.huashan_boots": "강호의 장비",
  "item.wuxia_rpg.shaolin_helmet": "소림사 승복 · 관",
  "tip.wuxia_rpg.shaolin_helmet": "강호의 장비",
  "item.wuxia_rpg.shaolin_chestplate": "소림사 승복 · 상의",
  "tip.wuxia_rpg.shaolin_chestplate": "강호의 장비",
  "item.wuxia_rpg.shaolin_leggings": "소림사 승복 · 하의",
  "tip.wuxia_rpg.shaolin_leggings": "강호의 장비",
  "item.wuxia_rpg.shaolin_boots": "소림사 승복 · 신발",
  "tip.wuxia_rpg.shaolin_boots": "강호의 장비",
  "item.wuxia_rpg.tang_helmet": "당가 야행의 · 관",
  "tip.wuxia_rpg.tang_helmet": "강호의 장비",
  "item.wuxia_rpg.tang_chestplate": "당가 야행의 · 상의",
  "tip.wuxia_rpg.tang_chestplate": "강호의 장비",
  "item.wuxia_rpg.tang_leggings": "당가 야행의 · 하의",
  "tip.wuxia_rpg.tang_leggings": "강호의 장비",
  "item.wuxia_rpg.tang_boots": "당가 야행의 · 신발",
  "tip.wuxia_rpg.tang_boots": "강호의 장비",
  "item.wuxia_rpg.demonic_helmet": "마교 흑포 · 관",
  "tip.wuxia_rpg.demonic_helmet": "강호의 장비",
  "item.wuxia_rpg.demonic_chestplate": "마교 흑포 · 상의",
  "tip.wuxia_rpg.demonic_chestplate": "강호의 장비",
  "item.wuxia_rpg.demonic_leggings": "마교 흑포 · 하의",
  "tip.wuxia_rpg.demonic_leggings": "강호의 장비",
  "item.wuxia_rpg.demonic_boots": "마교 흑포 · 신발",
  "tip.wuxia_rpg.demonic_boots": "강호의 장비",
  "item.wuxia_rpg.hermit_helmet": "은둔 고수 도포 · 관",
  "tip.wuxia_rpg.hermit_helmet": "강호의 장비",
  "item.wuxia_rpg.hermit_chestplate": "은둔 고수 도포 · 상의",
  "tip.wuxia_rpg.hermit_chestplate": "강호의 장비",
  "item.wuxia_rpg.hermit_leggings": "은둔 고수 도포 · 하의",
  "tip.wuxia_rpg.hermit_leggings": "강호의 장비",
  "item.wuxia_rpg.hermit_boots": "은둔 고수 도포 · 신발",
  "tip.wuxia_rpg.hermit_boots": "강호의 장비",
  "item.wuxia_rpg.qinggang_sword": "청강검",
  "tip.wuxia_rpg.qinggang_sword": "맑은 강철을 벼려 만든 날카로운 검 · 전방 검기 5.5",
  "item.wuxia_rpg.xuanming_sword": "현명철검",
  "tip.wuxia_rpg.xuanming_sword": "한빙 검기 7 · 둔화 II 3초",
  "item.wuxia_rpg.overlord_saber": "패왕대도",
  "tip.wuxia_rpg.overlord_saber": "광역 횡베기와 넉백",
  "item.wuxia_rpg.vajra_gauntlet": "금강권갑",
  "tip.wuxia_rpg.vajra_gauntlet": "강호의 장비",
  "item.wuxia_rpg.sect_robe": "문파 제식 도포",
  "tip.wuxia_rpg.sect_robe": "문파 무공 내공 소모 −10%",
  "item.wuxia_rpg.qingfeng_boots": "청풍경공화",
  "tip.wuxia_rpg.qingfeng_boots": "이속 +15% · 점프 +25% · 낙하 피해 −35%",
  "item.wuxia_rpg.qianzhi_boots": "축지보부",
  "tip.wuxia_rpg.qianzhi_boots": "이속 +20% · 점프 +35% · 낙하 피해 −50%",
  "item.wuxia_rpg.jade_talisman": "취선옥패",
  "tip.wuxia_rpg.jade_talisman": "보조 손 · 치명 +6% / 배율 +0.15 · 적중 내공 +2 (1.5초)",
  "item.wuxia_rpg.encounter_scroll": "기연 두루마리",
  "tip.wuxia_rpg.encounter_scroll": "미발견 지역 단서 · 10초",
  "item.wuxia_rpg.seal_talisman": "봉인 해제 부적",
  "tip.wuxia_rpg.seal_talisman": "봉인 석비에 사용",
  "item.wuxia_rpg.faction_token": "세력 공헌패",
  "item.wuxia_rpg.immortal_pill": "천년영지 선단",
  "tip.wuxia_rpg.immortal_pill": "최대 HP +4 · 체력·내공 완전 회복 · 합산 3회",
  "item.wuxia_rpg.immortal_elixir": "만년설삼 선단",
  "tip.wuxia_rpg.immortal_elixir": "최대 HP +4 · 체력·내공 완전 회복 · 합산 3회",
  "item.wuxia_rpg.martial_manual": "무공 비급서",
  "tip.wuxia_rpg.martial_manual": "우클릭으로 습득 · 같은 비급은 숙련 +4",
  "item.wuxia_rpg.selection_book": "기초 무공 선택서",
  "tip.wuxia_rpg.selection_book": "우클릭으로 계열 선택 · /wuxia guide",
  "item.wuxia_rpg.sect_compass": "문파 나침반",
  "tip.wuxia_rpg.sect_compass": "우클릭으로 문파 찾기",
  "item.wuxia_rpg.moonfall_sword": "월하빙검",
  "tip.wuxia_rpg.moonfall_sword": "냉기 검기 · 둔화 II",
  "item.wuxia_rpg.sunfire_saber": "적양환도",
  "tip.wuxia_rpg.sunfire_saber": "무거운 일격 · 전방 도기",
  "item.wuxia_rpg.tiger_knuckle": "백호권갑",
  "tip.wuxia_rpg.tiger_knuckle": "연속 권격 · 방어 +2",
  "item.wuxia_rpg.lotus_dart": "벽련비표",
  "tip.wuxia_rpg.lotus_dart": "고속 투척 · 중독 확률",
  "item.wuxia_rpg.storm_spear": "풍뢰창",
  "tip.wuxia_rpg.storm_spear": "긴 찌르기 · 세 번째 적중에 충격",
  "item.wuxia_rpg.eclipse_glaive": "흑일언월도",
  "tip.wuxia_rpg.eclipse_glaive": "묵직한 횡격 · 방어 +1",
  "item.wuxia_rpg.snow_arc_manual": "설화검결 비급",
  "tip.wuxia_rpg.snow_arc_manual": "검법 · 전방 부채꼴 한기와 둔화 · 습득 후 K에서 장착",
  "item.wuxia_rpg.ember_wheel_manual": "홍련도륜 비급",
  "tip.wuxia_rpg.ember_wheel_manual": "도법 · 원형 베기와 발화 · 습득 후 K에서 장착",
  "item.wuxia_rpg.lion_roar_manual": "사자후 비급",
  "tip.wuxia_rpg.lion_roar_manual": "권법 · 주변 적을 밀쳐내는 충격파 · 습득 후 K에서 장착",
  "item.wuxia_rpg.jade_rain_manual": "취우독침 비급",
  "tip.wuxia_rpg.jade_rain_manual": "암기 · 세 갈래 독침 · 습득 후 K에서 장착",
  "item.wuxia_rpg.spring_breath_manual": "회춘결 비급",
  "tip.wuxia_rpg.spring_breath_manual": "공통 · 체력 6 회복과 해독 · 습득 후 K에서 장착",
  "item.wuxia_rpg.iron_skin_manual": "철포삼 비급",
  "tip.wuxia_rpg.iron_skin_manual": "공통 · 6초간 저항 II · 습득 후 K에서 장착",
  "item.wuxia_rpg.constitution_ticket": "체질 뽑기권",
  "tip.wuxia_rpg.constitution_ticket": "우클릭 · 5장으로 체질 5개 중 둘 선택",
  "item.wuxia_rpg.tao_manual": "태극부법 입문서",
  "tip.wuxia_rpg.tao_manual": "무당 부법 입문 · 영력으로 부적 발동",
  "item.wuxia_rpg.plum_rain_manual": "매화난무 비급",
  "tip.wuxia_rpg.plum_rain_manual": "화산파 절기 · 세 갈래 꽃비 검기",
  "item.wuxia_rpg.plum_heart_manual": "매화심법 비급",
  "tip.wuxia_rpg.plum_heart_manual": "화산파 심법 · 치명타로 내공 2 회복",
  "item.wuxia_rpg.blood_scythe_manual": "혈월참 비급",
  "tip.wuxia_rpg.blood_scythe_manual": "마교 절기 · 흡혈하는 반월 도기",
  "item.wuxia_rpg.demon_heart_manual": "천마심법 비급",
  "tip.wuxia_rpg.demon_heart_manual": "마교 심법 · 체력 절반 이하 피해 +2",
  "item.wuxia_rpg.vajra_chime_manual": "금강진 비급",
  "tip.wuxia_rpg.vajra_chime_manual": "소림사 절기 · 금강 충격파와 약화",
  "item.wuxia_rpg.lotus_heart_manual": "반야심법 비급",
  "tip.wuxia_rpg.lotus_heart_manual": "소림사 심법 · 방어 내공 소모 −3",
  "item.wuxia_rpg.venom_burst_manual": "만천화우 비급",
  "tip.wuxia_rpg.venom_burst_manual": "당가 절기 · 중독된 적에게 추가 피해를 주는 독표",
  "item.wuxia_rpg.toxin_heart_manual": "독경 비급",
  "tip.wuxia_rpg.toxin_heart_manual": "당가 심법 · 암기 명중 시 맹독 II",
  "item.wuxia_rpg.glacier_manual": "빙백검강 비급",
  "tip.wuxia_rpg.glacier_manual": "북해빙궁 절기 · 관통하는 빙결 검기",
  "item.wuxia_rpg.frost_heart_manual": "한옥심결 비급",
  "tip.wuxia_rpg.frost_heart_manual": "북해빙궁 심법 · 둔화된 적에게 피해 +2",
  "item.wuxia_rpg.wind_reap_manual": "선풍참 비급",
  "tip.wuxia_rpg.wind_reap_manual": "풍운도문 절기 · 회오리 도기로 광역 밀치기",
  "item.wuxia_rpg.wind_heart_manual": "운해심법 비급",
  "tip.wuxia_rpg.wind_heart_manual": "풍운도문 심법 · 축지 대기시간 −1초",
  "item.wuxia_rpg.dragon_roar_manual": "항룡장 비급",
  "tip.wuxia_rpg.dragon_roar_manual": "개방 절기 · 직선으로 뻗는 장풍",
  "item.wuxia_rpg.winding_heart_manual": "취선공 비급",
  "tip.wuxia_rpg.winding_heart_manual": "개방 심법 · 세 번째 연타로 내공 4 회복",
  "item.wuxia_rpg.miasma_manual": "오독연무 비급",
  "tip.wuxia_rpg.miasma_manual": "오독교 절기 · 주변 독안개와 쇠약",
  "item.wuxia_rpg.viper_heart_manual": "만독심경 비급",
  "tip.wuxia_rpg.viper_heart_manual": "오독교 심법 · 중독된 적에게 피해 +2",
  "item.wuxia_rpg.thunder_array_manual": "천뢰진 비급",
  "tip.wuxia_rpg.thunder_array_manual": "무당파 절기 · 영력으로 뇌전 결계 전개",
  "item.wuxia_rpg.spirit_heart_manual": "태극심결 비급",
  "tip.wuxia_rpg.spirit_heart_manual": "무당파 심법 · 초당 영력 회복 +2",
  "block.wuxia_rpg.sect_altar_block": "문파 입문 비석",
  "block.wuxia_rpg.sealed_stone_block": "봉인 석비",
  "block.wuxia_rpg.alchemy_furnace_block": "연단로",
  "entity.wuxia_rpg.sect_master_npc": "문파 사부",
  "entity.wuxia_rpg.wuxia_merchant_npc": "강호 상인",
  "entity.wuxia_rpg.blacksmith_npc": "대장장이",
  "entity.wuxia_rpg.training_dummy": "수련용 목인",
  "entity.wuxia_rpg.bandit_warrior": "강호 도적",
  "entity.wuxia_rpg.demonic_footman": "흑풍 무사",
  "entity.wuxia_rpg.rogue_assassin": "암기 살수",
  "entity.wuxia_rpg.tomb_guardian": "고대 무덤 수호자",
  "entity.wuxia_rpg.frost_beast": "설산 야수",
  "entity.wuxia_rpg.boss_demonic_leader": "흑풍 대장",
  "subtitles.wuxia_rpg.cut": "검이 바람을 가름",
  "subtitles.wuxia_rpg.dash": "축지법으로 이동함",
  "subtitles.wuxia_rpg.hit": "무공이 적중함",
  "subtitles.wuxia_rpg.jade": "옥이 맑게 울림",
  "key.wuxia_rpg.dash": "축지법",
  "key.wuxia_rpg.rest": "운기조식",
  "key.wuxia_rpg.map": "강호 지도",
  "key.wuxia_rpg.heal": "금창약",
  "key.wuxia_rpg.qi": "청심환",
  "key.wuxia_rpg.cycle": "다음 무기",
  "key.wuxia_rpg.settings": "Rise of the Murim 설정",
  "key.wuxia_rpg.training": "수련 정보 및 강화",
  "key.wuxia_rpg.quick": "상황별 회복약 사용",
  "key.wuxia_rpg.palm": "혈염장",
  "category.wuxia_rpg": "Rise of the Murim",
  "itemGroup.wuxia_rpg.armory": "무림 · 병기와 비급",
  "key.wuxia_rpg.first": "장착 무공 첫째",
  "key.wuxia_rpg.second": "장착 무공 둘째",
  "key.wuxia_rpg.weapon": "무기 초식",
  "item.wuxia_rpg.dagger": "유성단검",
  "tip.wuxia_rpg.dagger": "좌클릭 근접 · Y 직선 투척, 한 번 관통",
  "item.wuxia_rpg.shuriken": "회풍수리검",
  "tip.wuxia_rpg.shuriken": "Y 연사 · 비화표륜 습득 시 세 갈래",
  "item.wuxia_rpg.fire_talisman": "화염부",
  "tip.wuxia_rpg.fire_talisman": "화염 폭발 · 4초 발화",
  "item.wuxia_rpg.ice_talisman": "빙결부",
  "tip.wuxia_rpg.ice_talisman": "주변 결빙과 속박",
  "item.wuxia_rpg.lightning_talisman": "뇌전부",
  "tip.wuxia_rpg.lightning_talisman": "부착 후 0.8초 뒤 낙뢰와 감전",
  "item.wuxia_rpg.binding_talisman": "봉인속박부",
  "tip.wuxia_rpg.binding_talisman": "회전 진법 · 약화와 4회 타격",
  "item.wuxia_rpg.detonation_talisman": "기폭부",
  "tip.wuxia_rpg.detonation_talisman": "지연 기폭 · 3회 연속 폭발",
  "item.wuxia_rpg.healing_talisman": "호신치유부",
  "tip.wuxia_rpg.healing_talisman": "자신과 파티원 회복 · 보호막",
  "item.wuxia_rpg.whirlwind_manual": "비화표륜 비급",
  "tip.wuxia_rpg.whirlwind_manual": "암기술 · 수리검 삼방 투척 · K에서 장착",
  "item.wuxia_rpg.unrefined_restoration_pill": "미정련 소환단",
  "tip.wuxia_rpg.unrefined_restoration_pill": "→ 소환단 · 회복 · 체력 +12, 내공 +40, 내공 상한 +10 (최대 3회)",
  "item.wuxia_rpg.restoration_pill": "소환단",
  "tip.wuxia_rpg.restoration_pill": "회복 · 체력 +12, 내공 +40, 내공 상한 +10 (최대 3회)",
  "item.wuxia_rpg.unrefined_solar_pill": "미정련 화양단",
  "tip.wuxia_rpg.unrefined_solar_pill": "→ 화양단 · 화양 · 화염 무공 +30%, 화염 저항 60초",
  "item.wuxia_rpg.solar_pill": "화양단",
  "tip.wuxia_rpg.solar_pill": "화양 · 화염 무공 +30%, 화염 저항 60초",
  "effect.wuxia_rpg.solar": "화양진기",
  "item.wuxia_rpg.unrefined_blood_fiend_pill": "미정련 혈마단",
  "tip.wuxia_rpg.unrefined_blood_fiend_pill": "→ 혈마단 · 마성 · 20초간 공격 +35%, 치명타 +25%p · 2초마다 체력 −1 (최소 1)",
  "item.wuxia_rpg.blood_fiend_pill": "혈마단",
  "tip.wuxia_rpg.blood_fiend_pill": "마성 · 20초간 공격 +35%, 치명타 +25%p · 2초마다 체력 −1 (최소 1)",
  "effect.wuxia_rpg.blood_fiend": "혈마진기",
  "item.wuxia_rpg.unrefined_glacial_pill": "미정련 한빙단",
  "tip.wuxia_rpg.unrefined_glacial_pill": "→ 한빙단 · 한기 · 빙결 무공 +30%, 방어 +4, 화염 저항 60초",
  "item.wuxia_rpg.glacial_pill": "한빙단",
  "tip.wuxia_rpg.glacial_pill": "한기 · 빙결 무공 +30%, 방어 +4, 화염 저항 60초",
  "effect.wuxia_rpg.glacial": "한빙진기",
  "item.wuxia_rpg.unrefined_marrow_pill": "미정련 세수단",
  "tip.wuxia_rpg.unrefined_marrow_pill": "→ 세수단 · 세수 · 기본 공격력 +1, 최대 체력 +2 영구 증가 (최대 3회)",
  "item.wuxia_rpg.marrow_pill": "세수단",
  "tip.wuxia_rpg.marrow_pill": "세수 · 기본 공격력 +1, 최대 체력 +2 영구 증가 (최대 3회)"
}
```

## src/main/resources/assets/wuxia_rpg/lang/en_us.json

```json
{
  "item.wuxia_rpg.black_iron_ore": "Black Iron Ore",
  "item.wuxia_rpg.black_iron_ingot": "Black Iron Ingot",
  "item.wuxia_rpg.meteor_iron_ore": "Meteor Iron Ore",
  "item.wuxia_rpg.meteor_iron_ingot": "Meteor Iron Ingot",
  "item.wuxia_rpg.white_jade": "White Jade",
  "item.wuxia_rpg.frost_jade": "Frost Jade",
  "item.wuxia_rpg.refining_stone": "Refining Stone",
  "item.wuxia_rpg.viper_venom_sac": "Viper Venom Sac",
  "item.wuxia_rpg.demonic_blood_crystal": "Demonic Blood Crystal",
  "item.wuxia_rpg.ancient_martial_token": "Ancient Martial Token",
  "item.wuxia_rpg.plum_essence": "Plum Essence",
  "item.wuxia_rpg.blood_lotus": "Blood Lotus",
  "item.wuxia_rpg.copper_coin": "Copper Coin",
  "item.wuxia_rpg.silver_tael": "Silver Tael",
  "item.wuxia_rpg.gold_tael": "Gold Tael",
  "item.wuxia_rpg.thousand_year_snow_ginseng": "Thousand Year Snow Ginseng",
  "tip.wuxia_rpg.thousand_year_snow_ginseng": "Thousand Year Snow Ginseng",
  "item.wuxia_rpg.thousand_year_lingzhi": "Thousand Year Lingzhi",
  "tip.wuxia_rpg.thousand_year_lingzhi": "Thousand Year Lingzhi",
  "item.wuxia_rpg.dragon_blood_pill": "Dragon Blood Pill",
  "tip.wuxia_rpg.dragon_blood_pill": "Dragon Blood Pill",
  "item.wuxia_rpg.immortal_peach": "Immortal Peach",
  "tip.wuxia_rpg.immortal_peach": "Immortal Peach",
  "item.wuxia_rpg.wound_ointment": "Wound Ointment",
  "tip.wuxia_rpg.wound_ointment": "Wound Ointment",
  "item.wuxia_rpg.clear_mind_pill": "Clear Mind Pill",
  "tip.wuxia_rpg.clear_mind_pill": "Clear Mind Pill",
  "item.wuxia_rpg.soul_return_pill": "Soul Return Pill",
  "tip.wuxia_rpg.soul_return_pill": "Soul Return Pill",
  "item.wuxia_rpg.antidote_pill": "Antidote Pill",
  "tip.wuxia_rpg.antidote_pill": "Antidote Pill",
  "item.wuxia_rpg.enlightenment_tea": "Enlightenment Tea",
  "tip.wuxia_rpg.enlightenment_tea": "Enlightenment Tea",
  "item.wuxia_rpg.basic_qi_manual": "Basic Qi Manual",
  "tip.wuxia_rpg.basic_qi_manual": "Right-click to learn",
  "item.wuxia_rpg.step_swiftness_manual": "Step Swiftness Manual",
  "tip.wuxia_rpg.step_swiftness_manual": "Right-click to learn",
  "item.wuxia_rpg.tread_snow_no_trace_manual": "Tread Snow No Trace Manual",
  "tip.wuxia_rpg.tread_snow_no_trace_manual": "Right-click to learn",
  "item.wuxia_rpg.sword_flight_manual": "Sword Flight Manual",
  "tip.wuxia_rpg.sword_flight_manual": "Right-click to learn",
  "item.wuxia_rpg.plum_sword_art_manual": "Plum Sword Art Manual",
  "tip.wuxia_rpg.plum_sword_art_manual": "Right-click to learn",
  "item.wuxia_rpg.black_moon_slash_manual": "Black Moon Slash Manual",
  "tip.wuxia_rpg.black_moon_slash_manual": "Right-click to learn",
  "item.wuxia_rpg.heaven_mountain_dart_manual": "Heaven Mountain Dart Manual",
  "tip.wuxia_rpg.heaven_mountain_dart_manual": "Right-click to learn",
  "item.wuxia_rpg.vajra_fist_manual": "Vajra Fist Manual",
  "tip.wuxia_rpg.vajra_fist_manual": "Right-click to learn",
  "item.wuxia_rpg.blood_flame_palm_manual": "Blood Flame Palm Manual",
  "tip.wuxia_rpg.blood_flame_palm_manual": "Blood Flame Palm · 2 HP and 18 Qi · Burns for 3s · 5s cooldown",
  "item.wuxia_rpg.azure_jade_pendant": "Azure Jade Pendant",
  "tip.wuxia_rpg.azure_jade_pendant": "Azure Jade Pendant",
  "item.wuxia_rpg.crimson_jade_pendant": "Crimson Jade Pendant",
  "tip.wuxia_rpg.crimson_jade_pendant": "Crimson Jade Pendant",
  "item.wuxia_rpg.ward_talisman": "Ward Talisman",
  "tip.wuxia_rpg.ward_talisman": "Ward Talisman",
  "item.wuxia_rpg.thunder_talisman": "Thunder Talisman",
  "tip.wuxia_rpg.thunder_talisman": "Thunder Talisman",
  "item.wuxia_rpg.spirit_bell": "Spirit Bell",
  "tip.wuxia_rpg.spirit_bell": "Spirit Bell",
  "item.wuxia_rpg.lightness_charm": "Lightness Charm",
  "tip.wuxia_rpg.lightness_charm": "Lightness Charm",
  "item.wuxia_rpg.wooden_sword": "Wooden Sword",
  "tip.wuxia_rpg.wooden_sword": "Wooden Sword",
  "item.wuxia_rpg.iron_wuxia_sword": "Iron Wuxia Sword",
  "tip.wuxia_rpg.iron_wuxia_sword": "Iron Wuxia Sword",
  "item.wuxia_rpg.plum_blossom_sword": "Plum Blossom Sword",
  "tip.wuxia_rpg.plum_blossom_sword": "Plum Blossom Sword",
  "item.wuxia_rpg.azure_steel_sword": "Azure Steel Sword",
  "tip.wuxia_rpg.azure_steel_sword": "Azure Steel Sword",
  "item.wuxia_rpg.purple_qi_sword": "Purple Qi Sword",
  "tip.wuxia_rpg.purple_qi_sword": "Purple Qi Sword",
  "item.wuxia_rpg.heaven_sword": "Heaven Sword",
  "tip.wuxia_rpg.heaven_sword": "Heaven Sword",
  "item.wuxia_rpg.broad_saber": "Broad Saber",
  "tip.wuxia_rpg.broad_saber": "Broad Saber",
  "item.wuxia_rpg.black_moon_saber": "Black Moon Saber",
  "tip.wuxia_rpg.black_moon_saber": "Black Moon Saber",
  "item.wuxia_rpg.blood_demon_saber": "Blood Demon Saber",
  "tip.wuxia_rpg.blood_demon_saber": "Blood Demon Saber",
  "item.wuxia_rpg.dragon_slayer_saber": "Dragon Slayer Saber",
  "tip.wuxia_rpg.dragon_slayer_saber": "Dragon Slayer Saber",
  "item.wuxia_rpg.traveler_staff": "Traveler Staff",
  "tip.wuxia_rpg.traveler_staff": "Traveler Staff",
  "item.wuxia_rpg.shaolin_demon_staff": "Shaolin Demon Staff",
  "tip.wuxia_rpg.shaolin_demon_staff": "Shaolin Demon Staff",
  "item.wuxia_rpg.white_flower_spear": "White Flower Spear",
  "tip.wuxia_rpg.white_flower_spear": "White Flower Spear",
  "item.wuxia_rpg.azure_dragon_glaive": "Azure Dragon Glaive",
  "tip.wuxia_rpg.azure_dragon_glaive": "Azure Dragon Glaive",
  "item.wuxia_rpg.flying_dart": "Flying Dart",
  "tip.wuxia_rpg.flying_dart": "Flying Dart",
  "item.wuxia_rpg.poison_needle": "Poison Needle",
  "tip.wuxia_rpg.poison_needle": "Poison Needle",
  "item.wuxia_rpg.plum_shuriken": "Plum Shuriken",
  "tip.wuxia_rpg.plum_shuriken": "Plum Shuriken",
  "item.wuxia_rpg.heaven_net_needle": "Heaven Net Needle",
  "tip.wuxia_rpg.heaven_net_needle": "Heaven Net Needle",
  "item.wuxia_rpg.iron_knuckle": "Iron Knuckle",
  "tip.wuxia_rpg.iron_knuckle": "Iron Knuckle",
  "item.wuxia_rpg.vajra_knuckle": "Vajra Knuckle",
  "tip.wuxia_rpg.vajra_knuckle": "Vajra Knuckle",
  "item.wuxia_rpg.ice_soul_knuckle": "Ice Soul Knuckle",
  "tip.wuxia_rpg.ice_soul_knuckle": "Ice Soul Knuckle",
  "item.wuxia_rpg.huashan_helmet": "Huashan Helmet",
  "tip.wuxia_rpg.huashan_helmet": "Huashan Helmet",
  "item.wuxia_rpg.huashan_chestplate": "Huashan Chestplate",
  "tip.wuxia_rpg.huashan_chestplate": "Huashan Chestplate",
  "item.wuxia_rpg.huashan_leggings": "Huashan Leggings",
  "tip.wuxia_rpg.huashan_leggings": "Huashan Leggings",
  "item.wuxia_rpg.huashan_boots": "Huashan Boots",
  "tip.wuxia_rpg.huashan_boots": "Huashan Boots",
  "item.wuxia_rpg.shaolin_helmet": "Shaolin Helmet",
  "tip.wuxia_rpg.shaolin_helmet": "Shaolin Helmet",
  "item.wuxia_rpg.shaolin_chestplate": "Shaolin Chestplate",
  "tip.wuxia_rpg.shaolin_chestplate": "Shaolin Chestplate",
  "item.wuxia_rpg.shaolin_leggings": "Shaolin Leggings",
  "tip.wuxia_rpg.shaolin_leggings": "Shaolin Leggings",
  "item.wuxia_rpg.shaolin_boots": "Shaolin Boots",
  "tip.wuxia_rpg.shaolin_boots": "Shaolin Boots",
  "item.wuxia_rpg.tang_helmet": "Tang Helmet",
  "tip.wuxia_rpg.tang_helmet": "Tang Helmet",
  "item.wuxia_rpg.tang_chestplate": "Tang Chestplate",
  "tip.wuxia_rpg.tang_chestplate": "Tang Chestplate",
  "item.wuxia_rpg.tang_leggings": "Tang Leggings",
  "tip.wuxia_rpg.tang_leggings": "Tang Leggings",
  "item.wuxia_rpg.tang_boots": "Tang Boots",
  "tip.wuxia_rpg.tang_boots": "Tang Boots",
  "item.wuxia_rpg.demonic_helmet": "Demonic Helmet",
  "tip.wuxia_rpg.demonic_helmet": "Demonic Helmet",
  "item.wuxia_rpg.demonic_chestplate": "Demonic Chestplate",
  "tip.wuxia_rpg.demonic_chestplate": "Demonic Chestplate",
  "item.wuxia_rpg.demonic_leggings": "Demonic Leggings",
  "tip.wuxia_rpg.demonic_leggings": "Demonic Leggings",
  "item.wuxia_rpg.demonic_boots": "Demonic Boots",
  "tip.wuxia_rpg.demonic_boots": "Demonic Boots",
  "item.wuxia_rpg.hermit_helmet": "Hermit Helmet",
  "tip.wuxia_rpg.hermit_helmet": "Hermit Helmet",
  "item.wuxia_rpg.hermit_chestplate": "Hermit Chestplate",
  "tip.wuxia_rpg.hermit_chestplate": "Hermit Chestplate",
  "item.wuxia_rpg.hermit_leggings": "Hermit Leggings",
  "tip.wuxia_rpg.hermit_leggings": "Hermit Leggings",
  "item.wuxia_rpg.hermit_boots": "Hermit Boots",
  "tip.wuxia_rpg.hermit_boots": "Hermit Boots",
  "item.wuxia_rpg.qinggang_sword": "Qinggang Sword",
  "tip.wuxia_rpg.qinggang_sword": "Qinggang Sword",
  "item.wuxia_rpg.xuanming_sword": "Xuanming Sword",
  "tip.wuxia_rpg.xuanming_sword": "Xuanming Sword",
  "item.wuxia_rpg.overlord_saber": "Overlord Saber",
  "tip.wuxia_rpg.overlord_saber": "Overlord Saber",
  "item.wuxia_rpg.vajra_gauntlet": "Vajra Gauntlet",
  "tip.wuxia_rpg.vajra_gauntlet": "Vajra Gauntlet",
  "item.wuxia_rpg.sect_robe": "Sect Robe",
  "tip.wuxia_rpg.sect_robe": "Sect Robe",
  "item.wuxia_rpg.qingfeng_boots": "Qingfeng Boots",
  "tip.wuxia_rpg.qingfeng_boots": "Qingfeng Boots",
  "item.wuxia_rpg.qianzhi_boots": "Qianzhi Boots",
  "tip.wuxia_rpg.qianzhi_boots": "Qianzhi Boots",
  "item.wuxia_rpg.jade_talisman": "Jade Talisman",
  "tip.wuxia_rpg.jade_talisman": "Jade Talisman",
  "item.wuxia_rpg.encounter_scroll": "Encounter Scroll",
  "tip.wuxia_rpg.encounter_scroll": "Encounter Scroll",
  "item.wuxia_rpg.seal_talisman": "Seal Talisman",
  "tip.wuxia_rpg.seal_talisman": "Seal Talisman",
  "item.wuxia_rpg.faction_token": "Faction Token",
  "item.wuxia_rpg.immortal_pill": "Immortal Pill",
  "tip.wuxia_rpg.immortal_pill": "Immortal Pill",
  "item.wuxia_rpg.immortal_elixir": "Immortal Elixir",
  "tip.wuxia_rpg.immortal_elixir": "Immortal Elixir",
  "item.wuxia_rpg.martial_manual": "Martial Manual",
  "tip.wuxia_rpg.martial_manual": "Right-click to learn",
  "item.wuxia_rpg.selection_book": "Selection Book",
  "tip.wuxia_rpg.selection_book": "Selection Book",
  "item.wuxia_rpg.sect_compass": "Sect Compass",
  "tip.wuxia_rpg.sect_compass": "Sect Compass",
  "item.wuxia_rpg.moonfall_sword": "Moonfall Sword",
  "tip.wuxia_rpg.moonfall_sword": "Moonfall Sword",
  "item.wuxia_rpg.sunfire_saber": "Sunfire Saber",
  "tip.wuxia_rpg.sunfire_saber": "Sunfire Saber",
  "item.wuxia_rpg.tiger_knuckle": "Tiger Knuckle",
  "tip.wuxia_rpg.tiger_knuckle": "Tiger Knuckle",
  "item.wuxia_rpg.lotus_dart": "Lotus Dart",
  "tip.wuxia_rpg.lotus_dart": "Lotus Dart",
  "item.wuxia_rpg.storm_spear": "Storm Spear",
  "tip.wuxia_rpg.storm_spear": "Storm Spear",
  "item.wuxia_rpg.eclipse_glaive": "Eclipse Glaive",
  "tip.wuxia_rpg.eclipse_glaive": "Eclipse Glaive",
  "item.wuxia_rpg.snow_arc_manual": "Snow Arc Manual",
  "tip.wuxia_rpg.snow_arc_manual": "Right-click to learn",
  "item.wuxia_rpg.ember_wheel_manual": "Ember Wheel Manual",
  "tip.wuxia_rpg.ember_wheel_manual": "Right-click to learn",
  "item.wuxia_rpg.lion_roar_manual": "Lion Roar Manual",
  "tip.wuxia_rpg.lion_roar_manual": "Right-click to learn",
  "item.wuxia_rpg.jade_rain_manual": "Jade Rain Manual",
  "tip.wuxia_rpg.jade_rain_manual": "Right-click to learn",
  "item.wuxia_rpg.spring_breath_manual": "Spring Breath Manual",
  "tip.wuxia_rpg.spring_breath_manual": "Right-click to learn",
  "item.wuxia_rpg.iron_skin_manual": "Iron Skin Manual",
  "tip.wuxia_rpg.iron_skin_manual": "Right-click to learn",
  "item.wuxia_rpg.constitution_ticket": "Constitution Ticket",
  "tip.wuxia_rpg.constitution_ticket": "Constitution Ticket",
  "item.wuxia_rpg.tao_manual": "Tao Manual",
  "tip.wuxia_rpg.tao_manual": "Right-click to learn",
  "item.wuxia_rpg.plum_rain_manual": "Plum Rain Manual",
  "tip.wuxia_rpg.plum_rain_manual": "Right-click to learn",
  "item.wuxia_rpg.plum_heart_manual": "Plum Heart Manual",
  "tip.wuxia_rpg.plum_heart_manual": "Right-click to learn",
  "item.wuxia_rpg.blood_scythe_manual": "Blood Scythe Manual",
  "tip.wuxia_rpg.blood_scythe_manual": "Right-click to learn",
  "item.wuxia_rpg.demon_heart_manual": "Demon Heart Manual",
  "tip.wuxia_rpg.demon_heart_manual": "Right-click to learn",
  "item.wuxia_rpg.vajra_chime_manual": "Vajra Chime Manual",
  "tip.wuxia_rpg.vajra_chime_manual": "Right-click to learn",
  "item.wuxia_rpg.lotus_heart_manual": "Lotus Heart Manual",
  "tip.wuxia_rpg.lotus_heart_manual": "Right-click to learn",
  "item.wuxia_rpg.venom_burst_manual": "Venom Burst Manual",
  "tip.wuxia_rpg.venom_burst_manual": "Right-click to learn",
  "item.wuxia_rpg.toxin_heart_manual": "Toxin Heart Manual",
  "tip.wuxia_rpg.toxin_heart_manual": "Right-click to learn",
  "item.wuxia_rpg.glacier_manual": "Glacier Manual",
  "tip.wuxia_rpg.glacier_manual": "Right-click to learn",
  "item.wuxia_rpg.frost_heart_manual": "Frost Heart Manual",
  "tip.wuxia_rpg.frost_heart_manual": "Right-click to learn",
  "item.wuxia_rpg.wind_reap_manual": "Wind Reap Manual",
  "tip.wuxia_rpg.wind_reap_manual": "Right-click to learn",
  "item.wuxia_rpg.wind_heart_manual": "Wind Heart Manual",
  "tip.wuxia_rpg.wind_heart_manual": "Right-click to learn",
  "item.wuxia_rpg.dragon_roar_manual": "Dragon Roar Manual",
  "tip.wuxia_rpg.dragon_roar_manual": "Right-click to learn",
  "item.wuxia_rpg.winding_heart_manual": "Winding Heart Manual",
  "tip.wuxia_rpg.winding_heart_manual": "Right-click to learn",
  "item.wuxia_rpg.miasma_manual": "Miasma Manual",
  "tip.wuxia_rpg.miasma_manual": "Right-click to learn",
  "item.wuxia_rpg.viper_heart_manual": "Viper Heart Manual",
  "tip.wuxia_rpg.viper_heart_manual": "Right-click to learn",
  "item.wuxia_rpg.thunder_array_manual": "Thunder Array Manual",
  "tip.wuxia_rpg.thunder_array_manual": "Right-click to learn",
  "item.wuxia_rpg.spirit_heart_manual": "Spirit Heart Manual",
  "tip.wuxia_rpg.spirit_heart_manual": "Right-click to learn",
  "block.wuxia_rpg.sect_altar_block": "Sect Altar Block",
  "block.wuxia_rpg.sealed_stone_block": "Sealed Stone Block",
  "block.wuxia_rpg.alchemy_furnace_block": "Alchemy Furnace Block",
  "entity.wuxia_rpg.sect_master_npc": "Sect Master Npc",
  "entity.wuxia_rpg.wuxia_merchant_npc": "Wuxia Merchant Npc",
  "entity.wuxia_rpg.blacksmith_npc": "Blacksmith Npc",
  "entity.wuxia_rpg.training_dummy": "Training Dummy",
  "entity.wuxia_rpg.bandit_warrior": "Bandit Warrior",
  "entity.wuxia_rpg.demonic_footman": "Demonic Footman",
  "entity.wuxia_rpg.rogue_assassin": "Rogue Assassin",
  "entity.wuxia_rpg.tomb_guardian": "Tomb Guardian",
  "entity.wuxia_rpg.frost_beast": "Frost Beast",
  "entity.wuxia_rpg.boss_demonic_leader": "Boss Demonic Leader",
  "subtitles.wuxia_rpg.cut": "Sword swishes",
  "subtitles.wuxia_rpg.dash": "Wind rushes",
  "subtitles.wuxia_rpg.hit": "Strike lands",
  "subtitles.wuxia_rpg.jade": "Jade chimes",
  "key.wuxia_rpg.dash": "Dash",
  "key.wuxia_rpg.rest": "Rest",
  "key.wuxia_rpg.map": "Map",
  "key.wuxia_rpg.heal": "Heal",
  "key.wuxia_rpg.qi": "Qi",
  "key.wuxia_rpg.cycle": "Cycle",
  "key.wuxia_rpg.settings": "Rise of the Murim Settings",
  "key.wuxia_rpg.training": "Training and upgrades",
  "key.wuxia_rpg.quick": "Smart recovery",
  "key.wuxia_rpg.palm": "Blood Flame Palm",
  "category.wuxia_rpg": "Rise of the Murim",
  "itemGroup.wuxia_rpg.armory": "Murim · Arms and Manuals",
  "key.wuxia_rpg.first": "Equipped art I",
  "key.wuxia_rpg.second": "Equipped art II",
  "key.wuxia_rpg.weapon": "Weapon technique",
  "item.wuxia_rpg.dagger": "Meteor Dagger",
  "item.wuxia_rpg.shuriken": "Gale Shuriken",
  "item.wuxia_rpg.fire_talisman": "Flame Seal",
  "item.wuxia_rpg.ice_talisman": "Frost Seal",
  "item.wuxia_rpg.lightning_talisman": "Lightning Seal",
  "item.wuxia_rpg.binding_talisman": "Binding Seal",
  "item.wuxia_rpg.detonation_talisman": "Detonation Seal",
  "item.wuxia_rpg.healing_talisman": "Healing Seal",
  "item.wuxia_rpg.whirlwind_manual": "Whirling Stars Manual",
  "tip.wuxia_rpg.dagger": "Melee or throw through one target",
  "tip.wuxia_rpg.shuriken": "Rapid throw. Learn Whirling Stars for a fan of three",
  "tip.wuxia_rpg.fire_talisman": "Burst and burn for 4s",
  "tip.wuxia_rpg.ice_talisman": "Freeze and immobilize nearby enemies",
  "tip.wuxia_rpg.lightning_talisman": "Lightning after 0.8s, shocks enemies",
  "tip.wuxia_rpg.binding_talisman": "Binds and weakens, strikes four times",
  "tip.wuxia_rpg.detonation_talisman": "Delayed chain of three explosions",
  "tip.wuxia_rpg.healing_talisman": "Heal and shield yourself and nearby party members",
  "tip.wuxia_rpg.whirlwind_manual": "Three shuriken in a fan. Equip from the training screen",
  "item.wuxia_rpg.unrefined_restoration_pill": "Unrefined Lesser Restoration Pill",
  "tip.wuxia_rpg.unrefined_restoration_pill": "→ Lesser Restoration Pill · Restore 12 HP and 40 Qi. +10 maximum Qi for the first three doses.",
  "item.wuxia_rpg.restoration_pill": "Lesser Restoration Pill",
  "tip.wuxia_rpg.restoration_pill": "Restore 12 HP and 40 Qi. +10 maximum Qi for the first three doses.",
  "item.wuxia_rpg.unrefined_solar_pill": "Unrefined Solar Pill",
  "tip.wuxia_rpg.unrefined_solar_pill": "→ Solar Pill · Fire arts +30% and fire resistance for 60s.",
  "item.wuxia_rpg.solar_pill": "Solar Pill",
  "tip.wuxia_rpg.solar_pill": "Fire arts +30% and fire resistance for 60s.",
  "effect.wuxia_rpg.solar": "Solar Qi",
  "item.wuxia_rpg.unrefined_blood_fiend_pill": "Unrefined Blood Fiend Pill",
  "tip.wuxia_rpg.unrefined_blood_fiend_pill": "→ Blood Fiend Pill · Attack +35%, critical chance +25 points for 20s. Lose 1 HP per 2s, down to 1.",
  "item.wuxia_rpg.blood_fiend_pill": "Blood Fiend Pill",
  "tip.wuxia_rpg.blood_fiend_pill": "Attack +35%, critical chance +25 points for 20s. Lose 1 HP per 2s, down to 1.",
  "effect.wuxia_rpg.blood_fiend": "Blood Frenzy",
  "item.wuxia_rpg.unrefined_glacial_pill": "Unrefined Glacial Pill",
  "tip.wuxia_rpg.unrefined_glacial_pill": "→ Glacial Pill · Ice arts +30%, armor +4 and fire resistance for 60s.",
  "item.wuxia_rpg.glacial_pill": "Glacial Pill",
  "tip.wuxia_rpg.glacial_pill": "Ice arts +30%, armor +4 and fire resistance for 60s.",
  "effect.wuxia_rpg.glacial": "Glacial Qi",
  "item.wuxia_rpg.unrefined_marrow_pill": "Unrefined Marrow Cleansing Pill",
  "tip.wuxia_rpg.unrefined_marrow_pill": "→ Marrow Cleansing Pill · Permanent +1 attack and +2 max HP, up to three doses.",
  "item.wuxia_rpg.marrow_pill": "Marrow Cleansing Pill",
  "tip.wuxia_rpg.marrow_pill": "Permanent +1 attack and +2 max HP, up to three doses."
}
```

## src/gametest/java/kr/wuxia/Checks.java

```java
package kr.wuxia;

import net.fabricmc.fabric.api.gametest.v1.FabricGameTest;
import net.minecraft.test.*;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.registry.*;
import net.minecraft.entity.attribute.EntityAttributes;

public class Checks implements FabricGameTest {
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
        ctx.assertTrue(count==34,"all sites");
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
            if(g.key.equals("poison_needle"))ctx.assertTrue(mob.hasStatusEffect(net.minecraft.entity.effect.StatusEffects.POISON),"poison");
            if(g.spec.cold())ctx.assertTrue(mob.hasStatusEffect(net.minecraft.entity.effect.StatusEffects.SLOWNESS),"frost");
            System.out.println("DAMAGE_OK "+g.key+" "+delta);
            java.util.Arrays.fill(s.bolts,null);mob.discard();tested++;
        }
        ctx.assertTrue(tested==35,"all weapons");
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
        for(int sect=1;sect<=9;sect++){
            int school=Wuxia.lineage(sect),book=14+2*sect;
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
        ctx.assertTrue(kits.size()==13&&weapons==41&&pills==21&&pages.size()==180,"contents "+weapons+" "+pills+" "+pages.size());
        var commands=w.getServer().getCommandManager();
        commands.executeWithPrefix(p.getCommandSource().withLevel(0),"murim testall");
        ctx.assertTrue(p.getInventory().main.stream().noneMatch(st->st.contains(net.minecraft.component.DataComponentTypes.CONTAINER)),"permission");
        commands.executeWithPrefix(p.getCommandSource().withLevel(2),"murim testall");
        ctx.assertTrue(p.getInventory().main.stream().filter(st->st.contains(net.minecraft.component.DataComponentTypes.CONTAINER)).count()==13,"operator grant");
        int filled=(int)p.getInventory().main.stream().filter(st->!st.isEmpty()).count();
        ctx.assertTrue(Practice.grant(p)==1&&Practice.grant(p)==0&&p.getInventory().main.stream().filter(st->!st.isEmpty()).count()==filled+13,"full inventory");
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
    public void registries(TestContext ctx){
        var w=ctx.getWorld();
        for(String site:Hint.POINTS){
            ctx.assertTrue(w.getStructureTemplateManager().getTemplate(Wuxia.id(site)).isPresent(),site);
            ctx.assertTrue(w.getRegistryManager().get(RegistryKeys.STRUCTURE).containsId(Wuxia.id(site)),"worldgen "+site);
        }
        ctx.assertTrue(Gear.ALL.size()==147,"catalog");
        for(var type:Actors.FRIENDS.values()){
            var npc=type.create(w);ctx.assertTrue(npc!=null&&npc.getMaxHealth()==40,"npc");
        }
        for(var type:Actors.ENEMIES.values()){
            var mob=type.create(w);ctx.assertTrue(mob!=null&&mob.getAttributeValue(EntityAttributes.GENERIC_ATTACK_DAMAGE)>0,"enemy");
            if(mob.boss())ctx.assertTrue(mob.getMaxHealth()==250,"boss health");
        }
        ctx.complete();
    }
}
```

## src/clienttest/java/kr/wuxia/client/AssetCheck.java

```java
package kr.wuxia.client;

import kr.wuxia.Wuxia;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.registry.Registries;
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import kr.wuxia.Gear;
import java.util.*;
import net.minecraft.item.ArmorItem;

public final class AssetCheck implements ClientModInitializer {
    int ticks;
    boolean checked;
    static final class Display extends Screen {
        final ItemStack[][] sheets;
        int frames,page;
        static int category(ItemStack stack){
            if(Gear.style(stack)>0)return 0;
            if(stack.getItem() instanceof ArmorItem)return 1;
            String name=Registries.ITEM.getId(stack.getItem()).getPath();
            if(name.contains("manual") || name.equals("constitution_ticket") || name.endsWith("_talisman") || name.endsWith("_pendant")
                || name.endsWith("_block") || name.equals("spirit_bell") || name.equals("lightness_charm")
                || name.equals("selection_book") || name.equals("sect_compass") || name.equals("encounter_scroll"))return 2;
            return 3;
        }
        Display(){
            super(Text.literal("Wuxia"));
            sheets=new ItemStack[5][];
            sheets[0]=Registries.ITEM.stream().filter(i->Registries.ITEM.getId(i).getNamespace().equals("wuxia_rpg"))
                .map(ItemStack::new).sorted(Comparator.comparingInt(Display::category)).toArray(ItemStack[]::new);
            for(int k=1;k<=4;k++){
                int cat=k-1;
                sheets[k]=Arrays.stream(sheets[0]).filter(s->category(s)==cat).toArray(ItemStack[]::new);
                if(sheets[k].length>49)throw new AssertionError("too many items");
            }
        }
        @Override public void render(DrawContext d,int mouseX,int mouseY,float delta){
            d.fill(0,0,width,height,0xff11202b);
            if(page>=sheets.length)return;
            ItemStack[] pieces=sheets[page];
            int cols=page==0?13:7,rows=page==0?12:7;
            float s=Math.min((width-6f)/cols,(height-6f)/rows);
            for(int i=0;i<pieces.length;i++){
                var m=d.getMatrices();
                m.push();m.translate((width-cols*s)/2+s*(i%cols),(height-rows*s)/2+s*(i/cols),0);
                m.scale(s/20,s/20,1);
                d.fill(0,0,19,19,0xff253646);
                d.drawItem(pieces[i],2,2);m.pop();
            }
            if(++frames==6){
                d.draw();
                try(var pic=ScreenshotRecorder.takeScreenshot(client.getFramebuffer())){
                    pic.writeTo(java.nio.file.Path.of("catalog-"+page+".png"));
                }catch(java.io.IOException e){throw new AssertionError(e);}
                System.out.println("CATALOG_OK "+page+" "+pieces.length);
                frames=0;
                if(++page==sheets.length)client.setScreen(new Preview());
            }
        }
    }
    static final class Preview extends TrainingScreen {
        int frames;
        final kr.wuxia.Wire.Hud data=new kr.wuxia.Wire.Hud(86,135,108,1,1,0,0,10,10,0x3ffffL,10|(14<<6)|(17<<12),32,60,1,31,0);
        @Override public void tick(){update(data,18,26);}
        @Override public void render(DrawContext d,int mx,int my,float delta){
            super.render(d,mx,my,delta);
            if(++frames!=6)return;
            if(page==0&&(!buttons[0].active||!buttons[2].active||progress<=0))throw new AssertionError("training state");
            d.draw();
            try(var pic=ScreenshotRecorder.takeScreenshot(client.getFramebuffer())){
                pic.writeTo(java.nio.file.Path.of(page==0?"training.png":page==1?"arts.png":"traits.png"));
            }catch(java.io.IOException e){throw new AssertionError(e);}
            if(page!=3){frames=0;switchPage(page==0?1:3);return;}
            System.out.println("TRAINING_OK");client.scheduleStop();
        }
    }
    public void onInitializeClient(){
        ClientTickEvents.END_CLIENT_TICK.register(c->{
            if(++ticks>1200){c.scheduleStop();return;}
            if(checked||c.getOverlay()!=null||c.currentScreen==null||ticks<30)return;
            checked=true;
            for(var slot:new net.minecraft.entity.EquipmentSlot[]{net.minecraft.entity.EquipmentSlot.CHEST,
                    net.minecraft.entity.EquipmentSlot.LEGS,net.minecraft.entity.EquipmentSlot.HEAD,net.minecraft.entity.EquipmentSlot.FEET})
                for(String style:new String[]{"huashan_set","shaolin_set","tang_set","demonic_set","hermit_set","sect_robe","qianzhi_boots","qingfeng_boots"})
                    Clothes.bake(slot,style);
            var track=new MotionTrack();
            for(int i=1;i<=kr.wuxia.Wire.Motion.PRESS;i++){
                track.pose(i,.35f,true);
                if(!Float.isFinite(track.pitch)||track.weight<=0)throw new AssertionError("pose "+i);
                track.pose(i,1,true);
                if(i<10 && Math.abs(track.weight)>.0001f)throw new AssertionError("reset "+i);
            }
            for(int form:new int[]{1,2,3,4,5,13,14,15,31})for(int beat=0;beat<3;beat++){
                track.combo(form,beat,.47f,1.65f);
                if(!Float.isFinite(track.pitch+track.yaw+track.roll+track.twist)||track.weight<=0)throw new AssertionError("combo");
                track.combo(form,beat,1,1.65f);
                if(Math.abs(track.weight)>.0001f)throw new AssertionError("combo reset");
            }
            int count=0;
            for(var id:Registries.ITEM.getIds()){
                if(!id.getNamespace().equals("wuxia_rpg"))continue;
                var item=Registries.ITEM.get(id);
                if(c.getItemRenderer().getModels().getModel(item)==c.getBakedModelManager().getMissingModel())
                    throw new AssertionError("Missing model "+id);
                var quads=c.getItemRenderer().getModels().getModel(item).getQuads(null,null,net.minecraft.util.math.random.Random.create(2));
                if(quads.size()<48 || quads.stream().anyMatch(q->q.getSprite().getContents().getId().getPath().equals("missingno")))
                    throw new AssertionError("Missing geometry or texture "+id+" "+quads.size());
                count++;
            }
            for(String key:new String[]{"cut","hit","jade","dash"})
                if(c.getSoundManager().get(Wuxia.id(key))==null)throw new AssertionError("Missing sound "+key);
            if(count!=150)throw new AssertionError("models "+count);
            System.out.println("WUXIA_CLIENT_OK models="+count+" sounds=4");
            c.setScreen(new Display());
        });
    }
}
```

## src/field/java/kr/wuxia/Field.java

```java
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
    private static void look(ServerPlayerEntity p,Vec3d eye,Vec3d focus){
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
        if(weapons.size()!=41)throw new IllegalStateException("armory changed");
        System.out.println("ARENA "+y+" "+weapons.size());
    }
    private void slate(int i,String title){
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
    private void step(MinecraftServer server){
        if(ready.size()<(tour?1:2))return;
        ServerWorld w=server.getOverworld();
        if(++time==0){
            actor=server.getPlayerManager().getPlayer("Swordsman");
            viewer=server.getPlayerManager().getPlayer("Witness");
            if(gallery){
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
        ServerTickEvents.END_SERVER_TICK.register(this::step);
    }
}
```

## src/field/client/kr/wuxia/client/Film.java

```java
package kr.wuxia.client;

import kr.wuxia.Field;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.world.CreateWorldScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.util.Hand;
import java.nio.file.*;
import java.io.*;
import java.util.concurrent.*;

public final class Film implements ClientModInitializer {
    private static final boolean alchemy=Boolean.getBoolean("murim.alchemy");
    private static final boolean tour=Boolean.getBoolean("murim.tour");
    private static final boolean camera=Boolean.getBoolean("murim.camera");
    private static final Path dir=Path.of("frames");
    private static final ExecutorService io=Executors.newSingleThreadExecutor(r->{Thread t=new Thread(r);t.setDaemon(true);return t;});
    private static int index=-1,frame,tick,samples,received,kind,swings;
    private static long begin,lastFrame;
    private static boolean ready,creating,started;
    private static String previous="";
    private static void host(MinecraftClient client){
        if(client.getOverlay()!=null||started)return;
        if(!creating&&client.currentScreen instanceof TitleScreen title){
            creating=true;
            client.setScreen(new net.minecraft.client.gui.screen.world.SelectWorldScreen(title));
        }else if(creating&&client.currentScreen instanceof net.minecraft.client.gui.screen.world.SelectWorldScreen select){
            for(var element:select.children())if(element instanceof ButtonWidget button&&button.active&&button.getMessage().getString().equals(net.minecraft.text.Text.translatable("selectWorld.create").getString())){
                button.onPress();return;
            }
        }else if(creating&&client.currentScreen instanceof CreateWorldScreen screen){
            for(var element:screen.children()){
                if(element instanceof ButtonWidget button&&button.active&&button.getMessage().getString().equals(net.minecraft.text.Text.translatable("selectWorld.create").getString())){
                    screen.getWorldCreator().setSeed("20790401");
                    started=true;
                    button.onPress();
                    return;
                }
            }
        }
    }
    private static void listen(MinecraftClient client){
        var server=client.getServer();
        server.execute(()->{
            try{
                server.setOnlineMode(false);
                server.getNetworkIo().bind(java.net.InetAddress.getByName("127.0.0.1"),25586);
                System.out.println("LOOPBACK_READY");
            }catch(IOException ex){throw new UncheckedIOException(ex);}
        });
    }
    private static String shot="";
    private static final java.util.Set<String> rendered=new java.util.HashSet<>();
    public static void report(String text){
        if(index>=49&&text.contains("|"))System.out.println("ACTION "+index+" "+tick+" "+text.replaceAll("§.",""));
    }
    public static void effect(String type){
        if(index>=0&&rendered.add(index+" "+type))System.out.println("DRAW_FX "+index+" "+type);
    }
    public static void observe(int k,boolean render){
        if(index<0)return;
        if(render){
            if(received>0&&k==kind)samples++;
            else if(received==0)swings++;
        }else{
            received++;kind=k;
            System.out.println("CUE "+index+" "+k+" "+System.currentTimeMillis());
        }
    }
    private static void next(Field.Slate v){
        if(index>=0)System.out.println("RESULT "+index+" "+shot+" "+frame+" "+received+" "+kind+" "+samples+" "+swings+" "+(System.currentTimeMillis()-begin));
        index=v.index();shot=v.name();begin=System.currentTimeMillis();
        frame=tick=samples=received=kind=swings=0;
        System.out.println("SLATE "+index+" "+shot+" "+begin);
        if(index==-2){
            io.shutdown();
            try{io.awaitTermination(15,TimeUnit.SECONDS);}catch(InterruptedException e){Thread.currentThread().interrupt();}
            System.out.println("FILM_DONE");
            MinecraftClient.getInstance().scheduleStop();
        }
    }
    private static void capture(){
        long now=System.currentTimeMillis();
        if(index<0||now-lastFrame<31)return;
        lastFrame=now;
        var pic=ScreenshotRecorder.takeScreenshot(MinecraftClient.getInstance().getFramebuffer());
        var file=dir.resolve(index+"-"+(now-begin)+"-"+(frame++)+".png");
        io.execute(()->{
            try(pic){pic.writeTo(file);}
            catch(IOException ex){throw new UncheckedIOException(ex);}
        });
    }
    @Override public void onInitializeClient(){
        try{Files.createDirectories(dir);}catch(IOException ex){throw new UncheckedIOException(ex);}
        if(alchemy){
            net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback.EVENT.register((stack,context,type,lines)->{
                if(index<300||index>302)return;
                for(var line:lines)if(line.getString().contains("정련 남음"))
                    System.out.println("LIVE_TIP "+index+" "+line.getString().replaceAll("§.",""));
            });
            net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AFTER_INIT.register((client,screen,width,height)->{
                if(!(screen instanceof net.minecraft.client.gui.screen.ingame.AbstractFurnaceScreen<?> furnace))return;
                net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.afterRender(screen).register((scr,draw,mx,my,delta)->{
                    var stack=furnace.getScreenHandler().getSlot(0).getStack();
                    if(!stack.isEmpty())draw.drawItemTooltip(client.textRenderer,stack,width/2-33,height/2-46);
                    draw.draw();capture();
                });
            });
        }
        ClientPlayNetworking.registerGlobalReceiver(Field.Slate.ID,(v,c)->next(v));
        ClientTickEvents.END_CLIENT_TICK.register(c->{
            if(!ready){
                String screen=c.currentScreen==null?"play":c.currentScreen.getClass().getSimpleName();
                if(!previous.equals(screen)){System.out.println("SCREEN "+screen);previous=screen;}
                if(!camera)host(c);
            }
            if(c.world==null||c.player==null||c.getOverlay()!=null)return;
            if(!ready&&c.player.age>40&&c.currentScreen==null){
                if(!camera&&!tour)listen(c);
                c.options.hudHidden=camera||tour;
                ready=true;ClientPlayNetworking.send(new Field.Ready());
                System.out.println("FILM_READY "+c.player.getGameProfile().getName());
            }
            if(alchemy){
                if(camera||index<310||index>314)return;
                tick++;
                if(tick==12)c.interactionManager.interactItem(c.player,Hand.MAIN_HAND);
                if(tick==46&&(index==311||index==312||index==313))WuxiaClient.send(index==313?18:16);
                return;
            }
            if(camera||index<0||index>=100)return;
            tick++;
            if(HitboxView.active()&&rendered.add("bounds "+index))System.out.println("BOUNDS "+index);
            boolean arm=index<33||index>=49&&index<57;
            if(tick==4&&(index==49||index==53||index==58))c.getNetworkHandler().sendChatCommand("murim hitbox on");
            if(tick==4&&(index==50||index==54||index==59))c.getNetworkHandler().sendChatCommand("murim hitbox off");
            if(arm&&(tick==10||tick==20||tick==30)){
                if(c.targetedEntity!=null)c.interactionManager.attackEntity(c.player,c.targetedEntity);
                c.player.swingHand(Hand.MAIN_HAND);
            }
            if(arm&&tick==41)WuxiaClient.send(18);
            if(index>=63&&tick==16){
                System.out.println("RIGHT_CLICK "+index+" "+c.crosshairTarget.getType());
                ((kr.wuxia.mixin.UseItemProbeMixin)c).wuxia$rightClick();
            }
            if(index<63&&!arm&&tick==11)WuxiaClient.send(index==48?15:index==57?17:16);
        });
        if(camera||tour)WorldRenderEvents.END.register(ctx->{if(!alchemy||index>=310)capture();});
        else HudRenderCallback.EVENT.register((d,t)->{if(!alchemy||index>=310){d.draw();capture();}});
    }
}
```

## tools/alchemy.py

```py
import json
from collection import part,sheet
from export_models import resolve

ROWS=[
 ('restoration_pill','소환단','Lesser Restoration Pill',1200,'thousand_year_lingzhi honey_bottle wheat',
  '회복 · 체력 +12, 내공 +40, 내공 상한 +10 (최대 3회)','Restore 12 HP and 40 Qi. +10 maximum Qi for the first three doses.',
  '132329 135548 2ABA89 F6FFF1 90421D F8CA72 86FFCE 53291E',[4,6,31,12,4]),
 ('solar_pill','화양단','Solar Pill',1500,'plum_essence blaze_powder honey_bottle',
  '화양 · 화염 무공 +30%, 화염 저항 60초','Fire arts +30% and fire resistance for 60s.',
  '39170F B12C12 FF7826 FFF6C4 972E0C FFD87A FFFA70 73240F',[2,6,21,31,14]),
 ('blood_fiend_pill','혈마단','Blood Fiend Pill',1800,'blood_lotus demonic_blood_crystal ghast_tear',
  '마성 · 20초간 공격 +35%, 치명타 +25%p · 2초마다 체력 −1 (최소 1)','Attack +35%, critical chance +25 points for 20s. Lose 1 HP per 2s, down to 1.',
  '160E1B 781731 DA1745 FFE0C8 541821 F6AA5A FF7093 350D20',[4,14,31,27,14]),
 ('glacial_pill','한빙단','Glacial Pill',2100,'thousand_year_snow_ginseng frost_jade snowball',
  '한기 · 빙결 무공 +30%, 방어 +4, 화염 저항 60초','Ice arts +30%, armor +4 and fire resistance for 60s.',
  '11284E 255C9E 53C5F9 F5FFFF 546697 E3E6FF A4FFFF 253F69',[21,14,31,14,21]),
 ('marrow_pill','세수단','Marrow Cleansing Pill',2400,'white_jade thousand_year_lingzhi blood_lotus amethyst_shard',
  '세수 · 기본 공격력 +1, 최대 체력 +2 영구 증가 (최대 3회)','Permanent +1 attack and +2 max HP, up to three doses.',
  '281533 65358C B674E8 F9F2FF 824327 FFCD64 F9C4FF 55285B',[4,10,21,10,4])
]
BUFFS={'solar_pill':('solar','화양진기','Solar Qi'),'blood_fiend_pill':('blood_fiend','혈마진기','Blood Frenzy'),
       'glacial_pill':('glacial','한빙진기','Glacial Qi')}

def model(glyph,raw):
    parts=[part('받침',0,-5.7,0,8,1,6,0),part('약접시',0,-4.85,0,10,1,7,4),
           part('전면 금테',0,-4.48,3.6,10.4,.6,.46,5)]
    if raw:
        parts+=[part('약초 반죽',0,-2.4,0,7.8,4,5.6,7),part('반죽 윗면',.3,.2,0,6,1.8,5,4),
                part('약성 심재',0,1.55,0,3.5,1.9,3.6,2),part('묶음끈',0,-1.6,2.93,.92,5.7,.47,5,22.5)]
        for side in (-1,1):
            parts+=[part(f'약엽 {side}',3.9*side,1,0,2.2,6,2.5,1,-45*side),
                    part(f'잎맥 {side}',3.95*side,1.2,1.36,.5,5,.36,6,-45*side),
                    part(f'가루 {side}',2.2*side,-2.1,2.94,1.2,1.2,.38,2,45)]
        return parts
    parts+=[part('단심',0,.82,0,8.8,6,6,2),part('환체',0,.82,0,6,8.8,5.7,2),
            part('주옥',0,.82,0,7.75,7.75,5,2),part('광택',-2.52,3.3,3.13,1.65,.84,.28,3,45),
            part('영롱',-1.44,4.28,2.94,.74,.74,.28,6),part('옥좌',0,-3.82,0,5,.95,5,5)]
    for sign in (-1,1):
        parts+=[part(f'호광 {sign}',5.6*sign,1.28,0,.55,5.1,.6,6,-22.5*sign),
                part(f'성광 {sign}',4.1*sign,5.58,0,1.3,1.3,.54,5,45)]
    for y,row in enumerate(glyph):
        for x in range(5):
            if row&(16>>x):parts.append(part(f'단문 {y}-{x}',x-2,2.72-y,3.13,.99,.99,.24,3 if x==2 else 0))
    return parts

def icon(png,key,pal,glyph):
    shades=pal.split()
    rows=[]
    for y in range(18):
        row=[]
        for x in range(18):
            d=abs(x-8.5)+abs(y-8.5)
            c='.' if d>10 else 'g' if d>=9 else 'b' if d>6 else 'c'
            if 4<=x<14 and 4<=y<14 and glyph[(y-4)//2]&(16>>((x-4)//2)):c='w'
            row.append(c)
        rows.append(row)
    png('mob_effect/'+key,rows,dict(g=shades[5],b=shades[1],c=shades[2],w=shades[3]))

def generate(root,asset,data,png):
    rows=dict(line.split('\t') for line in (root/'catalog.tsv').read_text('utf8').splitlines())
    langs=[json.loads((root/f'assets/wuxia_rpg/lang/{name}.json').read_text('utf8')) for name in ('ko_kr','en_us')]
    display=resolve('wuxia_rpg:item/clear_mind_pill')['display']
    display['gui']=dict(rotation=[0,-22.5,0],translation=[0,0,0],scale=[1.02]*3)
    def unlock(recipe,material):
        data('advancement/recipes/'+recipe,dict(parent='minecraft:recipes/root',rewards=dict(recipes=['wuxia_rpg:'+recipe]),
             criteria=dict(material=dict(trigger='minecraft:inventory_changed',conditions=dict(items=[dict(items=material)])))))
    for key,ko,en,ticks,ingredients,tip,hint,palette,glyph in ROWS:
        raw='unrefined_'+key
        for item in [raw,key]:
            rows[item]='pill'
            sheet(png,'item/'+item,palette)
            asset('models/item/'+item,dict(textures={'0':'wuxia_rpg:item/'+item,'particle':'#0'},texture_size=[16,16],
                  gui_light='front',display=display,elements=model(glyph,item==raw)))
            for lang,name,desc,prefix in zip(langs,[ko,en],[tip,hint],['미정련 ','Unrefined ']):
                lang['item.wuxia_rpg.'+item]=(prefix if item==raw else '')+name
                lang['tip.wuxia_rpg.'+item]=('→ '+name+' · ' if item==raw else '')+desc
        if key in BUFFS:
            buff,kr,us=BUFFS[key]
            icon(png,buff,palette,glyph)
            for lang,label in zip(langs,[kr,us]):lang['effect.wuxia_rpg.'+buff]=label
        inputs=[dict(item=('wuxia_rpg:' if k in rows else 'minecraft:')+k) for k in ingredients.split()]
        data('recipe/'+raw,dict(type='minecraft:crafting_shapeless',category='misc',ingredients=inputs,result=dict(id='wuxia_rpg:'+raw,count=1)))
        unlock(raw,inputs[0]['item'])
        for mode in ['smelting','blasting']:
            recipe=key+'_from_'+mode
            data('recipe/'+recipe,dict(type='minecraft:'+mode,category='misc',ingredient=dict(item='wuxia_rpg:'+raw),
                result=dict(id='wuxia_rpg:'+key,count=1),experience=1.0,cookingtime=ticks))
            unlock(recipe,'wuxia_rpg:'+raw)
    for name,lang in zip(['ko_kr','en_us'],langs):asset('lang/'+name,lang)
    (root/'catalog.tsv').write_text(''.join(k+'\t'+v+'\n' for k,v in rows.items()),encoding='utf8',newline='\n')
```

## tools/verify_alchemy.py

```py
from pathlib import Path
import re,sys

def check(root):
    a,b=[(root/(player+'.log')).read_text('utf8',errors='replace') for player in ('Swordsman','Witness')]
    rows=re.findall(r'LIVE_COOK (\d+) (\w+) (\d+)',a)
    assert len(rows)==10,rows
    for i,key,t in rows:
        assert int(t)==1200+int(i)%5*300,(i,t)
    print('OVENS_OK',rows)
    for log in (a,b):
        assert 'FILM_DONE' in log
        for i in range(300,303):
            samples=[(int(m)*60+int(s),int(t)) for m,s,t in re.findall(rf'LIVE_TIP {i} 정련 남음 (\d+):(\d+) \((\d+)틱\)',log)]
            assert samples and all((t+19)//20==sec for sec,t in samples),(i,samples[:3])
            valid=[t for _,t in samples if 0<t<=(1200,2400,90)[i-300]]
            assert len(set(valid))>2 and valid[0]>valid[-1],(i,valid)
            print('TOOLTIP_OK',i,valid[0],valid[-1])
        for i,kind in enumerate(['RECOVERY','FIRE','ICE','BLOOD','BREAKTHROUGH'],310):
            assert f'DRAW_FX {i} ELIXIR_{kind}' in log,(i,kind)
            assert f'CUE {i} 9 ' in log,('drink',i)
            if log==b:
                sample=re.search(rf'RESULT {i} \w+ (\d+) (\d+) (\d+) (\d+)',log)
                assert sample and min(map(int,sample.groups()))>0,('remote',i)
        for i,kind in [(311,'SKILL_EMBER'),(312,'SKILL_SNOW'),(313,'THROW_DAGGER')]:
            assert f'DRAW_FX {i} {kind}' in log,(i,kind)
    assert re.findall(r'CUE (\d+ \d+) ',a)==re.findall(r'CUE (\d+ \d+) ',b)
    pills={int(i):list(map(float,v.split())) for i,v in re.findall(r'LIVE_PILL (\d+) true true ([\d. ]+)',a)}
    print('PILL_STATS',pills)
    assert len(pills)==5 and pills[0][0]==16 and pills[0][1]>=40 and pills[0][2]==70
    assert pills[2][3]==4 and abs(pills[3][5]-1.35)<.001 and pills[4][4]==22
    assert re.search(r'BLOOD_END false 8\.0 2\.0',a)
    for spell,choices in [(311,[13,20.8]),(312,[11.7,18.72]),(313,[12.15,20.0475])]:
        hits=re.findall(rf'ACTION {spell} \d+ .*?피해 ([\d.]+)',a)
        assert hits and min(abs(float(hits[-1])-n) for n in choices)<.06,(spell,hits)
        print('ART_OK',spell,hits)
    print('ALCHEMY_OK')
if __name__=='__main__':check(Path(sys.argv[1]))
```
