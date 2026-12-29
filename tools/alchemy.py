import json
from collection import part,sheet
from export_models import resolve

ROWS=[
 ('restoration_pill','소환단','Lesser Restoration Pill',1200,'thousand_year_lingzhi honey_bottle wheat',
  '회복 · 체력 +12, 내공 +40, 내공 상한 +10 (최대 3회)','Restore 12 HP and 40 Qi. +10 maximum Qi for the first three doses.',
  '132329 135548 2ABA89 F6FFF1 90421D F8CA72 86FFCE 53291E',[4,6,31,12,4]),
 ('solar_pill','화양단','Solar Pill',1500,'plum_essence blaze_powder honey_bottle',
  '화양 · 화염 무공 +30%, 화염 저항 60초','Fire arts +30% and fire resistance for 60s.',
  '39170F B12C12 FF7826 FFF6C4 972E0C FFD87A FFFA70 73240F',[2,6,21,31,14]),
 ('blood_fiend_pill','혈마단','Blood Fiend Pill',1800,'blood_lotus demonic_blood_crystal ghast_tear',
  '마성 · 20초간 공격 +35%, 치명타 +25%p · 2초마다 체력 −1 (최소 1)','Attack +35%, critical chance +25 points for 20s. Lose 1 HP per 2s, down to 1.',
  '160E1B 781731 DA1745 FFE0C8 541821 F6AA5A FF7093 350D20',[4,14,31,27,14]),
 ('glacial_pill','한빙단','Glacial Pill',2100,'thousand_year_snow_ginseng frost_jade snowball',
  '한기 · 빙결 무공 +30%, 방어 +4, 화염 저항 60초','Ice arts +30%, armor +4 and fire resistance for 60s.',
  '11284E 255C9E 53C5F9 F5FFFF 546697 E3E6FF A4FFFF 253F69',[21,14,31,14,21]),
 ('marrow_pill','세수단','Marrow Cleansing Pill',2400,'white_jade thousand_year_lingzhi blood_lotus amethyst_shard',
  '세수 · 기본 공격력 +1, 최대 체력 +2 영구 증가 (최대 3회)','Permanent +1 attack and +2 max HP, up to three doses.',
  '281533 65358C B674E8 F9F2FF 824327 FFCD64 F9C4FF 55285B',[4,10,21,10,4])
]
BUFFS={'solar_pill':('solar','화양진기','Solar Qi'),'blood_fiend_pill':('blood_fiend','혈마진기','Blood Frenzy'),
       'glacial_pill':('glacial','한빙진기','Glacial Qi')}

def model(glyph,raw):
    parts=[part('받침',0,-5.7,0,8,1,6,0),part('약접시',0,-4.85,0,10,1,7,4),
           part('전면 금테',0,-4.48,3.6,10.4,.6,.46,5)]
    if raw:
        parts+=[part('약초 반죽',0,-2.4,0,7.8,4,5.6,7),part('반죽 윗면',.3,.2,0,6,1.8,5,4),
                part('약성 심재',0,1.55,0,3.5,1.9,3.6,2),part('묶음끈',0,-1.6,2.93,.92,5.7,.47,5,22.5)]
        for side in (-1,1):
            parts+=[part(f'약엽 {side}',3.9*side,1,0,2.2,6,2.5,1,-45*side),
                    part(f'잎맥 {side}',3.95*side,1.2,1.36,.5,5,.36,6,-45*side),
                    part(f'가루 {side}',2.2*side,-2.1,2.94,1.2,1.2,.38,2,45)]
        return parts
    parts+=[part('단심',0,.82,0,8.8,6,6,2),part('환체',0,.82,0,6,8.8,5.7,2),
            part('주옥',0,.82,0,7.75,7.75,5,2),part('광택',-2.52,3.3,3.13,1.65,.84,.28,3,45),
            part('영롱',-1.44,4.28,2.94,.74,.74,.28,6),part('옥좌',0,-3.82,0,5,.95,5,5)]
    for sign in (-1,1):
        parts+=[part(f'호광 {sign}',5.6*sign,1.28,0,.55,5.1,.6,6,-22.5*sign),
                part(f'성광 {sign}',4.1*sign,5.58,0,1.3,1.3,.54,5,45)]
    for y,row in enumerate(glyph):
        for x in range(5):
            if row&(16>>x):parts.append(part(f'단문 {y}-{x}',x-2,2.72-y,3.13,.99,.99,.24,3 if x==2 else 0))
    return parts

def icon(png,key,pal,glyph):
    shades=pal.split()
    rows=[]
    for y in range(18):
        row=[]
        for x in range(18):
            d=abs(x-8.5)+abs(y-8.5)
            c='.' if d>10 else 'g' if d>=9 else 'b' if d>6 else 'c'
            if 4<=x<14 and 4<=y<14 and glyph[(y-4)//2]&(16>>((x-4)//2)):c='w'
            row.append(c)
        rows.append(row)
    png('mob_effect/'+key,rows,dict(g=shades[5],b=shades[1],c=shades[2],w=shades[3]))

def generate(root,asset,data,png):
    rows=dict(line.split('\t') for line in (root/'catalog.tsv').read_text('utf8').splitlines())
    langs=[json.loads((root/f'assets/wuxia_rpg/lang/{name}.json').read_text('utf8')) for name in ('ko_kr','en_us')]
    display=resolve('wuxia_rpg:item/clear_mind_pill')['display']
    display['gui']=dict(rotation=[0,-22.5,0],translation=[0,0,0],scale=[1.02]*3)
    def unlock(recipe,material):
        data('advancement/recipes/'+recipe,dict(parent='minecraft:recipes/root',rewards=dict(recipes=['wuxia_rpg:'+recipe]),
             criteria=dict(material=dict(trigger='minecraft:inventory_changed',conditions=dict(items=[dict(items=material)])))))
    for key,ko,en,ticks,ingredients,tip,hint,palette,glyph in ROWS:
        raw='unrefined_'+key
        for item in [raw,key]:
            rows[item]='pill'
            sheet(png,'item/'+item,palette)
            asset('models/item/'+item,dict(textures={'0':'wuxia_rpg:item/'+item,'particle':'#0'},texture_size=[16,16],
                  gui_light='front',display=display,elements=model(glyph,item==raw)))
            for lang,name,desc,prefix in zip(langs,[ko,en],[tip,hint],['미정련 ','Unrefined ']):
                lang['item.wuxia_rpg.'+item]=(prefix if item==raw else '')+name
                lang['tip.wuxia_rpg.'+item]=('→ '+name+' · ' if item==raw else '')+desc
        if key in BUFFS:
            buff,kr,us=BUFFS[key]
            icon(png,buff,palette,glyph)
            for lang,label in zip(langs,[kr,us]):lang['effect.wuxia_rpg.'+buff]=label
        inputs=[dict(item=('wuxia_rpg:' if k in rows else 'minecraft:')+k) for k in ingredients.split()]
        data('recipe/'+raw,dict(type='minecraft:crafting_shapeless',category='misc',ingredients=inputs,result=dict(id='wuxia_rpg:'+raw,count=1)))
        unlock(raw,inputs[0]['item'])
        for mode in ['smelting','blasting']:
            recipe=key+'_from_'+mode
            data('recipe/'+recipe,dict(type='minecraft:'+mode,category='misc',ingredient=dict(item='wuxia_rpg:'+raw),
                result=dict(id='wuxia_rpg:'+key,count=1),experience=1.0,cookingtime=ticks))
            unlock(recipe,'wuxia_rpg:'+raw)
    for name,lang in zip(['ko_kr','en_us'],langs):asset('lang/'+name,lang)
    (root/'catalog.tsv').write_text(''.join(k+'\t'+v+'\n' for k,v in rows.items()),encoding='utf8',newline='\n')
