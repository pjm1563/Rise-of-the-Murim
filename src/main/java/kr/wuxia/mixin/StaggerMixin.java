package kr.wuxia.mixin;

import kr.wuxia.Staggered;
import net.minecraft.entity.mob.MobEntity;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MobEntity.class)
abstract class StaggerMixin implements Staggered {
    @Unique private int wuxia$end;
    @Override public void wuxia$stun(int ticks){
        var mob=(MobEntity)(Object)this;
        mob.getNavigation().stop();
        wuxia$end=Math.max(wuxia$end,mob.age+ticks);
    }
    @Override public boolean wuxia$stunned(){return ((MobEntity)(Object)this).age<wuxia$end;}
    @Inject(method="tickNewAi",at=@At("HEAD"),cancellable=true)
    private void wuxia$pause(CallbackInfo info){if(wuxia$stunned())info.cancel();}
}
