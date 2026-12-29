from pathlib import Path
from zipfile import ZipFile,ZIP_DEFLATED
import gzip,json,hashlib,subprocess

root=Path(__file__).resolve().parents[1]
release=root/'release'
game=release/'Rise-of-the-Murim-1.21.1-0.9.0.jar'
markup=release/'Murim-Martial.md'
source=release/'Murim-Martial-source.zip'
def rel(path):return path.relative_to(root).as_posix()
def paths(*args):
    data=subprocess.check_output(['git',args[0],'-z',*args[1:]],cwd=root)
    return [root/n for n in data.decode().split(chr(0)) if n]
files=sorted(p for p in paths('diff','--name-only','a44795c','--','src','tools','.github','build.gradle') if p.is_file())
assert any(p.name=='Wonders.java' for p in files)
for name in ("Murim-Armory.png","Murim-Martial.mp4","Murim-Wonders.mp4","Wuxia-Studio-1.21.1.zip","Wuxia-Blockbench-1.21.1.zip"):
    f=release/name
    assert f.is_file() and f.stat().st_size>1024
    if f.suffix=='.zip':
        with ZipFile(f) as archive:
            assert archive.testzip() is None
            for line in archive.read('SHA256SUMS.txt').decode().splitlines():
                digest,member=line.split('  ',1)
                assert hashlib.sha256(archive.read(member)).hexdigest()==digest
    elif f.suffix=='.mp4':
        with f.open('rb') as src:assert src.read(8)[4:]==b'ftyp'
text=(root/'docs/martial.md').read_text('utf8').strip()+'\n'
with ZipFile(game) as jar:
    assert jar.testzip() is None
    for p in files:
        if p.is_relative_to(root/'src/main/resources') and p.name not in ('fabric.mod.json','wuxia_rpg.mixins.json'):
            assert jar.read(p.relative_to(root/'src/main/resources').as_posix())==p.read_bytes(),p
        if p.suffix=='.nbt':
            assert gzip.decompress(p.read_bytes())[0]==10
            text+='\n## '+rel(p)+'\n\nSHA-256  '+hashlib.sha256(p.read_bytes()).hexdigest()+'\n'
        elif p.suffix in ('.java','.json','.py','.gradle','.yml'):
            body=p.read_text('utf8')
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
