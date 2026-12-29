package kr.wuxia.effect;

import static kr.wuxia.effect.MurimEffectType.*;
import static net.minecraft.util.math.MathHelper.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;

final class Brushwork {
    private static final int[] TRIGRAMS={7,3,5,1,0,4,2,6};

    private static void v(VertexConsumer b,Matrix4f m,float x,float y,float z,int c){
        MurimEffectRenderer.vertex(b,m,x,y,z,c,.375f,.25f);
    }

    private static void petal(VertexConsumer b,Matrix4f m,float x,float y,float z,float angle,
                              float length,float width,int rim,int core,boolean round){
        float dx=cos(angle),dy=sin(angle),u=x+dx*length,w=y+dy*length;
        float h=round?.67f:.38f;
        float a=x+dx*length*h,d=y+dy*length*h;
        float px=dy*width,py=-dx*width;
        for(int side=-1;side<=1;side+=2){
            v(b,m,x,y,z,core);
            v(b,m,a+px*side,d+py*side,z,rim);
            v(b,m,u+(round?px*.55f*side:0),w+(round?py*.55f*side:0),z,rim);
            v(b,m,round?x+dx*length*.85f:u,round?y+dy*length*.85f:w,z+.012f,core);
        }
    }

    private static void band(VertexConsumer b,Matrix4f m,float start,float end,float r,float width,float y,
                             int edge,int root,float wave,float phase,int count){
        float x=0,h=0,z=0,a=0,d=0,f=0;
        for(int i=0;i<=count;i++){
            float u=(float)i/count,angle=start+u*(end-start),sx=sin(angle),cz=cos(angle);
            float taper=sin(u*PI)*(.52f+.84f*u);
            float w=width*taper;
            float lift=y+wave*sin(phase+5.4f*angle);
            float nx=sx*r,nz=(cz-1)*r;
            float ax=nx-sx*w,ay=lift-w*.43f,az=nz-cz*w;
            if(i>0){
                v(b,m,x,h,z,edge);v(b,m,a,d,f,root);
                v(b,m,ax,ay,az,root);v(b,m,nx,lift,nz,edge);
            }
            x=nx;h=lift;z=nz;a=ax;d=ay;f=az;
        }
    }

    static void blade(MatrixStack stack,VertexConsumer b,MurimEffectEntity e,float t,int color,boolean fine){
        var type=e.kind();
        int beat=Math.abs(e.stroke()),dir=e.stroke()<0?-1:1;
        boolean heavy=type==SLASH_HEAVY||type==SLASH_SUNDER||type==SLASH_OVERLORD;
        boolean flow=type==SLASH_RIVER||type==SLASH_SILK;
        boolean frost=type==SKILL_GLACIER||type==SLASH_GLACIAL||type==SLASH_FROST||type==SLASH_MOON;
        boolean plum=type==SLASH_PLUM||type==SKILL_BLOSSOMS;
        boolean fire=type==SKILL_SCYTHE||type==SKILL_DRAGON||type==SLASH_SUNSET||type==SLASH_BLOOD||type==SLASH_ECLIPSE||type==SLASH_SUN||type==SLASH_SUNDER;
        boolean fan=type==SLASH_FAN;
        boolean twin=type==SLASH_TWIN;
        int alpha=color>>>24,white=alpha<<24|0xfffbe9,gold=alpha<<24|0xffdc8e;
        int accent=alpha<<24|(plum?0xf53769:heavy?0xbe692e:fire||type==SLASH_CRESCENT?0xb71936:
            type==SLASH_BAMBOO||twin?0x037264:frost||flow?0x2473bf:color&0xffffff);
        float tilt=twin?39:beat==3?-66:heavy?-12:type==SLASH_CRESCENT?-49:fan?-9:beat==2?-5:plum?-23:-19;
        float sweep=type.form==Form.SWEEP?1.40f:1.18f;
        float from=sweep*(-1+2*Math.max(0,(t-.32f)/.68f));
        float to=sweep*(-.32f+1.32f*Math.min(1,t*3.8f));
        float radius=(heavy?.95f:.79f)+t*.19f;
        float weight=heavy?.31f:plum?.196f:flow?.083f:type==SLASH_CRESCENT?.205f:.146f;
        int count=fine?22:12;
        float wave=flow?.094f:0;
        stack.scale(dir,1,1);
        for(int j=0;j<(twin?2:1);j++){
            stack.push();
            stack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(j==0?tilt:-tilt));
            stack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(plum?-6:-12));
            var m=stack.peek().getPositionMatrix();
            float a=j==0?from:-from,c=j==0?to:-to;
            if(heavy)band(b,m,a,c,radius-.018f,.37f,-.011f,alpha<<24|0x392737,0x180f15,0,0,count);
            band(b,m,a,c,radius,weight,0,accent,color&0xffffff,wave,-8*t,count);
            band(b,m,a,c,radius+.002f,weight*.34f,.005f,white,color,wave,-8*t,count);
            if(fine){
                band(b,m,a*.99f,c*.91f,radius*1.06f,.016f,.036f,heavy||fire?gold:color,accent&0xffffff,wave,-8*t+.6f,count);
                band(b,m,a*.94f,c*.88f,radius*.86f,.029f,-.054f,accent,color&0xffffff,wave,-8*t-.7f,count);
                if(flow)band(b,m,a,c,radius*.93f,.024f,.04f,white,accent&0xffffff,wave*1.2f,-8*t+2,count);
            }
            if(fan){
                for(int i=0;i<9;i++){
                    float q=(a+(c-a)*i/8)*.88f,tip=radius*cos(q);
                    float dx=sin(q)*radius;
                    v(b,m,-.013f,-.06f,-radius*.84f,gold);v(b,m,.013f,-.06f,-radius*.84f,gold);
                    v(b,m,dx+.008f,0,tip-radius,color);v(b,m,dx-.008f,0,tip-radius,white);
                }
            }
            if(fine&&j==0){
                for(int i=0;i<(plum||frost||fire?13:7);i++){
                    float u=(i*.618034f+.13f)%1,q=a+(c-a)*u;
                    float x=sin(q)*(radius+t*.31f),z=(cos(q)-1)*radius;
                    float y=(.045f+t*(plum?.22f:.44f))*sin(8*i+.7f)+(fire?.31f*t:0)-(plum?.68f:.28f)*t*t;
                    float len=(.06f+.05f*(i%3))*(1-.65f*t);
                    if(plum&&(i==3||i==8||i==11)){
                        for(int k=0;k<5;k++){
                            float phase=2*PI*k/5+t+i;
                            petal(b,m,x,y,z,phase,len*1.04f,len*.48f,white,accent,true);
                            petal(b,m,x,y,z+.014f,phase+.54f,len*.41f,len*.09f,gold,accent,false);
                        }
                    }else if(plum||type==SLASH_BAMBOO)
                        petal(b,m,x,y,z,4*t+5*i,len,plum?len*.53f:len*.17f,color,accent,plum);
                    else if(fire||heavy||frost)petal(b,m,x,y,z,1.57f-q,len*1.66f,len*.19f,frost?color:gold,fire?accent:white,false);
                    else petal(b,m,x,y,z,.12f*sin(i+t),len,len*.106f,color,white,false);
                }
            }
            stack.pop();
        }
    }

    static void scatter(VertexConsumer b,Matrix4f m,MurimEffectType type,float t,int color){
        boolean poison=type==THROW_POISON||type==THROW_VIPER||type==THROW_SOUL||type==SKILL_RAIN;
        boolean spin=type==THROW_SHURIKEN||type==TRAIL_SHURIKEN;
        boolean flower=type==THROW_PLUM;
        int spokes=spin?4:flower?5:poison?3:8;
        int core=(color&0xff000000)|(poison?0x653784:flower?0xe13065:0xfffbd8);
        for(int i=0;i<spokes;i++){
            float angle=2*PI*i/spokes+(spin?10:poison?-4:1.4f)*t;
            float r=poison?.08f+.1f*t:spin?.065f:flower?.035f:.09f+.31f*t;
            float len=(spin?.22f:poison?.16f:.18f)*(1-.45f*t);
            petal(b,m,r*cos(angle),r*sin(angle),poison?-t*.55f:0,angle+(spin?.83f:poison?1.25f:0),
                len,len*(flower?.59f:spin?.26f:.145f),color,core,flower);
        }
    }

    static void cord(VertexConsumer b,Matrix4f m,float t,int color,float reach,boolean spear,boolean fine){
        int n=fine?26:13,hi=(color&0xff000000)|0xffffe0;
        float length=spear?1.62f:reach;
        float amplitude=spear?.105f:Math.min(.46f,reach*.14f);
        for(int j=0;j<(fine?2:1);j++){
            float x=0,y=0,z=0,w=0;
            for(int i=0;i<=n;i++){
                float u=(float)i/n,k=sin(PI*u),phase=u*(spear?12.56f:6.28f)-9*t+j*(spear?PI:.46f);
                float a=amplitude*k*cos(phase),d=amplitude*k*sin(phase)*(spear?1:.64f);
                float f=(u-1)*length,r=(j==1?.009f:.024f)*k;
                if(i>0){
                    int edge=j==1?color:(i%3==1?hi:color);
                    v(b,m,x-w,y-w,z,edge);v(b,m,x+w,y+w,z,hi);
                    v(b,m,a+r,d+r,f,hi);v(b,m,a-r,d-r,f,edge);
                }
                x=a;y=d;z=f;w=r;
            }
        }
        for(int i=0;i<6;i++)petal(b,m,0,0,0,PI*i/3+t*.5f,(i%3==0?.32f:.13f)*(1-t),.016f,color,hi,false);
    }

    static void ritual(VertexConsumer b,Matrix4f m,MurimEffectType type,float t,int color,boolean fine){
        int alpha=color>>>24;
        int core=(alpha<<24)|0xfff4c9;
        float bloom=sin(t*PI);
        switch(type){
            case TALISMAN_ICE,SKILL_NORTH,TALISMAN_FIRE,SKILL_VOLCANIC,SKILL_EMBER,SKILL_DEMON->{
                boolean frost=type==TALISMAN_ICE||type==SKILL_NORTH;
                int count=fine?12:6;
                for(int i=0;i<count;i++){
                    float a=2*PI*i/count;
                    float x=cos(a),y=sin(a),height=(.135f+.075f*sin(i*7.61f))*bloom;
                    float r=.34f+.035f*cos(i*11);
                    float bend=frost?0:.065f*sin(t*11+i);
                    float w=frost?.029f:.044f;
                    float tx=x*(r+.06f)-bend*y,ty=y*(r+.06f)+bend*x;
                    for(int side=-1;side<=1;side+=2){
                        v(b,m,r*x,r*y,.007f,core);
                        v(b,m,r*x+y*w*side,r*y-x*w*side,.006f,color);
                        v(b,m,tx,ty,height+.005f,frost?core:color&0xffffff);
                        v(b,m,(r+.017f)*x,(r+.017f)*y,height*.38f+.005f,side>0?color:core);
                    }
                }
            }
            case TALISMAN_THUNDER,TALISMAN_STRIKE,SKILL_ARRAY->{
                for(int i=0;i<(fine?5:3);i++){
                    float a=2*PI*i/(fine?5:3),x=cos(a)*.31f,y=sin(a)*.31f;
                    float px=x,py=y,z=.01f;
                    for(int j=1;j<=7;j++){
                        float seed=i*38.2f+j*17.1f+(int)(t*14)*6.62f;
                        float nx=x*(1-j*.11f)+.04f*sin(seed),ny=y*(1-j*.11f)+.037f*cos(5*seed);
                        float h=.01f+j*.054f*bloom;
                        v(b,m,px-.006f,py,z,color);v(b,m,px+.006f,py,z,core);
                        v(b,m,nx+.006f,ny,h,core);v(b,m,nx-.006f,ny,h,color);
                        px=nx;py=ny;z=h;
                    }
                }
            }
            case TALISMAN_HEAL,SKILL_SPRING,SKILL_CHIME,SKILL_IRON->{
                int n=fine?16:8;
                for(int i=0;i<n;i++){
                    float a=2*PI*i/n;
                    float r=(i%2==0?.27f:.185f)*(.36f+.64f*bloom);
                    float dx=cos(a),dy=sin(a);
                    for(int side=-1;side<=1;side+=2){
                        v(b,m,0,0,.016f,core);
                        v(b,m,r*.55f*dx+.047f*dy*side,r*.55f*dy-.047f*dx*side,.036f,color);
                        v(b,m,r*dx,r*dy,r*.63f,core);
                        v(b,m,r*.64f*dx,r*.64f*dy,r*.2f,(alpha/2)<<24|0xfffbca);
                    }
                }
            }
            case SKILL_MIASMA,SKILL_FOG->{
                for(int i=0;i<(fine?3:2);i++){
                    float a=t*4+2*PI*i/3,x=.16f*cos(a),y=.16f*sin(a);
                    for(int j=1;j<=16;j++){
                        float u=j/16f,r=.16f+u*.28f;
                        float nx=cos(a+u*3.8f)*r,ny=sin(a+u*3.8f)*r;
                        float z=.01f+.17f*u*bloom;
                        v(b,m,x,y,z-.011f,color);v(b,m,x,y,z+.02f,0x007fed38);
                        v(b,m,nx,ny,z+.03f,0x007fed38);v(b,m,nx,ny,z,alpha<<24|0xaaff39);
                        x=nx;y=ny;
                    }
                }
            }
            default->{}
        }
    }

    private static void bar(VertexConsumer b,Matrix4f m,float l,float r,float y,int color){
        v(b,m,l,y,0,color);v(b,m,r,y,0,color);
        v(b,m,r,y+.009f,0,color);v(b,m,l,y+.009f,0,color);
    }

    static void trigrams(VertexConsumer b,MatrixStack stack,int color){
        stack.push();
        stack.translate(0,0,.018f);
        for(int bits:TRIGRAMS){
            var m=stack.peek().getPositionMatrix();
            for(int j=0;j<3;j++){
                float y=.425f+.018f*j;
                if((bits&(1<<j))!=0)bar(b,m,-.051f,.051f,y,color);
                else{
                    bar(b,m,-.051f,-.009f,y,color);
                    bar(b,m,.009f,.051f,y,color);
                }
            }
            stack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(45));
        }
        stack.pop();
    }
}
