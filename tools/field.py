# Run two Loom clients against a new loopback-only test world.
import json, subprocess, time
from pathlib import Path
from imageio_ffmpeg import get_ffmpeg_exe

root=Path('out/field').resolve()
root.mkdir(exist_ok=False)
processes={}
def start(name,side,flags,extra):
    args=json.loads(Path('out/run'+side+'.json').read_text())
    log=(root/(name+'.log')).open('w')
    processes[name]=subprocess.Popen(['java','-XX:ActiveProcessorCount=2','-Xmx1650m',*flags,*args,*extra],
                                      cwd=root/name,stdout=log,stderr=subprocess.STDOUT)
def wait_for(names,token,timeout):
    end=time.monotonic()+timeout
    while time.monotonic()<end:
        if all(token in (root/(n+'.log')).read_text(errors='replace') for n in names):return
        for name,proc in processes.items():
            if proc.poll() is not None and 'FILM_DONE' not in (root/(name+'.log')).read_text(errors='replace'):
                raise RuntimeError(name+' stopped unexpectedly')
        time.sleep(2)
    raise TimeoutError(token)
def encode(name):
    lines=[]
    groups={}
    for f in (root/name/'frames').glob('*.png'):
        n,t,_=map(int,f.stem.split('-'))
        groups.setdefault(n,[]).append((t,f))
    if not groups:return
    with (root/(name+'.tsv')).open('w') as info:
        for n,files in sorted(groups.items()):
            files.sort()
            length=3250 if n<33 else 2050 if n<100 else 4300
            print(n,len(lines),length//50,len(files),files[0][0],files[-1][0],sep='\t',file=info)
            for ms in range(0,length,50):
                lines.append(min(files,key=lambda f:abs(f[0]-ms))[1])
    command=[get_ffmpeg_exe(),'-loglevel','error','-f','image2pipe','-vcodec','png','-r','20','-i','-',
             '-an','-pix_fmt','yuv420p','-c:v','libx264','-preset','veryfast','-crf','17','-movflags','+faststart',str(root/(name+'.mp4'))]
    with subprocess.Popen(command,stdin=subprocess.PIPE) as proc:
        for pic in lines:proc.stdin.write(pic.read_bytes())
        proc.stdin.close()
        if proc.wait():raise RuntimeError('encoding failed')
    print(name,len(groups),len(lines))
try:
    (root/'server').mkdir()
    (root/'server/server.properties').write_text('''server-ip=127.0.0.1
server-port=25586
online-mode=false
enforce-secure-profile=false
max-players=2
level-seed=20790401
spawn-protection=0
view-distance=4
simulation-distance=3
allow-flight=true
gamemode=creative
max-tick-time=180000
''')
    start('server','Server',[],['nogui'])
    wait_for(['server'],'Done (',180)
    for name in ['Swordsman','Witness']:
        (root/name).mkdir()
        (root/name/'options.txt').write_text('''version:3955
enableVsync:false
graphicsMode:0
renderDistance:3
simulationDistance:3
guiScale:1
maxFps:30
clouds:false
pauseOnLostFocus:false
entityShadows:true
particles:0
tutorialStep:none
joinedFirstServer:true
skipMultiplayerWarning:true
onboardAccessibility:false
bobView:false
''')
        start(name,'Client',['-Dmurim.camera='+str(name=='Witness').lower()],
              ['--username',name,'--width','640','--height','360','--quickPlayMultiplayer','127.0.0.1:25586'])
    wait_for(['Witness','Swordsman'],'FILM_DONE',620)
finally:
    for proc in processes.values():
        if proc.poll() is None:proc.terminate()
    for log in root.glob('*.log'):
        content=log.read_text(errors='replace')
        for line in content.splitlines():
            if any(s in line for s in ['NATURAL ','START ','READY ','RESULT ','ARENA ','FIELD_DONE']):print(line[:230])
        print(log.name,content[-1800:])
    for name in ['Witness','Swordsman']:encode(name)
