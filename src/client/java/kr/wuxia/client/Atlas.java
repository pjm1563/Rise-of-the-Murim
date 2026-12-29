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
