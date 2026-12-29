package kr.wuxia;

import java.util.EnumMap;
import net.minecraft.block.*;
import net.minecraft.registry.*;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.math.*;
import net.minecraft.util.shape.*;
import net.minecraft.world.*;
import net.minecraft.world.gen.feature.*;
import net.minecraft.world.gen.feature.util.FeatureContext;
import static kr.wuxia.Wuxia.id;

final class RegionalFlora extends Feature<DefaultFeatureConfig> {
    static final EnumMap<Region,Block> HERBS=new EnumMap<>(Region.class);
    private static final class Herb extends Block {
        private static final VoxelShape SHAPE=createCuboidShape(2,0,2,14,13,14);
        Herb(){super(Settings.create().noCollision().nonOpaque().breakInstantly().sounds(BlockSoundGroup.GRASS));}
        @Override protected VoxelShape getOutlineShape(BlockState state,BlockView world,BlockPos pos,ShapeContext context){
            return SHAPE;
        }
        @Override protected BlockState getStateForNeighborUpdate(BlockState state,Direction side,BlockState neighbor,WorldAccess world,BlockPos pos,BlockPos other){
            return side==Direction.DOWN&&!neighbor.isSideSolidFullSquare(world,other,Direction.UP)?Blocks.AIR.getDefaultState():state;
        }
    }
    private RegionalFlora(){super(DefaultFeatureConfig.CODEC);}
    static void register(){
        for(var r:Region.ALL)HERBS.put(r,Registry.register(Registries.BLOCK,id("wild_"+r.herb),new Herb()));
        Registry.register(Registries.FEATURE,id("regional_flora"),new RegionalFlora());
    }
    private static boolean ground(BlockState s){
        return s.isOf(Blocks.GRASS_BLOCK)||s.isOf(Blocks.DIRT)||s.isOf(Blocks.STONE)||s.isOf(Blocks.SNOW_BLOCK)
            ||s.isOf(Blocks.RED_TERRACOTTA)||s.isOf(Blocks.COARSE_DIRT)||s.isOf(Blocks.GRAVEL);
    }
    @Override public boolean generate(FeatureContext<DefaultFeatureConfig> ctx){
        var w=ctx.getWorld();
        var origin=ctx.getOrigin();
        var rng=ctx.getRandom();
        int startX=origin.getX()&~15,startZ=origin.getZ()&~15;
        var terrain=w.getChunk(startX>>4,startZ>>4,net.minecraft.world.chunk.ChunkStatus.EMPTY,true);
        if(terrain==null)return false;
        boolean changed=false;
        var top=new BlockPos.Mutable();var soil=new BlockPos.Mutable();
        for(int x=0;x<16;x++)for(int z=0;z<16;z++){
            int surface=terrain.sampleHeightmap(Heightmap.Type.WORLD_SURFACE_WG,x,z)+1;
            if(surface<63)continue;
            top.set(startX+x,surface,startZ+z);soil.set(startX+x,surface-1,startZ+z);
            var floor=terrain.getBlockState(soil);
            if(!ground(floor)||!terrain.getBlockState(top).isAir())continue;
            var biome=w.getBiome(top);
            Region region=null;
            for(var r:Region.ALL)if(biome.matchesKey(r.key)){region=r;break;}
            if(region==null)continue;
            boolean north=region==Region.NORTH,demon=region==Region.DEMON;
            if(north||demon){
                var tile=north?Blocks.SNOW_BLOCK:rng.nextInt(6)==0?Blocks.COARSE_DIRT:Blocks.RED_TERRACOTTA;
                if(!floor.isOf(tile))setBlockState(w,soil,tile.getDefaultState());
                changed=true;
                if(rng.nextInt(north?175:120)==0){
                    int height=3+rng.nextInt(6);
                    for(int y=0;y<height&&w.isAir(top.up(y));y++){
                        var material=north?(y==height-1?Blocks.SNOW_BLOCK:Blocks.PACKED_ICE):y%3==0?Blocks.BLACKSTONE:Blocks.BASALT;
                        setBlockState(w,top.up(y),material.getDefaultState());
                    }
                    continue;
                }
            }
            if(rng.nextInt(380)==0){
                setBlockState(w,top,HERBS.get(region).getDefaultState());
                changed=true;
            }
        }
        return changed;
    }
}
