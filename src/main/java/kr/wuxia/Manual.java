package kr.wuxia;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import kr.wuxia.effect.MurimEffectManager;
import kr.wuxia.effect.MurimEffectType;
import net.minecraft.component.ComponentType;
import net.minecraft.item.ItemStack;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import static kr.wuxia.Wuxia.*;

public record Manual(int art,int grade) {
    public static final int COUNT=42;
    public static final String[] NAMES={"§f일반","§b희귀","§d에픽","§6전설","§c신화"};
    private static final int[] BONUS={0,10,25,45,75};
    private static final Codec<Manual> CODEC=RecordCodecBuilder.create(i->i.group(
        Codec.intRange(0,COUNT-1).fieldOf("art").forGetter(Manual::art),
        Codec.intRange(0,4).fieldOf("grade").forGetter(Manual::grade)).apply(i,Manual::new));
    public static final ComponentType<Manual> DATA=ComponentType.<Manual>builder().codec(CODEC)
        .packetCodec(PacketCodec.tuple(PacketCodecs.VAR_INT,Manual::art,PacketCodecs.VAR_INT,Manual::grade,Manual::new)).build();

    public Manual {
        if(art<0||art>=COUNT||grade<0||grade>=5)throw new IllegalArgumentException("manual");
    }
    static void register(){
        Registry.register(Registries.DATA_COMPONENT_TYPE,id("manual"),DATA);
    }
    static int number(String key){
        return switch(key){
            case "plum_sword_art_manual"->1;
            case "black_moon_slash_manual"->2;
            case "vajra_fist_manual"->3;
            case "heaven_mountain_dart_manual"->4;
            case "tread_snow_no_trace_manual"->5;
            case "sword_flight_manual"->6;
            case "blood_flame_palm_manual"->7;
            case "tao_manual"->34;
            case "martial_manual"->0;
            default->Arts.bookId(key);
        };
    }
    static ItemStack stack(String key,int grade){
        var stack=Gear.item(key).getDefaultStack();
        stack.set(DATA,new Manual(number(key),grade));
        return stack;
    }
    public static int bonus(int grade){return BONUS[grade];}
    static int foundation(Profile d){return d.grade(Arts.foundation(d.school));}
    static float power(Profile d,int art,float amount){
        return amount*(100+bonus(d.grade(art))+2*d.grade(d.passive()))/100f;
    }
    static void aura(ServerPlayerEntity p,int grade){
        if(grade==0)return;
        MurimEffectType fx=switch(grade){
            case 1->MurimEffectType.SKILL_NORTH;
            case 2->MurimEffectType.SKILL_MANUAL;
            case 3->MurimEffectType.SKILL_IRON;
            default->MurimEffectType.ELIXIR_BREAKTHROUGH;
        };
        MurimEffectManager.spawn(fx,p.getWorld(),p.getPos(),p.getYaw(),0,1.3+.38*grade);
    }
    static boolean learn(ServerPlayerEntity p,Gear book,ItemStack stack){
        var d=get(p).data;
        int expected=number(book.key);
        var m=stack.getOrDefault(DATA,new Manual(expected,0));
        if(m.art!=expected||!stack.isOf(book)||stack.isEmpty()||d.school==0)return false;
        int n=expected==0?Arts.foundation(d.school):expected;
        if(Arts.sect(n)!=0&&Arts.sect(n)!=d.sect){msg(p,"§e"+SECTS[Arts.sect(n)]+" 전용 비급입니다.");return false;}
        if((n<=4&&n!=d.school)||(n==34&&d.school!=5)||(n>=10&&n!=34&&!Arts.matches(n,d.school))){
            msg(p,"§c다른 계열의 비급입니다.");return false;
        }
        boolean known=(d.books&(1L<<n))!=0;
        if(known&&m.grade<=d.grade(n)){
            if(p.isCreative()){msg(p,"§e이미 같은 등급 이상으로 익혔습니다.");return false;}
            d.gain(4);msg(p,"§b중복 비급 · 숙련 +4");
        }else{
            d.books|=1L<<n;
            d.grades[n]=(byte)m.grade;
            d.markDirty();
            Wire.send(p,new Wire.Ranks(d.grades.clone()));
            msg(p,NAMES[m.grade]+" §f"+(known?"승급":"습득")+(Arts.get(n)!=null?" · K에서 장착":""));
            aura(p,m.grade);
        }
        return true;
    }
}
