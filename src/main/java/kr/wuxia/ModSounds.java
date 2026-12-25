package kr.wuxia;

import net.minecraft.registry.*;
import net.minecraft.sound.SoundEvent;

public final class ModSounds {
    private ModSounds(){}
    public static final SoundEvent CUT=add("cut"), DASH=add("dash"), HIT=add("hit"), JADE=add("jade");
    static SoundEvent add(String name){
        var id=Wuxia.id(name);
        return Registry.register(Registries.SOUND_EVENT,id,SoundEvent.of(id));
    }
    static void init(){}
}
