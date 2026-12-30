package kr.wuxia.client;

import dev.kosmx.playerAnim.api.layered.*;
import dev.kosmx.playerAnim.core.data.KeyframeAnimation;
import dev.kosmx.playerAnim.minecraftApi.*;
import kr.wuxia.*;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.Arm;

public final class BattleLayer extends ModifierLayer<KeyframeAnimationPlayer> {
    public static final Identifier TWIN=Wuxia.id("hand/twin");
    public static final Identifier BEND=Wuxia.id("hand/whip_1"),EXTEND=Wuxia.id("hand/whip_2");
    private static final Identifier ID=Wuxia.id("combat");
    private static final String[] beats={"first","second","third"};
    private static final float[][] rest={{-29,-9,13,-18},{-21,-15,19,-30},{-38,-16,18,-38},{-70,5,14,-62},{-34,1,9,-45},
        {-49,-8,25,-33},{-65,0,6,-49},{-57,-18,20,-29},{-46,-15,14,-36},{-25,-13,23,-37}};
    private String meal="";
    private Grip last;
    private int freeze;
    private boolean mirror;
    private final dev.kosmx.playerAnim.api.layered.modifier.MirrorModifier flip=new dev.kosmx.playerAnim.api.layered.modifier.MirrorModifier();
    public static float shake;
    public static void init(){
        ModelLoadingPlugin.register(ctx->ctx.addModels(TWIN,BEND,EXTEND));
        PlayerAnimationFactory.ANIMATION_DATA_FACTORY.registerFactory(ID,1500,p->new BattleLayer());
    }
    public static BattleLayer get(AbstractClientPlayerEntity p){
        return (BattleLayer)PlayerAnimationAccess.getPlayerAssociatedData(p).get(ID);
    }
    public static String clip(Grip g,int step){return g.key+"_"+beats[step];}
    private void play(String name){
        if(PlayerAnimationRegistry.getAnimation(Wuxia.id(name)) instanceof KeyframeAnimation frames)
            setAnimation(new KeyframeAnimationPlayer(frames));
    }
    @Override public void tick(){
        if(freeze>0){freeze--;return;}
        super.tick();
    }
    static void cue(AbstractClientPlayerEntity p,int action){
        var layer=get(p);if(layer==null)return;
        if(action==92){
            layer.freeze=1;
            if(p==net.minecraft.client.MinecraftClient.getInstance().player)shake=1;
        }else if(action==91)layer.play("evasion");
        else if(action>=60&&action<90){
            layer.last=Grip.of(p.getMainHandStack());
            var simulated=kr.wuxia.effect.LocalEffects.action(p.getId(),action);
            if(simulated!=null)layer.play(JointRig.clip(simulated,false,(action-60)%3));
            else if(layer.last!=null)layer.play(JointRig.clip(layer.last,Gear.form(p.getMainHandStack())==Wire.Motion.HEAVY,(action-60)%3));
        }
    }
    static void sync(AbstractClientPlayerEntity p){
        var layer=get(p);if(layer==null)return;
        boolean left=p.getMainArm()==Arm.LEFT;
        if(left!=layer.mirror){
            if(left)layer.addModifierLast(layer.flip);else layer.removeModifier(0);
            layer.mirror=left;
        }
        var current=Grip.of(p.getMainHandStack());
        var using=p.isUsingItem()?Grip.meal(p.getActiveItem()):"";
        if(layer.last!=current||!using.equals(layer.meal)||!p.isAlive()){
            layer.setAnimation(null);layer.freeze=0;layer.last=current;layer.meal=using;
            if(!using.isEmpty()&&p.isAlive())layer.play("consume_"+using);
        }
    }
    public static void stance(net.minecraft.client.render.entity.model.PlayerEntityModel<?> m,AbstractClientPlayerEntity p,float stride,float weight){
        var kind=Grip.of(p.getMainHandStack());
        if(kind==null||p.isUsingItem()||p.hasVehicle()||p.isClimbing()||p.isTouchingWater())return;
        int sign=p.getMainArm()==Arm.RIGHT?1:-1;
        var a=sign==1?m.rightArm:m.leftArm;var b=sign==1?m.leftArm:m.rightArm;
        float[] pose=rest[kind.ordinal()];float deg=(float)Math.PI/180;
        float run=p.isSprinting()?1:0;
        float step=net.minecraft.util.math.MathHelper.cos(stride*.6662f)*weight;
        float swing=step*(.14f+run*.12f)*(kind==Grip.TALISMAN?.35f:1);
        a.pitch=pose[0]*deg+swing+run*(kind==Grip.FIST?-.18f:.14f);
        a.yaw=sign*(pose[1]*deg-.12f*run);
        a.roll=sign*(pose[2]*deg+.15f*weight);
        if(p.getOffHandStack().isEmpty()){
            b.pitch=pose[3]*deg-swing;
            b.yaw=kind.paired()?-a.yaw:-sign*.15f;
            b.roll=kind.paired()?-a.roll:-sign*(.21f+weight*.24f);
        }
        m.body.yaw+=sign*(kind.paired()?.04f:.14f);
    }
}
