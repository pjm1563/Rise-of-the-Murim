# 병기별 무공과 이펙트 원본

고품질에서 전용 무공이 발동할 때 사용하는 레이어입니다. 발동 전의 투사체와 부착 단계에는 별도 공통 연출이 있습니다. 기본 연격과 저사양 설정은 무기군별 재생표를 사용합니다. 참격의 색과 크기는 MurimEffectType에 정의됩니다.

1.1.3에서는 [Brushwork.java](../src/client/java/kr/wuxia/effect/Brushwork.java)가 참격의 폭과 기울기, 매화 꽃잎, 댓잎, 부채살, 쌍검의 두 궤적과 부적의 팔괘를 그립니다. 아래 편집 파일은 이펙트의 바탕이 되는 레이어입니다. 팔을 바꾸면 기본 연격의 레이어와 검기가 함께 반전됩니다. 사슬편은 [FocusPoint.java](../src/main/java/kr/wuxia/FocusPoint.java)가 지형까지의 거리를 재서 궤적 길이를 제한합니다.

프로젝트의 상대 경로를 유지하려면 저장소의 studio와 src 폴더를 함께 받으세요. PNG를 불러온 뒤 시작 시점, 재생 길이와 크기를 조정할 수 있습니다.

| 병기 | 무공 | 편집 파일 | 주 효과와 잔상 (시작 프레임) |
| --- | --- | --- | --- |
| 호신부 | 호신결계 | [TALISMAN_WARD](../studio/weapons/TALISMAN_WARD.efkproj) | +0 cultivation_protection · +6 talisman_seal |
| 벽력부 | 뢰부 | [TALISMAN_THUNDER_BOLT](../studio/weapons/TALISMAN_THUNDER_BOLT.efkproj) | +0 talisman_lightning · +2 talisman_projectile_trail |
| 목검 | 목엽 | [SLASH_WOOD](../studio/weapons/SLASH_WOOD.efkproj) | +0 sword_qi_projectile · +3 fan_wind_particle |
| 철검 | 철선 | [SLASH_IRON](../studio/weapons/SLASH_IRON.efkproj) | +0 sword_thrust · +4 combat_metal_fragment |
| 매화검 | 매화삼련 | [SLASH_PLUM](../studio/weapons/SLASH_PLUM.efkproj) | +0 sword_trail · +5 dual_sword_flurry |
| 청강검 | 청류 | [SLASH_AZURE](../studio/weapons/SLASH_AZURE.efkproj) | +0 sword_qi_projectile · +2 fan_wind_trail |
| 자하검 | 자하 | [SLASH_PURPLE](../studio/weapons/SLASH_PURPLE.efkproj) | +0 sword_slash_diagonal · +3 cultivation_qi |
| 의천검 | 천강 | [SLASH_HEAVEN](../studio/weapons/SLASH_HEAVEN.efkproj) | +0 sword_thrust · +6 sword_cross_slash |
| 대도 | 횡단 | [SLASH_SABER](../studio/weapons/SLASH_SABER.efkproj) | +0 saber_qi_wave · +3 saber_trail |
| 흑월도 | 흑월 | [SLASH_BLACK_MOON](../studio/weapons/SLASH_BLACK_MOON.efkproj) | +0 saber_spin_slash · +4 dagger_shadow_trail |
| 혈마도 | 혈식 | [SLASH_BLOOD](../studio/weapons/SLASH_BLOOD.efkproj) | +0 saber_qi_wave · +4 combat_critical_spark |
| 도룡도 | 용염 | [SLASH_DRAGON](../studio/weapons/SLASH_DRAGON.efkproj) | +0 saber_ultimate · +5 talisman_fire |
| 행자봉 | 소풍 | [SLASH_STAFF](../studio/weapons/SLASH_STAFF.efkproj) | +0 spear_sweep · +5 combat_dust |
| 소림제마봉 | 복마 | [SLASH_SHAOLIN](../studio/weapons/SLASH_SHAOLIN.efkproj) | +0 spear_sweep · +3 cultivation_qi_ring |
| 백화창 | 백화 | [SLASH_SPEAR](../studio/weapons/SLASH_SPEAR.efkproj) | +0 spear_thrust · +1 spear_trail |
| 청룡언월도 | 청룡 | [SLASH_GLAIVE](../studio/weapons/SLASH_GLAIVE.efkproj) | +0 spear_sweep · +6 saber_qi_wave |
| 비표 | 비황 | [THROW_DART](../studio/weapons/THROW_DART.efkproj) | +0 throwing_star_piercing_trail · +2 throwing_star_metal_fragment |
| 독침 | 독사 | [THROW_POISON](../studio/weapons/THROW_POISON.efkproj) | +0 throwing_star_trail · +3 talisman_poison |
| 매화수리검 | 매화표 | [THROW_PLUM](../studio/weapons/THROW_PLUM.efkproj) | +0 throwing_star_spin · +2 fan_wind_particle |
| 천라지망침 | 천라 | [THROW_NET](../studio/weapons/THROW_NET.efkproj) | +0 throwing_star_multi_throw · +4 whip_binding |
| 철권갑 | 철산고 | [SLASH_KNUCKLE](../studio/weapons/SLASH_KNUCKLE.efkproj) | +0 gauntlet_impact · +2 combat_hit_spark |
| 금강권갑 | 금강쇄 | [SLASH_VAJRA](../studio/weapons/SLASH_VAJRA.efkproj) | +0 gauntlet_shockwave · +6 cultivation_protection |
| 한빙권갑 | 빙혼 | [SLASH_ICE_FIST](../studio/weapons/SLASH_ICE_FIST.efkproj) | +0 gauntlet_ground_impact · +3 talisman_ice |
| 청강검 | 청강일섬 | [SLASH_QINGGANG](../studio/weapons/SLASH_QINGGANG.efkproj) | +0 sword_thrust · +1 sword_trail |
| 현명철검 | 현명 | [SLASH_FROST](../studio/weapons/SLASH_FROST.efkproj) | +0 sword_qi_projectile · +4 talisman_ice |
| 패왕대도 | 패왕 | [SLASH_OVERLORD](../studio/weapons/SLASH_OVERLORD.efkproj) | +0 saber_heavy_slash · +7 saber_ground_shockwave |
| 금강권갑 | 금강벽 | [SLASH_GAUNTLET](../studio/weapons/SLASH_GAUNTLET.efkproj) | +0 gauntlet_palm_strike · +4 gauntlet_qi_charge |
| 월하빙검 | 빙월쌍섬 | [SLASH_MOON](../studio/weapons/SLASH_MOON.efkproj) | +0 sword_cross_slash · +6 cultivation_qi_ring |
| 적양환도 | 적양 | [SLASH_SUN](../studio/weapons/SLASH_SUN.efkproj) | +0 saber_qi_wave · +2 talisman_fire |
| 백호권갑 | 호아 | [SLASH_TIGER](../studio/weapons/SLASH_TIGER.efkproj) | +0 gauntlet_combo_impact · +5 combat_shockwave |
| 벽련비표 | 벽련 | [THROW_LOTUS](../studio/weapons/THROW_LOTUS.efkproj) | +0 throwing_star_spin · +3 cultivation_qi |
| 풍뢰창 | 벽력 | [SLASH_STORM](../studio/weapons/SLASH_STORM.efkproj) | +0 spear_piercing_qi · +2 talisman_lightning |
| 흑일언월도 | 일식 | [SLASH_ECLIPSE](../studio/weapons/SLASH_ECLIPSE.efkproj) | +0 spear_sweep · +4 dagger_shadow_burst |
| 유성단검 | 관통비도 | [THROW_DAGGER](../studio/weapons/THROW_DAGGER.efkproj) | +0 dagger_dash · +1 dagger_shadow_trail |
| 회풍수리검 | 회전표 | [THROW_SHURIKEN](../studio/weapons/THROW_SHURIKEN.efkproj) | +0 throwing_star_spin · +2 throwing_star_trail |
| 화염부 | 화염부 | [TALISMAN_FIRE](../studio/weapons/TALISMAN_FIRE.efkproj) | +0 talisman_fire · +6 talisman_paper_fragment |
| 빙결부 | 빙결부 | [TALISMAN_ICE](../studio/weapons/TALISMAN_ICE.efkproj) | +0 talisman_ice · +9 cultivation_qi_ring |
| 뇌전부 | 뇌전부 | [TALISMAN_THUNDER](../studio/weapons/TALISMAN_THUNDER.efkproj) | +0 talisman_charge · +8 talisman_lightning |
| 봉인속박부 | 봉인부 | [TALISMAN_BIND](../studio/weapons/TALISMAN_BIND.efkproj) | +0 talisman_seal · +4 whip_binding |
| 기폭부 | 기폭부 | [TALISMAN_DETONATE](../studio/weapons/TALISMAN_DETONATE.efkproj) | +0 talisman_activation · +8 saber_ground_shockwave |
| 호신치유부 | 호신치유부 | [TALISMAN_HEAL](../studio/weapons/TALISMAN_HEAL.efkproj) | +0 talisman_healing · +6 cultivation_protection |
| 현철중검 | 현철붕산 | [SLASH_HEAVY](../studio/weapons/SLASH_HEAVY.efkproj) | +0 saber_heavy_slash · +5 combat_shockwave |
| 벽력파쇄검 | 벽력파쇄 | [SLASH_SUNDER](../studio/weapons/SLASH_SUNDER.efkproj) | +0 saber_downward_slash · +5 talisman_fire |
| 청운빙룡검 | 빙룡출수 | [SLASH_GLACIAL](../studio/weapons/SLASH_GLACIAL.efkproj) | +0 sword_slash_horizontal · +5 talisman_ice |
| 천음범종암기 | 범종진파 | [SKILL_SONIC](../studio/weapons/SKILL_SONIC.efkproj) | +0 combat_shockwave · +6 cultivation_qi_ring |
| 독침단검 | 독아 | [THROW_VIPER](../studio/weapons/THROW_VIPER.efkproj) | +0 dagger_short_slash · +2 talisman_poison |
| 비영표 | 삼영비표 | [THROW_SHADOW](../studio/weapons/THROW_SHADOW.efkproj) | +0 throwing_star_multi_throw · +1 dagger_shadow_trail |
| 쇄혼침통 | 쇄혼연침 | [THROW_SOUL](../studio/weapons/THROW_SOUL.efkproj) | +0 throwing_star_piercing_trail · +2 talisman_poison |
| 진법부 | 진법부 | [TALISMAN_FORMATION](../studio/weapons/TALISMAN_FORMATION.efkproj) | +0 talisman_seal · +10 talisman_ultimate |
| 뇌격부 | 뇌격부 | [TALISMAN_STRIKE](../studio/weapons/TALISMAN_STRIKE.efkproj) | +0 talisman_lightning · +4 combat_critical_spark |
| 단월도 | 단월승참 | [SLASH_CRESCENT](../studio/weapons/SLASH_CRESCENT.efkproj) | +0 saber_spin_slash · +4 saber_trail |
| 청운연검 | 청운유영 | [SLASH_SILK](../studio/weapons/SLASH_SILK.efkproj) | +0 sword_trail · +3 fan_wind_wave |
| 비취쌍검 | 비취쌍섬 | [SLASH_TWIN](../studio/weapons/SLASH_TWIN.efkproj) | +0 dual_sword_cross_slash · +5 dual_sword_flurry |
| 비취 철선 | 청풍관일 | [SLASH_FAN](../studio/weapons/SLASH_FAN.efkproj) | +0 fan_wind_wave · +2 fan_wind_particle |
| 구절 사슬편 | 구절쇄혼 | [SLASH_WHIP](../studio/weapons/SLASH_WHIP.efkproj) | +0 whip_s_curve · +5 whip_tip_crack |
| 청죽유엽검 | 죽엽분광 | [SLASH_BAMBOO](../studio/BambooRain.efkproj) | +0 sword_trail · +3 fan_wind_particle · +5 sword_thrust |
| 낙일홍련도 | 홍련낙일 | [SLASH_SUNSET](../studio/LotusDusk.efkproj) | +0 saber_heavy_slash · +4 saber_qi_wave · +7 combat_critical_spark |
