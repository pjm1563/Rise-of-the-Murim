package kr.wuxia.client;

import kr.wuxia.Wuxia;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.registry.Registries;
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import kr.wuxia.Gear;
import java.util.*;
import net.minecraft.item.ArmorItem;

public final class AssetCheck implements ClientModInitializer {
    int ticks;
    boolean checked;
    static final class Display extends Screen {
        final ItemStack[][] sheets;
        int frames,page;
        static int category(ItemStack stack){
            if(Gear.style(stack)>0)return 0;
            if(stack.getItem() instanceof ArmorItem)return 1;
            String name=Registries.ITEM.getId(stack.getItem()).getPath();
            if(name.contains("manual") || name.equals("constitution_ticket") || name.endsWith("_talisman") || name.endsWith("_pendant")
                || name.endsWith("_block") || name.equals("spirit_bell") || name.equals("lightness_charm")
                || name.equals("selection_book") || name.equals("sect_compass") || name.equals("encounter_scroll"))return 2;
            return 3;
        }
        Display(){
            super(Text.literal("Wuxia"));
            sheets=new ItemStack[6][];
            sheets[0]=Registries.ITEM.stream().filter(i->Registries.ITEM.getId(i).getNamespace().equals("wuxia_rpg"))
                .map(ItemStack::new).sorted(Comparator.comparingInt(Display::category)).toArray(ItemStack[]::new);
            for(int k=1;k<=4;k++){
                int cat=k-1;
                sheets[k]=Arrays.stream(sheets[0]).filter(s->category(s)==cat).toArray(ItemStack[]::new);
                if(sheets[k].length>64)throw new AssertionError("too many items");
            }
            sheets[5]=java.util.stream.Stream.of("black_iron_greatsword","shadow_dart","soul_launcher","formation_talisman","crescent_saber","flowing_sword")
                .map(k->Gear.item(k).getDefaultStack()).toArray(ItemStack[]::new);
        }
        @Override public void render(DrawContext d,int mouseX,int mouseY,float delta){
            d.fill(0,0,width,height,0xff11202b);
            if(page>=sheets.length)return;
            ItemStack[] pieces=sheets[page];
            int cols=page==0?15:page==5?3:8,rows=page==0?12:page==5?2:8;
            float s=Math.min((width-6f)/cols,(height-6f)/rows);
            for(int i=0;i<pieces.length;i++){
                var m=d.getMatrices();
                m.push();m.translate((width-cols*s)/2+s*(i%cols),(height-rows*s)/2+s*(i/cols),0);
                m.scale(s/20,s/20,1);
                if(page!=5)d.fill(0,0,19,19,0xff253646);
                d.drawItem(pieces[i],2,2);m.pop();
            }
            if(++frames==6){
                d.draw();
                try(var pic=ScreenshotRecorder.takeScreenshot(client.getFramebuffer())){
                    pic.writeTo(java.nio.file.Path.of("catalog-"+page+".png"));
                }catch(java.io.IOException e){throw new AssertionError(e);}
                System.out.println("CATALOG_OK "+page+" "+pieces.length);
                frames=0;
                if(++page==sheets.length)client.setScreen(new Preview());
            }
        }
    }
    static final class Preview extends TrainingScreen {
        final long created=System.currentTimeMillis();
        int frames;
        final kr.wuxia.Wire.Hud data=new kr.wuxia.Wire.Hud(86,135,108,1,1,0,0,10,10,0x3ffffL,10|(14<<6)|(17<<12),32,60,1,31,0);
        @Override public void tick(){update(data,18,26);}
        @Override public void render(DrawContext d,int mx,int my,float delta){
            super.render(d,mx,my,delta);
            if(++frames<6||System.currentTimeMillis()-created<360)return;
            if(page==0&&(!buttons[0].active||!buttons[2].active||progress<=0))throw new AssertionError("training state");
            d.draw();
            try(var pic=ScreenshotRecorder.takeScreenshot(client.getFramebuffer())){
                pic.writeTo(java.nio.file.Path.of(page==0?"training.png":page==1?"arts.png":page==3?"traits.png":"quests.png"));
            }catch(java.io.IOException e){throw new AssertionError(e);}
            if(page!=4){frames=0;if(page==3)offer=6;switchPage(page==0?1:page==1?3:4);return;}
            System.out.println("TRAINING_OK");client.setScreen(new SettingsPreview());
        }
    }
    static final class SettingsPreview extends Screen {
        final Options settings=new Options();
        int frames;
        SettingsPreview(){super(Text.empty());}
        @Override protected void init(){settings.init(client,width,height);}
        @Override public void render(DrawContext d,int x,int y,float tick){
            settings.render(d,x,y,tick);
            if(++frames!=6)return;
            d.draw();
            try(var pic=ScreenshotRecorder.takeScreenshot(client.getFramebuffer())){
                pic.writeTo(java.nio.file.Path.of("settings.png"));
            }catch(java.io.IOException e){throw new AssertionError(e);}
            var saved=Options.cfg;
            try{
                Options.cfg=Options.JSON.fromJson("{\"globalHudScale\":25,\"zoom\":7,\"widgets\":null,\"volume\":0.2}",Options.Layout.class);
                Options.cfg.apply();
                if(Options.cfg.widgets.length!=5||Options.cfg.zoom!=4||Options.cfg.globalHudScale!=2)throw new AssertionError("settings bounds");
                var editor=new LayoutEditor(settings);editor.init(client,width,height);
                editor.resetLayout();
                if(Options.cfg.volume!=.2f||editor.snap(132,55,320)!=132)throw new AssertionError("layout reset");
                Options.cfg.widgets[1].x=-4096;
                ScrollHud.x[1]=1;ScrollHud.y[1]=5;ScrollHud.anchorX[1]=width-87;ScrollHud.anchorY[1]=5;
                ScrollHud.w[1]=82;ScrollHud.h[1]=103;
                editor.mouseClicked(10,10,0);editor.mouseDragged(40,20,0,30,10);
                if(ScrollHud.anchorX[1]+Options.cfg.widgets[1].x!=31)throw new AssertionError("map drag");
            }finally{Options.cfg=saved;saved.apply();}
            System.out.println("SETTINGS_OK");client.scheduleStop();
        }
    }
    public void onInitializeClient(){
        ClientTickEvents.END_CLIENT_TICK.register(c->{
            if(++ticks>1200){c.scheduleStop();return;}
            if(checked||c.getOverlay()!=null||c.currentScreen==null||ticks<30)return;
            checked=true;
            for(var slot:new net.minecraft.entity.EquipmentSlot[]{net.minecraft.entity.EquipmentSlot.CHEST,
                    net.minecraft.entity.EquipmentSlot.LEGS,net.minecraft.entity.EquipmentSlot.HEAD,net.minecraft.entity.EquipmentSlot.FEET})
                for(String style:new String[]{"huashan_set","shaolin_set","tang_set","demonic_set","hermit_set","sect_robe","qianzhi_boots","qingfeng_boots"})
                    Clothes.bake(slot,style);
            var track=new MotionTrack();
            for(int i=1;i<=kr.wuxia.Wire.Motion.LAUNCHER;i++){
                track.pose(i,.35f,true);
                if(!Float.isFinite(track.pitch)||track.weight<=0)throw new AssertionError("pose "+i);
                track.pose(i,1,true);
                if(i<10 && Math.abs(track.weight)>.0001f)throw new AssertionError("reset "+i);
            }
            for(int form:new int[]{1,2,3,4,5,13,14,15,31})for(int beat=0;beat<3;beat++){
                track.combo(form,beat,.47f,1.65f);
                if(!Float.isFinite(track.pitch+track.yaw+track.roll+track.twist)||track.weight<=0)throw new AssertionError("combo");
                track.combo(form,beat,1,1.65f);
                if(Math.abs(track.weight)>.0001f)throw new AssertionError("combo reset");
            }
            var clips=dev.kosmx.playerAnim.minecraftApi.PlayerAnimationRegistry.getModAnimations("wuxia_rpg");
            for(var grip:kr.wuxia.Grip.ALL)for(int i=0;i<3;i++){
                var name=BattleLayer.clip(grip,i);
                if(!(clips.get(name) instanceof dev.kosmx.playerAnim.core.data.KeyframeAnimation a)||a.endTick!=11)
                    throw new AssertionError("Bad clip "+name+" "+clips.keySet());
            }
            if(clips.size()!=37)throw new AssertionError("Animation count "+clips.size());
            if(c.getBakedModelManager().getModel(BattleLayer.TWIN)==c.getBakedModelManager().getMissingModel())throw new AssertionError("Unbaked twin blade");
            System.out.println("CLIPS_OK "+clips.size());
            int count=0;
            for(var id:Registries.ITEM.getIds()){
                if(!id.getNamespace().equals("wuxia_rpg"))continue;
                var item=Registries.ITEM.get(id);
                if(c.getItemRenderer().getModels().getModel(item)==c.getBakedModelManager().getMissingModel())
                    throw new AssertionError("Missing model "+id);
                var quads=c.getItemRenderer().getModels().getModel(item).getQuads(null,null,net.minecraft.util.math.random.Random.create(2));
                if(quads.size()<48 || quads.stream().anyMatch(q->q.getSprite().getContents().getId().getPath().equals("missingno")))
                    throw new AssertionError("Missing geometry or texture "+id+" "+quads.size());
                count++;
            }
            int effects=0;
            for(var id:net.minecraft.registry.Registries.SOUND_EVENT.getIds()){
                if(!id.getNamespace().equals("wuxia_rpg"))continue;
                if(c.getSoundManager().get(id)==null)throw new AssertionError("Missing sound "+id);
                effects++;
            }
            if(effects!=29)throw new AssertionError("sound events "+effects);
            if(count!=178)throw new AssertionError("models "+count);
            System.out.println("WUXIA_CLIENT_OK models="+count+" sounds="+effects);
            c.setScreen(new Display());
        });
    }
}
