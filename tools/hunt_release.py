from pathlib import Path
from zipfile import ZipFile,ZIP_DEFLATED
import gzip,json,hashlib,subprocess

root=Path(__file__).resolve().parents[1]
release=root/'release'
game=release/'Rise-of-the-Murim-1.21.1-1.1.0.jar'
markup=release/'Murim-Hunt.md'
source=release/'Murim-Hunt-source.zip'
def rel(path):return path.relative_to(root).as_posix()
def paths(*args):
    data=subprocess.check_output(['git',args[0],'-z',*args[1:]],cwd=root)
    return [root/n for n in data.decode().split(chr(0)) if n]
files=sorted(p for p in paths('diff','--name-only','6e6d4fa','--','src','tools','.github','build.gradle','gradle.properties') if p.is_file())
assert any(p.name=='Journal.java' for p in files)
for video in ['Murim-Hunt.mp4','Murim-Dojo.mp4']:
    with (release/video).open('rb') as src:assert src.read(8)[4:]==b'ftyp'
def order(p):
    name=rel(p)
    if p.name in ('build.gradle','gradle.properties','fabric.mod.json'):return 0,name
    if 'models/item/' in name or 'models/hand/' in name or 'mixin/' in name:return 1,name
    if p.name in ('Grip.java','Gear.java'):return 2,name
    if p.name in ('FocusPoint.java','Bolt.java','StarProjectile.java'):return 3,name
    if p.suffix=='.java' and not ('/field/' in name or '/gametest/' in name):return 4,name
    if '/player_animation/' in name:return 5,name
    return 6,name
files.sort(key=order)
text=(root/'docs/hunt.md').read_text('utf8').strip()+'\n'
tree={}
for path in paths('ls-files','--','src','gradle','tools','docs','.github/workflows','*.gradle','gradle.properties','gradlew','gradlew.bat'):
    folder=tree
    for part in path.relative_to(root).parts:folder=folder.setdefault(part,{})
def outline(node,prefix=''):
    for name in sorted(node):
        yield prefix+name+('/' if node[name] else '')
        yield from outline(node[name],prefix+'    ')
text+='\n## 프로젝트 구조\n\n'+chr(96)*3+'text\n'+'\n'.join(outline(tree))+'\n'+chr(96)*3+'\n'
with ZipFile(game) as jar:
    assert jar.testzip() is None
    for p in files:
        if p.is_relative_to(root/'src/main/resources') and p.name not in ('fabric.mod.json','wuxia_rpg.mixins.json'):
            assert jar.read(p.relative_to(root/'src/main/resources').as_posix().replace('/player_animation/','/player_animations/'))==p.read_bytes(),p
        if p.suffix=='.nbt':
            assert gzip.decompress(p.read_bytes())[0]==10
            text+='\n## '+rel(p)+'\n\nSHA-256  '+hashlib.sha256(p.read_bytes()).hexdigest()+'\n'
        elif p.suffix in ('.java','.json','.py','.gradle','.yml','.properties','.tsv','.html'):
            body='\n'.join(row.rstrip() for row in p.read_text('utf8').splitlines())
            if p.suffix=='.json':body=json.dumps(json.loads(body),ensure_ascii=False,indent=2)
            if p.suffix=='.java':assert 'ParticleTypes' not in body and '/*' not in body and '//' not in body,p
            text+='\n## '+rel(p)+'\n\n'+chr(96)*3+p.suffix[1:]+'\n'+body.rstrip()+'\n'+chr(96)*3+'\n'
markup.write_text(text,encoding='utf8',newline='\n')
with ZipFile(source,'w',compression=ZIP_DEFLATED,compresslevel=9) as out:
    for p in paths('ls-files','--','src','gradle','tools','docs','.github/workflows','*.gradle','gradle.properties','gradlew','gradlew.bat','README.md','License.md','WUXIA_1.21.1.md'):
        if p.is_file():out.write(p,rel(p))
    out.write(markup,rel(markup))
with ZipFile(source) as out:
    assert out.testzip() is None
    assert len(out.namelist())==len(set(out.namelist()))
    for p in files:assert out.read(rel(p))==p.read_bytes()
    print(len(files),'changed files',len(out.namelist()),'entries',source.stat().st_size,'bytes')
