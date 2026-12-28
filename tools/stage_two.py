from pathlib import Path
from zipfile import ZipFile,ZIP_DEFLATED
import json
from phase2 import ITEMS
root=Path(__file__).resolve().parents[1]
base=root/'src/main/resources'
src=root/'src/main/java/kr/wuxia'
cl=root/'src/client/java/kr/wuxia/client'
release=root/'release'
def rel(f):return f.relative_to(root).as_posix()
files=[src/(k+'.java') for k in 'Manual TalismanType Gear Technique Bolt Combat Arts Practice WildLoot Profile Wire Wuxia mixin/MeleeMixin'.split()]
files.extend(cl/(k+'.java') for k in 'WuxiaClient HitboxView TrainingScreen MotionTrack'.split())
files.extend([src/'effect/MurimEffectManager.java',src/'effect/MurimEffectEntity.java',cl.parent/'effect/MurimEffectRenderer.java'])
for key,(category,*_) in ITEMS.items():
    files.append(base/('assets/wuxia_rpg/models/item/'+key+'.json'))
    if category!='manual':
        files.extend(base/('data/wuxia_rpg/'+sub+key+'.json') for sub in ['recipe/','advancement/recipes/'])
files.extend(base/f for f in ['catalog.tsv','fabric.mod.json','assets/wuxia_rpg/lang/ko_kr.json','assets/wuxia_rpg/lang/en_us.json','data/wuxia_rpg/loot_table/entities/rogue_assassin.json'])
files.extend(root/f for f in ['src/gametest/java/kr/wuxia/Checks.java','src/clienttest/java/kr/wuxia/client/AssetCheck.java',
    'src/field/java/kr/wuxia/Field.java','src/field/client/kr/wuxia/client/Film.java',
    'src/field/client/kr/wuxia/mixin/OverlayProbeMixin.java','src/field/client/kr/wuxia/mixin/UseItemProbeMixin.java','src/field/resources/wuxia_field.mixins.json'])
markup=(root/'docs/phase2.md').read_text('utf8').strip()+'\n'
for f in files:
    body=f.read_text('utf8')
    if f.suffix=='.json':
        body=json.dumps(json.loads(body),ensure_ascii=False,indent=2)
    if f.suffix=='.java':assert 'ParticleTypes' not in body and '/*' not in body and '//' not in body,rel(f)
    markup+='\n## '+rel(f)+'\n\n'+chr(96)*3+f.suffix[1:]+'\n'+body.rstrip()+'\n'+chr(96)*3+'\n'
source=release/'Murim-Stage2.md'
source.write_text(markup,encoding='utf8',newline='\n')
target=release/'Murim-Stage2-source.zip'
with ZipFile(target,'w',compression=ZIP_DEFLATED,compresslevel=9) as z:
    for d in ['src','gradle','tools','docs','.github/workflows']:
        for f in sorted((root/d).rglob('*')):
            if f.is_file() and f.suffix not in ('.pyc','.log','.tmp') and '__pycache__' not in f.parts:z.write(f,rel(f))
    for f in ['License.md','README.md','WUXIA_1.21.1.md','gradlew','gradlew.bat','build.gradle','settings.gradle','gradle.properties',rel(source)]:
        if (root/f).is_file():z.write(root/f,f)
    with ZipFile(release/'Wuxia-Studio-1.21.1.zip') as studio:
        for k in ITEMS:
            projects=[f for f in studio.namelist() if f.endswith('/'+k+'.bbmodel')]
            assert len(projects)==1,(k,projects)
            z.writestr('blockbench/'+k+'.bbmodel',studio.read(projects[0]))
    z.write(base/'assets/wuxia_rpg/effect/core.json','blockbench/effect_core.bbmodel')
with ZipFile(target) as z:
    assert z.testzip() is None and len(z.namelist())==len(set(z.namelist()))
    assert all(z.read(rel(f))==f.read_bytes() for f in files)
    with ZipFile(release/'Rise-of-the-Murim-1.21.1-0.6.0.jar') as game:
        for f in files:
            if f.is_relative_to(base) and f.name!='fabric.mod.json':
                assert game.read(f.relative_to(base).as_posix())==z.read(rel(f)),f
        for k in ITEMS:
            tex='assets/wuxia_rpg/textures/item/'+k+'.png'
            assert game.read(tex)==z.read('src/main/resources/'+tex),k
    print('Stage 2',len(files),'listings',len(z.namelist()),'entries',target.stat().st_size,'bytes')
