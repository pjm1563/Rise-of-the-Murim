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
    @com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation(method="attack",at=@At(value="INVOKE",target="Lnet/minecraft/entity/Entity;damage(Lnet/minecraft/entity/damage/DamageSource;F)Z"))
    private boolean wuxiaDamage(net.minecraft.entity.Entity target,net.minecraft.entity.damage.DamageSource source,float damage,
                                com.llamalad7.mixinextras.injector.wrapoperation.Operation<Boolean> next){
        return next.call(target,source,Gear.melee(this,damage));
    }
}
