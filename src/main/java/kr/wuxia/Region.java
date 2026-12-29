package kr.wuxia;

import java.util.*;
import net.minecraft.registry.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.world.biome.Biome;
import static kr.wuxia.Wuxia.id;

public enum Region {
    HUASHAN("volcanic_peaks","huashan_village","화산 매향촌","매화 장로",900,4400,
        "meadow cherry_grove jagged_peaks stony_peaks windswept_hills windswept_forest",
        "plum_essence","minecraft:blaze_powder","fire_talisman",
        "plum_sword_art_manual","plum_rain_manual","plum_heart_manual","ember_wheel_manual"),
    DEMON("demonic_wastes","demon_village","마교 혈월채","혈월 장로",200,3400,
        "savanna_plateau windswept_savanna badlands eroded_badlands wooded_badlands desert",
        "blood_lotus","demonic_blood_crystal","detonation_talisman",
        "blood_flame_palm_manual","blood_scythe_manual","demon_heart_manual","black_moon_slash_manual"),
    NORTH("north_sea_ice","ice_palace_village","빙궁 설련촌","한옥 장로",200,3800,
        "snowy_plains snowy_taiga snowy_slopes frozen_peaks grove",
        "thousand_year_snow_ginseng","frost_jade","ice_talisman",
        "snow_arc_manual","glacier_manual","frost_heart_manual","tread_snow_no_trace_manual"),
    CENTRAL("central_plains","central_village","중원 청풍진","표국 장로",1400,3200,
        "plains sunflower_plains forest birch_forest",
        "thousand_year_lingzhi","white_jade","healing_talisman",
        "martial_manual","heaven_mountain_dart_manual","whirlwind_manual","jade_rain_manual");

    public final RegistryKey<Biome> key;
    public final String village,town,elder,herb,secondary,talisman;
    public final int low,high;
    public final List<String> books;
    private final Set<String> hosts;
    static final Region[] ALL=values();
    Region(String name,String village,String town,String elder,int low,int high,String hosts,
           String herb,String secondary,String talisman,String... books){
        this.key=RegistryKey.of(RegistryKeys.BIOME,id(name));
        this.village=village;this.town=town;this.elder=elder;
        this.low=low;this.high=high;this.hosts=Set.of(hosts.split(" "));
        this.herb=herb;this.secondary=secondary;this.talisman=talisman;this.books=List.of(books);
    }
    private static final Map<RegistryKey<Biome>,Region> regions=Map.of(HUASHAN.key,HUASHAN,DEMON.key,DEMON,NORTH.key,NORTH,CENTRAL.key,CENTRAL);
    static Region of(RegistryEntry<Biome> biome){
        return biome.getKey().map(regions::get).orElse(null);
    }
    public static Region host(RegistryEntry<Biome> biome){
        var name=biome.getKey().orElseThrow().getValue();
        if(name.getNamespace().equals("minecraft"))for(var r:ALL)if(r.hosts.contains(name.getPath()))return r;
        return null;
    }
    static Region chest(String path){
        for(var r:ALL)if(path.equals("chests/"+r.village))return r;
        return null;
    }
}
