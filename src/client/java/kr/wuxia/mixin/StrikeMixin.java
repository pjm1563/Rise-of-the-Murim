package kr.wuxia.mixin;

import kr.wuxia.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.HitResult;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
abstract class StrikeMixin {
    @Inject(method="doAttack",at=@At("HEAD"),cancellable=true)
    private void wuxia$airStrike(CallbackInfoReturnable<Boolean> ci){
        var c=(MinecraftClient)(Object)this;var p=c.player;
        if(p==null||p.isSpectator()||p.isUsingItem()||Grip.of(p.getMainHandStack())==null||c.crosshairTarget==null)return;
        boolean air=c.crosshairTarget.getType()==HitResult.Type.MISS;
        if((air||c.targetedEntity instanceof net.minecraft.entity.mob.HostileEntity)&&ClientPlayNetworking.canSend(Wire.Input.ID)){
            ClientPlayNetworking.send(new Wire.Input(205));ci.setReturnValue(true);
        }
    }
}
