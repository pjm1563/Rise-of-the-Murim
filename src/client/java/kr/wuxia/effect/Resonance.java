package kr.wuxia.effect;

import net.minecraft.client.render.VertexConsumer;
import org.joml.Matrix4f;
import static net.minecraft.util.math.MathHelper.*;

final class Resonance {
    private static final float TAU=2*PI;

    private static void point(VertexConsumer b,Matrix4f m,float x,float y,float z,int c){
        MurimEffectRenderer.vertex(b,m,x,y,z,c,.375f,.25f);
    }
    private static void stroke(VertexConsumer b,Matrix4f m,float x,float y,float z,float u,float v,float w,
                               float width,int head,int tail,boolean floor){
        float dx=u-x,dy=floor?w-z:v-y;
        float k=width/(float)Math.sqrt(dx*dx+dy*dy+.000001f);
        float a=-dy*k,h=floor?0:dx*k,d=floor?dx*k:0;
        point(b,m,x+a,y+h,z+d,head);point(b,m,x-a,y-h,z-d,head);
        point(b,m,u-a,v-h,w-d,tail);point(b,m,u+a,v+h,w+d,tail);
    }
    private static void ring(VertexConsumer b,Matrix4f m,float radius,float width,float spin,int n,int col,boolean floor){
        float x=radius*cos(spin),y=radius*sin(spin);
        for(int i=1;i<=n;i++){
            float phase=spin+i*TAU/n;
            float u=radius*cos(phase),v=radius*sin(phase);
            stroke(b,m,x,floor?.018f:y,floor?y:0,u,floor?.018f:v,floor?v:0,width,col,col,floor);
            x=u;y=v;
        }
    }
    private static void shard(VertexConsumer b,Matrix4f m,float x,float y,float z,float a,float length,float width,int edge,int light){
        float s=sin(a),c=cos(a);
        float u=x+c*length,v=y+s*length,h=x+c*length*.35f,k=y+s*length*.35f;
        point(b,m,x,y,z,light);point(b,m,h-s*width,k+c*width,z,edge);
        point(b,m,u,v,z,edge);point(b,m,h+s*width,k-c*width,z,light);
    }
    static void parry(VertexConsumer b,Matrix4f m,float t,int alpha,int detail){
        float out=t*(2-t);
        int gold=alpha|0xffae30,white=alpha|0xffffd6;
        ring(b,m,.14f+out*.68f,.026f*(1-t),t*1.8f,detail>0?20:10,gold,false);
        int n=detail==2?15:8;
        for(int i=0;i<n;i++){
            float a=i*TAU/n+.16f*sin(21*i);
            float r=.05f+out*(.21f+.08f*(i%4));
            shard(b,m,r*cos(a),r*sin(a)-t*t*.19f,0,a,(1-t)*(i%3==0?.61f:.29f),.026f,gold,white);
        }
        for(int i=0;i<4;i++)shard(b,m,0,0,.01f,i*PI*.5f+.52f,.60f*(1-out),.062f*(1-t),white,gold);
    }

    static void plum(VertexConsumer b,Matrix4f m,float t,int alpha,int detail){
        float bloom=sin(PI*clamp(t*1.35f,0,1));
        int rose=alpha|0xf43671,light=alpha|0xffdaea,heart=alpha|0xffcd54;
        float radius=.15f+bloom*.13f;
        for(int i=0;i<5;i++){
            float a=i*TAU/5+t*.6f;
            float dx=cos(a),dy=sin(a);
            for(int side=-1;side<=1;side+=2){
                float sx=-dy*side,sy=dx*side;
                point(b,m,0,0,0,rose);
                point(b,m,radius*(dx*.65f+sx*.45f),radius*(dy*.65f+sy*.45f),0,rose);
                point(b,m,radius*(dx+sx*.19f),radius*(dy+sy*.19f),.02f,light);
                point(b,m,dx*radius*.88f,dy*radius*.88f,.025f,light);
            }
            shard(b,m,0,0,.035f,a,.104f,.019f,heart,light);
        }
        if(detail==0)return;
        for(int i=0;i<(detail==2?11:6);i++){
            float a=i*2.4f+t*.75f,r=.17f+t*(.53f+.11f*(i%4));
            shard(b,m,cos(a)*r,sin(a)*r-t*t*.28f,.08f*sin(5*a),a+6*t,.125f,.043f,rose,light);
        }
    }

    static void venom(VertexConsumer b,Matrix4f m,float t,int alpha,int detail){
        int acid=alpha|0xbaff44,dark=alpha|0x44811a,ivory=alpha|0xf4ffb3;
        float bite=clamp(t*3,0,1),open=1-bite*bite;
        for(int side=-1;side<=1;side+=2){
            float x=side*(.19f+.09f*open),y=.12f+open*.27f;
            point(b,m,x-side*.075f,y,0,acid);point(b,m,x+side*.098f,y+.07f,0,dark);
            point(b,m,x+side*.04f,y-.16f,0,acid);point(b,m,x-side*.08f,y-.31f,0,ivory);
            stroke(b,m,x,y,0,x-side*.08f,y-.31f,0,.012f,ivory,acid,false);
            if(t>.3f)shard(b,m,x-side*.08f,y-.28f-(t-.3f)*.38f,0,-PI*.5f,.095f,.03f,acid,dark);
        }
        if(detail==0)return;
        for(int j=0;j<2;j++){
            float a=j*PI+t*3.4f,r=.34f+t*.19f;
            for(int i=0;i<10;i++){
                float u=a+i*.25f,v=u+.25f;
                stroke(b,m,cos(u)*r,sin(u)*r,0,cos(v)*r,sin(v)*r,0,.003f+i*.0027f,dark,acid,false);
            }
        }
    }

    static void quake(VertexConsumer b,Matrix4f m,float t,int alpha,int detail){
        float reach=.5f*clamp(t*2.1f,0,1);
        int glow=alpha|0xffb842,ash=alpha|0x64352b;
        int n=detail==2?11:6;
        for(int i=0;i<n;i++){
            float a=i*TAU/n+.17f*sin(i*57);
            float x=0,z=0;
            for(int j=1;j<=5;j++){
                float r=reach*j*(.173f+.024f*cos(111*i));
                float k=a+.12f*sin(42*i+j*3);
                float u=cos(k)*r,v=sin(k)*r;
                stroke(b,m,x,.019f,z,u,.019f,v,.013f,ash,ash,true);
                stroke(b,m,x,.023f,z,u,.023f,v,.006f,glow,alpha|0xff7131,true);
                if(detail>0&&j==3)stroke(b,m,x,.022f,z,x+.19f*reach*cos(a+.72f),.022f,z+.19f*reach*sin(a+.72f),.005f,glow,ash,true);
                x=u;z=v;
            }
        }
        if(detail>0)ring(b,m,reach,.006f*(1-t),0,24,glow,true);
    }
    static void frost(VertexConsumer b,Matrix4f m,float t,int alpha,int detail){
        int blue=alpha|0x379aca,ice=alpha|0xcbffff;
        int n=detail>0?12:6;
        float rise=sin(t*PI),r=.18f+.18f*t;
        ring(b,m,r,.009f,.16f,12,ice,true);
        for(int i=0;i<n;i++){
            float a=TAU*i/n;
            float x=cos(a),z=sin(a),h=rise*((i&1)==0?.255f:.17f);
            float tip=(i&1)==0?.46f:.36f;
            for(int s=-1;s<=1;s+=2){
                point(b,m,x*.07f,.023f,z*.07f,blue);
                point(b,m,x*.27f+z*s*.077f,h*.46f+.023f,z*.27f-x*s*.077f,blue);
                point(b,m,x*tip,h+.023f,z*tip,ice);
                point(b,m,x*.26f,h*.69f+.023f,z*.26f,ice);
            }
        }
    }
    static void meridians(VertexConsumer b,Matrix4f m,float t,int alpha,int detail){
        int n=detail==2?24:12;
        for(int j=0;j<2;j++){
            int color=alpha|(j==0?0xffc970:0x39f6d6);
            float x=0,y=0,z=0;
            for(int i=0;i<=n;i++){
                float q=(float)i/n,h=clamp(1.5f*t-.53f*(1-q),0,1),r=.26f-.14f*h;
                float a=j*PI+h*9+t*4;
                float u=r*cos(a),v=.033f+h*.86f,w=r*sin(a);
                if(i>0&&v>y){
                    float width=.005f+q*.012f;
                    stroke(b,m,x,y,z,u,v,w,width,color,alpha|0xffffd7,false);
                }
                x=u;y=v;z=w;
            }
        }
        if(detail>0)ring(b,m,.17f+.21f*t,.008f,t*PI,20,alpha|0x78ffcb,true);
    }
}
