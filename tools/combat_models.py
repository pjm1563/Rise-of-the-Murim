from pathlib import Path
import json,struct,zlib,copy
from export_models import A,BASE,resolve
data=BASE/'data/wuxia_rpg'
def write(p,v):
    p.parent.mkdir(parents=True,exist_ok=True)
    p.write_text(json.dumps(v,ensure_ascii=False,separators=(',',':'))+'\n',encoding='utf8',newline='\n')
def read(p):return json.loads(p.read_text('utf8'))
def box(name,x,y,z,w,h,d,i,angle=0):
    u,v=i%4*4,i//4*4
    e={'name':name,'from':[round(a-b/2,3) for a,b in zip((x,y,z),(w,h,d))],'to':[round(a+b/2,3) for a,b in zip((x,y,z),(w,h,d))],
       'faces':{f:{'texture':'#0','uv':[u,v,u+4,v+4]} for f in 'north south east west up down'.split()}}
    if angle:e['rotation']={'axis':'z','origin':[8,8,8],'angle':angle}
    parts.append(e)
def chunk(k,b):return struct.pack('>I',len(b))+k+b+struct.pack('>I',zlib.crc32(k+b))
def palette(key):
    colors='35292b 864533 c98238 ffc857 1d4848 348576 7fcdb7 c3fff0 353547 717988 c6dbe5 f3f6f2 994135 c07545 e3b475 ffe3b1'.split()
    scan=bytearray()
    for y in range(16):
        scan.append(0)
        for x in range(16):
            for c in bytes.fromhex(colors[y//4*4+x//4]):scan.append(max(0,min(255,c+((x*17+y*7)%15)-7)))
            scan.append(255)
    (A/'textures/item'/f'{key}.png').write_bytes(b'\x89PNG\r\n\x1a\n'+chunk(b'IHDR',struct.pack('>2I5B',16,16,8,6,0,0,0))+chunk(b'IDAT',zlib.compress(scan))+chunk(b'IEND',b''))
def transform(rot,offset,size):return {'rotation':rot,'translation':offset,'scale':[size]*3}
items={
'war_fan':('sword','비취 철선','Jade War Fan','우클릭 질풍 · 웅크리고 우클릭 방어','iron_ingot paper feather'),
'chain_whip':('staff','구절 사슬편','Nine Link Whip','연속 타격 · 마무리로 끌어당김','chain iron_ingot leather'),
'dumpling':('pill','고기만두','Dumpling','포만감과 기혈 회복','wheat cooked_porkchop'),
'jerky':('pill','훈제 육포','Jerky','포만감과 내공 회복','cooked_beef sugar'),
'rice_wine':('pill','죽엽주','Bamboo Wine','내공 회복 · 해독','glass_bottle bamboo honey_bottle')}
rows=dict(x.split('\t') for x in (BASE/'catalog.tsv').read_text('utf8').splitlines())
for key,(kind,ko,en,tip,recipe) in items.items():
    rows[key]=kind
    parts=[]
    if key=='war_fan':
        for i,r in enumerate([-45,-22.5,0,22.5,45]):
            box('jade_leaf_'+str(i),8,12.3,8+.09*i,3.45,6.7,.25,4+i%3,r)
            box('gilt_edge_'+str(i),8,15.83,8+.09*i,3.55,.42,.32,3,r)
            box('rib_'+str(i),8,11.8,7.75,.28,8.55,.32,2,r)
        box('grip',8,5.8,8,1.15,5.6,1.1,0);box('pivot',8,8,8,1.8,1.6,1.5,3)
    elif key=='chain_whip':
        box('grip',8,7.7,8,1.2,6,1.2,0)
        for i in range(4):box('wrap'+str(i),8,5+i*1.8,8,1.44,.4,1.44,2)
        for i in range(10):
            x=8+min(i+1,4);y=11.35+[0,.5,.45,-.4,-1.6,-2.8,-4,-5.2,-6.4,-7.6][i]
            box('chain_'+str(i),x,y,8,1.26 if i%2 else .67,1.45,1.26 if i%2==0 else .67,9+i%2)
        box('weight',12,2.4,8,1.68,1.7,1.68,3);box('point',12,1,8,.7,1.1,.7,10)
    elif key=='rice_wine':
        for i,(y,w,h,c) in enumerate([(3,5,1,0),(5.25,7,3.5,2),(7.5,5.5,1,14),(8.6,3.75,1.2,12),(10.3,5.4,2.3,2),(12,3.4,1.1,3),(13,2.6,1,12),(14,2,1,0)]):
            box('gourd_'+str(i),8,y,8,w,h,w,c)
        box('tag',10.4,7.4,5.25,1.4,3,.36,12)
    elif key=='dumpling':
        box('base',8,6,8,10,3,5,14);box('dough',8,7.7,8,8,2.4,6,15)
        for i in range(7):box('pleat'+str(i),4.1+i*1.3,8.3+(3-abs(i-3))*.48,8,1.18,2.45,3.7,15-i%2)
    else:
        for i in range(4):
            box('strip'+str(i),8,6+i*1.3,8+i%2*.45,10-i%3,1.4,3.5,12+i%2)
            box('marble'+str(i),6+i,6+i*1.3,6.2+i%2*.45,2,.32,.2,14)
    palette(key)
    display={'gui':transform([22.5,-22.5,0],[0,0,0],.88),'ground':transform([0,0,0],[0,3,0],.55)}
    write(A/f'models/item/{key}.json',{'texture_size':[16,16],'textures':{'0':'wuxia_rpg:item/'+key,'particle':'#0'},'gui_light':'side','display':display,'elements':parts})
    write(data/f'recipe/{key}.json',{'type':'minecraft:crafting_shapeless','ingredients':[{'item':'minecraft:'+i} for i in recipe.split()],'result':{'id':'wuxia_rpg:'+key}})
    write(data/f'advancement/recipes/{key}.json',{'criteria':{'start':{'trigger':'minecraft:tick'}},'rewards':{'recipes':['wuxia_rpg:'+key]}})
(BASE/'catalog.tsv').write_text(''.join(k+'\t'+v+'\n' for k,v in rows.items()),encoding='utf8',newline='\n')
for loc in ['ko_kr','en_us']:
    p=A/f'lang/{loc}.json';s=read(p)
    for k,(_,ko,en,tip,_) in items.items():
        s['item.wuxia_rpg.'+k]=ko if loc=='ko_kr' else en
        s['tip.wuxia_rpg.'+k]=tip if loc=='ko_kr' else en
    s['key.wuxia_rpg.evade']='회피 보법' if loc=='ko_kr' else 'Evasive step'
    write(p,s)
grips={
'sword':([31,90,0],[0,.3,0],1.03,[-16,-71,6],[0,-.3,-.95],.87),
'saber':([36,90,0],[0,.4,0],1.04,[-13,-68,7],[0,-.4,-1],.88),
'dual':([33,90,0],[0,.3,0],1,[-8,-64,6],[0,-.6,-1.2],.87),
'fist':([-90,0,0],[0,-1.1,2],.94,[-76,0,0],[0,-.45,-2],.94),
'spear':([18,90,0],[0,-1,1],1.4,[-52,-67,15],[.2,1,-1.6],1.08),
'dagger':([24,90,0],[0,2.5,-1],1,[-9,-53,12],[0,3.6,-.7],.97),
'talisman':([23,0,0],[0,1.8,-2.55],.64,[0,-9,1],[-.6,5.5,-.8],.7),
'star':([10,15,28],[0,1,-1],.68,[-8,-22,32],[0,4.3,-1.1],.64),
'fan':([42,0,0],[0,1,-1],.92,[-5,-24,8],[-.3,4.7,-1.6],.78),
'whip':([66,0,0],[0,.3,0],1,[0,8,11],[-2.3,4.25,-.9],.83),
'pill':([58,5,0],[0,1.4,-.8],.48,[12,-8,0],[0,0,0],.5),
'drink':([54,0,0],[0,.6,-.6],.8,[0,-8,0],[0,0,0],.76),
'food':([57,8,0],[0,1,-.5],.7,[15,-9,0],[0,0,0],.7)}
tags={}
for k,kind in rows.items():
    group={'twin_swords':'dual','war_fan':'fan','chain_whip':'whip','dagger':'dagger','venom_dagger':'dagger','rice_wine':'drink','enlightenment_tea':'drink','immortal_elixir':'drink','dumpling':'food','jerky':'food','immortal_peach':'food'}.get(k,{'sigil':'talisman','staff':'spear','dart':'star'}.get(kind,kind))
    if group not in grips:continue
    if kind!='pill':tags.setdefault(group,[]).append('wuxia_rpg:'+k)
    p=A/f'models/item/{k}.json';raw=read(p);m=resolve('wuxia_rpg:item/'+k);d=m['display']
    a,b,c,r,t,l=grips[group]
    for hand in ('right','left'):
        d['thirdperson_'+hand+'hand']=transform(a,b,c)
        d['firstperson_'+hand+'hand']=transform(r,t,l)
    raw['display']=d
    if group=='dual':
        single=copy.deepcopy(m)
        single['elements']=single['elements'][:15]
        for e in single['elements']:
            for side in ('from','to'):e[side][0]=round(e[side][0]+2.35,3)
            if 'rotation' in e:e['rotation']['origin'][0]+=2.35
        path=A/'models/hand/twin.json'
        if path.exists():single=read(path);single['display']=copy.deepcopy(d)
        write(path,single)
        raw['elements']=[]
        for sign in (1,-1):
            for e in copy.deepcopy(single['elements']):
                e['name']+=str(sign)
                for side in ('from','to'):e[side][2]+=sign*.62
                e['rotation']={'axis':'z','origin':[8,11,8],'angle':sign*45}
                raw['elements'].append(e)
        d['gui']=transform([0,0,0],[0,-2,0],.82)
    if group=='whip':
        for phase,span in enumerate((1.12,2.18),1):
            stretched=copy.deepcopy(raw)
            parts=stretched['elements'][:5]
            stretched['display']=copy.deepcopy(d)
            for hand in ('right','left'):
                pose=transform([-88,0,0],[0,0,-1],1)
                pose['scale'][1]=span
                stretched['display']['thirdperson_'+hand+'hand']=pose
                stretched['display']['firstperson_'+hand+'hand']=transform([-76,-15,13],[-1,3,-2],1)
            import math
            for i in range(19):
                x=8+(2 if phase==1 else .78)*math.sin(i*.39)
                box('link_'+str(i),x,10.95+i,8,1 if i%2 else .62,1.12,.6 if i%2 else 1,9+i%2)
            box('clasp',x,30,8,1.25,1.1,1.25,3)
            box('piercer',x,31,8,.65,.9,.65,10)
            write(A/f'models/hand/whip_{phase}.json',stretched)
    write(p,raw)
for group,ids in tags.items():
    write(data/f'tags/item/combat/{group}.json',{'values':ids})
write(data/'tags/item/combat_weapons.json',{'values':['#wuxia_rpg:combat/'+g for g in tags]})
print({k:len(v) for k,v in tags.items()})
