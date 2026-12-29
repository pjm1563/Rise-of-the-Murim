from pathlib import Path
from statistics import median
import re

root=Path('out/field')
root.mkdir(exist_ok=True)
rows=['mode\tstop\tticks\trequest_ms\tarrival_ms\tsettled_ms\tp95_ms\tmax_ms\tover50']
worst=[]
for mode in ['sync','async']:
    log=Path('out/field'+mode+'/Swordsman.log').read_text(errors='replace')
    stops=re.findall(r'JOURNEY '+mode+r' ([0-9. ]+)',log)
    assert len(stops)==5
    values=[list(map(float,x.split())) for x in stops]
    assert [v[0] for v in values]==list(range(5))
    rows.extend(mode+'\t'+'\t'.join(x.split()) for x in stops)
    worst.append(median(v[6] for v in values))
    print(mode,'median peak, request, arrival, p95 (ms)',*(median(v[i] for v in values) for i in (6,2,3,5)))
(root/'journey.tsv').write_text('\n'.join(rows)+'\n')
print('peak ratio',worst[1]/worst[0])
assert worst[1]<worst[0]*.5
