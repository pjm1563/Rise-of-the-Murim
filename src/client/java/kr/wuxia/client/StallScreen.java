package kr.wuxia.client;

import java.util.List;
import kr.wuxia.*;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

final class StallScreen extends Screen {
    private final List<Market.Offer> offers;
    private final Ink.Button[] buy=new Ink.Button[7];
    private final ItemStack[] icons=new ItemStack[7];
    private int x,y;
    StallScreen(Wire.Stall stall){
        super(Text.literal(Market.TOWNS[stall.region()]+(stall.forge()?" · 대장간":" · 장터")));
        offers=Market.offers(stall.region(),stall.forge());
    }
    @Override protected void init(){
        x=(width-290)/2;y=(height-224)/2;
        for(int i=0;i<offers.size();i++){
            int row=i;
            icons[i]=Gear.item(offers.get(i).item()).getDefaultStack();
            buy[i]=addDrawableChild(new Ink.Button(x+226,y+43+i*22,49,18,"구매",()->WuxiaClient.send(220+row)));
        }
        tick();
    }
    @Override public void tick(){
        if(client.player==null){close();return;}
        for(int i=0;i<offers.size();i++){
            var offer=offers.get(i);
            buy[i].active=client.player.getInventory().count(Gear.item(offer.currency()))>=offer.price();
        }
    }
    @Override public void renderBackground(DrawContext d,int mx,int my,float delta){
        d.fill(0,0,width,height,0xaf071015);Ink.frame(d,x,y,290,224);
        d.drawTextWithShadow(textRenderer,title,x+15,y+13,Ink.GOLD);
        d.drawTextWithShadow(textRenderer,"가격  /  보유",x+152,y+29,Ink.JADE);
        for(int i=0;i<offers.size();i++){
            var offer=offers.get(i);var currency=Gear.item(offer.currency());
            int top=y+43+i*22,owned=client.player.getInventory().count(currency);
            d.fill(x+11,top,x+222,top+18,i%2==0?0xff1a3235:0xff20383b);
            d.drawItem(icons[i],x+14,top+1);
            d.drawTextWithShadow(textRenderer,textRenderer.trimToWidth(icons[i].getName().getString(),104),x+35,top+5,Ink.PAPER);
            d.drawItem(currency.getDefaultStack(),x+143,top+1);
            d.drawTextWithShadow(textRenderer,offer.price()+" / "+owned,x+164,top+5,buy[i].active?Ink.GOLD:0xffdf9282);
        }
        d.drawTextWithShadow(textRenderer,"상인 근처에서 거래하세요.  ·  Esc 닫기",x+15,y+204,Ink.MUTED);
    }
    @Override public void render(DrawContext d,int mx,int my,float delta){
        super.render(d,mx,my,delta);
        for(int i=0;i<offers.size();i++){
            int top=y+43+i*22;
            if(my>=top&&my<top+18&&mx>=x+12&&mx<x+220)
                d.drawItemTooltip(textRenderer,mx<x+140?icons[i]:Gear.item(offers.get(i).currency()).getDefaultStack(),mx,my);
        }
    }
    @Override public boolean shouldPause(){return false;}
}
