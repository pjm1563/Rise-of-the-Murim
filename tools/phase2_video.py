from film_titles import timeline,header,label,encode,Path,gold,jade,ivory,slate,re

actor=timeline('Swordsman')
viewer=timeline('Witness')
source=Path('Swordsman.log').read_text('utf8',errors='replace')
results={int(i):list(map(float,(melee,skill,life,shield))) for i,melee,skill,life,shield in
    re.findall(r'HP_CHECK (\d+) ([\d.]+) ([\d.]+) ([\d.]+) ([\d.]+)',source)}
info=[
    ('유성단검','직선 투척 · 한 번 관통','Y'),
    ('회풍수리검','단발 투척 · 회전 잔상과 파편','Y'),
    ('화염부','부착 3틱 뒤 폭발 · 화상 4초','Y'),
    ('빙결부','부착 4틱 뒤 빙결 · 속박 3초','Y'),
    ('뇌전부','부착 16틱 뒤 낙뢰 · 감전과 약화','Y'),
    ('봉인속박부','12틱 간격으로 4회 타격 · 약화','Y'),
    ('기폭부','부착 15틱 뒤 연쇄 폭발 3회','Y'),
    ('호신치유부','체력 회복 · 8초 보호막','Y'),
    ('비화표륜','에픽 비급 · 수리검 세 갈래','C')
]
for rank,bonus in zip('일반 희귀 에픽 전설 신화'.split(),[0,10,25,45,75]):
    info.append(('설화검결   /   '+rank,'무공 기본 위력 +'+str(bonus)+'% · 둔화','X'))
if 63 in actor:
    for name in ['화염부','빙결부','뇌전부','봉인속박부','기폭부']:
        info.append((name+'   /   직접 부착','가까운 적에게 직접 부착','우클릭'))
    info.extend([('호신치유부   /   바닥','발밑에 치유 진법 전개','우클릭'),
                 ('뇌전부   /   벽','지정한 벽면에 부착 · 근처의 적 감전','우클릭'),
                 ('호신치유부   /   파티원','파티원에게 직접 부착 · 시전자도 회복','우클릭')])
frames=0
subs=header(1280,536)
for i,(name,desc,key) in enumerate(info,49):
    assert actor[i]==viewer[i]
    offset,length=actor[i]
    s,e=frames,frames+length
    assert offset==actor[49][0]+s
    frames=e
    m,d,h,b=results[i]
    subs+=label(s,e,24,28,'무림   /   02',22,jade,4)
    subs+=label(s,e,640,28,name,32,gold)
    subs+=label(s,e,1256,28,f'{i-48:02}     /     {len(info):02}',21,slate,6)
    subs+=label(s,e,320,70,'시전자  ·  1인칭'+('    /    판정 표시' if i in (49,53,58) else ''),20,ivory)
    subs+=label(s,e,960,70,'다른 클라이언트  ·  '+('파티원' if i==70 else '관전자'),20,ivory)
    subs+=label(s,e,24,477,'[ '+key+' ]    '+desc,25,jade,4)
    hits=[float(num) for tick,num in re.findall(rf'ACTION {i} (\d+) .*? (?:회복|피해) ([\d.]+)',source)
        if int(tick)>38 or i>=57]
    if not hits:raise ValueError(f"Missing overlay {i}")
    value='회복 +%.1f    보호막 +%.1f'%(h-6,b) if i in (56,68,70) else '직접 피해  '+' + '.join(f'{v:.1f}' for v in hits)
    subs+=label(s,e,1256,477,value,25,gold,6)
    subs+=label(s,e,24,510,'Minecraft Java 1.21.1     /     Fabric     /     Rise of the Murim 0.6.0',18,slate,4)
    detail=f'근접 피해 {m:.1f}    ·    ' if i<57 else ''
    status=detail+f'대상 남은 체력 {300-m-d:.1f} / 300'
    if i in (56,68):status=f'시전자 체력 6 → {h:.0f}'
    if i==70:status='시전자 체력 6 → 14    ·    파티원 체력 5 → 13'
    subs+=label(s,e,1256,510,status,20,slate,6)
start=actor[49][0]
trim=f'trim=start_frame={start}:end_frame={start+frames},setpts=PTS-STARTPTS'
graph=f'[0:v]{trim}[left];[1:v]{trim}[right];[left][right]hstack,pad=1280:536:0:90:color=0x0b1b20,drawbox=x=639:y=90:w=2:h=360:c=0xc7b48b:t=fill'
encode(['-i','Swordsman.mp4','-i','Witness.mp4'],graph,'Murim-Stage2',subs,frames)
print(frames,frames/20)
