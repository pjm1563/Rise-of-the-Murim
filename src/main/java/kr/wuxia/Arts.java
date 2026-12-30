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
import static kr.wuxia.Wire.Motion.*;

public final class Arts {
    public record Art(String item,String name,String effect,int school,int cost,int cooldown,int cue){}
    private static final Art[] LIST={
        new Art("basic_qi_manual","기초심법","초당 내공 회복 +1",0,0,0,0),
        new Art("step_swiftness_manual","축지보","축지법 내공 −3",0,0,0,0),
        new Art("snow_arc_manual","설화검결","전방 5칸 · 피해 9, 둔화 II",1,16,70,SNOW),
        new Art("ember_wheel_manual","홍련도륜","주변 4칸 · 피해 10, 발화 3초",2,20,90,EMBER),
        new Art("lion_roar_manual","사자후","주변 5칸 · 피해 7, 밀치기",3,15,80,ROAR),
        new Art("jade_rain_manual","취우독침","세 갈래 · 각각 피해 6, 중독",4,14,60,RAIN),
        new Art("spring_breath_manual","회춘결","체력 6 회복, 독 해제",0,22,140,SPRING),
        new Art("iron_skin_manual","철포삼","저항 II · 6초 지속",0,19,200,IRON),
        new Art("plum_rain_manual","매화난무","세 갈래 꽃비 검기",1,18,80,22),
        new Art("plum_heart_manual","매화심법","치명타로 내공 2 회복",1,0,0,0),
        new Art("blood_scythe_manual","혈월참","흡혈하는 반월 도기",2,21,105,23),
        new Art("demon_heart_manual","천마심법","체력 절반 이하 피해 +2",2,0,0,0),
        new Art("vajra_chime_manual","금강진","금강 충격파와 약화",3,17,85,24),
        new Art("lotus_heart_manual","반야심법","방어 내공 소모 −3",3,0,0,0),
        new Art("venom_burst_manual","만천화우","중독된 적에게 추가 피해를 주는 독표",4,16,72,25),
        new Art("toxin_heart_manual","독경","암기 명중 시 맹독 II",4,0,0,0),
        new Art("glacier_manual","빙백검강","관통하는 빙결 검기",1,19,90,26),
        new Art("frost_heart_manual","한옥심결","둔화된 적에게 피해 +2",1,0,0,0),
        new Art("wind_reap_manual","선풍참","회오리 도기로 광역 밀치기",2,20,90,27),
        new Art("wind_heart_manual","운해심법","축지 대기시간 −1초",2,0,0,0),
        new Art("dragon_roar_manual","항룡장","직선으로 뻗는 장풍",3,18,75,28),
        new Art("winding_heart_manual","취선공","세 번째 연타로 내공 4 회복",3,0,0,0),
        new Art("miasma_manual","오독연무","주변 독안개와 쇠약",4,20,110,29),
        new Art("viper_heart_manual","만독심경","중독된 적에게 피해 +2",4,0,0,0),
        new Art("thunder_array_manual","천뢰진","주변 5칸 뇌전 · 약화",5,18,90,30),
        new Art("spirit_heart_manual","태극심결","초당 영력 회복 +2",5,0,0,0)
    };
    private static final Technique[] SECT_ATTACKS={Technique.blossoms,Technique.scythe,Technique.chime,Technique.barrage,
        Technique.ice,Technique.tornado,Technique.dragon,Technique.fog,Technique.array};
    private static final int[] DAMAGE={8,10,8,7,11,9,12,6,10};
    static final Gear.Spec NEEDLE=new Gear.Spec(4,0,0,.10,1.5,0,0,0,0,0,6,false,false);
    private static final Gear.Spec ARC=new Gear.Spec(1,0,0,.10,1.6,0,0,0,0,0,9,false,true);
    private static final Gear.Spec WHEEL=new Gear.Spec(2,0,0,.08,1.6,0,0,0,0,0,10,false,false);
    private static final Gear.Spec SOUND=new Gear.Spec(3,0,0,.05,1.5,0,0,0,0,0,7,false,false);
    private static final Art FAN=new Art("whirlwind_manual","비화표륜","수리검 세 갈래 · 회전 잔상",4,12,32,STAR);
    private static final Art[] SPECIAL={
        new Art("flash_step_manual","벽력섬공","돌진 후 전방 폭발 · 화상",1,22,84,DASH),
        new Art("spark_heart_manual","벽력심법","불붙은 적에게 피해 +3",1,0,0,0),
        new Art("water_will_manual","유수검의","빙결 참격 · 1.5초 반격",1,20,84,SNOW),
        new Art("tide_heart_manual","유수심법","반격 성공 시 내공 +8",1,0,0,0),
        new Art("heaven_roar_manual","천음사자후","전방 음파 · 2초 기절",4,21,100,ROAR),
        new Art("chant_heart_manual","범음심법","초당 내공 회복 +2",4,0,0,0)
    };
    public static int secret(int sect){return sect>=10?36+2*(sect-10):14+sect*2;}
    public static Art get(int id){return id>=36&&id<42?SPECIAL[id-36]:id==35?FAN:id>=8&&id<=33?LIST[id-8]:null;}
    static int bookId(String key){
        for(int i=0;i<SPECIAL.length;i++)if(SPECIAL[i].item.equals(key))return i+36;
        if(key.equals(FAN.item))return 35;
        for(int i=0;i<LIST.length;i++)if(LIST[i].item.equals(key))return i+8;
        return 0;
    }
    public static int at(int slots,int slot){return (slots>>(slot*6))&63;}
    public static boolean matches(int id,int school){
        Art a=get(id);
        return a!=null&&school>=1&&school<=5&&(a.school==0||a.school==school);
    }
    public static int sect(int id){return id>=36&&id<42?10+(id-36)/2:id<16||id>33?0:(id-14)/2;}
    public static boolean passive(int id){return id==8||id==9||id>=37&&id<42&&(id&1)==1||(id>=16&&id<=33&&(id&1)==1);}
    public static int foundation(int school){return school==5?34:school;}
    public static boolean unlocked(int id,int school,int membership,long books){
        return matches(id,school)&&(sect(id)==0||membership==sect(id))&&(books&(1L<<id))!=0&&(get(id).school==0||(books&(1L<<foundation(school)))!=0);
    }
    static void cast(ServerPlayerEntity p,Session s,int slot){
        if(slot<0||slot>1||p.isUsingItem()||p.isSleeping())return;
        Profile d=s.data;
        int id=at(d.slots,slot);
        if(id<10||passive(id)||!unlocked(id,d.school,d.sect,d.books)){msg(p,"§eK에서 무공 비급을 장착하세요.");return;}
        Art a=get(id);
        if(a.school!=0&&(!(p.getMainHandStack().getItem() instanceof Gear g)||g.spec==null||g.spec.type()!=a.school)){
            msg(p,"§e해당 계열의 무기를 드세요.");return;
        }
        if(!Combat.readyResource(p,s,a.cost,a.school==5))return;
        var grip=Grip.of(p.getMainHandStack());
        if(a.school==4&&Grip.empty(p.getMainHandStack())){msg(p,"§e투척 잔탄이 없습니다.");return;}
        Technique activeMove=null;
        if(id==35){
            if(!p.getMainHandStack().isOf(Gear.item("shuriken"))){msg(p,"§e수리검을 드세요.");return;}
            Gear weapon=(Gear)p.getMainHandStack().getItem();
            if(!Technique.fan.launch(p,weapon.spec,Manual.power(d,id,8)))return;
        }else if(id>=36){
            var w=(Gear)p.getMainHandStack().getItem();
            if(id==36){
                var dir=Vec3d.fromPolar(0,p.getYaw());
                var pos=p.getPos();
                var path=new Combat.PathCheck(p);
                for(int i=1;i<=16;i++){
                    var step=dir.multiply(.25*i);
                    var box=p.getBoundingBox().offset(step);
                    if(!path.loaded(box)||!p.getWorld().isSpaceEmpty(p,box)
                        ||!p.getWorld().getOtherEntities(p,box.expand(.5),e->e instanceof LivingEntity&&!e.isSpectator()).isEmpty())break;
                    pos=p.getPos().add(step);
                    if((i&3)==1)MurimEffectManager.spawn(TRAIL_FLASH,p.getWorld(),pos.add(0,.7,0),p.getYaw(),0,1.65);
                }
                if(!pos.equals(p.getPos()))p.requestTeleport(pos.x,pos.y,pos.z);
            }
            if(id==38)s.counterEnd=clock(p)+30;
            var move=id==36?Technique.flash:id==38?Technique.river:Technique.sonic;
            activeMove=move;
            move.launch(p,w.spec,Manual.power(d,id,id==36?14:id==38?10:9));
        }else if(id>=16){
            int i=sect(id)-1;
            Gear weapon=(Gear)p.getMainHandStack().getItem();
            activeMove=SECT_ATTACKS[i];
            if(!activeMove.launch(p,weapon.spec,Manual.power(d,id,DAMAGE[i])))return;
        }else switch(a.cue){
            case RAIN -> {
                for(var bolt:s.bolts)if(bolt!=null){msg(p,"§e발사한 암기가 날아가고 있습니다.");return;}
                var volley=new Bolt.Volley();
                for(int i=0;i<3;i++)s.bolts[i]=new Bolt(p,NEEDLE,(i-1)*.21f,null,Manual.power(d,id,NEEDLE.power()),volley);
            }
            case SPRING -> {
                if(p.getHealth()>=p.getMaxHealth()&&!p.hasStatusEffect(StatusEffects.POISON)){
                    msg(p,"§a회복이 필요하지 않습니다.");return;
                }
                float before=p.getHealth();
                p.heal(Manual.power(d,id,6));p.removeStatusEffect(StatusEffects.POISON);
                Practice.report(p,a.name,SKILL_SPRING,p,p.getHealth()-before,true);
            }
            case IRON -> {
                p.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE,Math.round(Manual.power(d,id,120)),1,false,false,true));
                Practice.report(p,a.name,SKILL_IRON,p,0,false);
            }
            case SNOW,EMBER,ROAR -> sweep(p,a.cue,id);
            default -> {return;}
        }
        if(a.school==5)d.spirit(d.spirit-a.cost);else d.energy(d.qi-a.cost);
        d.attackEnd=clock(p)+a.cooldown;
        s.meditating=false;s.dirty=true;
        MurimEffectType fx=switch(a.cue){
            case STAR->THROW_SHURIKEN;
            case SNOW->SKILL_SNOW;
            case EMBER->SKILL_EMBER;
            case ROAR->SKILL_ROAR;
            case RAIN->SKILL_RAIN;
            case SPRING->SKILL_SPRING;
            case IRON->SKILL_IRON;
            default->SKILL_MANUAL;
        };
        var origin=switch(a.cue){
            case SNOW,RAIN,STAR->grip==null?p.getEyePos():FocusPoint.tip(p,grip,false);
            case ROAR->p.getEyePos();
            default->p.getPos();
        };
        if(a.school==5||a.school==4&&grip==Grip.STAR)Grip.spend(p,1,true);
        double size=switch(a.cue){case SNOW->2.7;case EMBER->8;case ROAR->10;case RAIN->1.2;default->2.2;};
        if(id<36)MurimEffectManager.spawn(fx,p.getWorld(),origin,p.getYaw(),p.getPitch(),size);
        Manual.aura(p,d.grade(id));
        Wire.cue(p,a.cue);
        s.sound.play(p,origin,ModSounds.art(activeMove==null?fx:activeMove.fx),a.cue==ROAR?.76f:1);
    }
    static boolean counter(ServerPlayerEntity p,net.minecraft.entity.Entity attacker){
        var s=Wuxia.get(p);
        if(s.counterEnd<=clock(p)||!(attacker instanceof HostileEntity e)||p.squaredDistanceTo(e)>25||
                !p.canSee(e)||!(p.getMainHandStack().getItem() instanceof Gear g)||g.spec==null||g.spec.type()!=1)return false;
        s.counterEnd=0;
        Technique.river.strike(p,e,g.spec,Manual.power(s.data,38,13));
        if(s.data.passive()==39)s.data.energy(s.data.qi+8);
        MurimEffectManager.spawn(SLASH_RIVER,p.getWorld(),e.getBoundingBox().getCenter(),p.getYaw(),-15,2.2);
        Wire.cue(p,SNOW);return true;
    }
    private static void sweep(ServerPlayerEntity p,int cue,int id){
        Gear.Spec spec=cue==SNOW?ARC:cue==EMBER?WHEEL:SOUND;
        double radius=cue==EMBER?4:5;
        Practice.area(p,p.getPos(),radius,2,cue==SNOW?60:180);
        Vec3d forward=Vec3d.fromPolar(0,p.getYaw());
        int n=0;
        for(var e:p.getWorld().getOtherEntities(p,p.getBoundingBox().expand(radius,2,radius),
            e->e.isAlive()&&(e instanceof HostileEntity||e instanceof Actors.Friend f&&f.dummy()))){
            var offset=e.getPos().subtract(p.getPos());
            if(offset.lengthSquared()>radius*radius)continue;
            if(cue==SNOW&&offset.dotProduct(forward)<.5*offset.horizontalLength())continue;
            if(!p.canSee(e))continue;
            var target=(LivingEntity)e;
            if(Combat.hit(p,target,spec,Manual.power(Wuxia.get(p).data,id,spec.power()),get(id).name,cue==SNOW?SKILL_SNOW:cue==EMBER?SKILL_EMBER:SKILL_ROAR)){
                if(cue==EMBER)target.setOnFireFor(3);
                if(cue==ROAR)target.takeKnockback(1.35,-offset.x,-offset.z);
            }
            if(++n==6)break;
        }
    }
}
