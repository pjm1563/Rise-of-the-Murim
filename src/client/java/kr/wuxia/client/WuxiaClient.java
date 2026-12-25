package kr.wuxia.client;

import kr.wuxia.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.*;
import net.fabricmc.fabric.api.client.rendering.v1.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.*;
import net.minecraft.entity.*;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import org.lwjgl.glfw.GLFW;

public final class WuxiaClient implements ClientModInitializer {
    static KeyBinding dash,map,rest,heal,qi,cycle,settings,training,quick,palm;
    static Wire.Hud snapshot;
    static int cooldown,move,elapsed,labelWidth;
    static boolean jumped;
    static String label="";
    static final Atlas atlas=new Atlas();
    static KeyBinding key(String id,int code){return KeyBindingHelper.registerKeyBinding(new KeyBinding("key.wuxia_rpg."+id,code,"category.wuxia_rpg"));}
    static void send(int n){if(ClientPlayNetworking.canSend(Wire.Input.ID))ClientPlayNetworking.send(new Wire.Input(n));}
    static String time(int ticks){int t=(ticks+1)/2;return t==0?"준비":t/10+"."+t%10+"초";}
    static void refresh(){
        var v=snapshot;if(v==null)return;
        label="내공 "+v.qi()+"/"+v.max()+"  ·  무공 "+v.cost()+(Options.hideTimers?"":"  "+time(cooldown))+"  ·  "+dash.getBoundKeyLocalizedText().getString()+" "+Profile.dashCost(v.skills())+(Options.hideTimers?"":"  "+time(move))+
            ((v.flags()&1)>0?"  명상":"");
        labelWidth=MinecraftClient.getInstance().textRenderer.getWidth(label);
    }
    @Override public void onInitializeClient(){
        Options.load();settings=key("settings",GLFW.GLFW_KEY_O);
        dash=key("dash",GLFW.GLFW_KEY_R);map=key("map",GLFW.GLFW_KEY_M);
        training=key("training",GLFW.GLFW_KEY_K);quick=key("quick",GLFW.GLFW_KEY_J);palm=key("palm",GLFW.GLFW_KEY_Z);
        cycle=key("cycle",GLFW.GLFW_KEY_B);
        rest=key("rest",GLFW.GLFW_KEY_V);heal=key("heal",GLFW.GLFW_KEY_G);qi=key("qi",GLFW.GLFW_KEY_H);
        ClientPlayNetworking.registerGlobalReceiver(Wire.Hud.ID,(h,c)->{
            if(h.flags()==128){c.client().setScreen(new Choose());return;}
            snapshot=h;cooldown=h.attack();move=h.move();refresh();
        });
        ClientPlayNetworking.registerGlobalReceiver(Wire.Marker.ID,(m,c)->atlas.marker(m));
        ClientPlayNetworking.registerGlobalReceiver(Wire.Motion.ID,(m,c)->{
            var world=c.client().world;
            if(world!=null && world.getEntityById(m.actor()) instanceof net.minecraft.client.network.AbstractClientPlayerEntity p)
                ((MotionTrack.Owner)p).wuxia$track().start(m.kind(),p.age,m.prop());
        });
        ClientPlayConnectionEvents.DISCONNECT.register((h,c)->{atlas.clear();snapshot=null;label="";jumped=false;});
        ClientTickEvents.END_CLIENT_TICK.register(c->{
            if(c.player==null||c.world==null)return;
            if(cooldown>0||move>0){cooldown=Math.max(0,cooldown-1);move=Math.max(0,move-1);
                if(!Options.hideTimers && ((elapsed&1)==0||cooldown+move==0))refresh();}
            if(++elapsed%10==0)atlas.sample(c);
            boolean jump=c.options.jumpKey.isPressed();
            if(c.currentScreen==null){
                if(dash.wasPressed())send(5);
                if(rest.wasPressed())send(6);
                if(heal.wasPressed())send(7);
                if(qi.wasPressed())send(8);
                if(cycle.wasPressed())send(10);
                if(quick.wasPressed())send(14);
                if(palm.wasPressed())send(15);
                if(training.wasPressed()&&snapshot!=null)c.setScreen(snapshot.school()==0?new Choose():new TrainingScreen());
                if(map.wasPressed())c.setScreen(new Atlas.Full());
                if(settings.wasPressed())c.setScreen(new Options());
                if(jump&&!jumped&&!c.player.isOnGround())send(9);
            }
            jumped=jump;
        });
        HudRenderCallback.EVENT.register((draw,delta)->{
            var c=MinecraftClient.getInstance();
            if(c.player==null||snapshot==null||c.options.hudHidden||c.currentScreen!=null)return;
            int y=draw.getScaledWindowHeight()-65;
            draw.fill(7,y-4,16+labelWidth,y+14,0xb4112125);
            draw.fill(7,y+10,7+118*snapshot.qi()/Math.max(1,snapshot.max()),y+12,0xff69dfc8);
            draw.drawTextWithShadow(c.textRenderer,label,11,y,0xffcaf5e4);
            int r=Options.radius;
            if(!Options.hideMap)atlas.draw(draw,c,Options.left?r+10:draw.getScaledWindowWidth()-r-10,r+11,r,4);
        });
        Actors.FRIENDS.forEach((k,t)->EntityRendererRegistry.register(t,c->new Human<Actors.Friend>(c,k)));
        Actors.ENEMIES.forEach((k,t)->EntityRendererRegistry.register(t,c->new Human<Actors.Enemy>(c,k)));
        Clothes.register();
    }
    static class Human<T extends net.minecraft.entity.mob.MobEntity> extends MobEntityRenderer<T,BipedEntityModel<T>> {
        final Identifier skin;
        Human(net.minecraft.client.render.entity.EntityRendererFactory.Context c,String key){
            super(c,new BipedEntityModel<>(c.getPart(EntityModelLayers.ZOMBIE)),.45f);
            skin=Wuxia.id("textures/entity/"+key+".png");
        }
        @Override public Identifier getTexture(T entity){return skin;}
    }
    static final class Choose extends Screen {
        Choose(){super(Text.literal("첫 무공을 선택하세요"));}
        @Override protected void init(){
            String[] names={"검법  ·  화산파","도법  ·  마교","권법  ·  소림사","암기  ·  당가"};
            for(int i=0;i<4;i++){
                int n=i+1;
                addDrawableChild(ButtonWidget.builder(Text.literal(names[i]),b->{send(n);close();})
                    .dimensions(width/2-84,height/2-46+24*i,168,20).build());
            }
        }
        @Override public void render(DrawContext d,int x,int y,float delta){
            super.render(d,x,y,delta);
            d.drawCenteredTextWithShadow(textRenderer,title,width/2,height/2-67,0xffffdc93);
            d.drawCenteredTextWithShadow(textRenderer,"선택은 한 번만 가능합니다. 입문 전까지는 무소속입니다.",width/2,height/2+58,0xffd0deda);
        }
        @Override public boolean shouldPause(){return false;}
    }
}
