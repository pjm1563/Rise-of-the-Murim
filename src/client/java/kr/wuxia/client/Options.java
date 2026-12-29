package kr.wuxia.client;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import com.google.gson.*;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import kr.wuxia.effect.MurimEffectRenderer;
import static kr.wuxia.client.Ink.*;

final class Options extends Screen {
    private static final Path FILE=FabricLoader.getInstance().getConfigDir().resolve("wuxia_rpg_client.json");
    static final Gson JSON=new GsonBuilder().setPrettyPrinting().create();
    static boolean hideTimers;
    static class Widget {
        int x,y;
        float scale=1,opacity=1;
        boolean visible=true;
        void clamp(){
            x=Math.clamp(x,-4096,4096);y=Math.clamp(y,-4096,4096);
            if(!Float.isFinite(scale))scale=1;
            if(!Float.isFinite(opacity))opacity=1;
            scale=Math.clamp(scale,.5f,2f);opacity=Math.clamp(opacity,.25f,1f);
        }
    }
    static class Layout {
        int configVersion=1,quality=2,zoom=4;
        float globalHudScale=1,volume=.6f;
        Widget[] widgets={new Widget(),new Widget(),new Widget(),new Widget(),new Widget()};
        boolean restoreVanilla,rotate,coords,clock,quiet,still,contrast,noFlash,combatOnly,showZone=true,ornaments=true,breakthrough=true;
        void apply(){
            if(!Float.isFinite(globalHudScale))globalHudScale=1;
            if(!Float.isFinite(volume))volume=.6f;
            if(widgets==null||widgets.length!=5)widgets=new Layout().widgets;
            for(int i=0;i<5;i++){if(widgets[i]==null)widgets[i]=new Widget();widgets[i].clamp();}
            globalHudScale=Math.clamp(globalHudScale,.5f,2f);volume=Math.clamp(volume,0f,1f);
            zoom=zoom<=2?2:zoom>=8?8:4;quality=Math.clamp(quality,0,2);MurimEffectRenderer.quality=quality;
        }
        Layout copy(){return JSON.fromJson(JSON.toJson(this),Layout.class);}
    }
    static Layout cfg=new Layout();
    static void load(){
        try{
            if(Files.isRegularFile(FILE))cfg=Objects.requireNonNull(JSON.fromJson(Files.readString(FILE),Layout.class));
            else{
                Path old=FILE.resolveSibling("wuxia_rpg.properties");
                if(Files.isRegularFile(old))try(var in=Files.newInputStream(old)){
                    var settings=new Properties();settings.load(in);
                    cfg.widgets[1].visible=!settings.containsKey("hideMap");
                    if(settings.containsKey("large"))cfg.widgets[1].scale=1.35f;
                    if(settings.containsKey("left")){cfg.widgets[1].x=-4096;cfg.widgets[0].y=114;}
                }
            }
            cfg.apply();
        }catch(Exception ex){
            try{if(Files.exists(FILE))Files.copy(FILE,FILE.resolveSibling(FILE.getFileName()+".bad-"+System.currentTimeMillis()));}
            catch(IOException err){System.err.println(err);}
            cfg=new Layout();cfg.apply();save();
        }
    }
    static boolean save(){
        cfg.apply();
        try{
            Path tmp=Files.createTempFile(FILE.getParent(),"wuxia",".tmp");
            Files.writeString(tmp,JSON.toJson(cfg));
            try{Files.move(tmp,FILE,StandardCopyOption.REPLACE_EXISTING,StandardCopyOption.ATOMIC_MOVE);}
            catch(AtomicMoveNotSupportedException ex){Files.move(tmp,FILE,StandardCopyOption.REPLACE_EXISTING);}
            return true;
        }catch(IOException ex){
            System.err.println(ex);
            var p=MinecraftClient.getInstance().player;
            if(p!=null)p.sendMessage(Text.translatable("murim.ui.error"),false);
            return false;
        }
    }
    static String tr(String id){return Text.translatable("murim.ui."+id).getString();}
    private final Screen parent;
    private final Layout original=cfg.copy();
    private int page,widget,offset,x,y,row;
    private KeyBinding binding;
    private String warning="";
    Options(){this(null);}
    Options(Screen parent){super(Text.translatable("murim.ui.title"));this.parent=parent;}
    private Button add(int dx,int dy,int w,String name,Runnable action){
        return addDrawableChild(new Button(x+dx,y+dy,w,18,name,()->{action.run();cfg.apply();if(client.currentScreen==this)clearAndInit();}));
    }
    private void flag(String id,boolean value,Runnable change){
        var b=add(102,34+row++*20,193,tr(id)+"   "+tr(value?"yes":"no"),change);b.selected=value;
    }
    private void scale(String id,float v,Runnable down,Runnable up){
        int top=34+row++*20;
        add(102,top,21,"−",down);
        add(124,top,148,tr(id)+" "+Math.round(v*100)+"%",up);
        add(273,top,22,"+",up);
    }
    private KeyBinding[] keys(){return new KeyBinding[]{WuxiaClient.palm,WuxiaClient.first,WuxiaClient.second,WuxiaClient.rest,
        WuxiaClient.evade,WuxiaClient.dash,WuxiaClient.training,WuxiaClient.settings,WuxiaClient.map,WuxiaClient.heal,WuxiaClient.qi,
        WuxiaClient.quick,WuxiaClient.weapon,WuxiaClient.cycle,client.options.useKey};}
    private void setKey(InputUtil.Key code){
        for(var k:client.options.allKeys)if(k!=binding&&!code.equals(InputUtil.UNKNOWN_KEY)&&k.getBoundKeyTranslationKey().equals(code.getTranslationKey())){
            warning=tr("collision")+" "+Text.translatable(k.getTranslationKey()).getString();break;
        }
        client.options.setKeyCode(binding,code);KeyBinding.updateKeysByCode();client.options.write();binding=null;clearAndInit();
    }
    @Override protected void init(){
        x=(width-306)/2;y=(height-217)/2;row=0;
        for(int i=0;i<7;i++){
            int n=i;
            var b=add(10,34+20*i,87,tr("page"+i),()->{
                warning="";
                if(n==1)client.setScreen(new LayoutEditor(this));else page=n;
            });b.selected=page==i;
        }
        var w=cfg.widgets[widget];
        switch(page){
            case 0->{
                scale("global",cfg.globalHudScale,()->cfg.globalHudScale-=.1f,()->cfg.globalHudScale+=.1f);
                add(102,34+20*row++,193,tr("widget"+widget)+"   ›",()->widget=(widget+1)%5);
                flag("show",w.visible,()->w.visible=!w.visible);
                scale("size",w.scale,()->w.scale-=.1f,()->w.scale+=.1f);
                scale("opacity",w.opacity,()->w.opacity-=.1f,()->w.opacity+=.1f);
                flag("vanilla",cfg.restoreVanilla,()->cfg.restoreVanilla=!cfg.restoreVanilla);
                flag("rank",cfg.ornaments,()->cfg.ornaments=!cfg.ornaments);
            }
            case 2->{
                var keys=keys();
                for(int i=0;i<6&&i+offset<keys.length;i++){
                    var k=keys[i+offset];int top=34+i*20;
                    boolean clash=!k.isUnbound()&&Arrays.stream(client.options.allKeys).anyMatch(other->k!=other&&k.equals(other));
                    String name=Text.translatable(k.getTranslationKey()).getString();
                    var button=add(102,top,159,(clash?"! ":"")+name+"   "+(binding==k?"…":k.getBoundKeyLocalizedText().getString()),()->{warning="";binding=k;});
                    button.selected=clash||binding==k;
                    add(263,top,32,"↺",()->{binding=k;setKey(k.getDefaultKey());});
                }
                add(102,154,39,"◀",()->offset=Math.max(0,offset-6));
                add(142,154,113,tr("resetAll"),()->{
                    for(var k:keys)client.options.setKeyCode(k,k.getDefaultKey());
                    KeyBinding.updateKeysByCode();client.options.write();
                });
                add(256,154,39,"▶",()->offset=offset+6<keys.length?offset+6:0);
            }
            case 3->{
                flag("combat",cfg.combatOnly,()->cfg.combatOnly=!cfg.combatOnly);
                flag("break",cfg.breakthrough,()->cfg.breakthrough=!cfg.breakthrough);
                flag("rotate",cfg.rotate,()->cfg.rotate=!cfg.rotate);
                flag("coordinates",cfg.coords,()->cfg.coords=!cfg.coords);
                flag("zone",cfg.showZone,()->cfg.showZone=!cfg.showZone);
                flag("clock",cfg.clock,()->cfg.clock=!cfg.clock);
                add(102,154,193,tr("zoom")+" ×"+8/cfg.zoom,()->cfg.zoom=cfg.zoom==8?2:cfg.zoom*2);
            }
            case 4->{
                for(int i=0;i<3;i++){
                    int q=i;add(102,34+i*21,193,tr("quality"+i),()->{cfg.quality=q;cfg.still=q==0;cfg.noFlash=q==0;}).selected=i==cfg.quality;
                }
            }
            case 5->{
                flag("sound",!cfg.quiet,()->cfg.quiet=!cfg.quiet);
                scale("volume",cfg.volume,()->cfg.volume-=.1f,()->cfg.volume+=.1f);
            }
            case 6->{
                flag("animate",!cfg.still,()->cfg.still=!cfg.still);
                flag("flash",!cfg.noFlash,()->cfg.noFlash=!cfg.noFlash);
                flag("contrast",cfg.contrast,()->cfg.contrast=!cfg.contrast);
                flag("effects",cfg.quality>0,()->cfg.quality=cfg.quality==0?2:0);
            }
        }
        add(10,190,86,tr("reset"),()->cfg=new Layout());
        add(102,190,94,tr("cancel"),this::close);
        add(201,190,94,tr("save"),()->{if(save())client.setScreen(parent);});
    }
    @Override public boolean keyPressed(int key,int scan,int mods){
        if(binding==null)return super.keyPressed(key,scan,mods);
        if(key==256){binding=null;clearAndInit();}else setKey(key==261?InputUtil.UNKNOWN_KEY:InputUtil.fromKeyCode(key,scan));
        return true;
    }
    @Override public boolean mouseClicked(double x,double y,int button){
        if(binding==null)return super.mouseClicked(x,y,button);
        setKey(InputUtil.Type.MOUSE.createFromCode(button));return true;
    }
    @Override public void render(DrawContext d,int mx,int my,float tick){
        panel(d,x,y,306,217,4);panel(d,x+8,y+7,290,22,0);
        d.drawCenteredTextWithShadow(textRenderer,title,x+153,y+14,GOLD);
        if(!warning.isEmpty())d.drawText(textRenderer,textRenderer.trimToWidth(warning,278),x+14,y+176,0xff86231a,false);
        else if(page==2)d.drawText(textRenderer,tr("delete"),x+107,y+176,0xff4b3524,false);
        super.render(d,mx,my,tick);
    }
    @Override public void renderBackground(DrawContext d,int mx,int my,float tick){}
    @Override public void close(){cfg=original;cfg.apply();client.setScreen(parent);}
    @Override public boolean shouldPause(){return false;}
}
