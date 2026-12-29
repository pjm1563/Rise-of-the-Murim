"""Generate only owned src/main/resources files. No game assets copied."""
from pathlib import Path
import json,sys,gzip,struct,zlib
ROOT=Path(__file__).resolve().parents[1]
sys.path.insert(0,str(ROOT/'src'))
from content import ITEMS, SITES, NODES, REGIONS, LOCAL, LOW, MID, RARE
from world import nbt
R=ROOT/'src/main/resources'
A=R/'assets/wuxia_rpg'
D=R/'data/wuxia_rpg'
def put(path,obj):
    path.parent.mkdir(parents=True,exist_ok=True)
    if isinstance(obj,bytes):path.write_bytes(obj)
    else:path.write_text(obj if isinstance(obj,str) else json.dumps(obj,separators=(',',':'),ensure_ascii=False),encoding='utf-8')
def data(name,obj):put(D/(name+'.json'),obj)
def asset(name,obj):put(A/(name+'.json'),obj)
def wid(name):return 'wuxia_rpg:'+name
def chunk(s,b):return struct.pack('>I',len(b))+s+b+struct.pack('>I',zlib.crc32(s+b))
def png(path,rows,palette):
    h,w=len(rows),len(rows[0])
    assert all(len(row)==w for row in rows),path
    keys=list(dict.fromkeys(c for row in rows for c in row))
    if '.' in keys:keys.remove('.');keys.insert(0,'.')
    raw=b''.join(b'\0'+bytes(keys.index(c) for c in row) for row in rows)
    rgb=bytes.fromhex(''.join(palette.get(c,'000000') for c in keys))
    put(A/'textures'/(path+'.png'),b'\x89PNG\r\n\x1a\n'+chunk(b'IHDR',struct.pack('>2I5B',w,h,8,3,0,0,0))+
        chunk(b'PLTE',rgb)+(chunk(b'tRNS',b'\0') if keys[0]=='.' else b'')+chunk(b'IDAT',zlib.compress(raw,9))+chunk(b'IEND',b''))
def rect(a,x,y,w,h,c):
    for row in a[y:y+h]:row[x:x+w]=[c]*w
def blank(w=16,h=16):return [['.']*w for _ in range(h)]
pal=dict(k='192635',b='335679',m='63AFC1',l='CAF8FF',g='D6A24E',w='FFF0AD',r='AC3040',p='F77E8E',s='995938',v='25886B',t='58E4A9')
for key,color in [('sect_robe','22465E'),('qingfeng_boots','377976'),('qianzhi_boots','C4DFEE')]:
    a=blank(64,32)
    rect(a,0,0,48,11,'b')
    for x,y,w,h in [(0,9,24,1),(26,6,10,1),(38,4,4,1),(0,3,12,1)]:rect(a,x,y,w,h,'g')
    for i in range(4):a[5-i][27+i]='l';a[6+i][8+i]='m'
    if key!='sect_robe':
        rect(a,26,0,20,8,'l');rect(a,26,5,20,1,'g');rect(a,26,6,20,1,'m')
    for x,y,w,h in ([(16,16,24,16),(40,16,16,16)] if key=='sect_robe' else [(0,25,16,7)]):
        rect(a,x,y,w,h,'b');rect(a,x,y+h-2,w,1,'g');rect(a,x,y+h-1,w,1,'k')
    if key=='sect_robe':
        rect(a,16,27,24,2,'k');rect(a,23,27,2,2,'g')
        for i in range(6):a[20+i][21+i]='l';a[20+i][26-i]='m'
        rect(a,30,23,5,1,'g');rect(a,32,21,1,5,'g')
    png('models/armor/'+key+'_layer_1',a,pal|dict(b=color))
    if key=='sect_robe':
        for i,(base,thread) in enumerate([('84293C','FFC1D3'),('271A27','E34442'),('AC5323','FFE59B'),('164339','61F4B9'),('3F556B','CCEAD6')],1):
            uniform=[row[:] for row in a]
            rect(uniform,29,21,7,6,'b')
            for j in range(5):
                uniform[21+j][30+((j*i)%5)]='g'
                uniform[25-j][30+((j*i)%5)]='g'
            if i<=4:png(f'models/armor/sect_robe_{i}_layer_1',uniform,pal|dict(b=base,g=thread))
            sect=['huashan','demonic','shaolin','tang','hermit'][i-1]
            rect(uniform,0,16,16,16,'b');rect(uniform,0,23,16,2,'k');rect(uniform,0,29,16,1,'g')
            rect(uniform,34,0,6,4,'g');rect(uniform,5,8,6,1,'g')
            png('models/armor/'+sect+'_set_layer_1',uniform,pal|dict(b=base,g=thread))
for k,n,b,kind in [
 ('qinggang_sword','청강검','iron_sword','sword'),('xuanming_sword','현명철검','diamond_sword','sword'),
 ('overlord_saber','패왕대도','iron_axe','saber'),('vajra_gauntlet','금강권갑','gold_ingot','fist'),
 ('sect_robe','문파 제식 도포','leather_chestplate','robe'),('qingfeng_boots','청풍경공화','leather_boots','robe'),
 ('qianzhi_boots','축지보부','leather_boots','robe'),('jade_talisman','취선옥패','emerald','charm'),
 ('encounter_scroll','기연 두루마리','paper','special'),('seal_talisman','봉인 해제 부적','paper','special'),
 ('faction_token','세력 공헌패','gold_nugget','material'),('immortal_pill','천년영지 선단','slime_ball','pill'),
 ('immortal_elixir','만년설삼 선단','slime_ball','pill'),('martial_manual','무공 비급서','book','manual'),
 ('selection_book','기초 무공 선택서','book','special'),('sect_compass','문파 나침반','compass','special'),
 ('moonfall_sword','월하빙검','diamond_sword','sword'),('sunfire_saber','적양환도','diamond_sword','saber'),
 ('tiger_knuckle','백호권갑','iron_ingot','fist'),('lotus_dart','벽련비표','arrow','dart'),
 ('storm_spear','풍뢰창','trident','staff'),('eclipse_glaive','흑일언월도','trident','staff'),
 ('snow_arc_manual','설화검결 비급','book','manual'),('ember_wheel_manual','홍련도륜 비급','book','manual'),
 ('lion_roar_manual','사자후 비급','book','manual'),('jade_rain_manual','취우독침 비급','book','manual'),
 ('spring_breath_manual','회춘결 비급','book','manual'),('iron_skin_manual','철포삼 비급','book','manual')]:
    ITEMS[k]=(n,b,kind)
ITEMS['constitution_ticket']=('체질 뽑기권','paper','special')
ITEMS['tao_manual']=('태극부법 입문서','book','manual')
for k in ('thunder_talisman','ward_talisman'):
    ITEMS[k]=(*ITEMS[k][:2],'sigil')
SECT_BOOKS={
    'plum_rain_manual':('매화난무','세 갈래 꽃비 검기'),
    'plum_heart_manual':('매화심법','치명타로 내공 2 회복'),
    'blood_scythe_manual':('혈월참','흡혈하는 반월 도기'),
    'demon_heart_manual':('천마심법','체력 절반 이하 피해 +2'),
    'vajra_chime_manual':('금강진','금강 충격파와 약화'),
    'lotus_heart_manual':('반야심법','방어 내공 소모 −3'),
    'venom_burst_manual':('만천화우','중독된 적에게 추가 피해를 주는 독표'),
    'toxin_heart_manual':('독경','암기 명중 시 맹독 II'),
    'glacier_manual':('빙백검강','관통하는 빙결 검기'),
    'frost_heart_manual':('한옥심결','둔화된 적에게 피해 +2'),
    'wind_reap_manual':('선풍참','회오리 도기로 광역 밀치기'),
    'wind_heart_manual':('운해심법','축지 대기시간 −1초'),
    'dragon_roar_manual':('항룡장','직선으로 뻗는 장풍'),
    'winding_heart_manual':('취선공','세 번째 연타로 내공 4 회복'),
    'miasma_manual':('오독연무','주변 독안개와 쇠약'),
    'viper_heart_manual':('만독심경','중독된 적에게 피해 +2'),
}
SECT_BOOKS.update({'thunder_array_manual':('천뢰진','영력으로 뇌전 결계 전개'),
                   'spirit_heart_manual':('태극심결','초당 영력 회복 +2')})
for k,(name,_) in SECT_BOOKS.items():ITEMS[k]=(name+' 비급','book','manual')
put(R/'catalog.tsv',''.join(k+'\t'+v[2]+'\n' for k,v in ITEMS.items()))
ko={};en={}
tips={'qinggang_sword':'맑은 강철을 벼려 만든 날카로운 검 · 전방 검기 5.5','wooden_sword':'초심자의 검로와 보법 · 숙련 획득 기대값 +10%',
    'xuanming_sword':'한빙 검기 7 · 둔화 II 3초','overlord_saber':'광역 횡베기와 넉백','flying_dart':'비황암기통 · 투척 4.5 · 확률 중독',
    'sect_robe':'문파 무공 내공 소모 −10%','qianzhi_boots':'이속 +20% · 점프 +35% · 낙하 피해 −50%',
    'qingfeng_boots':'이속 +15% · 점프 +25% · 낙하 피해 −35%','jade_talisman':'보조 손 · 치명 +6% / 배율 +0.15 · 적중 내공 +2 (1.5초)',
    'wound_ointment':'즉시 HP +8 · 5초','clear_mind_pill':'내공 +35 및 해독 · 6초','encounter_scroll':'미발견 지역 단서 · 10초',
    'seal_talisman':'봉인 석비에 사용','selection_book':'우클릭으로 계열 선택 · /wuxia guide','sect_compass':'우클릭으로 문파 찾기',
    'thousand_year_snow_ginseng':'최대 내공 +10 · 최대 3회','dragon_blood_pill':'공격력 +1 · 최대 2회'}
for k,(name,base,kind) in ITEMS.items():
    ko['item.wuxia_rpg.'+k]=name.replace('_',' ');en['item.wuxia_rpg.'+k]=k.replace('_',' ').title()
    if kind!='material':
        tip='우클릭으로 습득 · 같은 비급은 숙련 +4' if kind=='manual' else '강호의 장비'
        if k in ['immortal_pill','immortal_elixir','thousand_year_lingzhi','immortal_peach']:tip='최대 HP +4 · 체력·내공 완전 회복 · 합산 3회'
        ko['tip.wuxia_rpg.'+k]=tips.get(k,tip)
        en['tip.wuxia_rpg.'+k]='Right-click to learn' if kind=='manual' else en['item.wuxia_rpg.'+k]
for k,name in [('sect_altar_block','문파 입문 비석'),('sealed_stone_block','봉인 석비'),('alchemy_furnace_block','연단로')]:
    ko['block.wuxia_rpg.'+k]=name;en['block.wuxia_rpg.'+k]=k.replace('_',' ').title()
    asset('blockstates/'+k,{'variants':{'':{'model':wid('block/'+k)}}})
    if k.startswith('alchemy'):data('loot_table/blocks/'+k,{'type':'minecraft:block','pools':[{'rolls':1,'entries':[{'type':'minecraft:item','name':wid(k)}]}]})
names={'sect_master_npc':'문파 사부','wuxia_merchant_npc':'강호 상인','blacksmith_npc':'대장장이','training_dummy':'수련용 목인',
 'bandit_warrior':'강호 도적','demonic_footman':'흑풍 무사','rogue_assassin':'암기 살수','tomb_guardian':'고대 무덤 수호자','frost_beast':'설산 야수','boss_demonic_leader':'흑풍 대장'}
for i,(k,name) in enumerate(names.items()):
    ko['entity.wuxia_rpg.'+k]=name;en['entity.wuxia_rpg.'+k]=k.replace('_',' ').title()
    a=blank(64,64)
    for x,y,w,h in [(0,0,32,16),(16,16,24,16),(0,16,16,16),(40,16,16,16)]:rect(a,x,y,w,h,'b')
    rect(a,8,10,8,5,'s');rect(a,9,11,2,1,'k');rect(a,13,11,2,1,'k')
    rect(a,8,9,8,1,'g');rect(a,16,27,24,2,'k');rect(a,23,27,2,2,'g')
    for j in range(6):a[20+j][21+j]='g';a[20+j][26-j]='k'
    rect(a,0,30,16,2,'k');rect(a,40,30,16,2,'g')
    if i==3:rect(a,20,21,8,6,'r');rect(a,22,22,4,4,'g')
    col=['7B3348','4C6F71','724329','B37C4E','765343','4C1D31','205041','635F64','659BC1','250F25'][i]
    png('entity/'+k,a,pal|dict(b=col,s='DCA373' if i<8 else 'B6D5EA',g='E84242' if i in (5,9) else 'E0AB52'))
sounds={}
for k,label,english in [('cut','검이 바람을 가름','Sword swishes'),('dash','축지법으로 이동함','Wind rushes'),('hit','무공이 적중함','Strike lands'),('jade','옥이 맑게 울림','Jade chimes')]:
    key='subtitles.wuxia_rpg.'+k
    sounds[k]={'subtitle':key,'sounds':[wid(k) if k!='jade' else {'type':'event','name':'minecraft:block.amethyst_block.chime'}]}
    ko[key]=label;en[key]=english
asset('sounds',sounds)
for k,name in dict(dash='축지법',rest='운기조식',map='강호 지도',heal='금창약',qi='청심환',cycle='다음 무기').items():
    ko['key.wuxia_rpg.'+k]=name;en['key.wuxia_rpg.'+k]=k.title()
ko['key.wuxia_rpg.settings']='Rise of the Murim 설정';en['key.wuxia_rpg.settings']='Rise of the Murim Settings'
ko['key.wuxia_rpg.training']='수련 정보 및 강화';en['key.wuxia_rpg.training']='Training and upgrades'
ko['key.wuxia_rpg.quick']='상황별 회복약 사용';en['key.wuxia_rpg.quick']='Smart recovery'
ko['key.wuxia_rpg.palm']='혈염장';en['key.wuxia_rpg.palm']='Blood Flame Palm'
ko['category.wuxia_rpg']='Rise of the Murim';en['category.wuxia_rpg']='Rise of the Murim'
ko['tip.wuxia_rpg.blood_flame_palm_manual']='혈염장 · 체력 2와 내공 18 소모 · 발화 3초 · 대기 5초'
en['tip.wuxia_rpg.blood_flame_palm_manual']='Blood Flame Palm · 2 HP and 18 Qi · Burns for 3s · 5s cooldown'
ko['itemGroup.wuxia_rpg.armory']='무림 · 병기와 비급'
en['itemGroup.wuxia_rpg.armory']='Murim · Arms and Manuals'
for suffix,name,english in [('first','장착 무공 첫째','Equipped art I'),('second','장착 무공 둘째','Equipped art II')]:
    ko['key.wuxia_rpg.'+suffix]=name
    en['key.wuxia_rpg.'+suffix]=english
for key,tip in {
    'snow_arc':'검법 · 전방 부채꼴 한기와 둔화','ember_wheel':'도법 · 원형 베기와 발화',
    'lion_roar':'권법 · 주변 적을 밀쳐내는 충격파','jade_rain':'암기 · 세 갈래 독침',
    'spring_breath':'공통 · 체력 6 회복과 해독','iron_skin':'공통 · 6초간 저항 II',
    'basic_qi':'심법 · 초당 내공 회복 +1','step_swiftness':'심법 · 축지 비용 −3'}.items():
    ko['tip.wuxia_rpg.'+key+'_manual']=tip+' · 습득 후 K에서 장착'
tips={'moonfall_sword':'냉기 검기 · 둔화 II','sunfire_saber':'무거운 일격 · 전방 도기',
      'tiger_knuckle':'연속 권격 · 방어 +2','lotus_dart':'고속 투척 · 중독 확률',
      'storm_spear':'긴 찌르기 · 세 번째 적중에 충격','eclipse_glaive':'묵직한 횡격 · 방어 +1'}
for key,tip in tips.items():ko['tip.wuxia_rpg.'+key]=tip
ko['key.wuxia_rpg.weapon']='무기 초식';en['key.wuxia_rpg.weapon']='Weapon technique'
for i,(k,(_,tip)) in enumerate(SECT_BOOKS.items()):
    sect=['화산파','마교','소림사','당가','북해빙궁','풍운도문','개방','오독교','무당파'][i//2]
    ko['tip.wuxia_rpg.'+k]=sect+(' 심법' if i%2 else ' 절기')+' · '+tip
for k,tip in {'constitution_ticket':'우클릭 · 5장으로 체질 5개 중 둘 선택',
              'tao_manual':'무당 부법 입문 · 영력으로 부적 발동',
              'thunder_talisman':'뇌전 두 갈래 · 약화','ward_talisman':'근접 결계 · 밀치기와 저항'}.items():
    ko['tip.wuxia_rpg.'+k]=tip
asset('lang/ko_kr',ko);asset('lang/en_us',en)
from recipes import generate as generate_recipes
generate_recipes(data)
from sites_data import generate
generate(D,data,put)
from armory import generate as generate_armory
generate_armory(ITEMS,asset,png,wid)

from collection import generate as generate_collection
generate_collection(ITEMS,asset,png,wid)
from phase2 import generate as phase_two
phase_two(R,asset,png)
from alchemy import generate as generate_alchemy
generate_alchemy(R,asset,data,png)
from regions import generate as generate_regions
generate_regions()
from wonders import generate as generate_wonders
generate_wonders()
from arsenal import generate as generate_arsenal
generate_arsenal()
