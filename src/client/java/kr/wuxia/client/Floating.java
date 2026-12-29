package kr.wuxia.client;

import kr.wuxia.Wire;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.util.math.Vec3d;
import java.util.*;

final class Floating {
    record Hit(int id,Vec3d origin,String label,int rgb,long start,int slot){}
    static final ArrayDeque<Hit> pool=new ArrayDeque<>();
    static final int[] colors={0xfff2d6,0xffcf56,0x94ef92,0xb4d567,0xffd957,0xc4a575};
    static int next;
    static void register(){
        ClientPlayNetworking.registerGlobalReceiver(Wire.Number.ID,(v,ctx)->{
            var c=ctx.client();if(c.world==null||v.style()>=colors.length)return;
            var e=c.world.getEntityById(v.actor());if(e==null)return;
            var txt=String.format(Locale.ROOT,"%.1f",v.amount());
            String label=switch(v.style()){case 1->"✦ "+txt;case 2->"+"+txt;case 4->"◇";case 5->"◆";default->txt;};
            if(pool.size()>=32)pool.removeFirst();
            pool.add(new Hit(v.actor(),e.getPos().add(0,e.getHeight()+.15,0),label,colors[v.style()],System.nanoTime(),next++%5));
            ScrollHud.combat=System.currentTimeMillis();
        });
        WorldRenderEvents.AFTER_ENTITIES.register(ctx->{
            long now=System.nanoTime();
            while(!pool.isEmpty()&&now-pool.getFirst().start>900000000L)pool.removeFirst();
            var c=MinecraftClient.getInstance();var m=ctx.matrixStack();var w=Options.cfg.widgets[4];
            if(c.world==null||c.player==null||m==null||ctx.consumers()==null||!w.visible||c.options.hudHidden)return;
            for(var a:pool){
                var e=c.world.getEntityById(a.id);
                if(e!=null&&!c.player.canSee(e)||e==c.player&&c.options.getPerspective().isFirstPerson())continue;
                Vec3d pos=a.origin.subtract(ctx.camera().getPos());
                if(pos.lengthSquared()>1024)continue;
                float t=(now-a.start)/900000000f;
                float s=.026f*w.scale*Options.cfg.globalHudScale*(Options.cfg.still?1:1.19f-.19f*Math.min(1,t*4));
                m.push();
                m.translate(pos.x,pos.y+(Options.cfg.still?.12:t*(1.8-t))+.13*(a.slot%3),pos.z);
                m.multiply(ctx.camera().getRotation());
                m.scale(-s,-s,s);
                int alpha=(int)(255*w.opacity*Math.min(1,(1-t)*4));
                if(alpha>5)c.textRenderer.draw(a.label,-c.textRenderer.getWidth(a.label)/2f+(a.slot-2)*9,0,(alpha<<24)|a.rgb,
                    true,m.peek().getPositionMatrix(),ctx.consumers(),TextRenderer.TextLayerType.NORMAL,0,LightmapTextureManager.MAX_LIGHT_COORDINATE);
                m.pop();
            }
        });
    }
}
