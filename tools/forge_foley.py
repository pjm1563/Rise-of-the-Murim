from pathlib import Path
import json, os, subprocess
from fractions import Fraction
from functools import lru_cache
import numpy as np
from scipy.io import wavfile
from scipy.signal import butter, sosfilt, resample_poly

root = Path(__file__).resolve().parents[1]
work = root / "out/foley"
sounds = root / "src/main/resources/assets/wuxia_rpg/sounds"
rate = 22050

@lru_cache(None)
def bank(name):
    hz, stereo = wavfile.read(work/(name+".wav"))
    assert hz == 48000 and stereo.dtype == np.int16
    return stereo.astype(float).mean(axis=1)/32768

def layer(token, gain=1, pitch=1, delay=0):
    name, n = token[:-1], int(token[-1])
    x = bank(name)[n*96000:(n+1)*96000]
    x = sosfilt(butter(2, 54, "highpass", fs=48000, output="sos"), x)
    peak = abs(x).max()
    assert peak>.015, token
    active = np.flatnonzero(abs(x)>peak*.015)
    x = x[max(0,active[0]-260):active[-1]+3000]
    ratio = Fraction(rate/(48000*pitch)).limit_denominator(400)
    x = resample_poly(x,ratio.numerator,ratio.denominator)
    return np.pad(x*(gain/abs(x).max()),(int(rate*delay),0))

recipes={
    "jade":(.89,[("rites6",.68,1.6),("iron3",.45,2.6)]),
    "steel":(.38,[("blade0",1,1.1),("iron0",.29,1.32,.055)]),
    "steel_alt":(.38,[("blade3",.9,.9),("iron1",.28,1.14,.05)]),
    "saber":(.50,[("blade2",1,1.03),("blade0",.51,.72,.028),("iron1",.21,.84,.085)]),
    "twin":(.46,[("blade3",1,1.14),("blade5",.9,1.29,.115),("iron0",.27,1.6,.148)]),
    "heavy":(.72,[("blade4",1,.77),("iron1",.34,.59,.1),("blade0",.29,.58,.09)]),
    "fist":(.29,[("blade2",.92,1.6),("blade6",.19,1.19,.08)]),
    "spear":(.48,[("blade1",.75,1.42),("blade3",.6,1.42,.027),("blade6",.44,.81,.123)]),
    "dart":(.29,[("blade5",.76,1.4),("iron0",.33,1.92,.014)]),
    "dart_alt":(.31,[("blade3",.67,1.55),("iron1",.35,1.62,.022)]),
    "fan":(.58,[("blade7",.83,1.5),("blade0",.79,.83,.09),("blade2",.43,1.1,.104)]),
    "whip":(.69,[("iron2",.55,1.7),("blade6",1,.95,.12),("blade3",.58,1.08,.122)]),
    "guard":(.47,[("force0",.62,1.47),("iron1",.91,.71)]),
    "parry":(.78,[("iron0",.86,.95),("iron1",.53,1.17,.012),("iron3",.33,1.57,.023)]),
    "crush":(.82,[("force0",1,.84),("crystal0",.55,.61,.039),("volt0",.37,1.29,.062)]),
    "critical":(.48,[("force0",.81,1.27),("blade6",.8,.81),("iron0",.42,1.34,.016)]),
    "paper":(.34,[("rites0",1),("blade5",.34,.8,.045)]),
    "seal":(.28,[("blade6",.45,1.42),("rites0",.62,.9),("iron3",.18,2.95)]),
    "chain":(.82,[("rites1",.79,1.32),("iron2",1,.89,.145),("iron1",.27,.75,.32)]),
    "fire":(.94,[("flame0",.85,.91),("rites3",.53,1,.034),("crystal0",.17,1.5,.08)]),
    "frost":(1.08,[("crystal0",1,.93),("iron0",.37,1.47,.039),("rites6",.46,1.6,.032)]),
    "thunder":(1.07,[("crystal0",.76,1.36),("volt0",.98,1,.056),("force2",.29,1.21,.106)]),
    "venom":(.77,[("rites5",.8,.72),("force4",.59,1.1,.058),("blade0",.36,.53,.048)]),
    "bell":(1.35,[("iron3",.91,.59),("iron3",.39,.9,.012),("blade1",.22,.66)]),
    "plum":(.78,[("blade0",.88,.94),("rites6",.57,1.88,.049),("iron0",.24,1.68,.039)]),
    "heal":(1.27,[("flame0",.23,.76),("rites6",.61,1.34,.08),("iron3",.33,1.75,.1)]),
    "blood":(.84,[("force4",.62,.78),("blade4",.49,.73),("force0",.71,.9,.044)]),
    "blast":(1.15,[("force2",.95,1.09),("blade6",.68,.9),("rites3",.4,1.1,.041)])
}
def render(key,seconds,layers):
    y = np.zeros(round(rate*seconds))
    for args in layers:
        x = layer(*args)[:len(y)]
        y[:len(x)] += x
    if key in ("jade","parry","bell","heal","frost","thunder","chain"):
        for dt, amp in [(.059,.15),(.129,.103),(.187,.074)]:
            i = round(dt*rate)
            y[i:] += amp*y[:-i].copy()
    y *= np.minimum(1,np.arange(len(y))/29)*np.minimum(1,np.arange(len(y))[::-1]/(rate*.082))
    y = np.tanh(y*1.37)
    window = rate//16
    rms = np.sqrt(np.mean(y[:len(y)//window*window].reshape(-1,window)**2,axis=1)).max()
    y *= min(.745/abs(y).max(),.177/max(.0001,rms))
    pcm = (y*32767).round().astype("<i2")
    wavfile.write(work/(key+"-mix.wav"),rate,pcm)
    subprocess.run([os.environ.get("FFMPEG","ffmpeg"),"-loglevel","error","-y","-i",str(work/(key+"-mix.wav")),
        "-c:a","libvorbis","-q:a","5","-map_metadata","-1",str(sounds/(key+".ogg"))],check=True)
    return pcm

if __name__=="__main__":
    for key,(seconds,layers) in recipes.items():
        render(key,seconds,layers)
    print("Built",len(recipes),"mono effects")
