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
            case SKILL_FLASH,SLASH_SUNDER,SLASH_DRAGON,SLASH_SUN,SKILL_PALM,SKILL_EMBER,TALISMAN_FIRE->p.hasStatusEffect(SOLAR.effect);
            case SLASH_GLACIAL,SLASH_RIVER,SLASH_FROST,SLASH_MOON,SLASH_ICE_FIST,SKILL_GLACIER,SKILL_SNOW,TALISMAN_ICE->p.hasStatusEffect(FROST.effect);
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
        if(!p.isUsingItem())Wire.cue(p,Wire.Motion.DRINK,Item.getRawId(item));
        stack.decrementUnlessCreative(1,p);
        d.markDirty();s.dirty=true;
        FocusPoint.aura(p,fx);
        s.sound.play(p,FocusPoint.abdomen(p),switch(this){
            case SOLAR->ModSounds.FIRE;
            case BLOOD->ModSounds.BLOOD;
            case FROST->ModSounds.FROST;
            default->ModSounds.HEAL;
        },1.08f);
        p.sendMessage(Text.literal("§6[").append(item.getName()).append(" §7| §b"+fx.name()+" §7| §a"+line+
            " §7| §fHP "+Math.round(p.getHealth())+"§6]"),true);
    }
}
