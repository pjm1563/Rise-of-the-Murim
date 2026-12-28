from collection import part,sheet,COLORS
import json

ITEMS={
    'dagger':('dart','유성단검','Meteor Dagger','좌클릭 근접 · Y 직선 투척, 한 번 관통','silver'),
    'shuriken':('dart','회풍수리검','Gale Shuriken','Y 연사 · 비화표륜 습득 시 세 갈래','tang'),
    'fire_talisman':('sigil','화염부','Flame Seal','화염 폭발 · 4초 발화','shaolin'),
    'ice_talisman':('sigil','빙결부','Frost Seal','주변 결빙과 속박','frost'),
    'lightning_talisman':('sigil','뇌전부','Lightning Seal','부착 후 0.8초 뒤 낙뢰와 감전','spirit'),
    'binding_talisman':('sigil','봉인속박부','Binding Seal','회전 진법 · 약화와 4회 타격','plum'),
    'detonation_talisman':('sigil','기폭부','Detonation Seal','지연 기폭 · 3회 연속 폭발','blood'),
    'healing_talisman':('sigil','호신치유부','Healing Seal','자신과 파티원 회복 · 보호막','white'),
    'whirlwind_manual':('manual','비화표륜 비급','Whirling Stars Manual','암기술 · 수리검 삼방 투척 · K에서 장착','tang')
}
GLYPHS=[
    [4,5,21,14,12,14,17],[4,21,14,31,14,21,4],[7,14,12,31,6,12,8],
    [31,17,31,4,31,6,5],[21,14,31,10,31,10,17],[14,17,4,31,4,17,14]
]
def shapes(k):
    if k=='dagger':
        return [part('흑철 손잡이',0,-4.8,0,1.45,4.6,1.45,0),part('환두',0,-7,0,1.9,1,1.9,4),
                part('금빛 가드',0,-2.3,0,5.6,.8,1.85,5),part('날 중심',0,1.6,0,2,7.1,1,2),
                part('예리한 날',-.95,1.5,0,.5,6.9,.6,3),part('칼등',.96,1.5,0,.35,6.9,.72,1),
                part('날끝',0,5.1,0,1.55,1.55,.96,3,45),part('비취',0,-2.27,.99,1,1,.32,6,45),
                part('혈조',.08,1.2,.53,.24,5.1,.15,1)]+[part('감개'+str(i),0,-3.35-i*.96,0,1.56,.34,1.6,7,-22.5) for i in range(4)]
    if k=='shuriken':
        result=[]
        for i in range(4):
            for n,x,y,w,h,c,a,z in [('칼날',0,3.8,2,5,2,0,0),('날끝',0,6.16,1.45,1.45,3,45,0),
                                    ('갈고리',1.4,3,1.2,3.8,1,45,0),('금테',0,1.5,3.6,.9,5,0,.32),
                                    ('각인',0,3.9,.42,2.2,6,0,.37)]:
                for _ in range(i):x,y,w,h=-y,x,h,w
                result.append(part(n+str(i),x,y,z,w,h,.6 if z==0 else .24,c,a))
        return result
    if k=='whirlwind_manual':
        return [part('표지',0,0,0,11,13,1.4,1),part('한지',.4,0,0,10.5,12.4,1.1,3),
                part('책등',-5,0,0,1.3,13,1.65,0),part('명패',3.1,2.6,.8,2.6,6,.15,5),
                part('표륜',-.9,-1,.81,4.6,.9,.2,6,45),part('비화',-.9,-1,.82,.9,4.6,.2,6,45),
                part('낙관',-.9,-1,.97,1.7,1.7,.25,4,45)]+[part('책실'+str(i),-4.6,5-i*2.5,0,2.2,.37,1.9,5) for i in range(5)]
    result=[part('한지',0,0,0,7.8,14,.45,3),part('주색 윗단',0,6.1,0,8.1,1.85,.56,1),
            part('금사',0,5.45,0,8.25,.32,.64,5),part('인장',0,-5.55,.3,1.65,1.65,.25,7,45),
            part('호부',0,6,.37,1,1,.22,6,45)]
    for i in (-1,1):
        result.extend([part('테두리'+str(i),i*3.48,-.57,.26,.31,12.34,.08,4),
                       part('매듭'+str(i),i*2.82,-6.2,0,.71,2.4,.55,5)])
    for y,line in enumerate(GLYPHS[list(ITEMS).index(k)-2]):
        for x in range(5):
            if line&(16>>x):
                result.append(part(f'부문 {y+1}-{x+1}',(x-2)*1.13,3.85-y*1.22,.34,1.13,1.22,.19,2 if x!=2 else 1))
    return result

def generate(root,asset,png):
    from export_models import resolve
    rows=dict(line.split('\t') for line in (root/'catalog.tsv').read_text('utf8').splitlines())
    lang={k:json.loads((root/f'assets/wuxia_rpg/lang/{k}.json').read_text('utf8')) for k in ('ko_kr','en_us')}
    for key,(kind,ko,en,tip,color) in ITEMS.items():
        rows[key]=kind
        for loc,name in zip(lang,(ko,en)):
            lang[loc]['item.wuxia_rpg.'+key]=name
        lang['ko_kr']['tip.wuxia_rpg.'+key]=tip
        template={'dart':'flying_dart','sigil':'ward_talisman','manual':'martial_manual'}[kind]
        display=resolve('wuxia_rpg:item/'+template)['display']
        if kind in ('sigil','manual'):display['gui']['scale']=[.87]*3
        sheet(png,'item/'+key,COLORS[color])
        asset('models/item/'+key,dict(textures={'0':'wuxia_rpg:item/'+key,'particle':'#0'},texture_size=[16,16],
            gui_light='front',display=display,elements=shapes(key)))
    tips=['Melee or throw through one target','Rapid throw. Learn Whirling Stars for a fan of three',
          'Burst and burn for 4s','Freeze and immobilize nearby enemies','Lightning after 0.8s, shocks enemies',
          'Binds and weakens, strikes four times','Delayed chain of three explosions','Heal and shield yourself and nearby party members',
          'Three shuriken in a fan. Equip from the training screen']
    for k,t in zip(ITEMS,tips,strict=True):lang['en_us']['tip.wuxia_rpg.'+k]=t
    for k,v in lang.items():asset('lang/'+k,v)
    (root/'catalog.tsv').write_text(''.join(k+'\t'+v+'\n' for k,v in rows.items()),encoding='utf8',newline='\n')
