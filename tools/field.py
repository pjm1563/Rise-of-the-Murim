# Run two Loom clients against a new loopback-only test world.
import os, json, subprocess, time
from pathlib import Path
from imageio_ffmpeg import get_ffmpeg_exe

dedicated=os.getenv('REMOTE')=='true'
host_name='Server' if dedicated else 'Swordsman'
clients=['Swordsman','Witness']
dojo=os.getenv("MURIM_DOJO")=="true"
hunt=os.getenv('MURIM_HUNT')=='true'
journey=os.getenv('MURIM_JOURNEY','')
root=Path('out/field'+journey).resolve()
root.mkdir(exist_ok=False)
processes={}
martial=os.getenv('MURIM_MARTIAL')=='true'
wonders=os.getenv('MURIM_WONDERS')=='true'
regions=os.getenv('MURIM_REGIONS')=='true'
alchemy=os.getenv('MURIM_ALCHEMY')=='true'
gallery=os.getenv('MURIM_GALLERY')=='true'
tour=bool(journey) or gallery or os.getenv('MURIM_TOUR')=='true'
def start(name,side,flags,extra):
    args=json.loads(Path('out/run'+side+'.json').read_text())
    log=(root/(name+'.log')).open('w')
    temp=root/name/'native-tmp'
    temp.mkdir()
    processes[name]=subprocess.Popen(['java','-Djava.io.tmpdir='+str(temp),'-Dorg.lwjgl.system.SharedLibraryExtractPath='+str(temp/'lwjgl'),'-XX:ActiveProcessorCount=2','-Xmx2800m' if name==host_name else '-Xmx1650m',*flags,*args,*extra],
                                      cwd=root/name,stdout=log,stderr=subprocess.STDOUT)
def wait_for(names,token,timeout):
    end=time.monotonic()+timeout
    while time.monotonic()<end:
        if all(token in (root/(n+'.log')).read_text(errors='replace') for n in names):return
        for name,proc in processes.items():
            log=(root/(name+'.log')).read_text(errors='replace')
            if (dojo or hunt or journey or martial or wonders or regions) and ('Encountered an unexpected exception' in log or 'Client disconnected with reason:' in log and 'FIELD_DONE' not in (root/(host_name+'.log')).read_text(errors='replace')):
                raise RuntimeError(name+' lost session')
            if proc.poll() is not None and 'FILM_DONE' not in log:
                raise RuntimeError(name+' stopped unexpectedly')
        time.sleep(2)
    raise TimeoutError(token)
def encode(name):
    if hunt or dojo or journey:host=(root/'Swordsman.log').read_text(errors='replace')
    lines=[]
    groups={}
    for f in (root/name/'frames').glob('*.png'):
        n,t,_=map(int,f.stem.split('-'))
        groups.setdefault(n,[]).append((t,f))
    if not groups:return
    with (root/(name+'.tsv')).open('w') as info:
        for n,files in sorted(groups.items()):
            files.sort()
            length=(5050 if n==512 else 3350) if martial else (5000 if dedicated else 2550) if wonders else (3250 if n<410 else 3800) if regions else 4000 if alchemy else 3250 if n<33 else 2050 if n<49 else 5000 if n<57 else 2400 if n<63 else 3800 if n<100 else 4300 if n<200 else 1650
            if hunt or dojo or journey:
                import re
                duration=re.search(r'RESULT '+str(n)+r' \w+ (?:\d+ ){5}(\d+)',host)
                if duration:length=max(50,round(int(duration[1])/50)*50)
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
    if dedicated:
        import remote
        remote.renderers(root)
        remote.server(root/'Server',6 if dojo or wonders else 4)
        start('Server','Server',['-Dmurim.remote=true','-Dmurim.wonders='+str(wonders).lower(),'-Dmurim.dojo='+str(dojo).lower(),'-Dmurim.hunt='+str(hunt).lower(),'-Dmurim.journey='+journey],['nogui'])
        wait_for(['Server'],'Done (',260)
    elif tour:clients=['Swordsman']
    for name in clients:
        (root/name).mkdir()
        (root/name/'options.txt').write_text('''version:3955
enableVsync:false
graphicsMode:0
mipmapLevels:0
biomeBlendRadius:0
renderDistance:6
simulationDistance:5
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
'''.replace('Distance:6','Distance:4' if dedicated and tour else 'Distance:6' if tour or wonders or dedicated and dojo else 'Distance:4' if regions else 'Distance:2').replace('guiScale:1','guiScale:2' if regions else 'guiScale:1'))
        if not tour:
            with (root/name/'options.txt').open('a') as f:f.write('lang:ko_kr\n')
        extra=['--quickPlayMultiplayer','127.0.0.1:25586'] if dedicated or name=='Witness' else []
        if dedicated:remote.client(root/name,root)
        start(name,'Client',['-Dmurim.remote='+str(dedicated).lower(),'-Dmurim.dojo='+str(dojo).lower(),'-Dmurim.hunt='+str(hunt).lower(),'-Dmurim.journey='+journey,'-Dmurim.martial='+str(martial).lower(),'-Dmurim.wonders='+str(wonders).lower(),'-Dmurim.regions='+str(regions).lower(),'-Dmurim.alchemy='+str(alchemy).lower(),'-Dmurim.focus='+os.getenv('MURIM_FOCUS','false'),'-Dmurim.gallery='+str(gallery).lower(),'-Dmurim.duel='+os.getenv('MURIM_DUEL','false'),'-Dmurim.tour='+str(tour).lower(),'-Dmurim.camera='+str(name=='Witness').lower()],
              ['--username',name,'--width','864' if regions else '640','--height','486' if regions else '360',*extra])
        if dedicated and name=='Swordsman':wait_for([name],'FILM_READY',200)
        if name=='Swordsman' and not tour and not dedicated:wait_for([name],'LOOPBACK_READY',180)
    wait_for(clients,'FILM_READY',180)
    wait_for(clients,'FILM_DONE',450 if dedicated else 790)
    host=(root/(host_name+'.log')).read_text(errors='replace')
    if dedicated:
        assert 'DEDICATED 2 seed 20790401' in host
        for name in clients:
            log=(root/(name+'.log')).read_text(errors='replace')
            assert 'CLIENT_RENDERER sodium ' in log and 'CLIENT_RENDERER iris ' in log
            assert 'Using shaderpack: MurimTest' in log, name
    if gallery:
        from verify_gallery import check
        check(host)
    if 'SITE_FAILED' in host:raise RuntimeError('Natural generation or NPC validation failed')
    if journey:
        if dedicated:assert 'WILD ' in host
        assert host.count('JOURNEY ')==5
    elif dojo:
        checks=[l for l in host.splitlines() if 'DOJO_CHECK ' in l]
        assert len(checks)==(20 if dedicated else 14) and all(l.endswith("true") for l in checks),checks
        if dedicated:
            assert 'BENCH_ACCESS_OK' in host and 'BENCH_OK' in host and host.count('BENCH_CLEAN 완료')==3 and host.count('BENCH_CLEAN 수동 정리')==1
            assert all('잔여 0' in l for l in host.splitlines() if 'BENCH_CLEAN ' in l)
            for name in clients:
                lines=[l for l in (root/(name+'.log')).read_text(errors='replace').splitlines() if "BENCH_CLIENT " in l]
                assert len(lines)==4 and all('모션 0' not in l and '최대 0' not in l for l in lines[:3]),lines
            assert host.count("BURST ")==4 and "TRAVEL_CANCEL_OK" in host
            assert host.count("aggro=true mask=31 hp=")==2
            for line in host.splitlines():
                if "CHAMPION " in line:assert 0<float(line.split("actor=")[-1])<20,line
            effects="SLASH_HEAVEN SLASH_CRESCENT SLASH_TWIN SLASH_GAUNTLET SLASH_STORM THROW_DAGGER TALISMAN_FLIGHT THROW_SHURIKEN SLASH_FAN SLASH_WHIP".split()
            for name in clients:
                log=(root/(name+'.log')).read_text(errors='replace')
                for n,fx in [*enumerate(effects,800),(815,'SLASH_HEAVY'),(816,'SLASH_BAMBOO'),(817,'SLASH_SUNSET'),(818,'SLASH_PLUM'),(819,'BOUND_TALISMAN_BIND')]:
                    assert f'DRAW_FX {n} {fx}' in log,(name,n,fx)
                if name=='Witness':
                    for n in [*range(800,810),815,816,817,818]:
                        assert f'BODY_DRAW {n} ' in log,n
                        assert f'JOINT_DRAW {n} true ' in log,n
                        assert f'JOINT_DRAW {n} false ' in log,n
            print('DUAL_RENDER_OK',len(effects)+5)
    elif hunt:
        assert 'HUNT_OK' in host
        for name in clients:
            log=(root/(name+'.log')).read_text(errors='replace')
            assert log.count('HUNT_CLICK ')==2
            assert 'DRAW_FX 702 SKILL_FOG' in log and 'DRAW_FX 702 TRAIL_VENOM' in log
    elif martial or wonders:
        import re
        if martial:
            assert len(re.findall('MARTIAL_HIT ',host))==13
        else:
            assert len(re.findall('NATURAL_WONDER ',host))==(3 if dedicated else 8)
            if dedicated:assert host.count('NATURAL_BOSS ')==2
        for name in ['Swordsman','Witness']:
            log=(root/(name+'.log')).read_text(errors='replace')
            rows={int(i):(k,int(frames),int(cues),int(kind),int(samples)) for i,k,frames,cues,kind,samples in
                re.findall(r'RESULT (\d+) (\w+) (\d+) (\d+) (\d+) (\d+)',log)}
            for i in (range(500,512) if martial else [601,602,607] if dedicated else range(600,608)):
                key,frames,cues,kind,samples=rows[i]
                assert frames>5,(name,i,frames)
                if martial:
                    assert cues and samples and kind==[33,31,32,6,16,18,25,36,37,38,40,4][i-500],(name,i,rows[i])
                    print('LIVE_POSE',name,key,samples)
            if martial and name=='Witness':
                assert all('CUE 512 '+str(k)+' ' in log for k in [33,34,35])
                assert rows[512][-1]>0
                for i,fx in enumerate('SLASH_HEAVY TALISMAN_FORMATION TALISMAN_STRIKE SKILL_FLASH SLASH_RIVER SKILL_SONIC SKILL_BARRAGE SLASH_CRESCENT SLASH_SILK SLASH_TWIN THROW_SOUL THROW_SHADOW'.split()):
                    assert 'DRAW_FX '+str(500+i)+' '+fx in log,(name,i,fx)
                assert 'DRAW_FX 501 TALISMAN_FLIGHT' in log and 'DRAW_FX 502 TALISMAN_ATTACH' in log
    elif regions:
        from verify_regions import check
        check(root)
    elif alchemy:
        from verify_alchemy import check
        check(root)
    elif not gallery:
        from verify_field import check
        check(root)
finally:
    if dedicated and 'Server' in processes:
        processes['Server'].terminate()
        try: processes['Server'].wait(timeout=35)
        except subprocess.TimeoutExpired: processes['Server'].kill()
    for proc in processes.values():
        if proc.poll() is None:proc.terminate()
    for log in root.glob('*.log'):
        content=log.read_text(errors='replace')
        for line in content.splitlines():
            if any(s in line for s in ['HEARD ', 'BENCH_', 'TPS 최저 ', '힙 증감 ', '모드 통신 ', '정리 2초 후 ', 'JOINT_DRAW ','BODY_DRAW ','BURST ','TRAVEL_CANCEL_OK','CLIENT_RENDERER','Using shaderpack','DEDICATED ','DRAW_FX 8','DOJO_CHECK ','CHAMPION ','HUNT_','WILD ','GROUND ','MENU ','JOURNEY ','NATURAL_WONDER ','NATURAL_BOSS ','MARTIAL_HIT ','ROUTE ','WILD_HERBS ','ODDS ','ELDER_UI ','LIVE_','BLOOD_END ','NATURAL ','START ','READY ','RESULT ','ARENA ','FIELD_DONE','TRADERS ','SITE_FAILED ']):print(line[:230])
        print(log.name,content[-3000:])
    for name in ['Witness','Swordsman']:encode(name)
