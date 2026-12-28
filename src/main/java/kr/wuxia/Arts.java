package kr.wuxia;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.*;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.Vec3d;
import static kr.wuxia.Wuxia.*;
import static kr.wuxia.Wire.Motion.*;

/** IDs 8–15 share the persistent book mask with the original nine manuals. */
public final class Arts {
    public record Art(String item,String name,String effect,int school,int cost,int cooldown,int cue){}
    private static final Art[] LIST={
        new Art("basic_qi_manual","기초심법","초당 내공 회복 +1",0,0,0,0),
        new Art("step_swiftness_manual","경신보","축지법 내공 −3",0,0,0,0),
        new Art("snow_arc_manual","설화검결","전방 5칸 · 피해 9, 둔화 II",1,16,70,SNOW),
        new Art("ember_wheel_manual","홍련도륜","주변 4칸 · 피해 10, 발화 3초",2,20,90,EMBER),
        new Art("lion_roar_manual","사자후","주변 5칸 · 피해 7, 밀치기",3,15,80,ROAR),
        new Art("jade_rain_manual","취우독침","세 갈래 · 각각 피해 6, 중독",4,14,60,RAIN),
        new Art("spring_breath_manual","회춘결","체력 6 회복, 독 해제",0,22,140,SPRING),
        new Art("iron_skin_manual","철포삼","저항 II · 6초 지속",0,19,200,IRON)
    };
    static final Gear.Spec NEEDLE=new Gear.Spec(4,0,0,.10,1.5,0,0,0,0,0,6,false,false);
    private static final Gear.Spec ARC=new Gear.Spec(1,0,0,.10,1.6,0,0,0,0,0,9,false,true);
    private static final Gear.Spec WHEEL=new Gear.Spec(2,0,0,.08,1.6,0,0,0,0,0,10,false,false);
    private static final Gear.Spec SOUND=new Gear.Spec(3,0,0,.05,1.5,0,0,0,0,0,7,false,false);
    public static Art get(int id){return id>=8&&id<=15?LIST[id-8]:null;}
    static int bookId(String key){
        for(int i=0;i<LIST.length;i++)if(LIST[i].item.equals(key))return i+8;
        return 0;
    }
    public static int at(int slots,int slot){return (slots>>(slot*4))&15;}
    public static boolean matches(int id,int school){
        Art a=get(id);
        return a!=null&&school>=1&&school<=4&&(a.school==0||a.school==school);
    }
    public static boolean unlocked(int id,int school,int books){
        return matches(id,school)&&(books&(1<<id))!=0&&(get(id).school==0||(books&(1<<school))!=0);
    }
    static void cast(ServerPlayerEntity p,Session s,int slot){
        if(slot<0||slot>1||p.isUsingItem()||p.isSleeping())return;
        Profile d=s.data;
        int id=at(d.slots,slot);
        if(id<10||!unlocked(id,d.school,d.books)){msg(p,"§eK에서 무공 비급을 장착하세요.");return;}
        Art a=get(id);
        if(a.school!=0&&(!(p.getMainHandStack().getItem() instanceof Gear g)||g.spec==null||g.spec.type()!=a.school)){
            msg(p,"§e해당 계열의 무기를 드세요.");return;
        }
        if(!Combat.ready(p,s,d.attackEnd,a.cost))return;
        switch(a.cue){
            case RAIN -> {
                for(var bolt:s.bolts)if(bolt!=null){msg(p,"§e발사한 암기가 날아가고 있습니다.");return;}
                for(int i=0;i<3;i++)s.bolts[i]=new Bolt(p,NEEDLE,(i-1)*.21f);
            }
            case SPRING -> {
                if(p.getHealth()>=p.getMaxHealth()&&!p.hasStatusEffect(StatusEffects.POISON)){
                    msg(p,"§a회복이 필요하지 않습니다.");return;
                }
                p.heal(6);p.removeStatusEffect(StatusEffects.POISON);
            }
            case IRON -> p.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE,120,1));
            case SNOW,EMBER,ROAR -> sweep(p,a.cue);
            default -> {return;}
        }
        d.energy(d.qi-a.cost);
        d.attackEnd=clock(p)+a.cooldown;
        s.meditating=false;s.dirty=true;
        Wire.cue(p,a.cue);
        s.sound.play(p,p.getPos(),a.school==0?ModSounds.JADE:a.cue==ROAR?ModSounds.HIT:ModSounds.CUT,
            a.cue==ROAR?.65f:a.cue==RAIN?1.45f:1f);
    }
    private static void sweep(ServerPlayerEntity p,int cue){
        Gear.Spec spec=cue==SNOW?ARC:cue==EMBER?WHEEL:SOUND;
        double radius=cue==EMBER?4:5;
        Vec3d forward=Vec3d.fromPolar(0,p.getYaw());
        int n=0;
        for(var e:p.getWorld().getOtherEntities(p,p.getBoundingBox().expand(radius,2,radius),
            e->e.isAlive()&&(e instanceof HostileEntity||e instanceof Actors.Friend f&&f.dummy()))){
            var offset=e.getPos().subtract(p.getPos());
            if(offset.lengthSquared()>radius*radius||!p.canSee(e))continue;
            if(cue==SNOW&&offset.dotProduct(forward)<.5*offset.horizontalLength())continue;
            var target=(LivingEntity)e;
            if(Combat.hit(p,target,spec,spec.power())){
                if(cue==EMBER)target.setOnFireFor(3);
                if(cue==ROAR)target.takeKnockback(1.35,-offset.x,-offset.z);
            }
            if(++n==6)break;
        }
    }
}
