"""Generate small original jigsaw pieces, including the binary structure templates."""
import struct, gzip
from content import *

def string(s):
    b=s.encode()
    return struct.pack('>H',len(b))+b

def nbt(v):
    if isinstance(v,str): return 8,string(v)
    if isinstance(v,int): return 3,struct.pack('>i',v)
    if isinstance(v,float): return 6,struct.pack('>d',v)
    if isinstance(v,list):
        parts=[nbt(x) for x in v]
        return 9,struct.pack('>Bi',parts[0][0] if v else 10,len(parts))+b''.join(b for _,b in parts)
    data=bytearray()
    for name,item in v.items():
        t,b=nbt(item)
        data.extend(bytes([t])+string(name)+b)
    return 10,bytes(data)+b'\0'

def template(site):
    region,_,height=SITES[site]
    underground=height is not None
    dark=region=='bloodwind_wastes'
    ice=site=='ice_cavern'
    slab='polished_blackstone_bricks' if dark else 'blue_ice' if ice else 'cut_sandstone' if region=='golden_dune_ruins' else 'stone_bricks'
    beam='crimson_stem' if dark else 'cherry_log' if region=='plum_valley' else 'dark_oak_log'
    trim='red_nether_bricks' if dark else 'dark_prismarine' if region in ('azure_bamboo_forest','venom_marsh') else 'deepslate_tiles'
    blocks={}
    def block(x,y,z,b,tag=None): blocks[x,y,z]=(b,tag)
    road=site=='caravan'
    for x in range(13):
        for z in range(13):
            block(x,0,z,slab if x in (0,12) or z in (0,12) or underground else 'spruce_planks')
            if underground:
                for y in range(1,7):
                    edge=x in (0,12) or z in (0,12)
                    block(x,y,z,slab if edge or y==6 else 'air')
            elif not road:
                d=max(abs(x-6),abs(z-6))
                if d<=5:
                    block(x,5,z,trim)
                    if d>=4: block(x,5+int(d==5 and abs(x-6)==5 and abs(z-6)==5),z,trim)
                if d<=3: block(x,6,z,trim)
                if d<=1: block(x,7,z,slab)
    if not road:
        for x in (2,10):
            for z in (2,10):
                for y in range(1,5): block(x,y,z,beam)
                block(x,4,z+(-1 if z==10 else 1),'shroomlight')
        for x in range(3,10):
            block(x,1,10,slab)
            block(x,2,10,'red_stained_glass' if dark else 'ochre_froglight' if x==6 else 'spruce_trapdoor')
        for x in (3,9):
            for z in (3,9): block(x,1,z,'soul_lantern' if dark else 'lantern')
        for z in range(2,10): block(6,1,z,'red_carpet' if dark else 'pink_carpet' if region=='plum_valley' else 'cyan_carpet')
    else:
        for x in range(4,9):
            for z in range(4,7): block(x,2,z,'spruce_planks')
        for x in (4,8):
            for z in (4,6): block(x,1,z,'dark_oak_log')
        block(5,3,6,'barrel')
    if underground:
        for x in range(5,8):
            for y in range(1,4): block(x,y,0,'air')
        for x,z in [(1,5),(11,7),(3,11),(9,11)]:
            for y in range(1,4):
                block(x,y,z,'packed_ice' if ice else 'deepslate_iron_ore' if site=='bamboo_grotto' else 'chiseled_stone_bricks')
    if site=='inn':
        for x in (4,8): block(x,1,8,'furnace')
    if site=='huashan_gate':
        for x in (4,8):
            block(x,1,5,'oak_fence')
            block(x,2,5,'target')
            for z in range(1,4): block(x,1,z,'cherry_fence')
    if site=='cloud_pavilion':
        for i in range(5): block(1+i*2,1+i,1,'quartz_slab')
    if site=='tang_manor': block(7,1,8,'brewing_stand')
    if site in ('demon_palace','blood_altar','ancient_tomb'):
        block(6,1,6,'spawner',{'id':'minecraft:mob_spawner','SpawnData':{'entity':{'id':'minecraft:skeleton' if not dark else 'minecraft:wither_skeleton'}}})
    block(6,3 if road else 1,8 if not road else 5,'chest',{'id':'minecraft:chest','LootTable':'murim:chests/'+site})
    entities=[]
    if site in ('inn','huashan_gate','tang_manor','shaolin_hall'):
        entities.append(dict(pos=[5.5,1.,7.5],blockPos=[5,1,7],nbt=dict(id='minecraft:villager',Tags=['murim_vendor'])))
    if site in NODES:
        blocks.clear()
        floor,detail,_=NODES[site][3:]
        for x in range(5):
            for z in range(5):
                if (x-2)**2+(z-2)**2<=5:
                    block(x,0,z,floor)
                    if underground: block(x,1,z,'air')
        for x,z in [(1,1),(1,2),(3,2),(2,3),(3,3)]:
            if site=='snow_ginseng_patch': block(x,0,z,'grass_block')
            block(x,1,z,detail)
        if site=='martial_stele':
            for y in (1,2,3): block(2,y,3,detail)
        block(2,1,2,'barrel',{'id':'minecraft:barrel','LootTable':'murim:chests/'+site})
    palette=[]
    pieces=[]
    for pos,(b,tag) in blocks.items():
        if b not in palette: palette.append(b)
        piece=dict(pos=list(pos),state=palette.index(b))
        if tag: piece['nbt']=tag
        pieces.append(piece)
    root=dict(DataVersion=3953,size=[5,4,5] if site in NODES else [13,8,13],palette=[{'Name':'minecraft:'+b} for b in palette],blocks=pieces,entities=entities)
    return gzip.compress(b'\x0a\0\0'+nbt(root)[1],mtime=0)

def worldgen(data,put,entry,index):
    for region,(_,hosts,*_) in REGIONS.items():
        data('tags/worldgen/biome/'+region,dict(values=['minecraft:'+b for b in hosts.split()]))
    for i,(site,(region,spacing,y)) in enumerate(SITES.items()):
        key='murim:'+site
        piece=dict(type='minecraft:jigsaw',biomes='#murim:'+region,start_pool=key,size=0,
                   step='underground_structures' if y is not None else 'surface_structures',
                   terrain_adaptation='none' if y is not None else 'beard_thin',
                   max_distance_from_center=32,start_height={'absolute':y or 0},
                   use_expansion_hack=False,spawn_overrides={})
        if y is None: piece['project_start_to_heightmap']='WORLD_SURFACE_WG'
        data('worldgen/structure/'+site,piece)
        data('worldgen/structure_set/'+site,dict(structures=[dict(structure=key,weight=1)],
             placement=dict(type='minecraft:random_spread',spacing=spacing,separation=spacing//2,salt=572160+i)))
        data('worldgen/template_pool/'+site,dict(name=key,fallback='minecraft:empty',elements=[
            dict(weight=1,element=dict(element_type='minecraft:single_pool_element',projection='rigid',
                                      processors='minecraft:empty',location=key))]))
        put('data/murim/structure/'+site+'.nbt',template(site))
        if site in NODES:
            data('loot_table/chests/'+site,dict(type='minecraft:chest',pools=[
                dict(rolls=1,entries=[entry(NODES[site][-1])])]))
            continue
        loot=[entry(k,w) for keys,w in [(LOW,10),(MID,4),(RARE,1)] for k in keys]
        data('loot_table/chests/'+site,dict(type='minecraft:chest',pools=[
            dict(rolls=3,entries=loot),dict(rolls=1,entries=[entry(k) for k in LOCAL[site].split()])]))
