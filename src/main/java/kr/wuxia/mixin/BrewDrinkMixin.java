package kr.wuxia.mixin;

import kr.wuxia.Brews;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.PotionItem;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PotionItem.class)
abstract class BrewDrinkMixin {
    @Inject(method="finishUsing",at=@At("HEAD"))
    private void wuxia$drink(ItemStack item,World world,LivingEntity entity,CallbackInfoReturnable<ItemStack> ci){
        if(entity instanceof ServerPlayerEntity p)Brews.release(item,p,p.getPos());
    }
}
