"""Original cuboid models. Grip centre = (8,8,8). Eight pigments per 16 px inlay sheet."""
from math import sin,cos,radians
from collection import sheet,part

def customize(key,base):
    """Only alternate silhouettes replace the parent's cube list."""
    extra=[]
    def add(*args):extra.append(part(*args))
    for t,title in ((-1,'왼쪽'),(1,'오른쪽')):
        if key=='moonfall_sword':
            add(title+' 월륜',t*3.25,4.7,0,.62,3.45,1.13,5,t*22.5)
            add(title+' 빙옥',0,10,t*.65,.42,8,.22,6)
        elif key=='sunfire_saber':
            for j in range(3):add(title+' 화염 무늬 '+str(j),.7,7.5+2.55*j,t*.6,.61,2.52,.23,6,45)
            add(title+' 쌍월 호수',t*3.6,3.53,0,1.07,3.72,1.44,5,-t*45)
        elif key=='tiger_knuckle':
            for j in range(3):add(title+' 범무늬 '+str(j),t*(2.55-j*.44),.54+j*.86,2.71,.49,1.81,.3,0,t*45)
            add(title+' 호아',t*1.6,5.38,0,.8,2.88,1.52,3)
        elif key=='lotus_dart':
            for j in (-1,1):add(title+' 연잎 '+str(j),t*3,j*1.3,0,3.79,.89,.82,2,t*j*22.5)
            add(title+' 연심',0,0,t*1.05,1.32,1.32,.32,7,45)
        elif key=='storm_spear':
            add(title+' 풍익',t*1.45,15.9,0,.72,4.36,.81,6,-t*22.5)
            add(title+' 뇌정',0,11,t*.83,.82,2.64,.27,6,45)
        elif key=='eclipse_glaive':
            add(title+' 일식륜',1.28,16.25,t*.57,2.17,2.17,.34,5,45)
            add(title+' 흑일',1.28,16.25,t*.81,1.55,1.55,.22,0,45)
            add(title+' 갈퀴',-1.44,14.82,t*.21,.61,3.96,.53,3,45)
        elif key=='heaven_sword':
            add(title+' 천익',2.34*t,5,0,1.01,5.41,1.12,5,-45*t)
            add(title+' 금제 깃',2.19*t,4.08,0,.73,3.12,1.21,6,-45*t)
        elif key=='black_moon_saber':
            add(title+' 초승달 뿔',t*2.47,3.84,0,.84,3.37,1.29,5,-t*45)
        elif key=='qinggang_sword':
            add(title+' 청옥 날개',t*1.71,4.27,0,.66,3.15,1.08,6,-t*22.5)
        elif key=='purple_qi_sword':
            add(title+' 자하 구름',t*2.67,4.06,0,1.13,1.13,1.93,6,45)
        elif key=='shaolin_demon_staff':
            add(title+' 금강 갈고리',t*1.3,15.56,0,.74,4.08,1.01,5,-t*22.5)
            add(title+' 봉두 장식',t*1.96,17.43,0,1.05,1.05,1.05,3,45)
        elif key=='ice_soul_knuckle':
            add(title+' 한빙 결정',t*2.91,2.33,0,1.15,4.75,1.47,6,-t*22.5)
        elif key=='vajra_gauntlet':
            add(title+' 손목 옥테',0,-1.96,t*2.55,4.22,.83,.55,6)
        elif key=='heaven_net_needle':
            add(title+' 보조 침',t*2.04,3.21,0,.47,5,.49,3,-t*22.5)
    if key=='azure_steel_sword':add('푸른 검맥',0,10.27,0,.36,10,1.21,6)
    if key=='dragon_slayer_saber':
        for j in range(4):add('용린 '+str(j+1),1.14,7.38+2*j,0,1.45,.78,1.34,5,45)
        add('용아 끝',-1.4,16.97,0,.79,3.38,.97,3,22.5)
    if key=='blood_demon_saber':add('혈염 칼날',1.93,9.64,0,.61,11.97,1.27,6)
    if key=='vajra_knuckle':add('금강 손목판',0,-2.35,0,2.47,2.47,5.77,5,45)
    if key=='poison_needle':
        add('독액 유리관',0,-.57,0,1.4,2.74,3.71,6)
        add('장침',0,8.7,0,.33,2.83,.33,6)
    return base+extra if extra else None

def labels(shape):
    knot=['술 매듭','왼쪽 술','오른쪽 술']
    if shape in ('staff','glaive','spear'):
        body=['긴 자루']+['금속 띠 '+str(i+1) for i in range(5)]
        if shape=='staff':return body+['봉미','봉두','정수리 옥']
        return body+knot+['창날','창끝','창날 능선']+(['언월도 도신','언월도 외날','언월도 끝'] if shape=='glaive' else ['백화 창봉'])
    if shape=='dart':return ['암기통','밑마개','허리 띠','사출구']+[s+p for s in ['좌측','중앙','우측'] for p in [' 침',' 촉']]+['옥 단추']+knot
    if shape=='star':return ['사선 날','세로 날','역사선 날','가로 날','꽃받침','고정판','매화 꽃술','금제 심지']
    if shape=='gauntlet':
        return ['가죽 안감','손목 보호대','손등 갑판']+[s+p for s in ['검지','중지','약지','새끼'] for p in [' 마디',' 돌기']]+['손바닥 금테','손바닥 옥','손등 금테','손등 옥','엄지 관절']
    if shape=='jade':return [s+p for s in ['왼쪽','오른쪽'] for p in [' 옥호',' 가로대',' 아래 모서리',' 위 모서리',' 목줄']]+knot+['금속 고리']
    body=['손잡이','하단 감개','중단 감개','상단 감개','폼멜','코등이','가드 장식']
    if shape!='wood':body+=knot
    if shape in ('dao','heavy'):
        return body+['도신','칼등','외날','도끝','도끝 날','장식못 하','장식못 중','장식못 상']+(['등 톱니 하','등 톱니 중','등 톱니 상'] if shape=='heavy' else [])
    body+=['검신']+(['왼날','오른날'] if shape=='wood' else ['왼날','왼쪽 가드 끝','오른날','오른쪽 가드 끝'])+['검끝','혈조']
    if shape=='frost':body+=['하단 결정','중단 결정','상단 결정','왼쪽 빙정','오른쪽 빙정']
    if shape=='plum':body+=['매화 꽃잎 '+str(i+1) for i in range(5)]+['매화 꽃심']
    return body
def generate(items,asset,png,wid):
    styles={
    'wooden_sword':('wood','633B22 A96534 D69D5A FFDB97 824A2B C58340 EBC47D 784325'),
    'iron_wuxia_sword':('jian','243142 536070 95A5AA E0EAEB 725134 C4874A E3BC7C A64735'),
    'plum_blossom_sword':('plum','401C32 935069 FBA2AD FFF0DD A53356 F0B960 FFDCE9 C32350'),
    'azure_steel_sword':('jian','122D42 345974 5EB8D2 E0FAFF 1B6258 D0ECF1 59FAD4 1A988E'),
    'qinggang_sword':('jian','142238 214979 4F99DC E6FFFF 156875 AFC9DF 49F4CC 00746C'),
    'xuanming_sword':('frost','10142E 192745 2E4E81 BCEDFF 3267A1 C4D5ED 6BE3FF 328CC5'),
    'purple_qi_sword':('frost','231C41 4A367C A48BDE FDEFFF 8166CC FFC467 D599FF 6A4085'),
    'heaven_sword':('plum','0F3940 70B7B3 E6FDE8 FFFFF2 9A5E25 FFD062 78FFF6 E66442'),
    'broad_saber':('dao','241B20 4C4550 978D8C FBECDC 8D5A32 CE985F FBD38B 8D3430'),
    'overlord_saber':('heavy','22192D 443646 8B7781 FCE7D1 8B492D E8AA49 FFDA77 CD2838'),
    'dragon_slayer_saber':('heavy','251721 542322 BE4B29 FFC777 AF6226 FEC44F FFE891 681D21'),
    'black_moon_saber':('dao','0E0D20 25263E 47466F C3DAFF 362962 9396DD E5CBFF 8E6FDA'),
    'blood_demon_saber':('heavy','290B18 511124 A51D31 FF7176 621A27 D5A976 FF3644 941E28'),
    'traveler_staff':('staff','3E231B 744128 AF7339 FFE39F 502C20 D19D52 FFE3AA 864125'),
    'shaolin_demon_staff':('staff','3F2417 834423 BD711C FFD15B 8D4921 F9AB30 FFF59C C83125'),
    'white_flower_spear':('spear','282134 77616A B2CAD3 FFFDF6 B78351 E5C199 FFBCBE B42837'),
    'azure_dragon_glaive':('glaive','142739 1D655D 3B968C D8FFF9 8F591C E6BB58 86FCD6 AC2338'),
    'iron_knuckle':('gauntlet','1F232C 464951 92968F E4E6D5 373844 8498A7 D5E7EC 655048'),
    'vajra_knuckle':('gauntlet','3C231B 76401E B77637 F4D175 8D5A2A ECA342 5BE0AA 296450'),
    'vajra_gauntlet':('gauntlet','392525 724428 CE8B37 FFDA77 9A4F25 F7B847 61F9BD 12675B'),
    'ice_soul_knuckle':('gauntlet','0E1C37 293D5D 578CC2 CAFBFF 5484A2 B1D8FF 64E3FF 227AB1'),
    'flying_dart':('dart','1B2231 294257 6B9DB4 EFFFFC 734425 DEAB59 4BE8D2 D13040'),
    'poison_needle':('dart','15251E 25463D 4A9481 A6FF88 2D4B38 A3C757 ACFF45 32644C'),
    'heaven_net_needle':('dart','15132D 43377B 7566BC E2F2FF 73604F E6B442 D590FF 7F318A'),
    'plum_shuriken':('star','3B1833 833A62 F086AC FFE4D7 88553C F0C86B FFBCD2 E93165'),
    'moonfall_sword':('frost','142243 536D97 91D5F4 EAFFFF 224387 EAD19A 8EFFF5 523677'),
    'sunfire_saber':('heavy','320E23 762132 D34930 FFF4AE 611527 FFA037 FFD969 952337'),
    'tiger_knuckle':('gauntlet','151929 4F6276 B0C1CA F5F8E9 362D24 E09D50 FFF8AB A54127'),
    'lotus_dart':('star','11283A 13786B 52BE98 D7FFE9 364339 DDB567 EDFF9B CD4887'),
    'storm_spear':('spear','14142E 333560 7965CB E7F6FF 491E5C C4AFF4 71F4FF 216A92'),
    'eclipse_glaive':('glaive','151928 272638 423952 FFDE88 7C3523 F6A33A FF5733 9A2B20'),
    'jade_talisman':('jade','143837 106150 29BF94 C3FFE4 904824 F8C864 83FFD3 B73136')}
    assert all(key in styles for key,(_,_,t) in items.items() if t in ('sword','saber','staff','fist','dart'))
    built={}
    for name,(shape,colors) in styles.items():
        sheet(png,'item/'+name,colors)
        model={'parent':wid('item/form/'+shape),'textures':{'0':wid('item/'+name)}}
        if shape in built:
            alternate=customize(name,built[shape])
            if alternate:model['elements']=alternate
            asset('models/item/'+name,model)
            continue
        parts=[];names=labels(shape)
        def cube(x,y,z,w,h,d,c,angle=0):
            parts.append(part(names[len(parts)],x,y+h/2,z,w,h,d,c,angle))
        def knot(x,y):
            cube(x,y,0,1,1,1,5,45)
            for j in (-1,1):cube(x+j*.36,y-2.9,0,.42,2.9,.45,7,j*22.5)
        pole=shape in ('glaive','spear','staff')
        short=shape in ('gauntlet','star','jade','dart')
        if pole:
            cube(0,-14,0,1.25,30,1.25,1)
            for y in (-14,-12,9,12,14):cube(0,y,0,1.7,.76,1.7,5)
            if shape=='staff':
                for i in (-1,1):cube(0,i*14,0,2.2,2,2.2,2)
                cube(0,15,0,1.8,1.8,1.8,6,45)
            else:
                knot(-1.3,12)
                cube(0,13,0,2,6,1,2);cube(0,19,0,1,2.6,.65,3)
                cube(0,15,0,.6,5,1.3,6)
                if shape=='glaive':
                    cube(1.8,13,0,2.4,6,.9,1);cube(2.9,15,0,.75,5.6,.72,3,22.5)
                    cube(1.5,18.6,0,1.45,2.8,.7,2,45)
                else:cube(0,16.3,0,2.3,2.3,1.1,3,45)
        elif shape=='gauntlet':
            cube(0,-3.8,0,5.4,7,4.8,0);cube(0,-3,0,6.4,1.25,5.5,5)
            cube(0,.1,0,6.15,3.8,5.25,2)
            for x in [-2.4,-.8,.8,2.4]:
                cube(x,3.3,0,1.42,1.55,4.7,5)
                cube(x,4.5,0,1,1,1.45,3,45)
            for z in [-2.7,2.7]:
                cube(0,1,z,2.65,2.65,.45,4,45);cube(0,1.42,z*1.1,1.8,1.8,.38,6,45)
            cube(-3.35,-.1,0,1.7,3,2.7,1,22.5)
        elif shape=='dart':
            cube(0,-4,0,3.3,6,3.3,1)
            for y in (-4,-2,1):cube(0,y,0,3.8,.7,3.8,5)
            for i in (-1,0,1):
                cube(i*1.1,2,0,.5,4.6-abs(i),.55,2);cube(i*1.1,6.6-abs(i),0,.3,1.75,.3,3)
            cube(0,-1,0,1.1,1.1,3.6,6,45);knot(2,-2)
        elif shape=='star':
            for j,angle in enumerate((-45,0,45)):
                cube(0,-6,0,1.2,12,.53+.04*j,3,angle)
            cube(0,-.6,0,12,1.2,.65,3)
            cube(0,-2,0,4,4,1.25,2,45);cube(0,-1.1,0,2.2,2.2,1.5,5)
            cube(0,-.62,0,1.24,1.24,1.75,6,45)
            cube(0,-.27,0,.54,.54,1.95,3)
        elif shape=='jade':
            for side in (-1,1):
                cube(side*2.5,-1.9,0,1.6,3.8,1.5,2)
                cube(0,side*2.5-.78,0,3.8,1.56,1.5,2)
                for top in (-1,1):cube(side*1.9,top*1.9-.8,0,1.6,1.6,1.55,6,45)
                cube(side*.65,3,0,.46,3.2,.5,7,side*22.5)
            knot(0,-3.8);cube(0,2.7,0,2.4,.8,1.8,5)
        else:
            wide=shape in ('dao','heavy')
            wood=shape=='wood'
            cube(0,-3.6,0,1.28,6.6,1.28,0)
            for j in range(-3,3,2):cube(0,j,0,1.48,.6,1.48,4,-22.5)
            cube(0,-3.85,0,1.9,.9,1.9,5)
            cube(0,2.55,0,5 if wood else 6.8,.85,1.7,5)
            cube(0,2.15,0,1.8,1.85,2,2 if wood else 6,45)
            if not wood:knot(1.1,-3.6)
            if wide:
                w=4.3 if shape=='heavy' else 3.25
                cube(.5,3.4,0,w,12.5,1.1,1)
                cube(.5-w/2,3.4,0,.65,13.5,1.25,4)
                cube(.6+w/2,3.4,0,.65,12.5,.66,3)
                cube(.2,15,0,w-.1,2,.92,2,22.5)
                cube(.4,16.65,0,w,.7,.61,3,22.5)
                for i in range(3):cube(-.3,5.4+2*i,0,.72,.72,1.25,5,45)
                if shape=='heavy':
                    for y in (11,13,15):cube(-2.15,y,0,1,1,1.32,5,45)
            else:
                cube(0,3.4,0,1.65,13.6,1,2)
                for side in (-1,1):
                    cube(side*.93,3.4,0,.45,13.65,.55,3)
                    if not wood:cube(side*2.48,3.18,0,2,.72,1.52,5,side*22.5)
                cube(0,16.2,0,1.63,1.63,.73,3,45)
                cube(0,4,0,.42,10,1.12,1)
                if shape=='frost':
                    for i in range(3):cube(0,4.6+2*i,0,.75,.75,1.24,6,45)
                    for side in (-1,1):cube(side*1.34,3.3,0,.58,3.8,1.15,3,side*22.5)
                if shape=='plum':
                    for i in range(5):
                        r=radians(72*i);cube(1.11*cos(r),4+1.11*sin(r),0,.91,.91,1.62,6,45)
                    cube(0,4,0,.9,.9,1.8,5)
        def transform(r,t,s):return {'rotation':r,'translation':t,'scale':[s]*3}
        scale=.5 if pole else (1.05 if short else .78)
        def display(rot,tx,ty,s):return transform(rot,[tx,ty,0],s)
        assert len(names)==len(parts),shape
        built[shape]=parts
        alternate=customize(name,parts)
        if alternate:model['elements']=alternate
        asset('models/item/'+name,model)
        fp=display([0,-22.5 if short else -45,22.5],0,0,.8 if not pole else .65)
        tp=display([0,-45,0],0,0,1.02 if not short else .84)
        if shape=='gauntlet':fp=display([45,-22.5,0],0,0,.97);tp=display([45,0,0],0,0,.89)
        gui=display([0,-22.5,-45] if not short else [22.5,-22.5,-22.5],-1 if pole else (0 if short else -2.4),-1 if pole else (0 if short else -3),scale)
        asset('models/item/form/'+shape,{'gui_light':'front','textures':{'particle':'#0'},'elements':parts,
              'display':{'gui':gui,'ground':display([0,0,45],0,2,.42),'fixed':gui,
                         'firstperson_righthand':fp,'firstperson_lefthand':fp,'thirdperson_righthand':tp,'thirdperson_lefthand':tp}})
