# 검객의 길 · 파지와 타격

## Blockbench에서 동작 불러오기

[편집본](../release/Wuxia-Studio-1.21.1.zip)을 풀고 `studio/swordsmanship`의 모델을 엽니다. 애니메이션 탭에서 JSON을 가져오고 이름 끝의 `idle`, `rise`, `cut`, `down`을 차례대로 재생합니다. 모델의 칼날은 파지 확인용입니다. 실제 게임 아이템은 편집본의 Blockbench 폴더에 있습니다.

| 모델 | 애니메이션 |
| --- | --- |
| [검](../studio/swordsmanship/sword.geo.json) | [검 대기와 3연격](../studio/swordsmanship/sword.animation.json) |
| [대검](../studio/swordsmanship/greatsword.geo.json) | [전체 파일](../studio/swordsmanship/animation.json)의 `animation.murim.heavy.*` |
| [쌍검](../studio/swordsmanship/dual.geo.json) | [전체 파일](../studio/swordsmanship/animation.json)의 `animation.murim.dual.*` |

## 파지

검 대기 자세에서 오른쪽 위팔은 바깥쪽으로 14° 벌리고 아래팔을 32° 굽힙니다. 오른손 손목의 로컬 회전은 X −40°, Y −3°, Z −6°입니다. 검신의 장착축까지 합치면 옆에서 본 칼끝이 전방으로 약 40° 올라갑니다. 왼팔은 살짝 뒤로 빼고 몸통 회전만큼 머리가 반대 방향으로 돌아갑니다. 1인칭은 화면 비율에 따라 바깥쪽으로 손을 옮기고, 뽑을 때 아래에서 들어 올립니다.

신체의 기준점 Y는 허리 12, 상체 18, 머리 24입니다. 양쪽 위팔 22, 아래팔 18, 손 12, 허벅지 12, 종아리 6을 사용합니다. 신체 13개 본 외에 검신이 한 개, 쌍검은 두 개 붙어 있습니다.

## 검 1타 타이밍

| 경과 시간 | 동작 |
| --- | --- |
| 0~75ms | 허리를 먼저 틀어 힘을 모음 |
| 100 / 120 / 140ms | 어깨, 팔꿈치, 손목 순으로 준비 동작이 정점에 도달 |
| 153~184ms | 몸통과 팔을 풀어 칼끝을 목표에 뻗음 |
| 200ms | 정상 20 TPS에서 서버가 4틱째 판정. 쌍검과 사슬편은 6틱째에 후속 판정 |
| 212~327ms | 손목이 뒤따라가며 베기와 반동을 마무리 |
| 550ms | 대기 자세로 복귀. 대기 동작은 2.4초 주기 |

모든 본의 회전 키는 Catmull–Rom 방식으로 보간합니다. `tools/blade_rig.py`에서 편집본, 관절 데이터와 PlayerAnimator 파일을 함께 만듭니다. Java판에서는 검·도·단검·쌍검의 플레이어 피부와 소매에 위아래 관절을 분리해 적용합니다. 갑옷 모델은 기존 구조를 유지합니다. 대검에는 두 손을 손잡이에 맞추는 별도 계산을 사용합니다. 다른 무기는 PlayerAnimator, 무기별 기존 동작과 아이템 모델 조정을 조합합니다.

## 이펙트 편집

[무공별 원본 목록](weapon_effects.md)에서 원하는 병기를 찾으세요. 두 신규 무기의 Effekseer 편집본은 [죽엽분광](../studio/BambooRain.efkefc)과 [홍련낙일](../studio/LotusDusk.efkefc)입니다. 모드는 전용 엔티티와 렌더러로 시트의 재생 순서, 크기와 시간차를 적용합니다.

기존 55종의 레이어 설계는 `tools/signatures.py`에서 편집하고 신규 2종은 `studio/*.efkproj`에서 조정합니다. `python tools/sheet_fx.py`는 55개 프로젝트와 게임용 재생표를 다시 만듭니다. 기존 파일을 직접 고쳤다면 백업하세요. `.efkefc`만 수정해도 게임에 자동으로 반영되지는 않습니다.
