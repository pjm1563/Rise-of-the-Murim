import re
from pathlib import Path

def check(log):
    source=Path(__file__).resolve().parents[1]/'src/main/java/kr/wuxia/effect/MurimEffectType.java'
    declared=re.findall(r'^\s*([A-Z][A-Z0-9_]+)\s*\(\s*\w+\s*,\s*0x',source.read_text('utf8'),re.M)
    expected={(i+200,k) for i,k in enumerate(declared)}
    results={(int(i),name) for i,name in re.findall(r'RESULT (\d+) (\w+)',log)}
    drawn={(int(i),name) for i,name in re.findall(r'DRAW_FX (\d+) (\w+)',log)}
    if not expected or results!=expected or not expected.issubset(drawn):
        raise RuntimeError(f'Unrecorded {expected-results}, unknown {results-expected}, undrawn {expected-drawn}')
    print('GALLERY_OK',len(expected))
    return declared

if __name__=='__main__':
    import sys
    check(Path(sys.argv[1]).read_text('utf8',errors='replace'))
