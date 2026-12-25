"""Stable IDs. Each item is a stack with murim custom data, not a new registry entry."""
ITEMS = {}
def group(kind, text):
    for row in text.strip().splitlines():
        key, name, base = row.split()
        assert key not in ITEMS
        ITEMS[key] = (name, base, kind)

group("material", """
black_iron_ore 현철_원석 raw_iron
black_iron_ingot 현철_주괴 iron_ingot
meteor_iron_ore 운철_원석 raw_gold
meteor_iron_ingot 운철_주괴 netherite_scrap
white_jade 백옥 quartz
frost_jade 한옥 prismarine_crystals
refining_stone 정화석 amethyst_shard
viper_venom_sac 독사_독낭 spider_eye
demonic_blood_crystal 마교_혈정 redstone
ancient_martial_token 고대_무사_패찰 echo_shard
plum_essence 매화_꽃잎_정수 pink_dye
blood_lotus 혈련 red_dye
copper_coin 동전 brick
silver_tael 은자 iron_nugget
gold_tael 금자 gold_nugget
""")
group("pill", """
thousand_year_snow_ginseng 만년설삼 sugar
thousand_year_lingzhi 천년영지 nether_wart
dragon_blood_pill 용혈단 magma_cream
immortal_peach 선도_복숭아 pink_dye
wound_ointment 금창약 honeycomb
clear_mind_pill 청심환 cyan_dye
soul_return_pill 환혼단 ghast_tear
antidote_pill 해독단 lime_dye
enlightenment_tea 오도차 green_dye
""")
group("manual", """
basic_qi_manual 기초_내공심법서 book
step_swiftness_manual 축지보 book
tread_snow_no_trace_manual 답설무흔 book
sword_flight_manual 어검비행 book
plum_sword_art_manual 매화검결_초식 book
black_moon_slash_manual 흑월참 book
heaven_mountain_dart_manual 천산비표술 book
vajra_fist_manual 금강권 book
blood_flame_palm_manual 혈염장 book
""")
group("charm", """
azure_jade_pendant 청옥패 prismarine_shard
crimson_jade_pendant 적혈옥패 red_dye
ward_talisman 호신부 paper
thunder_talisman 벽력부 paper
spirit_bell 영수_방울 gold_nugget
lightness_charm 경공_신발_부적 feather
""")
group("sword", """
wooden_sword 목검 wooden_sword
iron_wuxia_sword 철검 iron_sword
plum_blossom_sword 매화검 iron_sword
azure_steel_sword 청강검 diamond_sword
purple_qi_sword 자하검 diamond_sword
heaven_sword 의천검 netherite_sword
""")
group("saber", """
broad_saber 대도 iron_axe
black_moon_saber 흑월도 diamond_axe
blood_demon_saber 혈마도 diamond_axe
dragon_slayer_saber 도룡도 netherite_axe
""")
group("staff", """
traveler_staff 행자봉 stick
shaolin_demon_staff 소림제마봉 blaze_rod
white_flower_spear 백화창 iron_sword
azure_dragon_glaive 청룡언월도 diamond_axe
""")
group("dart", """
flying_dart 비표 flint
poison_needle 독침 arrow
plum_shuriken 매화수리검 iron_nugget
heaven_net_needle 천라지망침 spectral_arrow
""")
group("fist", """
iron_knuckle 철권갑 iron_ingot
vajra_knuckle 금강권갑 gold_ingot
ice_soul_knuckle 한빙권갑 prismarine_shard
""")
SETS = {"huashan":"화산파 도포", "shaolin":"소림사 승복", "tang":"당가 야행의",
        "demonic":"마교 흑포", "hermit":"은둔 고수 도포"}
SLOTS = {"helmet":("head","관"), "chestplate":("chest","상의"),
         "leggings":("legs","하의"), "boots":("feet","신발")}
for faction, label in SETS.items():
    for slot, (_, part) in SLOTS.items():
        ITEMS[f"{faction}_{slot}"] = (f"{label} · {part}", "leather_"+slot, "robe")

# Display name, vanilla biome hosts, structure id, spacing in chunks, base Y (None = surface)
REGIONS = {
 "plum_valley": ("매화 계곡","cherry_grove meadow","huashan_gate",26,None),
 "azure_bamboo_forest": ("청죽림","bamboo_jungle jungle","bamboo_grotto",22,28),
 "spirit_peaks": ("기암 절벽","stony_peaks jagged_peaks","cloud_pavilion",32,None),
 "eternal_snow_peaks": ("만년 설산","frozen_peaks snowy_slopes ice_spikes","ice_cavern",24,55),
 "bloodwind_wastes": ("혈풍 황무지","badlands eroded_badlands wooded_badlands","blood_altar",28,None),
 "venom_marsh": ("독룡 늪지","swamp mangrove_swamp","tang_manor",24,None),
 "purple_mist_mountains": ("자하 산맥","windswept_hills windswept_gravelly_hills","shaolin_hall",26,None),
 "golden_dune_ruins": ("황금 사막 유적지","desert","ancient_tomb",22,24)
}
SITES = {s:(region, n, y) for region, (_, _, s, n, y) in REGIONS.items()}
SITES.update(inn=("plum_valley",18,None), caravan=("golden_dune_ruins",15,None),
             demon_palace=("bloodwind_wastes",36,-38))
NODES = {
 "snow_ginseng_patch":("eternal_snow_peaks",13,None,"snow_block","white_tulip","thousand_year_snow_ginseng"),
 "lingzhi_patch":("azure_bamboo_forest",14,None,"podzol","red_mushroom","thousand_year_lingzhi"),
 "blood_lotus_patch":("venom_marsh",12,None,"mud","red_tulip","blood_lotus"),
 "black_iron_vein":("purple_mist_mountains",7,-38,"deepslate","deepslate_iron_ore","black_iron_ore"),
 "meteor_iron_vein":("spirit_peaks",18,None,"tuff","deepslate_gold_ore","meteor_iron_ore"),
 "white_jade_vein":("purple_mist_mountains",13,None,"stone","calcite","white_jade"),
 "frost_jade_vein":("eternal_snow_peaks",14,None,"packed_ice","blue_ice","frost_jade"),
 "martial_stele":("golden_dune_ruins",14,None,"cut_sandstone","chiseled_sandstone","enlightenment_tea"),
}
SITES.update({k:v[:3] for k,v in NODES.items()})
RARE = "heaven_sword dragon_slayer_saber sword_flight_manual dragon_blood_pill immortal_peach meteor_iron_ingot gold_tael".split()
MID = "plum_blossom_sword azure_steel_sword step_swiftness_manual clear_mind_pill white_jade silver_tael black_iron_ingot".split()
LOW = "wooden_sword copper_coin wound_ointment black_iron_ore basic_qi_manual plum_sword_art_manual plum_essence".split()
LOCAL = {
 "huashan_gate":"plum_blossom_sword plum_essence plum_shuriken plum_sword_art_manual",
 "bamboo_grotto":"black_iron_ore thousand_year_lingzhi enlightenment_tea",
 "cloud_pavilion":"sword_flight_manual meteor_iron_ore heaven_sword",
 "ice_cavern":"frost_jade thousand_year_snow_ginseng tread_snow_no_trace_manual ice_soul_knuckle",
 "blood_altar":"demonic_blood_crystal blood_demon_saber blood_flame_palm_manual",
 "tang_manor":"viper_venom_sac blood_lotus poison_needle heaven_mountain_dart_manual",
 "shaolin_hall":"vajra_fist_manual shaolin_demon_staff vajra_knuckle white_jade",
 "ancient_tomb":"ancient_martial_token black_moon_slash_manual black_moon_saber",
 "inn":"wound_ointment basic_qi_manual iron_wuxia_sword copper_coin",
 "caravan":"silver_tael copper_coin flying_dart traveler_staff",
 "demon_palace":"demonic_blood_crystal dragon_blood_pill dragon_slayer_saber soul_return_pill"
}
