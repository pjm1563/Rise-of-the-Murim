from film_titles import timeline,header,label,encode,Path,gold,jade,ivory,slate,re,lang
a,b=timeline('Swordsman'),timeline('Witness')
raw=Path('Server.log').read_text('utf8',errors='replace')
assert a==b and len(a)==24
checks=re.findall(r'DOJO_CHECK (\w+) (\d+) (\d+) (\d+) (\d+) (true|false)',raw)
assert len(checks)==20
subs=header(1280,536)
notes=['검   /   사선 내려베기 · 횡베기 · 내려치기','도   /   넓은 칼날과 회전 베기','쌍검   /   양손 교차 연격','권갑   /   잽 · 스트레이트 · 돌진 올려치기',
       '창   /   중간 파지와 직선 찌르기','단검   /   짧은 거리의 연속 베기','부적   /   세로 파지와 진법 투척','표창   /   회전과 부채꼴 투척',
       '철선   /   부채꼴 관통 검기','사슬편   /   연속 타격과 회수','환단   /   입가로 들어 올려 삼키기','약주   /   호리병을 기울여 마시기','음식   /   씹어 먹기','회피 보법   /   왼쪽 Alt','다이아몬드 검   /   기본 시야와 휘두르기','현철중검   /   양손 파지와 강격','청죽유엽검   /   죽엽분광 · 세 갈래 속박 검기','낙일홍련도   /   홍련낙일 · 근거리 화염 베기','매화검   /   화산파 갑주 · 내려베기와 흩어지는 꽃잎','속박부   /   법진에서 솟아 대상을 묶는 사슬']
for i,(key,damage,maximum,count,qi,passed) in enumerate(checks):
    assert passed=='true',key
    start,length=a[800+i]
    end=start+length
    right='바닐라 검' if i==14 else '회피 내공 12' if i==13 else '복용 완료    ·    남은 수량 '+count if 10<=i<=12 else ('투척 잔탄' if i==7 else '남은 내구도')+f'     {int(maximum)-int(damage)}  /  {maximum}'
    for x,y,title,size,color,anchor in [
        (24,28,'무림 연무장',23,jade,4),(640,28,lang.get('item.wuxia_rpg.'+key,'다이아몬드 검'),30,gold,5),(1256,28,f'{i+1:02}    /    24',21,slate,6),
        (320,69,'1인칭    /    주 손 장착',21,ivory,5),(960,69,'3인칭    /    다른 클라이언트',21,ivory,5),
        (24,476,notes[i],23,jade,4),(1256,476,right,23,gold,6),
        (24,509,'Minecraft Java 1.21.1     /     Fabric     /     Rise of the Murim 1.1.4',18,slate,4),
        (1256,509,'전용 서버    ·    자동 조작    ·    Sodium 0.6.13    /    Iris 1.8.8',18,slate,6)]:
        subs+=label(start,end,x,y,title,size,color,anchor)
for i,(title,memo,mode) in enumerate([
    ('적양무군','황금 유적    /    먼저 접근해 공격 · 방패 · 화염 진법','선공형    ·    생명 310'),
    ('설령수호장','북해 성지    /    첫 피격 후 응전 · 방패 · 서리 진법','반격형    ·    생명 360'),
    ('강호성','구조물 배치 시험    /    본루와 좌우 누각 · 연결 회랑','47 × 47 블록'),
    ('지역 장로','화산 매화 · 마교 혈월 · 북해 한옥 · 중원 표국','네 지역 복식과 관모')]):
    start,length=a[820+i];end=start+length
    for x,y,text,size,color,anchor in [
        (24,28,'강호 기행',23,jade,4),(640,28,title,30,gold,5),(1256,28,f'{i+21}    /    24',21,slate,6),
        (320,69,'성곽 전경' if i==2 else '장로 정면' if i==3 else '1인칭    /    도전자',21,ivory,5),(960,69,'누각' if i==2 else '장로 측면' if i==3 else '3인칭    /    관전자',21,ivory,5),
        (24,476,memo,23,jade,4),(1256,476,mode,23,gold,6),
        (24,509,'Minecraft Java 1.21.1     /     Fabric     /     Rise of the Murim 1.1.4',18,slate,4),
        (1256,509,'전용 서버    ·    자동 조작    ·    Sodium 0.6.13    /    Iris 1.8.8',18,slate,6)]:
        subs+=label(start,end,x,y,text,size,color,anchor)
graph='[0:v][1:v]hstack,pad=1280:536:0:90:color=0x0b1b20,drawbox=x=639:y=90:w=2:h=360:c=0xc7b48b:t=fill'
encode(['-i','Swordsman.mp4','-i','Witness.mp4'],graph,'Murim-Courtyard-1.1.4',subs,end)
print(end,end/20)
