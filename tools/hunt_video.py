from film_titles import timeline,header,label,encode,Path,gold,jade,ivory,slate,re

actor=timeline('Swordsman')
other=timeline('Witness')
host=Path('Swordsman.log').read_text('utf8',errors='replace')
assert 'HUNT_OK' in host and actor==other and sorted(actor)==list(range(700,705))
start=190 if 'HUNT_START_TICK 190' in host else 130
kill=re.search(r'HUNT_KILL (\d+) sprint true jump true lunges (\d+) fog (\d+) late (\d+)',host)
second=re.search(r'HUNT_PHASE (\d+) HP ([\d.]+)',host)
mastery=dict(re.findall(r'HUNT_CREDIT (\w+) mastery (\d+) count 1',host))
assert len(mastery)==2 and kill and second
stages=[
    ('흑수사 토벌 의뢰','K   /   의뢰 · 숙련에서 자율 수락','공동 목표     흑수사 처치에 직접 참여'),
    ('보법 연무','걷기    →    전력 질주    →    도약과 착지','같은 동작을 두 시점에서 확인'),
    ('흑수사   /   생존 모드 2인전','의천검    ·    다이아몬드 방어구    ·    재생 III    ·    저항 I',''),
    ('전리품 회수','흑수사 독아    ·    독공 석판    ·    사천당가 공훈패','각 1개 드롭   /   3개 모두 회수'),
    ('의뢰 보상 수령','각자 세수단 1개    ·    숙련 +30    ·    공헌 +2',f"의천검 숙련도     {mastery['Swordsman']}    /    {mastery['Witness']}")
]
subs=header(1280,536)
for i,(title,caption,right) in enumerate(stages):
    s,length=actor[700+i]
    e=s+length
    subs+=label(s,e,24,28,'강호 의뢰록',23,jade,4)
    subs+=label(s,e,640,28,title,30,gold)
    subs+=label(s,e,1256,28,f'{i+1:02}    /    05',21,slate,6)
    subs+=label(s,e,320,69,'Swordsman    /    검객 1',21,ivory)
    subs+=label(s,e,960,69,'Witness    /    검객 2',21,ivory)
    subs+=label(s,e,24,476,caption,23,jade,4)
    if i==2:
        mid=s+round(length*(int(second[1])-start)/(int(kill[1])-start))
        subs+=label(s,mid,1256,476,'1단계    /    돌진 · 독니 · 독무',23,gold,6)
        subs+=label(mid,e,1256,476,'2단계    /    체력 절반 이하에서 가속',23,gold,6)
    else:
        subs+=label(s,e,1256,476,right,23,gold,6)
    subs+=label(s,e,24,509,'Minecraft Java 1.21.1     /     Fabric     /     Rise of the Murim 0.10.0',18,slate,4)
    subs+=label(s,e,1256,509,'로컬 멀티플레이    ·    자동 조작    ·    연무장 소환',18,slate,6)
graph='[0:v][1:v]hstack,pad=1280:536:0:90:color=0x0b1b20,drawbox=x=639:y=90:w=2:h=360:c=0xc7b48b:t=fill'
encode(['-i','Swordsman.mp4','-i','Witness.mp4'],graph,'Murim-Hunt',subs,e)
print(e,e/20)
