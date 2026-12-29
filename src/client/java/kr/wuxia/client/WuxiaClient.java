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
    static KeyBinding evade,dash,map,rest,heal,qi,cycle,settings,training,quick,palm,first,second,weapon;
    static Wire.Hud snapshot;
    static final Wire.Ledger EMPTY=new Wire.Ledger(0,0,0,"",0);
    static Wire.Ledger ledger=EMPTY;
    static byte[] grades=new byte[Manual.COUNT];
    static int cooldown,move,elapsed;
    static boolean jumped;
    static String label="";
    static final Atlas atlas=new Atlas();
    static KeyBinding key(String id,int code){return KeyBindingHelper.registerKeyBinding(new KeyBinding("key.wuxia_rpg."+id,code,"category.wuxia_rpg"));}
    static void send(int n){if(ClientPlayNetworking.canSend(Wire.Input.ID))ClientPlayNetworking.send(new Wire.Input(n));}
    static String time(int ticks){int t=(ticks+1)/2;return t==0?"준비":t/10+"."+t%10+"초";}
    static void refresh(){
        var v=snapshot;if(v==null)return;
        int dashCost=Profile.dashCost(v.skills(),v.slots(),v.traits(),grades[9]);
        label=weapon.getBoundKeyLocalizedText().getString()+" "+v.cost()+(Options.hideTimers?"":" "+time(cooldown))+
            "   "+dash.getBoundKeyLocalizedText().getString()+" "+dashCost+(Options.hideTimers?"":" "+time(move));
    }
    static void hud(DrawContext d,MinecraftClient c,int x){
        var v=snapshot;var p=c.player;var font=c.textRenderer;
        Ink.frame(d,x,8,156,91);
        d.drawTextWithShadow(font,TrainingScreen.RANK[Profile.rank(v.xp())]+"  ·  "+Wuxia.SECTS[v.sect()],x+10,15,Ink.GOLD);
        if((v.flags()&1)!=0)d.drawTextWithShadow(font,"운기",x+120,15,Ink.JADE);
        var job=Journal.Job.byId(ledger.active());
        if(job!=null){
            Ink.frame(d,x,102,156,23);
            String progress=ledger.count()>=job.target?"보상 수령":ledger.count()+"/"+job.target;
            d.drawTextWithShadow(font,job.title,x+10,110,Ink.GOLD);
            d.drawTextWithShadow(font,progress,x+146-font.getWidth(progress),110,Ink.JADE);
        }
        gauge(d,c,x,29,"체력",(int)Math.ceil(p.getHealth()),(int)Math.ceil(p.getMaxHealth()),0xffdb6356);
        gauge(d,c,x,41,"내공",v.qi(),v.max(),0xff53c2a6);
        gauge(d,c,x,53,"영력",v.spirit(),v.spiritMax(),0xffa191e6);
        d.drawTextWithShadow(font,font.trimToWidth(label,138),x+9,67,Ink.PAPER);
        for(int slot=0;slot<2;slot++){
            var art=Arts.get(Arts.at(v.slots(),slot));
            String key=(slot==0?first:second).getBoundKeyLocalizedText().getString();
            d.drawTextWithShadow(font,font.trimToWidth(key+" "+(art==null?"─":art.name()),67),x+9+slot*70,81,art==null?Ink.MUTED:Ink.GOLD);
        }
    }
    static void gauge(DrawContext d,MinecraftClient c,int x,int y,String name,int value,int max,int color){
        d.drawTextWithShadow(c.textRenderer,name,x+9,y,Ink.PAPER);
        Ink.bar(d,x+34,y+2,65,value,max,color);
        String amount=value+"/"+max;
        d.drawTextWithShadow(c.textRenderer,amount,x+146-c.textRenderer.getWidth(amount),y,Ink.PAPER);
    }
    @Override public void onInitializeClient(){
        ClientPlayNetworking.registerGlobalReceiver(Wire.Ledger.ID,(v,c)->ledger=v);
        HitboxView.register();RefiningTooltip.register();
        ClientPlayNetworking.registerGlobalReceiver(Wire.Ranks.ID,(v,c)->{
            if(v.values().length==Manual.COUNT){grades=v.values();refresh();}
        });
        EntityRendererRegistry.register(kr.wuxia.effect.MurimEffectManager.ENTITY,kr.wuxia.effect.MurimEffectRenderer::new);
        BattleLayer.init();
        EntityRendererRegistry.register(kr.wuxia.StarProjectile.TYPE,StarRenderer::new);
        Options.load();settings=key("settings",GLFW.GLFW_KEY_O);
        evade=key("evade",GLFW.GLFW_KEY_LEFT_ALT);
        dash=key("dash",GLFW.GLFW_KEY_R);map=key("map",GLFW.GLFW_KEY_M);
        training=key("training",GLFW.GLFW_KEY_K);quick=key("quick",GLFW.GLFW_KEY_J);palm=key("palm",GLFW.GLFW_KEY_Z);
        first=key("first",GLFW.GLFW_KEY_X);second=key("second",GLFW.GLFW_KEY_C);weapon=key("weapon",GLFW.GLFW_KEY_Y);
        cycle=key("cycle",GLFW.GLFW_KEY_B);
        rest=key("rest",GLFW.GLFW_KEY_V);heal=key("heal",GLFW.GLFW_KEY_G);qi=key("qi",GLFW.GLFW_KEY_H);
        ClientPlayNetworking.registerGlobalReceiver(Wire.Hud.ID,(h,c)->{
            if(h.flags()==128){c.client().setScreen(new Choose());return;}
            boolean draw=h.choices()!=0&&(snapshot==null||snapshot.choices()==0);
            snapshot=h;cooldown=h.attack();move=h.move();refresh();
            if(draw&&c.client().currentScreen==null)c.client().setScreen(new TrainingScreen(3));
        });
        ClientPlayNetworking.registerGlobalReceiver(Wire.Stall.ID,(m,c)->{
            if(!Market.offers(m.region(),m.forge()).isEmpty())c.client().setScreen(new StallScreen(m));
        });
        ClientPlayNetworking.registerGlobalReceiver(Wire.Marker.ID,(m,c)->atlas.marker(m));
        ClientPlayNetworking.registerGlobalReceiver(Wire.Motion.ID,(m,c)->{
            var world=c.client().world;
            if(world!=null && world.getEntityById(m.actor()) instanceof net.minecraft.client.network.AbstractClientPlayerEntity p){
                var track=((MotionTrack.Owner)p).wuxia$track();
                if(m.kind()>=60){
                    BattleLayer.cue(p,m.kind());
                    if(m.kind()<90)track.comboCue(m.kind(),p.age);
                }else track.start(m.kind(),p.age,m.prop());
            }
        });
        ClientPlayConnectionEvents.DISCONNECT.register((h,c)->{atlas.clear();snapshot=null;ledger=EMPTY;grades=new byte[Manual.COUNT];HitboxView.clear();label="";jumped=false;});
        ClientTickEvents.END_CLIENT_TICK.register(c->{
            if(c.player==null||c.world==null)return;
            BattleLayer.shake*=.46f;
            if(cooldown>0||move>0){cooldown=Math.max(0,cooldown-1);move=Math.max(0,move-1);
                if(!Options.hideTimers && ((elapsed&1)==0||cooldown+move==0))refresh();}
            for(var p:c.world.getPlayers()){
                if(c.player.squaredDistanceTo(p)<=48*48)((MotionTrack.Owner)p).wuxia$track().tick(p);
            }
            if(++elapsed%10==0)atlas.sample(c);
            boolean jump=c.options.jumpKey.isPressed();
            if(c.currentScreen==null){
                if(evade.wasPressed())send(209);
                if(dash.wasPressed())send(5);
                if(rest.wasPressed())send(6);
                if(heal.wasPressed())send(7);
                if(qi.wasPressed())send(8);
                if(cycle.wasPressed())send(10);
                if(quick.wasPressed())send(14);
                if(palm.wasPressed())send(15);
                if(first.wasPressed())send(16);
                if(second.wasPressed())send(17);
                if(weapon.wasPressed())send(18);
                if(training.wasPressed()&&snapshot!=null)c.setScreen(snapshot.choices()!=0?new TrainingScreen(3):snapshot.school()==0?new Choose():new TrainingScreen());
                if(map.wasPressed())c.setScreen(new Atlas.Full());
                if(settings.wasPressed())c.setScreen(new Options());
                if(jump&&!jumped&&!c.player.isOnGround())send(9);
            }
            jumped=jump;
        });
        HudRenderCallback.EVENT.register((draw,delta)->{
            var c=MinecraftClient.getInstance();
            if(c.player==null||snapshot==null||c.options.hudHidden||c.currentScreen!=null)return;
            if(c.player.isSpectator())return;
            int space=0;
            for(var effect:c.player.getStatusEffects()){
                if(effect.shouldShowIcon())space=Math.max(space,effect.getEffectType().value().isBeneficial()?20:46);
            }
            if(space>0&&c.isDemo())space+=15;
            boolean right=!Options.hideMap&&Options.left;
            draw.getMatrices().push();
            if(right)draw.getMatrices().translate(0,space,0);
            hud(draw,c,right?draw.getScaledWindowWidth()-164:8);
            draw.getMatrices().pop();
            if(!Options.hideMap){
                int top=11+(Options.left?0:space);
                int r=Math.min(Options.radius,Math.max(16,(draw.getScaledWindowHeight()-top-44)/2));
                atlas.draw(draw,c,Options.left?r+10:draw.getScaledWindowWidth()-r-10,r+top,r,4);
            }
        });
        Actors.FRIENDS.forEach((k,t)->EntityRendererRegistry.register(t,c->new Human<Actors.Friend>(c,k)));
        Actors.ENEMIES.forEach((k,t)->EntityRendererRegistry.register(t,c->k.equals("black_water_serpent")?new SerpentRenderer(c):new Human<Actors.Enemy>(c,k)));
        Clothes.register();
    }
    static class Human<T extends net.minecraft.entity.mob.MobEntity> extends MobEntityRenderer<T,BipedEntityModel<T>> {
        final Identifier skin;
        Human(net.minecraft.client.render.entity.EntityRendererFactory.Context c,String key){
            super(c,new BipedEntityModel<T>(c.getPart(EntityModelLayers.ZOMBIE)){
                @Override public void setAngles(T e,float limb,float speed,float age,float head,float pitch){
                    super.setAngles(e,limb,speed,age,head,pitch);
                    if(e.getMainHandStack().isOf(Gear.item("glacier_dragon_sword"))){
                        float beat=(float)Math.sin((e.getWorld().getTime()%100+age-e.age)*Math.PI/50);
                        rightArm.pitch=-1.24f-beat*.6f;rightArm.yaw=-.25f+beat*.72f;
                        leftArm.pitch=-.82f+beat*.45f;leftArm.roll=-.84f;
                        body.yaw=beat*.23f;
                    }
                }
            },.45f);
            addFeature(new net.minecraft.client.render.entity.feature.HeldItemFeatureRenderer<>(this,c.getHeldItemRenderer()));
            skin=Wuxia.id("textures/entity/"+key+".png");
        }
        @Override public Identifier getTexture(T entity){return entity.getMainHandStack().isOf(Gear.item("glacier_dragon_sword"))?Wuxia.id("textures/entity/ice_disciple.png"):skin;}
    }
    static final class Choose extends Screen {
        Choose(){super(Text.literal("첫 무공을 선택하세요"));}
        @Override protected void init(){
            String[] names={"검법 · 화산 / 북해 / 벽력 / 모용","도법  ·  마교 / 풍운도문","권법  ·  소림사 / 개방","암기 · 당가 / 오독교 / 천음사","부적술  ·  무당파"};
            for(int i=0;i<5;i++){
                int n=i+1;
                addDrawableChild(new Ink.Button(width/2-94,height/2-58+24*i,188,20,names[i],()->{send(n==5?19:n);close();}));
            }
        }
        @Override public void renderBackground(DrawContext d,int x,int y,float delta){
            d.fill(0,0,width,height,0xb0071016);
            Ink.frame(d,width/2-148,height/2-94,296,188);
        }
        @Override public void render(DrawContext d,int x,int y,float delta){
            super.render(d,x,y,delta);
            d.drawCenteredTextWithShadow(textRenderer,title,width/2,height/2-79,0xffffdc93);
            d.drawCenteredTextWithShadow(textRenderer,"선택은 한 번만 가능합니다. 입문 전까지는 무소속입니다.",width/2,height/2+70,0xffd0deda);
        }
        @Override public boolean shouldPause(){return false;}
    }
}
