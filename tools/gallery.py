"""Build a self-contained searchable catalogue from the five client check screenshots."""
from pathlib import Path
import base64,json,struct,sys
from export_models import ROOT,OUT,ART,models

def inline(b):return 'data:image/png;base64,'+base64.b64encode(b).decode('ascii')
def gallery(folder,projects=None):
    pages=[]
    for i in range(1,5):
        b=(folder/f'catalog-{i}.png').read_bytes()
        pages.append([inline(b),*struct.unpack('>II',b[16:24])])
    rows=[];counts=[0]*5
    for k,kind,label,n,tex,m in models():
        g=4 if k in ("poison_skill_slab","tang_medal") else 1 if kind in ('부적술','검','도','창과 봉','암기','권갑') else 2 if kind=='방어구' else 4 if kind in ('재료와 화폐','영약') else 3
        code=(ART/'models/item'/(k+'.json')).read_text('utf8')
        assert json.loads(code)==m
        rows.append(dict(group=g,index=counts[g],key=k,kind=kind,label=label,count=n,texture=inline((ART/tex).read_bytes()),code=code))
        if projects is not None:rows[-1]['native']=projects[k]
        counts[g]+=1
    assert counts==[0,55,23,55,43]
    rows.sort(key=lambda i:i['group'])
    data=json.dumps(dict(images=pages,items=rows),ensure_ascii=False,separators=(',',':')).replace('</','<\\/')
    html=Path(__file__).with_name('catalog.html').read_text('utf8').replace('__DATA__',data)
    target=OUT.parent/'Wuxia-Catalog.html'
    target.write_text(html,encoding='utf8')
    print(target.name,target.stat().st_size)
if __name__=='__main__':gallery(Path(sys.argv[1]) if len(sys.argv)>1 else ROOT/'run')
