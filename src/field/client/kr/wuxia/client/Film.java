package kr.wuxia.client;

import kr.wuxia.Field;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.world.CreateWorldScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.util.Hand;
import java.nio.file.*;
import java.io.*;
import java.util.concurrent.*;

public final class Film implements ClientModInitializer {
    private static final boolean tour=Boolean.getBoolean("murim.tour");
    private static final boolean camera=Boolean.getBoolean("murim.camera");
    private static final Path dir=Path.of("frames");
    private static final ExecutorService io=Executors.newSingleThreadExecutor(r->{Thread t=new Thread(r);t.setDaemon(true);return t;});
    private static int index=-1,frame,tick,samples,received,kind,swings;
    private static long begin,lastFrame;
    private static boolean ready,creating,started;
    private static String previous="";
    private static void host(MinecraftClient client){
        if(client.getOverlay()!=null||started)return;
        if(!creating&&client.currentScreen instanceof TitleScreen title){
            creating=true;
            client.setScreen(new net.minecraft.client.gui.screen.world.SelectWorldScreen(title));
        }else if(creating&&client.currentScreen instanceof net.minecraft.client.gui.screen.world.SelectWorldScreen select){
            for(var element:select.children())if(element instanceof ButtonWidget button&&button.active&&button.getMessage().getString().equals(net.minecraft.text.Text.translatable("selectWorld.create").getString())){
                button.onPress();return;
            }
        }else if(creating&&client.currentScreen instanceof CreateWorldScreen screen){
            for(var element:screen.children()){
                if(element instanceof ButtonWidget button&&button.active&&button.getMessage().getString().equals(net.minecraft.text.Text.translatable("selectWorld.create").getString())){
                    screen.getWorldCreator().setSeed("20790401");
                    started=true;
                    button.onPress();
                    return;
                }
            }
        }
    }
    private static void listen(MinecraftClient client){
        var server=client.getServer();
        server.execute(()->{
            try{
                server.setOnlineMode(false);
                server.getNetworkIo().bind(java.net.InetAddress.getByName("127.0.0.1"),25586);
                System.out.println("LOOPBACK_READY");
            }catch(IOException ex){throw new UncheckedIOException(ex);}
        });
    }
    private static String shot="";
    private static final java.util.Set<String> rendered=new java.util.HashSet<>();
    public static void report(String text){
        if(index>=49&&text.contains("|"))System.out.println("ACTION "+index+" "+tick+" "+text.replaceAll("§.",""));
    }
    public static void effect(String type){
        if(index>=0&&rendered.add(index+" "+type))System.out.println("DRAW_FX "+index+" "+type);
    }
    public static void observe(int k,boolean render){
        if(index<0)return;
        if(render){
            if(received>0&&k==kind)samples++;
            else if(received==0)swings++;
        }else{
            received++;kind=k;
            System.out.println("CUE "+index+" "+k+" "+System.currentTimeMillis());
        }
    }
    private static void next(Field.Slate v){
        if(index>=0)System.out.println("RESULT "+index+" "+shot+" "+frame+" "+received+" "+kind+" "+samples+" "+swings+" "+(System.currentTimeMillis()-begin));
        index=v.index();shot=v.name();begin=System.currentTimeMillis();
        frame=tick=samples=received=kind=swings=0;
        System.out.println("SLATE "+index+" "+shot+" "+begin);
        if(index==-2){
            io.shutdown();
            try{io.awaitTermination(15,TimeUnit.SECONDS);}catch(InterruptedException e){Thread.currentThread().interrupt();}
            System.out.println("FILM_DONE");
            MinecraftClient.getInstance().scheduleStop();
        }
    }
    private static void capture(){
        long now=System.currentTimeMillis();
        if(index<0||now-lastFrame<31)return;
        lastFrame=now;
        var pic=ScreenshotRecorder.takeScreenshot(MinecraftClient.getInstance().getFramebuffer());
        var file=dir.resolve(index+"-"+(now-begin)+"-"+(frame++)+".png");
        io.execute(()->{
            try(pic){pic.writeTo(file);}
            catch(IOException ex){throw new UncheckedIOException(ex);}
        });
    }
    @Override public void onInitializeClient(){
        try{Files.createDirectories(dir);}catch(IOException ex){throw new UncheckedIOException(ex);}
        ClientPlayNetworking.registerGlobalReceiver(Field.Slate.ID,(v,c)->next(v));
        ClientTickEvents.END_CLIENT_TICK.register(c->{
            if(!ready){
                String screen=c.currentScreen==null?"play":c.currentScreen.getClass().getSimpleName();
                if(!previous.equals(screen)){System.out.println("SCREEN "+screen);previous=screen;}
                if(!camera)host(c);
            }
            if(c.world==null||c.player==null||c.getOverlay()!=null)return;
            if(!ready&&c.player.age>40&&c.currentScreen==null){
                if(!camera&&!tour)listen(c);
                c.options.hudHidden=camera||tour;
                ready=true;ClientPlayNetworking.send(new Field.Ready());
                System.out.println("FILM_READY "+c.player.getGameProfile().getName());
            }
            if(camera||index<0||index>=100)return;
            tick++;
            if(HitboxView.active()&&rendered.add("bounds "+index))System.out.println("BOUNDS "+index);
            boolean arm=index<33||index>=49&&index<57;
            if(tick==4&&(index==49||index==53||index==58))c.getNetworkHandler().sendChatCommand("murim hitbox on");
            if(tick==4&&(index==50||index==54||index==59))c.getNetworkHandler().sendChatCommand("murim hitbox off");
            if(arm&&(tick==10||tick==20||tick==30)){
                if(c.targetedEntity!=null)c.interactionManager.attackEntity(c.player,c.targetedEntity);
                c.player.swingHand(Hand.MAIN_HAND);
            }
            if(arm&&tick==41)WuxiaClient.send(18);
            if(index>=63&&tick==16){
                System.out.println("RIGHT_CLICK "+index+" "+c.crosshairTarget.getType());
                ((kr.wuxia.mixin.UseItemProbeMixin)c).wuxia$rightClick();
            }
            if(index<63&&!arm&&tick==11)WuxiaClient.send(index==48?15:index==57?17:16);
        });
        if(camera||tour)WorldRenderEvents.END.register(ctx->capture());
        else HudRenderCallback.EVENT.register((d,t)->{d.draw();capture();});
    }
}
