package kr.wuxia.effect;

import com.google.gson.JsonParser;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import kr.wuxia.Wuxia;
import kr.wuxia.Gear;
import static kr.wuxia.effect.MurimEffectType.*;
import net.minecraft.client.render.*;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;

public final class MurimEffectRenderer extends EntityRenderer<MurimEffectEntity> {
    private static final Identifier ATLAS=texture("effect_atlas"),GLOW=texture("model_glow"),SHARD=texture("model_shard");
    private static final RenderLayer INK=RenderLayer.getEntityTranslucentEmissive(ATLAS);
    private static final int LIGHT=LightmapTextureManager.MAX_LIGHT_COORDINATE;
    private static final String[] FACES={"north","south","west","east","up","down"};
    private static final int[][] CORNERS={{5,4,0,1},{6,7,3,2},{4,6,2,0},{7,5,1,3},{4,5,7,6},{2,3,1,0}};
    public static int quality=2;
    private final SealChains chains=new SealChains();
    private final InkSheets sheets;
    private final Point[] model;

    private record Point(float x,float y,float z,float u,float v){}
    private static Identifier texture(String name){return Wuxia.id("textures/entity/effect/"+name+".png");}

    public MurimEffectRenderer(EntityRendererFactory.Context ctx){
        super(ctx);
        sheets=new InkSheets(ctx);
        var mesh=new ArrayList<Point>();
        try(var reader=ctx.getResourceManager().openAsReader(Wuxia.id("effect/core.json"))){
            var root=JsonParser.parseReader(reader).getAsJsonObject();
            var size=root.getAsJsonObject("resolution");
            for(var element:root.getAsJsonArray("elements")){
                var cube=element.getAsJsonObject();
                var faces=cube.getAsJsonObject("faces");
                for(int f=0;f<FACES.length;f++){
                    var uv=faces.getAsJsonObject(FACES[f]).getAsJsonArray("uv");
                    for(int i=0;i<4;i++){
                        int c=CORNERS[f][i];
                        mesh.add(new Point(axis(cube,c,0),axis(cube,c,2),axis(cube,c,1),
                            uv.get(i==0||i==3?0:2).getAsFloat()/size.get("width").getAsFloat(),
                            uv.get(i<2?1:3).getAsFloat()/size.get("height").getAsFloat()));
                    }
                }
            }
        }catch(IOException e){throw new UncheckedIOException(e);}
        model=mesh.toArray(Point[]::new);
    }
    private static float axis(JsonObject cube,int corner,int axis){
        int index=axis==0?0:axis==2?1:2;
        return cube.getAsJsonArray((corner&(1<<axis))==0?"from":"to").get(index).getAsFloat()/16;
    }
    @Override public Identifier getTexture(MurimEffectEntity e){return ATLAS;}
    @Override public boolean shouldRender(MurimEffectEntity e,Frustum frustum,double x,double y,double z){
        if(!e.shouldRender(e.squaredDistanceTo(x,y,z)))return false;
        double r=e.captive()!=null?12:e.scale()*e.kind().size*1.5+2;
        return frustum.isVisible(e.getBoundingBox().expand(r));
    }
    static void vertex(VertexConsumer b,Matrix4f m,float x,float y,float z,int color,float u,float v){
        b.vertex(m,x,y,z).color(color).texture(u,v).overlay(OverlayTexture.DEFAULT_UV).light(LIGHT).normal(0,1,0);
    }
    private static void tile(MatrixStack m,VertexConsumerProvider out,int cell,int color,float w,float h){
        var b=out.getBuffer(INK);
        var matrix=m.peek().getPositionMatrix();
        float u=(cell%4*64+.5f)/256,v=(cell/4*64+.5f)/128;
        float right=u+63f/256,bottom=v+63f/128;
        vertex(b,matrix,-w,h,0,color,u,v);
        vertex(b,matrix,-w,-h,0,color,u,bottom);
        vertex(b,matrix,w,-h,0,color,right,bottom);
        vertex(b,matrix,w,h,0,color,right,v);
    }
    private static void flourish(MatrixStack m,VertexConsumerProvider out,MurimEffectEntity e,float t,int color){
        int stroke=Math.abs(e.stroke());
        int alpha=color>>>24,rgb=color&0xffffff;
        if(stroke>=4){
            for(int j=0;j<2;j++){
                float q=t-j*.16f;
                if(q<0||q>.9f)continue;
                float w=stroke<=6?.15f+q*.65f:.09f+q*.32f;
                m.push();
                m.translate(0,0,(stroke<=6?.29:1.1)*(q-.5));
                m.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(155*q+40*j));
                tile(m,out,5,((int)(alpha*(1-q))<<24)|rgb,w,w);
                tile(m,out,6,((int)(alpha*(1-q)*.8f)<<24)|0xf8ffff,w*.83f,w*.83f);
                m.pop();
            }
            return;
        }
    }
    private void crystal(MatrixStack m,VertexConsumerProvider out,int color,boolean shard,float turn,float size){
        m.push();
        m.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(turn));
        m.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(turn*.7f));
        m.scale(size,size,size);
        var b=out.getBuffer(RenderLayer.getEntityTranslucent(shard?SHARD:GLOW));
        var matrix=m.peek().getPositionMatrix();
        for(var p:model)vertex(b,matrix,p.x,p.y,p.z,color,p.u,p.v);
        m.pop();
    }
    private static void aim(MatrixStack m,MurimEffectEntity e){
        m.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-e.getYaw()));
        m.multiply(RotationAxis.POSITIVE_X.rotationDegrees(e.getPitch()));
    }
    @Override public void render(MurimEffectEntity e,float yaw,float delta,MatrixStack m,VertexConsumerProvider out,int light){
        var type=e.kind();
        var form=type.form;
        float t=e.progress(delta),k=1-(1-t)*(1-t)*(1-t);
        float size=e.scale()*type.size*(form.start+k*(form.end-form.start));
        float fade=Math.min(1,(1-t)*1.7f)*Math.min(1,.4f+t*8);
        int color=(Math.round(fade*244)<<24)|type.rgb;
        if(fade<=0)return;
        double distance=dispatcher.getSquaredDistanceToCamera(e);
        int population=LocalEffects.population();
        boolean busy=population>100,packed=population>180;
        int detail=distance>=784?0:distance>=324||busy?Math.min(quality,1):quality;
        if(type==SLASH_PARRY||type==SLASH_PLUM_BLOOM||type==SKILL_VENOM_FANG||
            type==SLASH_QUAKE||type==SKILL_FROST_LOTUS||type==ELIXIR_MERIDIANS){
            m.push();
            if(type==SLASH_PARRY||type==SLASH_PLUM_BLOOM||type==SKILL_VENOM_FANG)m.multiply(dispatcher.getRotation());
            else m.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-e.getYaw()));
            m.scale(e.scale(),e.scale(),e.scale());
            var buffer=out.getBuffer(INK);
            var pose=m.peek().getPositionMatrix();
            int alpha=color&0xff000000,level=packed?0:detail;
            switch(type){
                case SLASH_PARRY->Resonance.parry(buffer,pose,t,alpha,level);
                case SLASH_PLUM_BLOOM->Resonance.plum(buffer,pose,t,alpha,level);
                case SKILL_VENOM_FANG->Resonance.venom(buffer,pose,t,alpha,level);
                case SLASH_QUAKE->Resonance.quake(buffer,pose,t,alpha,level);
                case SKILL_FROST_LOTUS->Resonance.frost(buffer,pose,t,alpha,level);
                case ELIXIR_MERIDIANS->Resonance.meridians(buffer,pose,t,alpha,level);
            }
            m.pop();return;
        }
        if(e.captive()!=null){
            chains.draw(out.getBuffer(INK),m.peek().getPositionMatrix(),e,delta,packed?0:detail);
            return;
        }
        if(detail>0&&!packed&&(busy?distance<9:quality>1||distance<256))
            sheets.draw(e,delta,m,out,dispatcher.getRotation(),detail);
        float spin=form.spin*t;
        m.push();
        if(type==SKILL_SONIC){
            aim(m,e);
            for(int i=0;i<4;i++){
                float a=t*1.35f-i*.115f;
                if(a<0||a>1)continue;
                m.push();m.translate(0,0,a*e.scale());
                float radius=.18f+a*e.scale()*.65f;
                tile(m,out,5,color,radius,radius);
                tile(m,out,6,color,radius*.92f,radius*.92f);
                m.pop();
            }
            m.pop();return;
        }
        if(detail==2&&switch(type){
            case THROW_SHURIKEN,TRAIL_SHURIKEN,THROW_PLUM,THROW_POISON,THROW_VIPER,THROW_SOUL,SKILL_RAIN,
                SLASH_KNUCKLE,SLASH_VAJRA,SLASH_ICE_FIST,SLASH_GAUNTLET->true;
            default->false;
        }){
            m.push();aim(m,e);
            float r=Math.min(1.6f,e.scale()*type.size);
            m.scale(r,r,r);
            Brushwork.scatter(out.getBuffer(INK),m.peek().getPositionMatrix(),type,t,color);
            m.pop();
        }
        if(!e.seal().isEmpty()&&form!=Form.MARK){
            aim(m,e);
            boolean fan=type==SKILL_BARRAGE;
            boolean paper=type==TALISMAN_FLIGHT;
            boolean array=paper&&(e.seal().isOf(Gear.item("formation_talisman"))||e.seal().isOf(Gear.item("thunderstrike_talisman")));
            int n=fan?4:array?2:0;
            float time=e.getWorld().getTime()%360+delta;
            for(int i=-n;i<=n;i++){
                m.push();
                boolean scroll=paper||fan&&i%3==1;
                float lateral=i*(fan?.29f:.4f);
                m.translate(lateral,fan?.58*Math.sin(i*2.15+e.getYaw()):.56*lateral*lateral,-.38f*lateral*lateral+t*1.1f);
                if(scroll){
                    m.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(time*17+40*i));
                    m.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(time*9+i*25));
                    tile(m,out,1,color,.26f,.26f);
                }else{
                    m.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90));
                    tile(m,out,2,color,.095f,.55f);
                    if(type==THROW_SHURIKEN)m.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(time*66));
                }
                float scale=(scroll?.67f:fan?.55f:.66f)*Math.min(1,(1-t)*3.5f);
                m.scale(scale,scale,scale);
                var mesh=scroll&&fan?Gear.item("binding_talisman").getDefaultStack():e.seal();
                net.minecraft.client.MinecraftClient.getInstance().getItemRenderer().renderItem(mesh,
                    net.minecraft.client.render.model.json.ModelTransformationMode.NONE,LIGHT,OverlayTexture.DEFAULT_UV,m,out,e.getWorld(),e.getId());
                m.pop();
            }
            m.pop();return;
        }
        boolean blade=form==Form.ARC||form==Form.SWEEP||e.stroke()!=0&&(type==THROW_DAGGER||type==THROW_VIPER);
        boolean spear=type==SLASH_SPEAR||type==SLASH_STORM;
        boolean whip=type==SLASH_WHIP&&e.stroke()!=0;
        if(whip||type==SLASH_PLUM||type==SKILL_BLOSSOMS||detail>0&&(blade||spear)){
            m.push();aim(m,e);
            float r=whip?1:e.scale()*type.size;
            m.scale(r,r,r);
            var points=out.getBuffer(INK);
            if(whip||spear)Brushwork.cord(points,m.peek().getPositionMatrix(),t,color,e.scale(),spear,detail==2);
            else Brushwork.blade(m,points,e,t,color,detail==2);
            m.pop();
            if(blade){m.pop();return;}
        }
        if(Math.abs(e.stroke())>=4){
            m.push();aim(m,e);
            float scale=e.scale()*type.size;
            m.scale(scale,scale,scale);
            flourish(m,out,e,t,color);
            m.pop();
        }
        m.scale(size,size,size);
        switch(form){
            case ARC,SWEEP->{
                aim(m,e);
                m.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-62));
                m.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(spin-45));
                if(type==SLASH_HEAVY||type==SLASH_SUNDER)tile(m,out,0,(color&0xff000000)|0x443936,.67f,.61f);
                if(type==SLASH_CRESCENT)m.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(78));
                if(type==SLASH_SILK||type==SLASH_RIVER)for(int i=1;i<=5;i++){
                    m.push();m.translate(-.067*i,.023*i,.09*Math.sin(i*1.1+spin*.05));
                    m.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(-12*i));
                    tile(m,out,0,(color&0xffffff)|0x50000000,.59f,.43f);m.pop();
                }
                tile(m,out,0,color,.61f,.55f);
                if(type==SLASH_CRESCENT)tile(m,out,0,(color&0xff000000)|0xffeeee,.58f,.52f);
                m.multiply(RotationAxis.POSITIVE_X.rotationDegrees(49));
                tile(m,out,0,color,.53f,.38f);
            }
            case NEEDLE,STREAK->{
                aim(m,e);
                m.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90));
                tile(m,out,2,color,.4f,.88f);
                m.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(90));
                tile(m,out,2,color,.4f,.88f);
            }
            case WAVE,SEAL,PULSE,AURA,RISE->{
                m.translate(0,.055f/size,0);
                m.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(spin-e.getYaw()));
                m.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-90));
                tile(m,out,form.cell,color,.5f,.5f);
                if(detail>0&&!packed)Brushwork.ritual(out.getBuffer(INK),m.peek().getPositionMatrix(),type,t,color,detail==2);
                if(form==MurimEffectType.Form.SEAL){
                    m.translate(0,0,.015f);
                    m.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(-spin*2));
                    tile(m,out,6,color,.32f,.32f);
                    if(detail==2&&type.name().startsWith("TALISMAN_"))
                        Brushwork.trigrams(out.getBuffer(INK),m,color);
                    int marks=switch(type){
                        case TALISMAN_FORMATION->9;
                        case TALISMAN_STRIKE->5;
                        case TALISMAN_FIRE->3;
                        case TALISMAN_ICE->6;
                        case TALISMAN_THUNDER->5;
                        case TALISMAN_BIND->8;
                        case TALISMAN_DETONATE->4;
                        case TALISMAN_HEAL->7;
                        default->0;
                    };
                    if(packed||detail==0)marks=0;
                    else if(busy)marks=Math.min(marks,3);
                    for(int i=0;i<marks;i++){
                        m.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(360f/marks));
                        m.push();
                        m.translate(.35f,0,.018f);
                        tile(m,out,switch(type){
                            case TALISMAN_FIRE,TALISMAN_DETONATE->3;
                            case TALISMAN_BIND->4;
                            case TALISMAN_HEAL->1;
                            default->7;
                        },color,.105f,.105f);
                        if(!busy&&(type==MurimEffectType.TALISMAN_ICE||type==MurimEffectType.TALISMAN_THUNDER))
                            crystal(m,out,color,true,spin,.18f);
                        m.pop();
                    }
                }
                if(!packed&&(form==MurimEffectType.Form.RISE||form==MurimEffectType.Form.AURA)){
                    for(int i=0;i<3;i++){
                        m.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(120));
                        m.push();
                        m.translate(.33,0,(.2+t*1.6)/size);
                        crystal(m,out,color,false,spin,.25f);
                        m.pop();
                    }
                }
            }
            case MARK->{
                if(type==SKILL_RELIC){
                    m.translate(0,.1*Math.sin(t*6.283),0);
                    m.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(t*360));
                }else aim(m,e);
                if(!e.seal().isEmpty()){
                    m.push();
                    float paper=.68f/size;
                    m.scale(paper,paper,paper);
                    net.minecraft.client.MinecraftClient.getInstance().getItemRenderer().renderItem(e.seal(),
                        net.minecraft.client.render.model.json.ModelTransformationMode.NONE,LIGHT,OverlayTexture.DEFAULT_UV,m,out,e.getWorld(),e.getId());
                    m.pop();
                    m.translate(0,0,.04f/size);
                }
                m.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(spin));
                tile(m,out,4,color,.5f,.5f);
                crystal(m,out,color,false,spin,.55f);
            }
            default->{
                m.multiply(dispatcher.getRotation());
                m.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(spin));
                tile(m,out,form.cell,color,.5f,.5f);
                if(!packed)switch(form){
                    case STAR,CORE->crystal(m,out,color,form==MurimEffectType.Form.STAR,spin,.82f);
                    case BURST,SHARD->{
                        for(int i=0;i<5;i++){
                            m.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(72));
                            m.push();
                            m.translate(.48*k,0,0);
                            crystal(m,out,color,true,spin,.35f);
                            m.pop();
                        }
                    }
                    default->{}
                }
            }
        }
        m.pop();
    }
}
