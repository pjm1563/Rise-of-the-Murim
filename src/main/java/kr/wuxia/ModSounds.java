package kr.wuxia;

import kr.wuxia.effect.MurimEffectType;
import net.minecraft.registry.*;
import net.minecraft.sound.SoundEvent;

public final class ModSounds {
    private ModSounds(){}
    public static final SoundEvent CUT=add("cut");
    public static final SoundEvent DASH=add("dash");
    public static final SoundEvent HIT=add("hit");
    public static final SoundEvent JADE=add("jade");
    public static final SoundEvent STEEL=add("steel");
    public static final SoundEvent SABER=add("saber");
    public static final SoundEvent TWIN=add("twin");
    public static final SoundEvent HEAVY=add("heavy");
    public static final SoundEvent FIST=add("fist");
    public static final SoundEvent SPEAR=add("spear");
    public static final SoundEvent DART=add("dart");
    public static final SoundEvent FAN=add("fan");
    public static final SoundEvent WHIP=add("whip");
    public static final SoundEvent GUARD=add("guard");
    public static final SoundEvent PARRY=add("parry");
    public static final SoundEvent CRUSH=add("crush");
    public static final SoundEvent CRITICAL=add("critical");
    public static final SoundEvent PAPER=add("paper");
    public static final SoundEvent SEAL=add("seal");
    public static final SoundEvent CHAIN=add("chain");
    public static final SoundEvent FIRE=add("fire");
    public static final SoundEvent FROST=add("frost");
    public static final SoundEvent THUNDER=add("thunder");
    public static final SoundEvent VENOM=add("venom");
    public static final SoundEvent BELL=add("bell");
    public static final SoundEvent PLUM=add("plum");
    public static final SoundEvent HEAL=add("heal");
    public static final SoundEvent BLOOD=add("blood");
    public static final SoundEvent BLAST=add("blast");
    private static SoundEvent add(String name){
        var id=Wuxia.id(name);
        return Registry.register(Registries.SOUND_EVENT,id,SoundEvent.of(id));
    }
    static void init(){}

    static SoundEvent swing(Grip grip,Technique move){
        return switch(move){
            case black_iron_greatsword,sundering_sword->HEAVY;
            case plum_blossom_sword->PLUM;
            case brahma_bell->BELL;
            case traveler_staff,shaolin_demon_staff->CUT;
            default->switch(grip){
                case SWORD->STEEL;
                case SABER->SABER;
                case DUAL->TWIN;
                case FIST->FIST;
                case SPEAR->SPEAR;
                case WHIP->WHIP;
                case FAN->FAN;
                case TALISMAN->PAPER;
                case DAGGER,STAR->DART;
            };
        };
    }
    static SoundEvent art(MurimEffectType fx){
        return switch(fx){
            case SKILL_GLACIER,SKILL_SNOW,SLASH_FROST,SLASH_ICE_FIST,SLASH_GLACIAL,SLASH_RIVER,TALISMAN_ICE->FROST;
            case SKILL_FLASH,SKILL_PALM,SKILL_VOLCANIC,SKILL_EMBER,SLASH_DRAGON,SLASH_SUN,SLASH_SUNDER,SLASH_SUNSET->FIRE;
            case SKILL_SCYTHE,SLASH_BLOOD,ELIXIR_BLOOD->BLOOD;
            case SLASH_PLUM,SKILL_BLOSSOMS,THROW_PLUM->PLUM;
            case SKILL_CHIME,SKILL_SONIC,SKILL_ROAR->BELL;
            case SKILL_BARRAGE,SKILL_RAIN,THROW_SHURIKEN,THROW_DAGGER,THROW_SHADOW,THROW_DART,THROW_SOUL,THROW_VIPER->DART;
            case SKILL_FOG,THROW_POISON,SKILL_MIASMA->VENOM;
            case SKILL_ARRAY,TALISMAN_THUNDER_BOLT,SLASH_STORM,TALISMAN_THUNDER,TALISMAN_STRIKE->THUNDER;
            case SKILL_SPRING,TALISMAN_HEAL->HEAL;
            case TALISMAN_FORMATION,TALISMAN_BIND->CHAIN;
            case TALISMAN_DETONATE->BLAST;
            case TALISMAN_FIRE->FIRE;
            case TALISMAN_WARD,SKILL_IRON->GUARD;
            case SLASH_FAN,SKILL_TORNADO->FAN;
            case SLASH_WHIP->WHIP;
            case SLASH_SPEAR->SPEAR;
            case SLASH_TIGER,SLASH_VAJRA,SLASH_KNUCKLE,SLASH_GAUNTLET->FIST;
            case SLASH_HEAVY,SKILL_DRAGON->HEAVY;
            case SLASH_TWIN->TWIN;
            default->CUT;
        };
    }
    static SoundEvent cast(Gear gear,Grip grip){
        if(gear.technique.effect==Technique.Effect.SEAL)return PAPER;
        var sound=art(gear.technique.fx);
        return sound==CUT&&grip!=null?swing(grip,gear.technique):sound;
    }
}
