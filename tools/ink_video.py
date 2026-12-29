from film_titles import run, encode, header, label, root, folder, gold, jade, slate, ivory, timeline, re, Path
from verify_gallery import check
import sys

previous = Path(sys.argv[2]).resolve()
sides = [previous, folder]
names = [check((p / 'Swordsman.log').read_text('utf8',errors='replace')) for p in sides]
frames = [timeline('Swordsman',p) for p in sides]
weapons = {fx:(item,art) for item,art,fx in re.findall(r'^\| ([^|]+) \| ([^|]+) \| \[([A-Z0-9_]+)\]',
    (root / 'docs/weapon_effects.md').read_text('utf8'), re.M)}
selection = [
    ('SLASH_PLUM','붉은 꽃술과 다섯 장의 꽃잎'),
    ('SLASH_TWIN','서로 엇갈리는 두 줄기 비취색 검기'),
    ('SLASH_HEAVY','두꺼운 먹빛 검기와 청동빛 칼날'),
    ('SLASH_CRESCENT','비스듬히 치솟는 붉은 초승달'),
    ('SLASH_GLACIAL','검 끝을 따라 돋는 얼음 결정'),
    ('SLASH_STORM','창끝으로 모이는 두 줄기 나선'),
    ('THROW_PLUM','매화 모양으로 회전하는 암기'),
    ('SLASH_FAN','손잡이에서 아홉 갈래로 펼쳐지는 부채살'),
    ('SLASH_SILK','연검의 휘어짐을 따라 흐르는 물결'),
    ('SLASH_BAMBOO','검풍에 흩어지는 댓잎'),
    ('TALISMAN_FORMATION','원형 진법의 바깥을 도는 팔괘'),
    ('SLASH_SUNSET','불꽃이 튀어 오르는 홍련의 호')
]
duration=[33 if fx=='TALISMAN_FORMATION' else 16 for fx,_ in selection]
full=sum(duration)*3
subs=header(1280,536)
for x,y,text,size,color,anchor in [
    (24,28,'병기별 무공',23,jade,4),
    (320,69,'기존    /    1.1.2',21,ivory,5),(960,69,'개선    /    1.1.3',21,gold,5),
    (24,509,'Minecraft Java 1.21.1    /    Fabric    /    무공 단독 재생',18,slate,4),
    (1256,509,'게임 화면 녹화    ·    1/3배속    ·    중앙 확대',18,slate,6)]:
    subs+=label(0,full,x,y,text,size,color,anchor)
clips=[]
for i,(fx,caption) in enumerate(selection):
    weapon,art=weapons[fx]
    a=sum(duration[:i])*3;b=a+duration[i]*3
    subs+=label(a,b,640,28,weapon+'    ·    '+art,28,gold)
    subs+=label(a,b,1256,28,f'{i+1:02}    /    {len(selection):02}',21,slate,6)
    subs+=label(a,b,24,475,caption,22,jade,4)
    subs+=label(a,b,1256,475,fx,20,gold,6)
    inputs=[]
    for side,ids,book in zip(sides,names,frames):
        start,n=book[200+ids.index(fx)]
        assert n==33
        inputs+=['-ss',str(start/20),'-t',str(duration[i]/20),'-i',str(side/'Swordsman.mp4')]
    name=f'ink-{i:02}.mp4'
    crop='crop=384:216,scale=640:360:flags=lanczos,setsar=1'
    run(*inputs,'-filter_complex',f'[0:v]{crop}[a];[1:v]{crop}[b];[a][b]hstack[v]',
        '-map','[v]','-an','-frames:v',str(duration[i]),
        '-c:v','libx264','-preset','veryfast','-crf','14',name)
    clips.append('file '+name)
Path('ink.txt').write_text('\n'.join(clips),encoding='utf8')
graph='[0:v]setpts=3*PTS,fps=20,tpad=stop_mode=clone:stop_duration=0.15,pad=1280:536:0:90:color=0x0b1b20,drawbox=x=639:y=90:w=2:h=360:c=0xc7b48b:t=fill'
encode(['-f','concat','-safe','1','-i','ink.txt'],graph,'Murim-Ink-1.1.3',subs,full)
