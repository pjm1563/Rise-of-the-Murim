from pathlib import Path
import math,struct,zlib,random

r=random.Random(91)
edge='100e0c'
gold='d4af37'
brass='b49a60'
paper='e9dcc0'
jade='79b9a6'
grid=[bytearray(1024) for i in range(256)]
def rect(x,y,w,h,c):
    for j in range(y,y+h):
        if 0<=j<256:
            l=max(0,x);u=min(256,x+w)
            if u>l:grid[j][l*4:u*4]=(bytes.fromhex(c+'ff') if c else bytes(4))*(u-l)
def dot(x,y,c):rect(round(x),round(y),1,1,c)
def line(x,y,u,v,c):
    n=max(abs(x-u),abs(y-v),1)
    for i in range(n+1):dot(x+(u-x)*i/n,y+(v-y)*i/n,c)
def wood(x,y,base,hi,tone):
    for a,c in enumerate([edge,hi,'493425',base]):rect(x+a,y+a,32-2*a,32-2*a,c)
    for _ in range(28):rect(x+r.randrange(4,24),y+r.randrange(4,28),r.randrange(1,5),1,tone)
    for i in [0,26]:
        for j in [0,26]:
            rect(x+i,y+j,6,6,edge);rect(x+i+1,y+j+1,4,4,hi)
            rect(x+i+2,y+j+2,2,2,'82704b');dot(x+i+2,y+j+2,paper)
for i,(a,b,c) in enumerate([('251f19',brass,'302820'),('493425','937048','60472e'),('76563a',gold,'886a45'),('872e22','e1b762','a52b2b'),('d8c7a1','ac895a','cfbd97'),('23534a',jade,'386359'),('181714','82704b','29241d'),('413932','746653','4f473c')]):
    wood(i*32,0,a,b,c)
for i,colors in enumerate([('832829','d54834','f57a48'),('194c60','358c86','89dec0'),('815523','c99336','fada80'),('504070','8972ad','c6a6d0')]):
    y=32+8*i
    rect(0,y,96,8,edge)
    for j in range(6):
        c=colors[2 if j==1 else 0 if j>=4 else 1]
        rect(0,y+1+j,96,1,c)
        for x in range(3,96,9):dot(x+j%2,y+j+1,colors[0 if j>2 else 2])
    x=105+i*16
    for j in range(-6,7):
        for k in range(-6,7):
            if j*j+k*k<=38:dot(x+j,40+k,colors[1 if k+j>0 else 0])
    if i==0:
        for j in range(4):rect(x-4+j,39+j,9-2*j,1,paper)
        rect(x-3,38,3,1,paper);rect(x+1,38,3,1,paper)
    elif i==1:
        for t in range(20):dot(x+math.sin(t*.4)*3,40+math.cos(t*.4)*3,paper)
        rect(x-1,38,2,3,paper)
    else:
        for j in range(3):line(x-4+j*2,39+j*2,x+3,37+j*2,paper)
for i in range(6):
    x=96+16*i
    rect(x,48,16,16,edge);rect(x+1,49,14,14,'a52b2b');rect(x+2,50,12,12,'722521')
    t=['ab8b65','bf9869','bebbb4',brass,gold,'fff4dc'][i]
    rect(x+7,51,2,10,t);rect(x+4,53,8,1,t)
    for j in range(i+1):rect(x+3+(j%2)*7,55+j//2*2,3,1,t)
    for j in range(4):dot(x+2+(j%2)*11,50+j//2*11,t)
for y in range(80):
    for x in range(80):
        a,b=abs(x-39.5),abs(y-39.5)
        q=max(a,b,(a+b)*.704)
        if 33<=q<40:
            dot(x,y+64,[edge,brass,'76563a','493425','493425','82704b',edge][int(q)-33])
for j in range(8):
    t=j*math.pi/4
    for a in range(3):
        for b in range(-3,4):
            if b==0 and j&(1<<a):continue
            dot(39.5+math.sin(t)*(34+a*2)+math.cos(t)*b,103.5-math.cos(t)*(34+a*2)+math.sin(t)*b,paper)
for n in range(48):
    x=8+(n%16)*16;y=152+n//16*16
    c=[jade,'ff935e','c1dff3','eba546','9be0ed','beb3ec','ebc551','86cea6','9fddac','d99169'][n%10]
    k=n%10
    if k in (0,2,4,5):
        for a in ([1,-1] if k==2 else [1]):
            line(x-5*a,y+5,x+5*a,y-5,c);line(x-4*a,y+5,x+5*a,y-4,paper);line(x-5*a,y+1,x-a,y+5,gold)
            if k==4:rect(x+3,y-6,4,3,c)
    if k==1:
        for j in range(13):rect(x-6+j,y+4-round(8*(j/12)**2),1,2,c)
    if k==3:
        rect(x-4,y-2,9,6,c)
        for j in range(4):rect(x-5+j*3,y-5,2,4,paper)
    if k==6:
        rect(x-4,y-6,8,12,c);rect(x,y-5,1,9,'a52b2b');rect(x-2,y-3,5,1,'a52b2b')
    if k==7:
        for j in range(4):line(x,y,x+round(6*math.sin(1.57*j)),y+round(6*math.cos(1.57*j)),c)
        rect(x-1,y-1,3,3,paper)
    if k==8:
        for j in range(-3,4):line(x,y+5,x+j*2,y-5+abs(j),c)
    if k==9:
        for j in range(13):rect(x+j-6,y+round(math.sin(.56*j)*3),1,2,c)
    if n>=10:
        for j in range(n//10):dot(x-5+j*3,y+6,gold)
for i in range(10):
    x=89+i*16
    for j in range(5):
        line(x-j,74+j,x+j,74+j,[paper,brass,gold,jade,'e06444'][i%5])
    if i%2:line(x,75,x,77,edge)
for y in range(32):
    for x in range(168):
        v=31-y
        c='ddd0a9'
        if (x-119)**2+(y-11)**2<58:c='ca6846'
        for j,col in enumerate(['a4a88c','687e72','365853','263b36']):
            if v<19-4*j+4*math.sin(x*.08+4*j)+3*math.sin(x*.2+j)+r.randrange(2):c=col
        dot(80+x,94+y,c)
def pack(t,b):return struct.pack('>I',len(b))+t+b+struct.pack('>I',zlib.crc32(t+b))
p=Path(__file__).resolve().parents[1]/'src/main/resources/assets/wuxia_rpg/textures/gui/jianghu.png'
p.parent.mkdir(exist_ok=True)
p.write_bytes(bytes.fromhex('89504e470d0a1a0a')+pack(b'IHDR',struct.pack('>IIBBBBB',256,256,8,6,0,0,0))+pack(b'IDAT',zlib.compress(b''.join(bytes(1)+row for row in grid),9))+pack(b'IEND',b''))
