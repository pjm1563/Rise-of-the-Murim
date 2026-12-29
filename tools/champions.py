import struct, zlib, json
from pathlib import Path
def w(k):return 'wuxia_rpg:'+k
def item(k,weight=1):
    return dict(type='minecraft:item',name=k if ':' in k else w(k),weight=weight)
def pool(k,lo=1,hi=1,chance=1):
    entry=item(k)
    if hi>1:entry['functions']=[{'function':'minecraft:set_count','count':dict(type='minecraft:uniform',min=lo,max=hi)}]
    p=dict(rolls=1,entries=[entry])
    if chance<1:p['conditions']=[{'condition':'minecraft:random_chance','chance':chance}]
    return p

root=Path(__file__).resolve().parents[1]/'src/main/resources'
def chunk(k,b):
    return struct.pack(">I",len(b))+k+b+struct.pack(">I",zlib.crc32(k+b))

def armor(name,colors):
    raw=bytearray()
    for y in range(128):
        raw.append(0)
        band=y//32
        for x in range(64):
            v=y%32
            d=abs((x+v//4*3)%6-3)
            a=[-18 if v%4==3 else 9*d-12, 35 if (x+v)%8<2 else 8-v%4*9,
               22 if (x+v)%11==0 or (x-v)%11==0 else 6*(x%5)-17, -10+9*((x+v)%4)][band]
            raw.extend(max(0,min(255,c+a)) for c in colors[band])
            raw.append(255)
    png=bytes.fromhex("89504e470d0a1a0a")+chunk(b"IHDR",struct.pack(">IIBBBBB",64,128,8,6,0,0,0))+chunk(b"IDAT",zlib.compress(raw,9))+chunk(b"IEND",b"")
    (root/'assets/wuxia_rpg/textures/entity'/f'{name}.png').write_bytes(png)

def loot(name,herb,pill,gear):
    data=dict(type="minecraft:entity",pools=[pool("gold_tael"),pool(herb,2,4),pool(pill,chance=.35),pool(gear,chance=.06)])
    (root/'data/wuxia_rpg/loot_table/entities'/f'{name}.json').write_text(json.dumps(data,indent=2)+"\n",encoding="utf8",newline="\n")

if __name__=="__main__":
    armor("scarlet_regent",[(56,32,41),(218,153,62),(152,29,38),(255,224,128)])
    armor("frost_warden",[(33,51,80),(138,189,225),(26,104,146),(183,255,255)])
    loot("scarlet_regent","plum_essence","solar_pill","sundering_sword")
    loot("frost_warden","frost_jade","glacial_pill","glacier_dragon_sword")
