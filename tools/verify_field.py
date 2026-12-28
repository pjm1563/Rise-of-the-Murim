from pathlib import Path
import re,sys

def check(root):
    def read(name):return (root/(name+'.log')).read_text(encoding='utf8',errors='replace')
    def probes(log):
        results={}
        for row in re.findall(r'RESULT (\d+ \w+ [\d ]+)',log):
            n,key,*values=row.split()
            if int(n)<49:results[int(n)]=(key,*map(int,values))
        return results
    actor=read('Swordsman')
    assert 'FILM_DONE' in actor and 'SITE_FAILED' not in actor
    if (root/'Witness.log').is_file():
        witness=read('Witness')
        a,b=probes(actor),probes(witness)
        assert a.keys()==b.keys()==set(range(49)),(len(a),len(b))
        for i in range(49):
            name,frames,received,kind,samples,swings,ms=b[i]
            assert a[i][0]==name and a[i][3]==kind,(i,a[i],b[i])
            assert min(frames,received,kind,samples)>0,(i,b[i])
            if i<33:assert swings>0,(i,b[i])
        print('REMOTE_OK 33 weapons / 16 skills')
        for label,log in [('actor',actor),('witness',witness)]:
            effects={int(n) for n,kind in re.findall(r'DRAW_FX (\d+) (\w+)',log) if int(n)<49 and kind not in ('SLASH_SPARK','SLASH_CRITICAL')}
            assert effects==set(range(49)),(label,set(range(49))-effects)
            print('DRAW_OK',label,len(effects))
    if 'NATURAL ' in actor or not (root/'Witness.log').is_file():
        sites=re.findall(r'NATURAL (\w+) (-?\d+) (-?\d+, -?\d+, -?\d+)',actor)
        assert len(set(site for site,_,_ in sites))==9,sites
        assert 'boons=7' in actor
        assert len(re.findall(r'TRADERS [4-8] 2\b',actor))==5
        print('WORLD_OK',sites)
if __name__=='__main__':check(Path(sys.argv[1]))
