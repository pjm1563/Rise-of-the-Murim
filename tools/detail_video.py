from film_titles import run, encode, header, label, folder, gold, jade, slate, ivory, timeline, Path
from verify_gallery import check
import sys

previous, current = (Path(d).resolve() for d in sys.argv[2:4])
recordings = (previous, current)
gallery = []
for path in recordings:
    ids = check((path/'Swordsman.log').read_text('utf8',errors='replace'))
    frames = timeline('Swordsman',path)
    gallery.append({fx:frames[200+i] for i,fx in enumerate(ids)})

body=timeline('Witness')
assert body==timeline('Swordsman')
chapters=[
    ('SLASH_PLUM','매화검  ·  매화삼련','칼끝이 사선으로 내려가면서 꽃잎이 흩어집니다.',16,3),
    (818,'화산파  ·  매화검','어깨가 먼저 돌고 팔꿈치와 손목이 이어집니다. 소매와 무릎의 움직임도 확인하세요.',54,2),
    (819,'봉인속박부  ·  사슬','법진에서 두 줄의 사슬이 올라와 허리를 감싸고, 타격할 때마다 다시 조여집니다.',78,2),
    (815,'현철중검  ·  양손 파지','주 손의 위치에 맞춰 보조 팔꿈치가 굽혀집니다.',45,2),
    (803,'금강권갑  ·  연격','좌우 주먹을 교대로 뻗고 반대 팔은 몸쪽에 둡니다.',48,2),
    (804,'풍뢰창  ·  찌르기','창을 앞으로 내밀 때 앞다리와 어깨에 무게를 싣습니다.',37,2),
    ('SKILL_BLOSSOMS','화산파  ·  매화난무','다섯 잎과 금빛 꽃술이 검기를 따라 흩어집니다.',16,3),
    ('SKILL_GLACIER','북해  ·  빙백검강','검기 가장자리에 고드름 모양의 결정을 더했습니다.',16,3),
    ('SKILL_FOG','오독연무','독기가 진의 안쪽에서 바깥쪽으로 나선을 그립니다.',20,2),
    ('TALISMAN_ICE','빙결부','진법 가장자리에서 얼음 기둥이 솟아오릅니다.',31,2),
    ('TALISMAN_THUNDER','뇌전부','갈라진 번개가 진법을 따라 모여듭니다.',31,2),
    ('TALISMAN_HEAL','호신치유부','연꽃 두 겹이 피고 꽃잎이 서서히 오므라듭니다.',31,2)
]
parts=[]
captions=header(1280,536)
start=0
for i,(key,title,detail,length,slow) in enumerate(chapters):
    views=[]
    paired=isinstance(key,int)
    if paired:
        s,n=body[key]
        assert n>=length
        views=[(folder/(who+'.mp4'),s) for who in ('Swordsman','Witness')]
        crop='setsar=1'
        top=['1인칭    /    시전자','3인칭    /    관전자']
    else:
        views=[(p/'Swordsman.mp4',book[key][0]) for p,book in zip(recordings,gallery)]
        crop='crop=416:234,scale=640:360:flags=lanczos,setsar=1'
        top=['기존    /    1.1.3','변경    /    1.1.4']
    args=[]
    for path,first in views:
        args+=['-ss',str(first/20),'-t',str(length/20),'-i',str(path)]
    clip=f'detail-{i:02}.mp4'
    graph=f'[0:v]{crop}[a];[1:v]{crop}[b];[a][b]hstack,setpts={slow}*PTS,fps=20,tpad=stop_mode=clone:stop_duration=0.2[v]'
    run(*args,'-filter_complex',graph,'-map','[v]','-frames:v',str(length*slow),'-an',
        '-c:v','libx264','-pix_fmt','yuv420p','-preset','veryfast','-crf','15',clip)
    parts.append('file '+clip)
    end=start+length*slow
    for x,y,s,sz,c,anchor in [
        (24,28,'무림 연무장',22,jade,4),(640,28,title,29,gold,5),(1256,28,f'{i+1:02}    /    {len(chapters):02}',21,slate,6),
        (320,69,top[0],21,ivory,5),(960,69,top[1],21,ivory,5),
        (24,475,detail,22,jade,4),(1256,475,f'1/{slow}배속',20,gold,6),
        (24,509,'Rise of the Murim    /    Minecraft Java 1.21.1',18,slate,4),
        (1256,509,'전용 서버    ·    Sodium + Iris    ·    자동 조작' if paired else '무공 단독 재생    ·    중앙 확대',18,slate,6)]:
        captions+=label(start,end,x,y,s,sz,c,anchor)
    start=end
Path('detail.txt').write_text('\n'.join(parts),encoding='utf8')
graph='[0:v]pad=1280:536:0:90:color=0x0b1b20,drawbox=x=639:y=90:w=2:h=360:c=0xbba375:t=fill'
encode(['-f','concat','-safe','1','-i','detail.txt'],graph,'Murim-Detail-1.1.4',captions,start)
print(start,start/20)
