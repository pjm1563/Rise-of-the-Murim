package kr.wuxia;

import net.minecraft.entity.LivingEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Hand;

final class LoadTrial {
    private int stage,age,wait;
    private static void run(ServerPlayerEntity p,String command){
        p.getServer().getCommandManager().executeWithPrefix(p.getCommandSource().withLevel(2),"murim benchmark "+command);
    }
    boolean step(Field f,ServerPlayerEntity p,LivingEntity dummy){
        if(stage==4)return true;
        if(age++==0){
            if(stage==0){
                f.slate(-1,"benchmark");
                p.setStackInHand(Hand.MAIN_HAND,Gear.item("plum_blossom_sword").getDefaultStack());
            }
            run(p,"full "+(stage==3?1:stage+1));
            if(!Benchmark.running())throw new IllegalStateException("benchmark unavailable");
        }
        if(stage==3&&age==7)run(p,"clean");
        if(Benchmark.running())return false;
        if(stage==3&&age<7)throw new IllegalStateException("benchmark aborted");
        if(++wait<45)return false;
        if(!dummy.isAlive()||!p.getServerWorld().getEntitiesByClass(Actors.Friend.class,
            p.getBoundingBox().expand(12),e->e.getType()==Actors.TARGET).isEmpty())throw new IllegalStateException("cleanup");
        age=wait=0;
        if(++stage==4)System.out.println("BENCH_OK");
        return false;
    }
}
