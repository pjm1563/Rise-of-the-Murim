from film_titles import run,encode,header,label,root,folder,gold,jade,slate,ivory,timeline,re,Path
from verify_gallery import check
ids=check(Path('Swordsman.log').read_text('utf8',errors='replace'))
art=(root/'docs/weapon_effects.md').read_text('utf8')
entries=re.findall(r'^\| ([^|]+) \| ([^|]+) \| \[([A-Z0-9_]+)\]',art,re.M)
assert len(entries)==57 and len(set(f for _,_,f in entries))==57
frames=timeline('Swordsman')
full=len(entries)//3*66
text=header(1440,450)
text+=label(0,full,22,25,'병기별 무공 도감',23,gold,4)
text+=label(0,full,720,25,'검객의 길    /    1.1.2',22,ivory)
text+=label(0,full,22,422,'목인 앞 이펙트 단독 재생    ·    실제 게임 녹화    ·    0.5배속',19,slate,4)
text+=label(0,full,1418,422,'Minecraft Java 1.21.1    /    Fabric',19,slate,6)
parts=[]
for i in range(19):
    args=[]
    a=i*66;b=a+66
    text+=label(a,b,1418,25,f'{i+1:02}    /    19',21,slate,6)
    for j in range(3):
        weapon,name,fx=entries[i*3+j]
        s,n=frames[200+ids.index(fx)]
        assert n==33
        args+=['-ss',str(s/20),'-t','1.65','-i','Swordsman.mp4']
        text+=label(a,b,240+j*480,68,weapon+'    ·    '+name,23,jade)
        text+=label(a,b,240+j*480,382,fx,18,gold)
    clip=f'part-{i:02}.mp4'
    graph=';'.join(f'[{n}:v]scale=480:270,setsar=1[v{n}]' for n in range(3))+';[v0][v1][v2]hstack=inputs=3[v]'
    run(*args,'-filter_complex',graph,'-map','[v]','-an','-frames:v','33','-c:v','libx264','-preset','veryfast','-crf','15',clip)
    parts.append('file '+clip)
Path('parts.txt').write_text('\n'.join(parts),encoding='utf8')
encode(['-f','concat','-safe','1','-i','parts.txt'],'[0:v]setpts=2*PTS,fps=20,tpad=stop_mode=clone:stop_duration=0.15,pad=1440:450:0:90:color=0x0b1b20,drawbox=x=479:y=90:w=2:h=270:c=0xc7b48b:t=fill,drawbox=x=959:y=90:w=2:h=270:c=0xc7b48b:t=fill','Murim-Signatures-1.1.2',text,full)
