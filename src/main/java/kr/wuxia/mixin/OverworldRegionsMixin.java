package kr.wuxia.mixin;

import com.mojang.datafixers.util.Pair;
import java.util.ArrayList;
import kr.wuxia.Region;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.biome.source.MultiNoiseBiomeSourceParameterList;
import net.minecraft.world.biome.source.util.MultiNoiseUtil.*;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MultiNoiseBiomeSourceParameterList.class)
abstract class OverworldRegionsMixin {
    @Shadow @Final @Mutable private Entries<RegistryEntry<Biome>> entries;

    @Inject(method="<init>",at=@At("RETURN"))
    private void murim$splitInland(MultiNoiseBiomeSourceParameterList.Preset preset,RegistryEntryLookup<Biome> lookup,CallbackInfo ci){
        if(preset!=MultiNoiseBiomeSourceParameterList.Preset.OVERWORLD||!lookup.getOrThrow(BiomeKeys.PLAINS).hasKeyAndValue())return;
        var result=new ArrayList<Pair<NoiseHypercube,RegistryEntry<Biome>>>();
        for(var pair:entries.getEntries()){
            var region=Region.host(pair.getSecond());
            if(region==null){result.add(pair);continue;}
            var area=pair.getFirst();
            var c=area.continentalness();
            long low=Math.max(c.min(),region.low),high=Math.min(c.max(),region.high);
            if(low>=high){result.add(pair);continue;}
            if(c.min()<low)result.add(Pair.of(murim$slice(area,c.min(),low-1),pair.getSecond()));
            result.add(Pair.of(murim$slice(area,low,high),lookup.getOrThrow(region.key)));
            if(high<c.max())result.add(Pair.of(murim$slice(area,high+1,c.max()),pair.getSecond()));
        }
        entries=new Entries<>(result);
    }

    @Unique private static NoiseHypercube murim$slice(NoiseHypercube a,long min,long max){
        return new NoiseHypercube(a.temperature(),a.humidity(),new ParameterRange(min,max),a.erosion(),a.depth(),a.weirdness(),a.offset());
    }
}
