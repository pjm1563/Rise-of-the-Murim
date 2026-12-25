package kr.wuxia.client;

import java.io.*;
import java.nio.file.*;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.option.ParticlesMode;
import net.minecraft.text.Text;

final class Options extends Screen {
    private static final Path FILE=FabricLoader.getInstance().getConfigDir().resolve("wuxia_rpg.properties");
    static boolean left,hideMap,hideTimers;
    static int radius=43;
    Options(){super(Text.literal("Rise of the Murim 설정"));}
    static void load(){
        if(!Files.isRegularFile(FILE))return;
        try(var in=Files.newInputStream(FILE)){
            Properties settings=new Properties();settings.load(in);
            left=settings.containsKey("left");hideMap=settings.containsKey("hideMap");
            hideTimers=settings.containsKey("hideTimers");radius=settings.containsKey("large")?62:43;
        }catch(IOException e){System.err.println("[Wuxia] "+e.getMessage());}
    }
    @Override protected void init(){
        add(0,"미니맵  "+(hideMap?"숨김":"표시"),()->hideMap=!hideMap);
        add(1,"위치  "+(left?"왼쪽":"오른쪽"),()->left=!left);
        add(2,"크기  "+(radius==43?"기본":"크게"),()->radius=radius==43?62:43);
        add(3,"대기시간  "+(hideTimers?"숨김":"표시"),()->hideTimers=!hideTimers);
        var particles=client.options.getParticles();
        add(4,"게임 입자  "+switch(particles.getValue()){case ALL->"모두";case DECREASED->"감소";default->"최소";},
            ()->particles.setValue(switch(particles.getValue()){case ALL->ParticlesMode.DECREASED;case DECREASED->ParticlesMode.MINIMAL;default->ParticlesMode.ALL;}));
        addDrawableChild(ButtonWidget.builder(Text.literal("완료"),b->close()).dimensions(width/2-80,height/2+63,160,20).build());
    }
    private void add(int row,String label,Runnable action){
        addDrawableChild(ButtonWidget.builder(Text.literal(label),b->{action.run();WuxiaClient.refresh();clearAndInit();})
            .dimensions(width/2-80,height/2-58+23*row,160,20).build());
    }
    @Override public void render(DrawContext d,int x,int y,float tick){
        super.render(d,x,y,tick);d.drawCenteredTextWithShadow(textRenderer,title,width/2,height/2-78,0xffefd399);
    }
    @Override public void close(){
        Properties settings=new Properties();
        if(left)settings.setProperty("left","1");
        if(hideMap)settings.setProperty("hideMap","1");
        if(hideTimers)settings.setProperty("hideTimers","1");
        if(radius==62)settings.setProperty("large","1");
        try(var out=Files.newOutputStream(FILE)){settings.store(out,"Wuxia");}
        catch(IOException e){System.err.println("[Wuxia] "+e.getMessage());}
        super.close();
    }
    @Override public boolean shouldPause(){return false;}
}
