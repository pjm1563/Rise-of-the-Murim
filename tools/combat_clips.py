from pathlib import Path
import json

root=Path(__file__).resolve().parents[1]/'src/main/resources/assets/wuxia_rpg/player_animation'
root.mkdir(exist_ok=True)
def bone(p=0,y=0,r=0):return dict(pitch=round(p,2),yaw=round(y,2),roll=round(r,2))
def frame(t,right,left,turn,lean,step,head=0,ease='outCubic'):
    return dict(tick=t,easing=ease,body=bone(lean,turn,step*.09),head=bone(head-lean,-turn,-step*.09),
                rightArm=bone(*right),leftArm=bone(*left),rightLeg=bone(step,turn*.07,4+abs(step)*.16),
                leftLeg=bone(-step,-turn*.07,-4-abs(step)*.16),rightItem=bone(),leftItem=bone())
def save(name,moves):
    end=moves[-1]['tick']
    assert sorted(set(x['tick'] for x in moves))==[x['tick'] for x in moves]
    data={'name':name,'version':3,'emote':{'beginTick':0,'endTick':end,'stopTick':end+1,'degrees':True,'easeBeforeKeyframe':False,'moves':moves}}
    (root/(name+'.json')).write_text(json.dumps(data,separators=(',',':'))+'\n',encoding='utf8',newline='\n')
poses={
 'sword':((-29,-9,13),(-18,12,-11),(-38,-53,73),(-91,8,12),(-124,41,-32),44),
 'saber':((-21,-15,19),(-30,14,-11),(-63,-63,69),(-82,4,21),(-111,56,-36),51),
 'dual':((-38,-16,18),(-38,16,-18),(-51,-49,50),(-98,13,17),(-123,25,-38),36),
 'fist':((-70,5,14),(-62,-5,-14),(-56,-26,26),(-93,3,2),(-96,11,-7),35),
 'spear':((-34,1,9),(-45,-15,-7),(-19,-18,19),(-61,5,3),(-66,7,3),25),
 'dagger':((-49,-8,25),(-33,-11,-21),(-69,-44,42),(-102,16,6),(-117,39,-18),39),
 'talisman':((-65,0,6),(-49,-9,-24),(-92,-50,21),(-85,0,6),(-78,28,-16),23),
 'star':((-57,-18,20),(-29,-17,-11),(-151,-28,34),(-97,5,12),(-62,28,-18),38),
 'fan':((-46,-15,14),(-36,8,-12),(-111,-48,31),(-92,14,7),(-87,63,-5),39),
 'whip':((-25,-13,23),(-37,8,-13),(-158,-24,65),(-86,8,8),(-41,21,-21),52)}
def mirror(a):return (a[0],-a[1],-a[2])
for key,(a,b,wind,hit,end,twist) in poses.items():
    for step,name in enumerate(['first','second','third']):
        sign=-1 if step==1 else 1
        w,h,e=wind,hit,end
        if step==1:w,h,e=mirror(end),(-87,-9,13),wind
        if step==2:w,h,e=(-161,-13,22),(-95,6,9),(-39,13,-8)
        if key=='spear':w,h,e=(wind[0]+step*7,-19,15),(-57-step*5,5,4),end
        if key=='fist' and step==1:w,h,e=wind,hit,end
        if key=='fist' and step==2:w,h,e=(-23,-12,15),(-85,3,2),(-142,8,-9)
        if key=='talisman':w,h,e=(-73,-45+step*12,17),(-84,2,5),(-71,24-step*11,-8)
        if key in ('whip','fan','star') and step==1:w,h,e=mirror(wind),mirror(hit),mirror(end)
        if key in ('sword','saber','dual','fan','whip','dagger'):
            twist2=min(60,twist+8)
            if step==1:w,h,e=(-98,50,-37),(-93,0,16),(-74,-57,61)
            if step==2:w,h,e=(-168,-20,20),(-92,6,4),(-28,17,-11)
            if key in ('sword','dual') and step==0:w,h,e=(-25,-60,68),(-93,12,5),(-144,48,-37)
        else:twist2=twist
        def arms(x,left):
            if key in ('dual','fist') and step==1:return mirror(left),mirror(x)
            return x,left
        support=(-77,-34,-8) if key in ('spear','talisman') else (-52,-8,-21)
        delay=mirror(w) if key=='dual' else support
        moves=[frame(0,a,b,0,2,0),
               frame(3,*arms(w,b),sign*twist2,-9,-17*sign,ease='linear'),
               frame(4,*arms(h,delay),-sign*twist2*.3,12+step*4,21*sign,ease='inQuad'),
               frame(5,*arms(e,mirror(h) if key=='dual' else support),-sign*twist2,17,25*sign),
               frame(7,*arms(e,mirror(e) if key=='dual' else b),-sign*twist2*.76,10,17*sign,ease='inOutQuad'),
               frame(11,a,b,0,2,0)]
        save(key+'_'+name,moves)
for meal,duration in [('pill',21),('drink',32),('food',28)]:
    moves=[]
    for t in [0,5,9,12,15,18,duration] if meal=='pill' else [0,6,10,13,16,19,22,25,duration]:
        f=min(1,t/7,(duration-t)/4)
        tilt=(22 if meal=='pill' else 31 if meal=='drink' else -8)*f if t>=9 else -4*f
        chew=10 if meal=='food' and t in (10,16,22) else 0
        moves.append(frame(t,((-131-chew-(18 if meal=='drink' and t>=10 else 0))*f,22*f,-14*f),
            (-54*f,-18*f,-12*f),-12*f,-2*f,4*f,-tilt))
    save('consume_'+meal,moves)
save('evasion',[frame(t,(-90*f,15,18),(-85*f,-15,-18),f*15,a,30*f,-10*f) for t,a,f in [(0,0,0),(2,46,.6),(4,145,1),(6,240,1),(8,331,.6),(11,360,0)]])
