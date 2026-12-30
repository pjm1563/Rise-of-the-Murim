package kr.wuxia;

import java.util.*;
import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.*;
import net.minecraft.item.*;
import net.minecraft.potion.*;
import net.minecraft.registry.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

public final class Brews {
    record Recipe(String name,boolean poison,RegistryEntry<Potion> input,Item ingredient,
                  RegistryEntry<Potion> potion,String formula,String effect){
        ItemStack bottle(Item item){return PotionContentsComponent.createStack(item,potion);}
    }
    static final Map<String,Recipe> potions=new LinkedHashMap<>();
    private static final Map<RegistryEntry<Potion>,Recipe> lookup=new HashMap<>();
    private static StatusEffectInstance dose(RegistryEntry<StatusEffect> effect,int potency,int seconds){
        return new StatusEffectInstance(effect,seconds*20,potency-1,false,false,true);
    }
    private static void add(String id,String name,boolean poison,RegistryEntry<Potion> input,Item ingredient,
                            String formula,String effect,StatusEffectInstance... effects){
        var entry=Registry.registerReference(Registries.POTION,Wuxia.id(id),new Potion("wuxia_rpg_"+id,effects));
        var value=new Recipe(name,poison,input,ingredient,entry,formula,effect);
        potions.put(id,value);lookup.put(entry,value);
    }
    static void register(){
        add("jade_viper","청사독",true,Potions.AWKWARD,Items.POISONOUS_POTATO,
            "어색한 물약 + 독감자","독 I 18초",
            dose(StatusEffects.POISON,1,18));
        add("red_viper","적련독",true,potions.get("jade_viper").potion,Gear.item("viper_venom_sac"),
            "청사독 + 독사 독낭","독 II 12초",
            dose(StatusEffects.POISON,2,12));
        add("ice_marrow","빙수산",true,potions.get("jade_viper").potion,Gear.item("frost_jade"),
            "청사독 + 한옥","독 I 14초 · 둔화 III 9초",
            dose(StatusEffects.POISON,1,14),dose(StatusEffects.SLOWNESS,3,9));
        add("mist_veil","미혼향",true,potions.get("jade_viper").potion,Items.INK_SAC,
            "청사독 + 먹물 주머니","실명 I 6초 · 나약함 I 18초",
            dose(StatusEffects.BLINDNESS,1,6),dose(StatusEffects.WEAKNESS,1,18));
        add("soft_bone","연골산",true,potions.get("jade_viper").potion,Items.COBWEB,
            "청사독 + 거미줄","둔화 IV 5초 · 채굴 피로 II 20초 · 나약함 I 12초",
            dose(StatusEffects.SLOWNESS,4,5),dose(StatusEffects.MINING_FATIGUE,2,20),dose(StatusEffects.WEAKNESS,1,12));
        add("lotus_bane","혈련부골독",true,potions.get("red_viper").potion,Gear.item("blood_lotus"),
            "적련독 + 혈련","독 II 16초 · 나약함 II 12초",
            dose(StatusEffects.POISON,2,16),dose(StatusEffects.WEAKNESS,2,12));
        add("black_fang","흑수절명독",true,potions.get("red_viper").potion,Gear.item("black_water_fang"),
            "적련독 + 흑수사 독아","시듦 II 7초 · 둔화 II 9초",
            dose(StatusEffects.WITHER,2,7),dose(StatusEffects.SLOWNESS,2,9));
        add("soul_rot","혈마산",true,potions.get("lotus_bane").potion,Gear.item("demonic_blood_crystal"),
            "혈련부골독 + 마교 혈정","시듦 I 15초 · 나약함 II 15초 · 허기 II 20초",
            dose(StatusEffects.WITHER,1,15),dose(StatusEffects.WEAKNESS,2,15),dose(StatusEffects.HUNGER,2,20));
        add("plum_dew","매화옥로",false,Potions.AWKWARD,Gear.item("plum_essence"),
            "어색한 물약 + 매화 꽃잎 정수","신속 II 45초 · 점프 강화 I 45초",
            dose(StatusEffects.SPEED,2,45),dose(StatusEffects.JUMP_BOOST,1,45));
        add("lingzhi","영지회복탕",false,Potions.AWKWARD,Gear.item("thousand_year_lingzhi"),
            "어색한 물약 + 천년영지","재생 I 30초 · 흡수 I 60초",
            dose(StatusEffects.REGENERATION,1,30),dose(StatusEffects.ABSORPTION,1,60));
        add("snow_guard","설삼호체수",false,Potions.AWKWARD,Gear.item("thousand_year_snow_ginseng"),
            "어색한 물약 + 만년설삼","저항 I 45초 · 화염 저항 I 45초",
            dose(StatusEffects.RESISTANCE,1,45),dose(StatusEffects.FIRE_RESISTANCE,1,45));
        add("jade_balm","백옥보명수",false,potions.get("lingzhi").potion,Gear.item("white_jade"),
            "영지회복탕 + 백옥","재생 II 18초 · 흡수 II 75초",
            dose(StatusEffects.REGENERATION,2,18),dose(StatusEffects.ABSORPTION,2,75));
        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder->{
            for(var r:potions.values())builder.registerPotionRecipe(r.input,r.ingredient,r.potion);
        });
    }
    static List<ItemStack> kit(){
        var items=new ArrayList<ItemStack>();
        for(var r:potions.values())items.add(r.bottle(r.poison?Items.SPLASH_POTION:Items.POTION));
        return items;
    }
    static int book(ServerPlayerEntity p){
        Wuxia.msg(p,"§6무림 양조록 §7· 블레이즈 가루로 가열 · 물병 + 네더 사마귀 → 어색한 물약");
        for(var r:potions.values())Wuxia.msg(p,(r.poison?"§5":"§b")+r.name+" §7"+r.formula+" §f"+r.effect);
        Wuxia.msg(p,"§e화약 → 투척용 · 드래곤의 숨결 → 잔류형 §7· 시간은 원액 기준");
        return 1;
    }
    public static void release(ItemStack stack,ServerPlayerEntity p,net.minecraft.util.math.Vec3d at){
        var contents=stack.get(DataComponentTypes.POTION_CONTENTS);
        if(contents==null)return;
        var recipe=lookup.get(contents.potion().orElse(null));
        if(recipe==null)return;
        var fx=recipe.poison?kr.wuxia.effect.MurimEffectType.SKILL_VENOM_FANG:kr.wuxia.effect.MurimEffectType.ELIXIR_MERIDIANS;
        kr.wuxia.effect.MurimEffectManager.spawn(fx,p.getWorld(),at,p.getYaw(),0,1.6);
        Wuxia.get(p).sound.play(p,at,recipe.poison?ModSounds.VENOM:ModSounds.HEAL,1);
    }
    public static void tooltip(ItemStack stack,List<Text> lines){
        var contents=stack.get(DataComponentTypes.POTION_CONTENTS);
        if(contents==null)return;
        var r=lookup.get(contents.potion().orElse(null));
        if(r==null)return;
        lines.add(Text.literal("§6양조 §7· "+r.formula));
        if(r.poison&&stack.isOf(Items.POTION))lines.add(Text.literal("§c복용 주의 §7· 화약으로 투척용 변환"));
    }
}
