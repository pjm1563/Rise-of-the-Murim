from regions import D, data, put, w, pool, nbt, gzip, json
from math import hypot, sin, cos

SITES=[
    ('millennial_cavern','천년 동굴','forest plains meadow wuxia_rpg:central_plains',21,23),
    ('golden_vault','황금 유적','desert badlands eroded_badlands wuxia_rpg:demonic_wastes',22,None),
    ('north_sanctuary','북해 성지','snowy_beach snowy_slopes frozen_peaks snowy_plains wuxia_rpg:north_sea_ice',22,None),
    ('cloud_range','운무 산맥','windswept_hills jagged_peaks meadow stony_peaks wuxia_rpg:volcanic_peaks',24,None),
    ('venom_grove','맹독 수림','dark_forest swamp jungle bamboo_jungle mangrove_swamp',19,None),
    ('wudang_summit','무당 봉우리','meadow windswept_forest windswept_hills forest',24,None),
    ('orchard_hamlet','들꽃마을','plains sunflower_plains meadow',23,None),
    ('jianghu_fortress','강호성','plains sunflower_plains savanna wuxia_rpg:central_plains',24,None)
]
class Site:
    def __init__(self,i):
        self.blocks={};self.entities=[];self.i=i
        self.name=SITES[i][0]
    def b(self,x,y,z,key,tag=None):
        assert 0<=x<=46 and 0<=z<=46 and 0<=y<=77,(self.name,x,y,z)
        self.blocks[x,y,z]=(key,tag)
    def box(self,x,y,z,X,Y,Z,key):
        for a in range(x,X+1):
            for c in range(z,Z+1):
                for h in range(y,Y+1):self.b(a,h,c,key)
    def mob(self,x,y,z,kind='training_dummy',school=0,name=None,**extra):
        tag=dict(id=w(kind) if ':' not in kind else kind,School=school,PersistenceRequired=1,**extra)
        if name:tag.update(CustomName=json.dumps(dict(text=name,color='gold'),ensure_ascii=False),CustomNameVisible=1)
        self.entities.append(dict(pos=[x+.5,float(y),z+.5],blockPos=[x,y,z],nbt=tag))
    def chest(self,x,y,z):
        self.b(x,y,z,'chest',dict(id='minecraft:chest',LootTable=w('chests/'+self.name)))
    def relic(self,x,y,z):
        self.b(x,y,z,w('sect_altar_block')+'@'+str(13+self.i))
        self.chest(x+2,y,z)
        if self.i in (0,1,3,4,5):self.mob(x,y+1,z,'training_dummy',210+self.i,Invisible=1,NoGravity=1,Silent=1)
    def hall(self,x,y,z,r,ice=False):
        post,shell,trim,base=('warped_stem','prismarine_bricks','blue_ice','quartz_bricks') if ice else ('mangrove_log','deepslate_tiles','polished_blackstone','dark_oak_planks')
        self.box(x-r,y,z-r,x+r,y,z+r,base)
        for a in (-r,r):
            for c in (-r,r):
                self.box(x+a,y+1,z+c,x+a,y+5,z+c,post)
                self.b(x+a,y+4,z+c-(1 if c>0 else -1),'sea_lantern' if ice else 'shroomlight')
        for h in range(r+1):
            k=r+1-h
            self.box(x-k,y+6+h,z-k,x+k,y+6+h,z+k,shell)
            for a in (-k,k):
                for c in (-k,k):self.b(x+a,y+7+h,z+c,trim)
        self.box(x-1,y+7+r,z,x+1,y+7+r,z,trim);self.b(x,y+8+r,z,'gold_block' if ice else 'gilded_blackstone')
    def tree(self,x,y,z,h,poison=False):
        self.box(x,y,z,x,y+h,z,'dark_oak_log' if poison else 'bamboo')
        if not poison:return
        for dx in range(-3,4):
            for dz in range(-3,4):
                if dx*dx+dz*dz>11:continue
                for dh in range(1,3 if dx*dx+dz*dz>4 else 4):
                    self.b(x+dx,y+h+dh,z+dz,'purple_stained_glass' if (dx*7+dz*3+dh)%9==1 else 'dark_oak_leaves')
        self.b(x+1,y,z,'shroomlight');self.b(x+1,y+1,z,'red_mushroom')
    def stairs(self,x,y,z,n):
        for i in range(n):
            self.box(x-1,y-i,z+i,x+1,y-i,z+i,'stone_bricks')
            self.box(x-1,y+1-i,z+i,x+1,y+4-i,z+i,'air')
    def tower(self,x,z,r,levels,stone):
        b=self.b;box=self.box
        for level in range(levels):
            y=level*6;k=max(2,r-level//2)
            box(x-k,y,z-k,x+k,y,z+k,'dark_oak_planks')
            box(x-k+1,y+1,z-k+1,x+k-1,y+5,z+k-1,'air')
            for side in (-1,1):
                for a in range(-k,k+1):
                    for h in range(1,6):
                        frame=abs(a)==k or abs(a)==2 or h==5
                        block='mangrove_log' if frame else 'spruce_planks' if h==1 else 'yellow_stained_glass' if h in (2,3) and a%2 else 'calcite'
                        b(x+a,y+h,z+side*k,block)
                        b(x+side*k,y+h,z+a,block)
                    b(x+a,y+5,z+side*(k+1),stone)
                    b(x+side*(k+1),y+5,z+a,stone)
                for t in (-1,1):
                    b(x+side*(k+1),y+5,z+t*(k+1),stone)
                    b(x+side*(k+1),y+6,z+t*(k+1),'polished_blackstone')
                    b(x+side*(k+1),y+4,z+t*(k+1),'shroomlight')
                    b(x+side*(k+1),y+3,z+t*(k+1),'red_wool')
            box(x-1,y+1,z+k,x+1,y+3,z+k,'air')
            b(x+1,y+4,z,'shroomlight')
            if level>0:
                box(x-1,y,z+k,x+1,y,z+k+1,'dark_oak_planks')
                box(x-1,y+1,z+k+1,x+1,y+1,z+k+1,'dark_oak_fence')
                b(x,y,z-1,'air')
            if level+1<levels:
                box(x,y+1,z-2,x,y+5,z-2,'stripped_spruce_log')
                for h in range(1,7):b(x,y+h,z-1,'ladder@south')
            if level>0:b(x,y,z-1,'ladder@south');b(x,y,z-2,'stripped_spruce_log')
        y=levels*6
        for j in range(k+1):
            l=k-j
            box(x-l,y+j,z-l,x+l,y+j,z+l,stone)
            for a in (-l,l):
                for t in (-l,l):b(x+a,y+j+1,z+t,'polished_blackstone')
        box(x,y+k+1,z,x,y+k+2,z,'gold_block')
        b(x,y+k+3,z,'lightning_rod')
    def make(self):
        i=self.i;b=self.b;box=self.box
        if i==0:
            for x in range(47):
                for z in range(47):
                    r=hypot(x-23,z-23)
                    if r>22:continue
                    h=max(4,round(19-r*.51+2*sin(x)+cos(z)))
                    for y in range(h+1):
                        tile='tuff' if (x+y+z)%4 else 'deepslate'
                        if 0<y<h and r<20:tile='air'
                        if r>=20 and (x*7+z*5+y)%17==0:tile='sea_lantern' if y%2 else 'cyan_stained_glass'
                        b(x,y,z,tile)
                    if r<9:b(x,0,z,'polished_deepslate')
                    if r>14 and r<19 and (x+7*z)%9==0:
                        box(x,1,z,x,3+(x%3),z,'cyan_stained_glass');b(x,2,z,'sea_lantern')
            self.stairs(23,5,37,6)
            box(21,1,40,25,6,46,'air')
            for step in range(14):
                z=32+step
                box(22,step+1,z,24,step+1,z,'stone_bricks')
                box(22,step+2,z,24,step+5,z,'air')
            box(22,15,45,24,52,45,'air')
            for dx in (-1,0,1):
                box(23+dx,15,46,23+dx,52,46,'stone_bricks')
                box(23+dx,15,45,23+dx,52,45,'ladder')
            box(21,1,21,25,1,25,'polished_blackstone_bricks')
            box(22,2,22,24,3,24,'chiseled_polished_blackstone')
            b(23,3,23,'cauldron');b(23,2,24,w('alchemy_furnace_block'))
            b(22,2,24,'furnace');b(24,2,24,'blast_furnace')
            for side in (-1,1):
                for step in range(4):b(23+side*(2+step%2),2+step,23,'oxidized_copper')
                b(23+side*2,5,24,'gilded_blackstone')
            for side in (-1,1):
                b(23+side*2,5,25,'oxidized_copper')
                b(23+side*2,5,26,'polished_blackstone_wall')
                b(23+side*2,6,24,'lightning_rod')
                b(23+side*2,5,23,'shroomlight')
            for x in (18,23,28):
                box(x-1,1,28,x+1,1,29,'cyan_carpet');b(x,1,27,'lectern')
            self.relic(23,1,31)
        elif i==1:
            box(6,0,1,40,0,45,'smooth_sandstone');box(7,1,2,39,9,44,'air')
            for z in range(6,44,6):
                for x in (9,15,31,37):
                    h=5+(x*5+z*3)%7
                    box(x-1,1,z-1,x+1,h,z+1,'cut_sandstone')
                    box(x-2,h,z-2,x+2,h+1,z+2,'chiseled_sandstone')
                    for j in range(2,h,3):
                        b(x,j,z+1,'glowstone');b(x,j+1,z+1,'chiseled_sandstone')
                    if h>8:box(15,h,z,31,h,z,'sandstone')
            for x in (18,28):box(x,0,4,x,0,44,'yellow_glazed_terracotta')
            for x in range(10,37):
                for z in range(5,42):
                    if (x*97+z*31)%41==0:b(x,1,z,'sandstone_slab')
            box(19,1,4,27,1,11,'chiseled_sandstone');box(21,2,5,25,2,9,'gilded_blackstone')
            self.relic(23,3,8)
            box(22,1,22,24,4,24,'air')
            self.mob(23,1,23,'scarlet_regent')
            self.mob(20,2,10,'sect_master_npc',10,'벽력당 장문인')
        elif i==2:
            for x in range(47):
                for z in range(47):
                    r=max(abs(x-23),abs(z-23))
                    h=13 if r<=19 else 3+((x*3+z*5)%9)
                    box(x,0,z,x,h,z,'packed_ice' if x%4 else 'blue_ice')
                    b(x,h,z,'snow_block')
            box(4,14,4,42,23,42,'air')
            for x,z in [(10,10),(36,10),(10,33),(36,33)]:
                self.hall(x,13,z,4,True);self.hall(x,23,z,3,True)
            self.hall(23,13,10,5,True)
            box(14,13,17,32,13,29,'quartz_bricks')
            for x in (16,20,26,30):
                for z in (20,25):
                    self.mob(x,14,z,'training_dummy',203,'빙궁 검수',HandItems=[dict(id=w('glacier_dragon_sword'),count=1),{}])
            self.mob(20,14,11,'sect_master_npc',11,'모용세가 가주')
            self.mob(26,14,11,'sect_master_npc',5,'빙궁주')
            self.relic(23,14,13)
            self.mob(23,14,23,'frost_warden')
            self.stairs(23,13,33,13)
        elif i in (3,5):
            nodes=[(8,8,33,7),(38,8,38,7),(38,38,32,7),(8,38,25,7)] if i==3 else [(23,22,21,19)]
            for x,z,h,r in nodes:
                for dx in range(-r,r+1):
                    for dz in range(-r,r+1):
                        d=hypot(dx,dz)
                        if d>r:continue
                        top=h if d<=r-1 else h-1-(dx+dz)%5
                        box(x+dx,0,z+dz,x+dx,top,z+dz,'stone' if (dx+3*dz)%4 else 'andesite')
                        b(x+dx,top,z+dz,'grass_block')
                self.hall(x,h,z if i==3 else z-10,3 if i==3 else 5)
            if i==3:
                for a,c in zip(nodes,nodes[1:]):
                    for n in range(4,27):
                        x=a[0]+(c[0]-a[0])*n//30;z=a[1]+(c[1]-a[1])*n//30
                        y=round(a[2]+(c[2]-a[2])*n/30-2*sin(n/30*3.14159))
                        for d in (-1,0,1):
                            xx=x+(d if a[0]==c[0] else 0);zz=z+(d if a[1]==c[1] else 0)
                            b(xx,y,zz,'spruce_planks');box(xx,y+1,zz,xx,y+3,zz,'air')
                            if d:b(xx,y+1,zz,'dark_oak_fence')
                box(7,1,45,9,28,46,'air')
                box(8,25,42,8,25,44,'spruce_planks')
                box(8,26,42,8,28,45,'air')
                for n in range(25):
                    b(8,n+1,44,'stone_bricks');b(8,n+1,45,'ladder@south')
                self.relic(8,34,10)
                self.mob(38,39,8,'sect_master_npc',12,'천음사 방장')
            else:
                for dx in range(-9,10):
                    for dz in range(-9,10):
                        if hypot(dx,dz)>9:continue
                        white=dx<0
                        if hypot(dx,dz-4.5)<4.5:white=hypot(dx,dz-4.5)>1.55
                        if hypot(dx,dz+4.5)<4.5:white=hypot(dx,dz+4.5)<1.55
                        b(23+dx,21,25+dz,'smooth_quartz' if white else 'polished_blackstone')
                for x in (10,11,35,36):
                    for z in range(14,32,2):self.tree(x,22,z,4+(x*z)%8)
                self.mob(23,22,13,'sect_master_npc',9,'무당파 장문인')
                self.relic(23,22,16)
                box(22,1,42,24,25,45,'air')
                for y in range(1,23):
                    b(23,y,41,'stone_bricks');b(23,y,42,'ladder@south')
        elif i==4:
            box(0,0,0,46,0,46,'moss_block');box(1,1,1,45,9,45,'air')
            for x in range(4,44,6):
                for z in range(4,44,6):
                    if hypot(x-23,z-23)<10:continue
                    self.tree(x,1,z,5+(x+z)%5,True)
                    if z%4==0:box(x-2,1,z+2,x+2,1,z+2,'dark_oak_log');b(x,2,z+2,'shroomlight')
            for x in range(15,32):
                for z in range(15,32):
                    if hypot(x-23,z-23)<7:
                        b(x,0,z,'dark_prismarine');b(x,1,z,'water')
                        if (x*3+z)%17==0:b(x,2,z,'lily_pad')
            box(14,0,14,32,0,14,'dark_oak_log')
            for n in range(4):
                for x,z in [(14+n,26+n),(28+n,14+n)]:b(x,1,z,'shroomlight');b(x,2,z,'brown_mushroom')
            self.mob(23,2,23,'black_water_serpent')
            self.relic(23,1,32)
        elif i==6:
            box(0,0,0,46,0,46,'grass_block');box(1,1,1,45,9,45,'air')
            box(21,0,0,25,0,46,'dirt_path');box(0,0,21,46,0,25,'dirt_path')
            for x,z in [(9,11),(35,9),(12,35),(23,9)]:
                church=x==23
                h=9 if church else 4
                for d in (-4,4):
                    box(x+d,1,z-3,x+d,h,z+3,'cobblestone' if church else 'oak_planks')
                    box(x-4,1,z+d,x+4,h,z+d,'cobblestone')
                    for side in (-4,4):box(x+d,1,z+side,x+d,h,z+side,'oak_log')
                    box(x+d,2,z-1,x+d,3,z+1,'glass_pane')
                for k in range(6):box(x-5+k,h+1+k,z-5,x+5-k,h+1+k,z+5,'spruce_planks')
                box(x-1,1,z+4,x+1,3,z+4,'air')
                b(x,3,z,'lantern');b(x+2,1,z,'crafting_table')
                if church:b(x,1,z,'bell')
                self.mob(x-1,1,z,'minecraft:villager')
            for x in range(28,42):
                for z in range(28,42):
                    if x%6==0:b(x,0,z,'water')
                    else:b(x,0,z,'farmland');b(x,1,z,'wheat')
            self.relic(23,1,19)
        else:
            box(0,0,0,46,0,46,'stone_bricks');box(0,1,0,46,13,46,'air')
            for x in (0,45):
                box(x,1,0,x+1,6,46,'deepslate_bricks')
                box(0,1,x,46,6,x+1,'deepslate_bricks')
                for j in range(0,47,2):
                    b(x,7,j,'stone_bricks');b(j,7,x,'stone_bricks')
            for x in (5,41):
                for z in (5,41):
                    box(x-2,1,z-2,x+2,7,z+2,'stone_bricks')
                    self.hall(x,7,z,3)
            box(20,1,44,26,5,46,'air')
            self.tower(23,9,6,5,'deepslate_tiles')
            for x,floors,roof in [(10,3,'dark_prismarine'),(36,4,'deepslate_tiles')]:
                self.tower(x,16,4,floors,roof)
                lo,hi=(14,17) if x==10 else (29,32)
                box(lo,6,13,hi,6,15,'spruce_planks')
                box(lo,7,13,hi,7,13,'dark_oak_fence')
                box(lo,7,15,hi,7,15,'dark_oak_fence')
                for u in (lo,hi):box(u,7,14,u,9,14,'air')
                for dx in (-3,3):
                    box(x+dx,1,30,x+dx,3,30,'dark_oak_fence');b(x+dx,4,30,'lantern')
            for z in (19,26,32,39):
                for x in (20,26):
                    box(x,1,z,x,3,z,'mangrove_log')
                    b(x,4,z,'shroomlight');b(x,5,z,'deepslate_tiles')
            box(21,0,16,25,0,45,'polished_andesite')
            box(20,6,44,26,7,46,'dark_oak_planks')
            box(19,8,43,27,8,46,'dark_prismarine')
            box(21,9,44,25,9,45,'dark_prismarine')
            for x in (21,25):b(x,5,44,'shroomlight')
            for x in (10,36):
                box(x-5,0,23,x+5,0,31,'polished_andesite')
                for d in (-2,2):self.mob(x+d,1,27)
            for n,x in enumerate((11,17,29,35)):
                box(x-2,1,36,x+2,1,36,'spruce_planks')
                for d in (-2,2):box(x+d,1,35,x+d,3,35,'oak_fence')
                box(x-2,4,33,x+2,4,37,['red_wool','yellow_wool','cyan_wool','green_wool'][n])
                self.mob(x,1,35,'wuxia_merchant_npc',101+n)
                self.mob(x,1,38,'minecraft:villager')
                b(x,3,35,'shroomlight')
            self.mob(20,1,11,'blacksmith_npc',101)
            self.mob(26,1,11,'sect_master_npc',4,'사천당가 가주')
            self.relic(23,1,18)
    def serialize(self):
        states={};palette=[];rows=[]
        for pos,(name,tag) in sorted(self.blocks.items(),key=lambda r:(r[0][1],r[0][2],r[0][0])):
            if name not in states:
                states[name]=len(palette)
                key,*prop=name.split('@')
                entry=dict(Name=key if ':' in key else 'minecraft:'+key)
                if prop:entry['Properties']={('school' if prop[0].isdigit() else 'facing'):prop[0]}
                if key.endswith('_leaves'):entry['Properties']=dict(persistent='true')
                if key=='wheat':entry['Properties']=dict(age='7')
                if key=='farmland':entry['Properties']=dict(moisture='7')
                palette.append(entry)
            row=dict(pos=list(pos),state=states[name])
            if tag:row['nbt']=tag
            rows.append(row)
        obj=dict(DataVersion=3955,size=[47,max(p[1] for p in self.blocks)+1,47],blocks=rows,palette=palette,entities=self.entities)
        return gzip.compress(bytes([10,0,0])+nbt(obj)[1],compresslevel=9,mtime=0)

def generate():
    for i,(key,label,biomes,spacing,depth) in enumerate(SITES):
        s=Site(i);s.make()
        put(D/('structure/'+key+'.nbt'),s.serialize())
        data('tags/worldgen/biome/'+key,dict(values=[k if ':' in k else 'minecraft:'+k for k in biomes.split()]))
        data('tags/worldgen/structure/'+key,dict(values=[w(key)]))
        st=dict(biomes='#'+w(key),start_pool=w(key),step='surface_structures',terrain_adaptation='beard_thin',spawn_overrides={})
        if depth is not None:
            st.update(type='minecraft:jigsaw',size=1,start_height={'absolute':depth},max_distance_from_center=48,
                      step='underground_structures',terrain_adaptation='none',use_expansion_hack=False)
        else:st.update(type=w('sect_jigsaw'),min_y=63,max_y=224,slope=15 if i in (2,3,5) else 6)
        data('worldgen/structure/'+key,st)
        data('worldgen/structure_set/'+key,dict(structures=[dict(structure=w(key),weight=1)],
            placement=dict(type='minecraft:random_spread',spacing=spacing,separation=spacing//2,salt=873312+i)))
        data('worldgen/template_pool/'+key,dict(name=w(key),fallback='minecraft:empty',elements=[dict(weight=1,element=dict(
            element_type='minecraft:single_pool_element',projection='rigid',processors='minecraft:empty',location=w(key)))]))
        reward=['restoration_pill','sword_flight_manual','glacial_pill','step_swiftness_manual','viper_venom_sac','tao_manual','wound_ointment','gold_tael'][i]
        data('loot_table/chests/'+key,dict(type='minecraft:chest',pools=[pool(reward),pool('silver_tael',1,4)]))

if __name__=='__main__':generate()
