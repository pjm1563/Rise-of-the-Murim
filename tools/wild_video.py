from film_titles import timeline,header,label,encode,Path,gold,jade,ivory,slate,folder,re
old=folder.with_name(folder.name.replace('fieldafter','fieldbefore'))
subs=header(1280,536)
def info(path):
    raw=(path/'Server.log').read_text('utf8',errors='replace')
    row=next(l.split('WILD ')[1].split() for l in raw.splitlines() if 'WILD ' in l)
    frames=sum(d for s,d in timeline('Swordsman',path).values())
    return frames,f'{row[1]} 블록   /   로드 {row[2]}청크   /   서버 틱 p95  {float(row[4]):.2f} ms'
a,m=info(old);b,n=info(folder);end=min(a,b)
for x,y,text,size,color,anchor in [
    (24,28,'강호 기행',23,jade,4),(640,28,'야생 청크 탐험',28,gold,5),(1256,28,'전용 서버',21,slate,6),
    (320,69,'1.1.2 지형·이동 코드',21,ivory,5),(960,69,'1.1.3 지형·이동 코드',21,ivory,5),
    (320,476,m,21,jade,5),(960,476,n,21,gold,5),
    (24,509,'같은 시드    /    지상 질주와 비행    /    각 510틱',18,slate,4),
    (1256,509,'Sodium + Iris    ·    자동 조작    ·    두 녹화의 공통 구간',18,slate,6)]:
    subs+=label(0,end,x,y,text,size,color,anchor)
graph='[0:v][1:v]hstack,pad=1280:536:0:90:color=0x0b1b20,drawbox=x=639:y=90:w=2:h=360:c=0xc7b48b:t=fill'
encode(['-i',str(old/'Swordsman.mp4'),'-i','Swordsman.mp4'],graph,'Murim-Wild-1.1.3',subs,end)
print(end,m,n)
