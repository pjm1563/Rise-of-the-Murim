package kr.wuxia.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import static kr.wuxia.client.Options.*;
import static kr.wuxia.client.Ink.*;

final class LayoutEditor extends Screen {
    final Options parent;
    final Layout before=cfg.copy();
    int selected,drag=-1,preset;
    double grabX,grabY;
    void resetLayout(){
        cfg.widgets=new Layout().widgets;
        cfg.globalHudScale=1;
        cfg.combatOnly=false;
        cfg.coords=false;
        cfg.apply();
    }
    LayoutEditor(Options parent){super(Text.translatable("murim.ui.page1"));this.parent=parent;}
    @Override protected void init(){
        int u=width/2-150;
        addDrawableChild(new Button(u,height-22,72,18,tr("preset"+preset),()->{
            preset=(preset+1)%5;
            if(preset==4)cfg=before.copy();else resetLayout();
            if(preset==1){cfg.widgets[1].visible=false;cfg.widgets[2].scale=1.2f;}
            if(preset==2){cfg.widgets[1].scale=1.32f;cfg.combatOnly=true;cfg.coords=true;}
            if(preset==3){for(int i=1;i<4;i++)cfg.widgets[i].visible=false;cfg.widgets[0].scale=.82f;}
            cfg.apply();clearAndInit();
        }));
        addDrawableChild(new Button(u+73,height-22,56,18,tr("reset"),()->cfg.widgets[selected]=new Widget()));
        addDrawableChild(new Button(u+130,height-22,61,18,tr("resetAll"),this::resetLayout));
        addDrawableChild(new Button(u+192,height-22,52,18,tr("cancel"),this::close));
        addDrawableChild(new Button(u+245,height-22,55,18,tr("save"),()->{if(save())client.setScreen(null);}));
    }
    boolean inside(int i,double a,double b){
        return a>=ScrollHud.x[i]&&b>=ScrollHud.y[i]&&a<ScrollHud.x[i]+ScrollHud.w[i]&&b<ScrollHud.y[i]+ScrollHud.h[i];
    }
    @Override public void render(DrawContext d,int mx,int my,float delta){
        d.fill(0,0,width,height,0x69000000);
        d.fill(width/2,0,width/2+1,height,0x8062e5cc);
        d.fill(0,height/2,width,height/2+1,0x8062e5cc);
        ScrollHud.draw(d,client,0,true);
        for(int i=0;i<4;i++){
            int x=ScrollHud.x[i],y=ScrollHud.y[i],w=ScrollHud.w[i],h=ScrollHud.h[i];
            boolean overlap=false;
            for(int j=0;j<4;j++)if(i!=j&&cfg.widgets[j].visible&&x<ScrollHud.x[j]+ScrollHud.w[j]&&ScrollHud.x[j]<x+w&&y<ScrollHud.y[j]+ScrollHud.h[j]&&ScrollHud.y[j]<y+h)overlap=true;
            d.drawBorder(x-1,y-1,w+2,h+2,overlap?0xffff5945:i==selected?GOLD:JADE);
            if(!cfg.widgets[i].visible)d.fill(x,y,x+w,y+h,0x99000000);
        }
        d.drawCenteredTextWithShadow(textRenderer,tr("drag"),width/2,height-37,PAPER);
        super.render(d,mx,my,delta);
    }
    @Override public void renderBackground(DrawContext d,int x,int y,float t){}
    @Override public boolean mouseClicked(double a,double b,int button){
        if(super.mouseClicked(a,b,button))return true;
        for(int i=3;i>=0;i--)if(inside(i,a,b)){
            selected=i;if(button==1)cfg.widgets[i].visible=!cfg.widgets[i].visible;else{drag=i;grabX=a-ScrollHud.x[i];grabY=b-ScrollHud.y[i];}return true;
        }
        return false;
    }
    int snap(int value,int size,int limit){
        if(Math.abs(value+size/2-limit/2)<4)return (limit-size)/2;
        int gap=Math.min(4,(limit-size)/2);
        return Math.clamp(value,gap,limit-size-gap);
    }
    @Override public boolean mouseDragged(double x,double y,int b,double dx,double dy){
        if(drag<0)return false;
        var a=cfg.widgets[drag];
        a.x=snap((int)Math.round(x-grabX),ScrollHud.w[drag],width)-ScrollHud.anchorX[drag];
        a.y=snap((int)Math.round(y-grabY),ScrollHud.h[drag],height)-ScrollHud.anchorY[drag];
        return true;
    }
    @Override public boolean mouseReleased(double a,double b,int button){drag=-1;return super.mouseReleased(a,b,button);}
    @Override public boolean mouseScrolled(double a,double b,double x,double y){
        for(int i=0;i<4;i++)if(inside(i,a,b)){selected=i;break;}
        cfg.widgets[selected].scale+=Math.signum(y)*.1f;cfg.apply();return true;
    }
    @Override public void close(){cfg=before;cfg.apply();client.setScreen(parent);}
    @Override public boolean shouldPause(){return false;}
}
