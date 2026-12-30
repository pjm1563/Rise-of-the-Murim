# Rise of the Murim

**Minecraft Java 1.21.1 · Fabric · 정식 버전 1.2.0 「독과 약수」**

[모드 JAR 다운로드](https://github.com/pjm1563/Rise-of-the-Murim/releases/download/v1.2.0/Rise-of-the-Murim-1.21.1-1.2.0.jar) · [릴리즈 노트](https://github.com/pjm1563/Rise-of-the-Murim/releases/tag/v1.2.0) · [양조록](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/brewing.md) · [명령어와 의뢰](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/commands.md) · [성능 보고서](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/performance.md)

검법·도법·권법·암기·부적술 가운데 한 계열을 선택해 열두 문파 중 한 곳에 입문하는 무협 RPG입니다. 문파의 무공과 심법을 익히고, 약초를 채집해 영단을 정련하거나 독을 빚어 보스를 상대하세요.

![강호성의 성벽과 본루](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/fortress.png?raw=1)

## 설치와 업데이트

1. **Minecraft Java 1.21.1**, **Java 21**, **Fabric Loader 0.20.1 이상**을 준비합니다.
2. 월드를 백업한 뒤 이전 무림 모드 JAR을 제거하고 `Rise-of-the-Murim-1.21.1-1.2.0.jar`를 프로필의 `mods` 폴더에 넣습니다. Fabric API 0.116.19와 PlayerAnimator 2.0.1이 내장되어 있습니다.
3. 멀티플레이에서는 서버와 모든 플레이어가 **같은 버전**을 설치하세요. 1.2.0에서 이펙트와 비급 동기화 형식이 바뀌었습니다. Sodium과 Iris는 선택 사항입니다.

모드 ID는 `wuxia_rpg`입니다. 설치 파일은 위의 릴리즈에서 받으세요. [1.2.0 소스](https://github.com/pjm1563/Rise-of-the-Murim/tree/v1.2.0)와 [개발 브랜치](https://github.com/pjm1563/Rise-of-the-Murim/tree/feature/murim-0.4)는 따로 관리합니다.

## 처음 시작하는 순서

1. 처음 받은 **체질 뽑기권 5장**을 한 번에 사용하세요. 후보 다섯 중 둘을 눌러 확정합니다. 선택을 미뤄도 후보가 저장됩니다. 이미 뽑기권을 받은 캐릭터에게는 다시 지급되지 않습니다.
2. **K**로 계열을 정하고 받은 입문 비급을 주 손에 들어 우클릭하세요. 체질 확정과 계열·문파 선택은 되돌릴 수 없습니다. 뽑기권을 사용하기 전에는 잃어버리지 않게 보관하세요.
3. **문파 나침반**을 우클릭하면 첫 번째 문파를, 잠행하면서 우클릭하면 두 번째 문파를 찾습니다. 부적술은 두 방식 모두 무당파를 찾습니다. 사부나 비석으로 입문하면 도포와 전용 비급 두 권을 받습니다. 이전 버전에서 가입했다면 소속 사부에게 잠행 우클릭으로 아직 배우지 않은 비급을 받으세요.
4. 비급을 읽은 뒤 **K → 무공 · 심법**에서 비급을 고르고 오른쪽 슬롯을 눌러 장착합니다. 같은 슬롯을 다시 누르면 해제됩니다. 계열 절기에는 해당 계열의 무기가 필요합니다.

| 계열 | 문파 나침반 | 잠행하며 나침반 사용 | 별도 사부 위치 |
| --- | --- | --- | --- |
| 검법 | 화산파 | 북해빙궁 | 벽력당은 황금 유적, 모용세가는 북해 성지 |
| 도법 | 마교 | 풍운도문 | — |
| 권법 | 소림사 | 개방 | — |
| 암기 | 사천당가 | 오독교 | 천음사는 운무 산맥 |
| 부적술 | 무당파 | 무당파 | — |

**크리에이티브**에서는 인벤토리의 **무림 · 병기와 비급** 탭에서 병기와 부적 57종, 비급 42종의 다섯 등급, 영약·영단 24종과 양조품의 원액·투척용·잔류형을 꺼낼 수 있습니다.

## 전투와 기본 조작

주 손에 병기를 들면 자동으로 무기별 자세를 취합니다. 쌍검·권갑·대검은 보조 손을 비워 양손 동작을 사용하세요. 매화검은 첫 타에 위에서 아래로 사선을 그리고, 봉인속박부에 맞은 적은 법진에서 뻗은 사슬에 묶입니다.

| 조작 | 동작 |
| --- | --- |
| 좌클릭 | 무기별 3연격 |
| 우클릭 | 검·도·쌍검·권갑·창·편은 방어와 패링, 단검·암기·철선은 투척 또는 시전 |
| 부적 우클릭 | 허공을 향하면 투척, 가까운 적이나 블록에는 직접 부착. 호신치유부는 파티원에게도 부착 가능 |
| Y / X / V | 무기 초식 / 장착 무공 1 / 장착 무공 2 |
| 왼쪽 Alt / R | 회피 보법으로 내공 12 소모 / 축지법 |
| Z / G / B | 혈염장 / 운기조식 / 무기 순환 |
| J / C / H | 상황별 약 / 금창약 / 청심환 |
| K / M / O | 수련록과 의뢰 / 기연 지도 / 환경설정과 HUD 편집 |

[수련록](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/training.png) · [무공과 심법](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/arts.png) · [체질과 기연](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/traits.png) · [환경설정](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/settings.png) · [병기별 무공 도감](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/weapon_effects.md)

## 양조와 연단술

**양조대**에 블레이즈 가루를 연료로 넣고 물병에 네더 사마귀를 섞어 어색한 물약을 만드세요. 완성된 독은 마시면 자신에게 걸립니다. 화약을 넣어 투척용으로, 투척용에 드래곤의 숨결을 넣어 잔류형으로 바꿀 수 있습니다.

| 양조품 | 재료 | 원액 효과 |
| --- | --- | --- |
| 청사독 | 어색한 물약 + 독감자 | 독 I 18초 |
| 빙수산 | 청사독 + 한옥 | 독 I 14초, 둔화 III 9초 |
| 흑수절명독 | 적련독 + 흑수사 독아 | 시듦 II 7초, 둔화 II 9초 |
| 영지회복탕 | 어색한 물약 + 천년영지 | 재생 I 30초, 흡수 I 60초 |

채팅창에 **`/murim brew`**를 입력하면 [독 8종과 약수 4종의 전체 조합법](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/brewing.md)을 볼 수 있습니다. 암기 살수에게서 독사 독낭을 얻어 청사독과 함께 양조하면 적련독이 됩니다.

**연단술**은 약재를 조합해 만든 미정련 영단을 화로나 용광로에서 1,200~2,400틱 동안 정련합니다. 입력 칸의 영단에 마우스를 올리면 남은 시간이 표시됩니다. [영단 재료와 복용 효과](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/alchemy.md)

## 문파 마을과 의뢰

**M → 기연 지도**에서 화산 매향촌, 마교 혈월채, 빙궁 설련촌, 중원 청풍진과 강호성을 찾으세요. 새 구조물은 아직 탐험하지 않은 청크에서 생성됩니다. 지역 장로와 거래하거나 문파 상자에서 비급과 영단 재료를 모을 수 있습니다.

![화산의 매화 장로, 마교의 혈월 장로, 북해의 한옥 장로, 중원의 표국 장로](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/elders.png?raw=1)

**K → 의뢰 · 숙련**에서 [의뢰 9개](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/commands.md) 중 하나를 수락하세요. 달성 후 같은 화면에서 보상을 받습니다. 적양무군 토벌 의뢰는 **낙일홍련도**, 설령수호장 토벌 의뢰는 **청죽유엽검**을 줍니다. 손에 든 병기의 숙련도와 다음 등급도 이곳에서 볼 수 있습니다.

[마을별 거래·상자 확률](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/regions.md) · [기본 무기 제작과 야생 상자](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/market.md) · [기연과 문파 거점](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/martial.md) · [흑수사 토벌](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/hunt.md)

## 돈 버는 법

| 방법 | 조건 | 보상 |
|---|---|---|
| 사냥 | 강호 도적 등 무림 일반 적을 직접 처치 | 동전 1개와 숙련 2 |
| 산적 토벌 | **K → 의뢰 · 숙련**에서 수락하고 산적 무사 4명 처치 후 보상 수령 | 은자 4개 |
| 강호 순례 | 의뢰 수락 후 서로 다른 기연 비석 2곳에서 수련하고 보상 수령 | 금자 1개 |
| 탐험 | 폐광·던전·고대 도시·사막 피라미드·난파선 등 [대상 상자](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/market.md) | 상자마다 40%로 동전 2~6개 |
| 보스 토벌 | 적양무군 또는 설령수호장 처치 | 바닥에 금자 1개 |

일반 상인을 우클릭해 **동전 10개 → 은자 1개**, **은자 10개 → 금자 1개**로 바꾸세요. 대장장이에게서 병기를 구입하고 [지역 장로](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/regions.md)에게서 약재와 비급을 구할 수 있습니다.

## 보스 도감과 드롭

[적양무군의 화염 진법](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/regent.png) · [설령수호장의 서리 진법](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/warden.png) · [다이아몬드 검의 1인칭 시야](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/diamond.png)

| 보스 · 체력 | 위치와 인식 | 전투 특징 | 확정 전리품 | 추가 확률 |
|---|---|---|---|---|
| 적양무군 · 310 | 황금 유적 · 선공 | 시야 안 18블록에서 인식. 검격, 정면 방어, 화염 진법과 3초 발화 | 금자 1, 매화 꽃잎 정수 2~4 | 화양단 35%, 벽력파쇄검 6% |
| 설령수호장 · 360 | 북해 성지 · 피격 후 반격 | 첫 타격을 받은 뒤 추적. 검격, 방패 방어, 서리 진법과 둔화 | 금자 1, 한옥 2~4 | 한빙단 35%, 청운빙룡검 6% |
| 흑수사 · 260 | 맹독 수림 · 선공 | 독기 돌진과 근접 맹독 공격. 체력 절반 이하에서 가속 | 흑수사 독아, 독공 석판, 사천당가 공훈패 각 1 | 없음 |
| 흑풍 대장 · 250 | 마교 요새 등 · 선공 | 전방 충격파와 원거리 공격. 체력 125 이하에서 부하 둘 소환, 전방위 공격 | 운철 주괴 1~3, 마교 혈정 3~6, 정화석 1~2 | 어검비행 40%, 도룡도 6% |

적양무군과 설령수호장이 **방패를 들어 올리면 뒤로 돌아가세요.** 방어 중 정면의 일반 공격 피해가 방어력 계산 전에 22%로 줄어듭니다. 큰 진법을 펼치면 28틱 후 폭발하므로 중심에서 5.5블록 밖으로 빠지세요. 추가 아이템 확률은 각각 독립적으로 판정합니다.

플레이어의 보스 처치 보상은 숙련 20, 공헌 10, 세력 공헌패 1개입니다. 사냥과 보스 처치 보상은 같은 차원에서 처치자 32블록 이내인 파티원도 받습니다. 표의 바닥 전리품은 한 번만 생성됩니다.

## 명령어와 서버 성능

| 권한 | 명령어 | 기능 |
| --- | --- | --- |
| 야생 | `/wuxia guide` · `/wuxia compass` | 입문서 재지급 · 문파 탐색 |
| 야생 | `/murim brew` · `/murim hitbox on` | 양조록 · 내 화면에 판정 범위 표시. `off`로 해제 |
| 관리자 | `/murim testall` | 시험 상자 15개 지급. 가방 15칸 필요 |
| 관리자 | `/murim benchmark full 1` | 10초 부하 시험. 강도 1·2·3에서 각각 목인 6·12·24기 소환 |
| 관리자 | `/murim benchmark clean` | 시험 즉시 중단 및 시험용 객체 정리 |

관리자 명령은 권한 레벨 2 이상에서 사용합니다. [전체 명령어와 의뢰 보상](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/commands.md)에서 파티·거점·이동·지형 탐색 명령을 확인하세요.

1.2.0은 서버 검사 **44개**, 아이템 모델 **178개**, 커스텀 효과 **102종**의 렌더링 검사를 통과했습니다. 전용 서버와 클라이언트 2개로 강도 3을 10초간 실행했을 때 평균 20.00 TPS, 최저 19.88 TPS, 평균 6.78 MSPT였습니다. GPU 없이 소프트웨어로 렌더링한 두 클라이언트는 14.3·13.1 FPS를 기록했습니다. [시험 조건과 결과](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/performance.md)

## 개발과 편집

[개발 가이드](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/WUXIA_1.21.1.md) · [Blockbench 검객 골격](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/studio/swordsmanship/sword.geo.json) · [동작 44개](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/studio/swordsmanship/animation.json) · [파지와 키프레임](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/blades.md) · [HUD 편집](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/UI_DESIGN_GUIDE.md) · [변경 내역](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/CHANGELOG.md)

<details>
<summary>이전 버전의 영상과 단계별 제작 자료</summary>

[이전 1.1.0 병기 10계열과 섭취·회피 영상](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/release/Murim-Dojo.mp4) · [흑수사 토벌 영상](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/release/Murim-Hunt.mp4) · [전투 조작과 내구도](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/hunt.md)

[2인 전투 영상](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/release/Murim-Hunt.mp4) · [보상과 검증 기록](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/hunt.md) · [변경 파일별 코드](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/release/Murim-Hunt.md) · [소스](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/release/Murim-Hunt-source.zip)

[전투 영상](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/release/Murim-Martial.mp4) · [자연 생성 영상](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/release/Murim-Wonders.mp4) · [지도와 조작법](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/martial.md) · [무기 시트](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/release/Murim-Armory.png) · [파일별 코드](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/release/Murim-Martial.md) · [소스](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/release/Murim-Martial-source.zip)

[마을과 거래 영상](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/release/Murim-Stage4.mp4) · [마을 찾기와 장로 가격표, 상자 확률](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/regions.md) · [파일별 코드](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/release/Murim-Stage4.md) · [소스와 마을 NBT](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/release/Murim-Stage4-source.zip)

[정련·복용 영상](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/release/Murim-Stage3.mp4) · [재료와 효과, 검사 기록](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/alchemy.md) · [파일별 코드](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/release/Murim-Stage3.md) · [소스와 모델](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/release/Murim-Stage3-source.zip)

[두 시점 전투 영상](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/release/Murim-Stage2.mp4) · [피해 측정과 조작법](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/phase2.md) · [파일별 전체 코드](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/release/Murim-Stage2.md) · [소스](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/release/Murim-Stage2-source.zip)

[효과 80종과 리소스 매핑](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/docs/effects.md) · [파일별 전체 코드](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/release/Murim-Stage1.md) · [소스와 Blockbench 원본](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/release/Murim-Stage1-source.zip)

[영상 탐색기](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/release/Murim-Player.html)에서 무기나 무공을 찾아 보세요. 로컬에서 열 때는 같은 폴더에 [전투](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/release/Murim-Combat.mp4)와 [탐방](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/release/Murim-World.mp4), 효과 영상 세 개를 함께 두세요. [이펙트 80종 시연](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/release/Murim-Effects.mp4)은 개별 타입을 렌더링한 영상입니다.

</details>

[보안 지원 범위](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/SECURITY.md) · [All Rights Reserved](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/License.md) · [내장 라이브러리 고지](https://github.com/pjm1563/Rise-of-the-Murim/blob/v1.2.0/THIRD_PARTY_LICENSES.md)
