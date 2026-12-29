package kr.wuxia;

import java.util.*;
import kr.wuxia.effect.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameMode;

final class BurstTrial {
    static long started;
    private final long[] ticks=new long[100];
    private int peak;
    boolean step(Field f,int time,ServerPlayerEntity p){
        var w=p.getServerWorld();
        if(time==0){
            f.slate(-1,"effects");
            p.changeGameMode(GameMode.CREATIVE);
            var s=Wuxia.get(p);s.nextTravel=0;
            var destination=p.getBlockPos().add(3200,0,0);
            Travel.request(p,w,destination);
            Travel.request(p,w,destination);
            if(!Travel.pending(p.getUuid())||s.nextTravel!=0)throw new IllegalStateException("duplicate request cooldown");
            p.changeGameMode(GameMode.SPECTATOR);
        }
        if(time==2){
            if(Travel.pending(p.getUuid()))throw new IllegalStateException("spectator travel");
            System.out.println("TRAVEL_CANCEL_OK");
        }
        if(time<20)return false;
        int group=(time-20)/120,step=(time-20)%120;
        if(group>=4)return true;
        boolean plain=group==0||group==3;
        if(step==0)peak=0;
        var center=p.getPos().add(0,0,-2);
        for(int i=0;i<20;i++){
            double angle=(i+step*.16)*Math.PI/10;
            Vec3d pos=center.add(Math.sin(angle)*2,(i%5)*.3,Math.cos(angle)*2);
            var mark=new EffectBatch.Mark(i%5==0?MurimEffectType.SLASH_SPARK:MurimEffectType.TRAIL_DAGGER,pos,i*18,8,.52f,0);
            if(plain)w.spawnEntity(mark.entity(w));
            else MurimEffectManager.spawn(mark.type(),w,pos,mark.yaw(),mark.pitch(),mark.scale());
        }
        if(step>=20){
            ticks[step-20]=System.nanoTime()-started;
            if(step%10==0)peak=Math.max(peak,w.getEntitiesByClass(MurimEffectEntity.class,
                p.getBoundingBox().expand(9),e->e.kind()==MurimEffectType.TRAIL_DAGGER||e.kind()==MurimEffectType.SLASH_SPARK).size());
        }
        if(step==119){
            Arrays.sort(ticks);
            System.out.printf(Locale.ROOT,"BURST %d %s peak=%d p50=%.3f p95=%.3f max=%.3f over50=%d%n",
                group,plain?"entities":"batch",peak,ticks[49]/1e6,ticks[94]/1e6,ticks[99]/1e6,Arrays.stream(ticks).filter(n->n>50_000_000L).count());
            if(plain?peak<20:peak!=0)throw new IllegalStateException("effect load "+peak);
        }
        return false;
    }
}
