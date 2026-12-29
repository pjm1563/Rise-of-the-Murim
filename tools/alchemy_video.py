from film_titles import timeline,header,label,encode,Path,gold,jade,ivory,slate,re
from verify_alchemy import check

check(Path.cwd())
actor=timeline('Swordsman')
observer=timeline('Witness')
server=Path('Swordsman.log').read_text('utf8',errors='replace')
cards=[
    ('소환단   /   화로','천년영지 · 꿀이 든 병 · 밀','1,200틱   /   60초'),
    ('세수단   /   용광로','백옥 · 천년영지 · 혈련 · 자수정 조각','2,400틱   /   120초'),
    ('세수단   /   정련 완료','대기 구간 생략   ·   마지막 70틱부터','두 설비 동시 정련'),
    ('소환단','체력 +12    내공 +40    최대 내공 +10','영구 상한 증가  1 / 3'),
    ('화양단','화염 무공 +30%    화염 저항 60초','홍련도륜'),
    ('한빙단','빙결 무공 +30%    방어력 +4    화염 저항 60초','설화검결'),
    ('혈마단','공격 +35%    치명타 +25%p    2초마다 체력 −1','유성단검'),
    ('세수단','기본 공격력 +1    최대 체력 +2','영구 상한 증가  1 / 3')
]
subs=header(1280,536)
frames=0
for n,(i,card) in enumerate(zip([300,301,302,310,311,312,313,314],cards),1):
    name,detail,right=card
    if i in (311,312,313):
        result=re.search(rf'ACTION {i} (\d+) .*?피해 ([\d.]+)',server)
        right+=f'   /   직접 피해 {result[2]}'
    assert actor[i]==observer[i]
    offset,length=actor[i]
    s,e=frames,frames+length
    assert offset==s
    frames=e
    subs+=label(s,e,24,28,'무림   /   03   연단술',22,jade,4)
    subs+=label(s,e,640,28,name,31,gold)
    subs+=label(s,e,1256,28,f'{n:02}     /     08',21,slate,6)
    left='플레이어 1' if i<310 else '복용자  ·  1인칭'
    other='플레이어 2' if i<310 else '다른 클라이언트  ·  관전자'
    if i==302:left+='  ·  용광로';other+='  ·  화로'
    subs+=label(s,e,320,70,left,20,ivory)
    subs+=label(s,e,960,70,other,20,ivory)
    subs+=label(s,e,24,477,detail,24,jade,4)
    subs+=label(s,e,1256,477,right,25,gold,6)
    subs+=label(s,e,24,510,'Minecraft Java 1.21.1     /     Fabric     /     Rise of the Murim 0.7.0',18,slate,4)
    note='입력 칸에 마우스를 올려 남은 시간 확인' if i<310 else '효과와 전투 결과는 서버에서 계산'
    if i==314:note='혈마단의 체력 소모가 이어지는 상태'
    subs+=label(s,e,1256,510,note,19,slate,6)
def zoom(i):
    return (f'[{i}:v]split=2[ui{i}][world{i}];'
            f'[ui{i}]trim=end_frame=240,setpts=PTS-STARTPTS,crop=384:216:208:72,scale=640:360:flags=lanczos,setsar=1[panel{i}];'
            f'[world{i}]trim=start_frame=240,setpts=PTS-STARTPTS,setsar=1[play{i}];'
            f'[panel{i}][play{i}]concat=n=2:v=1:a=0[view{i}];')
graph=zoom(0)+zoom(1)+'[view0][view1]hstack,pad=1280:536:0:90:color=0x0b1b20,drawbox=x=639:y=90:w=2:h=360:c=0xc7b48b:t=fill'
encode(['-i','Swordsman.mp4','-i','Witness.mp4'],graph,'Murim-Stage3',subs,frames)
print(frames,frames/20)
