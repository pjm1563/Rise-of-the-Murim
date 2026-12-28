# Distinct patterns with vanilla materials. Do not overlap the vanilla sword recipes.
MATERIALS={'P':'#planks','S':'stick','I':'iron_ingot','N':'iron_nugget','T':'string',
           'L':'leather','F':'feather','R':'redstone','A':'paper','C':'copper_ingot','G':'gold_nugget',
           'B':'blaze_powder','W':'snowball','U':'gunpowder','H':'honeycomb','E':'ender_pearl'}
RECIPES={
    'wooden_sword':['  P',' P ','ST '],
    'iron_wuxia_sword':['  I',' I ','SL '],
    'broad_saber':[' II',' II','S  '],
    'traveler_staff':['  S',' S ','ST '],
    'white_flower_spear':['  I',' ST','S  '],
    'iron_knuckle':['NNN','ILI'],
    'flying_dart':['  N',' N ','F  '],
    'thunder_talisman':[' R ','CAC',' T '],
    'ward_talisman':[' G ','TAT',' R '],
    'dagger':[' I','NS'],
    'shuriken':[' N ','NIN',' N '],
    'fire_talisman':[' B ','TAT',' R '],
    'ice_talisman':[' W ','TAT',' R '],
    'lightning_talisman':[' C ','TAT',' R '],
    'binding_talisman':[' E ','TAT',' R '],
    'detonation_talisman':[' U ','TAT',' R '],
    'healing_talisman':[' H ','TAT',' R ']
}

def generate(data):
    for item,pattern in RECIPES.items():
        name='wuxia_rpg:'+item
        key={}
        for c in sorted(set(''.join(pattern))-{' '}):
            value=MATERIALS[c]
            key[c]={'tag' if value.startswith('#') else 'item':'minecraft:'+value.lstrip('#')}
        data('recipe/'+item,dict(type='minecraft:crafting_shaped',category='equipment',key=key,
             pattern=pattern,result=dict(id=name,count=1)))
        material='paper' if 'A' in key else 'stick' if 'S' in key else 'iron_nugget'
        data('advancement/recipes/'+item,dict(parent='minecraft:recipes/root',rewards=dict(recipes=[name]),
             criteria=dict(material=dict(trigger='minecraft:inventory_changed',
             conditions=dict(items=[dict(items='minecraft:'+material)])))))
