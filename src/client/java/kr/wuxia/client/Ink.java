package kr.wuxia.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

final class Ink {
    static final int INK=0xff101c21,GOLD=0xffffd995,JADE=0xff88e5c6,PAPER=0xfff4ead3,
        MUTED=0xffa3b9b3,BRASS=0xff977040,VIOLET=0xffcebcff,RED=0xffa93c31;
    static final net.minecraft.util.Identifier ATLAS=kr.wuxia.Wuxia.id("textures/gui/jianghu.png");
    static void sprite(DrawContext d,int x,int y,int u,int v,int w,int h){
        d.drawTexture(ATLAS,x,y,u,v,w,h,256,256);
    }
    static void cut(DrawContext d,int x,int y,int w,int h,int u,int v,int a,int b){
        d.drawTexture(ATLAS,x,y,w,h,(float)u,(float)v,a,b,256,256);
    }
    static void panel(DrawContext d,int x,int y,int w,int h,int skin){
        int t=Math.min(6,Math.min(w,h)/2);
        for(int i=0;i<3;i++)for(int j=0;j<3;j++){
            int a=i==1?w-t*2:t,b=j==1?h-t*2:t;
            if(a>0&&b>0)cut(d,x+(i==0?0:i==1?t:w-t),y+(j==0?0:j==1?t:h-t),a,b,
                skin*32+(i==0?0:i==1?6:26),j==0?0:j==1?6:26,i==1?20:6,j==1?20:6);
        }
    }
    static void frame(DrawContext d,int x,int y,int w,int h){
        panel(d,x,y,w,h,0);
    }
    static void mountain(DrawContext d,int x,int y){
        cut(d,x,y,296,31,80,94,168,32);
    }
    static void bar(DrawContext d,int x,int y,int width,int value,int max,int color){
        d.fill(x,y,x+width,y+5,0xff374345);
        int n=Math.clamp((long)width*value/Math.max(1,max),0,width);
        if(n>0){
            d.fill(x,y,x+n,y+5,color);
            d.fill(x,y,x+n,y+1,0x60ffffff);
            d.fill(x,y+4,x+n,y+5,0x55000000);
        }
    }
    static void tone(float pitch){
        var cfg=Options.cfg;
        if(!cfg.quiet&&cfg.volume>0)MinecraftClient.getInstance().getSoundManager().play(
            net.minecraft.client.sound.PositionedSoundInstance.master(kr.wuxia.ModSounds.JADE,pitch,cfg.volume*.45f));
    }
    static class Button extends ButtonWidget {
        boolean selected;
        Button(int x,int y,int w,int h,String name,Runnable action){
            super(x,y,w,h,Text.literal(name),b->{tone(1.16f);action.run();},DEFAULT_NARRATION_SUPPLIER);
        }
        @Override public void playDownSound(net.minecraft.client.sound.SoundManager soundManager){}
        @Override protected void renderWidget(DrawContext d,int mx,int my,float delta){
            int x=getX(),y=getY(),w=getWidth(),h=getHeight();
            boolean hot=active&&isHovered();
            panel(d,x,y,w,h,!active?7:selected?3:hot||isFocused()?5:1);
            var font=MinecraftClient.getInstance().textRenderer;
            d.drawCenteredTextWithShadow(font,font.trimToWidth(getMessage().getString(),w-4),x+w/2,y+(h-8)/2,
                selected||hot?GOLD:active?PAPER:0xff869998);
        }
    }
}
