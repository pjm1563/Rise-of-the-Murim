"""Resolve Java item inheritance for Blockbench. No external packages or game files required."""
from pathlib import Path
from itertools import product
from math import radians,sin,cos
import csv,json,zipfile,struct,shutil,hashlib
from collection import BLOCKS

ROOT=Path(__file__).resolve().parents[1]
BASE=ROOT/'src/main/resources'
A=BASE/'assets/wuxia_rpg'
OUT=ROOT/'release/Wuxia-Blockbench-1.21.1'
ART=OUT/'assets/wuxia_rpg'
ALLOWED={-45,-22.5,0,22.5,45}
FACES={'north','south','east','west','up','down'}
def read(f):return json.loads(f.read_text(encoding='utf8'))
def check(value,message):
    if not value:raise ValueError(str(message))
def resolve(path,chain=()):
    check(path not in chain and path.startswith('wuxia_rpg:'),path)
    v=read(A/'models'/(path.split(':')[1]+'.json'))
    if 'parent' not in v:return v
    base=resolve(v.pop('parent'),chain+(path,))
    v['textures']=base['textures']|v.get('textures',{})
    return base|v

def validate(key,m):
    check('parent' not in m and len(m['elements'])>=8,key)
    check(m['texture_size']==[16,16],key)
    check({'gui','ground','firstperson_righthand','thirdperson_righthand'}<=m['display'].keys(),key)
    for pose in m['display'].values():
        check(all(-180<=r<=180 for r in pose['rotation']) and all(0<x<=4 for x in pose['scale']),key)
    seen=set()
    for p in m['elements']:
        label=p['name']
        check(label.strip() and label not in seen,(key,label))
        seen.add(label)
        check(set(p['faces'])==FACES,(key,label))
        for face in p['faces'].values():
            u,v,U,V=face['uv']
            check(0<=u<U<=16 and 0<=v<V<=16 and face['texture']=='#0',(key,label))
        check(all(-16<=a<b<=32 for a,b in zip(p['from'],p['to'])),(key,label))
        r=p.get('rotation',{'axis':'z','origin':[8,8,8],'angle':0})
        check(r['angle'] in ALLOWED and r['axis'] in ('x','y','z'),(key,label))
        j='xyz'.index(r['axis']);i=(j+1)%3;h=(j+2)%3
        o=r['origin'];theta=radians(r['angle'])
        for corner in product(*zip(p['from'],p['to'])):
            src=list(corner)
            x,y=src[i]-o[i],src[h]-o[h]
            src[i]=o[i]+x*cos(theta)-y*sin(theta)
            src[h]=o[h]+x*sin(theta)+y*cos(theta)
            check(all(-16<=v<=32 for v in src),(key,label,src))
            if key in BLOCKS:check(all(-.0001<=v<=16.0001 for v in src),(key,label,src))
    return len(seen)

def compact_pretty(m):
    header=json.dumps({k:v for k,v in m.items() if k!='elements'},ensure_ascii=False,indent=2)[:-2]
    elements=[]
    for e in m['elements']:
        rows=['    {']
        for k,v in e.items():
            if k!='faces':rows.append(f'      "{k}": '+json.dumps(v,ensure_ascii=False)+',')
        rows.append('      "faces": {')
        rows.append(',\n'.join(f'        "{k}": '+json.dumps(v) for k,v in e['faces'].items()))
        rows+=['      }','    }']
        elements.append('\n'.join(rows))
    return header+',\n  "elements": [\n'+',\n'.join(elements)+'\n  ]\n}\n'

def catalog():
    rows=dict(line.split('\t') for line in (BASE/'catalog.tsv').read_text('utf8').splitlines())
    rows.update({k:'block' for k in BLOCKS})
    check(set(rows)=={p.stem for p in (A/'models/item').glob('*.json')} and len(rows)==178,'Missing registration')
    return rows

def models():
    lang=read(A/'lang/ko_kr.json')
    labels={'sigil':'부적술','sword':'검','saber':'도','staff':'창과 봉','dart':'암기','fist':'권갑',
            'block':'블록','manual':'비급','material':'재료와 화폐','charm':'장신구','pill':'영약','special':'특수','robe':'방어구'}
    for k,kind in catalog().items():
        m=resolve('wuxia_rpg:item/'+k)
        tex=m['textures']['0']
        check(tex=='wuxia_rpg:'+('block/' if kind=='block' else 'item/')+k,k)
        m={'textures':{'0':tex,'particle':'#0'},'texture_size':[16,16],'gui_light':m['gui_light'],
           'display':m['display'],'elements':m['elements']}
        m['format_version']='1.9.0'
        for e in m['elements']:
            for first in ('왼쪽','오른쪽'):
                for second,vertical,depth in [('왼쪽','아래','뒤'),('오른쪽','위','앞')]:
                    n=e['name']
                    if n==first+second+' 모서리':e['name']=first+' '+vertical+' 모서리'
                    if n==first+second+' 화로 발':e['name']=first+' '+depth+' 화로 발'
                    if n==first+second+' 축 마개':e['name']=('아래' if first=='왼쪽' else '위')+' '+second+' 축 마개'
        count=validate(k,m)
        t='textures/'+tex.split(':')[1]+'.png'
        png=(A/t).read_bytes()
        check(png[:8]==bytes.fromhex('89504e470d0a1a0a') and struct.unpack('>II',png[16:24])==(16,16),k)
        label=lang[('block' if kind=='block' else 'item')+'.wuxia_rpg.'+k]
        yield k,labels[kind],label,count,t,m
def write():
    (ART/'models/item').mkdir(parents=True,exist_ok=True)
    members=[]
    index=[]
    for k,kind,label,n,tex,m in models():
        f=ART/'models/item'/(k+'.json')
        f.write_text(compact_pretty(m),encoding='utf8')
        check(read(f)==m,k)
        texture=ART/tex
        texture.parent.mkdir(parents=True,exist_ok=True)
        shutil.copyfile(A/tex,texture)
        members.extend([f,texture])
        index.append([kind,label,k,n,f.relative_to(OUT).as_posix(),texture.relative_to(OUT).as_posix()])
    with (OUT/'목록.csv').open('w',encoding='utf-8-sig',newline='') as stream:
        w=csv.writer(stream);w.writerow(['분류','한국어 이름','등록 ID','큐브 수','모델','텍스처']);w.writerows(index)
    (OUT/'사용법.txt').write_text('''Rise of the Murim 1.1.2  /  Blockbench 모델 모음

먼저 ZIP 전체를 풉니다. 폴더 구조를 유지하세요.
목록.csv에서 한국어 이름 또는 ID를 찾고 assets/wuxia_rpg/models/item 안의 JSON을 Blockbench에서 엽니다.
Minecraft Java 블록 및 아이템 형식을 사용하세요. 텍스처 연결이 풀리면 목록의 같은 이름 PNG를 불러오세요.
각 모델은 상속 없이 파츠, 회전 중심, 여섯 면의 UV, 손과 바닥, GUI 표시 설정을 갖습니다.
블록 아이템 세 개의 PNG는 textures/block에 있으며 나머지는 textures/item에 있습니다.

이 모음은 편집용입니다. 게임에는 1.1.2 모드 JAR만 쓰세요.
방어구 JSON은 손과 인벤토리, 드롭 상태의 모양을 정의합니다. 캐릭터가 착용한 모델과 동작은 Clothes.java와 64×32 장비 텍스처에서 관리합니다.
기본 문파 제식 도포는 개별 편집을 위해 기본형만 넣었습니다. 게임에서는 소속에 따라 7가지 문파 상의로 바뀝니다.
편집본을 모드에 옮긴 뒤 생성기를 실행하면 변경분이 덮어써집니다. 생성기에도 변경을 반영하거나 편집본을 별도로 보관하세요.
''',encoding='utf8')
    members.extend([OUT/'목록.csv',OUT/'사용법.txt'])
    checks=OUT/'SHA256SUMS.txt'
    checks.write_text(''.join(hashlib.sha256(f.read_bytes()).hexdigest()+'  '+f.relative_to(OUT).as_posix()+'\n' for f in members),encoding='utf8')
    members.append(checks)
    bundle=OUT.parent/(OUT.name+'.zip')
    with zipfile.ZipFile(bundle,'w',zipfile.ZIP_DEFLATED,compresslevel=9) as z:
        for f in members:z.write(f,f.relative_to(OUT).as_posix())
    with zipfile.ZipFile(bundle) as z:
        check(z.testzip() is None and len(z.namelist())==len(set(z.namelist()))==2*len(index)+3,bundle)
    print('Models:',len(index),'cubes:',sum(i[3] for i in index),'min:',min(i[3] for i in index),'max:',max(i[3] for i in index),'bytes:',bundle.stat().st_size)
if __name__=='__main__':write()
