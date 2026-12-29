package kr.wuxia.client;

import kr.wuxia.*;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import static kr.wuxia.client.WuxiaClient.*;
import static kr.wuxia.client.Ink.*;

class TrainingScreen extends Screen {
    static final String[] RANK={"입문","삼류","이류","일류","절정","화경"};
    static final String[] SCHOOL={"미선택","검법","도법","권법","암기","부적술"};
    static final String[] TABS={"수련 기록","무공 · 심법","문파 · 장비","체질 · 기연","의뢰 · 숙련"};
    static final String[] NAMES={"파쇄","순환","신법"};
    static final String[] EFFECTS={"피해 +0.75","초당 내공 +1","축지 비용 −2"};
    static final String[] SITES={"영산","절벽 끝","수련 동굴"};
    static final String[] BOONS={"영력 상한 +20","낙엽보","초당 내공 +1"};
    static final String[] ARMOR={"머리","상의","하의","신발","보조"};
    final Button[] buttons=new Button[3];
    int x,y,progress,page,selection=14,pair;
    Wire.Hud seen;
    Wire.Ledger last;
    int offer=1;
    private long opened=System.currentTimeMillis(),closing;
    @Override public void render(DrawContext d,int mx,int my,float delta){
        long time=System.currentTimeMillis();
        if(closing!=0&&time-closing>180){super.close();return;}
        float f=Options.cfg.still?1f:closing==0?Math.min(1,(time-opened)/270f):Math.max(0,1-(time-closing)/180f);
        if(f<1){
            int half=Math.max(1,(int)(160*f));
            d.enableScissor(width/2-half,0,width/2+half,height);
        }
        try{super.render(d,mx,my,delta);}finally{if(f<1)d.disableScissor();}
    }
    @Override public void close(){
        if(Options.cfg.still||snapshot==null||client.player==null){super.close();return;}
        if(closing==0){closing=System.currentTimeMillis();tone(.74f);}
    }
    float health,maxHealth;
    TrainingScreen(){this(0);}
    TrainingScreen(int tab){super(Text.literal("강호록"));page=tab;}
    Button button(int dx,int dy,int w,int h,String title,Runnable click){
        return addDrawableChild(new Button(x+dx,y+dy,w,h,title,click));
    }
    void switchPage(int tab){page=tab;rebuild();}
    @Override protected void init(){
        x=(width-308)/2;y=(height-222)/2;seen=null;tick();
    }
    @Override public void tick(){
        if(snapshot==null||client.player==null){close();return;}
        if(snapshot.school()==0&&snapshot.choices()==0){client.setScreen(new Choose());return;}
        update(snapshot,client.player.getHealth(),client.player.getMaxHealth());
    }
    void update(Wire.Hud v,float hp,float max){
        health=hp;maxHealth=max;
        if(v==seen&&last==ledger)return;
        boolean changedLedger=last!=ledger;
        if(changedLedger&&ledger.active()!=0&&(last==null||last.active()!=ledger.active()))offer=ledger.active();
        last=ledger;
        int r=Profile.rank(v.xp()),base=Profile.threshold(r);
        progress=r==5?276:276*(v.xp()-base)/(Profile.threshold(r+1)-base);
        boolean changed=changedLedger||seen==null||seen.sect()!=v.sect()||seen.skills()!=v.skills()||
            seen.books()!=v.books()||seen.slots()!=v.slots()||seen.choices()!=v.choices()||
            seen.traits()!=v.traits()||seen.blessings()!=v.blessings()||Profile.rank(seen.xp())!=r;
        seen=v;
        if(changed)rebuild();
    }
    void rebuild(){
        clearChildren();
        for(int i=0;i<TABS.length;i++){
            int tab=i;
            var b=button(10+i*58,40,56,18,TABS[i],()->switchPage(tab));
            b.selected=page==i;b.active=seen.school()!=0||tab==3;
        }
        button(278,11,18,18,"⚙",()->client.setScreen(new Options(this)));
        switch(page){
            case 0 -> {
                for(int i=0;i<3;i++){
                    int n=i;int level=Profile.tier(seen.skills(),i);
                    buttons[i]=button(235,112+26*i,56,20,level==2?"완성":"강화 +",()->send(11+n));
                    buttons[i].active=level<2&&Profile.points(seen.xp(),seen.skills())>0;
                }
            }
            case 1 -> arts();
            case 2 -> equipment();
            case 3 -> destiny();
            case 4 -> board();
        }
    }
    boolean learned(int id){return (seen.books()&(1L<<id))!=0;}
    boolean ready(int id){return Arts.unlocked(id,seen.school(),seen.sect(),seen.books());}
    void node(int id,int dx,int dy){
        var b=button(dx,dy,67,19,(ready(id)?"":"· ")+Arts.get(id).name(),()->{selection=id;rebuild();});
        b.selected=selection==id;
    }
    void arts(){
        int branch=seen.school()==5?0:seen.school()+9;
        int secret=seen.sect()==0?0:Arts.secret(seen.sect());
        if(branch!=0)node(branch,12,87);
        if(seen.school()==4)node(35,12,109);
        if(secret!=0){node(secret,91,87);node(secret+1,91,111);}
        node(14,12,139);node(15,91,139);node(8,12,164);node(9,91,164);
        for(int i=0;i<3;i++){
            int slot=i,id=Arts.at(seen.slots(),i);
            String key=i==2?"심법":(i==0?first:second).getBoundKeyLocalizedText().getString();
            var b=button(170,126+21*i,126,18,key+"  "+(id==0?"비어 있음":Arts.get(id).name()),
                ()->send(selection>=36&&id!=selection?236+6*slot+selection-36:32+36*slot+(id==selection?0:selection)));
            b.selected=id==selection;
            b.active=ready(selection)&&Arts.passive(selection)==(i==2);
        }
    }
    void equipment(){
        if(client.player==null)return;
        for(int i=0;i<5;i++){
            int slot=i==4?45:5+i;
            button(227,69+i*20,68,18,ARMOR[i]+" 교체",()->{
                var p=client.player;
                if(p==null||p.currentScreenHandler!=p.playerScreenHandler||client.interactionManager==null)return;
                client.interactionManager.clickSlot(p.playerScreenHandler.syncId,slot,p.getInventory().selectedSlot,SlotActionType.SWAP,p);
            });
        }
        button(162,172,133,18,"주무기 순환",()->send(10));
        if(seen.sect()==0&&client.player.isCreative()){
            int i=0;
            for(int n=1;n<Wuxia.SECTS.length;n++){
                if(Wuxia.lineage(n)!=seen.school())continue;
                int sect=n;
                button(12+i%2*73,140+i/2*21,71,19,Wuxia.SECTS[sect],()->send(19+sect));
                i++;
            }
        }
    }
    void destiny(){
        int mask=seen.choices()!=0?seen.choices():seen.traits();
        if(mask==0)button(18,100,164,21,"뽑기권 5장 사용",()->send(204));
        for(int i=0,row=0;i<8;i++)if((mask&(1<<i))!=0){
            int bit=1<<i;
            var b=button(13,84+21*row++,171,18,Profile.TRAITS[i]+"  ·  "+Profile.BENEFITS[i],()->{
                if((pair&bit)!=0||Integer.bitCount(pair)<2)pair^=bit;
                rebuild();
            });
            b.selected=((pair|seen.traits())&bit)!=0;
            b.active=seen.choices()!=0;
        }
        if(seen.choices()!=0){
            button(13,192,171,18,"두 체질 확정 · 변경 불가",()->{
                int a=Integer.numberOfTrailingZeros(pair),b=31-Integer.numberOfLeadingZeros(pair);
                send(140+8*a+b);
            }).active=Integer.bitCount(pair)==2;
        }
        for(int i=0;i<3;i++){
            int index=i;
            var b=button(200,84+41*i,94,18,SITES[i]+((seen.blessings()&(1<<i))==0?" 탐색":"  ◆"),()->send(206+index));
            b.selected=(seen.blessings()&(1<<i))!=0;
        }
    }
    void line(DrawContext d,String s,int dx,int dy,int color){
        if(dy>=59){
            int ink=color==GOLD?0xff882d20:color==JADE?0xff185145:color==VIOLET?0xff4a3269:color==MUTED?0xff624c37:0xff251c14;
            if(page==0&&dy>=110&&dy<=190)d.drawTextWithShadow(textRenderer,s,x+dx,y+dy,color);
            else d.drawText(textRenderer,s,x+dx,y+dy,ink,false);
        }else d.drawTextWithShadow(textRenderer,s,x+dx,y+dy,color);
    }
    void right(DrawContext d,String s,int dy,int color){line(d,s,292-textRenderer.getWidth(s),dy,color);}
    @Override public void renderBackground(DrawContext d,int mx,int my,float delta){
        if(seen==null)return;
        d.fill(0,0,width,height,0xac071015);
        panel(d,x,y,308,222,4);mountain(d,x+6,y+5);
        panel(d,x-3,y+2,9,218,1);panel(d,x+302,y+2,9,218,1);
        d.fill(x+15,y+10,x+33,y+30,RED);
        line(d,"武",19,16,GOLD);
        line(d,client.player==null?"강 호 록":textRenderer.trimToWidth(client.player.getName().getString(),74),42,16,PAPER);
        sprite(d,x+124,y+11,96+16*Profile.rank(seen.xp()),48,16,16);
        line(d,textRenderer.trimToWidth(RANK[Profile.rank(seen.xp())]+" · "+Wuxia.SECTS[seen.sect()]+" · "+SCHOOL[seen.school()],127),145,16,PAPER);
        switch(page){
            case 0 -> trainingPage(d);
            case 1 -> artsPage(d);
            case 2 -> gearPage(d,mx,my);
            case 4 -> boardPage(d);
            case 3 -> {
                line(d,seen.traits()!=0?"타고난 체질":seen.choices()!=0?"체질 선택    "+Integer.bitCount(pair)+" / 2":"운명 개척",15,68,GOLD);
                if((seen.choices()|seen.traits())==0)line(d,"다섯 후보 중 두 체질을 고릅니다.",15,132,PAPER);
                line(d,"기연 비석",201,68,GOLD);
                for(int i=0;i<3;i++)line(d,BOONS[i],202,106+41*i,(seen.blessings()&(1<<i))!=0?JADE:MUTED);
                d.fill(x+191,y+67,x+192,y+209,BRASS);
            }
        }
    }
    void board(){
        int group=(offer-1)/5;
        int total=(Journal.JOBS.length+4)/5;
        button(13,66,23,15,"◀",()->{offer=1+5*Math.floorMod(group-1,total);rebuild();});
        button(85,66,23,15,"▶",()->{offer=1+5*((group+1)%total);rebuild();});
        for(var j:Journal.JOBS){
            int id=j.id();
            if((id-1)/5!=group)continue;
            String mark=ledger.active()==id?"◆ ":(ledger.lock()&(1<<(id-1)))!=0?"· ":"";
            var pick=button(13,83+(id-1)%5*18,95,17,mark+j.title,()->{offer=id;rebuild();});
            pick.selected=offer==id;
        }
        var job=Journal.Job.byId(offer);
        boolean active=ledger.active()==offer,done=active&&ledger.count()>=job.target;
        boolean locked=(ledger.lock()&(1<<(offer-1)))!=0;
        String action=done?"claim":active?"cancel":"take";
        String title=done?"보상 받기":active?"의뢰 포기":locked?"재수락 대기 중":ledger.active()>0?"다른 의뢰 진행 중":"의뢰 수락";
        int id=offer;
        button(120,150,171,19,title,()->client.player.networkHandler.sendChatCommand("murim quest "+action+" "+id))
            .active=active||!locked&&ledger.active()==0;
    }
    void boardPage(DrawContext d){
        var j=Journal.Job.byId(offer);
        int done=ledger.active()==offer?ledger.count():0;
        line(d,((offer-1)/5+1)+" / "+((Journal.JOBS.length+4)/5),47,69,MUTED);
        line(d,j.title,121,70,GOLD);right(d,done+" / "+j.target,70,JADE);
        line(d,textRenderer.trimToWidth(j==Journal.Job.FOCUS?WuxiaClient.rest.getBoundKeyLocalizedText().getString()+" · "+j.goal:j.goal,171),121,86,PAPER);
        bar(d,x+121,y+100,170,done,j.target,0xff52b79f);
        var reward=Gear.item(j.item).getDefaultStack();
        d.drawItem(reward,x+121,y+111);
        line(d,reward.getName().getString()+" ×"+j.amount,142,116,GOLD);
        line(d,"숙련 +"+j.xp+"  공헌 +2  ·  하루 1회",121,134,MUTED);
        d.fill(x+14,y+176,x+294,y+177,BRASS);
        if(ledger.weapon().isEmpty()){line(d,"병기를 들면 무기별 숙련도가 표시됩니다.",16,191,MUTED);return;}
        int value=ledger.mastery(),level=Journal.rank(value);
        var stack=Gear.item(ledger.weapon()).getDefaultStack();
        d.drawItem(stack,x+16,y+184);
        line(d,textRenderer.trimToWidth(stack.getName().getString(),99)+" · "+Journal.RANK[level],38,188,GOLD);
        right(d,value+" / "+Journal.next(value)+"   피해 +"+level*2+"%",188,JADE);
        bar(d,x+17,y+203,274,value,Journal.next(value),0xffc79c55);
    }
    void trainingPage(DrawContext d){
        int r=Profile.rank(seen.xp());
        line(d,RANK[r]+"  ·  숙련 "+seen.xp(),16,68,GOLD);
        right(d,r==5?"최고 경지":RANK[r+1]+"까지 "+(Profile.threshold(r+1)-seen.xp()),68,JADE);
        bar(d,x+16,y+81,276,progress,276,0xff52b79f);
        line(d,"체력 "+(int)Math.ceil(health)+"/"+(int)maxHealth+"   내공 "+seen.qi()+"/"+seen.max()+"   영력 "+seen.spirit()+"/"+seen.spiritMax(),16,94,PAPER);
        for(int i=0;i<3;i++){
            int top=110+26*i;
            d.fill(x+12,y+top,x+296,y+top+24,0xff1a3035);
            int level=Profile.tier(seen.skills(),i);
            line(d,NAMES[i],20,top+8,GOLD);
            for(int j=0;j<2;j++)line(d,j<level?"◆":"◇",60+j*16,top+7,j<level?JADE:MUTED);
            line(d,EFFECTS[i],105,top+8,PAPER);
        }
        line(d,"수련점  "+Profile.points(seen.xp(),seen.skills()),16,198,JADE);
        right(d,"단계당 1점 · 되돌릴 수 없습니다.",198,MUTED);
    }
    void artsPage(DrawContext d){
        boolean base=learned(Arts.foundation(seen.school()));
        line(d,SCHOOL[seen.school()]+" 입문  "+(base?"◆":"◇"),15,67,base?JADE:MUTED);
        d.fill(x+43,y+78,x+44,y+87,BRASS);d.fill(x+43,y+80,x+124,y+81,BRASS);
        d.fill(x+123,y+80,x+124,y+111,BRASS);
        if(seen.school()==5)line(d,"부법",22,92,VIOLET);
        if(seen.sect()==0)line(d,"입문 후 공개",92,93,MUTED);
        if(seen.school()!=4)line(d,"공통 무공과 심법",14,119,GOLD);
        d.fill(x+164,y+65,x+165,y+189,BRASS);
        var a=Arts.get(selection);
        d.drawItem(Gear.item(a.item()).getDefaultStack(),x+171,y+65);
        line(d,textRenderer.trimToWidth(a.name()+(learned(selection)?" "+Manual.NAMES[WuxiaClient.grades[selection]]:""),103),193,70,GOLD);
        int row=85;
        for(var part:textRenderer.wrapLines(Text.literal(a.effect()),126)){
            if(row>=106)break;
            d.drawText(textRenderer,part,x+171,y+row,0xff251c14,false);row+=10;
        }
        String cost=Arts.passive(selection)?"심법 · 상시 적용":(a.school()==5?"영력 ":"내공 ")+a.cost()+" · "+a.cooldown()/20f+"초";
        line(d,ready(selection)?cost:learned(selection)?"입문 비급 필요":"비급 미습득",171,109,ready(selection)?JADE:MUTED);
        line(d,"비급 선택 후 슬롯 클릭 · 같은 비급은 해제",14,199,MUTED);
    }
    void gearPage(DrawContext d,int mx,int my){
        if(client.player==null)return;
        var p=client.player;
        InventoryScreen.drawEntity(d,x+139,y+64,x+199,y+168,40,.06f,mx,my,p);
        line(d,Wuxia.SECTS[seen.sect()],15,69,GOLD);
        line(d,"방어  "+p.getArmor(),15,87,PAPER);
        line(d,"공격  "+Math.round(p.getAttributeValue(net.minecraft.entity.attribute.EntityAttributes.GENERIC_ATTACK_DAMAGE)*10)/10f,15,102,PAPER);
        line(d,"주무기",15,121,JADE);
        d.drawItem(p.getMainHandStack(),x+62,y+116);
        if(seen.sect()==0&&!p.isCreative()){
            line(d,"나침반으로 사부 탐색",15,145,GOLD);
            if(seen.school()!=5)line(d,"잠행 시 다른 문파",15,159,MUTED);
        }else if(seen.sect()!=0){
            int id=Arts.secret(seen.sect());
            line(d,Arts.get(id).name(),15,147,JADE);line(d,Arts.get(id+1).name(),15,162,VIOLET);
        }else line(d,"입문은 한 번만 가능",15,186,GOLD);
        for(int i=0;i<5;i++){
            var slot=p.playerScreenHandler.getSlot(i==4?45:5+i);
            d.fill(x+204,y+69+20*i,x+222,y+87+20*i,0xff344c50);
            d.drawItem(slot.getStack(),x+205,y+70+20*i);
        }
        line(d,"주 손에 장비를 들고 교체 · 빈손으로 해제",14,201,MUTED);
    }
    @Override public boolean keyPressed(int key,int scan,int modifiers){
        if(training.matchesKey(key,scan)){close();return true;}
        return super.keyPressed(key,scan,modifiers);
    }
    @Override public boolean shouldPause(){return false;}
}
