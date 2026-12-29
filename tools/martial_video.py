from film_titles import timeline,header,label,encode,Path,gold,jade,ivory,slate,re,lang

actor=timeline('Swordsman')
observer=timeline('Witness')
host=Path('Swordsman.log').read_text('utf8',errors='replace')
remote=Path('Witness.log').read_text('utf8',errors='replace')
world=600 in actor
sections=[
    ('천년 동굴','청옥 결정과 지하 연단로'),
    ('황금 유적','고대 비급과 벽력당 장문인'),
    ('북해 성지','빙궁 검수와 모용세가 가주'),
    ('운무 산맥','네 봉우리를 건너 천음사로'),
    ('맹독 수림','흑수사가 지키는 독공 석판'),
    ('무당 봉우리','태극 문양과 무당파의 수련터'),
    ('들꽃마을','석조 예배당과 밀밭'),
    ('강호성','성벽 안의 시장과 두 연무장')
]
styles=['현철붕산   /   양손 횡베기','진법부   /   옆으로 투척','뇌격부   /   직접 부착','벽력당   /   벽력섬공','모용세가   /   유수검의',
        '천음사   /   천음사자후','사천당가   /   만천화우','단월승참   /   올려 베기','청운유영   /   휘감기','비취쌍섬   /   관통',
        '쇄혼연침   /   손목 발사','삼영비표   /   흑수사 명중','양손 3연격   /   횡베기 · 되돌려 베기 · 내려찍기']
damage={int(i):(k,float(hp)) for i,k,hp in re.findall(r'MARTIAL_HIT (\d+) (\w+) ([\d.]+)',host)}
locations=re.findall(r'NATURAL_WONDER (\w+) ([-0-9, ]+) masters=',host)
if world:assert len(locations)==len(sections)
else:assert len(damage)==len(styles) and all(v[1]>0 for v in damage.values())
subs=header(1280,536)
frames=0
filters=[]
order=list(range(600,608)) if world else [500,512,*range(501,512)]
for number,index in enumerate(order,1):
    assert actor[index]==observer[index]
    offset,length=actor[index]
    cut=0 if world or index==512 else 5
    offset+=cut
    length-=cut if world or index==512 else 14
    s,e=frames,frames+length
    frames=e
    for player in (0,1):
        filters.append(f'[{player}:v]trim=start_frame={offset}:end_frame={offset+length},setpts=PTS-STARTPTS,scale=640:360:flags=lanczos,setsar=1[t{index}_{player}]')
    filters.append(f'[t{index}_0][t{index}_1]hstack[p{index}]')
    if world:
        title,caption=sections[index-600]
        right='수련 비석    '+locations[index-600][1]
    else:
        key,hp=damage[index-500]
        title=lang['item.wuxia_rpg.'+key]
        caption=styles[index-500]
        right=f'서버에서 측정한 누적 피해    {hp:.1f}'
        assert ('CUE '+str(index)+' ') in remote
    subs+=label(s,e,24,28,'강호 기행' if world else '무림 연무장',23,jade,4)
    subs+=label(s,e,640,28,title,31,gold)
    subs+=label(s,e,1256,28,f'{number:02}    /    {len(order):02}',21,slate,6)
    subs+=label(s,e,320,69,'근경' if world else '시전자   ·   1인칭',21,ivory)
    subs+=label(s,e,960,69,'전경' if world else '관전자   ·   다른 클라이언트',21,ivory)
    subs+=label(s,e,24,476,caption,24,jade,4)
    subs+=label(s,e,1256,476,right,23,gold,6)
    subs+=label(s,e,24,509,'Minecraft Java 1.21.1     /     Fabric     /     Rise of the Murim 0.9.0',18,slate,4)
    subs+=label(s,e,1256,509,'자연 생성   ·   시드 20790401' if world else '멀티플레이   ·   로컬 서버 실측',19,slate,6)
filters.append(''.join(f'[p{j}]' for j in order)+f'concat=n={len(order)}:v=1:a=0,pad=1280:536:0:90:color=0x0b1b20,drawbox=x=639:y=90:w=2:h=360:c=0xc7b48b:t=fill')
encode(['-i','Swordsman.mp4','-i','Witness.mp4'],';'.join(filters),'Murim-Wonders' if world else 'Murim-Martial',subs,frames)
print(frames,frames/20)
