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
    private static final boolean dedicated=Boolean.getBoolean("murim.remote");
    private static final boolean regions=Boolean.getBoolean("murim.regions");
    private static final boolean alchemy=Boolean.getBoolean("murim.alchemy");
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
    public static void body(net.minecraft.client.network.AbstractClientPlayerEntity p,int kind){
        if(!dedicated||!camera||index<800||index>818||!p.getGameProfile().getName().equals("Swordsman"))return;
        var layer=BattleLayer.get(p);
        if((index==815?kind>=33&&kind<=35:layer!=null&&layer.isActive())&&rendered.add(index+" body"))
            System.out.println("BODY_DRAW "+index+" "+p.getMainHandStack().getItem());
    }
    private static net.minecraft.client.model.ModelPart sleeve,pants;
    public static void joints(JointRig rig,net.minecraft.client.render.entity.model.PlayerEntityModel<?> model,
                              net.minecraft.client.network.AbstractClientPlayerEntity p,float elapsed){
        if(!dedicated||!camera||index<800||index>818||!p.getGameProfile().getName().equals("Swordsman"))return;
        if(sleeve==null){
            sleeve=Clothes.bake(net.minecraft.entity.EquipmentSlot.CHEST,"huashan_set").rightArm;
            pants=Clothes.bake(net.minecraft.entity.EquipmentSlot.LEGS,"huashan_set").rightLeg;
        }
        JointRig.dress(sleeve,0,rig);JointRig.dress(pants,2,rig);
        var elbow=sleeve.getChild("hinge");
        var hand=elbow.getChild("palm");
        var knee=pants.getChild("hinge");
        if(!Float.isFinite(elbow.pitch+hand.pitch+knee.pitch+model.leftArm.pitch))throw new IllegalStateException("invalid skeleton");
        boolean swing=elapsed>=.02f&&elapsed<.5f;
        if(Math.abs(knee.pitch)>.02f&&Math.abs(elbow.pitch)>.055f&&rendered.add(index+" joints "+swing))
            System.out.println("JOINT_DRAW "+index+" "+swing+" "+model.rightArm.pitch+" "+elbow.pitch+" "+hand.pitch+" "+model.rightLeg.pitch+" "+knee.pitch);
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
        if(index<0||dedicated&&tour&&camera||now-lastFrame<(dedicated&&tour?90:31))return;
        lastFrame=now;
        var pic=ScreenshotRecorder.takeScreenshot(MinecraftClient.getInstance().getFramebuffer());
        var file=dir.resolve(index+"-"+(now-begin)+"-"+(frame++)+".png");
        io.execute(()->{
            try(pic){pic.writeTo(file);}
            catch(IOException ex){throw new UncheckedIOException(ex);}
        });
    }
    private static final boolean hunt=Boolean.getBoolean("murim.hunt");
    private static void huntTick(MinecraftClient c){
        tick++;
        var p=c.player;
        if(index==700||index==704){
            if(tick==3){
                var board=new TrainingScreen(4);board.offer=5;c.setScreen(board);
                org.lwjgl.glfw.GLFW.glfwSetCursorPos(c.getWindow().getHandle(),12,12);
            }
            if(tick==30&&c.currentScreen instanceof TrainingScreen board){
                for(var e:board.children())if(e instanceof ButtonWidget b&&b.getWidth()==171&&b.active){
                    System.out.println("HUNT_CLICK "+b.getMessage().getString());b.onPress();break;
                }
            }
            if(index==704&&tick==51)c.getNetworkHandler().sendChatCommand("murim quest claim 5");
            return;
        }
        if(c.currentScreen instanceof TrainingScreen)c.setScreen(null);
        boolean move=false;
        c.options.sprintKey.setPressed(!camera&&index==701&&tick>10&&tick<43);
        c.options.jumpKey.setPressed(!camera&&index==701&&tick>=21&&tick<25);
        c.options.sneakKey.setPressed(!camera&&index==701&&tick>89&&tick<114);
        c.options.hudHidden=camera&&index==701&&tick<116;
        if(index==701){
            if(camera){
                for(var user:c.world.getPlayers())if(user!=p&&user.getGameProfile().getName().equals("Swordsman")){
                    var delta=user.getPos().add(0,1,0).subtract(p.getEyePos());
                    p.setYaw((float)Math.toDegrees(Math.atan2(-delta.x,delta.z)));
                    p.setPitch((float)Math.toDegrees(Math.atan2(-delta.y,delta.horizontalLength())));
                }
            }else{
                move=tick<43||tick>71&&tick<114;
                if(tick>=51&&tick<=70)p.setYaw((tick-50)*9);
            }
        }
        if(index==702){
            if(camera&&tick==1)c.options.setPerspective(net.minecraft.client.option.Perspective.THIRD_PERSON_BACK);
            var mob=c.world.getEntityById(Integer.parseInt(shot));
            if(mob!=null&&mob.isAlive()){
                var delta=mob.getBoundingBox().getCenter().subtract(p.getEyePos());
                p.setYaw((float)Math.toDegrees(Math.atan2(-delta.x,delta.z)));
                p.setPitch((float)Math.toDegrees(Math.atan2(-delta.y,delta.horizontalLength()))+(camera?14:0));
                double distance=delta.horizontalLength();
                move=distance>2.85&&tick>65;
                if(tick>=80&&tick%28==(camera?14:0)&&distance<3.97){
                    c.interactionManager.attackEntity(p,mob);
                    p.swingHand(Hand.MAIN_HAND);
                }
            }
        }
        if(index==703){
            var items=c.world.getEntitiesByClass(net.minecraft.entity.ItemEntity.class,p.getBoundingBox().expand(16),item->item.isAlive());
            var closest=items.stream().min(java.util.Comparator.comparingDouble(item->p.squaredDistanceTo(item))).orElse(null);
            if(closest!=null){
                var delta=closest.getPos().subtract(p.getEyePos());
                p.setYaw((float)Math.toDegrees(Math.atan2(-delta.x,delta.z)));
                p.setPitch((float)Math.toDegrees(Math.atan2(-delta.y,delta.horizontalLength())));
                move=tick>(camera?48:28)&&delta.horizontalLength()>.32;
            }
        }
        c.options.forwardKey.setPressed(move);
    }
    @Override public void onInitializeClient(){
        if(hunt){
            net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AFTER_INIT.register((c,s,w,h)->{
                if(s instanceof TrainingScreen)net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.afterRender(s).register((scr,d,x,y,delta)->{
                    d.draw();capture();
                });
            });
        }
        try{Files.createDirectories(dir);}catch(IOException ex){throw new UncheckedIOException(ex);}
        if(regions){
            net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AFTER_INIT.register((client,screen,width,height)->{
                if(screen instanceof StallScreen)org.lwjgl.glfw.GLFW.glfwSetCursorPos(client.getWindow().getHandle(),12,12);
                if(screen instanceof StallScreen)net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.afterRender(screen).register((scr,draw,mx,my,delta)->{
                    draw.draw();capture();
                });
            });
        }
        if(alchemy){
            net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback.EVENT.register((stack,context,type,lines)->{
                if(index<300||index>302)return;
                for(var line:lines)if(line.getString().contains("정련 남음"))
                    System.out.println("LIVE_TIP "+index+" "+line.getString().replaceAll("§.",""));
            });
            net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AFTER_INIT.register((client,screen,width,height)->{
                if(!(screen instanceof net.minecraft.client.gui.screen.ingame.AbstractFurnaceScreen<?> furnace))return;
                net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.afterRender(screen).register((scr,draw,mx,my,delta)->{
                    var stack=furnace.getScreenHandler().getSlot(0).getStack();
                    if(!stack.isEmpty())draw.drawItemTooltip(client.textRenderer,stack,width/2-33,height/2-46);
                    draw.draw();capture();
                });
            });
        }
        ClientPlayNetworking.registerGlobalReceiver(Field.Slate.ID,(v,c)->next(v));
        ClientTickEvents.END_CLIENT_TICK.register(c->{
            if(!ready){
                String screen=c.currentScreen==null?"play":c.currentScreen.getClass().getSimpleName();
                if(!previous.equals(screen)){System.out.println("SCREEN "+screen);previous=screen;}
                if(!camera&&!dedicated)host(c);
            }
            if(c.world==null||c.player==null||c.getOverlay()!=null)return;
            if(!ready&&c.player.age>40&&c.currentScreen==null){
                c.getSoundManager().registerListener((sound,set,range)->{
                    if(sound.getId().getNamespace().equals("wuxia_rpg"))
                        System.out.println("HEARD "+index+" "+sound.getId().getPath()+" "+sound.getPitch()+" "+sound.getVolume()+" "+(System.currentTimeMillis()-begin));
                });
                if(!camera&&!tour&&!dedicated)listen(c);
                if(dedicated){
                    if(c.getServer()!=null)throw new IllegalStateException("integrated client");
                    var loader=net.fabricmc.loader.api.FabricLoader.getInstance();
                    for(String id:java.util.List.of("sodium","iris"))
                        System.out.println("CLIENT_RENDERER "+id+" "+loader.getModContainer(id).orElseThrow().getMetadata().getVersion().getFriendlyString());
                }
                c.options.hudHidden=!hunt&&(camera||tour);
                ready=true;ClientPlayNetworking.send(new Field.Ready());
                System.out.println("FILM_READY "+c.player.getGameProfile().getName());
            }
            if(dedicated&&tour){
                if(camera)return;
                boolean move=index==720||index==721;
                c.options.forwardKey.setPressed(move);
                c.options.sprintKey.setPressed(move);
                c.options.jumpKey.setPressed(index==720&&c.player.horizontalCollision);
                return;
            }
            if(index>=800){
                ++tick;
                if(camera)return;
                if(index>=820){
                    if(index<822&&(tick==31||tick==64||tick==119||tick==158))WuxiaClient.send(205);
                }else if(index==819){
                    if(tick==12)WuxiaClient.send(18);
                }else if(index==816||index==817){
                    if(tick==17||tick==34)WuxiaClient.send(205);
                    if(tick==61)WuxiaClient.send(18);
                }else if(index==814){
                    if(tick==34)c.player.swingHand(Hand.MAIN_HAND);
                }else if(index>=810&&index<=812){
                    c.options.useKey.setPressed(tick>=19&&tick<58);
                    if(tick==19)c.interactionManager.interactItem(c.player,Hand.MAIN_HAND);
                }else if(index==813){
                    if(tick==20)WuxiaClient.send(209);
                }else{
                    if(tick==16||tick==34||tick==52)WuxiaClient.send(205);
                    if(tick==68&&(index<806||index==809||index==815||index==818))WuxiaClient.send(18);
                    if(tick==66&&(index==806||index==807||index==808))c.interactionManager.interactItem(c.player,Hand.MAIN_HAND);
                }
                return;
            }
            if(hunt){if(index>=700)huntTick(c);return;}
            if(index>=500&&index<=512){
                if(camera)return;
                tick++;
                if(index==512){
                    if(tick==13||tick==40||tick==67){
                        if(c.targetedEntity!=null)c.interactionManager.attackEntity(c.player,c.targetedEntity);
                        c.player.swingHand(Hand.MAIN_HAND);
                    }
                    return;
                }
                if(tick==16){
                    if(index==502)((kr.wuxia.mixin.UseItemProbeMixin)c).wuxia$rightClick();
                    else WuxiaClient.send(index>=503&&index<=506?16:18);
                }
                return;
            }
            if(regions){
                if(index<410||index>=414)return;
                tick++;
                if(tick==8){
                    var npc=c.world.getEntityById(Integer.parseInt(shot));
                    if(npc==null)throw new IllegalStateException("missing elder");
                    c.interactionManager.interactEntity(c.player,npc,Hand.MAIN_HAND);
                }
                if(tick==17&&c.currentScreen instanceof StallScreen)org.lwjgl.glfw.GLFW.glfwSetCursorPos(c.getWindow().getHandle(),15,15);
                if(tick==28&&c.currentScreen instanceof StallScreen screen){
                    var rows=screen.children().stream().filter(e->e instanceof ButtonWidget).map(e->(ButtonWidget)e).toList();
                    var button=rows.get(camera?4:0);
                    System.out.println("ELDER_UI "+index+" "+screen.getTitle().getString()+" "+rows.size()+" "+button.active);
                    if(button.active)button.onPress();
                }
                if(tick==73&&c.currentScreen instanceof StallScreen screen)screen.close();
                return;
            }
            if(alchemy){
                if(camera||index<310||index>314)return;
                tick++;
                if(tick==12)c.interactionManager.interactItem(c.player,Hand.MAIN_HAND);
                if(tick==46&&(index==311||index==312||index==313))WuxiaClient.send(index==313?18:16);
                return;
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
        if(hunt&&camera)WorldRenderEvents.END.register(ctx->{if(index==701)capture();});
        if(hunt)HudRenderCallback.EVENT.register((d,t)->{if(MinecraftClient.getInstance().currentScreen==null){d.draw();capture();}});
        else if(camera||tour)WorldRenderEvents.END.register(ctx->{if(regions?index<410:!alchemy||index>=310)capture();});
        else HudRenderCallback.EVENT.register((d,t)->{if(regions?index<410:!alchemy||index>=310){d.draw();capture();}});
    }
}
