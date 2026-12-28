# Rise of the Murim · 1단계 이펙트 코어

## 파일 분석

| 파일 | 확인 결과 |
|---|---|
| `catalog.tsv` · `Technique.java` | 전투 장비 33종, 문파 절기 9종. 무기별 색과 크기는 제공된 `WeaponFxPalette.java`와 일치 |
| `effect_atlas.png` | 256×128, 64×64 타일 8개. 참격·섬광·궤적·충돌·진법·충격파·파동·별빛 순서 |
| `effect_core.bbmodel` → `assets/wuxia_rpg/effect/core.json` | 원본 JSON과 동일. `core`와 `ring_x`의 치수, 각 면의 UV를 로딩할 때 읽음 |
| `model_glow.png` · `model_shard.png` | 32×32 발광 코어·파편 재질 |
| `MurimEffectManager` · `MurimEffectEntity` | 서버에서 생성하고 종류·크기·방향을 동기화. 충돌·저장 없이 수명 종료 시 제거 |
| `MurimEffectRenderer` | 1.21.1 렌더 버퍼 사용. 엔티티 위치를 행렬에 중복 적용하지 않고 월드 방향·카메라·지면 기준으로 렌더링 |
| `ArtEffects.java` | 기존 클라이언트 입자 루프 삭제. 시전 성공 시 서버에서 이펙트를 생성 |

`MurimEffectManager.spawn(type, level, pos, yaw, pitch, scale)`

## MurimEffectType 매핑

총 80개. 단검·수리검, 신규 부적 6종과 신규 영단은 이번 단계에서 시각 효과만 등록했다. 아이템 동작·등급·제작법과 바이옴은 다음 단계에 속한다.

| 종류 | 연결 대상 | 형태 | 칸 | RGB | 배율 |
|---|---|---|---:|---|---:|
| `ELIXIR_BLOOD` | 혈기 폭발 | BURST | 3 | `#FF183E` | 1 |
| `ELIXIR_BREAKTHROUGH` | 돌파 | RISE | 4 | `#E6A3FF` | 1 |
| `ELIXIR_FIRE` | 화염 승천 | RISE | 4 | `#FF8027` | 1 |
| `ELIXIR_ICE` | 한기 | AURA | 6 | `#60E7FF` | 1 |
| `ELIXIR_RECOVERY` | 회복 | AURA | 6 | `#64FFB3` | 1 |
| `SKILL_ARRAY` | 천뢰진 | SEAL | 4 | `#FFE75B` | 1 |
| `SKILL_BARRAGE` | 만천화우 | STAR | 7 | `#99FF46` | 1 |
| `SKILL_BLOSSOMS` | 매화난무 | ARC | 0 | `#FF90BE` | 1 |
| `SKILL_CENTRAL` | 중원 충격파 | WAVE | 5 | `#42F4BF` | 1 |
| `SKILL_CHIME` | 금강진 | WAVE | 5 | `#FFF570` | 1 |
| `SKILL_DEMON` | 마교 충격파 | WAVE | 5 | `#BD2158` | 1 |
| `SKILL_DRAGON` | 항룡장 | ARC | 0 | `#FFA230` | 1 |
| `SKILL_EMBER` | 홍련도륜 | WAVE | 5 | `#FF6534` | 1 |
| `SKILL_FOG` | 오독연무 | WAVE | 5 | `#C55CFF` | 1 |
| `SKILL_GLACIER` | 빙백검강 | ARC | 0 | `#26DBFF` | 1 |
| `SKILL_IRON` | 철포삼 | SEAL | 4 | `#FFC558` | 1 |
| `SKILL_MANUAL` | 비급 습득·기연 | SEAL | 4 | `#FFD075` | 1 |
| `SKILL_MEDITATE` | 운기조식 | AURA | 6 | `#94F5DD` | 1 |
| `SKILL_NORTH` | 빙원 충격파 | WAVE | 5 | `#74DFFF` | 1 |
| `SKILL_PALM` | 혈염장 | CORE | 7 | `#FF6527` | 1 |
| `SKILL_RAIN` | 취우독침 | NEEDLE | 2 | `#A1FF3C` | 1 |
| `SKILL_ROAR` | 사자후 | WAVE | 5 | `#FFE483` | 1 |
| `SKILL_SCYTHE` | 혈월참 | SWEEP | 0 | `#F52761` | 1 |
| `SKILL_SNOW` | 설화검결 | SWEEP | 0 | `#8BEAFF` | 1 |
| `SKILL_SPRING` | 회춘결 | AURA | 6 | `#81FFAC` | 1 |
| `SKILL_STEP` | 도약 | PULSE | 6 | `#D7FFF6` | 1 |
| `SKILL_TORNADO` | 선풍참 | SWEEP | 0 | `#C5FFF7` | 1 |
| `SKILL_VOLCANIC` | 화산 충격파 | WAVE | 5 | `#FF753E` | 1 |
| `SLASH_AZURE` | 청강검 · 청류 | ARC | 0 | `#59FAD4` | 1.04 |
| `SLASH_BLACK_MOON` | 흑월도 · 흑월 | SWEEP | 0 | `#E5CBFF` | 1.14 |
| `SLASH_BLOOD` | 혈마도 · 혈식 | SWEEP | 0 | `#FF3644` | 1.16 |
| `SLASH_CRITICAL` | 치명타 | HIT | 3 | `#FFA352` | 1 |
| `SLASH_DRAGON` | 도룡도 · 용염 | ARC | 0 | `#FFE891` | 1.18 |
| `SLASH_ECLIPSE` | 흑일언월도 · 일식 | SWEEP | 0 | `#FF5733` | 1.14 |
| `SLASH_FROST` | 현명철검 · 현명 | ARC | 0 | `#6BE3FF` | 1.08 |
| `SLASH_GAUNTLET` | 금강권갑 · 금강벽 | WAVE | 5 | `#61F9BD` | 0.96 |
| `SLASH_GLAIVE` | 청룡언월도 · 청룡 | SWEEP | 0 | `#86FCD6` | 1.12 |
| `SLASH_HEAVEN` | 의천검 · 천강 | ARC | 0 | `#78FFF6` | 1.16 |
| `SLASH_ICE_FIST` | 한빙권갑 · 빙혼 | HIT | 3 | `#64E3FF` | 0.92 |
| `SLASH_IRON` | 철검 · 철선 | ARC | 0 | `#E3BC7C` | 1.00 |
| `SLASH_KNUCKLE` | 철권갑 · 철산고 | HIT | 3 | `#D5E7EC` | 0.86 |
| `SLASH_MOON` | 월하빙검 · 빙월쌍섬 | ARC | 0 | `#8EFFF5` | 1.15 |
| `SLASH_NORMAL` | 일반 검기 | ARC | 0 | `#85FFF3` | 1 |
| `SLASH_OVERLORD` | 패왕대도 · 패왕 | SWEEP | 0 | `#FFDA77` | 1.20 |
| `SLASH_PLUM` | 매화검 · 매화삼련 | ARC | 0 | `#FFDCE9` | 1.02 |
| `SLASH_PURPLE` | 자하검 · 자하 | ARC | 0 | `#D599FF` | 1.08 |
| `SLASH_QINGGANG` | 청강검 · 청강일섬 | ARC | 0 | `#49F4CC` | 1.04 |
| `SLASH_SABER` | 대도 · 횡단 | SWEEP | 0 | `#FBD38B` | 1.12 |
| `SLASH_SHAOLIN` | 소림제마봉 · 복마 | SWEEP | 0 | `#FFF59C` | 1.02 |
| `SLASH_SPARK` | 적중·받아치기 | SPARK | 1 | `#FFF2AC` | 1 |
| `SLASH_SPEAR` | 백화창 · 백화 | NEEDLE | 2 | `#FFBCBE` | 1.02 |
| `SLASH_STAFF` | 행자봉 · 소풍 | SWEEP | 0 | `#FFE3AA` | 0.96 |
| `SLASH_STORM` | 풍뢰창 · 벽력 | NEEDLE | 2 | `#71F4FF` | 1.14 |
| `SLASH_SUN` | 적양환도 · 적양 | SWEEP | 0 | `#FFD969` | 1.20 |
| `SLASH_TIGER` | 백호권갑 · 호아 | ARC | 0 | `#FFF8AB` | 0.94 |
| `SLASH_VAJRA` | 금강권갑 · 금강쇄 | HIT | 3 | `#5BE0AA` | 0.90 |
| `SLASH_WOOD` | 목검 · 목엽 | ARC | 0 | `#EBC47D` | 0.92 |
| `TALISMAN_ATTACH` | 부착 발광 | MARK | 4 | `#FFFF9F` | 1 |
| `TALISMAN_BIND` | 속박부 | SEAL | 4 | `#B488FF` | 1 |
| `TALISMAN_DETONATE` | 기폭부 | SEAL | 4 | `#FF2456` | 1 |
| `TALISMAN_FIRE` | 화염부 | SEAL | 4 | `#FF6326` | 1 |
| `TALISMAN_FLIGHT` | 부적 비행 | CORE | 7 | `#FFE7A4` | 1 |
| `TALISMAN_HEAL` | 치유부 | SEAL | 4 | `#6AFFBD` | 1 |
| `TALISMAN_ICE` | 빙결부 | SEAL | 4 | `#61DEFF` | 1 |
| `TALISMAN_THUNDER` | 뇌전부 | SEAL | 4 | `#F6E14B` | 1 |
| `TALISMAN_THUNDER_BOLT` | 벽력부 · 뢰부 | CORE | 7 | `#FFD062` | 1.10 |
| `TALISMAN_WARD` | 호신부 · 호신결계 | SEAL | 4 | `#83FFD3` | 1.06 |
| `THROW_DAGGER` | 단검 투척 | NEEDLE | 2 | `#8DFCE8` | 1 |
| `THROW_DART` | 비표 · 비황 | NEEDLE | 2 | `#4BE8D2` | 0.78 |
| `THROW_FRAGMENT` | 파편 | SHARD | 3 | `#95EFFF` | 1 |
| `THROW_LOTUS` | 벽련비표 · 벽련 | STAR | 7 | `#EDFF9B` | 0.84 |
| `THROW_NET` | 천라지망침 · 천라 | NEEDLE | 2 | `#D590FF` | 0.76 |
| `THROW_PLUM` | 매화수리검 · 매화표 | STAR | 7 | `#FFBCD2` | 0.82 |
| `THROW_POISON` | 독침 · 독사 | NEEDLE | 2 | `#ACFF45` | 0.72 |
| `THROW_SHURIKEN` | 수리검 회전 | STAR | 7 | `#AAD6FF` | 1 |
| `TRAIL_DAGGER` | 단검 잔상 | STREAK | 2 | `#94FFF3` | 1 |
| `TRAIL_DASH` | 축지 | STREAK | 2 | `#F1FFF4` | 1 |
| `TRAIL_FROST` | 빙결 잔상 | STREAK | 2 | `#6FACFF` | 1 |
| `TRAIL_SHURIKEN` | 수리검 잔상 | STAR | 7 | `#D4A8FF` | 1 |
| `TRAIL_VENOM` | 독기 잔상 | STREAK | 2 | `#B1FF38` | 1 |
