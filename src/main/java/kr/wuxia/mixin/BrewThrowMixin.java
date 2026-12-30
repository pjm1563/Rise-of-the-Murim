package kr.wuxia.mixin;

import kr.wuxia.Brews;
import net.minecraft.entity.projectile.thrown.PotionEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.hit.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PotionEntity.class)
abstract class BrewThrowMixin {
    @Inject(method="onCollision",at=@At("HEAD"))
    private void wuxia$splash(HitResult hit,CallbackInfo ci){
        var bottle=(PotionEntity)(Object)this;
        if(bottle.getOwner() instanceof ServerPlayerEntity p&&p.getWorld()==bottle.getWorld())
            Brews.release(bottle.getStack(),p,hit.getPos());
    }
}
