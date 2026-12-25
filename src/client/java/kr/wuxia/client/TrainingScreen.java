package kr.wuxia.client;

import kr.wuxia.Profile;
import kr.wuxia.Wire;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import static kr.wuxia.client.WuxiaClient.*;

class TrainingScreen extends Screen {
    static final String[] RANK={"입문","삼류","이류","일류","절정","화경"};
    static final String[] SCHOOL={"","검법","도법","권법","암기"};
    static final String[] SECT={"무소속","화산파","마교","소림사","당가"};
    static final String[] NAME={"파쇄","순환","신법"};
    static final String[] EFFECT={"공격 피해 +0.75","초당 내공 +1","축지 비용 −2"};
    static final int GOLD=0xffffd58b,JADE=0xff7de4c5,INK=0xff101d25;
    final ButtonWidget[] buttons=new ButtonWidget[3];
    final String[] levels=new String[3];
    int x,y,progress;
    String school,rank,vitals,xp,points;
    Wire.Hud seen;
    float health,maxHealth;
    TrainingScreen(){super(Text.literal("수련 기록"));}
    @Override protected void init(){
        x=(width-300)/2;y=(height-204)/2;
        for(int i=0;i<3;i++){
            int branch=i;
            buttons[i]=addDrawableChild(ButtonWidget.builder(Text.literal("강화"),b->send(11+branch))
                .dimensions(x+235,y+91+27*i,52,20).build());
        }
        seen=null;tick();
    }
    @Override public void tick(){
        var v=snapshot;
        if(v==null||v.school()==0){close();return;}
        if(client.player==null){close();return;}
        update(v,client.player.getHealth(),client.player.getMaxHealth());
    }
    void update(Wire.Hud v,float hp,float max){
        if(v==seen&&health==hp&&maxHealth==max)return;
        seen=v;health=hp;maxHealth=max;
        int r=Profile.rank(v.xp()),left=Profile.points(v.xp(),v.skills()),start=Profile.threshold(r);
        int next=Profile.threshold(Math.min(r+1,5));
        school=SECT[v.sect()]+"  /  "+SCHOOL[v.school()];
        rank=RANK[r]+"  ·  숙련 "+v.xp();
        xp=r==5?"최고 경지":RANK[r+1]+"까지 "+(next-v.xp());
        vitals="체력 "+Math.ceil(hp*10)/10+" / "+Math.round(max)+"    내공 "+v.qi()+" / "+v.max()+"    축지 "+Profile.dashCost(v.skills());
        progress=r==5?274:274*(v.xp()-start)/(next-start);
        points="남은 수련점  "+left;
        for(int i=0;i<3;i++){
            int level=Profile.tier(v.skills(),i);
            levels[i]=level+" / 2";
            buttons[i].active=left>0&&level<2;
            buttons[i].setMessage(Text.literal(level==2?"완성":"강화"));
        }
    }
    void line(DrawContext d,String s,int dx,int dy,int color){
        d.drawTextWithShadow(textRenderer,s,x+dx,y+dy,color);
    }
    void right(DrawContext d,String s,int dy,int color){line(d,s,287-textRenderer.getWidth(s),dy,color);}
    @Override public void renderBackground(DrawContext d,int mx,int my,float delta){
        d.fill(0,0,width,height,0xb0071016);
        d.fill(x,y,x+300,y+204,0xff997e51);
        d.fill(x+1,y+1,x+299,y+203,INK);
        d.fill(x+4,y+4,x+296,y+26,0xff203941);
        line(d,"◆  수련 기록",13,11,GOLD);right(d,school,11,JADE);
        line(d,rank,13,33,GOLD);right(d,xp,33,0xffd6e7df);
        d.fill(x+13,y+47,x+287,y+51,0xff36505a);
        d.fill(x+13,y+47,x+13+progress,y+51,JADE);
        line(d,vitals,13,57,0xffe7f6f1);
        line(d,"무공 강화",13,76,GOLD);right(d,points,76,JADE);
        for(int i=0;i<3;i++){
            int row=89+27*i;
            d.fill(x+9,y+row,x+291,y+row+24,0xff1c3039);
            d.fill(x+9,y+row,x+11,y+row+24,Profile.tier(seen.skills(),i)>0?JADE:0xff47606a);
            line(d,NAME[i],17,row+8,GOLD);line(d,levels[i],57,row+8,JADE);
            line(d,EFFECT[i],100,row+8,0xfff0efe7);
        }
        line(d,"단계당 1점 소모  ·  강화 후에는 되돌릴 수 없습니다.",13,179,0xffb2c6ca);
        right(d,"Esc 닫기",191,0xff819fa7);
    }
    @Override public boolean keyPressed(int key,int scan,int modifiers){
        if(training.matchesKey(key,scan)){close();return true;}
        return super.keyPressed(key,scan,modifiers);
    }
    @Override public boolean shouldPause(){return false;}
}
