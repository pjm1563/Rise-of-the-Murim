package kr.wuxia.client;

import kr.wuxia.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.text.Text;
import static kr.wuxia.client.Options.*;
import static kr.wuxia.client.WuxiaClient.*;
import static kr.wuxia.client.Ink.*;

public final class ScrollHud {
    static final int[] width={154,82,96,54},height={84,103,30,22};
    static final int[] x=new int[4],y=new int[4],w=new int[4],h=new int[4];
    static final int[] anchorX=new int[4],anchorY=new int[4];
    static final float[] bars=new float[4],ghost=new float[4];
    static long combat,parry,last,pulse,level;
    static int stage,rank=-1,delay;
    static final int[] dots={0xffe65541,0xff7cdbc4,0xffffcd6b,0xffbc9ddb};
    static void reset(){combat=parry=last=pulse=level=0;rank=-1;stage=delay=0;}
    static void motion(int k){
        long now=System.currentTimeMillis();
        if(k==Wire.Motion.PARRY)parry=now;
        if(k>=60&&k<90)stage=(k-60)%3+1;
        if(k!=Wire.Motion.DRINK&&k!=Wire.Motion.READ)combat=now;
    }
    public static boolean customHealth(){
        var c=MinecraftClient.getInstance();
        return snapshot!=null&&!cfg.restoreVanilla&&cfg.widgets[0].visible&&c.currentScreen==null&&c.player!=null&&
            c.player.getAbsorptionAmount()==0&&!c.player.hasStatusEffect(net.minecraft.entity.effect.StatusEffects.POISON)&&
            !c.player.hasStatusEffect(net.minecraft.entity.effect.StatusEffects.WITHER);
    }
    static void draw(DrawContext d,MinecraftClient c,int space,boolean edit){
        var p=c.player;
        if(snapshot==null||p==null)return;
        var f=c.textRenderer;int sw=d.getScaledWindowWidth(),sh=d.getScaledWindowHeight();
        long now=System.currentTimeMillis();
        float dt=last==0||cfg.still?1:Math.min(1,(now-last)/1000f);
        last=now;
        var grip=Grip.of(p.getMainHandStack());
        int r=Profile.rank(snapshot.xp());
        if(rank!=-1&&r>rank)level=now;
        rank=r;
        if(cooldown>0)delay=Math.max(delay,cooldown);
        else if(delay>0){delay=0;pulse=now;}
        for(int i=0;i<4;i++){
            var a=cfg.widgets[i];
            float scale=Math.min(cfg.globalHudScale*a.scale,Math.min((sw-4f)/width[i],(sh-4f)/height[i]));
            if(i==0||i==1)scale=Math.min(scale,sw*.475f/width[i]);
            w[i]=Math.round(width[i]*scale);h[i]=Math.round(height[i]*scale);
            int u=i==0?5:i==1?sw-w[i]-5:(sw-w[i])/2;
            int v=i==0?5:i==1?5+space:i==2?sh-h[i]-(p.isCreative()?29:61):(sh-h[i])/2;
            anchorX[i]=u;anchorY[i]=v;
            x[i]=Math.clamp(u+a.x,1,sw-w[i]-1);y[i]=Math.clamp(v+a.y,1,sh-h[i]-1);
            if(!edit&&(!a.visible||i==3&&(grip==null||now-combat>2100)||i==2&&cfg.combatOnly&&now-combat>4300))continue;
            d.getMatrices().push();
            d.getMatrices().translate(x[i],y[i],0);
            d.getMatrices().scale(scale,scale,1);
            if(a.opacity<1)d.setShaderColor(1,1,1,a.opacity);
            try{
                if(i==0){
                    var s=snapshot;int sect=s.sect();
                    panel(d,0,0,154,22,cfg.ornaments&&rank>=4?5:1);
                    sprite(d,5,3,96+16*(cfg.ornaments?rank:0),48,16,16);
                    d.drawTextWithShadow(f,TrainingScreen.RANK[rank],25,7,GOLD);
                    var sectName=f.trimToWidth(Wuxia.SECTS[sect],68);
                    d.drawTextWithShadow(f,sectName,146-f.getWidth(sectName),7,PAPER);
                    panel(d,2,21,150,55,0);
                    gauge(d,c,0,p.getHealth(),p.getMaxHealth(),dt,now);
                    gauge(d,c,1,s.qi(),s.max(),dt,now);
                    gauge(d,c,2,p.getHungerManager().getFoodLevel(),20,dt,now);
                    gauge(d,c,3,s.spirit(),s.spiritMax(),dt,now);
                    var j=Journal.Job.byId(ledger.active());
                    if(j!=null)d.drawTextWithShadow(f,j.title+"  "+ledger.count()+"/"+j.target,6,78,GOLD);
                }else if(i==1){
                    atlas.compass(d,c);
                }else if(i==2){
                    for(int n=0;n<3;n++){
                        int aId=n==0?7:Arts.at(snapshot.slots(),n-1),l=n*32;
                        var art=Arts.get(aId);
                        boolean learned=n==0?(snapshot.books()&(1L<<7))!=0:art!=null;
                        boolean low=n==0?snapshot.qi()<18:art!=null&&(art.school()==5?snapshot.spirit():snapshot.qi())<art.cost();
                        boolean flash=!cfg.noFlash&&!cfg.still&&now-pulse<330;
                        panel(d,l,2,27,27,!learned?7:low?3:flash?2:5);
                        int icon=n==0?(grip==null?3:grip.ordinal()):aId;
                        if(learned)sprite(d,l+5,8,(icon%16)*16,144+(icon/16)*16,16,16);
                        else sprite(d,l+5,8,96,48,16,16);
                        if(cooldown>0&&learned){
                            d.fill(l+3,25-cooldown*20/Math.max(1,delay),l+24,25,0xc4191513);
                            d.drawCenteredTextWithShadow(f,String.valueOf((cooldown+19)/20),l+13,14,PAPER);
                        }
                        String k=f.trimToWidth((n==0?palm:n==1?first:second).getBoundKeyLocalizedText().getString(),11);
                        d.fill(l+27-f.getWidth(k),0,l+30,10,0xffe9dcc0);
                        d.drawText(f,k,l+29-f.getWidth(k),1,0xff4b251a,false);
                        if(n==0&&grip==Grip.STAR)d.drawTextWithShadow(f,""+(p.getMainHandStack().getMaxDamage()-p.getMainHandStack().getDamage()),l,21,GOLD);
                    }
                }else{
                    int color=now-parry<330&&!cfg.noFlash?GOLD:JADE;
                    for(int n=0;n<3;n++)d.fill(1+4*n,10-n,4+4*n,13-n,n<stage?color:BRASS);
                    d.drawTextWithShadow(f,move==0?"◇":""+((move+19)/20),42,7,move==0?color:MUTED);
                }
            }finally{if(a.opacity<1)d.setShaderColor(1,1,1,1);d.getMatrices().pop();}
        }
        if(cfg.breakthrough&&now-level<1650)d.drawCenteredTextWithShadow(f,TrainingScreen.RANK[rank]+"  ✦",sw/2,sh/4,GOLD);
    }
    static void gauge(DrawContext d,MinecraftClient c,int n,float value,float max,float dt,long time){
        int top=25+12*n;
        float v=Math.clamp(value/Math.max(1,max),0,1);
        bars[n]=MathHelper.lerp(Math.min(1,dt*11),bars[n],v);
        ghost[n]=Math.max(bars[n],ghost[n]-dt*1.9f);
        int size=Math.round(bars[n]*79);
        cut(d,6,top-1,12,12,97+n*16,32,16,16);
        d.fill(21,top+1,101,top+9,INK);
        d.fill(21,top+2,21+Math.round(ghost[n]*79),top+8,0xff956759);
        if(size>0){
            for(int j=0;j<8;j++){
                int length=size-(j==0||j==7?3:j%2);
                if(length>0)sprite(d,21,top+1+j,0,32+n*8+j,length,1);
            }
            if(!cfg.still&&n==1){
                int a=(int)(time/54%size);
                d.fill(21+a,top+3,22+a,top+5,PAPER);
            }
        }
        if(v<.3f)d.drawTextWithShadow(c.textRenderer,"!",18,top,0xffff8268);
        if(n==0&&v<.1f)for(int j=0;j<5;j++)d.fill(23+j,top+j,25+j,top+2+j,RED);
        String number=(int)Math.ceil(value)+"/"+(int)Math.ceil(max);
        d.drawTextWithShadow(c.textRenderer,number,146-c.textRenderer.getWidth(number),top+1,cfg.contrast?0xffffffff:dots[n]);
    }
}
