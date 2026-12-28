package kr.wuxia.mixin;

import kr.wuxia.client.Film;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
abstract class OverlayProbeMixin {
    @Inject(method="setOverlayMessage",at=@At("HEAD"))
    private void measured(Text text,boolean tinted,CallbackInfo ci){
        Film.report(text.getString());
    }
}
