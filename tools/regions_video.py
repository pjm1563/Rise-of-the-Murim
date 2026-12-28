from film_titles import timeline,header,label,encode,Path,gold,jade,ivory,slate,re
from verify_regions import check

check(Path.cwd())
actor=timeline('Swordsman')
observer=timeline('Witness')
server=Path('Swordsman.log').read_text('utf8',errors='replace')
cards=[
    ('화산파   /   매향촌','장경각과 연무장','매화 꽃잎 정수','매화난무','HUASHAN'),
    ('마교   /   혈월채','흑석 제단과 마공 수련장','혈련','혈월참','DEMON'),
    ('북해빙궁   /   설련촌','설궁과 한빙동굴','만년설삼','빙백검강','NORTH'),
    ('강호 중원   /   청풍진','객잔과 표국, 비무대','천년영지','천산비표술','CENTRAL')
]
subs=header(1280,536)
frames=0
filters=[]
for n,(town,land,herb,book,region) in enumerate(cards):
    xyz=re.search(r'NATURAL '+region+r' 20790401 ([-0-9, ]+) wuxia_rpg:',server)[1]
    for purchase in (False,True):
        index=(410 if purchase else 400)+n
        assert actor[index]==observer[index]
        offset,length=actor[index]
        if purchase:
            offset+=19;length-=23
        s,e=frames,frames+length
        frames=e
        for player in (0,1):
            crop=',scale=640:360:flags=lanczos'
            filters.append(f'[{player}:v]trim=start_frame={offset}:end_frame={offset+length},setpts=PTS-STARTPTS{crop},setsar=1[t{index}_{player}]')
        filters.append(f'[t{index}_0][t{index}_1]hstack[p{index}]')
        subs+=label(s,e,24,28,'무림   /   04   강호 탐방',22,jade,4)
        subs+=label(s,e,640,28,town,31,gold)
        subs+=label(s,e,1256,28,f'0{n+1}     /     04',21,slate,6)
        subs+=label(s,e,320,70,'플레이어 1   ·   약재 구입' if purchase else '플레이어 1   ·   본당 정면',20,ivory)
        subs+=label(s,e,960,70,'플레이어 2   ·   비급 구입' if purchase else '플레이어 2   ·   마을 전경',20,ivory)
        subs+=label(s,e,24,477,herb+'   /   은자 12 → 9' if purchase else land,24,jade,4)
        subs+=label(s,e,1256,477,book+'   /   금자 2 → 1' if purchase else '마을 중심    '+xyz,24,gold,6)
        subs+=label(s,e,24,510,'Minecraft Java 1.21.1     /     Fabric     /     Rise of the Murim 0.8.0',18,slate,4)
        subs+=label(s,e,1256,510,'동일한 장로와 동시 거래' if purchase else '자연 생성     /     시드 20790401',19,slate,6)
filters.append(''.join(f'[p{j+i}]' for i in range(4) for j in (400,410))+'concat=n=8:v=1:a=0,pad=1280:536:0:90:color=0x0b1b20,drawbox=x=639:y=90:w=2:h=360:c=0xc7b48b:t=fill')
encode(['-i','Swordsman.mp4','-i','Witness.mp4'],';'.join(filters),'Murim-Stage4',subs,frames)
print(frames,frames/20)
