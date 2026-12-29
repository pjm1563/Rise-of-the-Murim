package kr.wuxia.effect;

import com.google.gson.*;
import java.io.*;
import java.util.*;
import kr.wuxia.Wuxia;
import net.minecraft.client.render.*;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

final class InkSheets {
    private record Sheet(RenderLayer layer,int[] ends,int duration){}
    private record Layer(Sheet sheet,float scale,int offset,int hold){}
    private final Map<String,Sheet> sheets=new HashMap<>();
    private final Map<String,List<Layer>> scores=new HashMap<>();
    private final EnumMap<MurimEffectType,Sheet[]> tracks=new EnumMap<>(MurimEffectType.class);
    private static JsonObject read(EntityRendererFactory.Context c,String key){
        try(var r=c.getResourceManager().openAsReader(Wuxia.id("effect/"+key+".json"))){
            return JsonParser.parseReader(r).getAsJsonObject();
        }catch(IOException e){throw new UncheckedIOException(e);}
    }
    InkSheets(EntityRendererFactory.Context c){
        read(c,"timing").entrySet().forEach(entry->{
            var frames=entry.getValue().getAsJsonArray();int[] ends=new int[frames.size()];int length=0;
            for(int i=0;i<ends.length;i++)ends[i]=length+=frames.get(i).getAsInt();
            var texture=Wuxia.id("textures/murim/"+entry.getKey()+".png");
            sheets.put(entry.getKey(),new Sheet(RenderLayer.getEntityTranslucentEmissive(texture),ends,length));
        });
        read(c,"layers").entrySet().forEach(entry->{
            var list=new ArrayList<Layer>();
            for(var item:entry.getValue().getAsJsonArray()){
                var x=item.getAsJsonArray();
                list.add(new Layer(require(x.get(0).getAsString()),x.get(1).getAsFloat(),x.get(2).getAsInt(),x.get(3).getAsInt()));
            }
            scores.put(entry.getKey(),list);
        });
        read(c,"tracks").entrySet().forEach(entry->{
            var rows=entry.getValue().getAsString().split(" ");
            var clips=new Sheet[rows.length];
            for(int i=0;i<rows.length;i++)clips[i]=require(rows[i]);
            tracks.put(MurimEffectType.valueOf(entry.getKey()),clips);
        });
    }
    private Sheet require(String id){return Objects.requireNonNull(sheets.get(id),id);}
    private static void quad(Sheet sheet,int frame,MatrixStack m,VertexConsumerProvider out,float size,int color){
        if(frame<0||frame>=sheet.ends.length)return;
        var b=out.getBuffer(sheet.layer);
        Matrix4f model=m.peek().getPositionMatrix();
        float l=(frame+.002f)/sheet.ends.length,r=(frame+.998f)/sheet.ends.length;
        MurimEffectRenderer.vertex(b,model,-size,size,0,color,l,0);
        MurimEffectRenderer.vertex(b,model,-size,-size,0,color,l,1);
        MurimEffectRenderer.vertex(b,model,size,-size,0,color,r,1);
        MurimEffectRenderer.vertex(b,model,size,size,0,color,r,0);
    }
    void draw(MurimEffectEntity e,float delta,MatrixStack m,VertexConsumerProvider out,Quaternionf camera,int quality){
        var fx=e.kind();
        var clips=tracks.get(fx);
        if(quality==0||clips==null)return;
        float t=e.progress(delta);
        int beat=Math.abs(e.stroke());
        String score=switch(fx){
            case SLASH_HEAVEN,SLASH_AZURE,SLASH_TWIN->beat==3?"JadeMoon":null;
            case SLASH_BAMBOO->"BambooRain";
            case SLASH_SUNSET->"LotusDusk";
            case SKILL_GLACIER,SKILL_NORTH->"FrostCrown";
            case SKILL_VOLCANIC,SKILL_DEMON->"ScarletSun";
            default->null;
        };
        if(score==null&&beat==0&&quality>=2&&scores.containsKey(fx.name()))score=fx.name();
        m.push();
        boolean ground=beat==0&&(fx.form==MurimEffectType.Form.WAVE||fx.form==MurimEffectType.Form.SEAL);
        if(ground){m.translate(0,.095,0);m.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-90));}
        else m.multiply(camera);
        float size=Math.clamp(e.scale()*.72f,.30f,ground?5.2f:1.85f);
        if(e.stroke()<0)m.scale(-1,1,1);
        if(fx==MurimEffectType.SLASH_WHIP&&beat>0)size=Math.min(.68f,size);
        boolean blade=fx.form==MurimEffectType.Form.ARC||fx.form==MurimEffectType.Form.SWEEP;
        int tint=blade?0x808080+((fx.rgb&0xfefefe)>>1):0xffffff;
        float fade=Math.min(1,(1-t)*4);
        if(fx==MurimEffectType.SLASH_PLUM||fx==MurimEffectType.SKILL_BLOSSOMS)fade*=.34f;
        int ink=(int)((blade?124:204)*fade)<<24|tint;
        if(quality>=2&&score!=null&&scores.containsKey(score)){
            int f=(int)((e.age+delta)*3);
            for(var layer:scores.get(score)){
                if(f<layer.offset)continue;
                quad(layer.sheet,(f-layer.offset)/layer.hold,m,out,size*layer.scale/5,ink);
            }
        }else{
            int seq=beat==0?clips.length-1:Math.min((beat-1)%3,clips.length-1);
            var sheet=clips[seq];
            float ms=t*sheet.duration;
            int frame=0;while(frame+1<sheet.ends.length&&sheet.ends[frame]<=ms)frame++;

            quad(sheet,frame,m,out,size,(int)((blade?98:beat>0?186:153)*fade)<<24|tint);
        }
        if(quality>=2&&score==null){
            String accent=switch(fx){
                case SLASH_FAN->"fan_wind_impact";
                case SLASH_SILK->"sword_trail";
                case SLASH_WHIP->beat==3?"whip_tip_crack":beat==1?"whip_trail":"whip_impact";
                case SLASH_TWIN->beat==2?"dual_sword_impact":"dual_sword_trail";
                case SLASH_GAUNTLET,SLASH_KNUCKLE->"gauntlet_qi_charge";
                case SLASH_STORM,SLASH_SPEAR->"spear_trail";
                case SLASH_CRESCENT,SLASH_SABER->"saber_trail";
                case SLASH_HEAVY,SLASH_CRITICAL->"combat_metal_fragment";
                case THROW_DAGGER->beat==2?"dagger_dash":"dagger_impact";
                case TRAIL_DASH->"movement_afterimage";
                case SKILL_STEP->"combat_dust";
                case SLASH_SPARK->e.scale()>=.99?"combat_parry":null;
                case SLASH_HEAVEN,SLASH_AZURE,SLASH_IRON->"sword_trail";
                default->null;
            };
            if(accent!=null){
                var sheet=require(accent);
                quad(sheet,(int)(sheet.ends.length*t),m,out,size*.75f,(int)((blade?83:154)*fade)<<24|tint);
            }
        }
        m.pop();
    }
}
