package kr.wuxia.client;

import kr.wuxia.Wire;
import kr.wuxia.Market;
import kr.wuxia.Wonders;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.minecraft.util.math.*;
import net.minecraft.world.Heightmap;
import java.util.*;

final class Atlas {
    record Pin(String name,int x,int z){}
    final Map<String,Pin> pins=new LinkedHashMap<>();
    Pin[] visible=new Pin[0];
    static final int LIMIT=2048;
    final int[] xs=new int[LIMIT],zs=new int[LIMIT],colors=new int[LIMIT];
    final it.unimi.dsi.fastutil.longs.LongOpenHashSet charted=new it.unimi.dsi.fastutil.longs.LongOpenHashSet(LIMIT);
    int retry;
    int size,cursor,zoom=16,lastX,lastZ;
    boolean sampled;
    Object dimension;
    void clear(){pins.clear();visible=new Pin[0];charted.clear();size=cursor=retry=0;dimension=null;sampled=false;}
    void marker(Wire.Marker m){
        if(m.key().isEmpty()){clear();return;}
        if(m.remove())pins.remove(m.key());
        else {var pos=BlockPos.fromLong(m.pos());pins.put(m.key(),new Pin(m.key(),pos.getX(),pos.getZ()));}
        visible=pins.values().toArray(Pin[]::new);
    }
    void sample(MinecraftClient c){
        if(c.world.getRegistryKey()!=dimension){dimension=c.world.getRegistryKey();charted.clear();size=cursor=retry=0;sampled=false;}
        var chunk=c.player.getChunkPos();
        if(lastX==chunk.x&&lastZ==chunk.z&&(sampled||c.player.age<retry))return;
        retry=c.player.age+5;
        lastX=chunk.x;lastZ=chunk.z;sampled=true;
        for(int dx=-1;dx<=1;dx++)for(int dz=-1;dz<=1;dz++){
            int x=chunk.x+dx,z=chunk.z+dz;
            if(!c.world.getChunkManager().isChunkLoaded(x,z)){sampled=false;continue;}
            if(!charted.add(ChunkPos.toLong(x,z)))continue;
            if(size==LIMIT)charted.remove(ChunkPos.toLong(xs[cursor],zs[cursor]));
            int bx=x*16+8,bz=z*16+8;
            int h=c.world.getTopY(Heightmap.Type.WORLD_SURFACE,bx,bz)-1;
            var pos=new BlockPos(bx,h,bz);
            int rgb=c.world.getBlockState(pos).getMapColor(c.world,pos).color;
            xs[cursor]=x;zs[cursor]=z;colors[cursor]=0xff000000|rgb;
            cursor=(cursor+1)%LIMIT;size=Math.min(LIMIT,size+1);
        }
    }
    void compass(DrawContext d,MinecraftClient c){
        var p=c.player;var a=Options.cfg;var f=c.textRenderer;
        int px=p.getBlockX(),pz=p.getBlockZ(),s=a.zoom;
        double yaw=a.rotate?Math.toRadians(180-p.getYaw()):0;
        double sin=Math.sin(yaw),cos=Math.cos(yaw);
        for(int j=-34;j<34;j++){
            int half=Math.min(34,48-Math.abs(j));d.fill(41-half,41+j,41+half,42+j,0xf018201e);
        }
        int cell=16/s;
        for(int i=0;i<size;i++){
            int dx=xs[i]*16+8-px,dz=zs[i]*16+8-pz;
            if(Math.abs(dx)>40*s||Math.abs(dz)>40*s)continue;
            int x=(int)Math.round((cos*dx-sin*dz)/s),y=(int)Math.round((sin*dx+cos*dz)/s);
            int radius=Math.max(1,cell/2);
            if(Math.max(Math.abs(x),Math.abs(y))+radius>36||Math.abs(x)+Math.abs(y)+cell>51)continue;
            d.fill(41+x-radius,41+y-radius,41+x+radius,41+y+radius,colors[i]);
        }
        for(var pin:visible){
            int dx=pin.x-px,dz=pin.z-pz;
            int x=(int)((cos*dx-sin*dz)/s),y=(int)((sin*dx+cos*dz)/s);
            if(Math.hypot(x,y)<30)Ink.sprite(d,33+x,31+y,80,64,16,16);
        }
        Ink.sprite(d,1,1,0,64,80,80);
        double facing=a.rotate?Math.PI:Math.toRadians(p.getYaw());
        int x=41-(int)Math.round(Math.sin(facing)*5),y=41+(int)Math.round(Math.cos(facing)*5);
        d.fill(39,39,43,43,Ink.PAPER);d.fill(x-1,y-1,x+2,y+2,Ink.JADE);
        d.drawCenteredTextWithShadow(f,"N",41+(int)(sin*28),37-(int)(cos*28),Ink.GOLD);
        if(a.showZone){
            var key=c.world.getBiome(p.getBlockPos()).getKey().orElse(null);
            if(key!=null){
                String zone=net.minecraft.text.Text.translatable(key.getValue().toTranslationKey("biome")).getString();
                Ink.panel(d,1,78,80,15,4);
                String name=f.trimToWidth(zone,66);
                d.drawText(f,name,41-f.getWidth(name)/2,82,0xff362419,false);
            }
        }
        if(a.coords||a.clock)d.drawCenteredTextWithShadow(f,(a.coords?px+" "+pz:"")+(a.clock?"  "+((c.world.getTimeOfDay()/1000+6)%24)+"h":""),41,94,Ink.PAPER);
    }
    void draw(DrawContext d,MinecraftClient c,int x,int y,int r,int scale){
        if(c.player==null)return;
        int px=c.player.getBlockX(),pz=c.player.getBlockZ();
        int west=x-r,north=y-r,east=x+r,south=y+r;
        d.fill(west-1,north-1,east+1,south+1,0xffb19562);
        d.fill(west,north,east,south,0xeb101d22);
        d.enableScissor(west,north,east,south);
        int cell=Math.max(1,16/scale);
        int range=(r+cell)*scale;
        for(int i=0;i<size;i++){
            if(Math.abs(xs[i]*16-px)>range||Math.abs(zs[i]*16-pz)>range)continue;
            int a=x+Math.floorDiv(xs[i]*16-px,scale),b=y+Math.floorDiv(zs[i]*16-pz,scale);
            if(a>=east||b>=south||a+cell<=west||b+cell<=north)continue;
            d.fill(a,b,a+cell,b+cell,colors[i]);
        }
        for(Pin p:visible){
            int a=x+(p.x-px)/scale,b=y+(p.z-pz)/scale;
            if(a<west||a>=east||b<north||b>=south)continue;
            d.fill(a-2,b-2,a+3,b+3,0xffffb954);
            if(r>50){
                String label=p.name;
                for(var region:kr.wuxia.Region.values())if(region.village.equals(label))label=region.town;
                label=Wonders.label(label);
                d.drawTextWithShadow(c.textRenderer,label,a+4,b-4,0xffffedc1);
            }
        }
        d.fill(x-2,y-2,x+3,y+3,0xffffffff);
        float yaw=c.player.getYaw()*.01745329f;
        int ax=x-Math.round(MathHelper.sin(yaw)*6),az=y+Math.round(MathHelper.cos(yaw)*6);
        d.fill(ax-1,az-1,ax+2,az+2,0xff70f6e0);
        d.drawTextWithShadow(c.textRenderer,"N",x-3,north+3,0xffffffff);
        d.disableScissor();
    }
    static final class Full extends Screen {
        Full(){super(Text.literal("강호 지도  ·  휠로 확대 / 축소  ·  ESC 닫기"));}
        private boolean places;
        @Override protected void init(){
            addDrawableChild(new Ink.Button(6,5,62,18,places?"장터 지도":"기연 지도",()->{
                places=!places;clearChildren();init();
            }));
            if(places){
                int size=Math.min(95,(width-8)/4);
                for(int i=0;i<Wonders.NAMES.length;i++){
                    int n=i;
                    addDrawableChild(new Ink.Button((width-4*size)/2+size*(i%4),height-42+i/4*20,size-2,18,Wonders.NAMES[i],()->{
                        WuxiaClient.send(228+n);close();
                    }));
                }
                return;
            }
            int w=Math.min(82,(width-10)/5);
            for(int i=0;i<Market.routes();i++){
                int index=i;
                boolean regional=i>=Market.TOWNS.length;
                int x=regional?(width-w*4)/2+w*(i-Market.TOWNS.length):(width-w*5)/2+w*i;
                addDrawableChild(new Ink.Button(x,height-(regional?42:22),w-2,18,Market.name(i),()->{
                    WuxiaClient.send(210+index);close();
                }));
            }
        }
        @Override public boolean shouldPause(){return false;}
        @Override public boolean mouseScrolled(double x,double y,double h,double v){
            var a=WuxiaClient.atlas;a.zoom=Math.clamp(v>0?a.zoom/2:a.zoom*2,1,128);return true;
        }
        @Override public void render(DrawContext d,int x,int y,float delta){
            super.render(d,x,y,delta);int r=Math.min(width,height)/2-46;
            var a=WuxiaClient.atlas;a.draw(d,client,width/2,height/2,r,a.zoom);
            d.drawCenteredTextWithShadow(textRenderer,width<420?Text.literal(places?"기연 지도":"강호 지도"):title,width/2,6,0xffffeabc);
        }
    }
}
