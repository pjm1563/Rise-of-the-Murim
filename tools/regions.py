from pathlib import Path
import json, gzip, sys

root=Path(__file__).resolve().parents[1]
sys.path.insert(0,str(root/'src'))
from world import nbt
from sites_data import item, pool, w

R=root/'src/main/resources'
D=R/'data/wuxia_rpg'
A=R/'assets/wuxia_rpg'
REGIONS=[
    ('volcanic_peaks','화산파 매화고봉','Huashan Peaks','huashan_village','plum_essence','minecraft:blaze_powder','fire_talisman',.65,.65,'f1aeae e7d8ed 387b92 16465e d29155 ec8498'),
    ('demonic_wastes','마교 적혈황야','Demonic Wastes','demon_village','blood_lotus','demonic_blood_crystal','detonation_talisman',1.6,0.,'db785c a45a65 681c32 4a172e 9b4335 a93037'),
    ('north_sea_ice','북해빙궁 빙원','North Sea Icefields','ice_palace_village','thousand_year_snow_ginseng','frost_jade','ice_talisman',-.6,.85,'9abedc d9f4ff 287bb3 074671 b4d6dd 7ebec3'),
    ('central_plains','강호 중원 평원','Central Murim Plains','central_village','thousand_year_lingzhi','white_jade','healing_talisman',.82,.8,'84bef0 bfe6df 319c99 0c6166 82b45d 549e57')
]
def put(file,obj):
    file.parent.mkdir(parents=True,exist_ok=True)
    if isinstance(obj,bytes):file.write_bytes(obj)
    else:file.write_text(json.dumps(obj,separators=(',',':'),ensure_ascii=False),encoding='utf8')
def data(name,obj):put(D/(name+'.json'),obj)
def mobs(spec):
    return [dict(type='minecraft:'+name,weight=weight,minCount=lo,maxCount=hi) for name,weight,lo,hi in spec]
def biome(i):
    name,ko,en,_,herb,secondary,talisman,temp,rain,colors=REGIONS[i]
    effects=dict(zip(['sky_color','fog_color','water_color','water_fog_color','grass_color','foliage_color'],[int(c,16) for c in colors.split()]))
    enemies=[('spider',100,4,4),('zombie',95,4,4),('skeleton',100,4,4),('creeper',100,4,4),('enderman',10,1,4),('witch',5,1,1),('slime',100,4,4)]
    animals=[[('goat',8,1,3),('rabbit',4,2,4),('sheep',8,2,3)],[('rabbit',4,2,3)],[('polar_bear',1,1,2),('rabbit',8,2,3),('fox',3,1,2)],[('sheep',12,4,4),('cow',8,4,4),('chicken',10,4,4),('pig',10,4,4),('horse',5,2,5)]][i]
    stages=[[] for _ in range(11)]
    def vanilla(step,items):stages[step].extend('minecraft:'+key for key in items.split())
    vanilla(1,'lake_lava_underground lake_lava_surface')
    vanilla(2,'amethyst_geode')
    vanilla(3,'monster_room monster_room_deep')
    vanilla(6,'ore_dirt ore_gravel ore_granite_upper ore_granite_lower ore_diorite_upper ore_diorite_lower ore_andesite_upper ore_andesite_lower ore_tuff ore_coal_upper ore_coal_lower ore_iron_upper ore_iron_middle ore_iron_small ore_gold ore_gold_lower ore_redstone ore_redstone_lower ore_diamond ore_diamond_medium ore_diamond_large ore_diamond_buried ore_lapis ore_lapis_buried ore_copper ore_magma')
    vanilla(8,'spring_water spring_lava')
    vanilla(9,'glow_lichen')
    if i in (0,3):
        tree=name+'_groves'
        data('worldgen/placed_feature/'+tree,dict(feature='minecraft:'+('cherry' if i==0 else 'bamboo_some_podzol'),placement=[
            dict(type='minecraft:count',count=4 if i==0 else 3),dict(type='minecraft:in_square'),dict(type='minecraft:heightmap',heightmap='WORLD_SURFACE_WG'),dict(type='minecraft:biome')]))
        stages[9].append(w(tree))
    if i!=1:vanilla(9,'patch_grass_plain')
    vanilla(10,'freeze_top_layer')
    data('worldgen/biome/'+name,dict(has_precipitation=rain>0,temperature=temp,downfall=rain,effects=effects,
         carvers={'air':['minecraft:cave','minecraft:cave_extra_underground','minecraft:canyon']},
         features=stages,spawn_costs={},spawners=dict(creature=mobs(animals),ambient=mobs([('bat',10,8,8)]),monster=mobs(enemies))))
    for locale,label in [('ko_kr',ko),('en_us',en)]:
        file=A/('lang/'+locale+'.json')
        strings=json.loads(file.read_text('utf8'))
        strings['biome.wuxia_rpg.'+name]=label
        put(file,strings)
def generate():
    for i in range(4):biome(i)
    for enemy,indices in {'bandit_warrior':[0,3],'demonic_footman':[1],'frost_beast':[2],'rogue_assassin':[3]}.items():
        file=D/('tags/worldgen/biome/spawns/'+enemy+'.json')
        obj=json.loads(file.read_text())
        obj['values']=list(dict.fromkeys(obj['values']+[w(REGIONS[i][0]) for i in indices]))
        put(file,obj)
    put(R/'data/minecraft/tags/worldgen/biome/is_overworld.json',dict(replace=False,values=[w(r[0]) for r in REGIONS]))
if __name__=='__main__':generate()
