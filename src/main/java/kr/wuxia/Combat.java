package kr.wuxia;

import kr.wuxia.effect.MurimEffectManager;
import static kr.wuxia.effect.MurimEffectType.*;

import net.minecraft.entity.*;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.effect.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.*;
import static kr.wuxia.Wuxia.*;

final class Combat {
    static final Gear.Spec PALM=new Gear.Spec(7,0,0,.05,1.5,0,0,0,18,100,9,false,false);
    static boolean guard(ServerPlayerEntity p,net.minecraft.entity.damage.DamageSource src,float amount){
        if(amount<=0 || !Gear.guarding(p) || src.isIn(net.minecraft.registry.tag.DamageTypeTags.BYPASSES_SHIELD)
            || !(src.getSource() instanceof LivingEntity || src.isIn(net.minecraft.registry.tag.DamageTypeTags.IS_PROJECTILE)))return false;
        var from=src.getPosition();
        if(from==null)return false;
        var s=get(p);long now=clock(p);
        if(now<s.nextGuard || s.data.qi<(s.data.passive()==21?3:6))return false;
        double dx=from.x-p.getX(),dz=from.z-p.getZ();
        Vec3d front=Vec3d.fromPolar(0,p.getYaw());
        double dot=dx*front.x+dz*front.z;
        if(dot<=0 || dot*dot<.25*(dx*dx+dz*dz))return false;
        int cost=s.data.passive()==21?3:6;
        boolean parry=p.getItemUseTime()<=5;
        if(!parry)Grip.spend(p,amount>=6&&Grip.of(p.getMainHandStack())==Grip.FAN?2:1,false);
        else if(src.getAttacker() instanceof Staggered enemy)enemy.wuxia$stun(12);
        s.nextGuard=now+12;s.data.energy(s.data.qi-cost);s.dirty=true;
        var contact=p.getEyePos().add(front.multiply(.7)).add(0,-.22,0);
        MurimEffectManager.spawn(parry?SLASH_PARRY:SLASH_SPARK,p.getWorld(),contact,p.getYaw(),0,1);
        s.sound.play(p,contact,parry?ModSounds.PARRY:ModSounds.GUARD,1);
        Wire.send(p,new Wire.Number(p.getId(),0,parry?4:5));Wire.cue(p,Wire.Motion.PARRY);msg(p,(parry?"§6✦ 튕겨내기":"§b✦ 막기")+" · 내공 −"+cost);return true;
    }
    static boolean ready(ServerPlayerEntity p,Session s,long end,int cost){
        long left=end-clock(p);
        if(left>0){long d=(left+1)/2;msg(p,"§e재사용 대기: "+d/10+"."+d%10+"초");return false;}
        if(s.data.qi<cost){msg(p,"§c내공이 부족합니다.");return false;}
        return true;
    }
    static boolean readyResource(ServerPlayerEntity p,Session s,int amount,boolean spirit){
        if(!ready(p,s,s.data.attackEnd,spirit?0:amount))return false;
        if(spirit&&s.data.spirit<amount){msg(p,"§d영력이 부족합니다.");return false;}
        return true;
    }
    static void cast(ServerPlayerEntity p,Gear.Spec spec){cast(p,spec,null);}
    static void cast(ServerPlayerEntity p,Gear.Spec spec,TalismanType.Contact contact){
        var s=get(p);var d=s.data;
        boolean palm=spec==PALM;
        if(palm){
            if(p.isUsingItem()||p.isSleeping())return;
            if(d.school==0||(d.books&128)==0){msg(p,"§e혈염장 비급을 먼저 읽으세요.");return;}
            if(p.getHealth()<=2){msg(p,"§c혈염장을 펼칠 체력이 부족합니다.");return;}
        }else if(d.school!=spec.type() || (d.books & (1L<<Arts.foundation(spec.type())))==0){msg(p,"§e해당 계열의 입문 비급을 먼저 읽으세요.");return;}
        int cost=palm?spec.cost():Gear.cost(p);
        if(!readyResource(p,s,cost,spec.type()==5))return;
        if(palm){
            int slot=0;while(slot<s.bolts.length&&s.bolts[slot]!=null)slot++;
            if(slot==s.bolts.length)return;
            s.bolts[slot]=new Bolt(p,spec,0,null,Manual.power(d,7,spec.power()),new Bolt.Volley());
            p.setHealth(p.getHealth()-2);
        }else{
            if(!(p.getMainHandStack().getItem() instanceof Gear weapon)||weapon.spec!=spec)return;
            float power=spec.type()==3?spec.power()+4:spec.power();
            power=Manual.power(d,Arts.foundation(d.school),power);
            if(Grip.empty(p.getMainHandStack()))return;
            if(weapon.technique==Technique.shuriken)power*=1+Manual.bonus(d.grade(35))/200f;
            if(contact!=null){
                if(weapon.technique.effect!=Technique.Effect.SEAL||s.seal!=null)return;
                TalismanType.attach(p,weapon.technique,spec,power,contact);
            }else if(!weapon.technique.launch(p,spec,power))return;
            Manual.aura(p,Math.max(Manual.foundation(d),weapon.technique==Technique.shuriken?d.grade(35):0));
        }
        if(spec.type()==5)d.spirit(d.spirit-cost);else d.energy(d.qi-cost);
        d.attackEnd=clock(p)+(spec.type()==3?60:spec.cool());s.dirty=true;
        Wire.cue(p,contact!=null?Wire.Motion.PRESS:palm?Wire.Motion.PALM:Gear.form(p.getMainHandStack()));
        if(palm)MurimEffectManager.spawn(SKILL_PALM,p.getWorld(),p.getEyePos().add(p.getRotationVec(1)),p.getYaw(),p.getPitch(),1.1);
        else if(contact==null&&p.getMainHandStack().getItem() instanceof Gear g&&g.technique.shots>0)
            MurimEffectManager.spawn(g.technique.effect==Technique.Effect.SEAL?TALISMAN_FLIGHT:g.technique.fx,p.getWorld(),FocusPoint.tip(p,Grip.of(p.getMainHandStack()),false),p.getYaw(),p.getPitch(),1.12);
        if(palm)s.sound.play(p,p.getPos(),ModSounds.BLOOD,1);
        else{
            if(contact==null)s.sound.play(p,p.getPos(),ModSounds.cast((Gear)p.getMainHandStack().getItem(),Grip.of(p.getMainHandStack())),1);
            Grip.spend(p,1,true);
        }
    }
    static boolean crit(ServerPlayerEntity p,Gear.Spec w){
        return p.getRandom().nextDouble()<w.chance()+(Gear.jade(p)?.06:0)+(Elixir.blood(p)?.25:0);
    }
    static float power(ServerPlayerEntity p,Gear.Spec w,float base,boolean critical){
        var d=get(p).data;
        if(d.has(0))base++;
        if(d.passive()==19&&p.getHealth()<=p.getMaxHealth()*.5f)base+=2;
        return (float)((base*d.journal.factor(w)+d.rank()*.45+Profile.tier(d.skills,0)*.75)*(critical?Math.min(2.2,w.mult()+(Gear.jade(p)?.15:0)):1));
    }
    static int conditionBonus(Profile d,LivingEntity target){
        return d.passive()==37&&target.isOnFire()?3:(d.passive()==25&&target.hasStatusEffect(StatusEffects.SLOWNESS))||
               (d.passive()==31&&target.hasStatusEffect(StatusEffects.POISON))?2:0;
    }
    static boolean hit(ServerPlayerEntity p,LivingEntity target,Gear.Spec spec,float base,String name,kr.wuxia.effect.MurimEffectType fx){
        if(target instanceof ServerPlayerEntity other && Social.allies(p,other))return false;
        base+=conditionBonus(get(p).data,target);
        boolean critical=crit(p,spec);
        float damage=Elixir.amplify(p,fx,power(p,spec,base,critical));
        float before=Practice.health(target);
        if(!target.damage(p.getDamageSources().playerAttack(p),damage)){
            Practice.report(p,name,fx,target,0,false);
            return false;
        }
        Practice.report(p,name,fx,target,target instanceof Actors.Friend?damage:before-Practice.health(target),false,critical);
        success(p,target,damage,critical,spec,fx);
        return true;
    }
    static void success(ServerPlayerEntity p,LivingEntity target,float damage,boolean crit,Gear.Spec spec,kr.wuxia.effect.MurimEffectType fx){
        var s=get(p);var d=s.data;long now=clock(p);
        if(damage>0)d.journal.practice(p,target,spec);
        if(crit&&d.passive()==17)d.energy(d.qi+2);
        if(crit && Gear.jade(p)&&now>=d.jadeEnd){d.energy(d.qi+2);d.jadeEnd=now+30;d.markDirty();}
        if(!(target instanceof Actors.Friend)){
            d.gain((now<d.teaEnd?2:1)+(spec.wood()&&p.getRandom().nextInt(10)==0?1:0));
        }
        if(spec.cold())target.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS,60,1,false,false,true));
        if(spec==PALM){target.setOnFireFor(3);MurimEffectManager.spawn(SKILL_VOLCANIC,p.getWorld(),target.getPos(),0,0,2.2);}
        var at=target.getPos().add(0,target.getHeight()*.55,0);
        var hit=crit?SLASH_CRITICAL:SLASH_SPARK;
        if(fx==SLASH_PLUM||fx==SKILL_BLOSSOMS)hit=SLASH_PLUM_BLOOM;
        else if(fx==SLASH_HEAVY||fx==SLASH_SUNDER){hit=SLASH_QUAKE;at=target.getPos();}
        MurimEffectManager.spawn(hit,p.getWorld(),at,p.getYaw(),0,hit==SLASH_QUAKE?2.7:hit==SLASH_PLUM_BLOOM?1.2:crit?.96:.56);
        s.sound.play(p,at,hit==SLASH_QUAKE?ModSounds.CRUSH:crit?ModSounds.CRITICAL:ModSounds.HIT,crit?1.05f:1);

    }
    static final class PathCheck {
        private final net.minecraft.server.world.ServerWorld world;
        private int west=Integer.MIN_VALUE,east,north,south;
        PathCheck(ServerPlayerEntity p){world=p.getServerWorld();}
        boolean loaded(Box bounds){
            if(!world.getWorldBorder().contains(bounds))return false;
            int x0=MathHelper.floor(bounds.minX)>>4,x1=MathHelper.floor(bounds.maxX)>>4;
            int z0=MathHelper.floor(bounds.minZ)>>4,z1=MathHelper.floor(bounds.maxZ)>>4;
            if(x0==west&&x1==east&&z0==north&&z1==south)return true;
            var manager=world.getChunkManager();
            for(int x=x0;x<=x1;x++)for(int z=z0;z<=z1;z++)if(manager.getWorldChunk(x,z)==null)return false;
            west=x0;east=x1;north=z0;south=z1;
            return true;
        }
    }
    static void dash(ServerPlayerEntity p,Session s){
        int cost=s.data.dashCost();
        if(s.data.school==0||p.hasVehicle()||p.isSleeping()||p.isUsingItem()||!ready(p,s,s.data.moveEnd,cost))return;
        double range=Gear.equipped(p,EquipmentSlot.FEET,"qianzhi_boots")?8:Gear.equipped(p,EquipmentSlot.FEET,"qingfeng_boots")?7:6;
        Vec3d start=p.getPos(),v=Vec3d.fromPolar(0,p.getYaw());var w=p.getServerWorld();
        var path=new PathCheck(p);
        int steps=0;
        for(int i=1;i<=range*4;i++){
            var delta=v.multiply(i*.25);var box=p.getBoundingBox().offset(delta);
            if(!path.loaded(box)||!w.isSpaceEmpty(p,box))break;
            steps=i;
        }
        if(steps<3){msg(p,"§e길이 막혔습니다.");return;}
        s.data.energy(s.data.qi-cost);s.data.moveEnd=clock(p)+(s.data.passive()==27?20:40);
        MurimEffectManager.spawn(SKILL_STEP,w,start,p.getYaw(),0,1.1);
        for(int i=4;i<steps;i+=4)MurimEffectManager.spawn(TRAIL_DASH,w,start.add(v.multiply(i*.25)).add(0,.65,0),p.getYaw(),0,1);
        var end=start.add(v.multiply(steps*.25));p.requestTeleport(end.x,end.y,end.z);
        MurimEffectManager.spawn(SKILL_STEP,w,end,p.getYaw(),0,1.9);s.sound.play(p,end,ModSounds.DASH,1);
        Wire.cue(p,Wire.Motion.DASH);
        msg(p,"§b✦ [축지법] §f바람을 가릅니다!");
    }
    static void jump(ServerPlayerEntity p,Session s){
        if(p.isOnGround()||p.hasVehicle()||p.isFallFlying()||p.isTouchingWater()||p.getAbilities().flying||s.extra!=0)return;
        boolean fly=(s.data.books&64)!=0 && p.isSneaking();
        boolean cliff=(s.data.blessings&2)!=0;
        if(!fly&&!cliff&&(s.data.books&32)==0)return;
        int cost=fly?28:10;
        if(!ready(p,s,s.data.moveEnd,cost))return;
        s.extra=1;s.data.energy(s.data.qi-cost);s.data.moveEnd=clock(p)+(fly?200:50);
        p.addVelocity(0,Math.max(0,.58-p.getVelocity().y),0);p.velocityModified=true;p.fallDistance=0;
        if(fly||cliff)p.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOW_FALLING,fly?120+10*s.data.grade(6):50+5*s.data.grade(5),0,false,false,true));
        s.dash=18;s.trailX=p.getX();s.trailY=p.getY();s.trailZ=p.getZ();
        MurimEffectManager.spawn(SKILL_STEP,p.getWorld(),p.getPos(),p.getYaw(),0,1.2);s.sound.play(p,p.getPos(),ModSounds.DASH,1.25f);
        Wire.cue(p,Wire.Motion.LEAP);
        msg(p,fly?"§b✦ 어검비행":cliff?"§b✦ 낙엽보":"§b✦ 답설무흔");
    }
    static void trail(ServerPlayerEntity p,Session s){
        s.dash--;
        if(p.squaredDistanceTo(s.trailX,s.trailY,s.trailZ)<1)return;
        s.trailX=p.getX();s.trailY=p.getY();s.trailZ=p.getZ();
        MurimEffectManager.spawn(Gear.equipped(p,EquipmentSlot.FEET,"qianzhi_boots")?TRAIL_FROST:TRAIL_DASH,p.getWorld(),p.getPos(),p.getYaw(),-60,.8);
    }
}
