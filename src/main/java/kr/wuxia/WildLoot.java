package kr.wuxia;

import java.util.Set;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;

/** Append independent bonus rolls while preserving vanilla pools and data pack overrides. */
final class WildLoot {
    static final Set<String> CAVES=Set.of("simple_dungeon","abandoned_mineshaft","ancient_city",
        "stronghold_corridor","stronghold_crossing","stronghold_library");
    static final Set<String> WILD=Set.of("desert_pyramid","jungle_temple","ruined_portal","shipwreck_supply",
        "shipwreck_treasure","buried_treasure","pillager_outpost","igloo_chest");
    private static LootPool.Builder bonus(float chance){
        return LootPool.builder().conditionally(RandomChanceLootCondition.builder(chance));
    }
    static void register(){
        LootTableEvents.MODIFY.register((key,builder,source,registries)->{
            var id=key.getValue();
            if(!source.isBuiltin()||!id.getNamespace().equals("minecraft")||!id.getPath().startsWith("chests/"))return;
            String name=id.getPath().substring(7);
            boolean cave=CAVES.contains(name);
            if(!cave&&!WILD.contains(name))return;
            builder.pool(bonus(cave?.18f:.12f)
                .with(ItemEntry.builder(Gear.item("clear_mind_pill")).weight(6))
                .with(ItemEntry.builder(Gear.item("dragon_blood_pill")).weight(2))
                .with(ItemEntry.builder(Gear.item("immortal_pill")).weight(1))
                .with(ItemEntry.builder(Gear.item("immortal_elixir")).weight(1)));
            builder.pool(bonus(cave?.25f:.18f)
                .with(ItemEntry.builder(Gear.item("basic_qi_manual")).weight(4))
                .with(ItemEntry.builder(Gear.item("step_swiftness_manual")).weight(3))
                .with(ItemEntry.builder(Gear.item("martial_manual")).weight(3)));
            builder.pool(bonus(.4f).with(ItemEntry.builder(Gear.item("copper_coin"))
                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2,6)))));
        });
    }
}
