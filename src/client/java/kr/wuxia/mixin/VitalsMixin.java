package kr.wuxia.mixin;

import kr.wuxia.client.ScrollHud;
import net.minecraft.client.gui.hud.InGameHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
abstract class VitalsMixin {
    @Inject(method="renderHealthBar",at=@At("HEAD"),cancellable=true)
    private void wuxia$hearts(CallbackInfo ci){
        if(ScrollHud.customHealth())ci.cancel();
    }
}
