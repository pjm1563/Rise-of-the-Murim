package kr.wuxia;

import java.util.*;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.*;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

public enum Grip {
    SWORD(250,3.1,63),SABER(300,3.35,78),DUAL(175,2.85,62),FIST(350,2.15,42),
    SPEAR(285,3.85,19),DAGGER(150,2.4,40),TALISMAN(75,2.4,30),STAR(100,2.5,52),
    FAN(125,3.1,85),WHIP(275,4.5,80);
    public final String key;
    public final int durability;
    public final double reach,arc,cosArc;
    public final TagKey<Item> tag;
    public static final Grip[] ALL=values();
    Grip(int points,double range,int angle){
        ToolMaterial base=ToolMaterials.IRON;
        durability=Math.round(base.getDurability()*(points/250f));
        reach=range;arc=angle;cosArc=Math.cos(Math.toRadians(arc));key=name().toLowerCase(Locale.ROOT);
        tag=TagKey.of(RegistryKeys.ITEM,Wuxia.id("combat/"+key));
    }
    static Grip classify(String id,int school){
        return switch(id){
            case "war_fan"->FAN;
            case "chain_whip"->WHIP;
            case "twin_swords"->DUAL;
            case "dagger","venom_dagger"->DAGGER;
            default->switch(school){
                case 1->SWORD;
                case 2->SABER;
                case 3->id.endsWith("_knuckle")||id.equals("vajra_gauntlet")?FIST:SPEAR;
                case 4->STAR;
                default->TALISMAN;
            };
        };
    }
    public static Grip of(ItemStack stack){
        if(stack.getItem() instanceof Gear g&&g.spec!=null){
            var kind=classify(g.key,g.spec.type());
            return stack.isIn(kind.tag)||stack.contains(DataComponentTypes.MAX_DAMAGE)?kind:null;
        }
        return null;
    }
    public boolean paired(){return this==DUAL||this==FIST;}
    static boolean empty(ItemStack stack){return of(stack)==STAR&&stack.getDamage()>=stack.getMaxDamage();}
    static void spend(ServerPlayerEntity p,int amount,boolean cast){
        var stack=p.getMainHandStack();var kind=of(stack);
        if(p.isCreative()||kind==null||amount<=0)return;
        if(kind==STAR){
            if(cast)stack.set(DataComponentTypes.DAMAGE,Math.min(stack.getMaxDamage(),stack.getDamage()+1));
        }else if(cast||kind!=TALISMAN)stack.damage(amount,p,EquipmentSlot.MAINHAND);
    }
    static void tooltip(ItemStack stack,List<Text> out){
        var kind=of(stack);if(kind==null)return;
        out.add(Text.literal((kind.durability<250?"§b경량":"§6고강도")+" §7· "+(kind==STAR?"투척 잔탄 ":"내구도 ")+
            Math.max(0,stack.getMaxDamage()-stack.getDamage())+" / "+stack.getMaxDamage()));
        String rule=switch(kind){
            case STAR->"소진 후 웅크리고 우클릭 · 철괴 1개로 재장전";
            case TALISMAN->"술법을 펼칠 때만 소모";
            case DUAL->"쌍격 한 번에 내구도 1 소모";
            case FAN->"강공격 방어 시 2 소모 · 패링은 소모 없음";
            case DAGGER->"배후 공격 피해 증가";
            default->"";
        };
        if(!rule.isEmpty())out.add(Text.literal("§a"+rule));
    }
    public static String meal(ItemStack stack){
        if(!(stack.getItem() instanceof Gear g)||!g.kind.equals("pill")||g.key.startsWith("unrefined_"))return "";
        return switch(g.key){
            case "rice_wine","immortal_elixir","enlightenment_tea"->"drink";
            case "dumpling","jerky","immortal_peach"->"food";
            default->"pill";
        };
    }
}
