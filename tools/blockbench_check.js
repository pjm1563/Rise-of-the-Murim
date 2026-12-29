const result={version:Blockbench.version,loaded:Blockbench.setup_successful,tested:0,cubes:0,projects:{}};
const wait=ms=>new Promise(r=>setTimeout(r,ms));
const requireValue=(v,msg)=>{if(!v)throw Error(msg)};
async function ready(tex){
    for(let i=0;i<100 && !(tex.width && tex.height);i++)await wait(10);
    requireValue(tex.width===16&&tex.height===16&&!tex.error,'image '+[tex.width,tex.height,tex.error,tex.img.naturalWidth]);
}
function category(n,key){
    if(/^(감은 자루|매듭|꼬리 쇠|붉은 술)/.test(n))return '자루와 매듭';
    if(/^(호수|옥심|옥추|갈고리|죽엽)/.test(n))return '코등이와 장식';
    if(/^(적금 날|날 |검첨|검등)/.test(n))return '날과 검첨';
    if(/^(불결|대나무 마디)/.test(n))return '상감과 무늬';
    if(/^(grip|wrap|pommel|cuff|leather|hoop|crown)/.test(n))return '손잡이와 감개';
    if(/^(guard|wing|gem|lion|eyes|trigger|rim|cap|cord|knot|tassel)/.test(n))return '코등이와 장식';
    if(/^(steel|silk|spine|bevel|tip|point|edge|ridge|curve|fang|slab|bronze|tube)/.test(n))return '본체와 날';
    if(/^(script|rune|inlay|jade|dragon|mantra)/.test(n))return '금속 상감과 문양';
    if(/^(clapper|needle)/.test(n))return '작동부';
    if(/^dart/.test(n))return n.startsWith('dart(-1')?'왼쪽 비도':n.startsWith('dart(1')?'오른쪽 비도':'중앙 비도';
    if(/(_helmet|_chestplate|_leggings|_boots|sect_robe)$/.test(key)){
        if(/허리|매듭|장석|옥패/.test(n))return '허리와 매듭';
        if(/자수|염주|독침|역린|비침|관주|뿔|흑각|상투|꽃받침/.test(n))return '문파 장식';
        if(n.startsWith('왼쪽'))return '왼쪽';
        if(n.startsWith('오른쪽'))return '오른쪽';
        return '중앙';
    }
    if(/(_sword|_saber|_staff|_spear|_glaive)$/.test(key)){
        if(/매듭|술$|결정|빙정|매화|금제|날개|용린|천익|구름|금강|갈고리|정수리/.test(n))return '문양과 매듭';
        if(/가드|코등이|뿔|장식못/.test(n))return '코등이와 장식';
        if(/자루|감개|손잡이|폼멜|금속 띠|봉미/.test(n))return '손잡이';
        return '검신과 날';
    }
    if(/manual$|selection_book/.test(key)){
        if(/문장|낙관|서예|표제|문양/.test(n))return '표제와 문장';
        return /제본|책등/.test(n)?'제본':'표지와 내지';
    }
    if(/화로|불꽃|솥|화구/.test(n))return /화구|불꽃/.test(n)?'화구':'화로와 다리';
    if(/상표|약방|광택/.test(n))return '문양과 장식';
    if(/병목|마개/.test(n))return '병목과 마개';
    if(/약병|병 어깨|유리 바닥|결정 주축|단약|선단|주물|독낭|앞 장식/.test(n))return '본체';
    if(/자루|손잡이|감개|폼멜|코등이|가드|띠|봉미|매듭|술$|목줄|고리|병목|병 어깨|마개/.test(n))return '손잡이와 연결부';
    if(/갑판|손목|검신|혈조|칼등|날|도신|검끝|도끝|금제|창끝|봉두|창봉|독액|침$|촉$|가죽|암기통|검맥|장침|마디|엄지/.test(n))return '타격부';
    if(/깃|소매|어깨|자락|바짓단|신목|바닥|몸체|몸판|밑창|발목|발등|코끝|무릎|귀 덮개|관모|받침|꼭지|주축|표지|종이|책등|피지|기단|화로 발|두루마리|기둥|입술|찻잔|묶음|바탕|그릇|비석|솥|덧자락|과육|줄기|갓|뿌리|결정면|표피|덮개|모서리/.test(n))return '본체';
    if(/금테|옥|문양|문장|광택|금사|꽃|자수|낙인|장식|인주|먹|주문|테두리|날개|각인|장석|광맥|보화|옥장|마개|법진|문자|약방|상표|열매|광택|반사광|자침|염주|심지|심장|서예/.test(n))return '문양과 장식';
    return '세부 파츠';
}
function near(a,b){return a.length===b.length && b.every((n,i)=>Math.abs(a[i]-n)<.00011)}
function verify(model){
    const list=new Map(Cube.all.map(c=>[c.name,c]));
    requireValue(list.size===model.elements.length,'count');
    for(let e of model.elements){
        let c=list.get(e.name);
        requireValue(c && near(c.from,e.from)&&near(c.to,e.to),'geometry '+e.name);
        if(e.rotation)requireValue(near(c.origin,e.rotation.origin)&&Math.abs(c.rotation['xyz'.indexOf(e.rotation.axis)]-e.rotation.angle)<.0001,'pivot '+e.name);
        for(const [side,f] of Object.entries(e.faces)){
            requireValue(near(c.faces[side].uv,f.uv)&&c.faces[side].getTexture()===Texture.all[0],'uv '+e.name+' '+side);
        }
    }
    for(const [view,t] of Object.entries(model.display)){
        const slot=Project.display_settings[view]||{rotation:[0,0,0],translation:[0,0,0],scale:[1,1,1]};
        requireValue(near(slot.rotation,t.rotation)&&near(slot.translation,t.translation)&&near(slot.scale,t.scale),'display '+view);
    }
}
async function closeProject(){
    Project.saved=true;
    await Project.close(true);
}
async function test({key,data,src}){
    result.current=key;
    newProject(Formats.java_block);
    Codecs.java_block.parse(structuredClone(data),key+'.json');
    Project.name=key;
    requireValue(Project.java_block_version==='1.9.0','Java 1.9–1.21.5 preset missing');
    const tex=Texture.all[0];
    requireValue(Texture.all.length===1 && tex.name===key+'.png' && tex.namespace==='wuxia_rpg' &&
        tex.folder===data.textures[0].split(':')[1].split('/')[0],'texture reference');
    tex.fromDataURL(src);
    await ready(tex);
    verify(data);
    let groups=new Map();
    for(const c of Cube.all.slice()){
        let label=category(c.name,key);
        if(!groups.has(label))groups.set(label,new Group({name:label,origin:[8,8,8]}).init());
        c.addTo(groups.get(label));
    }
    let native=JSON.parse(Codecs.project.compile({bitmaps:true,absolute_paths:false}));
    requireValue(native.textures[0].source.startsWith('data:image/png;base64,'),'not embedded');
    native.textures[0].source=src;
    await closeProject();
    Codecs.project.load(structuredClone(native),{path:key+'.bbmodel'});
    await ready(Texture.all[0]);
    verify(data);
    requireValue(Project.java_block_version==='1.9.0','wrong preset');
    const exp=Codecs.java_block.compile({raw:true});
    requireValue(exp.elements.length===data.elements.length,'re-export count');
    requireValue(exp.textures['0']===data.textures['0'],'texture path '+JSON.stringify(exp.textures));
    requireValue(exp.format_version==='1.9.0','Java preset changed');
    requireValue(Group.all.length===groups.size,'groups missing after saving');
    for(const e of data.elements){
        let c=exp.elements.find(q=>near(q.from,e.from)&&near(q.to,e.to)&&
            (q.rotation?.angle||0)===(e.rotation?.angle||0)&&(q.rotation?.axis||'z')===(e.rotation?.axis||'z'));
        requireValue(c,'re-export coordinates '+e.name);
        if(e.rotation)requireValue(near(c.rotation.origin,e.rotation.origin),'re-export pivot '+e.name);
        for(const [side,f] of Object.entries(e.faces))
            requireValue(c.faces[side].texture==='#0'&&near(c.faces[side].uv,f.uv),'re-export face '+e.name);
    }
    result.projects[key]=native;
    result.tested++;
    result.cubes+=Cube.all.length;
    await closeProject();
}
window.addEventListener('load',async()=>{
try{
    const all=await (await fetch('/__key__-items')).json();
    await wait(1250);
    // Wait for the IndexedDB transaction used by Project.close even in virtual time.
    if(window.AutoBackup && !AutoBackup.db){
        await new Promise((resolve,reject)=>{
            const req=indexedDB.open("auto_backups");
            req.onsuccess=()=>{req.result.close();resolve()};
            req.onerror=()=>reject(req.error);
        });
    }
    result.rigs={};
    for(const {key,data,motion} of await (await fetch('/__key__-rigs')).json()){
        const bones=data['minecraft:geometry'][0].bones;
        newProject(Formats.bedrock);
        Codecs.bedrock.parse(data,key+'.geo.json');
        await wait(100);
        for(const b of bones)requireValue(Group.all.some(g=>g.name===b.name),'missing bone '+b.name);
        Animator.loadFile({path:key+'.animation.json',name:key+'.animation.json',content:JSON.stringify(motion)});
        await wait(100);
        const clips=Animation.all;
        requireValue(clips.length===Object.keys(motion.animations).length,'clips '+clips.length);
        for(const a of clips){
            const wrist=Object.values(a.animators).find(t=>t.name==='right_item');
            requireValue(wrist&&wrist.rotation.length>=3&&wrist.rotation.every(k=>k.interpolation==='catmullrom'),'wrist '+a.name);
        }
        result.rigs[key]=[Group.all.length,clips.length];
        await closeProject();
    }
    for(const entry of all)await test(entry);
}catch(e){
    result.failure=String(e.stack||e).slice(0,900);
    result.info=[Texture.all[0]?.error,Texture.all[0]?.width,Texture.all[0]?.height,Project?.java_block_version];
}
result.errors=window.ErrorLog.slice(0,3);
await fetch('/__key__-result',{method:'POST',body:JSON.stringify(result)});
});
