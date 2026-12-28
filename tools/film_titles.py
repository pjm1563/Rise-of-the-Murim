# Overlay Korean chapter legends on two matching, silent framebuffer recordings.
import json, os, re, subprocess, sys
from pathlib import Path

root=Path(__file__).resolve().parents[1]
folder=Path(sys.argv[1]).resolve()
land=Path(os.environ.get('MURIM_LAND',folder)).resolve()
os.chdir(folder)
ffmpeg=os.environ.get("FFMPEG","ffmpeg")
def run(*args):
    subprocess.run([ffmpeg,'-hide_banner','-loglevel','error','-y',*args],check=True)
def timeline(player,directory=folder):
    return {int(n):(int(start),int(length)) for n,start,length,*_ in
            (line.split() for line in (directory/(player+'.tsv')).read_text().splitlines())}
def clock(frame):
    s,cs=divmod(frame*5,100)
    return f'{s//3600}:{s//60%60:02}:{s%60:02}.{cs:02}'
def header(width,height):
    return f'''[Script Info]
ScriptType: v4.00+
PlayResX: {width}
PlayResY: {height}
ScaledBorderAndShadow: yes
[V4+ Styles]
Format: Name, Fontname, Fontsize, PrimaryColour, SecondaryColour, OutlineColour, BackColour, Bold, Italic, Underline, StrikeOut, ScaleX, ScaleY, Spacing, Angle, BorderStyle, Outline, Shadow, Alignment, MarginL, MarginR, MarginV, Encoding
Style: Note,Malgun Gothic,26,&H00F4F4ED,&H00F4F4ED,&H0016120C,&H00000000,-1,0,0,0,100,100,0,0,1,0,0,5,0,0,0,1
[Events]
Format: Layer, Start, End, Style, Name, MarginL, MarginR, MarginV, Effect, Text
'''
gold='94D7FA'
jade='BDE393'
ivory='EEFAFF'
slate='BEC0A9'
def label(start,end,x,y,s,size=26,c=ivory,anchor=5):
    return f'Dialogue: 0,{clock(start)},{clock(end)},Note,,0,0,0,,{{\\an{anchor}\\pos({x},{y})\\fs{size}\\c&H{c}&}}{s}\n'
def encode(files,graph,title,subs,frames):
    Path('captions.ass').write_text(subs,encoding='utf-8-sig')
    run(*files,'-filter_complex',graph+',ass=captions.ass[v]','-map','[v]','-frames:v',str(frames),'-an',
        '-c:v','libx264','-crf','21' if title=='Murim-World' else '17','-pix_fmt','yuv420p','-preset','fast','-movflags','+faststart',title+'.mp4')
main=root/'src/main/java/kr/wuxia'
lang=json.loads((root/'src/main/resources/assets/wuxia_rpg/lang/ko_kr.json').read_text(encoding='utf8'))
signatures={k:(name,int(shots),int(angle),fx) for k,name,shots,angle,fx in re.findall(
    r'(\w+)\("([^"]+)",(\d+),(\d+),.*?Effect\.(\w+)\)',(main/'Technique.java').read_text(encoding='utf8'))}
arts={k:(name,tip) for k,name,tip in re.findall(r'new Art\("(\w+)","([^"]+)","([^"]+)"',(main/'Arts.java').read_text(encoding='utf8'))}
arts['blood_flame_palm_manual']=('혈염장','체력과 내공을 소모해 불꽃 장풍 발사')
effects={'PUSH':'밀치기','PIERCE':'관통','PLAIN':'직격','WEAK':'약화','FROST':'둔화','BURN':'발화',
         'DRAIN':'흡혈','LAUNCH':'강한 밀치기','DART':'암기','POISON':'중독','SNARE':'속박','VENOM':'중독 대상 추가 피해'}
chapters=[]
def combat():
    a,b=timeline('Swordsman'),timeline('Witness')
    source=Path('Witness.log').read_text(encoding='utf8',errors='replace')
    names={int(i):k for i,k in re.findall(r'RESULT (\d+) (\w+)',source)}
    count=49
    duration=sum(a[i][1] for i in range(count))
    text=header(1280,524)
    text+=label(0,duration,26,35,'RISE OF THE MURIM',25,gold,4)
    text+=label(0,duration,1254,35,'1.21.1    /    MULTIPLAYER',22,slate,6)
    text+=label(0,duration,26,476,'01   시전자  ·  1인칭',24,jade,4)
    text+=label(0,duration,1254,476,'02   관전자  ·  상대 시점',24,jade,6)
    for i in range(count):
        assert a[i]==b[i]
        s,n=a[i];e=s+n
        key=names[i]
        if i<33:
            name=lang['item.wuxia_rpg.'+key]
            skill,shots,angle,effect=signatures[key]
            chapters.append((0,s/20,f'{name} · {skill}'))
            shape=f'{shots}갈래' if shots else f'{angle*2}° 범위'
            if shots==1:shape='직선'
            text+=label(s,e,640,35,f'병기  {i+1:02} / 33     {name}   ·   {skill}',34)
            text+=label(s,s+40,640,476,'기본 공격   /   3연격',27,gold)
            text+=label(s+40,e,640,476,f'Y    {skill}     {shape}  ·  {effects[effect]}',28,gold)
        else:
            name,tip=arts[key]
            chapters.append((1,s/20,name))
            hotkey='Z' if i==48 else 'X'
            text+=label(s,e,640,35,f'무공  {i-32:02} / 16     {name}',34)
            text+=label(s,e,640,476,f'{hotkey}    {tip}',26,gold)
    graph=('[0:v][1:v]hstack, pad=1280:524:0:72:color=0x0c2025,'
           'drawbox=x=638:y=72:w=4:h=360:color=0x0c2025:t=fill,'
           'drawbox=x=0:y=70:w=1280:h=2:color=0xaa8755:t=fill,'
           'drawbox=x=0:y=432:w=1280:h=2:color=0xaa8755:t=fill')
    encode(['-i','Swordsman.mp4','-i','Witness.mp4'],graph,'Murim-Combat',text,duration)

def tour():
    view='Witness' if (land/'Witness.tsv').exists() else 'Swordsman'
    b=timeline(view,land)
    start=b[100][0]
    source=(land/'Swordsman.log').read_text(encoding='utf8',errors='replace')
    locations=re.findall(r'NATURAL (\w+) (-?\d+) (-?\d+, -?\d+, -?\d+)',source)
    names=['무당파','영산','절벽 끝','수련 동굴','중원 매화장','북방 설송촌','서역 적사채','남강 청죽리','동해 해월진']
    tips=['부적술  ·  천뢰진과 태극심결','기연  ·  최대 영력 +20','기연  ·  낙엽보','기연  ·  초당 내공 +1',
          '매화검과 꽃잎 정수를 파는 장터','한옥과 한빙권갑을 파는 설송촌','현철 주괴와 흑월도를 파는 서역 장터',
          '해독단과 독침을 파는 청죽리','태극부법 입문서와 호신부를 파는 해월진']
    count=len(locations)
    assert count==len(names)
    duration=sum(b[100+i][1] for i in range(count))
    text=header(1280,860)
    text+=label(0,duration,24,34,'RISE OF THE MURIM',24,gold,4)
    text+=label(0,duration,1256,34,'SEED    '+locations[0][1],24,slate,6)
    for i,(site,seed,pos) in enumerate(locations):
        s,n=b[100+i];s-=start;e=s+n
        chapters.append((2,s/20,names[i]))
        text+=label(s,e,640,34,f'{i+1:02}  /  {count:02}     {names[i]}',34)
        text+=label(s,e,26,825,tips[i],28,gold,4)
        text+=label(s,e,1254,825,'XYZ    '+pos,26,jade,6)
    graph=f'[0:v]trim=start_frame={start},setpts=PTS-STARTPTS,scale=1280:720:flags=lanczos,pad=1280:860:0:70:color=0x0c2025'
    encode(['-i',str(land/(view+'.mp4'))],graph,'Murim-World',text,duration)
def gallery():
    b=timeline('Swordsman')
    source=Path('Swordsman.log').read_text(encoding='utf8',errors='replace')
    names={int(i):k for i,k in re.findall(r'RESULT (\d+) (\w+)',source)}
    lookup={}
    for line in (root/'docs/effects.md').read_text(encoding='utf8').splitlines():
        if line.startswith('| '):
            cells=[x.strip().strip(chr(96)) for x in line.split('|')]
            if len(cells)==8:lookup[cells[1]]=cells[2]
    duration=sum(n for start,n in b.values())
    text=header(960,664)
    text+=label(0,duration,20,31,'MURIM   /   FX',24,gold,4)
    text+=label(0,duration,940,633,'01   이펙트 시연',19,jade,6)
    for i,(s,n) in b.items():
        key=names[i];e=s+n
        text+=label(s,e,480,31,lookup[key],30)
        text+=label(s,e,940,31,f'{i-199:02}  /  {len(b):02}',23,slate,6)
        text+=label(s,e,20,633,key,24,gold,4)
    graph='[0:v]scale=960:540:flags=lanczos,pad=960:664:0:62:color=0x0c2025'
    encode(['-i','Swordsman.mp4'],graph,'Murim-Effects',text,duration)
if __name__=='__main__':
    if 'gallery' in sys.argv:gallery()
    if len(sys.argv)==2 or 'combat' in sys.argv:combat()
    if len(sys.argv)==2 or 'tour' in sys.argv:tour()
    if len(chapters)==58:
        rows={row.split('|')[1].strip().strip(chr(96)):row.split('|')[2].strip()
              for row in (root/'docs/effects.md').read_text(encoding='utf8').splitlines() if row.startswith('| ') and len(row.split('|'))==8}
        enum=(main/'effect/MurimEffectType.java').read_text(encoding='utf8')
        keys=re.findall(r'^    ([A-Z_]+)\([A-Z]+,0x',enum,re.M)
        assert len(keys)==80
        chapters.extend((3,i*33/20,rows[key]+' · '+key) for i,key in enumerate(keys))
        page=(root/'tools/film_player.html').read_text(encoding='utf8')
        Path('Murim-Player.html').write_text(page.replace('__CHAPTERS__',json.dumps(chapters,ensure_ascii=False)),encoding='utf8')
