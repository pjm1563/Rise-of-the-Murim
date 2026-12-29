package kr.wuxia;

import java.util.*;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.*;
import net.minecraft.registry.*;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import static kr.wuxia.Wuxia.id;

final class RegionalOdds {
    private final Region r;
    private final LootTable table;
    private final LootContextParameterSet params;
    private final SplittableRandom draws;
    private final int[] grades=new int[5],books=new int[4];
    private int secondary,seals,gold,count;
    RegionalOdds(ServerWorld w,Region region,BlockPos pos){
        r=region;
        draws=new SplittableRandom(20790401L+r.ordinal());
        table=w.getServer().getReloadableRegistries().getLootTable(RegistryKey.of(RegistryKeys.LOOT_TABLE,id("chests/"+r.village)));
        params=new LootContextParameterSet.Builder(w).add(LootContextParameters.ORIGIN,pos.toCenterPos()).build(LootContextTypes.CHEST);
    }
    void sample(){
        for(int i=0;i<2500;i++){
            int herbs=0,silver=0,manuals=0;
            for(var stack:table.generateLoot(params,draws.nextLong())){
                var item=Registries.ITEM.getId(stack.getItem());
                String key=item.getNamespace().equals("wuxia_rpg")?item.getPath():item.toString();
                if(key.equals(r.herb))herbs+=stack.getCount();
                else if(key.equals("silver_tael"))silver+=stack.getCount();
                else if(key.equals("gold_tael"))gold++;
                else if(key.equals(r.secondary))secondary++;
                else if(key.equals(r.talisman))seals++;
                else{
                    var data=stack.get(Manual.DATA);
                    int slot=r.books.indexOf(key);
                    if(slot<0||data==null||data.art()!=Manual.number(key)||++manuals!=1)throw new IllegalStateException("foreign manual "+key);
                    grades[data.grade()]++;books[slot]++;
                }
            }
            if(herbs<1||herbs>3||silver<1||silver>4)throw new IllegalStateException("mandatory drops "+r);
            count++;
        }
    }
    void report(){
        System.out.println("ODDS "+r+" "+count+" "+secondary+" "+seals+" "+gold+" "+Arrays.toString(grades)+" "+Arrays.toString(books));
    }
}
