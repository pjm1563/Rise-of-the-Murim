import json,re

PAIRS="""SLASH_WOOD sword_qi_projectile fan_wind_particle 3.1 3
SLASH_IRON sword_thrust combat_metal_fragment 2.6 4
SLASH_PLUM sword_trail dual_sword_flurry 3.5 5
SLASH_AZURE sword_qi_projectile fan_wind_trail 3.8 2
SLASH_PURPLE sword_slash_diagonal cultivation_qi 4.2 3
SLASH_HEAVEN sword_thrust sword_cross_slash 3.7 6
SLASH_QINGGANG sword_thrust sword_trail 3.6 1
SLASH_FROST sword_qi_projectile talisman_ice 2.9 4
SLASH_MOON sword_cross_slash cultivation_qi_ring 3.8 6
SLASH_SABER saber_qi_wave saber_trail 3.6 3
SLASH_BLACK_MOON saber_spin_slash dagger_shadow_trail 3.4 4
SLASH_BLOOD saber_qi_wave combat_critical_spark 3.2 4
SLASH_DRAGON saber_ultimate talisman_fire 2.8 5
SLASH_OVERLORD saber_heavy_slash saber_ground_shockwave 4.2 7
SLASH_SUN saber_qi_wave talisman_fire 3.8 2
SLASH_STAFF spear_sweep combat_dust 3.3 5
SLASH_SHAOLIN spear_sweep cultivation_qi_ring 4 3
SLASH_SPEAR spear_thrust spear_trail 3 1
SLASH_GLAIVE spear_sweep saber_qi_wave 3.9 6
SLASH_STORM spear_piercing_qi talisman_lightning 3.4 2
SLASH_ECLIPSE spear_sweep dagger_shadow_burst 3.5 4
SLASH_KNUCKLE gauntlet_impact combat_hit_spark 2.6 2
SLASH_VAJRA gauntlet_shockwave cultivation_protection 3.9 6
SLASH_ICE_FIST gauntlet_ground_impact talisman_ice 3.8 3
SLASH_GAUNTLET gauntlet_palm_strike gauntlet_qi_charge 3.7 4
SLASH_TIGER gauntlet_combo_impact combat_shockwave 4 5
THROW_DART throwing_star_piercing_trail throwing_star_metal_fragment 2.2 2
THROW_POISON throwing_star_trail talisman_poison 2.3 3
THROW_PLUM throwing_star_spin fan_wind_particle 2.5 2
THROW_NET throwing_star_multi_throw whip_binding 3.2 4
THROW_LOTUS throwing_star_spin cultivation_qi 2.9 3
TALISMAN_THUNDER_BOLT talisman_lightning talisman_projectile_trail 3.6 2
TALISMAN_WARD cultivation_protection talisman_seal 4 6
THROW_DAGGER dagger_dash dagger_shadow_trail 2.8 1
THROW_SHURIKEN throwing_star_spin throwing_star_trail 3.2 2
TALISMAN_FIRE talisman_fire talisman_paper_fragment 3.8 6
TALISMAN_ICE talisman_ice cultivation_qi_ring 4.6 9
TALISMAN_THUNDER talisman_charge talisman_lightning 4.4 8
TALISMAN_BIND talisman_seal whip_binding 3.9 4
TALISMAN_DETONATE talisman_activation saber_ground_shockwave 4.4 8
TALISMAN_HEAL talisman_healing cultivation_protection 4.5 6
SLASH_HEAVY saber_heavy_slash combat_shockwave 4.5 5
SLASH_SUNDER saber_downward_slash talisman_fire 4.2 5
SLASH_GLACIAL sword_slash_horizontal talisman_ice 3.5 5
SKILL_SONIC combat_shockwave cultivation_qi_ring 4.8 6
THROW_VIPER dagger_short_slash talisman_poison 2.9 2
THROW_SHADOW throwing_star_multi_throw dagger_shadow_trail 2.8 1
THROW_SOUL throwing_star_piercing_trail talisman_poison 2.5 2
TALISMAN_FORMATION talisman_seal talisman_ultimate 4.1 10
TALISMAN_STRIKE talisman_lightning combat_critical_spark 3.5 4
SLASH_CRESCENT saber_spin_slash saber_trail 3.9 4
SLASH_SILK sword_trail fan_wind_wave 4.1 3
SLASH_TWIN dual_sword_cross_slash dual_sword_flurry 3.6 5
SLASH_FAN fan_wind_wave fan_wind_particle 4 2
SLASH_WHIP whip_s_curve whip_tip_crack 3.6 5"""

def generate(root,create,read,layers):
    studio=root/'studio'
    directory=studio/'weapons'
    directory.mkdir(exist_ok=True)
    table={'SLASH_BAMBOO':'BambooRain','SLASH_SUNSET':'LotusDusk'}
    for row in PAIRS.splitlines():
        fx,body,echo,scale,delay=row.split()
        assert fx not in table
        table[fx]='weapons/'+fx
        file=directory/(fx+'.efkproj')
        create([(body,4.6 if fx.startswith('THROW_') else 5,0),(echo,float(scale),int(delay))],file)
        layers[fx]=read(file)
    res=root/'src/main/resources'
    art=res/'assets/wuxia_rpg'
    strings=json.loads((art/'lang/ko_kr.json').read_bytes())
    tracks=json.loads((art/'effect/tracks.json').read_bytes())
    moves=(root/'src/main/java/kr/wuxia/Technique.java').read_text('utf8')
    index={k:(name,fx) for k,name,fx in re.findall(r'^    (\w+)\("([^"]+)",[^\n]+?,([A-Z_0-9]+),Effect\.',moves,re.M)}
    rows=['# 병기별 무공과 이펙트 원본','',
          '고품질에서 전용 무공이 발동할 때 사용하는 레이어입니다. 발동 전의 투사체와 부착 단계에는 별도 공통 연출이 있습니다. 기본 연격과 저사양 설정은 무기군별 재생표를 사용합니다. 참격의 색과 크기는 MurimEffectType에 정의됩니다.','',
          '프로젝트의 상대 경로를 유지하려면 저장소의 studio와 src 폴더를 함께 받으세요. PNG를 불러온 뒤 시작 시점, 재생 길이와 크기를 조정할 수 있습니다.','',
          '| 병기 | 무공 | 편집 파일 | 주 효과와 잔상 (시작 프레임) |','| --- | --- | --- | --- |']
    seen=set()
    for key,kind in (r.split('\t') for r in (res/'catalog.tsv').read_text('utf8').splitlines()):
        if kind not in ('sigil','staff','sword','saber','fist','dart'):continue
        name,fx=index[key]
        assert fx in tracks and fx not in seen
        seen.add(fx)
        path=table[fx]
        entries=layers[path if '/' not in path else fx]
        sheets=' · '.join('+'+str(d)+' '+s for s,_,d,_ in entries)
        rows.append(f"| {strings['item.wuxia_rpg.'+key]} | {name} | [{fx}](../studio/{path}.efkproj) | {sheets} |")
    assert seen==table.keys() and len(seen)==57
    assert len({tuple(v[0] for v in layers[fx if fx in layers else table[fx]]) for fx in seen})==57
    (root/'docs/weapon_effects.md').write_text('\n'.join(rows)+'\n',encoding='utf8',newline='\n')
