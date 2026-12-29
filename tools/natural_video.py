from film_titles import timeline,header,label,encode,Path,gold,jade,ivory,slate,re
raw=Path('Server.log').read_text('utf8',errors='replace')
a=timeline('Swordsman')
assert a==timeline('Witness') and 'DEDICATED 2 seed 20790401' in raw
subs=header(1280,536)
for i,(n,site,name,view,detail) in enumerate([
    (601,'scarlet_regent','황금 유적   /   적양무군','황금 회랑과 제단','선공형   ·   체력 310'),
    (602,'frost_warden','북해 성지   /   설령수호장','빙궁과 제자들','피격 후 응전   ·   체력 360'),
    (607,'jianghu_fortress','강호성','본루와 회랑','성내 기연 비석   ·   사부 1명')]):
    pos=re.search(r'NATURAL_(?:BOSS|WONDER) '+site+r' ([-\d, ]+)',raw)[1].strip()
    start,frames=a[n]
    end=start+frames
    for x,y,title,size,color,anchor in [
        (24,28,'새 월드 자연 생성',24,jade,4),(640,28,name,30,gold,5),(1256,28,f'0{i+1}    /    03',21,slate,6),
        (320,69,view,22,ivory,5),(960,69,'다른 접속자 시점',22,ivory,5),
        (24,476,'좌표     '+pos,23,jade,4),(1256,476,detail,23,gold,6),
        (24,509,'Fabric 1.21.1    /    시드 20790401    /    관전 모드 자동 탐색',18,slate,4),
        (1256,509,'전용 서버    ·    접속자 2명    ·    Sodium + Iris',18,slate,6)]:
        subs+=label(start,end,x,y,title,size,color,anchor)
graph='[0:v][1:v]hstack,pad=1280:536:0:90:color=0x0b1b20,drawbox=x=639:y=90:w=2:h=360:c=0xc7b48b:t=fill'
encode(['-i','Swordsman.mp4','-i','Witness.mp4'],graph,'Murim-Natural-1.1.2',subs,end)
