package kr.wuxia.mixin;

import kr.wuxia.client.MotionTrack;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import org.spongepowered.asm.mixin.*;

@Mixin(AbstractClientPlayerEntity.class)
abstract class MotionPlayerMixin implements MotionTrack.Owner {
    @Unique private final MotionTrack wuxia$motion=new MotionTrack();
    @Override public MotionTrack wuxia$track(){return wuxia$motion;}
}
