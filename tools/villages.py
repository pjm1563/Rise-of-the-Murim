# Keep insertion order stable for placement salts and NPC codes.
TOWNS={
    'plum_market':('plains meadow cherry_grove forest',27,None,'plum_essence enlightenment_tea'),
    'pine_village':('snowy_plains snowy_taiga taiga',24,None,'frost_jade clear_mind_pill'),
    'red_dune_village':('savanna desert badlands',24,None,'black_iron_ore refining_stone'),
    'bamboo_village':('bamboo_jungle jungle sparse_jungle swamp',22,None,'antidote_pill viper_venom_sac'),
    'moon_harbor':('beach stony_shore river',19,None,'white_jade copper_coin')
}
# Courtyard paving, timber, roof, plaster, shop curtain and regional details.
PALETTES=[
    ('stone_bricks','stripped_mangrove_log','deepslate_tiles','white_terracotta','red_wool','cherry_planks'),
    ('polished_andesite','spruce_log','snow_block','spruce_planks','light_blue_wool','packed_ice'),
    ('smooth_sandstone','stripped_acacia_log','red_sandstone','cut_sandstone','orange_wool','yellow_terracotta'),
    ('mossy_stone_bricks','stripped_bamboo_block','dark_prismarine','bamboo_planks','lime_wool','moss_block'),
    ('spruce_planks','dark_oak_log','warped_planks','white_terracotta','cyan_wool','prismarine_bricks')
]

def build(k,block,mob,box,chest):
    region=list(TOWNS).index(k)
    base,post,roof,wall,cloth,trim=PALETTES[region]
    box(0,0,0,30,0,30,base)
    box(0,1,0,30,8,30,'air')
    for j in (12,18):
        box(j,0,0,j,0,30,trim)
        box(0,0,j,30,0,j,trim)
    for x,z in ((6,6),(24,6),(6,24),(24,24)):
        facing=1 if z==6 else -1
        box(x-4,0,z-3,x+4,0,z+3,'dark_oak_planks')
        for dx in (-4,4):
            box(x+dx,1,z-3,x+dx,4,z+3,wall)
            box(x+dx,2,z-1,x+dx,3,z+1,'glass')
            for dz in (-3,3):box(x+dx,1,z+dz,x+dx,4,z+dz,post)
        back=z-3*facing
        box(x-3,1,back,x+3,4,back,wall)
        box(x-2,2,back,x+2,3,back,'glass')
        for dx in (-2,2):
            box(x+dx,1,z+3*facing,x+dx,4,z+3*facing,post)
            block(x+dx,1,z+4*facing,'chiseled_stone_bricks')
            block(x+dx,2,z+4*facing,'lantern')
        # Upturned eaves, ridge caps and striped valance.
        for h in range(3):
            box(x-5+h,5+h,z-4+h,x+5-h,5+h,z+4-h,roof)
            for dx in (-5+h,5-h):
                for dz in (-4+h,4-h):block(x+dx,6+h,z+dz,roof)
        box(x-4,8,z,x+4,8,z,roof)
        for dx in range(-4,5):
            block(x+dx,4,z+4*facing,cloth if dx%2==0 else 'white_wool')
        block(x,4,z,'shroomlight')
        if z==6:
            for dx in (-2,-1,0,1):block(x+dx,1,z+2,'dark_oak_planks')
            forge=x==24
            block(x-3,1,z,'anvil' if forge else 'crafting_table')
            block(x+3,1,z,'blast_furnace' if forge else 'brewing_stand')
            mob(x,1,z+1,'blacksmith_npc' if forge else 'wuxia_merchant_npc',101+region)
        elif x==6:
            box(x-3,1,z+2,x+3,1,z+2,'bookshelf')
            block(x,1,z,'lectern');block(x-2,1,z,'chest',chest)
        else:
            block(x-2,1,z,'smoker');block(x+2,1,z,'cauldron')
            box(x-1,1,z+1,x+1,1,z+1,'oak_slab')
            block(x,1,z-1,'crafting_table')
    for j in (1,29):
        for x in (12,18):
            box(x,1,j,x,4,j,post);block(x,5,j,roof);block(x,6,j,'lantern')
        box(11,4,j,19,4,j,roof);box(13,5,j,17,5,j,roof)
        box(14,3,j,16,3,j,cloth)
    box(13,1,13,17,1,17,trim)
    box(14,1,14,16,1,16,'water')
    for x in (13,17):
        for z in (13,17):
            box(x,1,z,x,2,z,post);block(x,3,z,'lantern')
    for x in (3,27):
        if region==0:
            box(x,1,15,x,4,15,'cherry_log')
            box(x-2,4,13,x+2,5,17,'cherry_leaves');box(x-1,6,14,x+1,6,16,'cherry_leaves')
        elif region==1:
            for h in range(3):
                box(x-2+h,1+h*2,13+h,x+2-h,2+h*2,17-h,'spruce_leaves')
            box(x,1,15,x,5,15,'spruce_log');block(x,7,15,'snow_block')
        elif region==2:
            box(x-1,0,13,x+1,0,17,'sand')
            for z in (13,15,17):box(x,1,z,x,3 if z==15 else 2,z,'cactus')
        elif region==3:
            box(x-1,0,13,x+1,0,17,'moss_block')
            for z in range(13,18):box(x,1,z,x,3+z%4,z,'bamboo')
        else:
            box(x-1,1,13,x+1,1,17,'barrel')
            box(x,2,14,x,2,16,'hay_block');block(x,3,15,'lantern')
