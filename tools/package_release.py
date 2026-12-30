"""Verify the remapped mod and its embedded Fabric API before releasing a single JAR."""
from pathlib import Path
import gzip, hashlib, json, io, shutil, struct, zipfile
from export_models import models

root=Path(__file__).resolve().parents[1]
release=root/'release'
release.mkdir(exist_ok=True)
tag='1.21.1-1.2.1'
jar=root/'out/libs'/f'Rise-of-the-Murim-{tag}.jar'
asset='assets/wuxia_rpg/'
data='data/wuxia_rpg/'
pa='META-INF/jars/player-animation-lib-fabric-2.0.1+1.21.1.jar'
api_name='fabric-api-0.116.19+1.21.1.jar'

def verify(ok,what):
    if not ok:raise ValueError(str(what))

def matches(file,packed):
    raw=file.read_bytes()
    if file.suffix in {'.json','.md'}:
        return raw.replace(b'\r\n',b'\n')==packed.replace(b'\r\n',b'\n')
    return raw==packed

with zipfile.ZipFile(jar) as z:
    names=set(z.namelist())
    verify(z.testzip() is None and len(names)==len(z.namelist()),'CRC or duplicate member')
    meta=json.loads(z.read('fabric.mod.json'))
    verify(meta['id']=='wuxia_rpg' and meta['version']=='1.2.1' and meta['entrypoints']=={
        'main':['kr.wuxia.Wuxia'],'client':['kr.wuxia.client.WuxiaClient']},'entrypoints')
    verify(meta['license']=='All-Rights-Reserved' and all(matches(root/n,z.read(n)) for n in ('License.md','THIRD_PARTY_LICENSES.md')),'license')
    rows=dict(line.split('\t') for line in z.read('catalog.tsv').decode().splitlines())
    for entry in meta['mixins']:
        cfg=json.loads(z.read(entry if isinstance(entry,str) else entry['config']))
        mappings=json.loads(z.read(cfg['refmap']))['mappings']
        for mixin in cfg.get('client',[])+cfg.get('mixins',[]):
            key=cfg['package'].replace('.','/')+'/'+mixin
            verify(key+'.class' in names,key)
            if mixin!='MotionPlayerMixin':verify(key in mappings and mappings[key],key+' missing production mappings')
    verify(len(rows)==175,'catalog')
    for key in rows:verify(asset+'models/item/'+key+'.json' in names,key)
    verified=list(models())
    verify(len(verified)==178,'expected 178 complete item models')
    for file in (root/'src/main/resources/assets/wuxia_rpg').rglob('*'):
        if file.is_file() and file.suffix in ('.png','.json'):
            key=file.relative_to(root/'src/main/resources').as_posix()
            key=key.replace('/player_animation/','/player_animations/')
            verify(matches(file,z.read(key)),'Rebuild before packaging: '+key)
    print('Checked',len(verified),'models and',sum(m[3] for m in verified),'cuboids')
    for prefix,count in [('blockstates/',7),('textures/entity/',20),('models/item/form/',13),('sounds/',31)]:
        verify(sum(n.startswith(asset+prefix) for n in names)==count,prefix)
    for prefix,count in [('recipe/',49),('advancement/recipes/',49),('loot_table/entities/',9),('structure/',46),('worldgen/biome/',4),('worldgen/template_pool/',46),
                         ('worldgen/structure/',46),('worldgen/structure_set/',46)]:
        verify(sum(n.startswith(data+prefix) for n in names)==count,prefix)
    for cls in ['MurimEffectType','MurimEffectManager','MurimEffectEntity','MurimEffectRenderer']:
        verify('kr/wuxia/effect/'+cls+'.class' in names,cls)
    verify(asset+'effect/core.json' in names,'Blockbench model')
    for n in names:
        if n in ('META-INF/jars/'+api_name,pa):continue
        verify(not n.endswith(('.java','.jar','.py','.wav','.dat','.log','.psd')) and
               'AssetCheck' not in n and '/Checks' not in n and not n.startswith(('kr/wuxia/Field','kr/wuxia/client/Film')) and 'ProbeMixin' not in n,n)
        b=z.read(n)
        if n.endswith('.json'):json.loads(b)
        if n.endswith('.class'):verify(b[:4]==bytes.fromhex('cafebabe') and int.from_bytes(b[6:8])==65,n)
        if n.endswith('.nbt'):verify(gzip.decompress(b)[0]==10,n)
        if n.endswith('.png'):
            size=(18,18) if "/mob_effect/" in n else (256,128) if n.endswith('/effect_atlas.png') else (32,32) if '/entity/effect/' in n else (64,32) if '/models/armor/' in n else (64,64) if '/entity/' in n else (16,16)
            if n.endswith(('/scarlet_regent.png','/frost_warden.png')):size=(64,128)
            if '/textures/gui/jianghu.png' in n:size=(256,256)
            if '/textures/murim/' in n:
                count=len(json.loads(z.read(asset+'effect/timing.json'))[Path(n).stem])
                w,h=struct.unpack('>II',b[16:24])
                verify(w%count==0 and h>0 and w//count<=128,n)
            else:verify(struct.unpack('>II',b[16:24])==size,n)
        if n.endswith('.ogg'):
            off=b.index(b'\x01vorbis')
            verify(b.startswith(b'OggS') and b[off+11]==1 and int.from_bytes(b[off+12:off+16],'little')==22050,n)
    for file in (root/'src/main/resources/data/wuxia_rpg').rglob('*'):
        if file.is_file() and file.suffix in ('.json','.nbt'):
            key=file.relative_to(root/'src/main/resources').as_posix()
            if key in names:verify(matches(file,z.read(key)),'Rebuild before packaging: '+key)
    sounds=json.loads(z.read(asset+'sounds.json'))
    verify(len(sounds)==29,'sound events')
    paths={asset+'sounds/'+n.split(':')[1]+'.ogg' for event in sounds.values() for n in event['sounds']}
    verify(paths=={n for n in names if n.endswith('.ogg')},'sound bank')
    for n in paths:verify(z.read(n)==(root/'src/main/resources'/n).read_bytes(),n)
    for key,info in sounds.items():
        for locale in ['ko_kr','en_us']:
            verify(info['subtitle'] in json.loads(z.read(asset+'lang/'+locale+'.json')),key)
    for n in ['motion','model']:
        print(n, sum(x.compress_size for x in z.infolist() if n in x.filename.lower()))
    api_path='META-INF/jars/'+api_name
    verify(meta['name']=='Rise of the Murim' and {x['file'] for x in meta['jars']}=={api_path,pa},'single JAR metadata')
    verify(hashlib.sha256(z.read(pa)).hexdigest()=='21745a2ba2cb41ff6e59f8a8453d14c887c02c1b1205b4d5e073d8aee5f61b6a','PlayerAnimator digest')
    api=z.read(api_path)
    verify(hashlib.sha1(api).hexdigest()=='4f99f687dd94ef664b6c43f7ad038f1cf861e8cf','Fabric API digest')
    with zipfile.ZipFile(io.BytesIO(api)) as nested:
        verify(json.loads(nested.read('fabric.mod.json'))['id']=='fabric-api' and nested.testzip() is None,'nested API')
    for lang in ['ko_kr','en_us']:
        strings=json.loads(z.read(asset+'lang/'+lang+'.json'))
        verify(strings['category.wuxia_rpg']==meta['name'],lang)
        for key in ['training','quick','palm']:verify('key.wuxia_rpg.'+key in strings,key)
target=release/jar.name
shutil.copyfile(jar,target)
verify(target.read_bytes()==jar.read_bytes(),'release copy')
print(target.name,target.stat().st_size,hashlib.sha256(target.read_bytes()).hexdigest())
