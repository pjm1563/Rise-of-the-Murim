"""Check the browser-generated projects against Java geometry and pack the editor archive."""
import base64,csv,hashlib,io,json,sys,zipfile
from pathlib import Path
from export_models import ART,OUT,ROOT,check,models,read
from gallery import gallery

def payload(record):
    return json.dumps(record,ensure_ascii=False,separators=(',',':')).encode('utf8')

def verify_native(k,m,p,texture):
    check(p['name']==k and p['java_block_version']=='1.9.0' and p['meta']['model_format']=='java_block',k)
    check(bool(p.get('front_gui_light'))==(m['gui_light']=='front') and len(p['textures'])==1,k)
    t=p['textures'][0]
    check(not t.get('path') and not t.get('relative_path') and t.get('internal'),k+' external texture')
    check(base64.b64decode(t['source'].split(',')[1],validate=True)==texture,k+' embedded texture')
    cubes={c['name']:c for c in p['elements']}
    check(len(cubes)==len(m['elements']),k)
    check(len(p['groups'])>0 and {g['uuid'] for g in p['groups']}=={g['uuid'] for g in p['outliner']},k+' groups')
    check(sorted(c['uuid'] for c in p['elements'])==sorted(id for g in p['outliner'] for id in g['children']),k+' grouping')
    for e in m['elements']:
        c=cubes[e['name']]
        check(all(abs(a-b)<1e-12 for side in ('from','to') for a,b in zip(c[side],e[side],strict=True)),(k,e['name']))
        for side,f in e['faces'].items():
            check(c['faces'][side]['uv']==f['uv'] and c['faces'][side]['texture']==0,(k,side))
        if 'rotation' in e:
            r=e['rotation'];v=[0,0,0];v['xyz'.index(r['axis'])]=r['angle']
            check(all(abs(a-b)<1e-12 for a,b in zip(c['origin'],r['origin'],strict=True)) and c['rotation']==v,(k,r))
    for view,values in m['display'].items():
        saved=p['display'].get(view,{})
        for prop,v in values.items():
            check(saved.get(prop,[1]*3 if prop=='scale' else [0]*3)==v,(k,view,prop))

def package():
    report=read(ROOT/'out/bb-qa/result.json')
    check(report['loaded'] and not report.get('failure') and not report.get('errors') and report['tested']==178,report.get('failure'))
    projects=report['projects']
    check(len(projects)==178,'incomplete check')
    index=io.StringIO()
    writer=csv.writer(index)
    writer.writerow(['분류','이름','등록 ID','큐브','그룹','Blockbench 파일','게임 모델','텍스처'])
    members={};total=groups=0
    for k,kind,label,n,tex,m in models():
        f='models/item/'+k+'.json'
        check(read(ART/f)==m,k+' stale JSON')
        p=projects[k]
        verify_native(k,m,p,(ART/tex).read_bytes())
        filename=f'Blockbench/{kind}/{k}.bbmodel'
        members[filename]=payload(p)
        java='assets/wuxia_rpg/'+f
        mat='assets/wuxia_rpg/'+tex
        members[java]=(ART/f).read_bytes();members[mat]=(ART/tex).read_bytes()
        writer.writerow([kind,label,k,n,len(p['groups']),filename,java,mat])
        total+=n;groups+=len(p['groups'])
    check(total==report['cubes'],'cube count')
    gallery(Path(sys.argv[1]) if len(sys.argv)>1 else ROOT/'run',projects)
    members['Wuxia-Catalog.html']=(OUT.parent/'Wuxia-Catalog.html').read_bytes()
    members['목록.csv']=index.getvalue().encode('utf-8-sig')
    extras=[]
    for pat in ['studio/swordsmanship/*.json','studio/weapons/*.efkproj','studio/*.efkproj','studio/*.efkefc','studio/JadeMoon.xml',
                'docs/weapon_effects.md','src/main/resources/assets/wuxia_rpg/textures/murim/*.png']:
        for path in sorted(ROOT.glob(pat)):
            if path.name=='JadeMoon.efkproj':continue
            extras.append(path.relative_to(ROOT).as_posix())
            members[extras[-1]]=path.read_bytes()
    members['시작하기.txt']=f"""Rise of the Murim  /  Minecraft Java 1.21.1  /  편집용 모델 178종

ZIP을 풀고 Wuxia-Catalog.html을 브라우저에서 여세요.
이름이나 ID로 검색한 뒤 ‘Blockbench 저장’을 누르면 PNG가 포함된 .bbmodel을 저장할 수 있습니다.
Blockbench 폴더에서 분류별 파일을 직접 열어도 됩니다. 같은 이름의 원본은 보관하고 복사본에서 편집하세요.

게임에 적용하려면 Blockbench에서 Java 블록 및 아이템 모델로 내보냅니다.
프로젝트의 1.9–1.21.5 형식은 마인크래프트 1.21.1을 포함합니다.
파일에 보이는 1.9.0은 이 범위를 가리키는 Blockbench 버전 표기입니다.
assets 폴더에는 원본의 상속을 풀어 둔 JSON과 16×16 PNG가 있습니다.
텍스처를 수정했다면 별도로 PNG를 내보내 목록.csv의 텍스처 경로에 맞춰야 합니다.
세 블록 아이템은 textures/block을 사용하며 다른 아이템은 textures/item을 사용합니다.

studio/swordsmanship/sword.geo.json을 Blockbench에서 연 후 애니메이션 탭에서 sword.animation.json을 가져오세요.
전체 44개 동작은 animation.json에 있습니다. 대검은 greatsword.geo.json과 heavy 동작, 쌍검은 dual.geo.json과 dual 동작을 사용하세요.
docs/weapon_effects.md에는 병기별 Effekseer 프로젝트와 사용한 이미지가 정리되어 있습니다.
경로가 연결되도록 studio와 src 폴더를 함께 유지하세요. 신규 병기는 studio/BambooRain.efkefc와 studio/LotusDusk.efkefc에서 편집할 수 있습니다.

이 ZIP은 mods 폴더에 넣지 않습니다. 게임에는 v1.1.2 모드 JAR을 사용하세요.
방어구는 손, 인벤토리, 드롭 상태의 편집본입니다. 착용 중 외형과 모션은 Clothes.java와 착용용 텍스처가 관리합니다.
문파 제식 도포는 기본형입니다. 소속별 전환을 유지하려면 기존 게임 모델의 overrides도 보존하세요.
공유 부모를 수정하면 파생 아이템에도 반영됩니다. 특정 아이템만 바꾸려면 해당 ID만 재정의하세요.

Blockbench Web {report['version']}에서 Java 모델 178종을 읽고 PNG를 내장한 프로젝트를 저장한 뒤 다시 열었습니다.
큐브 {total:,}개, 그룹 {groups:,}개, 좌표·회전·UV·텍스처·표시 설정을 점검했습니다.
""".encode('utf8')
    members['SHA256SUMS.txt']=''.join(hashlib.sha256(v).hexdigest()+'  '+k+'\n' for k,v in members.items()).encode('utf8')
    dest=OUT.parent/'Wuxia-Studio-1.21.1.zip'
    with zipfile.ZipFile(dest,'w',zipfile.ZIP_DEFLATED,compresslevel=9) as z:
        for k,v in members.items():z.writestr(k,v)
    with zipfile.ZipFile(dest) as z:
        check(z.testzip() is None and len(z.namelist())==len(members)==3*len(projects)+4+len(extras),'archive')
        for k,v in members.items():check(z.read(k)==v,k)
    for name,content in members.items():
        if name.startswith('Blockbench/'):
            target=OUT.parent/'Wuxia-Studio-1.21.1'/name
            target.parent.mkdir(parents=True,exist_ok=True)
            if not target.exists():target.write_bytes(content)
    print(dest.name,dest.stat().st_size,report['version'],len(projects),total,groups)
if __name__=='__main__':package()
