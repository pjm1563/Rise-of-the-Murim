# 강호 명령어 · Fabric 1.21.1 / 모드 1.2.0

대괄호 안은 생략할 수 있습니다. 꺾쇠 안에는 실제 값을 넣습니다. 다른 모드가 같은 명령어를 먼저 등록하면 그 명령어가 우선합니다.

## 야생 · 치트 OFF

| 채팅에 입력 | 기능 |
| --- | --- |
| `/wuxia`, `/wuxia guide` | 안내와 입문서 재지급 |
| `/wuxia compass` | 입문한 문파의 위치 탐색 |
| `/murim quest take <번호>`, `/murim quest cancel <번호>`, `/murim quest claim <번호>` | 의뢰 수락, 포기, 보상 수령 |
| `/murim brew` | [무림 양조록](brewing.md)에서 독 8종과 약수 4종의 조합과 효력 확인 |
| `/murim hitbox [on 또는 off]` | 내 화면의 투사체·대상·범위·각도 표시 전환 |
| `/sethome [이름]`, `/home [이름]`, `/delhome [이름]` | 개인 거점 저장, 이동, 삭제. 이름을 생략하면 기본 거점을 사용 |
| `/homes` | 이동할 거점 선택. 기본 거점을 최대 8초간 미리 준비 |
| `/spawn`, `/back`, `/warp [이름]` | 월드 시작 지점, 이전 지점, 공용 워프 목록 또는 이동 |
| `/tpa <플레이어>`, `/tpahere <플레이어>` | 찾아가기, 내 쪽으로 초대하기. 60초 동안 유효 |
| `/tpaccept` 또는 `/tpyes`, `/tpdeny` 또는 `/tpno` | 이동 수락, 거절 |
| `/tptoggle`, `/tpcancel` | 수신 전환, 보낸 요청 또는 대기 중 이동 취소 |
| `/party create`, `/party invite <플레이어>`, `/party accept`, `/party deny` | 파티 생성, 초대, 수락, 거절 |
| `/party`, `/p <내용>`, `/party tp [플레이어]` | 상태, 파티 채팅, 파티원에게 이동 요청 |
| `/party leave`, `/party kick <플레이어>` | 탈퇴, 파티장의 추방 |

상단과 대장간의 교환 버튼이 `/wuxia buy <NPC 번호> <상품 번호>`를 실행합니다. 가까이서 NPC와 대화해 구매하세요. 거점 이름에는 글자, 숫자, 밑줄, 붙임표를 28자까지 쓸 수 있습니다. 이동을 기다리는 중에 4블록보다 멀리 움직이면 취소됩니다.

### 의뢰 번호

입문 후 한 번에 한 건을 수락합니다. **K → 의뢰 · 숙련**에서 진행 상황을 확인합니다. 완료 보상을 받은 같은 의뢰는 24,000틱 후 다시 받을 수 있습니다.

| 번호 | 조건 | 물품 보상 |
| --- | --- | --- |
| 1 | 산적 무사 4명 처치 | 은자 4개 |
| 2 | 30초 운기조식 | 청심환 2개 |
| 3 | 다른 기연 비석 2곳 수련 | 금자 1개 |
| 4 | 병기로 적대 몹 10회 적중 | 금창약 4개 |
| 5 | 흑수사 토벌 참여 | 세수단 1개 |
| 6 | 강호성 비석 수련 | 은자 5개 |
| 7 | 적양무군 토벌 | 낙일홍련도 |
| 8 | 설령수호장 토벌 | 청죽유엽검 |
| 9 | 다른 기연 비석 8곳 수련 | 금자 3개 |

## 치트 ON · 전용 서버는 명령어 권한 2 이상

크리에이티브 모드에 들어가도 서버 권한은 바뀌지 않습니다. 모드 지급과 워프 등록 명령은 플레이어로 실행하세요.

| 채팅에 입력 | 기능 |
| --- | --- |
| `/murim testall` | 시험 상자에 무기, 부적, 영약, 미정련 영단, 5등급 비급, 투척 독과 약수 지급. 가방에 15칸이 필요합니다 |
| `/murim benchmark full <1~3>` | [10초 부하 시험](performance.md). 플레이어 위치에 강도별 목인 6·12·24기 소환. 서버당 한 번에 한 명만 실행 |
| `/murim benchmark clean` | 시험 전용 객체를 즉시 제거. 서버 콘솔에서도 사용 가능 |
| `/setwarp <이름>` | 현재 위치를 공용 워프로 저장 |
| `/gamemode creative`, `/gamemode survival`, `/gamemode spectator` | 크리에이티브, 생존, 관전 |
| `/give @s wuxia_rpg:bamboo_sword`, `/give @s wuxia_rpg:sunset_saber` | 신규 검과 도 시험 |
| `/locate structure wuxia_rpg:jianghu_fortress` | 강호성 탐색 |
| `/locate structure wuxia_rpg:golden_vault`, `/locate structure wuxia_rpg:north_sanctuary` | 적양무군과 설령수호장의 거점 탐색 |
| `/locate biome wuxia_rpg:volcanic_peaks`, `/locate biome wuxia_rpg:demonic_wastes` | 화산과 마교 탐색 |
| `/locate biome wuxia_rpg:north_sea_ice`, `/locate biome wuxia_rpg:central_plains` | 북해와 중원 탐색 |
