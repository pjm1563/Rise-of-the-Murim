package kr.wuxia;

import java.util.Set;
import java.io.*;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.loot.function.SetComponentsLootFunction;
import java.nio.file.Files;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;

final class WildLoot {
    static final Set<String> CAVES=Set.of("simple_dungeon","abandoned_mineshaft","ancient_city",
        "stronghold_corridor","stronghold_crossing","stronghold_library");
    static final Set<String> WILD=Set.of("desert_pyramid","jungle_temple","ruined_portal","shipwreck_supply",
        "shipwreck_treasure","buried_treasure","pillager_outpost","igloo_chest");
    private static LootPool.Builder bonus(float chance){
        return LootPool.builder().conditionally(RandomChanceLootCondition.builder(chance));
    }
    static final String[] PAGES={"martial_manual","basic_qi_manual","step_swiftness_manual","snow_arc_manual",
        "ember_wheel_manual","lion_roar_manual","jade_rain_manual","spring_breath_manual","iron_skin_manual","whirlwind_manual"};
    private static final String[] KEYS={"common","rare","epic","legendary","mythic"};
    private static final int[] WEIGHTS={2000000,200000,20000,2000,200};
    static int total;
    private static void load(){
        var file=FabricLoader.getInstance().getConfigDir().resolve("murim-manuals.properties");
        var props=new Properties();
        try{
            if(Files.exists(file))try(var input=Files.newInputStream(file)){props.load(input);}
            var weights=WEIGHTS.clone();
            int sum=0;
            for(int i=0;i<weights.length;i++){
                String def=Double.toString(weights[i]/1000000d);
                props.putIfAbsent(KEYS[i],def);
                double percent=Double.parseDouble(props.getProperty(KEYS[i]));
                if(!Double.isFinite(percent)||percent<0||percent>100)throw new IllegalArgumentException(KEYS[i]);
                weights[i]=(int)Math.round(percent*1000000);
                sum+=weights[i];
            }
            if(sum>100000000)throw new IllegalArgumentException("total > 100%");
            if(!Files.exists(file))try(var out=Files.newOutputStream(file)){props.store(out,"Percent per chest or Murim enemy. Total <= 100.");}
            System.arraycopy(weights,0,WEIGHTS,0,weights.length);
        }catch(IOException|IllegalArgumentException ex){
            System.err.println("Murim manual rates: using defaults. "+ex);
        }
        total=java.util.Arrays.stream(WEIGHTS).sum();
    }
    private static LootPool.Builder manuals(java.util.List<String> pages){
        var pool=bonus(total/100000000f);
        for(int g=0;g<5;g++)if(WEIGHTS[g]>0)for(String key:pages)
            pool.with(ItemEntry.builder(Gear.item(key)).weight(WEIGHTS[g])
                .apply(SetComponentsLootFunction.builder(Manual.DATA,new Manual(Manual.number(key),g))));
        return pool;
    }
    static void register(){
        load();
        LootTableEvents.MODIFY.register((key,builder,source,registries)->{
            var id=key.getValue();
            if(!source.isBuiltin())return;
            if(id.getNamespace().equals("wuxia_rpg")){
                var region=Region.chest(id.getPath());
                if(region!=null){
                    if(total>0)builder.pool(manuals(region.books));
                    return;
                }
            }
            if(id.getNamespace().equals("wuxia_rpg")&&id.getPath().startsWith("entities/")){
                if(total>0)builder.pool(manuals(java.util.List.of(PAGES)));
                return;
            }
            if(!id.getNamespace().equals("minecraft")||!id.getPath().startsWith("chests/"))return;
            String name=id.getPath().substring(7);
            boolean cave=CAVES.contains(name);
            if(!cave&&!WILD.contains(name))return;
            builder.pool(bonus(cave?.18f:.12f)
                .with(ItemEntry.builder(Gear.item("clear_mind_pill")).weight(6))
                .with(ItemEntry.builder(Gear.item("dragon_blood_pill")).weight(2))
                .with(ItemEntry.builder(Gear.item("immortal_pill")).weight(1))
                .with(ItemEntry.builder(Gear.item("immortal_elixir")).weight(1)));
            if(total>0)builder.pool(manuals(java.util.List.of(PAGES)));
            builder.pool(bonus(.4f).with(ItemEntry.builder(Gear.item("copper_coin"))
                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2,6)))));
        });
    }
}
