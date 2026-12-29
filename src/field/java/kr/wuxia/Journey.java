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
    static final boolean remote=Boolean.getBoolean("murim.remote")&&!mode.isEmpty();
    final java.util.Set<Long> loaded=new java.util.HashSet<>();
    private final java.util.List<Long> trail=new java.util.ArrayList<>();
    private double origin;
    private long departed;
    void crossing(Field field,ServerPlayerEntity p,int time){
        var world=p.getServerWorld();
        if(time==0){
            p.changeGameMode(GameMode.CREATIVE);
            world.getGameRules().get(GameRules.DO_MOB_SPAWNING).set(false,world.getServer());
            world.setTimeOfDay(2300);
            world.setWeather(60000,0,false,false);
            p.teleport(world,.5,world.getTopY(net.minecraft.world.Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,0,0)+1,.5,0,13);
            p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,Gear.item("heaven_sword").getDefaultStack());
        }
        if(time==90){field.slate(720,"run");origin=p.getZ();departed=System.nanoTime();loaded.clear();}
        if(time==220){
            System.out.println("GROUND "+mode+" "+(p.getZ()-origin));
            p.teleport(world,.5,Math.max(96,p.getY()+8),p.getZ(),0,38);
            p.getAbilities().flying=true;p.getAbilities().setFlySpeed(.025f);p.sendAbilitiesUpdate();
            field.slate(721,"flight");
        }
        if(time>=90&&time<600)trail.add(System.nanoTime()-start);
        if(time==600){
            field.slate(-1,"loading");
            java.util.Collections.sort(trail);
            System.out.printf(Locale.ROOT,"WILD %s %.2f %d %.3f %.3f %.3f %.3f %d%n",
                mode,p.getZ()-origin,loaded.size(),(System.nanoTime()-departed)/1e6,trail.get(484)/1e6,trail.get(504)/1e6,
                trail.getLast()/1e6,trail.stream().filter(x->x>50_000_000L).count());
            if(loaded.size()<25||p.getZ()-origin<105)throw new IllegalStateException("short route");
        }
    }
    int index,quiet;
    long start,requested,landed,call,opened;
    int select;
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
        var spot=new Profile.Spot("minecraft:overworld",pos.asLong());
        if(opened==0){
            if(w.getChunkManager().isChunkLoaded(x,z))throw new IllegalStateException("warm chunk "+pos);
            Wuxia.get(p).nextTravel=0;
            Wuxia.get(p).data.remember("집 기본",spot);
            opened=System.nanoTime();
            select=time+40;
            Social.execute(p,"homes","");
        }
        if(time<select){ticks.add(System.nanoTime()-start);return false;}
        if(requested==0){
            requested=System.nanoTime();
            if(mode.equals("sync"))Social.arrive(p,w,pos);
            else Social.execute(p,"home","");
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
        System.out.printf(Locale.ROOT,"MENU %s %d %.3f %.3f%n",mode,index,(requested-opened)/1e6,(landed-opened)/1e6);
        if(mode.equals("after")&&(call>250_000_000L||ticks.getLast()>750_000_000L))
            throw new IllegalStateException("travel stalled at "+pos);
        ticks.clear();opened=requested=landed=0;quiet=0;index++;return false;
    }
}
