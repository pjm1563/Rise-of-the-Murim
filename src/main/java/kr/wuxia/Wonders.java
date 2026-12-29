package kr.wuxia;

import net.minecraft.entity.effect.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import kr.wuxia.effect.MurimEffectManager;
import kr.wuxia.effect.MurimEffectType;
import static kr.wuxia.effect.MurimEffectType.*;
import static kr.wuxia.Wuxia.*;

public final class Wonders {
    static final int FIRST=28;
    public static final String[] NAMES={"천년 동굴","황금 유적","북해 성지","운무 산맥","맹독 수림","무당 봉우리","들꽃마을","강호성"};
    static final MurimEffectType[] FX={ELIXIR_ICE,SKILL_MANUAL,SKILL_NORTH,SKILL_STEP,SKILL_FOG,SKILL_CLOUD,SKILL_SPRING,SKILL_IRON};
    static final String[] GIFTS={"thousand_year_lingzhi","sword_flight_manual","thousand_year_snow_ginseng","step_swiftness_manual",
        "antidote_pill","tao_manual","wound_ointment","gold_tael"};
    public static String label(String key){
        for(int i=0;i<NAMES.length;i++)if(Hint.POINTS[FIRST+i].equals(key))return NAMES[i];
        return key;
    }
    static ActionResult train(ServerPlayerEntity p,int i,BlockPos pos){
        var s=get(p);var d=s.data;long now=clock(p);
        if(s.trainingEnd>now){msg(p,"§e수련 대기 "+(s.trainingEnd-now+19)/20+"초");return ActionResult.SUCCESS;}
        s.trainingEnd=now+600;d.journal.visit(p,i);
        if((d.wonders&(1<<i))==0){
            d.wonders|=1<<i;d.gain(5);d.markDirty();
            give(p,GIFTS[i]);mark(p,Hint.POINTS[FIRST+i],pos);
        }
        if(i==0||i==5)d.energy(d.cap());
        if(i==5)d.spirit(d.spiritCap());
        if(i==4)p.removeStatusEffect(StatusEffects.POISON);
        var effect=switch(i){
            case 0,6->StatusEffects.REGENERATION;
            case 1->StatusEffects.NIGHT_VISION;
            case 2->StatusEffects.RESISTANCE;
            case 3->StatusEffects.JUMP_BOOST;
            case 4->StatusEffects.SPEED;
            case 5->StatusEffects.SLOW_FALLING;
            default->StatusEffects.STRENGTH;
        };
        if(i==3)p.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOW_FALLING,1200,0,false,false,true));
        p.addStatusEffect(new StatusEffectInstance(effect,600,i==3?1:0,false,false,true));
        MurimEffectManager.spawn(FX[i],p.getWorld(),p.getPos(),0,0,3);
        msg(p,"§6"+NAMES[i]+" · 수련 완료");
        return ActionResult.SUCCESS;
    }
    static void nearby(ServerPlayerEntity p,Session s){
        if(p.isSpectator()||p.getWorld().getRegistryKey()!=net.minecraft.world.World.OVERWORLD)return;
        for(int i=0;i<NAMES.length;i++){
            var spot=s.data.spots.get(Hint.POINTS[i+FIRST]);
            if(spot==null)continue;
            var pos=BlockPos.fromLong(spot.pos());
            if(!pos.isWithinDistance(p.getBlockPos(),48))continue;
            if(i==5)MurimEffectManager.spawn(SKILL_CLOUD,p.getWorld(),p.getPos(),p.getYaw(),0,4);
            if(i==4)MurimEffectManager.spawn(SKILL_MIASMA,p.getWorld(),p.getPos().add(0,.3,0),0,0,2.8);
        }
    }
}
