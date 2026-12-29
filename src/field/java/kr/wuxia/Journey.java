package kr.wuxia;

import java.util.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.GameMode;
import net.minecraft.world.GameRules;

final class Journey {
    static final String mode=System.getProperty("murim.journey","");
    static final BlockPos[] stops={
        new BlockPos(-623,78,107),new BlockPos(-4239,98,-3056),new BlockPos(-240,121,-2270),
        new BlockPos(-865,68,-872),new BlockPos(-673,69,-181)
    };
    int index,quiet;
    long start,requested,landed,call;
    final List<Long> ticks=new ArrayList<>();
    boolean tick(ServerPlayerEntity p,int time){
        var w=p.getServerWorld();
        if(time==0){
            p.changeGameMode(GameMode.CREATIVE);
            w.getGameRules().get(GameRules.DO_MOB_SPAWNING).set(false,w.getServer());
        }
        if(time<100)return false;
        if(index==stops.length)return true;
        var pos=stops[index];
        int x=pos.getX()>>4,z=pos.getZ()>>4;
        if(requested==0){
            if(w.getChunkManager().isChunkLoaded(x,z))throw new IllegalStateException("warm chunk "+pos);
            var spot=new Profile.Spot("minecraft:overworld",pos.asLong());
            Wuxia.get(p).nextTravel=0;
            requested=System.nanoTime();
            if(mode.equals("sync"))Social.arrive(p,w,pos);
            else Social.move(p,spot);
            call=System.nanoTime()-requested;
        }
        long now=System.nanoTime();
        ticks.add(now-start);
        if(now-requested>90_000_000_000L)throw new IllegalStateException("timeout "+pos+" "+p.getBlockPos());
        if(!pos.isWithinDistance(p.getBlockPos(),4))return false;
        if(landed==0)landed=now;
        for(int dx=-2;dx<=2;dx++)for(int dz=-2;dz<=2;dz++)
            if(!w.getChunkManager().isChunkLoaded(x+dx,z+dz))return false;
        if(++quiet<65)return false;
        if(!w.getBlockState(pos.down()).isOf(Relics.altar))throw new IllegalStateException("wrong destination "+pos);
        Collections.sort(ticks);
        System.out.printf(Locale.ROOT,"JOURNEY %s %d %d %.3f %.3f %.3f %.3f %.3f %d%n",
            mode,index,ticks.size(),call/1e6,(landed-requested)/1e6,(now-requested)/1e6,
            ticks.get((int)Math.ceil(.95*ticks.size())-1)/1e6,ticks.getLast()/1e6,ticks.stream().filter(t->t>50_000_000L).count());
        ticks.clear();requested=landed=0;quiet=0;index++;return false;
    }
}
