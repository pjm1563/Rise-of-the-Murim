from pathlib import Path
from collections import Counter
import json, re, zipfile

root=Path(__file__).resolve().parents[1]
src=root/'src'
common=src/'main/java/kr/wuxia'
client=src/'client/java/kr/wuxia'
assets=src/'main/resources/assets/wuxia_rpg'
target=root/'release'
files=[common/'effect'/f'MurimEffect{part}.java' for part in ['Type','Entity','Manager']]
files.append(client/'effect/MurimEffectRenderer.java')
files.extend([common/f'{f}.java' for f in 'Wuxia Technique Bolt Combat Arts Gear Relics Actors SoundHelper'.split()])
files.extend([client/'client/WuxiaClient.java',client/'client/MotionTrack.java',client/'mixin/HandMixin.java',assets/'effect/core.json'])
def read(p):return p.read_text(encoding='utf8')
def relative(p):return p.relative_to(root).as_posix()
types=re.findall(r'^    ([A-Z_]+)\(([A-Z]+),(0x\w+),([\d.]+)[Ff]\)',read(files[0]),re.M)
forms=dict(re.findall(r'\b([A-Z]+)\((\d),\d+,',read(files[0])))
names=json.loads(read(assets/'lang/ko_kr.json'))
skills={fx:names.get('item.wuxia_rpg.'+key,key)+' · '+name for key,name,fx in re.findall(
    r'^    (\w+)\("([^"]+)",[\d.,]+,([A-Z_]+),Effect\.',read(common/'Technique.java'),re.M)}
catalog=dict(x.split('\t') for x in read(src/'main/resources/catalog.tsv').splitlines())
weapons={name for name,group in catalog.items() if group in {'sword','saber','staff','dart','fist','sigil'}}
assert len(weapons)==33
assert len(types)==len({t[0] for t in types})
assert all(t[1] in forms for t in types)
rows=['# Rise of the Murim · 1단계 이펙트 코어','',
'## 파일 분석','',
'| 파일 | 확인 결과 |','|---|---|',
'| §catalog.tsv§ · §Technique.java§ | 전투 장비 33종, 문파 절기 9종. 무기별 색과 크기는 제공된 §WeaponFxPalette.java§와 일치 |',
'| §effect_atlas.png§ | 256×128, 64×64 타일 8개. 참격·섬광·궤적·충돌·진법·충격파·파동·별빛 순서 |',
'| §effect_core.bbmodel§ → §assets/wuxia_rpg/effect/core.json§ | 원본 JSON과 동일. §core§와 §ring_x§의 치수, 각 면의 UV를 로딩할 때 읽음 |',
'| §model_glow.png§ · §model_shard.png§ | 32×32 발광 코어·파편 재질 |',
'| §MurimEffectManager§ · §MurimEffectEntity§ | 서버에서 생성하고 종류·크기·방향을 동기화. 충돌·저장 없이 수명 종료 시 제거 |',
'| §MurimEffectRenderer§ | 1.21.1 렌더 버퍼 사용. 엔티티 위치를 행렬에 중복 적용하지 않고 월드 방향·카메라·지면 기준으로 렌더링 |',
'| §ArtEffects.java§ | 기존 클라이언트 입자 루프 삭제. 시전 성공 시 서버에서 이펙트를 생성 |','',
'§MurimEffectManager.spawn(type, level, pos, yaw, pitch, scale)§','',
'## MurimEffectType 매핑','',
f'총 {len(types)}개. 단검·수리검, 신규 부적 6종과 신규 영단은 이번 단계에서 시각 효과만 등록했다. 아이템 동작·등급·제작법과 바이옴은 다음 단계에 속한다.','',
'| 종류 | 연결 대상 | 형태 | 칸 | RGB | 배율 |','|---|---|---|---:|---|---:|']
labels=dict(zip('SLASH_NORMAL SLASH_SPARK SLASH_CRITICAL THROW_DAGGER THROW_SHURIKEN THROW_FRAGMENT TRAIL_DAGGER TRAIL_SHURIKEN TRAIL_DASH TRAIL_FROST TRAIL_VENOM TALISMAN_FLIGHT TALISMAN_ATTACH TALISMAN_FIRE TALISMAN_ICE TALISMAN_THUNDER TALISMAN_BIND TALISMAN_DETONATE TALISMAN_HEAL SKILL_MANUAL SKILL_MEDITATE SKILL_STEP SKILL_PALM SKILL_SNOW SKILL_EMBER SKILL_ROAR SKILL_RAIN SKILL_SPRING SKILL_IRON'.split(),
'일반 검기|적중·받아치기|치명타|단검 투척|수리검 회전|파편|단검 잔상|수리검 잔상|축지|빙결 잔상|독기 잔상|부적 비행|부착 발광|화염부|빙결부|뇌전부|속박부|기폭부|치유부|비급 습득·기연|운기조식|도약|혈염장|설화검결|홍련도륜|사자후|취우독침|회춘결|철포삼'.split('|'),strict=True))
labels.update(SKILL_VOLCANIC='화산 충격파',SKILL_DEMON='마교 충격파',SKILL_NORTH='빙원 충격파',SKILL_CENTRAL='중원 충격파',
              ELIXIR_RECOVERY='회복',ELIXIR_FIRE='화염 승천',ELIXIR_BLOOD='혈기 폭발',ELIXIR_ICE='한기',ELIXIR_BREAKTHROUGH='돌파')
for key,form,rgb,size in sorted(types):
    label=skills.get(key) or labels[key]
    rows.append(f'| §{key}§ | {label.split(" · ")[-1] if key.startswith("SKILL_") else label} | {form} | {forms[form]} | §#{rgb[2:]}§ | {size} |')
rows.append('')
doc='\n'.join(rows).replace('§',chr(96))
(root/'docs/effects.md').write_text(doc,encoding='utf8',newline='\n')
for f in files:
    fence=chr(96)*3
    doc+='\n## '+relative(f)+'\n\n'+fence+f.suffix[1:]+'\n'+read(f).rstrip()+'\n'+fence+'\n'
(target/'Murim-Stage1.md').write_text(doc,encoding='utf8',newline='\n')
with zipfile.ZipFile(target/'Murim-Stage1-source.zip','w',compression=zipfile.ZIP_DEFLATED,compresslevel=9) as z:
    for d in ['src','gradle','tools']:
        for p in sorted((root/d).rglob('*')):
            if p.is_file() and p.suffix not in ('.pyc','.log','.tmp') and '__pycache__' not in p.parts:z.write(p,relative(p))
    for f in ['License.md','WUXIA_1.21.1.md','docs/field.md','gradlew','gradlew.bat','build.gradle','settings.gradle','gradle.properties','docs/effects.md','docs/market.md','release/Murim-Stage1.md']:
        if (root/f).is_file():z.write(root/f,f)
    z.write(assets/'effect/core.json','blockbench/effect_core.bbmodel')
    for name in ['model_glow.png','model_shard.png','effect_atlas.png']:z.write(assets/'textures/entity/effect'/name,'blockbench/'+name)
print(len(types),Counter(k.split('_')[0] for k,*_ in types),len(files))
