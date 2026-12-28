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
            dict(type='minecraft:count',count=2 if i==0 else 3),dict(type='minecraft:in_square'),
            dict(type='minecraft:heightmap',heightmap='WORLD_SURFACE_WG'),
            dict(type='minecraft:block_predicate_filter',predicate=dict(type='minecraft:matching_blocks',offset=[0,-1,0],
                blocks=['minecraft:grass_block','minecraft:dirt','minecraft:coarse_dirt','minecraft:podzol'])),
            dict(type='minecraft:biome')]))
        stages[9].append(w(tree))
    if i!=1:vanilla(9,'patch_grass_plain')
    stages[9].append(w('regional_flora'))
    vanilla(10,'freeze_top_layer')
    plant='wild_'+herb
    data('loot_table/blocks/'+plant,dict(type='minecraft:block',pools=[pool(herb)]))
    put(A/('blockstates/'+plant+'.json'),dict(variants={'':dict(model=w('block/'+plant))}))
    model=json.loads((A/('models/item/'+herb+'.json')).read_text('utf8'))
    model.pop('display',None)
    model['textures']['particle']='#0'
    put(A/('models/block/'+plant+'.json'),model)
    data('worldgen/biome/'+name,dict(has_precipitation=rain>0,temperature=temp,downfall=rain,effects=effects,
         carvers={'air':['minecraft:cave','minecraft:cave_extra_underground','minecraft:canyon']},
         features=stages,spawn_costs={},spawners=dict(creature=mobs(animals),ambient=mobs([('bat',10,8,8)]),monster=mobs(enemies))))
    for locale,label in [('ko_kr',ko),('en_us',en)]:
        file=A/('lang/'+locale+'.json')
        strings=json.loads(file.read_text('utf8'))
        strings['biome.wuxia_rpg.'+name]=label
        strings['block.wuxia_rpg.'+plant]=('야생 ' if locale=='ko_kr' else 'Wild ')+strings['item.wuxia_rpg.'+herb]
        put(file,strings)
PALETTES=[
    ('stone_bricks','stripped_mangrove_log','red_nether_bricks','white_terracotta','red_wool','cherry_planks','lantern'),
    ('polished_blackstone_bricks','crimson_stem','deepslate_tiles','red_nether_bricks','crimson_hyphae','polished_basalt','soul_lantern'),
    ('quartz_bricks','stripped_warped_stem','prismarine_bricks','white_concrete','light_blue_wool','packed_ice','soul_lantern'),
    ('mossy_stone_bricks','dark_oak_log','dark_prismarine','white_terracotta','green_wool','bamboo_planks','lantern')
]
def temple(i):
    _,_,_,site,herb,*_=REGIONS[i]
    stone,post,roof,wall,silk,inlay,light=PALETTES[i]
    blocks={};entities=[]
    def b(x,y,z,name,tag=None):blocks[x,y,z]=(name,tag)
    def fill(x,y,z,X,Y,Z,name):
        for a in range(x,X+1):
            for h in range(y,Y+1):
                for c in range(z,Z+1):b(a,h,c,name)
    def npc(x,y,z,kind,school=0,label=None):
        tag=dict(id=w(kind),School=school,PersistenceRequired=1)
        if label:tag.update(CustomName=json.dumps(dict(text=label,color='gold'),ensure_ascii=False),CustomNameVisible=1)
        entities.append(dict(pos=[x+.5,float(y),z+.5],blockPos=[x,y,z],nbt=tag))
    def cache(x,z):b(x,1,z,'chest',dict(id='minecraft:chest',LootTable=w('chests/'+site)))
    def hall(x,z,rx,rz,h,facing):
        fill(x-rx,0,z-rz,x+rx,0,z+rz,'spruce_planks')
        back=z-facing*rz
        fill(x-rx,1,back,x+rx,h,back,wall)
        for d in (-rx,rx):
            fill(x+d,1,z-rz,x+d,h,z+rz,wall)
            fill(x+d,2,z-1,x+d,3,z+1,'tinted_glass' if i==1 else 'glass')
            for e in (-rz,rz):
                fill(x+d,1,z+e,x+d,h+1,z+e,post)
        front=z+facing*rz
        for d in (-2,2):
            fill(x+d,1,front,x+d,h,front,post)
            b(x+d,1,front+facing,stone);b(x+d,2,front+facing,light)
        for d in range(-rx,rx+1):
            b(x+d,h,front,silk if d%2==0 else inlay)
        for level in range(rz+1):
            dx=rx+1-level//2
            dz=rz+1-level
            y=h+1+level
            fill(x-dx,y,z-dz,x+dx,y,z+dz,roof)
            for side in (-1,1):
                for end in (-1,1):b(x+dx*side,y+1,z+dz*end,roof)
        fill(x-rx+1,h+rz+2,z,x+rx-1,h+rz+2,z,inlay)
        for d in (-rx+1,rx-1):b(x+d,h+rz+3,z,stone)
        b(x,h,z,'shroomlight' if i<2 else 'sea_lantern')
    fill(0,0,0,34,0,34,stone)
    fill(0,1,0,34,11,34,'air')
    for d in (0,34):
        fill(d,1,0,d,1,34,inlay)
        fill(0,1,d,13,1,d,inlay);fill(21,1,d,34,1,d,inlay)
        for e in (0,10,24,34):
            fill(d,1,e,d,3,e,post);b(d,4,e,light)
    for d in (12,22):
        fill(d,0,0,d,0,34,inlay);fill(0,0,d,34,0,d,inlay)
    hall(17,6,7,4,5,1)
    npc(17,1,8,'sect_master_npc',106+i,['매화 장로','혈월 장로','한옥 장로','표국 장로'][i])
    if i<3:
        school=[1,2,5][i]
        b(12,1,6,w('sect_altar_block')+'@'+str(school))
        npc(13,1,6,'sect_master_npc',school)
    else:
        fill(11,1,3,13,2,4,'hay_block');b(13,1,6,'barrel')
    cache(21,6)
    fill(20,1,3,23,3,3,'bookshelf')
    for x in (6,28):
        hall(x,28,4,3,4,-1)
        b(x-2,1,29,'furnace' if x==6 else 'smoker')
        b(x+2,1,29,'blast_furnace' if x==6 else 'cauldron')
        if x==6:
            b(x,1,30,'crafting_table');b(x,1,28,'brewing_stand')
        else:
            fill(x-1,1,28,x+1,1,28,'spruce_slab')
            for dx in (-1,1):b(x+dx,1,30,'spruce_stairs')
    for x in (14,20):
        fill(x,1,32,x,5,32,post)
        b(x,1,31,stone);b(x,2,31,light)
    fill(12,5,31,22,5,33,roof);fill(13,6,32,21,6,32,roof)
    fill(16,4,32,18,4,32,silk)
    for x in (12,22):b(x,6,32,roof)
    for x in (3,30):
        fill(x,0,3,x+2,0,9,'grass_block')
        for dx,dz in ((0,4),(1,6),(2,8)):b(x+dx,1,dz,w('wild_'+herb))
    fill(13,0,14,21,0,22,inlay)
    fill(14,0,15,20,0,21,stone)
    for x in (13,21):
        for z in (14,22):b(x,1,z,stone);b(x,2,z,light)
    if i==0:
        hall(6,17,4,3,4,1)
        for x in (3,9):fill(x,1,15,x,3,18,'bookshelf')
        b(6,1,17,'lectern');cache(4,18)
        for x,z in ((27,15),(30,20),(7,6)):
            fill(x,1,z,x,4,z,'cherry_log')
            for h,r in ((4,3),(5,3),(6,2),(7,1)):
                for dx in range(-r,r+1):
                    for dz in range(-r,r+1):
                        if dx*dx+dz*dz<=r*r+1 and (dx or dz or h>4):b(x+dx,h,z+dz,'cherry_leaves')
        for x in (15,19):npc(x,1,18,'training_dummy')
    if i==1:
        for x in (4,8,26,30):
            for z in (14,21):
                h=7 if x in (4,30) else 4
                fill(x,1,z,x,h,z,'polished_blackstone_bricks');b(x,h+1,z,'shroomlight')
        for d in range(3):fill(14+d,1+d,15+d,20-d,1+d,21-d,'red_nether_bricks' if d==1 else 'chiseled_polished_blackstone')
        b(17,4,18,'crying_obsidian')
        for x in (15,19):
            for z in (16,20):b(x,3,z,'shroomlight')
        for z in (16,18,20):npc(6,1,z,'training_dummy')
        fill(26,0,16,30,0,19,'crying_obsidian');cache(28,17)
    if i==2:
        for x in range(24,34):
            for z in range(12,23):
                height=8-abs(x-29)//2-abs(z-17)//2
                fill(x,1,z,x,height,z,'packed_ice')
                b(x,height+1,z,'snow_block')
        fill(26,1,14,31,4,20,'air');fill(24,1,16,27,3,18,'air')
        for z in (15,19):b(30,3,z,'sea_lantern')
        cache(30,17)
        for x,z,h in ((4,14,7),(7,17,9),(3,21,5),(9,20,4)):
            fill(x-1,1,z-1,x+1,h//2,z+1,'packed_ice')
            fill(x,1,z,x,h,z,'blue_ice');b(x,h+1,z,'snow_block')
        fill(15,0,16,19,0,20,'blue_ice')
        for x in (14,20):npc(x,1,18,'training_dummy')
    if i==3:
        hall(28,17,4,3,4,1)
        fill(25,1,15,27,2,16,'hay_block');b(30,1,15,'cartography_table')
        b(28,1,16,'lectern');cache(31,18)
        fill(2,0,13,9,0,21,'grass_block')
        for x in range(2,10):
            for z in range(13,22):
                if (x*7+z*3)%5<2:fill(x,1,z,x,3+(x*z)%6,z,'bamboo')
        for x in (15,19):npc(x,1,18,'training_dummy')
        for d in range(-3,4):
            b(17+d,0,18+d,'white_terracotta');b(17+d,0,18-d,'white_terracotta')
    states={};rows=[];palette=[]
    for pos,(name,tag) in sorted(blocks.items(),key=lambda row:(row[0][1],row[0][2],row[0][0])):
        if name not in states:
            states[name]=len(states)
            key,*prop=name.split('@')
            state={'Name':key if ':' in key else 'minecraft:'+key}
            if prop:state['Properties']=dict(school=prop[0])
            if key.endswith('_leaves'):state['Properties']=dict(persistent='true')
            palette.append(state)
        entry=dict(pos=list(pos),state=states[name])
        if tag:entry['nbt']=tag
        rows.append(entry)
    assert len([1 for name,tag in blocks.values() if name=='chest'])==2
    obj=dict(DataVersion=3955,size=[35,13,35],palette=palette,blocks=rows,entities=entities)
    return gzip.compress(bytes([10,0,0])+nbt(obj)[1],compresslevel=9,mtime=0)
def village(i):
    name,_,_,site,herb,secondary,talisman,*_=REGIONS[i]
    data('tags/worldgen/biome/'+site,dict(values=[w(name)]))
    data('tags/worldgen/structure/'+site,dict(values=[w(site)]))
    data('worldgen/structure/'+site,dict(type=w('sect_jigsaw'),biomes='#'+w(site),start_pool=w(site),min_y=64,max_y=242,slope=9,
        step='surface_structures',spawn_overrides={},terrain_adaptation='beard_box'))
    data('worldgen/structure_set/'+site,dict(structures=[dict(structure=w(site),weight=1)],placement=dict(
        type='minecraft:random_spread',spacing=14,separation=7,salt=749220+i)))
    data('worldgen/template_pool/'+site,dict(name=w(site),fallback='minecraft:empty',elements=[dict(weight=1,element=dict(
        element_type='minecraft:single_pool_element',projection='rigid',processors='minecraft:empty',location=w(site)))]))
    put(D/('structure/'+site+'.nbt'),temple(i))
    data('loot_table/chests/'+site,dict(type='minecraft:chest',pools=[pool(herb,1,3),pool(secondary,1,2,.45),
        pool(talisman,1,1,.15),pool('silver_tael',1,4),pool('gold_tael',1,1,.08)]))
def legacy_chests():
    shared=dict(rolls=3,entries=[item(key,weight) for key,weight in [
        ('wooden_sword',10),('copper_coin',10),('wound_ointment',10),('black_iron_ore',10),
        ('azure_steel_sword',4),('clear_mind_pill',4),('silver_tael',4),
        ('black_iron_ingot',4),('heaven_sword',1),('dragon_slayer_saber',1),('immortal_peach',1),('gold_tael',1)]])
    for i,site,equipment,token in [
        (0,'huashan_sect','plum_blossom_sword plum_shuriken',False),
        (1,'demonic_citadel','blood_demon_saber',False),
        (2,'north_palace','',True),
        (2,'ice_cavern','ice_soul_knuckle',False),
        (3,'inn','wound_ointment iron_wuxia_sword copper_coin',False)]:
        pools=[shared,dict(rolls=1,entries=[dict(type='minecraft:loot_table',value=w('chests/'+REGIONS[i][3]))]),pool('seal_talisman',1,1,.35)]
        if token:pools.append(pool('faction_token'))
        if equipment:
            rate={'huashan_sect':.5,'demonic_citadel':1/3,'ice_cavern':.25,'inn':.75}[site]
            pools.append(dict(rolls=1,conditions=[dict(condition='minecraft:random_chance',chance=rate)],entries=[item(k) for k in equipment.split()]))
        data('loot_table/chests/'+site,dict(type='minecraft:chest',pools=pools))
def generate():
    legacy_chests()
    data('worldgen/configured_feature/regional_flora',dict(type=w('regional_flora'),config={}))
    data('worldgen/placed_feature/regional_flora',dict(feature=w('regional_flora'),placement=[]))
    for i in range(4):
        biome(i)
        village(i)
    for enemy,indices in {'bandit_warrior':[0,3],'demonic_footman':[1],'frost_beast':[2],'rogue_assassin':[3]}.items():
        file=D/('tags/worldgen/biome/spawns/'+enemy+'.json')
        obj=json.loads(file.read_text())
        obj['values']=list(dict.fromkeys(obj['values']+[w(REGIONS[i][0]) for i in indices]))
        put(file,obj)
    put(R/'data/minecraft/tags/worldgen/biome/is_overworld.json',dict(replace=False,values=[w(r[0]) for r in REGIONS]))
if __name__=='__main__':generate()
