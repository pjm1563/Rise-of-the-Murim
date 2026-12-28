from pathlib import Path
import re,sys

def check(root):
    a,b=[(root/(player+'.log')).read_text('utf8',errors='replace') for player in ('Swordsman','Witness')]
    rows=re.findall(r'LIVE_COOK (\d+) (\w+) (\d+)',a)
    assert len(rows)==10,rows
    for i,key,t in rows:
        assert int(t)==1200+int(i)%5*300,(i,t)
    print('OVENS_OK',rows)
    for log in (a,b):
        assert 'FILM_DONE' in log
        for i in range(300,303):
            samples=[(int(m)*60+int(s),int(t)) for m,s,t in re.findall(rf'LIVE_TIP {i} 정련 남음 (\d+):(\d+) \((\d+)틱\)',log)]
            assert samples and all((t+19)//20==sec for sec,t in samples),(i,samples[:3])
            valid=[t for _,t in samples if 0<t<=(1200,2400,90)[i-300]]
            assert len(set(valid))>2 and valid[0]>valid[-1],(i,valid)
            print('TOOLTIP_OK',i,valid[0],valid[-1])
        for i,kind in enumerate(['RECOVERY','FIRE','ICE','BLOOD','BREAKTHROUGH'],310):
            assert f'DRAW_FX {i} ELIXIR_{kind}' in log,(i,kind)
            assert f'CUE {i} 9 ' in log,('drink',i)
            if log==b:
                sample=re.search(rf'RESULT {i} \w+ (\d+) (\d+) (\d+) (\d+)',log)
                assert sample and min(map(int,sample.groups()))>0,('remote',i)
        for i,kind in [(311,'SKILL_EMBER'),(312,'SKILL_SNOW'),(313,'THROW_DAGGER')]:
            assert f'DRAW_FX {i} {kind}' in log,(i,kind)
    assert re.findall(r'CUE (\d+ \d+) ',a)==re.findall(r'CUE (\d+ \d+) ',b)
    pills={int(i):list(map(float,v.split())) for i,v in re.findall(r'LIVE_PILL (\d+) true true ([\d. ]+)',a)}
    print('PILL_STATS',pills)
    assert len(pills)==5 and pills[0][0]==16 and pills[0][1]>=40 and pills[0][2]==70
    assert pills[2][3]==4 and abs(pills[3][5]-1.35)<.001 and pills[4][4]==22
    assert re.search(r'BLOOD_END false 8\.0 2\.0',a)
    for spell,choices in [(311,[13,20.8]),(312,[11.7,18.72]),(313,[12.15,20.0475])]:
        hits=re.findall(rf'ACTION {spell} \d+ .*?피해 ([\d.]+)',a)
        assert hits and min(abs(float(hits[-1])-n) for n in choices)<.06,(spell,hits)
        print('ART_OK',spell,hits)
    print('ALCHEMY_OK')
if __name__=='__main__':check(Path(sys.argv[1]))
