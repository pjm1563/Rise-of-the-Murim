import gzip
from content import LOCAL, NODES, SITES, REGIONS, LOW, MID, RARE
from world import nbt
from villages import TOWNS, build as village

def w(k):return 'wuxia_rpg:'+k
def item(k,weight=1):
    return dict(type='minecraft:item',name=k if ':' in k else w(k),weight=weight)
def pool(k,lo=1,hi=1,chance=1):
    entry=item(k)
    if hi>1:entry['functions']=[{'function':'minecraft:set_count','count':dict(type='minecraft:uniform',min=lo,max=hi)}]
    p=dict(rolls=1,entries=[entry])
    if chance<1:p['conditions']=[{'condition':'minecraft:random_chance','chance':chance}]
    return p
SECTS={'huashan_sect':(1,48,90,150,9,'cherry_grove meadow jagged_peaks stony_peaks'),
       'shaolin_temple':(3,48,70,110,4,'forest windswept_hills bamboo_jungle'),
       'tang_manor':(4,52,63,85,4,'bamboo_jungle jungle swamp mangrove_swamp'),
       'demonic_citadel':(2,56,70,130,9,'badlands eroded_badlands wooded_badlands')}
aliases={'huashan_gate':'huashan_sect','shaolin_hall':'shaolin_temple','blood_altar':'demonic_citadel'}
extras={'north_palace':('snowy_slopes frozen_peaks',34,None,'frost_jade'),
        'south_port':('beach stony_shore',32,None,'faction_token'),
        'imperial_guard':('plains sunflower_plains',35,None,'gold_tael'),
        'ancient_immortal_ruins':('desert badlands',42,12,'immortal_pill'),
        'celestial_isle':('stony_peaks jagged_peaks',38,205,'sword_flight_manual'),
        'abyssal_demonic_realm':('badlands eroded_badlands',43,-46,'meteor_iron_ingot')}
extras.update({
    'wudang_peak':('meadow forest windswept_hills',32,None,'ward_talisman tao_manual'),
    'spirit_mountain':('meadow grove stony_peaks snowy_slopes windswept_hills',24,None,'frost_jade'),
    'cliff_edge':('stony_shore windswept_hills windswept_gravelly_hills badlands',23,None,'step_swiftness_manual'),
    'training_cave':('forest plains taiga lush_caves dripstone_caves',21,32,'basic_qi_manual')
})

extras.update(TOWNS)

def landform(k,block,mob,box,chest):
    from math import hypot,sin,cos
    # Generate solid terraced rock, a narrow spur or an excavated vault.
    for x in range(25):
        for z in range(25):
            r=hypot(x-12,z-12)
            rough=sin(x*1.6+z*.3)+cos(z*.8-x*.31)
            if k=='training_cave':
                if r>11+rough:continue
                top=round(10-r*.51+rough*.55)
                for y in range(top+1):
                    rock='tuff' if (x+z+y)%5 else 'mossy_cobblestone'
                    if 0<y<top and r<9+rough*.4:rock='air'
                    block(x,y,z,rock)
                if r<7 and (3*x+5*z)%11==1:block(x,top-1,z,'glowstone')
            elif k=='cliff_edge':
                if abs(x-12)>max(2,11-z*.48)+rough*.6:continue
                top=min(z+1,13)
                for y in range(max(0,2*(z-17)),top+1):
                    block(x,y,z,'andesite' if y==top else 'stone' if (x+y)%4 else 'tuff')
            else:
                if r>11+rough:continue
                top=max(0,round(min(15,18-r*1.52+rough)))
                for y in range(top+1):
                    rock='calcite' if y==top and y>=12 else 'grass_block' if y==top else 'stone'
                    if (x+2*z+y)%13==0 and y>3:rock='amethyst_block'
                    block(x,y,z,rock)
                if r>3 and (x*7+z)%19==3:block(x,top+1,z,'sea_lantern')
    if k=='training_cave':
        box(11,1,0,13,3,8,'air');box(9,0,9,15,0,16,'polished_deepslate')
        for x in (8,16):
            box(x,1,12,x,4,12,'chiseled_stone_bricks')
            block(x,5,12,'sea_lantern')
        mob(10,1,11,'training_dummy');mob(14,1,11,'training_dummy')
        y,z,school=1,15,12
    elif k=='cliff_edge':
        box(11,13,18,13,13,24,'smooth_stone')
        y,z,school=14,22,11
    else:
        for i in range(15):
            # Stepped walking route spiralling towards the summit.
            a=.43*i;r=11-i*.61
            x,z=12+round(cos(a)*r),12+round(sin(a)*r)
            box(x-1,i,z-1,x+1,i,z+1,'mossy_stone_bricks')
            box(x-1,i+1,z-1,x+1,i+3,z+1,'air')
        box(10,15,10,14,15,14,'calcite')
        for x,z in ((10,10),(14,10),(10,14),(14,14)):
            block(x,16,z,'amethyst_block');block(x,17,z,'end_rod')
        y,z,school=16,12,10
    block(12,y,z,w('sect_altar_block')+'@'+str(school))
    block(13,y,z,'chest',chest)

def template(k):
    b={};entities=[]
    def block(x,y,z,id,tag=None):b[x,y,z]=(id,tag)
    def mob(x,y,z,id,school=0):
        tag={'id':w(id),'School':school,'PersistenceRequired':1}
        entities.append(dict(pos=[x+.5,float(y),z+.5],blockPos=[x,y,z],nbt=tag))
    def box(x1,y1,z1,x2,y2,z2,id):
        for x in range(x1,x2+1):
            for y in range(y1,y2+1):
                for z in range(z1,z2+1):block(x,y,z,id)
    chest={'id':'minecraft:chest','LootTable':w('chests/'+k)}
    if k in TOWNS:village(k,block,mob,box,chest)
    elif k in ('spirit_mountain','cliff_edge','training_cave'):
        landform(k,block,mob,box,chest)
    elif k in NODES:
        floor,plant=NODES[k][3:5]
        if k=='snow_ginseng_patch':floor='grass_block'
        for x in range(5):
            for z in range(5):
                if (x-2)**2+(z-2)**2<=5:block(x,0,z,floor)
        for x,z in [(1,1),(1,2),(3,2),(2,3),(3,3)]:block(x,1,z,plant)
        if k=='martial_stele':box(2,1,3,2,3,3,plant)
        block(2,1,2,'barrel',dict(chest,id='minecraft:barrel'))
    elif k=='caravan':
        box(1,1,1,5,1,3,'spruce_planks')
        for x in (1,5):
            for z in (1,3):block(x,0,z,'dark_oak_log')
        block(3,2,2,'chest',chest);mob(6,1,3,'bandit_warrior')
    else:
        school=SECTS[k][0] if k in SECTS else 0
        underground=k in ('ancient_tomb','ice_cavern','bamboo_grotto','demon_palace','ancient_immortal_ruins','abyssal_demonic_realm')
        dark=school==2 or k in ('demon_palace','abyssal_demonic_realm')
        floor='polished_blackstone_bricks' if dark else 'packed_ice' if k in ('north_palace','ice_cavern') else 'stone_bricks'
        roof='red_nether_bricks' if school==1 else 'deepslate_tiles'
        pillar='crimson_stem' if dark else 'cherry_log' if school==1 else 'dark_oak_log'
        if underground:
            box(0,0,0,10,0,10,floor);box(0,6,0,10,6,10,floor)
            for y in range(1,6):
                for x in range(11):
                    for z in range(11):block(x,y,z,floor if x in (0,10) or z in (0,10) else 'air')
            box(4,1,0,6,3,0,'air');box(2,1,8,8,4,8,floor)
            for x in (1,9):
                for z in (1,9):block(x,3,z,'sea_lantern')
            block(5,1,7,'chest',chest)
            block(5,2,7,w('sealed_stone_block'))
            mob(4,1,4,'boss_demonic_leader' if dark else 'frost_beast' if k=='ice_cavern' else 'rogue_assassin' if k=='bamboo_grotto' else 'tomb_guardian')
        else:
            box(0,0,0,18,0,18,floor)
            box(3,1,8,15,1,16,'spruce_planks')
            for x in (3,6,12,15):
                for z in (8,16):
                    box(x,2,z,x,6,z,pillar);block(x,5,z-1,'shroomlight' if dark else 'lantern')
            for y in range(3):
                box(2+y,7+y,7+y,16-y,7+y,17-y,roof)
            box(5,10,12,13,10,12,roof)
            for x in (2,16):
                for z in (7,17):block(x,8,z,roof)
            box(4,2,16,14,4,16,'red_stained_glass' if dark else 'birch_planks')
            box(7,1,7,11,1,7,'stone_brick_stairs')
            block(13,2,14,'chest',chest)
            if school:
                block(9,2,12,w('sect_altar_block')+'@'+str(school))
                mob(10,2,12,'sect_master_npc',school);mob(4,1,4,'training_dummy');mob(6,1,4,'training_dummy')
                if school==1:
                    box(15,1,4,15,4,4,'cherry_log');box(13,4,2,17,5,6,'cherry_leaves');box(14,6,3,16,6,5,'cherry_leaves')
                if school==3:
                    for x in (14,17):box(x,1,3,x,4,3,pillar)
                    box(13,5,2,18,5,4,roof);block(15,4,3,'bell')
                if school==4:
                    for x in (0,18):box(x,1,0,x,2,18,'bamboo_fence')
                    box(13,1,3,16,1,5,'moss_block');box(13,2,3,16,2,5,'fern');block(12,2,11,'brewing_stand')
                if school==2:
                    for x in (0,18):
                        box(x,1,0,x,3,18,floor);box(x,4,0,x,9,1,floor);block(x,10,0,'campfire')
                    mob(8,1,3,'demonic_footman');mob(9,2,14,'boss_demonic_leader')
            if school or k=='inn' or k in ('north_palace','south_port','imperial_guard'):
                mob(5,2,10,'wuxia_merchant_npc');mob(12,2,10,'blacksmith_npc')
                block(14,2,10,w('alchemy_furnace_block'));block(13,2,11,'anvil')
            if k=='cloud_pavilion':
                for j in range(6):block(2+2*j,1+j,3,'quartz_slab')
    # Keep the original landmarks and encounters. Add a master at the rear wall.
    branch={'ice_cavern':5,'cloud_pavilion':6,'bamboo_grotto':7,'demon_palace':8,'wudang_peak':9}.get(k)
    if branch:
        x,y,z=(9,2,12) if branch in (6,9) else (2,1,6)
        block(x,y,z,w('sect_altar_block')+'@'+str(branch))
        mob(x+1,y,z,'sect_master_npc',branch)
    palette=[];blocks=[]
    for pos,(name,tag) in sorted(b.items(),key=lambda v:(v[0][1],v[0][2],v[0][0])):
        if name not in palette:palette.append(name)
        row=dict(pos=list(pos),state=palette.index(name))
        if tag:row['nbt']=tag
        blocks.append(row)
    def state(s):
        key,*prop=s.split('@')
        obj={'Name':key if ':' in key else 'minecraft:'+key}
        if prop:obj['Properties']={'school':prop[0]}
        if key.endswith('_leaves'):obj['Properties']={'persistent':'true'}
        return obj
    root=dict(DataVersion=3955,size=[max(x[i] for x in b)+1 for i in range(3)],palette=list(map(state,palette)),blocks=blocks,entities=entities)
    return gzip.compress(b'\x0a\0\0'+nbt(root)[1],compresslevel=9,mtime=0)

def generate(D,data,put):
    for k,v in {'bandit_warrior':'forest plains meadow','rogue_assassin':'bamboo_jungle swamp mangrove_swamp',
                'demonic_footman':'badlands eroded_badlands wooded_badlands','frost_beast':'frozen_peaks snowy_slopes snowy_plains'}.items():
        data('tags/worldgen/biome/spawns/'+k,dict(values=['minecraft:'+x for x in v.split()]))
    for k,drops in {
        'bandit_warrior':[('copper_coin',1,5),('minecraft:iron_nugget',1,3),('wound_ointment',1,1,.12)],
        'demonic_footman':[('silver_tael',1,2),('demonic_blood_crystal',1,1,.35),('minecraft:black_wool',1,1,.3)],
        'rogue_assassin':[('flying_dart',1,1,.1),('poison_needle',1,1,.2),('viper_venom_sac',1,2,.35),('heaven_mountain_dart_manual',1,1,.04)],
        'tomb_guardian':[('ancient_martial_token',),('black_iron_ore',1,3),('silver_tael',1,2)],
        'frost_beast':[('frost_jade',1,2),('minecraft:leather',1,3),('thousand_year_snow_ginseng',1,1,.05)],
        'boss_demonic_leader':[('meteor_iron_ingot',1,3),('demonic_blood_crystal',3,6),('sword_flight_manual',1,1,.4),('refining_stone',1,2),('dragon_slayer_saber',1,1,.06)]
    }.items():data('loot_table/entities/'+k,dict(type='minecraft:entity',pools=[pool(*v) for v in drops]))
    data('loot_table/chests/common',dict(pools=[dict(rolls=3,entries=[item(x,weight) for keys,weight in [(LOW,10),(MID,4),(RARE,1)] for x in keys])]))
    for i,old in enumerate([*SITES,*extras]):
        k=aliases.get(old,old)
        if k in extras:hosts,n,y,loot=extras[k]
        else:
            region,n,y=SITES[old];hosts=REGIONS[region][1];loot=NODES[old][-1] if old in NODES else LOCAL[old]
        st=dict(biomes='#'+w(k),start_pool=w(k),step='underground_structures' if y is not None and y<63 else 'surface_structures',spawn_overrides={},terrain_adaptation='none' if y!=None else 'beard_thin')
        if k in SECTS:
            _,n,low,high,slope,hosts=SECTS[k];st.update(type=w('sect_jigsaw'),min_y=low,max_y=high,slope=slope)
        else:
            st.update(type='minecraft:jigsaw',size=1,max_distance_from_center=32,start_height={'absolute':y or 0},use_expansion_hack=False)
            if y is None:st['project_start_to_heightmap']='WORLD_SURFACE_WG'
        data('tags/worldgen/biome/'+k,dict(values=['minecraft:'+b for b in hosts.split()]))
        data('tags/worldgen/structure/'+k,dict(values=[w(k)]))
        data('worldgen/structure/'+k,st)
        data('worldgen/structure_set/'+k,dict(structures=[dict(structure=w(k),weight=1)],placement=dict(type='minecraft:random_spread',spacing=n,separation=n//2,salt=572160+i)))
        data('worldgen/template_pool/'+k,dict(name=w(k),fallback='minecraft:empty',elements=[dict(weight=1,element=dict(element_type='minecraft:single_pool_element',projection='rigid',processors='minecraft:empty',location=w(k)))]))
        put(D/('structure/'+k+'.nbt'),template(k))
        pools=[dict(rolls=1,entries=[item(x) for x in loot.split()])]
        if k not in NODES:pools.extend([dict(rolls=1,entries=[{'type':'minecraft:loot_table','value':w('chests/common')}]),pool('seal_talisman',1,1,.35)])
        if k in extras:pools.append(pool('faction_token'))
        data('loot_table/chests/'+k,dict(type='minecraft:chest',pools=pools))
