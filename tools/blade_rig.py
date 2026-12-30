from pathlib import Path
import json, math, copy
root=Path(__file__).resolve().parents[1]
art=root/'src/main/resources/assets/wuxia_rpg'
studio=root/'studio/swordsmanship'
studio.mkdir(exist_ok=True,parents=True)
def save(path,value,pretty=False):
    path.write_text(json.dumps(value,ensure_ascii=False,indent=2 if pretty else None,separators=(',',':'))+'\n',encoding='utf8',newline='\n')
rig=[]
def part(name,pivot,parent=None,boxes=()):
    bone=dict(name=name,pivot=pivot)
    if parent:bone['parent']=parent
    if boxes:bone['cubes']=[dict(origin=b[:3],size=b[3:],uv=[0,0]) for b in boxes]
    rig.append(bone)
part('waist',[0,12,0],boxes=[[-4,12,-2,8,6,4]])
part('body',[0,18,0],'waist',[[-4,18,-2,8,6,4]])
part('head',[0,24,0],'body',[[-4,24,-4,8,8,8]])
for side,s in [('right',-1),('left',1)]:
    x=6*s-2
    part(side+'_arm_upper',[5*s,22,0],'body',[[x,18,-2,4,6,4]])
    part(side+'_arm_lower',[5*s,18,0],side+'_arm_upper',[[x,12,-2,4,6,4]])
    part(side+'_item',[6*s,12,0],side+'_arm_lower')
    part(side+'_leg_upper',[2*s,12,0],'waist',[[2*s-2,6,-2,4,6,4]])
    part(side+'_leg_lower',[2*s,6,0],side+'_leg_upper',[[2*s-2,0,-2,4,6,4]])
def wrist_mesh(parts):
    result=[]
    for original in copy.deepcopy(parts):
        name=original["name"]
        if name.endswith("_arm_lower"):
            original["cubes"][0]["origin"][1]=14
            original["cubes"][0]["size"][1]=4
        if name.endswith("_item"):
            side=name.split("_")[0]
            x=original["pivot"][0]
            wrist=side+"_wrist"
            result.append(dict(name=wrist,parent=original["parent"],pivot=[x,14,0],
                               cubes=[dict(origin=[x-2,12,-2],size=[4,2,4],uv=[0,0])]))
            original["parent"]=wrist
        result.append(original)
    return result
def matrix(angles):
    x,y,z=map(math.radians,angles)
    a,b,c=map(math.cos,(x,y,z))
    d,e,f=map(math.sin,(x,y,z))
    return ((c*b,c*e*d-f*a,c*e*a+f*d),(f*b,f*e*d+c*a,f*e*a-c*d),(-e,b*d,b*a))
def relative(wrist,full):
    w=matrix(wrist)
    t=matrix(full)
    r=[[sum(w[k][i]*t[k][j] for k in range(3)) for j in range(3)] for i in range(3)]
    angles=math.atan2(r[2][1],r[2][2]),math.asin(max(-1,min(1,-r[2][0]))),math.atan2(r[1][0],r[0][0])
    residual=[round(math.degrees(q),4) for q in angles]
    child=matrix(residual)
    assert max(abs(sum(w[i][k]*child[k][j] for k in range(3))-t[i][j]) for i in range(3) for j in range(3))<.00001
    return residual
def wrist_keys(animation):
    for clip in animation.values():
        for side in ("right","left"):
            keys=clip["bones"][side+"_item"]["rotation"]
            wrist={}
            for time,key in keys.items():
                x,y,z=key["post"]
                bend=[round(max(-math.degrees(.46),min(math.degrees(.46),x*.36)),4),round(y*.55,4),round(z*.66,4)]
                wrist[time]=dict(post=bend,lerp_mode="catmullrom")
                key["post"]=relative(bend,key["post"])
            clip["bones"][side+"_wrist"]=dict(rotation=wrist)
def sword(side,s,length,width):
    x=s*6
    part(side+'_blade',[x,12,0],side+'_item',[[x-.6,9,-.6,1.2,6,1.2],[x-3,14,-.8,6,1,1.6],[x-width/2,15,-.35,width,length,.7],[x-.55,15+length,-.25,1.1,2,.5]])
    rig[-1]['rotation']=[-48,0,0]
for name,l,w in [('sword',16,1.9),('greatsword',22,3.8),('dual',11,1.7)]:
    rig=rig[:13]
    sword('right',-1,l,w)
    if name=='dual':sword('left',1,l,w)
    desc=dict(identifier='geometry.murim.'+name,texture_width=64,texture_height=64,visible_bounds_width=6,visible_bounds_height=5,visible_bounds_offset=[0,1,0])
    save(studio/(name+'.geo.json'),{'format_version':'1.12.0','minecraft:geometry':[dict(description=desc,bones=wrist_mesh(rig))]},True)
rig=rig[:13]
anim={};clips={}
zero=(0,0,0)
def pose(a,b,c,d,e,f,g,h,i,j,k,l,m):return [a,b,c,d,e,f,g,h,i,j,k,l,m]
def mix(a,b,t):return [round(x+(y-x)*t,3) for x,y in zip(a,b)]
def generate(key,step,weight,elbow,tilt,flair):
    heavy=key=='heavy';pair=key=='dual'
    sign=-1 if step==1 else 1
    power=(1 if step!=2 else .62)*sign
    support=(30,-24,-6) if heavy else (10,9,-flair) if pair else (-12,12,-17)
    base=pose((1,8,0),(3,6,-2),(-4,-14,2),(6,-8,flair),(elbow,0,0),(-tilt,-3,-6),
              (8,3,3),(-9,0,0),support,(31 if pair else 42 if heavy else 22,0,0),(-tilt,3,6) if pair else zero,(-3,-3,-4),(-6,0,0))
    if heavy:base[3]=(9,21,2)
    if step==0:arm,finish=(96,-38,37),(24,39,-18)
    elif step==1:arm,finish=(91,42,-28),(47,-59,52)
    else:arm,finish=(135,-16,16),(20,18,-8)
    if key=='saber' and step==0:arm,finish=(91,-51,40),(22,45,-22)
    if heavy:
        arm,finish=[((79,-26,17),(35,40,-11)),((69,32,-13),(42,-24,16)),((116,3,6),(19,28,-2))][step]
    if key=='dagger':arm,finish=(67,arm[1]*.72,arm[2]*.7),(finish[0]*.86,finish[1]*.75,finish[2]*.6)
    if key=='fist':base[3]=(21,-7,12);base[8]=(24,9,-13);base[9]=(51,0,0)
    if key=='talisman':base[3]=(17,-8,10);base[5]=(-4,0,6)
    if key=='spear':base[3]=(13,6,10)
    if key=='whip':base[3]=(8,-11,16)
    if heavy:base[3]=(13,26,4);base[4]=(40,0,0)
    if key=='spear':arm,finish=(7,-29,24),(60,1,4)
    if key=='fist':arm,finish=(32,-20,18),(97 if step==2 else 68,5,5)
    if key in ('talisman','star','fan','whip'):
        arm,finish={'talisman':((67,-49,39),(55,27,-12)),'star':((111,-45,32),(49,21,-16)),'fan':((82,-54,32),(61,53,-16)),'whip':((134,-37,51),(26,32,-25))}[key]
        arm=(arm[0],arm[1]*sign,arm[2]*sign);finish=(finish[0],finish[1]*sign,finish[2]*sign)
    turn=power*(30 if heavy else 21)
    wind=pose((-5,turn,1),(-4,turn*.72,6*power),(9,-turn*1.72,-6*power),arm,(elbow+16,0,0),(-tilt-17,7*power,17*power),(-14,0,5),(-19,0,0),(-25,13,-35),(31,0,0),zero,(17,0,-4),(-13,0,0))
    hit=pose((6,-5*power,0),(7,-3*power,0),(-13,8*power,0),(67,3,6),(14,0,0),(-51,0,-7*power),(19,4,6),(-14,0,0),(11,3,-26),(27,0,0),zero,(-12,0,-4),(-7,0,0))
    end=pose((7,-turn,2),(8,-turn*.81,-5*power),(-15,turn*1.81,5*power),finish,(19,0,0),(-tilt-21,-4*power,-20*power),(24,5,6),(-20,0,0),(-33,19,-21),(14,0,0),zero,(-15,0,-5),(-5,0,0))
    if step==2:hit[3]=(83,0,3)
    if key in ('sword','saber','dual','dagger'):
        hit[3]=((55,3,6),(52,2,-6),(69,0,3))[step]
        hit[5]=((-88,0,-7),(-87,3,9),(-99,0,-3))[step]
        end[5]=((-80,-4,-20),(-65,4,20),(-78,-3,-11))[step]
    if key=='sword' or key=='saber' or heavy:
        for frame,curve in zip((wind,hit,end),((elbow+11,4,-3),(17,-3,3),(26,0,4))):
            frame[4]=curve
        if step==0:
            hit[3]=(62,6,8);hit[5]=(-71,4,-4);end[5]=(-60,6,-16)
        elif step==1:
            hit[3]=(58,0,-4);end[3]=(44,-42,30)
    if key in ('spear','fist','talisman','star','whip','fan'):
        hit[5]=(-tilt-8,0,-7*power)
        end[5]=(-tilt-13,5*sign,-13*power)
    if key=='fist':
        wind[4]=(56,0,0);hit[4]=(7,0,0);end[4]=(18,0,0)
        for frame in (wind,hit,end):
            frame[8]=(23,18,-12);frame[9]=(51,0,0);frame[10]=(0,0,-3)
            if step==1:
                for a,b in ((3,8),(4,9),(5,10)):
                    frame[a],frame[b]=[(p,-y,-z) for p,y,z in (frame[b],frame[a])]
    for frame in (wind,hit,end):
        if pair:
            other=frame[3];frame[8]=(other[0]*.84,-other[1],-other[2]);frame[9]=frame[4];frame[10]=(frame[5][0],-frame[5][1],-frame[5][2])
        if heavy or key=='spear':
            frame[8]=(frame[3][0]*.93,-26,-8);frame[9]=(frame[4][0]+9,0,0)
    bones={};rows=[]
    for n,entry in enumerate(rig):
        name=entry['name']
        lag=[0,.012,.012,.025,.045,.065,0,.01,.023,.04,.056,0,.014][n]
        if pair and n in (8,9,10):lag+=.025
        a,b,c,d=base[n],wind[n],hit[n],end[n]
        rebound=mix(c,d,1.09+.065*weight if n in (3,4,5,8,9,10) else 1.04)
        times=[0,.075+lag,.153+lag*.48,.212+lag*.72,.25+lag+.012*weight,.363+lag*.6+.014*weight,.55]
        values=[a,b,c,d,rebound,mix(a,d,.39+weight*.11),a]
        if n==5:rebound[0]-=6*weight
        if n==2:
            times=sorted(set(z[0] for row in rows for z in row))
            values=[[-sum(interpolate(row,t,k) for row in rows) for k in range(3)] for t in times]
        row=[[round(t,4),*[round(v,2) for v in xyz]] for t,xyz in zip(times,values)]
        rows.append(row)
        bones[name]={'rotation':{str(z[0]):dict(post=z[1:],lerp_mode='catmullrom') for z in row}}
    if not step:
        idle={}
        for n,entry in enumerate(rig):
            a=base[n];b=list(a)
            if n in (1,2,4,9):b[0]+=1.4 if n!=2 else -1.4
            idle[entry['name']]={'rotation':{str(t):dict(post=list(q),lerp_mode='catmullrom') for t,q in [(0,a),(1.2,b),(2.4,a)]}}
        anim['animation.murim.'+key+'.idle']=dict(loop=True,animation_length=2.4,bones=idle)
    nick=key+'_'+('first','second','third')[step]
    anim['animation.murim.'+key+'.'+('diagonal','cut','down')[step]]=dict(loop=False,animation_length=.55,bones=bones)
    clips[nick]=rows
    moves=[]
    for tick in range(12):
        t=tick*.05
        def joint(i):
            a,b,c=[interpolate(rows[i],t,j) for j in range(3)]
            return dict(pitch=round(-a,2),yaw=round(-b,2),roll=round(c,2))
        torso=joint(1)
        for field,value in joint(0).items():torso[field]=round(torso[field]+value,2)
        moves.append(dict(tick=tick,easing='linear',body=torso,head=joint(2),rightArm=joint(3),leftArm=joint(8),rightLeg=joint(6),leftLeg=joint(11),rightItem=dict(pitch=0,yaw=0,roll=0),leftItem=dict(pitch=0,yaw=0,roll=0)))
    save(art/'player_animation'/(nick+'.json'),dict(name=nick,version=3,emote=dict(beginTick=0,endTick=11,stopTick=12,degrees=True,easeBeforeKeyframe=False,moves=moves)))
def interpolate(row,t,k):
    i=next((i for i in range(len(row)-1) if row[i+1][0]>=t),len(row)-2)
    u=min(1,max(0,(t-row[i][0])/(row[i+1][0]-row[i][0])))
    a,b,c,d=[row[min(len(row)-1,max(0,j))][k+1] for j in range(i-1,i+3)]
    return .5*(2*b+(-a+c)*u+(2*a-5*b+4*c-d)*u*u+(-a+3*b-3*c+d)*u*u*u)
for key,profile in dict(sword=(1,32,40,14),saber=(1.23,29,38,18),dual=(.7,35,43,19),heavy=(1.7,28,39,10),dagger=(.5,37,44,18),spear=(1.1,26,18,10),fist=(.45,61,0,14),talisman=(.3,48,6,11),star=(.45,39,12,20),fan=(.6,32,15,13),whip=(1.2,28,21,21)).items():
    for i in range(3):generate(key,i,*profile)
wrist_keys(anim)
save(studio/'animation.json',dict(format_version='1.8.0',animations=anim),True)
save(studio/'sword.animation.json',dict(format_version='1.8.0',animations={k:v for k,v in anim.items() if '.sword.' in k}),True)
save(art/'blade_tracks.json',clips)
for name,angle in [('sword',42),('saber',45),('dual',42),('dagger',42)]:
    keys=json.loads((root/'src/main/resources/data/wuxia_rpg/tags/item/combat'/(name+'.json')).read_text())['values']
    for id in keys:
        p=art/'models/item'/(id.split(':')[-1]+'.json')
        obj=json.loads(p.read_text(encoding='utf8'))
        for s in ('right','left'):
            d=obj['display']['thirdperson_'+s+'hand'];d['rotation'][0]=angle
            if name in ('sword','saber'):
                d=obj['display']['firstperson_'+s+'hand']
                d['rotation'][0]=-28;d['translation'][1]=-1
        save(p,obj)
