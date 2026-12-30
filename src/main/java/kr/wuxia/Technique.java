package kr.wuxia;

import kr.wuxia.effect.MurimEffectManager;
import kr.wuxia.effect.MurimEffectType;
import static kr.wuxia.effect.MurimEffectType.*;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.*;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.Vec3d;
import static kr.wuxia.Wuxia.*;

enum Technique {
    wooden_sword("목엽",1,0,.72,12,SLASH_WOOD,Effect.PUSH),
    iron_wuxia_sword("철선",1,0,1.1,19,SLASH_IRON,Effect.PIERCE),
    plum_blossom_sword("매화삼련",3,16,.88,15,SLASH_PLUM,Effect.PLAIN),
    azure_steel_sword("청류",2,4,1.22,24,SLASH_AZURE,Effect.PUSH),
    purple_qi_sword("자하",1,0,.74,22,SLASH_PURPLE,Effect.WEAK),
    heaven_sword("천강",3,8,1.4,31,SLASH_HEAVEN,Effect.PIERCE),
    qinggang_sword("청강일섬",1,0,1.65,29,SLASH_QINGGANG,Effect.PLAIN),
    xuanming_sword("현명",1,0,.85,24,SLASH_FROST,Effect.FROST),
    moonfall_sword("빙월쌍섬",2,6,1,18,SLASH_MOON,Effect.FROST),
    broad_saber("횡단",0,90,0,4,SLASH_SABER,Effect.PUSH),
    black_moon_saber("흑월",0,125,0,4.5,SLASH_BLACK_MOON,Effect.WEAK),
    blood_demon_saber("혈식",0,65,0,3.5,SLASH_BLOOD,Effect.DRAIN),
    dragon_slayer_saber("용염",1,0,1.06,13,SLASH_DRAGON,Effect.BURN),
    overlord_saber("패왕",0,78,0,5,SLASH_OVERLORD,Effect.LAUNCH),
    sunfire_saber("적양",0,150,0,4,SLASH_SUN,Effect.BURN),
    traveler_staff("소풍",0,140,0,4,SLASH_STAFF,Effect.PUSH),
    shaolin_demon_staff("복마",0,95,0,4.5,SLASH_SHAOLIN,Effect.WEAK),
    white_flower_spear("백화",1,0,1.63,12,SLASH_SPEAR,Effect.PIERCE),
    azure_dragon_glaive("청룡",0,110,0,5,SLASH_GLAIVE,Effect.LAUNCH),
    storm_spear("벽력",1,0,1.95,17,SLASH_STORM,Effect.WEAK),
    eclipse_glaive("일식",0,180,0,4.25,SLASH_ECLIPSE,Effect.DRAIN),
    iron_knuckle("철산고",0,45,0,3,SLASH_KNUCKLE,Effect.LAUNCH),
    vajra_knuckle("금강쇄",0,80,0,3.5,SLASH_VAJRA,Effect.WEAK),
    ice_soul_knuckle("빙혼",0,60,0,3.8,SLASH_ICE_FIST,Effect.FROST),
    vajra_gauntlet("금강벽",0,180,0,3,SLASH_GAUNTLET,Effect.PUSH),
    tiger_knuckle("호아",2,7,1.2,7,SLASH_TIGER,Effect.LAUNCH),
    flying_dart("비황",1,0,1.35,30,THROW_DART,Effect.DART),
    poison_needle("독사",1,0,1.7,23,THROW_POISON,Effect.POISON),
    plum_shuriken("매화표",3,19,1.1,18,THROW_PLUM,Effect.DART),
    heaven_net_needle("천라",3,9,1.48,26,THROW_NET,Effect.SNARE),
    lotus_dart("벽련",2,5,1.82,22,THROW_LOTUS,Effect.VENOM),

    thunder_talisman("뢰부",2,5,1.7,24,TALISMAN_THUNDER_BOLT,Effect.WEAK),
    ward_talisman("호신결계",0,180,0,4,TALISMAN_WARD,Effect.PUSH),
    array("천뢰진",0,180,0,5,SKILL_ARRAY,Effect.WEAK),
    blossoms("매화난무",3,11,1.26,26,SKILL_BLOSSOMS,Effect.PIERCE),
    scythe("혈월참",0,135,0,5,SKILL_SCYTHE,Effect.DRAIN),
    chime("금강진",0,180,0,5,SKILL_CHIME,Effect.WEAK),
    barrage("만천화우",3,14,1.62,27,SKILL_BARRAGE,Effect.VENOM),
    ice("빙백검강",1,0,1.35,28,SKILL_GLACIER,Effect.ICE),
    tornado("선풍참",0,180,0,5.5,SKILL_TORNADO,Effect.LAUNCH),
    dragon("항룡장",1,0,1.35,15,SKILL_DRAGON,Effect.LAUNCH),
    dagger("관통비도",1,0,2.8,26,THROW_DAGGER,Effect.PIERCE),
    shuriken("회전표",1,0,2.35,17,THROW_SHURIKEN,Effect.PLAIN),
    fan("비화표륜",3,17,2.35,17,THROW_SHURIKEN,Effect.PLAIN),
    fire_talisman("화염부",1,0,1.35,19,TALISMAN_FIRE,Effect.SEAL),
    ice_talisman("빙결부",1,0,1.35,19,TALISMAN_ICE,Effect.SEAL),
    lightning_talisman("뇌전부",1,0,1.35,19,TALISMAN_THUNDER,Effect.SEAL),
    binding_talisman("봉인부",1,0,1.35,19,TALISMAN_BIND,Effect.SEAL),
    detonation_talisman("기폭부",1,0,1.35,19,TALISMAN_DETONATE,Effect.SEAL),
    healing_talisman("호신치유부",1,0,1.35,19,TALISMAN_HEAL,Effect.SEAL),
    flash("벽력섬공",0,48,0,4,SKILL_FLASH,Effect.BURN),
    river("유수검의",0,88,0,5,SLASH_RIVER,Effect.ICE),
    sonic("천음사자후",0,42,0,7,SKILL_SONIC,Effect.STUN),
    black_iron_greatsword("현철붕산",0,102,0,4.8,SLASH_HEAVY,Effect.LAUNCH),
    sundering_sword("벽력파쇄",0,70,0,4.5,SLASH_SUNDER,Effect.BURN),
    glacier_dragon_sword("빙룡출수",1,0,1.32,26,SLASH_GLACIAL,Effect.ICE),
    brahma_bell("범종진파",0,55,0,5,SKILL_SONIC,Effect.STUN),
    venom_dagger("독아",1,0,2.5,20,THROW_VIPER,Effect.VENOM),
    shadow_dart("삼영비표",3,13,1.95,20,THROW_SHADOW,Effect.DART),
    soul_launcher("쇄혼연침",3,5,2.6,29,THROW_SOUL,Effect.POISON),
    formation_talisman("진법부",1,0,1.3,20,TALISMAN_FORMATION,Effect.SEAL),
    thunderstrike_talisman("뇌격부",1,0,1.6,24,TALISMAN_STRIKE,Effect.SEAL),
    crescent_saber("단월승참",0,75,0,4.2,SLASH_CRESCENT,Effect.LAUNCH),
    flowing_sword("청운유영",0,117,0,5.2,SLASH_SILK,Effect.SNARE),
    twin_swords("비취쌍섬",2,12,1.55,17,SLASH_TWIN,Effect.PIERCE),
    war_fan("청풍관일",3,18,1.52,16,SLASH_FAN,Effect.PIERCE),
    chain_whip("구절쇄혼",0,75,0,4.5,SLASH_WHIP,Effect.SNARE),
    bamboo_sword("죽엽분광",3,11,1.58,18,SLASH_BAMBOO,Effect.SNARE),
    sunset_saber("홍련낙일",0,82,0,4.25,SLASH_SUNSET,Effect.BURN),
    fog("오독연무",0,180,0,4.5,SKILL_FOG,Effect.FOG);

    enum Effect {STUN,SEAL,PLAIN,PIERCE,PUSH,WEAK,FROST,BURN,DRAIN,LAUNCH,DART,POISON,SNARE,VENOM,ICE,FOG}
    final String title;
    final int shots;
    final double angle,speed,range,cosAngle;
    final MurimEffectType fx;
    final Effect effect;
    Technique(String name,int shots,double degrees,double speed,double range,MurimEffectType fx,Effect effect){
        title=name;this.shots=shots;angle=Math.toRadians(degrees);cosAngle=Math.cos(angle);this.speed=speed;this.range=range;
        this.fx=fx;this.effect=effect;
    }
    boolean inArc(Vec3d offset,Vec3d front){
        return offset.lengthSquared()<=range*range&&(angle>=Math.PI||offset.dotProduct(front)>=cosAngle*offset.horizontalLength()-.001);
    }
    boolean launch(ServerPlayerEntity p,Gear.Spec spec,float power){
        var s=get(p);
        if(effect==Effect.SEAL&&s.seal!=null)return false;
        if(this==shuriken&&(s.data.books&(1L<<35))!=0)return fan.launch(p,spec,power);
        if(shots>0){
            int available=0;
            for(var b:s.bolts)if(b==null)available++;
            if(available<shots){msg(p,"§e앞선 투사체가 아직 날아갑니다.");return false;}
            int fired=0;var volley=new Bolt.Volley();
            for(int i=0;i<s.bolts.length&&fired<shots;i++){
                if(s.bolts[i]!=null)continue;
                float yaw=(float)(shots==1?0:shots==2?angle*fired:angle*(2.0*fired/(shots-1)-1));
                s.bolts[i]=new Bolt(p,spec,yaw,this,power,volley);s.bolts[i].launch();fired++;
            }
            return true;
        }
        if(this==ward_talisman)p.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE,60,0,false,false,true));
        Practice.area(p,p.getPos(),range,2,Math.toDegrees(angle));
        var front=Vec3d.fromPolar(0,p.getYaw());
        int hits=0;
        for(var entity:p.getWorld().getOtherEntities(p,p.getBoundingBox().expand(range,2,range),
                e->e.isAlive()&&(e instanceof HostileEntity||e instanceof Actors.Friend f&&f.dummy()))){
            var offset=entity.getPos().subtract(p.getPos());
            if(!inArc(offset,front)||!p.canSee(entity))continue;
            strike(p,(LivingEntity)entity,spec,power);
            if(++hits>=6)break;
        }
        if(effect==Effect.STUN){
            MurimEffectManager.spawn(fx,p.getWorld(),p.getEyePos(),p.getYaw(),0,range);
            return true;
        }
        if(this==flash||this==sundering_sword)for(int i=-1;i<=1;i++)
            MurimEffectManager.spawn(SKILL_FLASH,p.getWorld(),p.getPos().add(front.rotateY(i*.49f).multiply(2.45)).add(0,1,0),p.getYaw(),0,2);
        boolean ground=fx.form==MurimEffectType.Form.WAVE||fx.form==MurimEffectType.Form.SEAL;
        var grip=Grip.of(p.getMainHandStack());
        var origin=ground?p.getPos():grip==null?p.getEyePos().add(p.getRotationVec(1)):FocusPoint.tip(p,grip,false);
        if(this==chain_whip&&grip==Grip.WHIP)
            MurimEffectManager.swing(fx,p.getWorld(),origin,p.getYaw(),p.getPitch(),Math.max(.025,origin.distanceTo(FocusPoint.hand(p,false))),
                p.getMainArm()==net.minecraft.util.Arm.RIGHT?3:-3);
        else MurimEffectManager.spawn(fx,p.getWorld(),origin,p.getYaw(),ground?0:p.getPitch(),ground?range*2:Math.min(3,range*.62));
        return true;
    }
    static void poison(ServerPlayerEntity p,LivingEntity target,int duration,int potency){
        if(!target.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON,duration,potency,false,false,true)))return;
        var pos=target.getBoundingBox().getCenter();
        MurimEffectManager.spawn(SKILL_VENOM_FANG,p.getWorld(),pos,p.getYaw(),0,1.14);
        Wuxia.get(p).sound.play(p,pos,ModSounds.VENOM,1.12f);
    }
    boolean strike(ServerPlayerEntity p,LivingEntity target,Gear.Spec spec,float power){
        var d=get(p).data;
        boolean poisoned=target.hasStatusEffect(StatusEffects.POISON);
        if(effect==Effect.VENOM&&poisoned)power+=4;
        if(!Combat.hit(p,target,spec,power,Gear.ALL.containsKey(name())?"@"+name():title,fx))return false;
        if(this==shuriken||this==fan)MurimEffectManager.spawn(THROW_FRAGMENT,p.getWorld(),target.getBoundingBox().getCenter(),p.getYaw(),0,1.12);
        switch(effect){
            case STUN -> {
                int duration=this==sonic?40:15;
                if(target instanceof Staggered mob)mob.wuxia$stun(duration);
                target.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS,duration,8,false,false,true));
            }
            case PUSH,LAUNCH -> target.takeKnockback(effect==Effect.PUSH?.85:1.55,p.getX()-target.getX(),p.getZ()-target.getZ());
            case WEAK,FOG -> target.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS,80,0,false,false,true));
            case ICE,FROST -> target.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS,80,effect==Effect.ICE?3:1,false,false,true));
            case BURN -> target.setOnFireFor(3);
            case DRAIN -> {if(!(target instanceof Actors.Friend))p.heal(1);}
            case SNARE -> target.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS,50,2,false,false,true));
            default -> {}
        }
        if(spec.type()==4&&effect!=Effect.STUN&&(effect==Effect.POISON||effect==Effect.VENOM||effect==Effect.FOG||d.passive()==23||
            p.getRandom().nextFloat()<(d.sect==4?.65f:.35f)))
            poison(p,target,d.sect==8?120:70,d.passive()==23?1:0);
        if(this==thunder_talisman)MurimEffectManager.spawn(TALISMAN_THUNDER,p.getWorld(),target.getPos(),p.getYaw(),0,2.3);
        return true;
    }
}
