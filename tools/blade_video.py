from film_titles import timeline,header,label,encode,Path,gold,jade,ivory,slate,folder,os
old=Path(os.environ.get("MURIM_BASE_FILM",folder.with_name("field-52505673358"))).resolve()
sources=[(d,player) for player in ('Swordsman','Witness') for d in (old,folder)]
scenes=[(800,'검','착검과 3연격'),(801,'도','휘두르기와 회수'),(802,'쌍검','양손 연격'),
        (805,'단검','짧은 베기'),(806,'부적','세로 파지와 투척'),(808,'부채','질풍 궤적'),
        (809,'사슬편','사슬과 끝점'),(815,'현철중검','양손 중단세와 강격')]
times=[timeline(player,d) for d,player in sources]
inputs=[arg for d,player in sources for arg in ('-i',str(d/(player+'.mp4')))]
subs=header(1280,864)
end=0
filters=[]
for j,(n,name,motion) in enumerate(scenes):
    length=min(t[n][1] for t in times)
    start=end
    end+=length
    for i,t in enumerate(times):
        offset=t[n][0]
        filters.append(f'[{i}:v]trim=start_frame={offset}:end_frame={offset+length},setpts=PTS-STARTPTS[p{i}_{j}]')
    filters.append(''.join(f'[p{i}_{j}]' for i in range(4))+f'xstack=inputs=4:layout=0_0|640_0|0_360|640_360[s{j}]')
    subs+=label(start,end,640,27,name+'    /    '+motion,27,gold)
    subs+=label(start,end,1254,27,f'{j+1:02}     /     {len(scenes):02}',20,slate,6)
for x,y,s,size,color,anchor in [
    (25,27,'연무장 비교',22,jade,4),(320,62,'이전    ·    1.1.1',23,ivory,5),(960,62,'수정    ·    1.1.2',23,jade,5),
    (25,832,'위    시전자 시점      /      아래    다른 접속자의 관전 시점',20,ivory,4),
    (1254,832,'두 녹화의 장면 시작 기준    ·    전용 서버    ·    Sodium + Iris',19,slate,6)]:
    subs+=label(0,end,x,y,s,size,color,anchor)
filters.append(''.join(f'[s{j}]' for j in range(len(scenes)))+f'concat=n={len(scenes)}:v=1:a=0,pad=1280:864:0:80:color=0x0b1b20,drawbox=x=639:y=80:w=2:h=720:c=0xc7b48b:t=fill,drawbox=x=0:y=439:w=1280:h=2:c=0x0b1b20:t=fill')
encode(inputs,';'.join(filters),'Murim-Blades-1.1.2',subs,end)
print('frames',end)
