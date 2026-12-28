from pathlib import Path
import re, math, json

def near(n,rate,hits):
    sigma=math.sqrt(n*rate*(1-rate))
    if abs(hits-n*rate)>6*sigma+2:raise ValueError((hits,n*rate))
def check(folder):
    logs=[(folder/(name+'.log')).read_text(encoding='utf8',errors='replace') for name in ('Swordsman','Witness')]
    for s in logs:
        assert 'FILM_DONE' in s
        assert sorted(re.findall(r'ELDER_UI (41[0-3]) [^\n]+ 7 true',s))==['410','411','412','413']
    host=logs[0]
    for region,biome in zip(('HUASHAN','DEMON','NORTH','CENTRAL'),('volcanic_peaks','demonic_wastes','north_sea_ice','central_plains')):
        assert re.search(r'NATURAL '+region+r' [^\n]+ wuxia_rpg:'+biome+r' chests=2 plants=[1-9]',host)
        for player,sums in [('Swordsman','1 9 2'),('Witness','1 12 1')]:
            assert re.search('LIVE_TRADE '+region+' '+player+r' \w+ '+sums,host)
        m=re.search(r'ODDS '+region+r' (\d+) (\d+) (\d+) (\d+) (\[.+?\]) (\[.+?\])',host)
        assert m,region
        n=int(m[1]);grades=json.loads(m[5]);books=json.loads(m[6])
        assert n==500000 and sum(grades)==sum(books)
        for j,prob in enumerate([.45,.15,.08]):near(n,prob,int(m[j+2]))
        for j in range(5):near(n,.02/10**j,grades[j])
        for seen in books:near(sum(grades),.25,seen)
        print(m[0])
if __name__=='__main__':
    import sys
    check(Path(sys.argv[1]))
