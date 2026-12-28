package kr.wuxia.mixin;

import net.minecraft.screen.AbstractFurnaceScreenHandler;
import net.minecraft.screen.PropertyDelegate;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AbstractFurnaceScreenHandler.class)
public interface FurnaceProgress {
    @Accessor("propertyDelegate")
    PropertyDelegate wuxia$progress();
}
