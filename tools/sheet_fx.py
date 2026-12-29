from pathlib import Path
import os,json,shutil,struct,sys
import xml.etree.ElementTree as ET

root=Path(__file__).resolve().parents[1]
assets=root/'src/main/resources/assets/wuxia_rpg'
dest=assets/'textures/murim'
dest.mkdir(exist_ok=True)
studio=root/'studio'
studio.mkdir(exist_ok=True)
def create(tracks,path):
    timings=json.loads((assets/'effect/timing.json').read_bytes())
    project=ET.fromstring('<EffekseerProject><Root><Name>Root</Name><Children/></Root><ToolVersion>1.53</ToolVersion><Version>3</Version><StartFrame>0</StartFrame><EndFrame>62</EndFrame><IsLoop>True</IsLoop></EffekseerProject>')
    for name,scale,delay in tracks:
        sheet=dest/(name+'.png')
        sx,size=struct.unpack('>II',sheet.read_bytes()[16:24])
        length=max(2,round(sum(timings[name])*.06/len(timings[name])))
        life=length*len(timings[name])
        uri=os.path.relpath(sheet,path.parent).replace(os.sep,'/')
        def fixed(x):return f'<Center>{x}</Center><Max>{x}</Max><Min>{x}</Min>'
        project.find('Root/Children').append(ET.fromstring(f"""<Node>
          <CommonValues><MaxGeneration><Value>1</Value></MaxGeneration><Life>{fixed(life)}</Life><GenerationTimeOffset>{fixed(delay)}</GenerationTimeOffset></CommonValues>
          <ScalingValues><Fixed><Scale><X>{scale}</X><Y>{scale}</Y><Z>{scale}</Z></Scale></Fixed></ScalingValues>
          <RendererCommonValues><ColorTexture>{uri}</ColorTexture><AlphaBlend>2</AlphaBlend><Filter>0</Filter><UV>2</UV>
          <UVAnimation><Size><X>{sx//len(timings[name])}</X><Y>{size}</Y></Size><FrameLength>{length}</FrameLength><FrameCountX>{len(timings[name])}</FrameCountX><FrameCountY>1</FrameCountY><LoopType>0</LoopType></UVAnimation></RendererCommonValues>
          <DrawingValues><Type>2</Type><Sprite><Billboard>0</Billboard></Sprite></DrawingValues>
          <IsRendered>True</IsRendered><Name>{name}</Name><Children/></Node>"""))
    ET.indent(project)
    ET.ElementTree(project).write(path,encoding='utf-8',xml_declaration=True)

def layers_for(project):
    entries=[]
    for node in ET.parse(project).findall('Root/Children/Node'):
        key=node.findtext('Name')
        assert (dest/(key+'.png')).exists()
        entries.append([key,float(node.findtext('ScalingValues/Fixed/Scale/X')),int(node.findtext('CommonValues/GenerationTimeOffset/Center')),int(node.findtext('RendererCommonValues/UVAnimation/FrameLength'))])
    return entries

if len(sys.argv)>1:
    base=Path(sys.argv[1])
    pack=json.loads((base/'effects.json').read_bytes())
    timings={}
    for item in pack['effects']:
        name=item['name']
        path=base/item['group']/(name+'_sheet.png')
        width,height=struct.unpack('>II',path.read_bytes()[16:24])
        assert width==item['frame_size'][0]*item['frames'] and height==item['frame_size'][1] and item['frames']==len(item['durations_ms'])
        shutil.copyfile(path,dest/(name+'.png'))
        timings[name]=item['durations_ms']
    assert len(timings)==100
    (assets/'effect/timing.json').write_text(json.dumps(timings,indent=2)+'\n',encoding='utf8')
    for effect,tracks in {
        'JadeMoon':[('sword_slash_diagonal',5.5,0),('sword_cross_slash',4.5,7),('combat_hit_spark',2.6,10),('combat_qi_fragment',5,11)],
        'FrostCrown':[('cultivation_qi_ring',5,0),('spear_multi_thrust',4,7),('talisman_ice',6,10)],
        'BambooRain':[('sword_trail',4.8,0),('fan_wind_particle',3.8,3),('sword_thrust',3.2,5)],
        'LotusDusk':[('saber_heavy_slash',4.4,0),('saber_qi_wave',5.2,4),('combat_critical_spark',3.1,7)],
        'ScarletSun':[('talisman_charge',4,0),('saber_ultimate',6,7),('talisman_fire',5,10)]
    }.items():
        create(tracks,studio/(effect+('.xml' if effect=='JadeMoon' else '.efkproj')))
layers={}
for project in [studio/'JadeMoon.xml',studio/'FrostCrown.efkproj',studio/'ScarletSun.efkproj',studio/'BambooRain.efkproj',studio/'LotusDusk.efkproj']:
    layers[project.stem]=layers_for(project)
from signatures import generate
generate(root,create,layers_for,layers)
(assets/'effect/layers.json').write_text(json.dumps(layers,indent=2,sort_keys=True)+'\n',encoding='utf8')
