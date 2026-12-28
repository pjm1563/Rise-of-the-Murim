package kr.wuxia.client;

import java.util.ArrayDeque;
import kr.wuxia.Wire;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.util.math.Box;

final class HitboxView {
    private record Trace(Wire.Bounds shape,long expires){}
    private static final ArrayDeque<Trace> samples=new ArrayDeque<>();
    static boolean active(){return !samples.isEmpty();}
    static void clear(){samples.clear();}
    static void register(){
        ClientPlayNetworking.registerGlobalReceiver(Wire.Bounds.ID,(v,c)->{
            if(v.style()<0){clear();return;}
            if(samples.size()>=96)samples.removeFirst();
            samples.addLast(new Trace(v,System.nanoTime()+900_000_000L));
        });
        WorldRenderEvents.AFTER_ENTITIES.register(ctx->{
            long now=System.nanoTime();
            while(!samples.isEmpty()&&samples.peekFirst().expires<now)samples.removeFirst();
            if(samples.isEmpty()||ctx.consumers()==null||ctx.matrixStack()==null)return;
            var m=ctx.matrixStack();
            var camera=ctx.camera().getPos();
            var lines=ctx.consumers().getBuffer(RenderLayer.getLines());
            m.push();
            m.translate(-camera.x,-camera.y,-camera.z);
            for(var trace:samples){
                var v=trace.shape();
                var b=v.box();
                int style=v.style();
                WorldRenderer.drawBox(m,lines,b,style==1?1f:.12f,style==1?.32f:1f,style==0?1f:.25f,.85f);
                if(v.arc()<=0)continue;
                var center=b.getCenter();
                double r=b.getLengthX()*.5;
                for(int i=0;i<=44;i++){
                    double a=Math.toRadians(v.yaw()-v.arc()+2*v.arc()*i/44);
                    var pos=center.add(-Math.sin(a)*r,.08,Math.cos(a)*r);
                    WorldRenderer.drawBox(m,lines,new Box(pos,pos).expand(.032),1,.85f,.23f,1);
                }
            }
            m.pop();
        });
    }
}
