package kr.wuxia.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

/** Lacquer frame, brass corners and a two-pass mountain frieze in GUI pixels. */
final class Ink {
    static final int INK=0xff101c21,GOLD=0xffffd995,JADE=0xff88e5c6,PAPER=0xfff4ead3,
        MUTED=0xffa3b9b3,BRASS=0xff977040,VIOLET=0xffcebcff,RED=0xffa93c31;
    static void frame(DrawContext d,int x,int y,int w,int h){
        d.fill(x+2,y+3,x+w+2,y+h+3,0x77000000);
        d.fill(x,y,x+w,y+h,BRASS);
        d.fill(x+1,y+1,x+w-1,y+h-1,0xf4111e23);
        for(int i:new int[]{x,x+w-7})for(int j:new int[]{y,y+h-7}){
            d.fill(i,j,i+7,j+7,GOLD);d.fill(i+1,j+1,i+6,j+6,INK);d.fill(i+2,j+2,i+5,j+5,BRASS);
        }
    }
    static void mountain(DrawContext d,int x,int y){
        d.fillGradient(x,y,x+296,y+31,0xff254951,0xff6c8376);
        for(int j=-9;j<=9;j++){
            int r=(int)Math.round(Math.sqrt(85-j*j));
            d.fill(x+192-r,y+14+j,x+193+r,y+15+j,0xffe8ba78);
        }
        for(int layer=0;layer<2;layer++)for(int i=0;i<148;i++){
            double a=i*.109+layer*2.4;
            int h=(int)(11-5*layer+5*Math.sin(a)+3*Math.sin(a*2.7)+1.6*Math.cos(a*6));
            d.fill(x+2*i,y+31-Math.max(1,h),x+2*i+2,y+31,layer==0?0xff395858:0xff182f34);
        }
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
    static class Button extends ButtonWidget {
        boolean selected;
        Button(int x,int y,int w,int h,String name,Runnable action){
            super(x,y,w,h,Text.literal(name),b->action.run(),DEFAULT_NARRATION_SUPPLIER);
        }
        @Override protected void renderWidget(DrawContext d,int mx,int my,float delta){
            int x=getX(),y=getY(),w=getWidth(),h=getHeight();
            boolean hot=active&&isHovered();
            d.fill(x,y,x+w,y+h,hot||isFocused()?GOLD:selected?BRASS:0xff395252);
            d.fill(x+1,y+1,x+w-1,y+h-1,selected?0xff86372c:hot?0xff315555:0xff1b3338);
            var font=MinecraftClient.getInstance().textRenderer;
            d.drawCenteredTextWithShadow(font,font.trimToWidth(getMessage().getString(),w-4),x+w/2,y+(h-8)/2,
                selected||hot?GOLD:active?PAPER:0xff869998);
        }
    }
}
