package kr.wuxia.effect;

import static kr.wuxia.effect.MurimEffectRenderer.vertex;
import static net.minecraft.util.math.MathHelper.*;
import net.minecraft.client.render.VertexConsumer;
import org.joml.Matrix4f;
import org.joml.Vector3f;

final class SealChains {
    private static final float[] X={1,.73f,-.73f,-1,-1,-.73f,.73f,1};
    private static final float[] Y={.46f,1,1,.46f,-.46f,-1,-1,-.46f};

    private static void point(VertexConsumer b,Matrix4f m,Vector3f p,Vector3f u,Vector3f v,float x,float y,int col){
        vertex(b,m,p.x+u.x*x+v.x*y,p.y+u.y*x+v.y*y,p.z+u.z*x+v.z*y,col,.375f,.25f);
    }
    private static void link(VertexConsumer b,Matrix4f m,Vector3f p,Vector3f tangent,Vector3f side,int edge,int dark,int light,boolean fine){
        int step=fine?1:2;
        for(int i=0;i<8;i+=step){
            int j=(i+step)&7;
            int outer=i<3?light:i<6?edge:dark;
            point(b,m,p,tangent,side,X[i],Y[i],outer);
            point(b,m,p,tangent,side,X[j],Y[j],outer);
            point(b,m,p,tangent,side,X[j]*.61f,Y[j]*.45f,dark);
            point(b,m,p,tangent,side,X[i]*.61f,Y[i]*.45f,edge);
        }
    }
    static void draw(VertexConsumer b,Matrix4f m,MurimEffectEntity e,float delta,int detail){
        var target=e.captive();
        if(target==null||!target.isAlive()||target.isRemoved())return;
        var diff=target.getLerpedPos(delta).subtract(e.getPos());
        if(diff.lengthSquared()>100)return;
        float time=e.age+delta,since=time-e.tightened();
        float reveal=clamp(time/8f,0,1),fade=clamp((kr.wuxia.TalismanType.BIND_TICKS-since)/6,0,1);
        float tighten=sin(clamp(since/6,0,1)*PI);
        float x=(float)diff.x,y=(float)diff.y,z=(float)diff.z;
        float width=Math.min(2,target.getWidth()*.76f)+.122f+.17f*(1-fade)-tighten*.04f;
        float height=Math.min(4,target.getHeight());
        boolean gold=e.kind()==MurimEffectType.TALISMAN_FORMATION;
        int alpha=Math.round(248*fade)<<24;
        int edge=alpha|(gold?0xffba3c:0xb471ff),dark=alpha|(gold?0x67380f:0x33185a);
        int light=alpha|(gold?0xfff6bc:0xf4dfff);
        var p=new Vector3f();var u=new Vector3f();var v=new Vector3f();var normal=new Vector3f();
        int arms=detail==0?2:gold?3:2;
        boolean fine=detail>=2;
        for(int strand=0;strand<arms;strand++){
            float a=2*PI*strand/arms+.37f;
            float r=e.scale()*.74f,rootX=cos(a)*r,rootZ=sin(a)*r;
            float dx=x+cos(a)*width-rootX,dz=z+sin(a)*width-rootZ;
            float h=height*(gold?.30f+.08f*strand:.32f);
            float span=Math.max(.18f,(float)Math.sqrt(dx*dx+dz*dz+(y+h)*(y+h)));
            float turn=PI*(gold?1.38f:strand==0?1.82f:-1.82f);
            int rise=clamp(Math.round(span/(fine?.16f:.24f)),4,fine?24:15);
            int wrap=clamp(Math.round(Math.abs(turn)*width/(fine?.171f:.24f)),7,fine?36:17);
            int total=rise+wrap;
            float lastX=rootX,lastY=.07f,lastZ=rootZ;
            for(int i=1;i<=total;i++){
                float t=clamp(i/(float)rise,0,1),s=Math.max(0,(i-rise)/(float)wrap);
                float phase=a+turn*s;
                float px=rootX+dx*t+width*(cos(phase)-cos(a));
                float py=lerp(t,.07f,y+h)+height*.4f*s+sin(PI*t)*(.09f+.16f*(1-tighten));
                float pz=rootZ+dz*t+width*(sin(phase)-sin(a));
                u.set(px-lastX,py-lastY,pz-lastZ);
                float len=u.length();
                if(len>.0001f){
                    u.div(len);
                    p.set(px+lastX,py+lastY,pz+lastZ).mul(.5f);
                    if(Math.abs(u.y)>.92f)v.set(1,0,0);else v.set(0,1,0);
                    normal.set(u).cross(v).normalize();
                    v.set(normal).cross(u).mul(.76f).fma((i&1)==0?.65f:-.65f,normal);
                    float grow=clamp(reveal*total-i+1,0,1);
                    v.mul((fine?.085f:.097f)*grow);
                    u.mul(len*.67f*grow);
                    boolean glint=Math.abs(i-since*total/8)<1.5f;
                    int enamel=i%5==0?alpha|0xffb856:edge;
                    link(b,m,p,u,v,glint?light:enamel,dark,glint?alpha|0xffffff:light,fine);
                }
                lastX=px;lastY=py;lastZ=pz;
                if(i>=reveal*total)break;
            }
            if(!gold&&strand==0&&fine){
                for(int j=0;j<2;j++){
                    float at=(.5f+j)/1.82f;
                    float lock=clamp((reveal*total-rise-wrap*at)/2,0,1);
                    if(lock<=0)continue;
                    float phase=a+turn*at;
                    float radius=width+.034f;
                    p.set(x+cos(phase)*radius,y+h+height*.4f*at,z+sin(phase)*radius);
                    float size=Math.min(.18f,height*.11f)*lock*(1+tighten*.2f);
                    u.set(-sin(phase),1,cos(phase)).mul(size*.58f);
                    v.set(-sin(phase),-1,cos(phase)).mul(size*.58f);
                    link(b,m,p,u,v,alpha|0xffbd4c,dark,alpha|0xfff0bf,true);
                    u.mul(.52f);v.mul(.52f);
                    point(b,m,p,u,v,-1,-1,light);point(b,m,p,u,v,1,-1,edge);
                    point(b,m,p,u,v,1,1,alpha|0xffda78);point(b,m,p,u,v,-1,1,edge);
                }
            }
        }
    }
}
