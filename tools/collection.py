"""Parametric Java Edition item forms. Positive Z faces the inventory camera.
Every part uses an explicit UV island in one of eight material strips."""
from math import sin,cos,radians
import json

COLORS={
 'huashan':'35192B 812039 BF3851 FFEFD9 A25029 F9C872 FFB4CD 472341',
 'shaolin':'42231A 984022 E78324 FFF1CF 94401E FFCE58 FFEB9C 79302B',
 'demonic':'110F1D 231B32 40263D FFE3C0 782033 DB873A FF4331 9A1831',
 'tang':'081D25 0C3B38 196954 DEFFE7 326D70 90D5A5 49FFD4 161933',
 'hermit':'202E46 3D5775 7B9AAA F0F8E9 815F43 EDD49F B7F7E0 364157',
 'sect':'13283B 214762 417895 F7F5DE 704230 EFB05D 72E8D7 992644',
 'qingfeng':'172E39 275F5D 53A994 E2FFF8 8F6141 FCD880 85F7DB 25515C',
 'qianzhi':'213B57 628FA9 BEE4EC FFFFFF A28155 FCE2A0 B2FAFF 709BDE',
 'frost':'132643 275B82 62B9DD F2FFFF 5A8CBB B2DAFA 99FFFF 5279AB',
 'iron':'191827 37374A 6D7487 E6F1F5 4C4263 AAB7CA D2E3FC 67527D',
 'meteor':'21192F 4A355E 906587 FFE4AC 8B4D41 F7AC4D FF6A34 6F386F',
 'white':'23384B 699999 B5DBCD FFFEEF 867448 EAC16C CEFFFA 1D8672',
 'gold':'45201B 975020 E69D2C FFF2A6 A04C29 FFC94F FFE787 C73723',
 'silver':'1E2E4B 556986 AABED0 F7FFFF 566880 C4D9F2 E6FFFC 4E8CAD',
 'copper':'412022 884331 CD7346 FFD4A2 86402B F99A4B 60DBC6 8D3326',
 'plum':'541A38 9F2851 F3648A FFE6E1 9C392E FFBC54 FFF5A2 BA2C49',
 'blood':'300D23 6B1532 C6273D FFD4AD 922639 E7A74E FF6635 62152D',
 'leaf':'162D20 2F6742 7FA940 E4FFBD 80672B DBBB52 B2FF30 276649',
 'spirit':'201943 464B9C 8986E3 F2F0FF 825858 FFC16F 73F9FF 502262',
 'peach':'5B2033 B93A55 FF896D FFE4A3 29634B 77BD49 FFF7C1 D25567',
 'root':'53372D B68049 EBC783 FFF9DF 34754F 7DBD56 FFF2C9 CD3541',
 'fungus':'462126 8C2B25 D8512A FEE3A8 9C5328 F4963A FFE08B AD3027',
 'amber':'442329 8C4436 E99449 FFF0C5 8F4823 FDC262 E95439 95263D'
}
BLOCKS=('sect_altar_block','sealed_stone_block','alchemy_furnace_block')
def sheet(png,path,colors):
    bands=('3211','2100','1100','1100','1100','1000','1000','0000')
    palette={}
    for i,rgb in enumerate(colors.split()):
        for tone,scale in enumerate((.75,.96,1.1,1.24)):
            palette[i*4+tone]=''.join('%02X'%min(255,round(int(rgb[j:j+2],16)*scale)) for j in (0,2,4))
    rows=[]
    for y in range(16):
        row=[]
        for x in range(16):
            mat=x//4+4*(y//8)
            t=int(bands[y%8][x%4])
            if x%4 in (1,2):t+=1
            if mat in (3,6) and (y+x)%7==1:t=3
            row.append(mat*4+min(3,t))
        rows.append(row)
    png(path,rows,palette)

def part(title,x,y,z,w,h,d,c,angle=0,axis='z'):
    mid=(8+x,8+y,8+z)
    size=(w,h,d)
    u,v=4*(c%4),8*(c//4)
    faces={}
    for side in ('north','south','east','west','up','down'):
        uv=[u,v,u+4,v+8]
        if side in ('up','down'):uv=[u,v+1,u+4,v+5]
        faces[side]={'uv':uv,'texture':'#0'}
    p={'name':title,'from':[round(k-l/2,4) for k,l in zip(mid,size)],
       'to':[round(k+l/2,4) for k,l in zip(mid,size)],'faces':faces}
    if angle:p['rotation']={'origin':[round(k,4) for k in mid],'axis':axis,'angle':angle}
    return p

def pose(rot,s,y=0,x=0):
    return {'rotation':rot,'translation':[x,y,0],'scale':[s,s,s]}
def layout(form):
    large=form in ('robe','helmet','legs','boots','altar','seal','kiln')
    flat=form in ('charm','book','scroll','pendant','medal','dial','coin','wing')
    s={'robe':.91,'legs':1.02,'helmet':.98,'boots':1.04,'altar':.78,'seal':.78,'kiln':.77,
       'bell':1.06,'book':1.06,'scroll':1.02,'pendant':.89,'root':.97,'lingzhi':1.05,'dart':1}.get(form,1.12)
    angle=[0,-22.5,-22.5] if flat else [22.5,-22.5,0]
    if form in ('robe','legs','helmet','altar','seal'):angle=[0,-22.5,0]
    if form=='ingot':angle=[22.5,-22.5,-22.5]
    if form=='book':angle=[0,-22.5,-22.5]
    if form=='boots':angle=[22.5,-22.5,0]
    fp=pose([0,-22.5,0 if large else 22.5],.46 if large else .62,1)
    tp=pose([0,-45,0],.47 if large else .62,1)
    return {'firstperson_righthand':fp,'firstperson_lefthand':fp,'thirdperson_righthand':tp,
        'thirdperson_lefthand':tp,'gui':pose(angle,s),'ground':pose([0,0,0],.4,2),
        'fixed':pose([0,0,0],.86 if large else 1)}
SIDES=((-1,'왼쪽'),(1,'오른쪽'))
class Form:
    def __init__(self,key,kind):
        self.key=key
        self.kind=kind
        self.parts=[]
    def add(self,*args):
        self.parts.append(part(*args))
    def knot(self,x,y,z):
        self.add('매듭 구슬',x,y,z,1.55,1.55,1.16,5,45)
        for t,n in SIDES:self.add(n+' 술',x+t*.59,y-1.89,z,.75,3,.67,7,t*22.5)
    def armor(self):
        k=self.key
        sect,slot=k.split('_',1)
        if slot=='robe':slot='chestplate'
        a=self.add
        if slot=='helmet':
            a('뒤통수 받침',0,.4,-2.75,9,5,2,1)
            a('관모 윗판',0,2.6,0,8.7,1.35,7.6,2)
            a('이마 띠',0,1,3.38,9,2.7,1.1,1)
            a('전면 금사',0,.04,4,9.15,.5,.33,5)
            a('이마 옥장',0,.81,4.26,1.78,1.78,.5,6,45)
            for t,n in SIDES:
                a(n+' 귀 덮개',t*4.2,-.73,-.2,1.36,5.53,6.85,2)
                a(n+' 뺨 보호대',t*3.97,-1.65,3.1,1.5,4.1,1.14,1,t*-22.5)
                a(n+' 귀걸이',t*4.7,-3.77,2.43,.9,2.1,1,5)
                if sect=='demonic':
                    a(n+' 흑각',t*4.48,3.68,.7,1.52,4.42,1.68,7,t*-22.5)
                    a(n+' 뿔 끝',t*5.2,5.62,.7,1,1.3,1.14,6)
                elif sect=='tang':a(n+' 독침 장식',t*4,3.22,2.1,.82,3.3,1.04,6,t*-45)
                elif sect=='huashan':a(n+' 매화 꽃받침',t*1.54,3.64,2.8,1.6,2.7,.77,6,t*-45)
            if sect=='hermit':a('넓은 삿갓 챙',0,2,0,14.8,1.04,11,5)
            if sect=='shaolin':
                for i in range(-2,3):a('금강 관주 '+str(i+3),1.67*i,3.71-abs(i)*.36,2,1.53,1.53,1.53,5,45)
            else:a('상투관',0,4,-.36,3,1.85,3,5)
            return 'helmet',sect
        if slot=='chestplate':
            a('도포 몸판',0,1,0,8,9,4.1,2)
            a('목깃',0,5.4,-.58,5.9,1.6,3.5,1)
            a('비단 안감',0,3.7,2.17,3.35,3.2,.38,3,45)
            for t,n in SIDES:
                a(n+' 어깨',t*5,4.5,0,3.2,2.46,4.45,1)
                a(n+' 넓은 소매',t*6.06,1.7,0,3.76,6.5,4.83,2,t*22.5)
                a(n+' 금사 소맷단',t*7.22,-1.12,0,4.04,1.31,5.1,5,t*22.5)
                a(n+' 교차 옷깃',t*1.4,3.44,2.52+t*.085,1.02,6.49,.52,5,t*-22.5)
                a(n+' 자락',t*2.28,-4.58,-.14,4.51,4.75,4.06,1)
                a(n+' 자락 자수',t*2.28,-6.48,1.95,4.74,.56,.28,5)
                if sect=='demonic':a(n+' 역린 어깨뿔',t*5.93,5.68,1.45,1.45,3,1.65,6,t*-45)
                if sect=='hermit':a(n+' 구름 숄',t*4.74,4.61,2.6,3.6,2.45,1,3,t*-22.5)
            a('허리띠',0,-1.36,.04,8.64,1.95,4.66,0)
            a('허리띠 장석',0,-1.35,2.5,2.65,1.85,.52,5)
            a('허리 옥패',0,-1.33,2.92,1.22,1.22,.47,6,45)
            a('늘어진 매듭',1.1,-3.82,2.61,.87,4.37,.6,7,22.5)
            if sect=='shaolin':
                for j in range(7):a('염주 '+str(j+1),j-3,1.5+abs(j-3)*.54,3.18,.91,.98,.94,4)
            if sect=='tang':
                for i in range(3):a('비침 봉대 '+str(i+1),5.77+i*.69,2.1,2.56,.43,2.59,.44,6,22.5)
            if sect=='huashan':
                for j in range(5):a('매화 자수 '+str(j+1),3+.78*cos(j*1.257),2+.78*sin(j*1.257),2.88,.69,.69,.26,6,45)
            return 'robe',sect
        if slot=='leggings':
            a('허리단',0,5.78,0,9.2,2.17,4.88,0)
            a('허리 금띠',0,6.29,0,9.38,.52,5.06,5)
            a('앞 장식',0,5.49,2.6,1.63,1.63,.6,6,45)
            for t,n in SIDES:
                a(n+' 바짓단',t*2.52,-.37,0,4.22,11,4.26,2)
                a(n+' 덧자락',t*3.55,2.05,1.1,2.3,5.38,3.24,1)
                a(n+' 무릎 장식',t*2.34,-1.89,2.18,2.18,2.18,.42,5,45)
                a(n+' 발목 끈',t*2.34,-5.48,0,4.55,1.58,4.51,1)
                a(n+' 자수',t*2.34,-5.31,2.28,4.5,.51,.18,6)
            return 'legs',sect
        for t,n in SIDES:
            x=t*3.28
            a(n+' 발목',x,1.47,-.78,4.47,6.56,4.49,2)
            a(n+' 신목',x,4.58,-.78,4.78,1.28,4.83,1)
            a(n+' 금띠',x,4.12,-.78,4.85,.42,4.92,5)
            a(n+' 발등',x,-2,.5,4.52,3.78,7.06,1)
            a(n+' 코끝',x,-2.28,3.58,4.65,2.7,2.18,2)
            a(n+' 밑창',x,-4.14,.67,4.74,1.11,8.12,0)
            a(n+' 옥장',x,1.46,1.66,1.8,1.8,.47,6,45)
            if sect in ('qingfeng','qianzhi'):
                for j in range(2):a(n+' 경공 깃 '+str(j+1),x+t*(2.5+j*.32),2.55-j*1.55,-1.51,1.06,4.62-j*.6,1.28,3 if not j else 6,-45,'x')
        return 'boots',sect
    def material(self):
        k=self.key;a=self.add
        if k.endswith('_ore'):
            a('자연석 몸체',0,-1,0,8,5.5,6.5,0)
            a('광석 기부',0,-3,0,6.7,2.4,5.8,1)
            for i,(x,y,z,w,angle) in enumerate([(-3,1,1,3.1,22.5),(0,2,-1,3.5,0),(3,1,.5,2.7,-22.5),(.27,-.67,2.76,2.48,45)]):
                a('광맥 '+str(i+1),x,y,z,w,4.58,w,2,angle)
                a('노출 결정 '+str(i+1),x,y+.83,z+w/2,w*.64,1.44,.55,6,45)
            return 'ore','iron' if k.startswith('black') else 'meteor'
        if k.endswith('_ingot') or k.endswith('_tael'):
            tael=k.endswith('_tael')
            a('주물 바닥',0,-2,0,9,1.58,4.7,1)
            a('주물 몸체',0,-.55,0,11,2.58,5.73,2)
            a('윗면 광택',0,1,0,9.88,.87,4.83,5)
            a('중앙 낙인',0,-.51,2.94,1.38,1.38,.37,3,45)
            for t,n in SIDES:
                a(n+' 주조선',t*3.83,-.55,2.91,.48,2.39,.33,5)
                a(n+' 주괴 모서리',t*4.74,1.39 if tael else .72,0,2.06,3.04 if tael else 1.14,4.73,2,t*-22.5)
            if tael:
                a('보화',0,1.81,0,4.75,1.36,3.87,3)
                a('보화 정점',0,2.54,0,3.18,.5,2.52,5)
            return 'ingot',{'black':'iron','meteor':'meteor','gold':'gold','silver':'silver'}[k.split('_')[0]]
        if k=='viper_venom_sac':
            a('독낭',0,-1,0,6.45,6.66,5.87,2)
            a('독액',0,-2.23,3,4.69,2.5,.37,6)
            a('묶은 입구',0,3,0,3.65,2.77,3.45,1)
            a('끈',0,2.77,0,4.28,.65,4.09,5)
            for t,n in SIDES:
                a(n+' 독니',t*1.39,4.77,0,.82,3,1,3,-22.5*t)
                a(n+' 표피',t*3.26,-.82,0,1.36,4.6,4.27,1)
            return 'sac','leaf'
        if k in ('blood_lotus','plum_essence'):
            lotus=k=='blood_lotus'
            a('꽃술',0,.56,1,2.55,2.55,2.58,5,45)
            for i in range(8):
                r=radians(i*45);x=sin(r);y=cos(r)
                ang=[0,-45,0,45][i%4]
                a('겉꽃잎 '+str(i+1),3.47*x,3.47*y,0,2.96 if i%4!=2 else 3.95,
                  3.95 if i%4!=2 else 2.96,1.37,2 if i%2 else 1,ang)
                if i%2:a('속꽃잎 '+str(i),2.2*x,2.2*y,1.02,1.91,2.73,1.04,6 if not lotus else 2,ang)
            a('꽃심',0,.56,2.49,1.36,1.36,.4,3,45)
            return 'flower','blood' if lotus else 'plum'
        if k in ('copper_coin','ancient_martial_token','faction_token'):return self.badge()
        shade={'white_jade':'white','frost_jade':'frost','refining_stone':'spirit','demonic_blood_crystal':'blood'}[k]
        a('결정 주축',0,0,0,4.61,8,3.65,2)
        for t,n in SIDES:
            a(n+' 절단면',0,3.82*t,0,3.26,3.26,3.6,3 if t>0 else 1,45)
            a(n+' 결정면',t*2.24,0,0,1.47,6.28,2.76,1)
            a(n+' 세광',t*1.74,1.27,1.92,.52,4.91,.32,3)
            if shade in ('blood','frost'):a(n+' 바깥 결정',t*3.37,-1.15,-.48,1.87,6.8,2.2,6,-22.5*t)
        a('원석 중심',0,-.4,1.9,1.88,1.88,.42,6,45)
        return 'gem',shade
    def badge(self):
        k=self.key;a=self.add
        for t,n in SIDES:
            a(n+' 외곽',t*3.65,0,0,2.49,5.59,1.63,2)
            a(n+' 가로 테두리',0,t*3.65,0,5.6,2.5,1.65,2)
            for j,label in SIDES:a(n+label+' 모서리',t*2.74,j*2.74,0,2.93,2.93,1.58,5,45)
            a(n+' 내곽',t*1.92,0,0,1.42,5.68,1.78,1)
            a(n+' 안쪽 띠',0,t*1.93,0,2.48,1.43,1.79,1)
        if k=='copper_coin':return 'coin','copper'
        if k=='sect_compass':
            a('자침판',0,0,.87,5.99,5.99,.47,0,45)
            a('북쪽 자침',.76,1.76,1.22,1.04,4,.42,7,-22.5)
            a('남쪽 자침',-.76,-1.76,1.22,1.22,4,.42,3,-22.5)
            a('중심 핀',0,0,1.62,1.51,1.51,.5,5,45)
            return 'dial','sect'
        a('패찰 바탕',0,0,0,5,7,1.94,0)
        a('새김 틀',0,0,1.09,3.91,3.91,.42,5,45)
        a('패찰 옥인',0,0,1.38,2.65,2.65,.36,6,45)
        a('세로 문양',0,0,1.68,.53,3.41,.29,0)
        a('가로 문양',0,.54,1.73,2.1,.52,.3,0)
        return 'medal','copper' if k.startswith('ancient') else 'gold'
    def apothecary(self):
        a=self.add;k=self.key
        if k=='thousand_year_snow_ginseng':
            a('설삼 뿌리',0,-.39,0,3.18,6,2.96,2,-22.5)
            a('설삼 줄기',.75,3.01,0,.66,4.18,.64,4)
            for t,n in SIDES:
                a(n+' 잎',.6+t*2.2,4.17,0,4.44,1.81,1.77,5,t*22.5)
                a(n+' 잔뿌리',t*1.87-.74,-4.23,.38,.82,4.37,.93,3,t*22.5)
                a(n+' 곁뿌리',t*2.03,-.52,.25,2.8,.95,1.45,2,-22.5*t)
                a(n+' 열매',t*.8+.72,5.61,.71,1.26,1.25,1.46,7,45)
            return 'root','root'
        if k=='thousand_year_lingzhi':
            a('영지 줄기',-.74,-2,0,2.2,6.8,2.4,4,22.5)
            a('줄기 밑동',.54,-4.67,0,3.64,1.31,3.55,5)
            for j,(x,y,w) in enumerate([(-1.6,2.38,7.63),(2.51,.42,5.36)]):
                for i,(h,c,scale) in enumerate([(0,3,1),(.64,2,.96),(1.49,5,.78),(2.26,1,.54)]):
                    a('영지 갓 '+str(j+1)+' 층 '+str(i+1),x,y+h,j*.75,w*scale,1.01,w*.65*scale,c)
            return 'lingzhi','fungus'
        if k=='immortal_peach':
            for t,n in SIDES:
                a(n+' 과육',t*1.99,-.14,0,5.21,6.46,6.17,2,-t*22.5)
                a(n+' 잎사귀',t*2.13,4.05,0,4.13,1.66,2.23,5,t*22.5)
                a(n+' 윤기',t*2,1.16,3.2,1.38,1.91,.35,3,t*-22.5)
            a('과실 끝',0,-3.34,0,3.41,3.41,4.27,1,45)
            a('꼭지',0,4.24,0,1,2.81,.91,4,-22.5)
            return 'peach','peach'
        if k in ('dragon_blood_pill','immortal_pill','immortal_elixir'):
            a('선단 중심',0,.26,0,6.33,6.33,5.67,2)
            for t,n in SIDES:
                a(n+' 옆면',t*3.22,.26,0,1.76,4.26,4.62,1)
                a(n+' 단면',0,.26+t*3.21,0,4.43,1.69,4.73,2)
                a(n+' 띠',0,.26,t*2.99,4.45,4.44,.69,5,45)
            a('선기',0,.26,3.43,3.06,3.06,.43,6,45)
            a('반사광',-1.95,2.12,2.98,1.5,.82,.33,3)
            a('단약 받침',0,-4.09,0,6.52,1.05,5.52,4)
            return 'pill',{'dragon_blood_pill':'blood','immortal_pill':'qingfeng','immortal_elixir':'gold'}[k]
        if k=='enlightenment_tea':
            a('찻잔',0,-.73,0,7.45,5.46,7.42,2)
            a('찻잔 굽',0,-3.79,0,5.43,1.27,5.48,1)
            a('찻물',0,2.09,0,7.22,.39,7.22,4)
            for t,n in SIDES:
                a(n+' 입술',t*3.79,2,0,.63,1.24,8.11,5)
                a(n+' 입술 장식',0,2,t*3.79,7.32,1.24,.64,5)
                a(n+' 찻잎',t,2.33,.31*t,1.81,.3,1.04,6)
            a('컵 손잡이',4.97,.01,0,2.64,2.66,1.19,1,45)
            return 'tea','qingfeng'
        a('약병 본체',0,-1.42,0,6.44,6.51,5.74,2)
        a('유리 바닥',0,-4.65,0,5.63,.96,5.16,1)
        a('병 어깨',0,2.01,0,5.43,1.17,4.76,1)
        a('병목',0,3.38,0,2.84,2.26,2.81,2)
        a('병목 띠',0,4.1,0,4.21,.99,3.83,5)
        a('마개',0,5.1,0,2.74,1.11,2.68,4)
        a('약방 상표',0,-1.42,2.94,3.39,3.39,.29,3,45)
        a('상표 세로획',0,-1.42,3.15,.73,2.88,.26,7)
        a('상표 가로획',0,-1.42,3.17,2.88,.76,.32,7)
        a('광택',-2.64,.08,2.95,.54,2.69,.24,3)
        return 'bottle',{'wound_ointment':'blood','clear_mind_pill':'qingfeng','soul_return_pill':'spirit','antidote_pill':'leaf'}[k]
    def literature(self):
        k=self.key;a=self.add
        if k=='encounter_scroll':
            a('펼친 양피지',0,0,0,7.82,9.63,.78,3)
            for t,n in SIDES:
                a(n+' 두루마리 축',0,4.49*t,0,9.39,1.92,1.87,2)
                for j,m in SIDES:a(n+m+' 축 마개',j*4.61,4.49*t,0,1.06,2.13,2.14,4)
                a(n+' 먹선',t*2.37,1,.44,.39,4.16,.22,1)
            a('붉은 묶음끈',0,-1.23,0,8.03,1.13,1.27,7)
            a('봉인 낙관',0,-1.23,1,2.26,2.26,.96,5,45)
            return 'scroll','gold'
        a('종이 묶음',0,0,0,8.36,10.95,1.98,3)
        a('앞표지',0,0,1.21,8.85,11.46,.62,1)
        a('뒤표지',0,0,-1.21,8.85,11.46,.62,1)
        a('책등',-3.94,0,0,1.46,11.51,3.26,0)
        for i in range(4):a('제본 끈 '+str(i+1),-3.96,3.99-i*2.66,0,2.02,.5,3.64,5)
        a('표제지',2.41,1.57,1.65,2.15,6.63,.41,3)
        for i in range(3):a('서예 획 '+str(i+1),2.42,3.53-1.97*i,1.93,.8,1.11,.31,0,45 if i==1 else 0)
        a('낙관',2.58,-3.51,1.68,1.5,1.5,.37,7)
        a('문장 테두리',-1.01,-.48,1.76,2.73,2.73,.43,5,45)
        a('문장 안감',-1.01,-.48,2.04,1.93,1.93,.3,0,45)
        index=list(BOOKS).index(k)
        for j,(x,y,r) in enumerate(GLYPHS[index]):
            a('비급 문양 '+str(j+1),-1.01+x,-.48+y,2.3+j*.036,.35,.98,.28,6,r)
        return 'book',BOOKS[k]
    def charm(self):
        a=self.add;k=self.key
        if k=='spirit_bell':
            a('종 몸통',0,-.94,0,6.23,5.53,5.76,2)
            a('종 어깨',0,2,0,4.37,1.41,4.38,5)
            a('종 하단',0,-3.17,0,8.28,1.14,7.65,5)
            a('종추',0,-4.56,0,1.91,2.4,1.91,1)
            a('장식',0,-.66,2.98,2.36,2.37,.3,6,45)
            for t,n in SIDES:
                a(n+' 매듭 끈',t*1.05,3.97,0,.76,3.55,.86,7,t*22.5)
                a(n+' 문양',t*2,-1.1,2.93,.64,2.22,.25,1)
            return 'bell','gold'
        if k=='lightness_charm':
            a('깃대',0,0,0,.74,11.31,.71,5,-22.5)
            for i in range(5):
                for t,n in SIDES:a(n+' 깃털 '+str(i+1),(i-2)*.77+t*1.16,(i-2)*1.64+.31,-t*.26,1.48,3.56-i*.21,.68,i%2+2,-t*45)
            self.knot(-1.74,-3,0)
            return 'wing','frost'
        if k.endswith('pendant'):
            self.knot(0,-3,0)
            for t,n in SIDES:
                a(n+' 끈',t*.92,4.73,0,.61,4.25,.64,7,t*22.5)
                a(n+' 금테',t*2.11,0,0,1.1,5.63,1.46,5)
                a(n+' 안쪽 장석',0,2.74*t,0,4.93,.88,1.35,5)
            a('옥면',0,0,0,4.4,5.21,1.89,2)
            a('운문',0,0,1.06,2.55,2.55,.31,6,45)
            a('옥심',0,0,1.35,1.41,1.4,.46,3,45)
            return 'pendant','blood' if k.startswith('crimson') else 'qingfeng'
        a('부적지',0,0,0,5.61,11.35,.66,3)
        for t,n in SIDES:
            a(n+' 붉은 테두리',t*2.48,0,.37,.32,10.7,.18,7)
            a(n+' 테두리 가로획',0,t*5,.39,5.19,.42,.17,7)
        a('인주',0,3.35,.46,2.11,2.1,.24,7,45)
        a('중심 먹점',0,3.35,.61,1.01,1.01,.18,0,45)
        a('주문 첫 획',0,1.31,.49,3.37,.43,.28,0)
        a('주문 끝 획',0,-3.59,.49,2.77,.43,.28,0)
        if k=='constitution_ticket':
            for j in range(5):a('오행점 '+str(j+1),(j%3-1)*1.2,-.18-1.53*(j//3),.54,.69,.69,.32,5,45)
            return 'charm','plum'
        if k=='thunder_talisman':
            for j in range(2):a('번개 꺾임 '+str(j+1),0,-j*2,.51+j*.08,.72,2.94,.35,1,-45)
            a('번개 허리',0,-1,.61,2.67,.6,.37,1)
        else:
            a('부적 세로획',0,-1,.55,.5,5.83,.36,0)
            for t,n in SIDES:a(n+' 부적 갈래',t*.98,-1.43,.61,.54,3.2,.34,7,t*(45 if k=='seal_talisman' else -22.5))
        return 'charm',{'seal_talisman':'gold','ward_talisman':'amber','thunder_talisman':'spirit'}[k]
    def block(self):
        a=self.add
        if self.key=='alchemy_furnace_block':
            for t,n in SIDES:
                for r,m in SIDES:a(n+m+' 화로 발',4.37*t,-6.55,4.37*r,2.6,2.9,2.6,0)
                a(n+' 솥 손잡이',t*6.7,.44,0,2.6,1.51,5.47,5)
            a('청동 솥',0,-1.71,0,12,8.6,12,1)
            a('청동 솥 배',0,-1.71,0,13.17,5.34,13.17,2)
            a('금속 테',0,2.6,0,14.5,1.53,14.5,5)
            a('뚜껑',0,4,0,11.87,1.56,11.87,1)
            a('뚜껑 꼭지',0,5.61,0,4.67,1.68,4.67,5)
            a('옥구슬',0,7.18,0,2.18,1.64,2.18,6)
            for t,n in SIDES:
                a(n+' 화구',0,-2,t*6.62,6.14,3.27,.52,0)
                a(n+' 불꽃',0,-2.3,t*6.97,4.47,1.67,.44,7)
            return 'kiln','qingfeng'
        sealed=self.key=='sealed_stone_block'
        a('석재 기단',0,-7,0,16,2,13,0)
        a('기단 윗면',0,-5.55,0,14,1.1,10,2)
        a('비석 몸체',0,.23,0,10,10.61,6.29,1)
        a('비석 갓',0,6,0,13.17,1.31,8.12,2)
        a('지붕마루',0,7.29,0,10,1.42,6.85,0)
        for t,n in SIDES:
            a(n+' 기둥',t*5.13,.05,0,1.7,10.49,7.04,0)
            a(n+' 금테',t*4.05,.05,0,.43,10.12,6.56,5)
            a(n+' 법진 틀',0,.16,t*3.23,5.21,5.21,.49,5,45)
            a(n+' 법진 안쪽',0,.16,t*3.54,4.13,4.13,.32,0,45)
            a(n+' 각인',0,.16,t*3.8,.78,4.53,.33,6,45 if sealed else 0)
            a(n+' 각인 가로획',0,.16,t*4,3.45,.78,.25,6,45 if sealed else 0)
        return ('seal','demonic') if sealed else ('altar','sect')
    def make(self):
        k=self.key
        if self.kind=='robe':return self.armor()
        if self.kind=='block':return self.block()
        if self.kind=='pill':return self.apothecary()
        if self.kind=='material':return self.material()
        if k=='sect_compass':return self.badge()
        if k in BOOKS or k=='encounter_scroll':return self.literature()
        return self.charm()

BOOKS={'basic_qi_manual':'sect','step_swiftness_manual':'qingfeng','tread_snow_no_trace_manual':'qianzhi',
 'sword_flight_manual':'spirit','plum_sword_art_manual':'huashan','black_moon_slash_manual':'iron',
 'heaven_mountain_dart_manual':'tang','vajra_fist_manual':'shaolin','blood_flame_palm_manual':'blood',
 'martial_manual':'amber','selection_book':'hermit',
 'snow_arc_manual':'frost','ember_wheel_manual':'meteor','lion_roar_manual':'gold',
 'jade_rain_manual':'leaf','spring_breath_manual':'peach','iron_skin_manual':'silver'}
BOOKS.update({
 'plum_rain_manual':'plum',
 'plum_heart_manual':'huashan',
 'blood_scythe_manual':'blood',
 'demon_heart_manual':'demonic',
 'vajra_chime_manual':'gold',
 'lotus_heart_manual':'shaolin',
 'venom_burst_manual':'tang',
 'toxin_heart_manual':'leaf',
 'glacier_manual':'qianzhi',
 'frost_heart_manual':'frost',
 'wind_reap_manual':'silver',
 'wind_heart_manual':'qingfeng',
 'dragon_roar_manual':'amber',
 'winding_heart_manual':'copper',
 'miasma_manual':'spirit',
 'viper_heart_manual':'meteor',
})
GLYPHS=[
 [(0,.42,0),(0,-.42,0)], [(-.4,.4,-45),(.26,-.35,-45)], [(-.4,0,45),(.4,0,-45),(0,.62,0)],
 [(0,.48,0),(-.43,-.31,45),(.43,-.31,-45)], [(0,.5,0),(-.49,-.13,-45),(.49,-.13,45),(0,-.52,0)],
 [(-.42,.37,-45),(-.42,-.37,45)], [(-.57,0,-22.5),(0,.3,0),(.57,0,22.5)],
 [(-.47,.26,0),(.47,.26,0),(0,-.47,45)], [(-.4,.21,22.5),(0,-.33,0),(.4,.21,-22.5)],
 [(0,0,45),(0,0,-45)], [(-.42,.1,22.5),(.42,.1,-22.5)],
 [(0,0,0),(0,0,45),(0,0,-45)], [(-.4,.2,22.5),(0,-.4,0),(.4,.2,-22.5)],
 [(-.5,0,0),(0,.45,45),(.5,0,0)], [(-.54,-.21,-22.5),(0,.33,-22.5),(.54,-.21,-22.5)],
 [(-.36,.3,45),(.36,.3,-45),(0,-.4,0)], [(-.42,0,0),(.42,0,0),(0,0,45)]]

# Each sect has a pair of mirrored seals with its own central stroke.
for clan in range(8):
    for side in (-1,1):
        GLYPHS.append([(-.52,.16,side*22.5),(0,.52 if clan%2 else -.52,(clan//2-2)*22.5),
                       (.52,.16,-side*22.5),(0,-.27 if clan%2 else .27,side*45)])

BOOKS.update({'tao_manual':'hermit','thunder_array_manual':'spirit','spirit_heart_manual':'white'})
GLYPHS.extend([[(0,.44,45),(0,-.44,-45)],[(0,.48,-45),(0,0,45),(0,-.5,-45)],
               [(-.38,.22,-45),(.38,-.22,-45),(0,0,45)]])

def generate(items,asset,png,wid):
    parents={}
    for key,kind in [(k,v[2]) for k,v in items.items()]+[(k,'block') for k in BLOCKS]:
        if kind in ('sword','saber','fist','dart','staff') or key=='jade_talisman':continue
        design=Form(key,kind)
        form,palette=design.make()
        path=('block/' if kind=='block' else 'item/')+key
        colors=COLORS[palette]
        if form=='bottle':colors=colors.rsplit(' ',1)[0]+' '+('A31D2F' if palette=='blood' else colors.split()[1])
        if form=='kiln':colors=colors.rsplit(' ',1)[0]+' FF8523'
        sheet(png,path,colors)
        textures={'0':wid(path),'particle':'#0'}
        model={'textures':textures,'gui_light':'front','display':layout(form),'elements':design.parts}
        signature=json.dumps([model['display'],design.parts],ensure_ascii=False)
        if signature in parents:model={'parent':parents[signature],'textures':textures}
        else:parents[signature]=wid(path)
        if key=='sect_robe':
            model['overrides']=[{'predicate':{'custom_model_data':i},'model':wid('item/'+s+'_chestplate')}
               for i,s in enumerate(('huashan','demonic','shaolin','tang'),1)]
        asset('models/'+path,model)
        if kind=='block':asset('models/item/'+key,{'parent':wid(path)})
