package kr.wuxia.mixin;
import kr.wuxia.Gear;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;

@Mixin(PlayerEntity.class)
abstract class MeleeMixin {
    @Inject(method="attack",at=@At("HEAD"))
    private void start(net.minecraft.entity.Entity target,org.spongepowered.asm.mixin.injection.callback.CallbackInfo ci){
        Gear.beginMelee(this,target);
    }
    @ModifyArg(method="attack",at=@At(value="INVOKE",target="Lnet/minecraft/entity/Entity;damage(Lnet/minecraft/entity/damage/DamageSource;F)Z"),index=1)
    private float wuxiaDamage(float damage){
        return Gear.melee(this,damage);
    }
}
