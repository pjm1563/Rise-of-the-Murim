from champions import chunk,root
import struct,zlib
for key,base,edge,metal,hair in [
    ('plum','a63b54','f5ccbe','ffc655','37303b'),('blood','3e1c30','a42a30','f8944d','22171e'),
    ('frost','426d98','9fe4ef','eaffff','ccdfee'),('jade','225045','5d9383','dfbb60','302419')]:
    img=[[base]*64 for y in range(64)]
    def fill(x,y,w,h,c):
        for j in range(y,y+h):
            for i in range(x,x+w):img[j][i]=c
    fill(0,0,32,16,hair);fill(32,0,16,16,base);fill(48,0,16,16,metal)
    fill(48,4,9,1,edge);fill(8,9,8,7,'e2a475')
    for x in [9,13]:
        fill(x,10,2,1,hair);fill(x,11,2,1,'f8e0b7');fill(x+1,11,1,1,'1b1721')
    fill(10,13,4,2,hair);fill(11,14,2,1,'af6443')
    fill(11,15,2,1,'eee2d5')
    for i in range(4):
        fill(20+i,20+i,2,1,edge);fill(26-i,20+i,2,1,edge)
    fill(20,28,8,2,metal);fill(24,24,1,4,edge)
    for x,y in [(0,20),(16,52)]:
        fill(x,y+9,16,3,hair);fill(x,y+8,16,1,metal)
    for x,y in [(40,20),(32,52)]:
        fill(x,y+8,16,2,edge);fill(x,y+9,16,1,metal);fill(x,y+10,16,2,'bf805c')
    raw=b''.join(b'\0'+b''.join(bytes.fromhex(c+'ff') for c in line) for line in img)
    data=bytes.fromhex('89504e470d0a1a0a')+chunk(b'IHDR',struct.pack('>IIBBBBB',64,64,8,6,0,0,0))+chunk(b'IDAT',zlib.compress(raw,9))+chunk(b'IEND',b'')
    (root/'assets/wuxia_rpg/textures/entity'/('envoy_'+key+'.png')).write_bytes(data)
