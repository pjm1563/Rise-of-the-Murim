package kr.wuxia;

import com.mojang.serialization.*;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;
import net.minecraft.registry.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.structure.*;
import net.minecraft.structure.pool.*;
import net.minecraft.structure.pool.alias.StructurePoolAliasLookup;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.gen.structure.*;

public final class SectStructure extends Structure {
    static final MapCodec<SectStructure> CODEC=RecordCodecBuilder.mapCodec(i->i.group(
        configCodecBuilder(i),StructurePool.REGISTRY_CODEC.fieldOf("start_pool").forGetter(s->s.pool),
        Codec.INT.fieldOf("min_y").forGetter(s->s.min),Codec.INT.fieldOf("max_y").forGetter(s->s.max),
        Codec.INT.fieldOf("slope").forGetter(s->s.slope)).apply(i,SectStructure::new));
    static final StructureType<SectStructure> TYPE=()->CODEC;
    final RegistryEntry<StructurePool> pool;
    final int min,max,slope;
    public SectStructure(Config c,RegistryEntry<StructurePool> pool,int min,int max,int slope){
        super(c);this.pool=pool;this.min=min;this.max=max;this.slope=slope;
    }
    static void register(){Registry.register(Registries.STRUCTURE_TYPE,Wuxia.id("sect_jigsaw"),TYPE);}
    @Override public StructureType<?> getType(){return TYPE;}
    private int height(Context c,int x,int z){
        return c.chunkGenerator().getHeight(x,z,Heightmap.Type.WORLD_SURFACE_WG,c.world(),c.noiseConfig());
    }
    @Override protected Optional<StructurePosition> getStructurePosition(Context c){
        int x=c.chunkPos().getCenterX(),z=c.chunkPos().getCenterZ(),y=height(c,x,z);
        if(y<min||y>max)return Optional.empty();
        var candidate=StructurePoolBasedGenerator.generate(c,pool,Optional.empty(),1,new BlockPos(x,y-1,z),false,
            Optional.empty(),32,StructurePoolAliasLookup.EMPTY,DimensionPadding.NONE,StructureLiquidSettings.IGNORE_WATERLOGGING);
        if(candidate.isEmpty())return candidate;
        var anchor=candidate.get().position();
        if(!c.biomePredicate().test(c.chunkGenerator().getBiomeSource().getBiome(anchor.getX()>>2,anchor.getY()>>2,anchor.getZ()>>2,
                c.noiseConfig().getMultiNoiseSampler())))return Optional.empty();
        for(int a=-1;a<=1;a+=2)for(int b=-1;b<=1;b+=2)
            if(Math.abs(height(c,x+a*8,z+b*8)-y)>slope)return Optional.empty();
        return candidate;
    }
}
