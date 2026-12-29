package kr.wuxia.client;

import java.util.Locale;
import kr.wuxia.Elixir;
import kr.wuxia.Gear;
import kr.wuxia.mixin.FurnaceProgress;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.AbstractFurnaceScreenHandler;
import net.minecraft.text.Text;

final class RefiningTooltip {
    static void register(){
        ItemTooltipCallback.EVENT.register((stack,context,type,lines)->{
            var pill=Elixir.input(stack);
            if(pill==null)return;
            var player=MinecraftClient.getInstance().player;
            if(player==null||!(player.currentScreenHandler instanceof AbstractFurnaceScreenHandler handler)||
                    handler.getSlot(0).getStack()!=stack)return;
            var state=((FurnaceProgress)handler).wuxia$progress();
            int total=state.get(3)>0?state.get(3):pill.ticks;
            int left=Math.clamp(total-state.get(2),0,total);
            int seconds=(left+19)/20;
            var output=handler.getSlot(2).getStack();
            var result=Gear.item(pill.key).getDefaultStack();
            boolean blocked=!output.isEmpty()&&(!ItemStack.areItemsAndComponentsEqual(output,result)||output.getCount()>=output.getMaxCount());
            String delay=blocked?" §c· 결과 칸 비우기":state.get(0)<=0?" §e· 연료 필요":"";
            lines.add(Text.literal(String.format(Locale.ROOT,"§b정련 남음 %d:%02d §7(%d틱)%s",seconds/60,seconds%60,left,delay)));
        });
    }
}
