from pathlib import Path
import re,sys

def check(root):
    def read(name):return (root/(name+'.log')).read_text(encoding='utf8',errors='replace')
    def probes(log):
        results={}
        for row in re.findall(r'RESULT (\d+ \w+ [\d ]+)',log):
            n,key,*values=row.split()
            if int(n)<71:results[int(n)]=(key,*map(int,values))
        return results
    actor=read('Swordsman')
    assert 'FILM_DONE' in actor and 'SITE_FAILED' not in actor
    if (root/'Witness.log').is_file():
        witness=read('Witness')
        a,b=probes(actor),probes(witness)
        scenes=range(0 if 0 in a else 49,71)
        assert a.keys()==b.keys()==set(scenes),(len(a),len(b))
        for i in scenes:
            name,frames,received,kind,samples,swings,ms=b[i]
            assert a[i][0]==name and a[i][3]==kind,(i,a[i],b[i])
            assert min(frames,received,kind,samples)>0,(i,b[i])
            if i<33 or 49<=i<57:assert swings>0,(i,b[i])
            if i>=63:assert kind==32,(i,b[i])
        print('REMOTE_OK',len(scenes),'scenes')
        assert 'ALLY_CHECK 13.0 4.0' in actor
        for i in range(63,71):
            mode='BLOCK' if i in (68,69) else 'ENTITY'
            assert f'RIGHT_CLICK {i} {mode}' in actor,(i,mode)
        techniques=Path(__file__).resolve().parents[1]/'src/main/java/kr/wuxia/Technique.java'
        palette=dict(re.findall(r'^    (\w+)\("[^"]+",[\d.,]+,([A-Z_]+),Effect\.',techniques.read_text(encoding='utf8'),re.M))
        arts='SNOW EMBER ROAR RAIN SPRING IRON BLOSSOMS SCYTHE CHIME BARRAGE GLACIER TORNADO DRAGON FOG ARRAY PALM'.split()
        expected={(i,palette[a[i][0]] if i<33 or 49<=i<57 or i>=63 else 'THROW_SHURIKEN' if i==57 else 'SKILL_SNOW' if i>=58 else 'SKILL_'+arts[i-33]) for i in scenes}
        bounds=set(map(int,re.findall(r'BOUNDS (\d+)',actor)))
        assert {49,53,58}<=bounds,bounds
        hp={int(i):list(map(float,(melee,skill,life,shield))) for i,melee,skill,life,shield in
            re.findall(r'HP_CHECK (\d+) ([\d.]+) ([\d.]+) ([\d.]+) ([\d.]+)',actor)}
        assert hp.keys()==set(range(49,71)),hp
        for i,(melee,skill,life,shield) in hp.items():
            if i<57:assert melee>0,(i,melee)
            if i in (56,68,70):assert life==14 and shield>=4 and skill==0,(i,hp[i])
            else:assert skill>0,(i,hp[i])
            reports=[(float(d),float(h)) for t,d,h in re.findall(rf'ACTION {i} (\d+) .*? (?:회복|피해) ([\d.]+) .*?HP ([\d.]+)',actor)
                     if int(t)>38 or i>=57]
            assert reports,(i,'actionbar')
            if i in (54,55,66,67):assert len(reports)==(4 if i in (54,66) else 3) and min(d for d,h in reports)>0,(i,reports)
            if i==70:assert reports==[(8,14),(8,13)],reports
            elif i in (56,68):assert reports[-1]==(8,14),reports
            elif i not in (49,50,51,57,63):
                assert abs(sum(d for d,h in reports)-skill)<.23,(i,skill,reports)
                assert abs(reports[-1][1]-(300-melee-skill))<.06,(i,reports)
        print('LIVE_DAMAGE_OK',hp)
        expected.update((i,kind) for i in range(51,57) for kind in ['TALISMAN_FLIGHT','TALISMAN_ATTACH'])
        expected.update({(49,'TRAIL_DAGGER'),(50,'TRAIL_SHURIKEN'),(57,'THROW_FRAGMENT')})
        expected.update((i,'TALISMAN_ATTACH') for i in range(63,71))
        cues=[]
        for label,log in [('actor',actor),('witness',witness)]:
            draws={(int(i),key) for i,key in re.findall(r'DRAW_FX (\d+) (\w+)',log)}
            assert not any(i>=63 and kind=='TALISMAN_FLIGHT' for i,kind in draws),label
            assert not expected-draws,(label,expected-draws)
            cues.append(re.findall(r'CUE (\d+) (\d+) \d+',log))
            print('DRAW_OK',label,len(expected))
        assert cues[0]==cues[1],'different cue sequences'
    if 'NATURAL ' in actor or not (root/'Witness.log').is_file():
        sites=re.findall(r'NATURAL (\w+) (-?\d+) (-?\d+, -?\d+, -?\d+)',actor)
        assert len(set(site for site,_,_ in sites))==9,sites
        assert 'boons=7' in actor
        assert len(re.findall(r'TRADERS [4-8] 2\b',actor))==5
        print('WORLD_OK',sites)
if __name__=='__main__':check(Path(sys.argv[1]))
