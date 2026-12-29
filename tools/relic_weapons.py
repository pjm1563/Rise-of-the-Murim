from pathlib import Path
import json,zlib,struct
from champions import chunk,root
art=root/'assets/wuxia_rpg'
def write(p,data):
    p.write_text(json.dumps(data,ensure_ascii=False,separators=(',',':'))+'\n',encoding='utf8',newline='\n')
for key,grip,id,palette in [('bamboo_sword','sword','heaven_sword',['152f2d','519673','e9be68','ccfff1','61dabf','26605a','c5ff8e','eaffef']),('sunset_saber','saber','crescent_saber',['411824','a93b32','ffc764','ffefad','cc5b3d','6a3742','ff7747','fff2d6'])]:
    pix=bytearray()
    for y in range(16):
        pix.append(0)
        for x in range(16):
            c=bytes.fromhex(palette[(y//8)*4+x//4])
            bump=10 if x%4==1 else -12 if x%4==3 or y%4==0 else 0
            pix.extend(min(255,max(0,t+bump)) for t in c);pix.append(255)
    (art/'textures/item'/(key+'.png')).write_bytes(bytes.fromhex('89504e470d0a1a0a')+chunk(b'IHDR',struct.pack('>IIBBBBB',16,16,8,6,0,0,0))+chunk(b'IDAT',zlib.compress(pix,9))+chunk(b'IEND',b''))
    items=[]
    def block(name,x,y,z,w,h,d,t,tilt=0):
        u,v=t%4*4,t//4*8
        a={'name':name,'from':[x,y,z],'to':[round(x+w,3),round(y+h,3),round(z+d,3)],'faces':{side:{'uv':[u,v,u+4,v+8],'texture':'#0'} for side in ('north','south','east','west','up','down')}}
        if tilt:a['rotation']=dict(origin=[x+w/2,y+h/2,z+d/2],axis='z',angle=tilt)
        items.append(a)
    block('감은 자루',7.32,4,7.32,1.36,7,1.36,0)
    for i in range(5):block(f'매듭 {i}',7.23,4.9+i*1.18,7.23,1.54,.38,1.54,1)
    block('꼬리 쇠',7,3.6,7,2,1.1,2,2)
    block('호수',5,10.5,7,6,.84,2,2)
    block('옥심',7.13,10.35,6.83,1.74,1.74,2.34,6,45)
    if grip=='sword':
        block('청죽 검신',7.15,11.3,7.6,1.7,15,.8,4)
        block('검등',7.79,11.5,7.45,.42,15,1.1,5)
        for i in range(4):block(f'대나무 마디 {i}',7.39,13+i*3.25,7.37,1.22,.27,1.26,2)
        for s in (-1,1):
            block(f'날 {s}',7.78+s*.97,11.4,7.77,.44,14.6,.46,7)
            block(f'죽엽 {s}',7.54+s*2.45,10.5,7.44,.92,3.24,1.12,-s+3,45*s)
        block('검첨',7.34,25.68,7.68,1.32,2.16,.64,3)
        block('옥추',7.55,2.2,7.55,.9,1.4,.9,6)
    else:
        for i,(offset,y,h,w) in enumerate([(0,11.3,6,2.6),(-.24,17.3,4,3.2),(-.62,21.3,3,3.3),(-1.34,24.3,1.7,2.5),(-2.1,26,1.5,1.25)]):
            block('도신 '+str(i),7+offset,y,7.42,w,h,1.16,5)
            block('적금 날 '+str(i),7+offset+w-.17,y,7.71,.58,h,.58,3)
            block('불결 '+str(i),7.27+offset,y,7.31,.38,h,1.38,6)
        block('갈고리',9.94,10.24,7.21,1,2.84,1.58,2,-45)
        block('붉은 술',7.4,.76,7.51,1.23,3.2,1,1,-22.5)
    base=json.loads((art/'models/item'/(id+'.json')).read_text(encoding='utf8'))
    write(art/'models/item'/(key+'.json'),dict(gui_light='front',display=base['display'],textures={'0':'wuxia_rpg:item/'+key,'particle':'#0'},elements=items))
    path=root/'data/wuxia_rpg/tags/item/combat'/(grip+'.json')
    tag=json.loads(path.read_text())
    if 'wuxia_rpg:'+key not in tag['values']:tag['values'].append('wuxia_rpg:'+key)
    write(path,tag)
