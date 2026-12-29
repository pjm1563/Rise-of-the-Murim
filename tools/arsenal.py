from regions import R,A,put,data,pool,w,json
from collection import part,sheet,pose,COLORS
from export_models import resolve
from math import sin
import struct,zlib

ITEMS=[
 ('black_iron_greatsword','sword','현철중검','Black Iron Greatsword','양손 횡베기 · 호박빛 충격파','0F1119 222632 424754 ADB6BC 784A2A C88D47 FFC163 635447',' B / B /CSC'),
 ('sundering_sword','sword','벽력파쇄검','Thunderfire Cleaver','벽력당 · 전방 파쇄와 점화','171324 30202B 603041 F29762 813515 CD813A FF5019 A82713',' O /FBF/CSC'),
 ('glacier_dragon_sword','sword','청운빙룡검','Ice Dragon Sword','모용세가 · 빙결 관통 검기','frost',' J / I /GSG'),
 ('brahma_bell','dart','천음범종암기','Celestial Brahma Bell','천음사 · 음파로 잠시 기절','gold',' S /CGC/CIC'),
 ('venom_dagger','dart','독침단검','Viper Fang Dagger','사천당가 · 중독 대상 추가 피해','leaf',' X/VI/ S'),
 ('shadow_dart','dart','비영표','Shadow Darts','은빛 비도 세 발을 부채꼴로 투척','silver',' I /INI/ L '),
 ('soul_launcher','dart','쇄혼침통','Soul Needle Bracer','손목 장착형 · 맹독 삼연침','copper','NNN/CVC/LLL'),
 ('formation_talisman','sigil','진법부','Formation Seal','금빛 결계 · 3회 속박','gold',' GP/PRP/PG '),
 ('thunderstrike_talisman','sigil','뇌격부','Thunderstrike Seal','청뢰 진법 · 2회 낙뢰','3B1528 B84521 E2AF38 FFF298 913E1C FFC14D 69EFFF B31B17',' QR/PPQ/RP '),
 ('crescent_saber','saber','단월도','Crescent Moon Saber','상향 베기 · 적백 월광','272234 774240 B5C1CA FFF8F9 A26431 F3C46B F54B42 A51D2A','  I/ II/GSR'),
 ('flowing_sword','sword','청운연검','Azure Cloud Soft Sword','유연한 청사 검기로 발을 묶는다','white','  Q/ IW/WS '),
 ('twin_swords','sword','비취쌍검','Jade Twin Swords','두 줄기 관통 검기','qingfeng','I I/IWI/S S'),
 ('flash_step_manual','manual','벽력섬공 비급','Flash Step','벽력당 · 돌진 후 전방 폭발','blood',None),
 ('spark_heart_manual','manual','벽력심법 비급','Spark Heart','벽력당 · 불붙은 적에게 추가 피해','meteor',None),
 ('water_will_manual','manual','유수검의 비급','Flowing Water Will','모용세가 · 빙결과 반격','frost',None),
 ('tide_heart_manual','manual','유수심법 비급','Tide Heart','모용세가 · 반격으로 내공 회복','qianzhi',None),
 ('heaven_roar_manual','manual','천음사자후 비급','Heavenly Roar','천음사 · 전방 기절 음파','gold',None),
 ('chant_heart_manual','manual','범음심법 비급','Brahma Chant','천음사 · 초당 내공 2 추가 회복','amber',None),
 ('black_water_fang','material','흑수사 독아','Black Water Fang','독침단검 제작 재료','iron',None),
 ('poison_skill_slab','special','독공 석판','Poison Scripture Slab','암기 계열 · 사용 시 취우독침 비급 획득','leaf',None),
 ('tang_medal','special','사천당가 공훈패','Tang Merit Medal','우클릭 · 공헌도 5 획득','copper',None)
]
MAT=dict(B=w('black_iron_ingot'),X=w('black_water_fang'),V=w('viper_venom_sac'),J=w('frost_jade'),W=w('white_jade'),
         **dict(zip('ISCFOGNLPQR',['minecraft:'+x for x in 'iron_ingot stick copper_ingot blaze_powder obsidian gold_ingot iron_nugget leather paper amethyst_shard redstone'.split()])))

def chunk(s,b):return struct.pack('>I',len(b))+s+b+struct.pack('>I',zlib.crc32(s+b))
def png(path,rows,palette):
    h=len(rows);width=len(rows[0])
    raw=b''.join(bytes(1)+b''.join(bytes.fromhex(palette[c])+b'\xff' if c!='.' else bytes(4) for c in row) for row in rows)
    put(A/'textures'/(path+'.png'),bytes.fromhex('89504e470d0a1a0a')+chunk(b'IHDR',struct.pack('>2I5B',width,h,8,6,0,0,0))+chunk(b'IDAT',zlib.compress(raw,9))+chunk(b'IEND',b''))

def disciple():
    rows=[['.']*64 for i in range(64)]
    def rect(x,y,a,b,c):
        for row in rows[y:y+b]:row[x:x+a]=[c]*a
    rect(0,0,32,16,0);rect(8,10,8,6,1)
    for x in (9,14):rect(x,11,1,2,0)
    rect(8,8,8,1,3);rect(11,8,2,1,4)
    rect(0,16,56,16,2)
    rect(0,27,56,2,3);rect(0,29,16,3,0)
    for i in range(8):rect(20+i,20+i,1,2,3);rect(27-i,20+i,1,1,4)
    rect(40,30,16,2,1)
    png('entity/ice_disciple',rows,['152944','F6D1B3','8DD5E8','24548A','FCFFFF'])

def mesh(i,key):
    parts=[]
    def b(*args):parts.append(part(*args))
    if i in (0,1,2,9,10,11):
        thick=i in (0,1);twin=i==11
        for side in ([-1,1] if twin else [0]):
            x=side*2.35
            def add(n,a,y,z,*args):b(n+str(side),x+a,y,z,*args)
            r=1.66 if thick else 1.1
            add('grip',0,-.8,0,r,7.7 if thick else 6.4,r,0)
            for h in range(4):add('wrap'+str(h),0,h*1.32-3,0,r+.1,.41,r+.13,4 if h%2 else 5,-22.5)
            add('pommel',0,-4.52 if thick else -4,0,r+.6,1.1,r+.6,5)
            add('guard',0,2.95,0,8 if thick else 4 if twin else 5.5,.84,r+.36,4)
            add('gem',0,3.1,0,r,r,r+.71,6,45)
            for s in (-1,1):add('wing'+str(s),s*(3 if thick else 1.53 if twin else 2.4),3.34,0,2.3 if thick else 1.43,.71,r,5,s*22.5)
            if thick:
                add('spine',0,11.45,0,4.34,15.4,1.28,1)
                add('ridge',0,11.4,0,1.24,15,1.46,2)
                for s in (-1,1):
                    add('bevel'+str(s),s*2.23,11.1,0,.44,14.9,.58,2)
                    for k in range(5):
                        add('inlay'+str((s,k)),s*.74,5.5+k*2.42,0,1.87,.38,1.55,6 if i else 5,s*22.5*(-1)**k)
                add('point',0,19.1,0,3,3,1.2,2,45)
                add('tip',0,19.4,0,1.44,1.44,1.26,5,45)
            elif i==10:
                for k in range(12):
                    a=sin(k*.77)*1.13
                    add('silk'+str(k),a,4.1+k*1.4,0,1.15,1.72,.65,2,-22.5 if sin((k+1)*.77)>sin((k-1)*.77) else 22.5)
                    add('edge'+str(k),a-.49,4.1+k*1.4,0,.37,1.72,.7,6)
            elif i==9:
                for k in range(7):
                    a=k*k*.092
                    add('curve'+str(k),a,4.65+k*2.1,0,2.64 if k<6 else 1.85,2.63,.85,2 if k%2 else 3,-22.5 if k>2 else 0)
                    add('edge'+str(k),a-1.22,4.65+k*2.1,0,.46,2.74,.93,6,-22.5 if k>2 else 0)
                add('point',4.45,18.6,0,1.25,2.61,.68,3,-45)
                add('lion',0,3.33,1,2.23,2.12,.89,5)
                for s in [-1,1]:add('eyes'+str(s),.54*s,3.62,1.5,.45,.37,.28,0)
                add('tassel',-1,-6.45,0,1.12,4.55,.5,7,-22.5)
                add('knot',0,-4.56,0,1.46,.8,1.35,6)
            else:
                length=10 if twin else 15
                add('steel',0,3.5+length/2,0,1.54,length,.68,2)
                add('jade',0,3.5+length/2,0,.43,length,.87,6)
                add('tip',0,3.38+length,0,1.1,1.1,.62,3,45)
                for s in [-1,1]:add('edge'+str(s),s*.8,3+length/2,0,.23,length,.52,3)
                if not twin:
                    for k in range(5):add('dragon'+str(k),(-1)**k*.5,5+k*1.34,0,1.1,.54,1,5,45*(-1)**k)
    elif i==3:
        for k in range(6):b('bronze'+str(k),0,2.25-k,0,5+k*.84,1,5+k*.84,5 if k in [0,4] else 2)
        for k in [-1,1]:b('hoop'+str(k),k,4.3,0,.64,3.45,1,4)
        b('crown',0,6,0,2.4,.72,1.2,5);b('clapper',0,-3.43,0,1.96,2,1.96,0)
        for s in (-1,1):b('mantra'+str(s),0,-.52,s*3.88,1.72,1.72,.55,7,45)
    elif i==5:
        for u in [-1,0,1]:
            for k,(y,x,h,c) in enumerate([(-4,1.2,4,0),(-2,2.52,.67,5),(1.44,1.22,6.7,2),(1.55,.34,6.3,3),(5.24,.63,1.8,3)]):
                b('dart'+str((u,k)),u*(2.8+y*.38),y,u*.38,x,h,.51 if k!=3 else .66,c,-22.5*u)
    elif i==6:
        b('leather',0,0,0,7,10,4,0)
        for s in [-1,1]:b('cuff'+str(s),0,s*3.5,0,7.68,1.7,4.44,4)
        for x in [-2,0,2]:
            b('tube'+str(x),x,.21,2.6,1.67,8.49,1.66,2)
            b('rim'+str(x),x,4.18,2.6,1.85,.68,1.9,5)
            b('needle'+str(x),x,5.27,2.6,.43,2.15,.43,6)
        b('trigger',4.12,1,.66,1.14,4,1.43,5)
    elif i>=18:
        if i==18:
            for k in range(9):b('fang'+str(k),k*k*.081-1.73,5-k*1.34,0,4-k*.42,1.68,3-k*.29,0 if k<3 else 1 if k<6 else 2,-22.5 if k<3 else 22.5)
        else:
            b('slab',0,0,0,8,11,1.35,1)
            for x in [-1,1]:
                b('rim'+str(x),x*4,0,0,.66,11,1.86,5);b('cap'+str(x),0,x*5.5,0,8.72,.8,1.87,5)
            for k in range(5):b('script'+str(k),0,3-k*1.51,.78,5-k%2*2,.7,.52,6,0 if k%2==0 else 45)
            if i==20:b('cord',0,-6.87,0,1.55,3.44,.98,7)
    else:
        base=resolve(w('item/'+('binding_talisman' if i in [7,8] else 'plum_rain_manual')))
        parts=base['elements']
        if i in (7,8):
            for k in range(4):b('rune'+str(k),0,k*1.3-2,.87,2.35,.45,.28,7 if i==7 else 6,45*(-1)**k)
        return dict(gui_light='front',texture_size=[16,16],textures={'0':w('item/'+key),'particle':'#0'},elements=parts,display=base['display'])
    long=i in (0,1,2,9,10,11)
    gui=pose([22.5,-22.5,-22.5],.63 if long else 1.06,-3.6 if long else 0,-1.65 if long else 0)
    display=dict(gui=gui,fixed=gui,ground=pose([0,0,45],.42,2))
    for h in ['right','left']:
        display['firstperson_'+h+'hand']=pose([0,-22.5,22.5],.71 if long else .82)
        display['thirdperson_'+h+'hand']=pose([0,-45,0],1 if long else .81)
    return dict(gui_light='front',texture_size=[16,16],textures={'0':w('item/'+key),'particle':'#0'},elements=parts,display=display)

def robes():
    uniforms=[('1A161E','892727','FF6734','FDD184'),('123457','3877B2','C2E6FC','F2FCFF'),('763C17','D88719','FCE16A','FFF9B2')]
    for i,colors in enumerate(uniforms,5):
        a=[['.']*64 for _ in range(32)]
        def stripe(x,y,width,height,c):
            for row in a[y:y+height]:row[x:x+width]=[c]*width
        stripe(0,0,48,12,1)
        stripe(0,9,48,1,2)
        stripe(0,0,16,1,0)
        stripe(16,16,40,16,1)
        stripe(16,27,24,2,0)
        stripe(23,27,2,2,3)
        stripe(40,25,16,5,0)
        stripe(40,25,16,1,2)
        for row in (30,31):stripe(16,row,40,1,2 if row==30 else 0)
        for j in range(7):
            a[j+20][21+j]=0;a[j+20][26-j]=3;a[j+20][27-j]=2
        for j,row in enumerate(['  x  ',' x x ','xxxxx',' xxx ','  x  '] if i==5 else
                                [' xx  ','x  xx',' x   ','  x x','   x '] if i==6 else
                                ['  x  ',' xxx ',' x x ','xxxxx','  x  ']):
            for x,c in enumerate(row):
                if c=='x':a[21+j][30+x]=3
        png('models/armor/sect_robe_'+str(i)+'_layer_1',a,colors)

def generate():
    catalog=R/'catalog.tsv'
    all_items=dict(line.split('\t') for line in catalog.read_text('utf8').splitlines())
    languages=[A/'lang'/lang for lang in ['ko_kr.json','en_us.json']]
    loc=[json.loads(f.read_text('utf8')) for f in languages]
    disciple()
    robes()
    for i,(key,kind,ko,en,desc,colors,pattern) in enumerate(ITEMS):
        all_items[key]=kind
        for d,title,tip in zip(loc,[ko,en],[desc,en]):
            d['item.wuxia_rpg.'+key]=title
            d['tip.wuxia_rpg.'+key]=tip
        sheet(png,'item/'+key,COLORS.get(colors,colors))
        put(A/'models/item'/(key+'.json'),mesh(i,key))
        if pattern:
            keys={c:dict(item=MAT[c]) for c in sorted(set(pattern)-set('/ '))}
            data('recipe/'+key,dict(type='minecraft:crafting_shaped',category='equipment',key=keys,pattern=pattern.split('/'),result=dict(id=w(key),count=1)))
            data('advancement/recipes/'+key,dict(parent='minecraft:recipes/root',rewards=dict(recipes=[w(key)]),
                criteria=dict(material=dict(trigger='minecraft:inventory_changed',conditions=dict(items=[dict(items=next(iter(keys.values()))['item'])])))))
    for f,d,title in zip(languages,loc,['흑수사','Black Water Serpent']):
        d['entity.wuxia_rpg.black_water_serpent']=title
        put(f,d)
    catalog.write_text(''.join(k+'\t'+v+'\n' for k,v in all_items.items()),encoding='utf8',newline='\n')
    data('loot_table/entities/black_water_serpent',dict(type='minecraft:entity',pools=[pool(key) for key,*_ in ITEMS[-3:]]))

if __name__=='__main__':generate()
