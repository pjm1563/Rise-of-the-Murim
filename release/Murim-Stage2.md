# Rise of the Murim 0.6.0 · 암기와 부적, 비급 5등급

Minecraft Java 1.21.1 · Java 21 · Fabric Loader 0.20.1

서버와 클라이언트 모두 같은 0.6.0 JAR을 사용한다. 월드를 백업한 뒤 이전 버전의 모드 JAR을 교체한다. 비급의 등급 정보가 없는 캐릭터는 기존 무공과 슬롯을 그대로 유지하며 일반 등급에서 시작한다.

## 전투

**K**에서 계열을 선택하고 주 손에 입문서를 든 채 우클릭한다. 암기 계열은 단검과 수리검, 부적술 계열은 부적을 사용한다. 단검과 수리검은 **Y** 또는 우클릭으로 던진다. 잠행 중 우클릭을 유지하면 방어한다. 공통 무공과 계열 무공은 **K → 무공 · 심법**에서 선택하고 **X** 또는 **C** 슬롯을 누른다. 심법은 아래쪽 상시 슬롯을 쓴다.

| 아이템 | 자원 | 재사용 | 효과 |
|---|---:|---:|---|
| 유성단검 | 내공 11 | 1.2초 | 좌클릭 근접 공격. 투척 시 2.8칸/틱, 기본 피해 9, 한 번 관통해 최대 두 대상 |
| 회풍수리검 | 내공 4 | 0.5초 | 기본 피해 4. 비화표륜을 배우면 좌우 17°까지 세 갈래로 투척 |
| 비화표륜 | 내공 12 | 1.6초 | 수리검을 들고 X 또는 C. 세 갈래, 기본 피해 8. 한 차례 투척에서 같은 적에게 한 번만 적중 |
| 화염부 | 영력 12 | 2.1초 | 부착 3틱 후 반경 3.5칸에 피해 9와 발화 4초 |
| 빙결부 | 영력 12 | 2.5초 | 4틱 후 반경 3칸에 피해 7과 빙결, 3초 동안 강한 둔화 |
| 뇌전부 | 영력 15 | 3초 | 16틱 후 반경 3칸에 피해 13, 감전으로 둔화와 약화 |
| 봉인속박부 | 영력 14 | 3.4초 | 4틱 후 반경 2.5칸에 12틱 간격으로 피해 3씩 4회, 둔화와 약화 |
| 기폭부 | 영력 18 | 3.9초 | 15틱 후 반경 4칸에 12틱 간격으로 피해 5씩 3회 |
| 호신치유부 | 영력 16 | 4.5초 | 4틱 후 반경 4칸 안의 자신과 파티원에게 회복 8, 흡수 보호막 4를 8초간 부여 |

### 부적 사용법

- **투척**은 Y 또는 허공 우클릭이다. Y는 가까운 대상이 있어도 항상 부적을 던진다. 날아가다 적이나 블록에 닿으면 그곳에 붙고, 아무것도 맞히지 않으면 최대 사거리에서 발동한다.
- **직접 부착**은 손이 닿는 거리에서 적, 목인, 바닥, 벽이나 천장을 조준하고 우클릭한다. 치유부는 파티원에게도 붙일 수 있다. 별도의 손동작으로 부적을 붙이며 비행 단계 없이 발동 대기 시간이 시작된다. 움직이는 대상에게 붙이면 부적과 발동 중심이 함께 이동한다. 부착 표시는 최소 22틱 동안 보이며 피해와 치유는 위 표의 대기 시간에 맞춰 발동한다.
- 두 방식은 같은 영력 비용과 재사용 시간을 공유한다. 잠행 우클릭은 기존 전방 방어다. 상자와 다른 블록의 일반 상호작용을 하려면 주 손의 부적을 다른 아이템으로 바꾼다.

표는 등급, 경지, 특성, 장비, 치명타와 방어 효과가 적용되기 전의 수치다. 적대 몹과 수련 목인이 공격 초식의 대상이다. 도술은 표적을 따라가고 벽에 닿으면 그 자리에 붙는다. 벽이 발동 중심과 대상 사이를 가리면 효과를 받지 않는다. 지형은 폭발로 파괴되지 않는다. 연속 타격은 서버의 피해 무적 시간을 초기화하지 않는다.

## 비급과 야생 획득

| 등급 | 야생 기본 확률 | 액티브 무공 보정 | 추가 오라 |
|---|---:|---:|---|
| 일반 | 2% | +0% | 기본 무공 이펙트 |
| 희귀 | 0.2% | +10% | SKILL_NORTH |
| 에픽 | 0.02% | +25% | SKILL_MANUAL |
| 전설 | 0.002% | +45% | SKILL_IRON |
| 신화 | 0.0002% | +75% | ELIXIR_BREAKTHROUGH |

비급 아이템 36종에 각각 5등급이 있다. 아이템의 `wuxia_rpg:manual` 컴포넌트가 무공 ID와 등급을 기록한다. 일반 무공 비급서는 캐릭터가 선택한 계열의 입문서로 적용된다. 우클릭하면 해당 무공의 최고 등급이 월드의 플레이어별 데이터에 저장된다. 다른 계열이나 다른 문파의 전용 비급은 소모되지 않는다. 생존에서 이미 배운 등급 이하의 비급을 읽으면 기본 숙련 4를 받는다.

입문서 등급은 무기 초식의 위력, 회춘결은 회복량, 철포삼은 지속 시간에 적용된다. 심법의 추가 위력은 장착 시 등급 단계당 2%다. 축지보를 장착하면 추가로 단계당 내공 비용이 1 감소한다. 수리검의 일반 투척은 입문 등급에 더해 비화표륜 보정의 절반을 받는다.

서버를 처음 시작하면 `config/murim-manuals.properties`가 생긴다. `common`, `rare`, `epic`, `legendary`, `mythic` 값을 퍼센트 단위로 지정한 뒤 재시작한다. 각 값은 0 이상이며 합계는 100 이하여야 한다. 0은 해당 등급의 야생 출현을 끈다. 상자 14종과 무림 적 6종에 대해 한 번에 최대 한 권을 추첨한다. 상점, 사부 보상, 문파 가입 조건은 별도로 유지된다.

## 명령어와 판정

- `/murim testall`은 권한 레벨 2 이상에서 실행한다. 빈칸 13개가 필요하다. 검은 상자 2개에 병기와 부적 41종, 녹색 상자 1개에 현재 영약 11종, 등급별 상자 2개씩에 비급 180가지를 지급한다. 공간이 부족하면 지급하지 않는다. 3단계 정련 아이템은 아직 포함되지 않는다.
- `/murim hitbox`는 본인 화면의 표시를 전환한다. `/murim hitbox on`과 `/murim hitbox off`로 명시할 수 있다. 청록은 투사체가 지난 구간, 빨강은 대상 경계, 초록은 범위 검색 상자, 노란 점은 지면의 반경과 각도다. 범위 안에서도 방향과 시야에 따라 실제 적중 여부가 달라진다.
- 액션바는 아이템·무공명, 이펙트, 이번 직접 피해 또는 회복량, 대상의 남은 체력을 표시한다. 피해량은 흡수 보호막을 포함한 피격 전후 차이다. 목인은 훈련용 계산값을 표시한다. 다중 적중 시 마지막 보고가 화면에 남는다. 발화와 중독의 후속 피해는 별도로 적용된다.

## 검증 결과

[서버와 클라이언트 검사](https://github.com/pjm1563/Rise-of-the-Murim/actions/runs/52288392433)에서 GameTest 24건과 모델 140종이 통과했다. 17개 조합법과 비급 180가지, 입문 전 발동 차단, 무적 시간 중 재피격, 직접 부착 시 거리와 시야, 유효하지 않은 벽면, 잠행 방어, 부착 모델의 대상 추적과 소멸도 검사했다. 야생 상자 5,600회에서 비급 124권, 대조군 400회에서 0권이 나왔다.

[기본 멀티 검사](https://github.com/pjm1563/Rise-of-the-Murim/actions/runs/52247711662)에서는 장비 41종과 무공 17종, 다섯 등급 시전 등 63개 장면을 검사했다. [직접 부착 추가 후 멀티 검사](https://github.com/pjm1563/Rise-of-the-Murim/actions/runs/52288392447)에서 신규 전투 장면 14개를 다시 촬영하고 우클릭 8개 장면을 추가했다. 한 컴퓨터에서 자바 클라이언트 두 개를 실행해 첫 번째의 통합 서버에 두 번째가 루프백으로 접속했다. 외부 전용 서버의 지연이나 다인 부하를 측정한 실험은 아니다.

좌클릭은 클라이언트 공격 메서드를, Y·X·C는 키가 전송하는 입력 패킷을, 직접 부착은 게임 우클릭 처리 경로를 호출했다. 파티원 치유 장면에서 두 번째 클라이언트는 관전 모드를 종료하고 생존 모드로 참여했다. 두 화면에서 모션 신호, 원격 플레이어 자세, 이펙트 그리기와 서버 체력 변화, 시전자 액션바를 대조했다.

아래 값은 녹화 당시 액션바와 서버 기록이다. 치명타가 발생할 수 있다. 직접 피해는 초식 발동 후 타격별 표시이고 체력 감소 합계에는 발화·중독이 포함될 수 있다. 액션바는 소수점 한 자리, 서버의 체력 감소 합계는 소수점 두 자리까지 기록했다. 근접 피해는 합계에서 제외했다. 회복량 앞에는 +를 붙였다.

| 장면 | 입력 | 직접 피해 또는 회복 | 체력 감소 합계 | 원격 자세 표본 |
|---|---|---|---:|---:|
| 유성단검 | Y | 9.0 | 11.00 | 1 |
| 회풍수리검 | Y | 4.0 | 4.00 | 2 |
| 화염부 | Y | 9.0 | 11.00 | 5 |
| 빙결부 | Y | 7.0 | 7.00 | 5 |
| 뇌전부 | Y | 13.0 | 13.00 | 7 |
| 봉인속박부 | Y | 3.0, 3.0, 3.0, 3.0 | 12.00 | 6 |
| 기폭부 | Y | 5.0, 5.0, 5.0 | 15.00 | 6 |
| 호신치유부 | Y | +8.0 | 0.00 | 5 |
| 비화표륜 | C | 10.0 | 10.00 | 3 |
| 설화검결 일반 | X | 9.0 | 9.00 | 7 |
| 설화검결 희귀 | X | 9.9 | 9.90 | 6 |
| 설화검결 에픽 | X | 11.3 | 11.25 | 6 |
| 설화검결 전설 | X | 13.0 | 13.05 | 4 |
| 설화검결 신화 | X | 15.8 | 15.75 | 7 |
| 화염부 · 적 | 우클릭 | 13.5 | 15.50 | 5 |
| 빙결부 · 적 | 우클릭 | 7.0 | 7.00 | 4 |
| 뇌전부 · 적 | 우클릭 | 13.0 | 13.00 | 5 |
| 봉인속박부 · 적 | 우클릭 | 3.0, 3.0, 3.0, 4.5 | 13.50 | 4 |
| 기폭부 · 적 | 우클릭 | 5.0, 5.0, 5.0 | 15.00 | 5 |
| 호신치유부 · 바닥 | 우클릭 | +8.0 | 0.00 | 4 |
| 뇌전부 · 벽 | 우클릭 | 13.0 | 13.00 | 3 |
| 호신치유부 · 파티원 | 우클릭 | +8.0, +8.0 | 0.00 | 4 |

호신치유부를 파티원에게 직접 붙였을 때 시전자의 체력은 6에서 14, 파티원은 5에서 13으로 올랐다. 두 캐릭터 모두 흡수 보호막 4를 얻었다.

게임 JAR SHA-256  b90e179526a45a3507cc943b5de4dceaf6245fb59535345c92174b439f9b3743

## src/main/java/kr/wuxia/Manual.java

```java
package kr.wuxia;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import kr.wuxia.effect.MurimEffectManager;
import kr.wuxia.effect.MurimEffectType;
import net.minecraft.component.ComponentType;
import net.minecraft.item.ItemStack;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import static kr.wuxia.Wuxia.*;

public record Manual(int art,int grade) {
    public static final int COUNT=36;
    public static final String[] NAMES={"§f일반","§b희귀","§d에픽","§6전설","§c신화"};
    private static final int[] BONUS={0,10,25,45,75};
    private static final Codec<Manual> CODEC=RecordCodecBuilder.create(i->i.group(
        Codec.intRange(0,35).fieldOf("art").forGetter(Manual::art),
        Codec.intRange(0,4).fieldOf("grade").forGetter(Manual::grade)).apply(i,Manual::new));
    public static final ComponentType<Manual> DATA=ComponentType.<Manual>builder().codec(CODEC)
        .packetCodec(PacketCodec.tuple(PacketCodecs.VAR_INT,Manual::art,PacketCodecs.VAR_INT,Manual::grade,Manual::new)).build();

    public Manual {
        if(art<0||art>=COUNT||grade<0||grade>=5)throw new IllegalArgumentException("manual");
    }
    static void register(){
        Registry.register(Registries.DATA_COMPONENT_TYPE,id("manual"),DATA);
    }
    static int number(String key){
        return switch(key){
            case "plum_sword_art_manual"->1;
            case "black_moon_slash_manual"->2;
            case "vajra_fist_manual"->3;
            case "heaven_mountain_dart_manual"->4;
            case "tread_snow_no_trace_manual"->5;
            case "sword_flight_manual"->6;
            case "blood_flame_palm_manual"->7;
            case "tao_manual"->34;
            case "martial_manual"->0;
            default->Arts.bookId(key);
        };
    }
    static ItemStack stack(String key,int grade){
        var stack=Gear.item(key).getDefaultStack();
        stack.set(DATA,new Manual(number(key),grade));
        return stack;
    }
    public static int bonus(int grade){return BONUS[grade];}
    static int foundation(Profile d){return d.grade(Arts.foundation(d.school));}
    static float power(Profile d,int art,float amount){
        return amount*(100+bonus(d.grade(art))+2*d.grade(d.passive()))/100f;
    }
    static void aura(ServerPlayerEntity p,int grade){
        if(grade==0)return;
        MurimEffectType fx=switch(grade){
            case 1->MurimEffectType.SKILL_NORTH;
            case 2->MurimEffectType.SKILL_MANUAL;
            case 3->MurimEffectType.SKILL_IRON;
            default->MurimEffectType.ELIXIR_BREAKTHROUGH;
        };
        MurimEffectManager.spawn(fx,p.getWorld(),p.getPos(),p.getYaw(),0,1.3+.38*grade);
    }
    static boolean learn(ServerPlayerEntity p,Gear book,ItemStack stack){
        var d=get(p).data;
        int expected=number(book.key);
        var m=stack.getOrDefault(DATA,new Manual(expected,0));
        if(m.art!=expected||!stack.isOf(book)||stack.isEmpty()||d.school==0)return false;
        int n=expected==0?Arts.foundation(d.school):expected;
        if(n>=16&&n<=33&&Arts.sect(n)!=d.sect){msg(p,"§e"+SECTS[Arts.sect(n)]+" 전용 비급입니다.");return false;}
        if((n<=4&&n!=d.school)||(n==34&&d.school!=5)||(n>=10&&n!=34&&!Arts.matches(n,d.school))){
            msg(p,"§c다른 계열의 비급입니다.");return false;
        }
        boolean known=(d.books&(1L<<n))!=0;
        if(known&&m.grade<=d.grade(n)){
            if(p.isCreative()){msg(p,"§e이미 같은 등급 이상으로 익혔습니다.");return false;}
            d.gain(4);msg(p,"§b중복 비급 · 숙련 +4");
        }else{
            d.books|=1L<<n;
            d.grades[n]=(byte)m.grade;
            d.markDirty();
            Wire.send(p,new Wire.Ranks(d.grades.clone()));
            msg(p,NAMES[m.grade]+" §f"+(known?"승급":"습득")+(Arts.get(n)!=null?" · K에서 장착":""));
            aura(p,m.grade);
        }
        return true;
    }
}
```

## src/main/java/kr/wuxia/TalismanType.java

```java
package kr.wuxia;

import java.util.Locale;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import kr.wuxia.effect.*;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.*;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.*;
import net.minecraft.world.RaycastContext;
import static kr.wuxia.Wuxia.*;
import static kr.wuxia.effect.MurimEffectType.*;

public enum TalismanType {
    FIRE(TALISMAN_FIRE,3.5,3,1,9,12,42),
    ICE(TALISMAN_ICE,3,4,1,7,12,50),
    LIGHTNING(TALISMAN_THUNDER,3,16,1,13,15,60),
    BINDING(TALISMAN_BIND,2.5,4,4,3,14,68),
    DETONATION(TALISMAN_DETONATE,4,15,3,5,18,78),
    HEALING(TALISMAN_HEAL,4,4,1,8,16,90);

    final MurimEffectType fx;
    final double radius;
    final int delay,pulses,power,cost,cooldown;
    TalismanType(MurimEffectType fx,double radius,int delay,int pulses,int power,int cost,int cooldown){
        this.fx=fx;this.radius=radius;this.delay=delay;this.pulses=pulses;
        this.power=power;this.cost=cost;this.cooldown=cooldown;
    }
    static TalismanType byKey(String key){
        return valueOf(key.substring(0,key.length()-"_talisman".length()).toUpperCase(Locale.ROOT));
    }
    Gear.Spec spec(){return new Gear.Spec(5,3,1.6,.08,1.5,0,0,0,cost,cooldown,power,false,false);}
    static boolean enemy(LivingEntity e){return e instanceof HostileEntity||e instanceof Actors.Friend f&&f.dummy();}
    static boolean ally(ServerPlayerEntity owner,LivingEntity e){
        return e==owner||e instanceof ServerPlayerEntity p&&!p.isSpectator()&&Social.allies(owner,p);
    }
    record Contact(LivingEntity target,Vec3d center,float yaw,float pitch){
        static Contact body(ServerPlayerEntity p,LivingEntity target){
            var center=target.getBoundingBox().getCenter();
            var toward=p.getPos().subtract(center);
            return new Contact(target,center,(float)Math.toDegrees(Math.atan2(-toward.x,toward.z)),0);
        }
        static Contact surface(BlockHitResult hit,float yaw){
            var face=hit.getSide();
            boolean horizontal=face.getAxis().isHorizontal();
            return new Contact(null,hit.getPos().add(Vec3d.of(face.getVector()).multiply(.06)),
                horizontal?face.asRotation():yaw,horizontal?0:-90*face.getOffsetY());
        }
    }
    static Gear held(PlayerEntity p,Hand hand){
        if(hand!=Hand.MAIN_HAND||p.isSpectator()||p.isSneaking()||!p.isAlive()||p.isUsingItem()||p.isSleeping())return null;
        return p.getMainHandStack().getItem() instanceof Gear g&&g.technique!=null&&g.technique.effect==Technique.Effect.SEAL?g:null;
    }
    static ActionResult onBlock(PlayerEntity player,Hand hand,BlockHitResult hit){
        var g=held(player,hand);
        if(g==null)return ActionResult.PASS;
        if(player instanceof ServerPlayerEntity p){
            var eyes=p.getEyePos();var end=hit.getPos();
            if(!Double.isFinite(end.lengthSquared())||eyes.distanceTo(end)>p.getBlockInteractionRange()+.01)return ActionResult.FAIL;
            var ray=p.getWorld().raycast(new RaycastContext(eyes,end.add(end.subtract(eyes).normalize().multiply(.03)),
                RaycastContext.ShapeType.COLLIDER,RaycastContext.FluidHandling.NONE,p));
            if(ray.getType()!=HitResult.Type.BLOCK||!ray.getBlockPos().equals(hit.getBlockPos())||ray.getSide()!=hit.getSide()||
                    ray.getPos().squaredDistanceTo(end)>.01)return ActionResult.FAIL;
            Combat.cast(p,g.spec,Contact.surface(ray,p.getYaw()));
        }
        return ActionResult.SUCCESS;
    }
    static ActionResult onBody(PlayerEntity player,Hand hand,LivingEntity target){
        var g=held(player,hand);
        if(g==null||!target.isAlive()||(!enemy(target)&&!(g.technique==Technique.healing_talisman&&target instanceof PlayerEntity)))return ActionResult.PASS;
        if(player instanceof ServerPlayerEntity p){
            double reach=p.getEntityInteractionRange();
            var box=target.getBoundingBox();
            var eye=p.getEyePos();
            var closest=new Vec3d(Math.clamp(eye.x,box.minX,box.maxX),Math.clamp(eye.y,box.minY,box.maxY),Math.clamp(eye.z,box.minZ,box.maxZ));
            if(target==p||target.getWorld()!=p.getWorld()||closest.squaredDistanceTo(eye)>reach*reach||
                !p.canSee(target)||target instanceof PlayerEntity&&!ally(p,target))return ActionResult.FAIL;
            Combat.cast(p,g.spec,Contact.body(p,target));
        }
        return ActionResult.SUCCESS;
    }
    static void register(){
        UseBlockCallback.EVENT.register((player,level,hand,hit)->onBlock(player,hand,hit));
        UseEntityCallback.EVENT.register((player,level,hand,target,hit)->
            target instanceof LivingEntity e?onBody(player,hand,e):ActionResult.PASS);
    }
    static void attach(ServerPlayerEntity p,Technique move,Gear.Spec spec,float value,Contact hit){
        var cast=new Cast(move,spec,value,hit.target,hit.center,p.getYaw());
        get(p).seal=cast;
        var item=Gear.item(move.name()).getDefaultStack();
        var mark=hit.center;
        if(hit.target!=null)mark=mark.add(Vec3d.fromPolar(0,hit.yaw).multiply(hit.target.getWidth()*.5+.06));
        MurimEffectManager.spawn(TALISMAN_ATTACH,p.getWorld(),mark,hit.yaw,hit.pitch,1.15,
            item,hit.target==null?-1:hit.target.getId(),Math.max(TALISMAN_ATTACH.form.life,cast.type.delay+(cast.type.pulses-1)*12+2));
    }
    static final class Cast {
        private final TalismanType type;
        private final Technique move;
        private final Gear.Spec spec;
        private final float value,yaw;
        private final LivingEntity target;
        private Vec3d center;
        private int timer,remaining;
        Cast(Technique move,Gear.Spec spec,float value,LivingEntity target,Vec3d pos,float yaw){
            this.move=move;this.spec=spec;this.value=value;this.target=target;this.yaw=yaw;
            type=byKey(move.name());center=pos;timer=type.delay;remaining=type.pulses;
        }
        boolean tick(ServerPlayerEntity p){
            var w=p.getServerWorld();
            if(!p.isAlive()||p.isSpectator())return false;
            if(target!=null&&target.isAlive()&&!target.isRemoved()&&target.getWorld()==w){
                var next=target.getBoundingBox().getCenter();
                if(next.squaredDistanceTo(center)>64)return false;
                center=next;
            }
            if(!w.getChunkManager().isChunkLoaded(MathHelper.floor(center.x)>>4,MathHelper.floor(center.z)>>4))return false;
            if(--timer>0)return true;
            double r=type.radius;
            Vec3d base=target==null?center:center.add(0,-target.getHeight()*.5,0);
            MurimEffectManager.spawn(type.fx,w,base,yaw,0,r*2);
            if(type==LIGHTNING)MurimEffectManager.spawn(TALISMAN_THUNDER_BOLT,w,center.add(0,1.6,0),yaw,90,2.4);
            if(type==DETONATION)MurimEffectManager.spawn(SLASH_CRITICAL,w,center,yaw,0,2.15);
            Practice.area(p,center,r,r,180);
            int hits=0;
            if(type==HEALING&&eligible(p,p)) {heal(p,p);hits++;}
            for(var e:w.getEntitiesByClass(LivingEntity.class,new Box(center,center).expand(r),e->e!=p&&e.isAlive())){
                if(!eligible(p,e))continue;
                if(type==HEALING){
                    if(!ally(p,e))continue;
                    heal(p,e);
                }else{
                    if(!enemy(e)||!Combat.hit(p,e,spec,value,"@"+move.name(),type.fx))continue;
                    switch(type){
                        case FIRE->e.setOnFireFor(4);
                        case ICE->{e.setFrozenTicks(Math.max(120,e.getFrozenTicks()));slow(e,60,8);}
                        case LIGHTNING->{slow(e,32,5);weak(e,80);}
                        case BINDING->{slow(e,36,8);weak(e,50);}
                        default->{}
                    }
                }
                if(++hits>=12)break;
            }
            if(hits==0)Practice.report(p,"@"+move.name(),type.fx,target!=null?target:p,0,type==HEALING);
            get(p).sound.play(p,center,type==HEALING?ModSounds.JADE:ModSounds.HIT,.85f);
            timer=12;
            return --remaining>0;
        }
        boolean eligible(ServerPlayerEntity p,LivingEntity e){
            if(!e.isAlive()||e.getWorld()!=p.getWorld())return false;
            Vec3d point=e.getBoundingBox().getCenter();
            if(point.squaredDistanceTo(center)>type.radius*type.radius)return false;
            return p.getWorld().raycast(new RaycastContext(center,point,RaycastContext.ShapeType.COLLIDER,
                RaycastContext.FluidHandling.NONE,p)).getType()==HitResult.Type.MISS;
        }
        void heal(ServerPlayerEntity p,LivingEntity e){
            float before=e.getHealth();
            e.heal(value);
            e.addStatusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION,160,0,false,false,true));
            Practice.report(p,"@"+move.name(),type.fx,e,e.getHealth()-before,true);
        }
        void weak(LivingEntity e,int ticks){
            e.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS,ticks,1,false,false,true));
        }
        void slow(LivingEntity e,int ticks,int level){
            e.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS,ticks,level,false,false,true));
        }
    }
}
```

## src/main/java/kr/wuxia/Gear.java

```java
package kr.wuxia;

import kr.wuxia.effect.MurimEffectManager;
import kr.wuxia.effect.MurimEffectType;
import static kr.wuxia.effect.MurimEffectType.*;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import net.minecraft.component.type.*;
import net.minecraft.entity.*;
import net.minecraft.entity.attribute.*;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.world.World;
import static kr.wuxia.Wuxia.*;
import static net.minecraft.entity.attribute.EntityAttributes.*;
import static net.minecraft.entity.attribute.EntityAttributeModifier.Operation.*;

public final class Gear extends Item {
    record Spec(int type,double damage,double speed,double chance,double mult,double movement,double hp,
                double armor,int cost,int cool,float power,boolean wood,boolean cold){}
    static final Map<String,Item> ALL=new LinkedHashMap<>();
    final String key,kind;
    final Spec spec;
    final Technique technique;
    public static Item item(String k){return Objects.requireNonNull(ALL.get(k),k);}
    static boolean equipped(PlayerEntity p,EquipmentSlot slot,String k){return p.getEquippedStack(slot).isOf(item(k));}
    static boolean jade(PlayerEntity p){return equipped(p,EquipmentSlot.OFFHAND,"jade_talisman");}
    static int cost(ServerPlayerEntity p){
        if(!(p.getMainHandStack().getItem() instanceof Gear g)||g.spec==null)return 0;
        int amount=g.spec.type==3?12:g.spec.cost;
        return lineage(get(p).data.sect)==g.spec.type && equipped(p,EquipmentSlot.CHEST,"sect_robe")?Math.round(amount*.9f):amount;
    }
    static Spec weapon(String k,String kind){
        return switch(k){
            case "dagger" -> new Spec(4,6,1.85,.13,1.65,.03,0,0,11,24,9,false,false);
            case "shuriken" -> new Spec(4,3,2.5,.12,1.6,.07,0,0,4,10,4,false,false);
            case "fire_talisman","ice_talisman","lightning_talisman","binding_talisman","detonation_talisman","healing_talisman" -> TalismanType.byKey(k).spec();
            case "thunder_talisman" -> new Spec(5,3,1.7,.1,1.55,0,0,0,10,36,7,false,false);
            case "ward_talisman" -> new Spec(5,3.5,1.6,.08,1.5,0,0,1,14,80,6,false,false);
            case "moonfall_sword" -> new Spec(1,7,1.75,.14,1.7,.04,0,0,13,46,6.5f,false,true);
            case "sunfire_saber" -> new Spec(2,9,1.15,.09,1.85,0,2,0,17,76,11,false,false);
            case "tiger_knuckle" -> new Spec(3,5,2.1,.16,1.55,.03,0,2,0,0,3,false,false);
            case "storm_spear" -> new Spec(3,6,1.65,.11,1.65,.05,0,0,0,0,4,false,false);
            case "eclipse_glaive" -> new Spec(3,8,1.32,.09,1.7,0,2,1,0,0,5,false,false);
            case "lotus_dart" -> new Spec(4,4,2.2,.21,1.75,.07,0,0,9,21,5,false,false);
            case "wooden_sword" -> new Spec(1,3,1.6,.05,1.5,0,0,0,12,36,5,true,false);
            case "qinggang_sword","azure_steel_sword" -> new Spec(1,6.5,1.65,.12,1.65,.05,0,0,10,50,5.5f,false,false);
            case "xuanming_sword" -> new Spec(1,8.5,1.65,.15,1.8,.06,0,0,12,50,7,false,true);
            case "overlord_saber","dragon_slayer_saber" -> new Spec(2,8,1.25,.10,1.75,0,4,0,15,80,10,false,false);
            case "vajra_gauntlet","vajra_knuckle" -> new Spec(3,5.5,1.85,.14,1.6,0,6,2,0,0,3,false,false);
            case "heaven_sword" -> new Spec(1,10,1.7,.20,2,.08,0,0,14,40,10,false,false);
            default -> switch(kind){
                case "sword" -> new Spec(1,5,1.6,.08,1.6,0,0,0,12,36,6,false,false);
                case "saber" -> new Spec(2,6,1.35,.08,1.6,0,0,0,15,65,8,false,false);
                case "fist","staff" -> new Spec(3,4,1.8,.1,1.6,0,0,0,0,0,2,false,k.equals("ice_soul_knuckle"));
                case "dart" -> new Spec(4,4.5,2,.18,1.8,.08,0,0,8,24,4.5f,false,false);
                default -> null;
            };
        };
    }
    static void mod(AttributeModifiersComponent.Builder b,RegistryEntry<EntityAttribute> attr,String id,double amount,
                    AttributeModifierSlot slot,boolean ratio){
        if(amount!=0)b.add(attr,new EntityAttributeModifier(Wuxia.id(id),amount,ratio?ADD_MULTIPLIED_BASE:ADD_VALUE),slot);
    }
    static Settings settings(Spec w,String k){
        var b=AttributeModifiersComponent.builder();
        if(w!=null){
            var slot=AttributeModifierSlot.MAINHAND;
            mod(b,GENERIC_ATTACK_DAMAGE,"weapon",w.damage,slot,false);
            mod(b,GENERIC_ATTACK_SPEED,"rate",w.speed-4,slot,false);
            mod(b,GENERIC_MOVEMENT_SPEED,"stride",w.movement,slot,true);
            mod(b,GENERIC_MAX_HEALTH,"weapon_hp",w.hp,slot,false);
            mod(b,GENERIC_ARMOR,"guard",w.armor,slot,false);
        }else if(k.equals("jade_talisman"))mod(b,GENERIC_MAX_HEALTH,"jade",4,AttributeModifierSlot.OFFHAND,false);
        return new Settings().maxCount(w!=null||k.endsWith("_talisman")||k.equals("sect_compass")?1:64).attributeModifiers(b.build());
    }
    Gear(String k,String kind,Spec spec){
        super(kind.equals("manual")?settings(spec,k).component(Manual.DATA,new Manual(Manual.number(k),0)):settings(spec,k));key=k;this.kind=kind;this.spec=spec;
        technique=spec==null?null:Technique.valueOf(k);
    }
    public static int style(ItemStack stack){
        if(!(stack.getItem() instanceof Gear g)||g.spec==null)return 0;
        return g.spec.type==5?Wire.Motion.SIGIL:g.kind.equals("staff")?Wire.Motion.STAFF:g.spec.type;
    }
    public static int form(ItemStack stack){
        if(!(stack.getItem() instanceof Gear g))return 0;
        if(g.key.endsWith("_spear"))return Wire.Motion.SPEAR;
        if(g.key.endsWith("_glaive"))return Wire.Motion.GLAIVE;
        if(g.key.equals("lotus_dart")||g.key.equals("plum_shuriken")||g.key.equals("shuriken"))return Wire.Motion.STAR;
        return style(stack);
    }

    public static float grip(ItemStack stack){
        if(!(stack.getItem() instanceof Gear g)||g.technique==null)return 0;
        return switch(g.technique){
            case dagger->-.39f;
            case shuriken->.42f;
            case fire_talisman,ice_talisman,lightning_talisman,binding_talisman,detonation_talisman,healing_talisman->(TalismanType.byKey(g.key).ordinal()-2.5f)*.13f;
            case wooden_sword,traveler_staff,flying_dart,iron_knuckle->0;
            case plum_blossom_sword,lotus_dart,vajra_knuckle,blood_demon_saber->.32f;
            case xuanming_sword,heaven_net_needle,ice_soul_knuckle,black_moon_saber->-.31f;
            case heaven_sword,shaolin_demon_staff,vajra_gauntlet,thunder_talisman->.46f;
            case moonfall_sword,eclipse_glaive,overlord_saber,tiger_knuckle->-.47f;
            case qinggang_sword,storm_spear,poison_needle,broad_saber->.18f;
            case azure_steel_sword,white_flower_spear,dragon_slayer_saber->-.16f;
            case iron_wuxia_sword,ward_talisman,plum_shuriken->-.22f;
            case purple_qi_sword,sunfire_saber,azure_dragon_glaive->.56f;
            default->0;
        };
    }
    public static float tempo(ItemStack stack){
        return stack.getItem() instanceof Gear g&&g.spec!=null?(float)g.spec.speed:1.6f;
    }
    public static boolean guarding(LivingEntity e){
        return e.isUsingItem() && e.getActiveHand()==Hand.MAIN_HAND && style(e.getActiveItem())!=0;
    }
    @Override public int getMaxUseTime(ItemStack stack,LivingEntity user){return spec!=null?72000:0;}
    static final class Garment extends ArmorItem {
        private final String key;
        Garment(String k,Type t,Settings settings){super(ArmorMaterials.LEATHER,t,settings);key=k;}
        @Override public void appendTooltip(ItemStack stack,TooltipContext c,List<Text> lines,TooltipType t){
            lines.add(Text.translatable("tip.wuxia_rpg."+key));
        }
    }
    static Item garment(String k){
        var t=k.endsWith("helmet")?ArmorItem.Type.HELMET:k.endsWith("leggings")?ArmorItem.Type.LEGGINGS:
            k.endsWith("boots")?ArmorItem.Type.BOOTS:ArmorItem.Type.CHESTPLATE;
        var set=new Settings().maxCount(1);
        var b=AttributeModifiersComponent.builder();
        if(k.equals("sect_robe")){
            mod(b,GENERIC_MAX_HEALTH,"robe_hp",6,AttributeModifierSlot.CHEST,false);
            mod(b,GENERIC_ARMOR,"robe_armor",4,AttributeModifierSlot.CHEST,false);
            set.attributeModifiers(b.build());
        }else if(k.equals("qingfeng_boots")||k.equals("qianzhi_boots")){
            boolean high=k.startsWith("qianzhi");var slot=AttributeModifierSlot.FEET;
            mod(b,GENERIC_MOVEMENT_SPEED,"run",high?.20:.15,slot,true);
            mod(b,GENERIC_JUMP_STRENGTH,"leap",high?.35:.25,slot,true);
            mod(b,GENERIC_FALL_DAMAGE_MULTIPLIER,"fall",high?-.5:-.35,slot,true);
            set.attributeModifiers(b.build());
        }
        return new Garment(k,t,set);
    }
    static void register(){
        try(var in=new BufferedReader(new InputStreamReader(Objects.requireNonNull(Gear.class.getResourceAsStream("/catalog.tsv")),StandardCharsets.UTF_8))){
            String line;
            while((line=in.readLine())!=null){
                String[] row=line.split("\\t");String k=row[0],kind=row[1];
                Item v=kind.equals("robe")?garment(k):new Gear(k,kind,weapon(k,kind));
                ALL.put(k,Registry.register(Registries.ITEM,id(k),v));
            }
        }catch(IOException e){throw new UncheckedIOException(e);}
    }
    static void registerGroup(){
        var group=net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup.builder()
            .displayName(Text.translatable("itemGroup.wuxia_rpg.armory"))
            .icon(()->item("moonfall_sword").getDefaultStack())
            .entries((context,entries)->{
                for(String kind:List.of("sword","saber","staff","fist","dart","sigil","manual","robe","charm","pill","special","material"))
                    for(var value:ALL.values()){
                        if(kind.equals(value instanceof Gear g?g.kind:"robe"))entries.add(value);
                    }
                for(int grade=1;grade<=4;grade++)
                    for(var value:ALL.values())if(value instanceof Gear g&&g.kind.equals("manual"))entries.add(Manual.stack(g.key,grade));
                entries.add(Relics.altar);entries.add(Relics.seal);entries.add(Relics.furnace);
            }).build();
        Registry.register(Registries.ITEM_GROUP,id("armory"),group);
    }
    @Override public void appendTooltip(ItemStack stack,TooltipContext c,List<Text> lines,TooltipType type){
        if(spec!=null)lines.add(Text.literal("§6치명타 "+Math.round(100*spec.chance)+"% × "+spec.mult+
            (spec.cost>0?(spec.type==5?"  §d영력 ":"  §b내공 ")+spec.cost+" · "+(spec.cool/20f)+"초":"  §e3연타 충격")));
        if(kind.equals("manual")){
            var manual=stack.getOrDefault(Manual.DATA,new Manual(Manual.number(key),0));
            lines.add(Text.literal(Manual.NAMES[manual.grade()]+" §7· 우클릭 학습 · 높은 등급으로 승급"));
            int n=manual.art();
            String tip=n==5||n==6?"지속 시간 증가":n==9?"축지 비용 추가 감소":Arts.passive(n)?"장착 무공 위력 +"+(manual.grade()*2)+"%":
                (n==15?"저항 지속 시간":n==14?"회복량":"위력")+" +"+Manual.bonus(manual.grade())+"%";
            lines.add(Text.literal("§e"+tip));
        }
        if(!kind.equals("material"))lines.add(Text.translatable("tip.wuxia_rpg."+key));
        if(spec!=null)lines.add(Text.literal("§b"+technique.title+" · "+(technique.shots==0?"범위":technique.shots+"갈래")+
            " "+technique.range+"칸"+(spec.type==3?" · 내공 12 · 3초":"")));
        if(technique!=null&&technique.effect==Technique.Effect.SEAL)
            lines.add(Text.literal("§aY 또는 허공 우클릭 · 투척   §6대상·블록 우클릭 · 부착"));
        if(spec!=null)lines.add(Text.literal("§7잠행 + 우클릭 유지 · 전방 방어 (내공 6)"));
    }
    @Override public TypedActionResult<ItemStack> use(World w,PlayerEntity user,Hand hand){
        var stack=user.getStackInHand(hand);
        if(hand!=Hand.MAIN_HAND||kind.equals("material")||kind.equals("charm"))return TypedActionResult.pass(stack);
        if(spec!=null && (user.isSneaking() || spec.type==3)){
            user.setCurrentHand(hand);
            return TypedActionResult.consume(stack);
        }
        if(user instanceof ServerPlayerEntity p && !p.isSpectator()){
            if(spec!=null)Combat.cast(p,spec);
            else consume(p,stack);
        }
        return TypedActionResult.success(stack,w.isClient());
    }
    static boolean cleanse(PlayerEntity p){
        return p.hasStatusEffect(StatusEffects.NAUSEA)||p.hasStatusEffect(StatusEffects.POISON);
    }
    static void quick(ServerPlayerEntity p,int action){
        var d=get(p).data;
        if(d.school==0){msg(p,"§e먼저 무공 계열을 선택하세요.");return;}
        var inv=p.getInventory();ItemStack hp=ItemStack.EMPTY,qi=ItemStack.EMPTY;
        Item ointment=item("wound_ointment"),pill=item("clear_mind_pill");
        for(int i=0;i<inv.size();i++){
            var stack=inv.getStack(i);
            if(stack.isOf(ointment))hp=stack;
            else if(stack.isOf(pill))qi=stack;
            if((action==8||!hp.isEmpty())&&(action==7||!qi.isEmpty()))break;
        }
        if(action==14){
            float lost=p.getMaxHealth()-p.getHealth();
            int missing=d.cap()-d.qi;boolean poison=cleanse(p);
            boolean heal=lost>0&&!hp.isEmpty(),mind=(missing>0||poison)&&!qi.isEmpty();
            if(lost<=0&&missing<=0&&!poison){msg(p,"§a회복이 필요하지 않습니다.");return;}
            if(!heal&&!mind){msg(p,"§e필요한 회복약이 없습니다.");return;}
            long now=clock(p);
            if(heal&&mind){
                if(d.healEnd>now||d.mindEnd>now)heal=d.healEnd<=d.mindEnd;
                else heal=p.getHealth()<=6||(!poison&&(lost>=8||missing<35));
            }
            action=heal?7:8;
        }
        var stack=action==7?hp:qi;
        if(stack.isEmpty()){msg(p,action==7?"§e금창약이 없습니다.":"§e청심환이 없습니다.");return;}
        ((Gear)stack.getItem()).consume(p,stack);
    }
    static void cycle(ServerPlayerEntity p){
        var inv=p.getInventory();
        for(int offset=1;offset<9;offset++){
            int slot=(inv.selectedSlot+offset)%9;
            if(inv.getStack(slot).getItem() instanceof Gear g&&g.spec!=null){
                inv.selectedSlot=slot;
                p.networkHandler.sendPacket(new net.minecraft.network.packet.s2c.play.UpdateSelectedSlotS2CPacket(slot));
                return;
            }
        }
    }
    static void drawTraits(ServerPlayerEntity p){
        var s=get(p);var d=s.data;
        if(d.traits!=0||d.choices!=0){msg(p,"§eK에서 체질을 확인하세요.");return;}
        if(!Social.pay(p,"constitution_ticket",5)){msg(p,"§e체질 뽑기권 5장이 필요합니다.");return;}
        while(Integer.bitCount(d.choices)<5)d.choices|=1<<p.getRandom().nextInt(8);
        d.markDirty();s.dirty=true;msg(p,"§6체질 다섯 개 중 둘을 선택하세요.");
    }
    void consume(ServerPlayerEntity p,ItemStack stack){
        if(key.equals("constitution_ticket")){drawTraits(p);return;}
        var s=get(p);var d=s.data;long now=clock(p);
        if(key.equals("selection_book")){Social.guide(p);return;}
        if(key.equals("sect_compass")){if(d.school>0)Hint.request(p,d.school==5?9:d.school+(p.isSneaking()?4:0));return;}
        if(d.school==0){msg(p,"§e먼저 /wuxia guide 로 계열을 선택하세요.");return;}
        if(kind.equals("manual")){
            if(!Manual.learn(p,this,stack))return;
        }else switch(key){
            case "encounter_scroll"->{
                if(!Combat.ready(p,s,d.scrollEnd,0)||!Hint.request(p,0))return;
                d.scrollEnd=now+200;
            }
            case "wound_ointment"->{
                if(p.getHealth()>=p.getMaxHealth()){msg(p,"§a체력이 가득 찼습니다.");return;}
                if(!Combat.ready(p,s,d.healEnd,0))return;
                p.heal(8);d.healEnd=now+100;msg(p,"§a금창약 · 체력 회복");
            }
            case "clear_mind_pill"->{
                if(d.qi>=d.cap()&&!cleanse(p)){msg(p,"§a내공이 가득 찼습니다.");return;}
                if(!Combat.ready(p,s,d.mindEnd,0))return;
                d.energy(d.qi+35);p.removeStatusEffect(StatusEffects.NAUSEA);p.removeStatusEffect(StatusEffects.POISON);
                d.mindEnd=now+120;msg(p,"§b청심환 · 내공 회복 및 정화");
            }
            case "immortal_pill","immortal_elixir","thousand_year_lingzhi","immortal_peach"->{
                if(d.pills>=3){msg(p,"§c영약 복용 한도 3회에 도달했습니다.");return;}
                d.pills++;restore(p,d);p.setHealth(p.getMaxHealth());d.energy(d.cap());
            }
            case "thousand_year_snow_ginseng"->{if(d.bonus>=30)return;d.bonus+=10;d.energy(d.cap());}
            case "dragon_blood_pill"->{if(d.herbs>=2)return;d.herbs++;restore(p,d);}
            case "antidote_pill"->{p.removeStatusEffect(StatusEffects.POISON);p.removeStatusEffect(StatusEffects.WITHER);}
            case "soul_return_pill"->{p.setHealth(p.getMaxHealth());d.energy(d.cap());}
            case "enlightenment_tea"->d.teaEnd=now+6000;
            default->{return;}
        }
        d.markDirty();s.dirty=true;
        Wire.cue(p,kind.equals("manual")||key.equals("encounter_scroll")?Wire.Motion.READ:Wire.Motion.DRINK,Item.getRawId(this));
        if(!key.equals("encounter_scroll"))stack.decrementUnlessCreative(1,p);
        MurimEffectType fx=switch(key){
            case "dragon_blood_pill"->ELIXIR_BLOOD;
            case "thousand_year_snow_ginseng"->ELIXIR_ICE;
            case "immortal_elixir","immortal_pill"->ELIXIR_BREAKTHROUGH;
            default->kind.equals("manual")||key.equals("encounter_scroll")?SKILL_MANUAL:ELIXIR_RECOVERY;
        };
        MurimEffectManager.spawn(fx,p.getWorld(),fx==ELIXIR_BLOOD?p.getPos().add(0,1,0):p.getPos(),p.getYaw(),0,1.9);
        s.sound.play(p,p.getPos(),ModSounds.JADE,1.2f);
    }
    static void restore(ServerPlayerEntity p,Profile d){
        adjust(p,GENERIC_MAX_HEALTH,"elixir",4*d.pills+2*d.rank()+(d.has(3)?4:0));
        adjust(p,GENERIC_ATTACK_DAMAGE,"blood",d.herbs);
    }
    static void adjust(ServerPlayerEntity p,RegistryEntry<EntityAttribute> attr,String key,int amount){
        var a=p.getAttributeInstance(attr);var id=id(key);
        if(a==null)return;
        var old=a.getModifier(id);
        if(old!=null&&old.value()==amount)return;
        if(old!=null)a.removeModifier(id);
        if(amount!=0)a.addTemporaryModifier(new EntityAttributeModifier(id,amount,ADD_VALUE));
    }
    @Override public boolean postHit(ItemStack stack,LivingEntity target,LivingEntity attacker){
        if(attacker instanceof ServerPlayerEntity p && spec!=null){
            if(spec.type()<=2)MurimEffectManager.spawn(technique.fx,p.getWorld(),p.getPos().add(0,1,0).add(p.getRotationVec(1).multiply(1.5)),p.getYaw(),p.getPitch(),1.35);
            var s=get(p);
            if(spec.type==3){
                if(clock(p)-s.lastCombo>40)s.combo=0;
                s.lastCombo=clock(p);
                if(++s.combo==3){s.combo=0;if(s.data.passive()==29)s.data.energy(s.data.qi+4);target.takeKnockback(.8,p.getX()-target.getX(),p.getZ()-target.getZ());Wire.cue(p,form(stack));}
            }
            Practice.report(p,"@"+key,spec.type<=2?technique.fx:s.critical?SLASH_CRITICAL:SLASH_SPARK,target,target instanceof Actors.Friend?s.melee:s.before-Practice.health(target),false);
            Combat.success(p,target,s.melee,s.critical,spec);
        }
        return true;
    }
    public static void beginMelee(Object attacker,Entity target){
        if(attacker instanceof ServerPlayerEntity p&&target instanceof LivingEntity e&&p.getMainHandStack().getItem() instanceof Gear g&&g.spec!=null)
            get(p).before=Practice.health(e);
    }
    public static float melee(Object attacker,float damage){
        if(attacker instanceof ServerPlayerEntity p && p.getMainHandStack().getItem() instanceof Gear g && g.spec!=null){
            var s=Wuxia.get(p);
            s.critical=Combat.crit(p,g.spec);
            s.melee=Combat.power(p,g.spec,damage,s.critical);
            if(g.spec.type()==3 && s.combo==2 && Wuxia.clock(p)-s.lastCombo<=40)s.melee+=g.spec.power();
            return s.melee;
        }
        return damage;
    }
}
```

## src/main/java/kr/wuxia/Technique.java

```java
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
    fog("오독연무",0,180,0,4.5,SKILL_FOG,Effect.FOG);

    enum Effect {SEAL,PLAIN,PIERCE,PUSH,WEAK,FROST,BURN,DRAIN,LAUNCH,DART,POISON,SNARE,VENOM,ICE,FOG}
    final String title;
    final int shots;
    final double angle,speed,range;
    final MurimEffectType fx;
    final Effect effect;
    Technique(String name,int shots,double degrees,double speed,double range,MurimEffectType fx,Effect effect){
        title=name;this.shots=shots;angle=Math.toRadians(degrees);this.speed=speed;this.range=range;
        this.fx=fx;this.effect=effect;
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
                s.bolts[i]=new Bolt(p,spec,yaw,this,power,volley);fired++;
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
            if(offset.lengthSquared()>range*range||offset.dotProduct(front)<Math.cos(angle)*offset.horizontalLength()-.001||!p.canSee(entity))continue;
            strike(p,(LivingEntity)entity,spec,power);
            if(++hits>=6)break;
        }
        boolean ground=fx.form==MurimEffectType.Form.WAVE||fx.form==MurimEffectType.Form.SEAL;
        var origin=ground?p.getPos():p.getPos().add(front.multiply(1.35)).add(0,1.05,0);
        MurimEffectManager.spawn(fx,p.getWorld(),origin,p.getYaw(),0,ground?range*2:Math.min(3,range*.62));
        return true;
    }
    boolean strike(ServerPlayerEntity p,LivingEntity target,Gear.Spec spec,float power){
        var d=get(p).data;
        boolean poisoned=target.hasStatusEffect(StatusEffects.POISON);
        if(effect==Effect.VENOM&&poisoned)power+=4;
        if(!Combat.hit(p,target,spec,power,Gear.ALL.containsKey(name())?"@"+name():title,fx))return false;
        if(this==shuriken||this==fan)MurimEffectManager.spawn(THROW_FRAGMENT,p.getWorld(),target.getBoundingBox().getCenter(),p.getYaw(),0,1.12);
        switch(effect){
            case PUSH,LAUNCH -> target.takeKnockback(effect==Effect.PUSH?.85:1.55,p.getX()-target.getX(),p.getZ()-target.getZ());
            case WEAK,FOG -> target.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS,80,0,false,false,true));
            case ICE,FROST -> target.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS,80,effect==Effect.ICE?3:1,false,false,true));
            case BURN -> target.setOnFireFor(3);
            case DRAIN -> {if(!(target instanceof Actors.Friend))p.heal(1);}
            case SNARE -> target.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS,50,2,false,false,true));
            default -> {}
        }
        if(spec.type()==4&&(effect==Effect.POISON||effect==Effect.VENOM||effect==Effect.FOG||d.passive()==23||
            p.getRandom().nextFloat()<(d.sect==4?.65f:.35f)))
            target.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON,d.sect==8?120:70,d.passive()==23?1:0,false,false,true));
        if(this==thunder_talisman)MurimEffectManager.spawn(TALISMAN_THUNDER,p.getWorld(),target.getPos(),p.getYaw(),0,2.3);
        return true;
    }
}
```

## src/main/java/kr/wuxia/Bolt.java

```java
package kr.wuxia;

import kr.wuxia.effect.MurimEffectManager;
import kr.wuxia.effect.MurimEffectType;
import static kr.wuxia.effect.MurimEffectType.*;

import net.minecraft.entity.*;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.entity.effect.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.*;
import net.minecraft.world.RaycastContext;
import java.util.function.Predicate;

final class Bolt implements Predicate<Entity> {
    static final int MAX_ACTIVE_PER_OWNER=3, MAX_AGE=32;

    static final class Volley {
        final int[] targets=new int[3*MAX_ACTIVE_PER_OWNER];
        int size;
    }
    private final Volley volley;
    private int age,count;
    private final int maxHits;
    private final Vec3d velocity;
    private Vec3d pos,last;
    private final Gear.Spec spec;
    private final Technique technique;
    private final float power;
    private final ServerPlayerEntity caster;
    private double remaining;
    private boolean dead;
    Bolt(ServerPlayerEntity p,Gear.Spec spec){
        this(p,spec,0,null,spec.power(),new Volley());
    }
    Bolt(ServerPlayerEntity p,Gear.Spec spec,float yawOffset,Technique technique,float power,Volley volley){
        this.volley=volley;caster=p;
        this.spec=spec;this.technique=technique;this.power=power;
        remaining=technique==null?48:technique.range;
        pos=last=p.getEyePos();
        velocity=p.getRotationVec(1).rotateY(yawOffset).multiply(technique!=null?technique.speed:spec.type()==4?1.35:.85);
        maxHits=technique==Technique.dagger?2:technique!=null&&(technique.effect==Technique.Effect.PIERCE||technique.effect==Technique.Effect.ICE)?3:
            spec.type()==4||spec==Combat.PALM?1:Math.min(3,1+Wuxia.get(p).data.rank()/2);
    }
    @Override public boolean test(Entity e){
        if(technique==Technique.healing_talisman&&e instanceof ServerPlayerEntity ally&&e.isAlive()&&TalismanType.ally(caster,ally))return true;
        if(!(e instanceof HostileEntity || e instanceof Actors.Friend f && f.dummy())||!e.isAlive())return false;
        for(int i=0;i<volley.size;i++)if(volley.targets[i]==e.getId())return false;
        return true;
    }
    boolean discard(){dead=true;return false;}
    boolean tick(ServerPlayerEntity owner,Wuxia.Session s){
        if(dead||age++>=MAX_AGE||!owner.isAlive())return discard();
        var world=owner.getServerWorld();double speed=velocity.length();
        Vec3d end=pos.add(remaining<speed?velocity.multiply(remaining/speed):velocity);
        remaining-=speed;
        if(!world.getChunkManager().isChunkLoaded(MathHelper.floor(end.x)>>4,MathHelper.floor(end.z)>>4))return discard();
        var wall=world.raycast(new RaycastContext(pos,end,RaycastContext.ShapeType.COLLIDER,RaycastContext.FluidHandling.NONE,owner));
        if(wall.getType()!=HitResult.Type.MISS)end=wall.getPos();
        Box bounds=new Box(pos,end).expand(.22);
        Practice.trace(owner,bounds);
        boolean seal=technique!=null&&technique.effect==Technique.Effect.SEAL;
        float yaw=(float)Math.toDegrees(Math.atan2(-velocity.x,velocity.z));
        float pitch=(float)Math.toDegrees(Math.atan2(-velocity.y,velocity.horizontalLength()));
        if(technique==Technique.dagger||technique==Technique.shuriken||technique==Technique.fan){
            var trail=technique==Technique.dagger?TRAIL_DAGGER:TRAIL_SHURIKEN;
            MurimEffectManager.spawn(trail,world,pos.lerp(end,.5),yaw,pitch,.85);
        }
        while(count<maxHits){
            var hit=ProjectileUtil.getEntityCollision(world,owner,pos,end,bounds,this,.18f);
            if(hit==null)break;
            LivingEntity target=(LivingEntity)hit.getEntity();volley.targets[volley.size++]=target.getId();count++;
            if(seal){
                TalismanType.attach(owner,technique,spec,power,TalismanType.Contact.body(owner,target));
                return discard();
            }
            if(technique!=null)technique.strike(owner,target,spec,power);
            else if(Combat.hit(owner,target,spec,power,spec==Arts.NEEDLE?"취우독침":spec==Combat.PALM?"혈염장":"검기",
                    spec==Arts.NEEDLE?SKILL_RAIN:spec==Combat.PALM?SKILL_PALM:SLASH_NORMAL)){
                if(spec.type()==4 && (spec==Arts.NEEDLE||owner.getRandom().nextFloat()<(s.data.sect==4?.55f:.35f)))
                    target.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON,s.data.sect==8?120:60,s.data.passive()==23?1:0,false,false,true));
            }
            if(count>=maxHits)return discard();
        }
        if(wall.getType()!=HitResult.Type.MISS||remaining<=0){
            if(seal){
                var hit=wall.getType()==HitResult.Type.MISS?new TalismanType.Contact(null,end,yaw+180,0):TalismanType.Contact.surface(wall,yaw);
                TalismanType.attach(owner,technique,spec,power,hit);
            }
            return discard();
        }
        pos=end;
        if(last.squaredDistanceTo(pos)>=1){
            MurimEffectType type=seal?TALISMAN_FLIGHT:technique!=null?technique.fx:spec==Arts.NEEDLE?SKILL_RAIN:spec==Combat.PALM?SKILL_PALM:spec.cold()?SLASH_FROST:SLASH_NORMAL;
            MurimEffectManager.spawn(type,world,pos,yaw,pitch,spec.type()==4?.95:1.32);
            last=pos;
        }
        return true;
    }
}
```

## src/main/java/kr/wuxia/Combat.java

```java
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
        s.nextGuard=now+12;s.data.energy(s.data.qi-cost);s.dirty=true;
        MurimEffectManager.spawn(SLASH_SPARK,p.getWorld(),p.getEyePos().add(front.multiply(.7)),p.getYaw(),0,1);
        s.sound.play(p,p.getPos(),ModSounds.HIT,1.5f);
        Wire.cue(p,Wire.Motion.PARRY);msg(p,"§b✦ 막기 · 내공 −"+cost);return true;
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
            MurimEffectManager.spawn(g.technique.effect==Technique.Effect.SEAL?TALISMAN_FLIGHT:g.technique.fx,p.getWorld(),p.getEyePos().add(p.getRotationVec(1).multiply(1.25)),p.getYaw(),p.getPitch(),1.12);
        s.sound.play(p,p.getPos(),ModSounds.CUT,spec.type()==2?.78f:1.08f);
    }
    static boolean crit(ServerPlayerEntity p,Gear.Spec w){
        return p.getRandom().nextDouble()<w.chance()+(Gear.jade(p)?.06:0);
    }
    static float power(ServerPlayerEntity p,Gear.Spec w,float base,boolean critical){
        var d=get(p).data;
        if(d.has(0))base++;
        if(d.passive()==19&&p.getHealth()<=p.getMaxHealth()*.5f)base+=2;
        return (float)((base+d.rank()*.45+Profile.tier(d.skills,0)*.75)*(critical?Math.min(2.2,w.mult()+(Gear.jade(p)?.15:0)):1));
    }
    static int conditionBonus(Profile d,LivingEntity target){
        return (d.passive()==25&&target.hasStatusEffect(StatusEffects.SLOWNESS))||
               (d.passive()==31&&target.hasStatusEffect(StatusEffects.POISON))?2:0;
    }
    static boolean hit(ServerPlayerEntity p,LivingEntity target,Gear.Spec spec,float base,String name,kr.wuxia.effect.MurimEffectType fx){
        if(target instanceof ServerPlayerEntity other && Social.allies(p,other))return false;
        base+=conditionBonus(get(p).data,target);
        boolean critical=crit(p,spec);
        float damage=power(p,spec,base,critical);
        float before=Practice.health(target);
        if(!target.damage(p.getDamageSources().playerAttack(p),damage)){
            Practice.report(p,name,fx,target,0,false);
            return false;
        }
        Practice.report(p,name,fx,target,target instanceof Actors.Friend?damage:before-Practice.health(target),false);
        success(p,target,damage,critical,spec);
        return true;
    }
    static void success(ServerPlayerEntity p,LivingEntity target,float damage,boolean crit,Gear.Spec spec){
        var s=get(p);var d=s.data;long now=clock(p);
        if(crit&&d.passive()==17)d.energy(d.qi+2);
        if(crit && Gear.jade(p)&&now>=d.jadeEnd){d.energy(d.qi+2);d.jadeEnd=now+30;d.markDirty();}
        if(!(target instanceof Actors.Friend)){
            d.gain((now<d.teaEnd?2:1)+(spec.wood()&&p.getRandom().nextInt(10)==0?1:0));
        }
        if(spec.cold())target.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS,60,1,false,false,true));
        if(spec==PALM){target.setOnFireFor(3);MurimEffectManager.spawn(SKILL_VOLCANIC,p.getWorld(),target.getPos(),0,0,2.2);}
        var at=target.getPos().add(0,target.getHeight()*.55,0);
        MurimEffectManager.spawn(crit?SLASH_CRITICAL:SLASH_SPARK,p.getWorld(),at,p.getYaw(),0,crit?.96:.56);
        s.sound.play(p,at,ModSounds.HIT,crit?1.22f:1f);

    }
    static void dash(ServerPlayerEntity p,Session s){
        int cost=s.data.dashCost();
        if(s.data.school==0||p.hasVehicle()||p.isSleeping()||p.isUsingItem()||!ready(p,s,s.data.moveEnd,cost))return;
        double range=Gear.equipped(p,EquipmentSlot.FEET,"qianzhi_boots")?8:Gear.equipped(p,EquipmentSlot.FEET,"qingfeng_boots")?7:6;
        Vec3d start=p.getPos(),v=Vec3d.fromPolar(0,p.getYaw());var w=p.getServerWorld();
        int steps=0;
        for(int i=1;i<=range*4;i++){
            var delta=v.multiply(i*.25);var box=p.getBoundingBox().offset(delta);
            if(!w.getWorldBorder().contains(box)||!w.getChunkManager().isChunkLoaded(MathHelper.floor(start.x+delta.x)>>4,MathHelper.floor(start.z+delta.z)>>4)||!w.isSpaceEmpty(p,box))break;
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
```

## src/main/java/kr/wuxia/Arts.java

```java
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
    public static Art get(int id){return id==35?FAN:id>=8&&id<=33?LIST[id-8]:null;}
    static int bookId(String key){
        if(key.equals(FAN.item))return 35;
        for(int i=0;i<LIST.length;i++)if(LIST[i].item.equals(key))return i+8;
        return 0;
    }
    public static int at(int slots,int slot){return (slots>>(slot*6))&63;}
    public static boolean matches(int id,int school){
        Art a=get(id);
        return a!=null&&school>=1&&school<=5&&(a.school==0||a.school==school);
    }
    public static int sect(int id){return id<16||id>33?0:(id-14)/2;}
    public static boolean passive(int id){return id==8||id==9||(id>=16&&id<=33&&(id&1)==1);}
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
        if(id==35){
            if(!p.getMainHandStack().isOf(Gear.item("shuriken"))){msg(p,"§e수리검을 드세요.");return;}
            Gear weapon=(Gear)p.getMainHandStack().getItem();
            if(!Technique.fan.launch(p,weapon.spec,Manual.power(d,id,8)))return;
        }else if(id>=16){
            int i=sect(id)-1;
            Gear weapon=(Gear)p.getMainHandStack().getItem();
            if(!SECT_ATTACKS[i].launch(p,weapon.spec,Manual.power(d,id,DAMAGE[i])))return;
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
        var origin=a.cue==SNOW||a.cue==RAIN?p.getPos().add(0,1,0).add(p.getRotationVec(1).multiply(1.6)):p.getPos();
        double size=switch(a.cue){case SNOW->2.7;case EMBER->8;case ROAR->10;case RAIN->1.2;default->2.2;};
        MurimEffectManager.spawn(fx,p.getWorld(),origin,p.getYaw(),p.getPitch(),size);
        Manual.aura(p,d.grade(id));
        Wire.cue(p,a.cue);
        s.sound.play(p,p.getPos(),a.school==0?ModSounds.JADE:a.cue==ROAR?ModSounds.HIT:ModSounds.CUT,
            a.cue==ROAR?.65f:a.cue==RAIN?1.45f:1f);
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
            if(offset.lengthSquared()>radius*radius||!p.canSee(e))continue;
            if(cue==SNOW&&offset.dotProduct(forward)<.5*offset.horizontalLength())continue;
            var target=(LivingEntity)e;
            if(Combat.hit(p,target,spec,Manual.power(Wuxia.get(p).data,id,spec.power()),get(id).name,cue==SNOW?SKILL_SNOW:cue==EMBER?SKILL_EMBER:SKILL_ROAR)){
                if(cue==EMBER)target.setOnFireFor(3);
                if(cue==ROAR)target.takeKnockback(1.35,-offset.x,-offset.z);
            }
            if(++n==6)break;
        }
    }
}
```

## src/main/java/kr/wuxia/Practice.java

```java
package kr.wuxia;

import com.mojang.brigadier.CommandDispatcher;
import java.util.*;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.*;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.*;
import kr.wuxia.effect.MurimEffectType;
import static kr.wuxia.Wuxia.*;
import static net.minecraft.server.command.CommandManager.literal;

final class Practice {
    static void register(CommandDispatcher<ServerCommandSource> dispatcher){
        dispatcher.register(literal("murim")
            .then(literal("testall").requires(src->src.hasPermissionLevel(2)).executes(c->grant(c.getSource().getPlayerOrThrow())))
            .then(literal("hitbox")
                .executes(c->{var p=c.getSource().getPlayerOrThrow();return debug(p,!get(p).debug);})
                .then(literal("on").executes(c->debug(c.getSource().getPlayerOrThrow(),true)))
                .then(literal("off").executes(c->debug(c.getSource().getPlayerOrThrow(),false)))));
    }
    static int debug(ServerPlayerEntity p,boolean active){
        get(p).debug=active;
        if(!active)Wire.send(p,new Wire.Bounds(new Box(BlockPos.ORIGIN),0,0,-1));
        msg(p,active?"§b투사체 §c대상 §a범위 §e각도":"§7타격 판정 표시 끔");
        return 1;
    }
    static void trace(ServerPlayerEntity p,Box box){
        if(get(p).debug)Wire.send(p,new Wire.Bounds(box,0,0,0));
    }
    static void area(ServerPlayerEntity p,Vec3d center,double radius,double height,double halfAngle){
        if(get(p).debug)Wire.send(p,new Wire.Bounds(new Box(center,center).expand(radius,height,radius),p.getYaw(),(float)halfAngle,2));
    }
    static float health(LivingEntity e){return e.getHealth()+e.getAbsorptionAmount();}
    static void report(ServerPlayerEntity p,String label,MurimEffectType fx,LivingEntity e,float amount,boolean heal){
        if(get(p).debug)Wire.send(p,new Wire.Bounds(e.getBoundingBox(),0,0,1));
        boolean dummy=e instanceof Actors.Friend f&&f.dummy();
        String number=String.format(Locale.ROOT,"%.1f",Math.max(0,amount));
        String left=String.format(Locale.ROOT,"%.1f",e.getHealth());
        var name=label.startsWith("@")?Gear.item(label.substring(1)).getName():Text.literal(label);
        p.sendMessage(Text.literal("§6[").append(name).append(" §7| §b"+fx.name()+" §7| "+
            (heal?"§a회복 ":"§c"+(dummy?"목인 ":"피해 "))+number+" §7| §fHP "+left+"§6]"),true);
    }
    private static void pack(List<ItemStack> boxes,String title,Item box,List<ItemStack> items){
        for(int i=0;i<items.size();i+=27){
            ItemStack stack=box.getDefaultStack();
            stack.set(DataComponentTypes.CUSTOM_NAME,Text.literal(title+" "+(1+i/27)));
            stack.set(DataComponentTypes.CONTAINER,ContainerComponent.fromStacks(items.subList(i,Math.min(i+27,items.size()))));
            boxes.add(stack);
        }
    }
    static List<ItemStack> kits(){
        List<ItemStack> boxes=new ArrayList<>(),arms=new ArrayList<>(),pills=new ArrayList<>();
        List<String> books=new ArrayList<>();
        for(Item value:Gear.ALL.values())if(value instanceof Gear g){
            if(g.spec!=null)arms.add(value.getDefaultStack());
            if(g.kind.equals("manual"))books.add(g.key);
            if(g.kind.equals("pill"))pills.add(value.getDefaultStack());
        }
        pack(boxes,"무림 병기와 부적",Items.BLACK_SHULKER_BOX,arms);
        pack(boxes,"영약",Items.GREEN_SHULKER_BOX,pills);
        Item[] dyes={Items.WHITE_SHULKER_BOX,Items.CYAN_SHULKER_BOX,Items.PURPLE_SHULKER_BOX,Items.YELLOW_SHULKER_BOX,Items.RED_SHULKER_BOX};
        for(int grade=0;grade<5;grade++){
            List<ItemStack> pages=new ArrayList<>();
            for(String key:books)pages.add(Manual.stack(key,grade));
            pack(boxes,Manual.NAMES[grade]+" 비급",dyes[grade],pages);
        }
        return boxes;
    }
    static int grant(ServerPlayerEntity p){
        var boxes=kits();
        if(p.getInventory().main.stream().filter(ItemStack::isEmpty).count()<boxes.size()){
            msg(p,"§e시험 상자를 받으려면 가방 "+boxes.size()+"칸이 비어 있어야 합니다.");return 0;
        }
        for(var box:boxes)p.getInventory().insertStack(box);
        msg(p,"§a무림 시험 상자 "+boxes.size()+"개 지급 · /murim hitbox");
        return 1;
    }
}
```

## src/main/java/kr/wuxia/WildLoot.java

```java
package kr.wuxia;

import java.util.Set;
import java.io.*;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.loot.function.SetComponentsLootFunction;
import java.nio.file.Files;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;

final class WildLoot {
    static final Set<String> CAVES=Set.of("simple_dungeon","abandoned_mineshaft","ancient_city",
        "stronghold_corridor","stronghold_crossing","stronghold_library");
    static final Set<String> WILD=Set.of("desert_pyramid","jungle_temple","ruined_portal","shipwreck_supply",
        "shipwreck_treasure","buried_treasure","pillager_outpost","igloo_chest");
    private static LootPool.Builder bonus(float chance){
        return LootPool.builder().conditionally(RandomChanceLootCondition.builder(chance));
    }
    static final String[] PAGES={"martial_manual","basic_qi_manual","step_swiftness_manual","snow_arc_manual",
        "ember_wheel_manual","lion_roar_manual","jade_rain_manual","spring_breath_manual","iron_skin_manual","whirlwind_manual"};
    private static final String[] KEYS={"common","rare","epic","legendary","mythic"};
    private static final int[] WEIGHTS={2000000,200000,20000,2000,200};
    static int total;
    private static void load(){
        var file=FabricLoader.getInstance().getConfigDir().resolve("murim-manuals.properties");
        var props=new Properties();
        try{
            if(Files.exists(file))try(var input=Files.newInputStream(file)){props.load(input);}
            var weights=WEIGHTS.clone();
            int sum=0;
            for(int i=0;i<weights.length;i++){
                String def=Double.toString(weights[i]/1000000d);
                props.putIfAbsent(KEYS[i],def);
                double percent=Double.parseDouble(props.getProperty(KEYS[i]));
                if(!Double.isFinite(percent)||percent<0||percent>100)throw new IllegalArgumentException(KEYS[i]);
                weights[i]=(int)Math.round(percent*1000000);
                sum+=weights[i];
            }
            if(sum>100000000)throw new IllegalArgumentException("total > 100%");
            if(!Files.exists(file))try(var out=Files.newOutputStream(file)){props.store(out,"Percent per chest or Murim enemy. Total <= 100.");}
            System.arraycopy(weights,0,WEIGHTS,0,weights.length);
        }catch(IOException|IllegalArgumentException ex){
            System.err.println("Murim manual rates: using defaults. "+ex);
        }
        total=java.util.Arrays.stream(WEIGHTS).sum();
    }
    private static LootPool.Builder manuals(){
        var pool=bonus(total/100000000f);
        for(int g=0;g<5;g++)if(WEIGHTS[g]>0)for(String key:PAGES)
            pool.with(ItemEntry.builder(Gear.item(key)).weight(WEIGHTS[g])
                .apply(SetComponentsLootFunction.builder(Manual.DATA,new Manual(Manual.number(key),g))));
        return pool;
    }
    static void register(){
        load();
        LootTableEvents.MODIFY.register((key,builder,source,registries)->{
            var id=key.getValue();
            if(!source.isBuiltin())return;
            if(id.getNamespace().equals("wuxia_rpg")&&id.getPath().startsWith("entities/")){
                if(total>0)builder.pool(manuals());
                return;
            }
            if(!id.getNamespace().equals("minecraft")||!id.getPath().startsWith("chests/"))return;
            String name=id.getPath().substring(7);
            boolean cave=CAVES.contains(name);
            if(!cave&&!WILD.contains(name))return;
            builder.pool(bonus(cave?.18f:.12f)
                .with(ItemEntry.builder(Gear.item("clear_mind_pill")).weight(6))
                .with(ItemEntry.builder(Gear.item("dragon_blood_pill")).weight(2))
                .with(ItemEntry.builder(Gear.item("immortal_pill")).weight(1))
                .with(ItemEntry.builder(Gear.item("immortal_elixir")).weight(1)));
            if(total>0)builder.pool(manuals());
            builder.pool(bonus(.4f).with(ItemEntry.builder(Gear.item("copper_coin"))
                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2,6)))));
        });
    }
}
```

## src/main/java/kr/wuxia/Profile.java

```java
package kr.wuxia;

import net.minecraft.nbt.*;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.world.PersistentState;
import java.util.*;

public final class Profile extends PersistentState {
    static final Type<Profile> TYPE=new Type<>(Profile::new, Profile::read, null);
    static Profile of(ServerPlayerEntity p) {
        return p.getServer().getOverworld().getPersistentStateManager().getOrCreate(TYPE,"wuxia_rpg_"+p.getUuidAsString());
    }
    public static final int[] CAPS={60,80,105,135,170,210};
    static final int[] LEVELS={0,12,35,80,150,250};
    public int qi=60, xp, skills, school, sect, pills, contribution, bonus, herbs;
    public long books;
    final byte[] grades=new byte[Manual.COUNT];
    int grade(int book){
        return book>0&&book<grades.length&&(books&(1L<<book))!=0?grades[book]:0;
    }
    int spirit=40,blessings,choices,traits;
    boolean issued;
    public static final String[] TRAITS={"천무지체","태음지체","영맥지체","금강지체","비연지체","순양지체","구음지체","무골"};
    public static final String[] BENEFITS={"피해 +1","내공 상한 +20","영력 상한 +20","체력 +4","축지 비용 −3","초당 내공 +1","초당 영력 +1","숙련 획득 +1"};
    boolean has(int index){return (traits&(1<<index))!=0;}
    int spiritCap(){return 40+(has(2)?20:0)+((blessings&1)!=0?20:0);}
    void spirit(int value){
        int next=Math.clamp(value,0,spiritCap());
        if(next!=spirit){spirit=next;markDirty();}
    }
    boolean pick(int mask){
        if(traits!=0||Integer.bitCount(mask)!=2||(mask&choices)!=mask)return false;
        traits=mask;choices=0;markDirty();return true;
    }
    int slots;
    int passive(){return Arts.at(slots,2);}
    public static int dashCost(int skills,int slots,int traits,int grade){
        return Math.max(1,dashCost(skills)-(Arts.at(slots,2)==9?3+grade:0)-((traits&16)!=0?3:0));
    }
    int dashCost(){return dashCost(skills,slots,traits,grade(9));}
    boolean equip(int slot,int book){
        if(slot<0||slot>2||school==0)return false;
        if(book!=0&&(!Arts.unlocked(book,school,sect,books)||(slot==2)!=Arts.passive(book)))return false;
        if(book!=0&&slot<2&&Arts.at(slots,1-slot)==book)slots&=~(63<<(6*(1-slot)));
        slots=(slots&~(63<<(6*slot)))|(book<<(6*slot));
        markDirty();return true;
    }
    long attackEnd, moveEnd, healEnd, mindEnd, scrollEnd, teaEnd, jadeEnd;
    final Map<String,Spot> spots=new LinkedHashMap<>();
    public record Spot(String dim, long pos) {}
    public static int rank(int xp){int i=0;while(i<5&&xp>=LEVELS[i+1])i++;return i;}
    int rank(){return rank(xp);}
    public static int threshold(int rank){return LEVELS[rank];}
    public static int tier(int skills,int branch){return (skills>>(branch*2))&3;}
    public static int points(int xp,int skills){return rank(xp)-tier(skills,0)-tier(skills,1)-tier(skills,2);}
    public static int dashCost(int skills){return 15-2*tier(skills,2);}
    boolean train(int branch){
        if(school==0||branch<0||branch>2||tier(skills,branch)>=2||points(xp,skills)<=0)return false;
        skills+=1<<(branch*2);markDirty();return true;
    }
    int cap(){return CAPS[rank()]+bonus+(has(1)?20:0);}
    void energy(int v){int q=Math.clamp(v,0,cap()); if(q!=qi){qi=q;markDirty();}}
    void gain(int v){if(v>0 && xp<1000000){xp=Math.min(1000000,xp+v+(has(7)?1:0));markDirty();}}
    boolean choose(int n){if(n<1||n>5||school!=0)return false;school=n;markDirty();return true;}
    boolean join(int n){if(n<1||n>9||Wuxia.lineage(n)!=school||sect!=0)return false;sect=n;markDirty();return true;}
    boolean hasSpace(String key){
        return spots.containsKey(key)||key.equals("back")||spots.size()<(spots.containsKey("back")?65:64);
    }
    boolean remember(String name,Spot pos){
        if(pos.equals(spots.get(name)) || !hasSpace(name))return false;
        spots.put(name,pos);markDirty();return true;
    }
    boolean forget(String key){if(spots.remove(key)==null)return false;markDirty();return true;}
    static Profile read(NbtCompound n, RegistryWrapper.WrapperLookup lookup) {
        var p=new Profile();
        p.qi=n.contains("q")?n.getInt("q"):60;p.xp=n.getInt("x");p.school=n.getInt("s");p.sect=n.getInt("f");
        p.pills=n.getInt("p");p.books=n.getLong("b");p.contribution=n.getInt("c");p.bonus=n.getInt("m");p.herbs=n.getInt("h");
        p.issued=n.getBoolean("issued");
        p.blessings=n.getInt("blessings")&7;
        p.traits=n.getInt("traits")&255;p.choices=n.getInt("choices")&255;
        if(Integer.bitCount(p.traits)!=2)p.traits=0;
        if(p.traits!=0||Integer.bitCount(p.choices)!=5)p.choices=0;
        if(n.contains("spirit"))p.spirit=Math.clamp(n.getInt("spirit"),0,p.spiritCap());
        var levels=n.getByteArray("grades");
        for(int i=1;i<Math.min(levels.length,p.grades.length);i++)
            if((p.books&(1L<<i))!=0&&levels[i]>0&&levels[i]<5)p.grades[i]=levels[i];
        int saved=n.getInt("arts");
        for(int slot=0;slot<3;slot++){
            int book=Arts.at(saved,slot);
            if(book!=0)p.equip(slot,book);
        }
        p.setDirty(false);
        p.attackEnd=n.getLong("a");p.moveEnd=n.getLong("d");p.healEnd=n.getLong("w");p.mindEnd=n.getLong("i");
        p.scrollEnd=n.getLong("r");p.teaEnd=n.getLong("t");p.jadeEnd=n.getLong("j");
        int skills=n.getInt("u");
        if(skills>=0&&skills<64&&points(p.xp,skills)>=0&&tier(skills,0)<3&&tier(skills,1)<3&&tier(skills,2)<3)p.skills=skills;
        NbtCompound places=n.getCompound("loc");
        for(String k:places.getKeys()){
            var v=places.getCompound(k);
            if(p.hasSpace(k))p.spots.put(k,new Spot(v.contains("d")?v.getString("d"):"minecraft:overworld",v.getLong("p")));
        }
        return p;
    }
    private static void put(NbtCompound n,String k,int v){if(v!=0)n.putInt(k,v);}
    private static void expiry(NbtCompound n,String k,long v){if(v>0)n.putLong(k,v);}
    @Override public NbtCompound writeNbt(NbtCompound n, RegistryWrapper.WrapperLookup lookup){
        if(qi!=60)n.putInt("q",qi);
        put(n,"x",xp);put(n,"s",school);put(n,"f",sect);put(n,"p",pills);if(books!=0){n.putLong("b",books);n.putByteArray("grades",grades.clone());}
        if(issued)n.putBoolean("issued",true);
        if(spirit!=40)n.putInt("spirit",spirit);
        put(n,"choices",choices);put(n,"traits",traits);put(n,"blessings",blessings);
        put(n,"arts",slots);put(n,"u",skills);put(n,"c",contribution);put(n,"m",bonus);put(n,"h",herbs);
        expiry(n,"a",attackEnd);expiry(n,"d",moveEnd);expiry(n,"w",healEnd);expiry(n,"i",mindEnd);
        expiry(n,"r",scrollEnd);expiry(n,"t",teaEnd);expiry(n,"j",jadeEnd);
        if(!spots.isEmpty()){
            var places=new NbtCompound();
            spots.forEach((k,v)->{
                var t=new NbtCompound();
                if(!v.dim.equals("minecraft:overworld"))t.putString("d",v.dim);
                t.putLong("p",v.pos);places.put(k,t);
            });
            n.put("loc",places);
        }
        return n;
    }
}
```

## src/main/java/kr/wuxia/Wire.java

```java
package kr.wuxia;

import net.fabricmc.fabric.api.networking.v1.*;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.server.network.ServerPlayerEntity;

public final class Wire {
    private Wire(){}
    public record Motion(int actor,int kind,int prop) implements CustomPayload {
        public static final int SWORD=1,SABER=2,FIST=3,DART=4,STAFF=5,DASH=6,LEAP=7,READ=8,DRINK=9,PARRY=10,PALM=12,
            SPEAR=13,GLAIVE=14,STAR=15,SNOW=16,EMBER=17,ROAR=18,RAIN=19,SPRING=20,IRON=21,SIGIL=31,PRESS=32;
        public static final Id<Motion> ID=new Id<>(Wuxia.id("motion"));
        public static final PacketCodec<RegistryByteBuf,Motion> CODEC=PacketCodec.of((v,b)->{
            b.writeVarInt(v.actor);b.writeByte(v.kind);
            if(v.kind==READ||v.kind==DRINK)b.writeVarInt(v.prop);
        },b->{
            int actor=b.readVarInt(),kind=b.readUnsignedByte();
            return new Motion(actor,kind,kind==READ||kind==DRINK?b.readVarInt():0);
        });
        public Id<Motion> getId(){return ID;}
    }
    static void cue(ServerPlayerEntity p,int action){
        cue(p,action,0);
    }
    static void cue(ServerPlayerEntity p,int action,int prop){
        Motion cue=new Motion(p.getId(),action,prop);
        send(p,cue);
        for(var viewer:PlayerLookup.tracking(p))if(viewer!=p && viewer.squaredDistanceTo(p)<=48*48) send(viewer,cue);
    }
    public record Input(int action) implements CustomPayload {
        public static final Id<Input> ID=new Id<>(Wuxia.id("input"));
        public static final PacketCodec<RegistryByteBuf,Input> CODEC=PacketCodec.of((v,b)->b.writeByte(v.action),b->new Input(b.readUnsignedByte()));
        public Id<Input> getId(){return ID;}
    }
    public record Hud(int qi,int max,int xp,int school,int sect,int attack,int move,int cost,int flags,long books,int slots,int spirit,int spiritMax,int blessings,int choices,int traits) implements CustomPayload {
        public Hud(int qi,int max,int xp,int school,int sect,int attack,int move,int cost,int flags){
            this(qi,max,xp,school,sect,attack,move,cost,flags,0,0,40,40,0,0,0);
        }
        public int skills(){return (flags>>1)&63;}
        public static final Id<Hud> ID=new Id<>(Wuxia.id("hud"));
        public static final PacketCodec<RegistryByteBuf,Hud> CODEC=PacketCodec.of((v,b)->{
            b.writeVarInt(v.qi);b.writeVarInt(v.max);b.writeVarInt(v.xp);b.writeByte(v.school);b.writeByte(v.sect);
            b.writeVarInt(v.attack);b.writeVarInt(v.move);b.writeByte(v.cost);b.writeByte(v.flags);b.writeVarLong(v.books);b.writeVarInt(v.slots);
            b.writeByte(v.spirit);b.writeByte(v.spiritMax);b.writeByte(v.blessings);b.writeByte(v.choices);b.writeByte(v.traits);
        },b->new Hud(b.readVarInt(),b.readVarInt(),b.readVarInt(),b.readUnsignedByte(),b.readUnsignedByte(),
                      b.readVarInt(),b.readVarInt(),b.readUnsignedByte(),b.readUnsignedByte(),b.readVarLong(),b.readVarInt(),
                      b.readUnsignedByte(),b.readUnsignedByte(),b.readUnsignedByte(),b.readUnsignedByte(),b.readUnsignedByte()));
        public Id<Hud> getId(){return ID;}
    }
    public record Ranks(byte[] values) implements CustomPayload {
        public static final Id<Ranks> ID=new Id<>(Wuxia.id("ranks"));
        static final PacketCodec<RegistryByteBuf,Ranks> CODEC=PacketCodec.of((v,b)->b.writeByteArray(v.values),b->new Ranks(b.readByteArray(Manual.COUNT)));
        public Id<Ranks> getId(){return ID;}
    }
    public record Bounds(net.minecraft.util.math.Box box,float yaw,float arc,int style) implements CustomPayload {
        public static final Id<Bounds> ID=new Id<>(Wuxia.id("bounds"));
        static final PacketCodec<RegistryByteBuf,Bounds> CODEC=PacketCodec.of((v,b)->{
            var q=v.box;
            b.writeDouble(q.minX);b.writeDouble(q.minY);b.writeDouble(q.minZ);
            b.writeDouble(q.maxX);b.writeDouble(q.maxY);b.writeDouble(q.maxZ);
            b.writeFloat(v.yaw);b.writeFloat(v.arc);b.writeInt(v.style);
        },b->new Bounds(new net.minecraft.util.math.Box(b.readDouble(),b.readDouble(),b.readDouble(),
            b.readDouble(),b.readDouble(),b.readDouble()),b.readFloat(),b.readFloat(),b.readInt()));
        public Id<Bounds> getId(){return ID;}
    }
    public record Stall(int region,boolean forge) implements CustomPayload {
        public static final Id<Stall> ID=new Id<>(Wuxia.id("stall"));
        static final PacketCodec<RegistryByteBuf,Stall> CODEC=PacketCodec.of((v,b)->{
            b.writeByte(v.region);b.writeBoolean(v.forge);
        },b->new Stall(b.readUnsignedByte(),b.readBoolean()));
        public Id<Stall> getId(){return ID;}
    }
    public record Marker(String key,long pos,boolean remove) implements CustomPayload {
        public static final Id<Marker> ID=new Id<>(Wuxia.id("marker"));
        public static final PacketCodec<RegistryByteBuf,Marker> CODEC=PacketCodec.of((v,b)->{
            b.writeString(v.key,48);b.writeLong(v.pos);b.writeBoolean(v.remove);
        },b->new Marker(b.readString(48),b.readLong(),b.readBoolean()));
        public Id<Marker> getId(){return ID;}
    }
    static void register(){
        PayloadTypeRegistry.playC2S().register(Input.ID,Input.CODEC);
        PayloadTypeRegistry.playS2C().register(Hud.ID,Hud.CODEC);
        PayloadTypeRegistry.playS2C().register(Marker.ID,Marker.CODEC);
        PayloadTypeRegistry.playS2C().register(Stall.ID,Stall.CODEC);
        PayloadTypeRegistry.playS2C().register(Motion.ID,Motion.CODEC);
        PayloadTypeRegistry.playS2C().register(Ranks.ID,Ranks.CODEC);
        PayloadTypeRegistry.playS2C().register(Bounds.ID,Bounds.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(Input.ID,(v,ctx)->Wuxia.input(ctx.player(),v.action));
    }
    static void send(ServerPlayerEntity p, CustomPayload payload){
        if(ServerPlayNetworking.canSend(p,payload.getId()))ServerPlayNetworking.send(p,payload);
    }
}
```

## src/main/java/kr/wuxia/Wuxia.java

```java
package kr.wuxia;

import kr.wuxia.effect.MurimEffectManager;
import static kr.wuxia.effect.MurimEffectType.*;

import java.util.*;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.*;
import net.fabricmc.fabric.api.entity.event.v1.*;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.*;
import net.minecraft.text.Text;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.util.math.*;
import net.minecraft.world.World;

public final class Wuxia implements ModInitializer {
    public static Identifier id(String name){return Identifier.of("wuxia_rpg",name);}
    public static final String[] SECTS={"무소속","화산파","마교","소림사","당가","북해빙궁","풍운도문","개방","오독교","무당파"};
    public static int lineage(int sect){return sect==9?5:sect==0?0:1+(sect-1)%4;}
    static final String[] START={"","wooden_sword","broad_saber","iron_knuckle","flying_dart","thunder_talisman"};
    static final String[] MANUAL={"","plum_sword_art_manual","black_moon_slash_manual","vajra_fist_manual","heaven_mountain_dart_manual","tao_manual"};
    static final Map<UUID,Session> ONLINE=new HashMap<>();
    static long clock(ServerPlayerEntity p){return p.getServer().getOverworld().getTime();}
    static Session get(ServerPlayerEntity p){
        UUID id=p.getUuid();
        var state=ONLINE.get(id);
        if(state==null){state=new Session(Profile.of(p));ONLINE.put(id,state);}
        return state;
    }
    static final class Session {
        final Profile data;
        final SoundHelper sound=new SoundHelper();
        final Bolt[] bolts=new Bolt[Bolt.MAX_ACTIVE_PER_OWNER];
        long nextInput, nextMarker, nextGuide, nextTravel, lastCombo, nextNpc,nextGuard;
        int trader=-1;
        boolean debug;
        float before;
        TalismanType.Cast seal;
        int combo, dash, extra, lastQi=-1,lastXp=-1,lastSect=-1,lastSchool=-1,lastFlags=-1,lastCost=-1,lastMax=-1,lastSpirit=-1,lastSlots=-1,lastChoices=-1,lastTraits=-1,lastBlessings=-1;
        long lastBooks=-1;
        long lastMove=-1,lastAttack=-1;
        boolean meditating, dirty=true;
        boolean critical;
        float melee;
        int lastRank=-1,checkedXp=-1;
        double trailX,trailY,trailZ,medX,medZ;
        Session(Profile data){this.data=data;}
        void sync(ServerPlayerEntity p,long now,boolean force){
            Profile d=data;
            int cost=Gear.cost(p),flags=(d.skills<<1)|(meditating?1:0),max=d.cap();
            if(!force && d.qi==lastQi && max==lastMax && d.xp==lastXp && d.sect==lastSect && d.school==lastSchool
                && d.spirit==lastSpirit&&d.blessings==lastBlessings&&d.traits==lastTraits&&d.choices==lastChoices
                && d.books==lastBooks && d.slots==lastSlots && flags==lastFlags && cost==lastCost && lastMove==d.moveEnd && lastAttack==d.attackEnd)return;
            lastQi=d.qi;lastXp=d.xp;lastMax=max;lastSchool=d.school;lastSect=d.sect;lastCost=cost;
            lastSpirit=d.spirit;lastBlessings=d.blessings;lastChoices=d.choices;lastTraits=d.traits;
            lastBooks=d.books;lastSlots=d.slots;lastFlags=flags;lastMove=d.moveEnd;lastAttack=d.attackEnd;
            Wire.send(p,new Wire.Hud(d.qi,max,d.xp,d.school,d.sect,(int)Math.max(0,d.attackEnd-now),
                      (int)Math.max(0,d.moveEnd-now),cost,flags,d.books,d.slots,d.spirit,d.spiritCap(),d.blessings,d.choices,d.traits));
        }
        void step(ServerPlayerEntity p,long now){
            for(int i=0;i<bolts.length;i++)if(bolts[i]!=null&&!bolts[i].tick(p,this))bolts[i]=null;
            if(seal!=null&&!seal.tick(p))seal=null;
            if(p.isOnGround())extra=0;
            if(dash>0)Combat.trail(p,this);
            if(checkedXp!=data.xp){
                checkedXp=data.xp;int rank=data.rank();
                if(lastRank!=rank){
                    if(lastRank>=0&&rank>lastRank){
                        MurimEffectManager.spawn(ELIXIR_BREAKTHROUGH,p.getWorld(),p.getPos(),0,0,1.7);
                        sound.play(p,p.getPos(),ModSounds.JADE,1.15f);
                        p.sendMessage(Text.literal("§6✦ 경지 돌파 · 수련점 +"+(rank-lastRank)+"  §f수련창에서 강화하세요."));
                    }
                    lastRank=rank;Gear.restore(p,data);dirty=true;
                }
            }
            if(meditating && (p.hurtTime>0 || p.isSprinting() || Math.abs(p.getX()-medX)+Math.abs(p.getZ()-medZ)>.15))meditating=false;
            int phase=p.age+p.getId();
            if(phase%20==0 && data.school!=0){
                data.spirit(data.spirit+1+(data.has(6)?1:0)+(data.passive()==33?2:0)+(meditating?4:0));
                data.energy(data.qi+1+(data.has(5)?1:0)+((data.blessings&4)!=0?1:0)+(data.passive()==8?1:0)+Profile.tier(data.skills,1)+(meditating?6:0)+(data.sect==2?1:0));
                if((data.books&32)!=0&&p.isTouchingWater()&&p.isSprinting()&&!p.isSubmergedInWater()){
                    p.addStatusEffect(new net.minecraft.entity.effect.StatusEffectInstance(net.minecraft.entity.effect.StatusEffects.DOLPHINS_GRACE,30,0,false,false));
                }
                if(meditating)MurimEffectManager.spawn(SKILL_MEDITATE,p.getWorld(),p.getPos(),0,0,1.8);
                if(data.sect>0 && Gear.equipped(p,EquipmentSlot.CHEST,"sect_robe") && p.isSprinting())
                    MurimEffectManager.spawn(switch(data.sect){
                        case 1->SKILL_BLOSSOMS;case 2->SKILL_SCYTHE;case 3->SKILL_CHIME;
                        case 4,8->TRAIL_VENOM;case 5->TRAIL_FROST;case 9->TALISMAN_FLIGHT;
                        default->TRAIL_DASH;},p.getWorld(),p.getPos(),p.getYaw(),0,.75);
            }
            if(phase%10==0||dirty){sync(p,now,false);dirty=false;}
        }
    }
    static void attach(ServerPlayerEntity p,boolean join){
        ONLINE.remove(p.getUuid());
        var s=get(p);s.sync(p,clock(p),true);
        Wire.send(p,new Wire.Ranks(s.data.grades.clone()));
        Wire.send(p,new Wire.Marker("",0,true));
        s.data.spots.forEach((k,v)->{if(v.dim().equals(dim(p))&&!k.equals("back"))Wire.send(p,new Wire.Marker(k,v.pos(),false));});
        if(join&&!s.data.issued){
            p.getInventory().offerOrDrop(new ItemStack(Gear.item("constitution_ticket"),5));
            s.data.issued=true;s.data.markDirty();
        }
        if(join && s.data.school==0 && !p.getInventory().contains(new ItemStack(Gear.item("selection_book"))))give(p,"selection_book");
    }
    static String dim(ServerPlayerEntity p){return p.getWorld().getRegistryKey().getValue().toString();}
    static void mark(ServerPlayerEntity p,String key,BlockPos pos){
        if(get(p).data.remember(key,new Profile.Spot(dim(p),pos.asLong())))Wire.send(p,new Wire.Marker(key,pos.asLong(),false));
    }
    static void give(ServerPlayerEntity p,String key){p.getInventory().offerOrDrop(new ItemStack(Gear.item(key)));}
    static void msg(ServerPlayerEntity p,String text){p.sendMessage(Text.literal(text),true);}
    static void input(ServerPlayerEntity p,int action){
        if(!p.isAlive()||p.isSpectator()||p.isRemoved())return;
        var s=get(p);long now=clock(p);
        if(now<s.nextInput)return;
        s.nextInput=now+3;
        if((action>=1&&action<=4)||action==19){
            if(action==19)action=5;
            if(!s.data.choose(action)){msg(p,"§c이미 계열을 선택했습니다.");return;}
            give(p,START[action]);give(p,MANUAL[action]);give(p,"sect_compass");
            p.sendMessage(Text.literal("§6무소속으로 강호에 첫발을 내디뎠습니다. 비급을 읽고 문파 나침반을 사용하세요."));
            Hint.request(p,action==5?9:action);
        } else if(action==5) Combat.dash(p,s);
        else if(action==6 && s.data.school!=0){
            s.meditating=!s.meditating;s.medX=p.getX();s.medZ=p.getZ();
            msg(p,s.meditating?"§b운기조식 · 움직이거나 피격되면 해제됩니다.":"§7운기조식 종료");
        } else if(action==7||action==8)Gear.quick(p,action);
        else if(action==9)Combat.jump(p,s);
        else if(action==10)Gear.cycle(p);
        else if(action>=11&&action<=13){
            if(!s.data.train(action-11)){msg(p,"§e강화 조건을 확인하세요.");return;}
            MurimEffectManager.spawn(SKILL_CENTRAL,p.getWorld(),p.getPos(),0,0,2.6);
            s.sound.play(p,p.getPos(),ModSounds.JADE,1.3f);
        }else if(action==14)Gear.quick(p,14);
        else if(action==15)Combat.cast(p,Combat.PALM);
        else if(action==16||action==17)Arts.cast(p,s,action-16);
        else if(action==18&&!p.isUsingItem()&&!p.isSleeping()&&p.getMainHandStack().getItem() instanceof Gear g&&g.spec!=null)Combat.cast(p,g.spec);
        else if(action>=20&&action<=28&&p.isCreative())enter(p,action-19,p.getBlockPos());
        else if(action>=32&&action<140){
            if(!s.data.equip((action-32)/36,(action-32)%36))return;
            s.sound.play(p,p.getPos(),ModSounds.JADE,1.15f);
        }else if(action>=140&&action<204){
            int pair=action-140;
            if(!s.data.pick((1<<(pair/8))|(1<<(pair%8))))return;
            Gear.restore(p,s.data);
            MurimEffectManager.spawn(SKILL_MANUAL,p.getWorld(),p.getPos(),0,0,2);
        }else if(action==204)Gear.drawTraits(p);
        else if(action>=220&&action<227)Market.purchase(p,action-220);
        else if(action>=210&&action<210+Market.TOWNS.length)Hint.tradingRoute(p,action-210);
        else if(action>=206&&action<=208)Hint.request(p,16+action-206);
        else return;
        s.dirty=true;
    }
    static boolean enter(ServerPlayerEntity p,int school,BlockPos pos){
        var s=get(p);
        if(school>0&&school<=9&&s.data.sect==0&&lineage(school)==s.data.school&&!s.data.hasSpace(Hint.POINTS[school])){
            msg(p,"§e지도 공간이 부족합니다. /delhome 으로 거점을 삭제하세요.");return false;
        }
        if(school<=0||school>9||!s.data.join(school)){
            msg(p,s.data.sect!=0?"§e이미 문파에 입문했습니다.":"§c선택한 무공 계열과 일치해야 합니다.");return false;
        }
        ItemStack robe=new ItemStack(Gear.item("sect_robe"));
        robe.set(net.minecraft.component.DataComponentTypes.CUSTOM_MODEL_DATA,new net.minecraft.component.type.CustomModelDataComponent(school==9?0:lineage(school)));
        robe.set(net.minecraft.component.DataComponentTypes.CUSTOM_NAME,Text.literal(SECTS[school]+" 제식 도포"));
        p.getInventory().offerOrDrop(robe);
        if(!p.isCreative()||!pos.equals(p.getBlockPos()))mark(p,Hint.POINTS[school],pos);
        if(school==9)give(p,"ward_talisman");
        give(p,Arts.get(14+2*school).item());give(p,Arts.get(15+2*school).item());
        s.dirty=true;
        msg(p,"§6✦ "+SECTS[school]+" 입문을 축하합니다!");
        MurimEffectManager.spawn(SKILL_MANUAL,p.getWorld(),p.getPos(),0,0,1.6);
        s.sound.play(p,p.getPos(),ModSounds.JADE,1f);return true;
    }
    @Override public void onInitialize(){
        ModSounds.init(); Manual.register(); MurimEffectManager.register(); Gear.register(); TalismanType.register(); WildLoot.register(); Relics.register(); Gear.registerGroup(); Actors.register(); SectStructure.register(); Wire.register();
        CommandRegistrationCallback.EVENT.register((dispatcher,access,env)->{Social.register(dispatcher);Practice.register(dispatcher);});
        ServerPlayConnectionEvents.JOIN.register((handler,sender,server)->attach(handler.player,true));
        ServerPlayConnectionEvents.DISCONNECT.register((handler,server)->{
            var id=handler.player.getUuid();ONLINE.remove(id);Social.leave(id);Hint.cancel(id);
        });
        ServerEntityWorldChangeEvents.AFTER_PLAYER_CHANGE_WORLD.register((p,from,to)->{
            Hint.cancel(p.getUuid());Social.cancel(p.getUuid());attach(p,false);
        });
        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer,newPlayer,alive)->attach(newPlayer,false));
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity,src,amount)->{
            if(entity instanceof ServerPlayerEntity p){
                if(src.getAttacker() instanceof ServerPlayerEntity a && Social.allies(a,p))return false;
                get(p).meditating=false;
                if(Combat.guard(p,src,amount))return false;
            }
            return true;
        });
        ServerLivingEntityEvents.AFTER_DEATH.register((entity,src)->{
            if(entity instanceof Actors.Enemy mob && src.getAttacker() instanceof ServerPlayerEntity p)
                Social.reward(p,mob.boss());
        });
        ServerTickEvents.END_SERVER_TICK.register(server->{
            long now=server.getOverworld().getTime();
            var list=server.getPlayerManager().getPlayerList();
            for(int i=0;i<list.size();i++){
                var p=list.get(i);
                if(p.isAlive()&&!p.isSpectator())get(p).step(p,now);
                else{
                    var s=get(p);s.seal=null;
                    java.util.Arrays.fill(s.bolts,null);
                }
            }
            if(now%3==0)Hint.pump(server);
            if(now%20==0)Social.expire(now);
        });
        ServerLifecycleEvents.SERVER_STOPPED.register(server->{ONLINE.clear();Social.reset();Hint.reset();});
    }
}
```

## src/main/java/kr/wuxia/mixin/MeleeMixin.java

```java
package kr.wuxia.mixin;
import kr.wuxia.Gear;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;

@Mixin(PlayerEntity.class)
abstract class MeleeMixin {
    @Inject(method="attack",at=@At("HEAD"))
    private void start(net.minecraft.entity.Entity target,org.spongepowered.asm.mixin.injection.callback.CallbackInfo ci){
        Gear.beginMelee(this,target);
    }
    @ModifyArg(method="attack",at=@At(value="INVOKE",target="Lnet/minecraft/entity/Entity;damage(Lnet/minecraft/entity/damage/DamageSource;F)Z"),index=1)
    private float wuxiaDamage(float damage){
        return Gear.melee(this,damage);
    }
}
```

## src/client/java/kr/wuxia/client/WuxiaClient.java

```java
package kr.wuxia.client;

import kr.wuxia.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.*;
import net.fabricmc.fabric.api.client.rendering.v1.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.*;
import net.minecraft.entity.*;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import org.lwjgl.glfw.GLFW;

public final class WuxiaClient implements ClientModInitializer {
    static KeyBinding dash,map,rest,heal,qi,cycle,settings,training,quick,palm,first,second,weapon;
    static Wire.Hud snapshot;
    static byte[] grades=new byte[Manual.COUNT];
    static int cooldown,move,elapsed;
    static boolean jumped;
    static String label="";
    static final Atlas atlas=new Atlas();
    static KeyBinding key(String id,int code){return KeyBindingHelper.registerKeyBinding(new KeyBinding("key.wuxia_rpg."+id,code,"category.wuxia_rpg"));}
    static void send(int n){if(ClientPlayNetworking.canSend(Wire.Input.ID))ClientPlayNetworking.send(new Wire.Input(n));}
    static String time(int ticks){int t=(ticks+1)/2;return t==0?"준비":t/10+"."+t%10+"초";}
    static void refresh(){
        var v=snapshot;if(v==null)return;
        int dashCost=Profile.dashCost(v.skills(),v.slots(),v.traits(),grades[9]);
        label=weapon.getBoundKeyLocalizedText().getString()+" "+v.cost()+(Options.hideTimers?"":" "+time(cooldown))+
            "   "+dash.getBoundKeyLocalizedText().getString()+" "+dashCost+(Options.hideTimers?"":" "+time(move));
    }
    static void hud(DrawContext d,MinecraftClient c,int x){
        var v=snapshot;var p=c.player;var font=c.textRenderer;
        Ink.frame(d,x,8,156,91);
        d.drawTextWithShadow(font,TrainingScreen.RANK[Profile.rank(v.xp())]+"  ·  "+Wuxia.SECTS[v.sect()],x+10,15,Ink.GOLD);
        if((v.flags()&1)!=0)d.drawTextWithShadow(font,"운기",x+120,15,Ink.JADE);
        gauge(d,c,x,29,"체력",(int)Math.ceil(p.getHealth()),(int)Math.ceil(p.getMaxHealth()),0xffdb6356);
        gauge(d,c,x,41,"내공",v.qi(),v.max(),0xff53c2a6);
        gauge(d,c,x,53,"영력",v.spirit(),v.spiritMax(),0xffa191e6);
        d.drawTextWithShadow(font,font.trimToWidth(label,138),x+9,67,Ink.PAPER);
        for(int slot=0;slot<2;slot++){
            var art=Arts.get(Arts.at(v.slots(),slot));
            String key=(slot==0?first:second).getBoundKeyLocalizedText().getString();
            d.drawTextWithShadow(font,font.trimToWidth(key+" "+(art==null?"─":art.name()),67),x+9+slot*70,81,art==null?Ink.MUTED:Ink.GOLD);
        }
    }
    static void gauge(DrawContext d,MinecraftClient c,int x,int y,String name,int value,int max,int color){
        d.drawTextWithShadow(c.textRenderer,name,x+9,y,Ink.PAPER);
        Ink.bar(d,x+34,y+2,65,value,max,color);
        String amount=value+"/"+max;
        d.drawTextWithShadow(c.textRenderer,amount,x+146-c.textRenderer.getWidth(amount),y,Ink.PAPER);
    }
    @Override public void onInitializeClient(){
        HitboxView.register();
        ClientPlayNetworking.registerGlobalReceiver(Wire.Ranks.ID,(v,c)->{
            if(v.values().length==Manual.COUNT){grades=v.values();refresh();}
        });
        EntityRendererRegistry.register(kr.wuxia.effect.MurimEffectManager.ENTITY,kr.wuxia.effect.MurimEffectRenderer::new);
        Options.load();settings=key("settings",GLFW.GLFW_KEY_O);
        dash=key("dash",GLFW.GLFW_KEY_R);map=key("map",GLFW.GLFW_KEY_M);
        training=key("training",GLFW.GLFW_KEY_K);quick=key("quick",GLFW.GLFW_KEY_J);palm=key("palm",GLFW.GLFW_KEY_Z);
        first=key("first",GLFW.GLFW_KEY_X);second=key("second",GLFW.GLFW_KEY_C);weapon=key("weapon",GLFW.GLFW_KEY_Y);
        cycle=key("cycle",GLFW.GLFW_KEY_B);
        rest=key("rest",GLFW.GLFW_KEY_V);heal=key("heal",GLFW.GLFW_KEY_G);qi=key("qi",GLFW.GLFW_KEY_H);
        ClientPlayNetworking.registerGlobalReceiver(Wire.Hud.ID,(h,c)->{
            if(h.flags()==128){c.client().setScreen(new Choose());return;}
            boolean draw=h.choices()!=0&&(snapshot==null||snapshot.choices()==0);
            snapshot=h;cooldown=h.attack();move=h.move();refresh();
            if(draw&&c.client().currentScreen==null)c.client().setScreen(new TrainingScreen(3));
        });
        ClientPlayNetworking.registerGlobalReceiver(Wire.Stall.ID,(m,c)->{
            if(!Market.offers(m.region(),m.forge()).isEmpty())c.client().setScreen(new StallScreen(m));
        });
        ClientPlayNetworking.registerGlobalReceiver(Wire.Marker.ID,(m,c)->atlas.marker(m));
        ClientPlayNetworking.registerGlobalReceiver(Wire.Motion.ID,(m,c)->{
            var world=c.client().world;
            if(world!=null && world.getEntityById(m.actor()) instanceof net.minecraft.client.network.AbstractClientPlayerEntity p)
                ((MotionTrack.Owner)p).wuxia$track().start(m.kind(),p.age,m.prop());
        });
        ClientPlayConnectionEvents.DISCONNECT.register((h,c)->{atlas.clear();snapshot=null;grades=new byte[Manual.COUNT];HitboxView.clear();label="";jumped=false;});
        ClientTickEvents.END_CLIENT_TICK.register(c->{
            if(c.player==null||c.world==null)return;
            if(cooldown>0||move>0){cooldown=Math.max(0,cooldown-1);move=Math.max(0,move-1);
                if(!Options.hideTimers && ((elapsed&1)==0||cooldown+move==0))refresh();}
            for(var p:c.world.getPlayers()){
                if(c.player.squaredDistanceTo(p)<=48*48)((MotionTrack.Owner)p).wuxia$track().tick(p);
            }
            if(++elapsed%10==0)atlas.sample(c);
            boolean jump=c.options.jumpKey.isPressed();
            if(c.currentScreen==null){
                if(dash.wasPressed())send(5);
                if(rest.wasPressed())send(6);
                if(heal.wasPressed())send(7);
                if(qi.wasPressed())send(8);
                if(cycle.wasPressed())send(10);
                if(quick.wasPressed())send(14);
                if(palm.wasPressed())send(15);
                if(first.wasPressed())send(16);
                if(second.wasPressed())send(17);
                if(weapon.wasPressed())send(18);
                if(training.wasPressed()&&snapshot!=null)c.setScreen(snapshot.choices()!=0?new TrainingScreen(3):snapshot.school()==0?new Choose():new TrainingScreen());
                if(map.wasPressed())c.setScreen(new Atlas.Full());
                if(settings.wasPressed())c.setScreen(new Options());
                if(jump&&!jumped&&!c.player.isOnGround())send(9);
            }
            jumped=jump;
        });
        HudRenderCallback.EVENT.register((draw,delta)->{
            var c=MinecraftClient.getInstance();
            if(c.player==null||snapshot==null||c.options.hudHidden||c.currentScreen!=null)return;
            if(c.player.isSpectator())return;
            hud(draw,c,!Options.hideMap&&Options.left?draw.getScaledWindowWidth()-164:8);
            int r=Options.radius;
            if(!Options.hideMap)atlas.draw(draw,c,Options.left?r+10:draw.getScaledWindowWidth()-r-10,r+11,r,4);
        });
        Actors.FRIENDS.forEach((k,t)->EntityRendererRegistry.register(t,c->new Human<Actors.Friend>(c,k)));
        Actors.ENEMIES.forEach((k,t)->EntityRendererRegistry.register(t,c->new Human<Actors.Enemy>(c,k)));
        Clothes.register();
    }
    static class Human<T extends net.minecraft.entity.mob.MobEntity> extends MobEntityRenderer<T,BipedEntityModel<T>> {
        final Identifier skin;
        Human(net.minecraft.client.render.entity.EntityRendererFactory.Context c,String key){
            super(c,new BipedEntityModel<>(c.getPart(EntityModelLayers.ZOMBIE)),.45f);
            skin=Wuxia.id("textures/entity/"+key+".png");
        }
        @Override public Identifier getTexture(T entity){return skin;}
    }
    static final class Choose extends Screen {
        Choose(){super(Text.literal("첫 무공을 선택하세요"));}
        @Override protected void init(){
            String[] names={"검법  ·  화산파 / 북해빙궁","도법  ·  마교 / 풍운도문","권법  ·  소림사 / 개방","암기  ·  당가 / 오독교","부적술  ·  무당파"};
            for(int i=0;i<5;i++){
                int n=i+1;
                addDrawableChild(new Ink.Button(width/2-94,height/2-58+24*i,188,20,names[i],()->{send(n==5?19:n);close();}));
            }
        }
        @Override public void renderBackground(DrawContext d,int x,int y,float delta){
            d.fill(0,0,width,height,0xb0071016);
            Ink.frame(d,width/2-148,height/2-94,296,188);
        }
        @Override public void render(DrawContext d,int x,int y,float delta){
            super.render(d,x,y,delta);
            d.drawCenteredTextWithShadow(textRenderer,title,width/2,height/2-79,0xffffdc93);
            d.drawCenteredTextWithShadow(textRenderer,"선택은 한 번만 가능합니다. 입문 전까지는 무소속입니다.",width/2,height/2+70,0xffd0deda);
        }
        @Override public boolean shouldPause(){return false;}
    }
}
```

## src/client/java/kr/wuxia/client/HitboxView.java

```java
package kr.wuxia.client;

import java.util.ArrayDeque;
import kr.wuxia.Wire;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.util.math.Box;

final class HitboxView {
    private record Trace(Wire.Bounds shape,long expires){}
    private static final ArrayDeque<Trace> samples=new ArrayDeque<>();
    static boolean active(){return !samples.isEmpty();}
    static void clear(){samples.clear();}
    static void register(){
        ClientPlayNetworking.registerGlobalReceiver(Wire.Bounds.ID,(v,c)->{
            if(v.style()<0){clear();return;}
            if(samples.size()>=96)samples.removeFirst();
            samples.addLast(new Trace(v,System.nanoTime()+900_000_000L));
        });
        WorldRenderEvents.AFTER_ENTITIES.register(ctx->{
            long now=System.nanoTime();
            while(!samples.isEmpty()&&samples.peekFirst().expires<now)samples.removeFirst();
            if(samples.isEmpty()||ctx.consumers()==null||ctx.matrixStack()==null)return;
            var m=ctx.matrixStack();
            var camera=ctx.camera().getPos();
            var lines=ctx.consumers().getBuffer(RenderLayer.getLines());
            m.push();
            m.translate(-camera.x,-camera.y,-camera.z);
            for(var trace:samples){
                var v=trace.shape();
                var b=v.box();
                int style=v.style();
                WorldRenderer.drawBox(m,lines,b,style==1?1f:.12f,style==1?.32f:1f,style==0?1f:.25f,.85f);
                if(v.arc()<=0)continue;
                var center=b.getCenter();
                double r=b.getLengthX()*.5;
                for(int i=0;i<=44;i++){
                    double a=Math.toRadians(v.yaw()-v.arc()+2*v.arc()*i/44);
                    var pos=center.add(-Math.sin(a)*r,.08,Math.cos(a)*r);
                    WorldRenderer.drawBox(m,lines,new Box(pos,pos).expand(.032),1,.85f,.23f,1);
                }
            }
            m.pop();
        });
    }
}
```

## src/client/java/kr/wuxia/client/TrainingScreen.java

```java
package kr.wuxia.client;

import kr.wuxia.*;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import static kr.wuxia.client.WuxiaClient.*;
import static kr.wuxia.client.Ink.*;

class TrainingScreen extends Screen {
    static final String[] RANK={"입문","삼류","이류","일류","절정","화경"};
    static final String[] SCHOOL={"미선택","검법","도법","권법","암기","부적술"};
    static final String[] TABS={"수련 기록","무공 · 심법","문파 · 장비","체질 · 기연"};
    static final String[] NAMES={"파쇄","순환","신법"};
    static final String[] EFFECTS={"피해 +0.75","초당 내공 +1","축지 비용 −2"};
    static final String[] SITES={"영산","절벽 끝","수련 동굴"};
    static final String[] BOONS={"영력 상한 +20","낙엽보","초당 내공 +1"};
    static final String[] ARMOR={"머리","상의","하의","신발","보조"};
    final Button[] buttons=new Button[3];
    int x,y,progress,page,selection=14,pair;
    Wire.Hud seen;
    float health,maxHealth;
    TrainingScreen(){this(0);}
    TrainingScreen(int tab){super(Text.literal("강호록"));page=tab;}
    Button button(int dx,int dy,int w,int h,String title,Runnable click){
        return addDrawableChild(new Button(x+dx,y+dy,w,h,title,click));
    }
    void switchPage(int tab){page=tab;rebuild();}
    @Override protected void init(){
        x=(width-308)/2;y=(height-222)/2;seen=null;tick();
    }
    @Override public void tick(){
        if(snapshot==null||client.player==null){close();return;}
        if(snapshot.school()==0&&snapshot.choices()==0){client.setScreen(new Choose());return;}
        update(snapshot,client.player.getHealth(),client.player.getMaxHealth());
    }
    void update(Wire.Hud v,float hp,float max){
        health=hp;maxHealth=max;
        if(v==seen)return;
        int r=Profile.rank(v.xp()),base=Profile.threshold(r);
        progress=r==5?276:276*(v.xp()-base)/(Profile.threshold(r+1)-base);
        boolean changed=seen==null||seen.sect()!=v.sect()||seen.skills()!=v.skills()||
            seen.books()!=v.books()||seen.slots()!=v.slots()||seen.choices()!=v.choices()||
            seen.traits()!=v.traits()||seen.blessings()!=v.blessings()||Profile.rank(seen.xp())!=r;
        seen=v;
        if(changed)rebuild();
    }
    void rebuild(){
        clearChildren();
        for(int i=0;i<4;i++){
            int tab=i;
            var b=button(10+i*73,40,69,18,TABS[i],()->switchPage(tab));
            b.selected=page==i;b.active=seen.school()!=0||tab==3;
        }
        switch(page){
            case 0 -> {
                for(int i=0;i<3;i++){
                    int n=i;int level=Profile.tier(seen.skills(),i);
                    buttons[i]=button(235,112+26*i,56,20,level==2?"완성":"강화 +",()->send(11+n));
                    buttons[i].active=level<2&&Profile.points(seen.xp(),seen.skills())>0;
                }
            }
            case 1 -> arts();
            case 2 -> equipment();
            case 3 -> destiny();
        }
    }
    boolean learned(int id){return (seen.books()&(1L<<id))!=0;}
    boolean ready(int id){return Arts.unlocked(id,seen.school(),seen.sect(),seen.books());}
    void node(int id,int dx,int dy){
        var b=button(dx,dy,67,19,(ready(id)?"":"· ")+Arts.get(id).name(),()->{selection=id;rebuild();});
        b.selected=selection==id;
    }
    void arts(){
        int branch=seen.school()==5?0:seen.school()+9;
        int secret=seen.sect()==0?0:14+seen.sect()*2;
        if(branch!=0)node(branch,12,87);
        if(seen.school()==4)node(35,12,109);
        if(secret!=0){node(secret,91,87);node(secret+1,91,111);}
        node(14,12,139);node(15,91,139);node(8,12,164);node(9,91,164);
        for(int i=0;i<3;i++){
            int slot=i,id=Arts.at(seen.slots(),i);
            String key=i==2?"심법":(i==0?first:second).getBoundKeyLocalizedText().getString();
            var b=button(170,126+21*i,126,18,key+"  "+(id==0?"비어 있음":Arts.get(id).name()),
                ()->send(32+36*slot+(id==selection?0:selection)));
            b.selected=id==selection;
            b.active=ready(selection)&&Arts.passive(selection)==(i==2);
        }
    }
    void equipment(){
        if(client.player==null)return;
        for(int i=0;i<5;i++){
            int slot=i==4?45:5+i;
            button(227,69+i*20,68,18,ARMOR[i]+" 교체",()->{
                var p=client.player;
                if(p==null||p.currentScreenHandler!=p.playerScreenHandler||client.interactionManager==null)return;
                client.interactionManager.clickSlot(p.playerScreenHandler.syncId,slot,p.getInventory().selectedSlot,SlotActionType.SWAP,p);
            });
        }
        button(162,172,133,18,"주무기 순환",()->send(10));
        if(seen.sect()==0&&client.player.isCreative()){
            for(int i=0;i<(seen.school()==5?1:2);i++){
                int sect=seen.school()==5?9:seen.school()+4*i;
                button(12,141+i*22,122,19,Wuxia.SECTS[sect]+" 입문",()->send(19+sect));
            }
        }
    }
    void destiny(){
        int mask=seen.choices()!=0?seen.choices():seen.traits();
        if(mask==0)button(18,100,164,21,"뽑기권 5장 사용",()->send(204));
        for(int i=0,row=0;i<8;i++)if((mask&(1<<i))!=0){
            int bit=1<<i;
            var b=button(13,84+21*row++,171,18,Profile.TRAITS[i]+"  ·  "+Profile.BENEFITS[i],()->{
                if((pair&bit)!=0||Integer.bitCount(pair)<2)pair^=bit;
                rebuild();
            });
            b.selected=((pair|seen.traits())&bit)!=0;
            b.active=seen.choices()!=0;
        }
        if(seen.choices()!=0){
            button(13,192,171,18,"두 체질 확정 · 변경 불가",()->{
                int a=Integer.numberOfTrailingZeros(pair),b=31-Integer.numberOfLeadingZeros(pair);
                send(140+8*a+b);
            }).active=Integer.bitCount(pair)==2;
        }
        for(int i=0;i<3;i++){
            int index=i;
            var b=button(200,84+41*i,94,18,SITES[i]+((seen.blessings()&(1<<i))==0?" 탐색":"  ◆"),()->send(206+index));
            b.selected=(seen.blessings()&(1<<i))!=0;
        }
    }
    void line(DrawContext d,String s,int dx,int dy,int color){
        d.drawTextWithShadow(textRenderer,s,x+dx,y+dy,color);
    }
    void right(DrawContext d,String s,int dy,int color){line(d,s,292-textRenderer.getWidth(s),dy,color);}
    @Override public void renderBackground(DrawContext d,int mx,int my,float delta){
        if(seen==null)return;
        d.fill(0,0,width,height,0xac071015);
        frame(d,x,y,308,222);mountain(d,x+6,y+5);
        d.fill(x+15,y+10,x+33,y+30,RED);
        line(d,"武",19,16,GOLD);line(d,"강 호 록",42,16,PAPER);
        right(d,Wuxia.SECTS[seen.sect()]+"  /  "+SCHOOL[seen.school()],16,GOLD);
        switch(page){
            case 0 -> trainingPage(d);
            case 1 -> artsPage(d);
            case 2 -> gearPage(d,mx,my);
            case 3 -> {
                line(d,seen.traits()!=0?"타고난 체질":seen.choices()!=0?"체질 선택    "+Integer.bitCount(pair)+" / 2":"운명 개척",15,68,GOLD);
                if((seen.choices()|seen.traits())==0)line(d,"다섯 후보 중 두 체질을 고릅니다.",15,132,PAPER);
                line(d,"기연 비석",201,68,GOLD);
                for(int i=0;i<3;i++)line(d,BOONS[i],202,106+41*i,(seen.blessings()&(1<<i))!=0?JADE:MUTED);
                d.fill(x+191,y+67,x+192,y+209,BRASS);
            }
        }
    }
    void trainingPage(DrawContext d){
        int r=Profile.rank(seen.xp());
        line(d,RANK[r]+"  ·  숙련 "+seen.xp(),16,68,GOLD);
        right(d,r==5?"최고 경지":RANK[r+1]+"까지 "+(Profile.threshold(r+1)-seen.xp()),68,JADE);
        bar(d,x+16,y+81,276,progress,276,0xff52b79f);
        line(d,"체력 "+(int)Math.ceil(health)+"/"+(int)maxHealth+"   내공 "+seen.qi()+"/"+seen.max()+"   영력 "+seen.spirit()+"/"+seen.spiritMax(),16,94,PAPER);
        for(int i=0;i<3;i++){
            int top=110+26*i;
            d.fill(x+12,y+top,x+296,y+top+24,0xff1a3035);
            int level=Profile.tier(seen.skills(),i);
            line(d,NAMES[i],20,top+8,GOLD);
            for(int j=0;j<2;j++)line(d,j<level?"◆":"◇",60+j*16,top+7,j<level?JADE:MUTED);
            line(d,EFFECTS[i],105,top+8,PAPER);
        }
        line(d,"수련점  "+Profile.points(seen.xp(),seen.skills()),16,198,JADE);
        right(d,"단계당 1점 · 되돌릴 수 없습니다.",198,MUTED);
    }
    void artsPage(DrawContext d){
        boolean base=learned(Arts.foundation(seen.school()));
        line(d,SCHOOL[seen.school()]+" 입문  "+(base?"◆":"◇"),15,67,base?JADE:MUTED);
        d.fill(x+43,y+78,x+44,y+87,BRASS);d.fill(x+43,y+80,x+124,y+81,BRASS);
        d.fill(x+123,y+80,x+124,y+111,BRASS);
        if(seen.school()==5)line(d,"부법",22,92,VIOLET);
        if(seen.sect()==0)line(d,"입문 후 공개",92,93,MUTED);
        if(seen.school()!=4)line(d,"공통 무공과 심법",14,119,GOLD);
        d.fill(x+164,y+65,x+165,y+189,BRASS);
        var a=Arts.get(selection);
        d.drawItem(Gear.item(a.item()).getDefaultStack(),x+171,y+65);
        line(d,a.name()+(learned(selection)?" "+Manual.NAMES[WuxiaClient.grades[selection]]:""),193,70,GOLD);
        int row=85;
        for(var part:textRenderer.wrapLines(Text.literal(a.effect()),126)){
            d.drawTextWithShadow(textRenderer,part,x+171,y+row,PAPER);row+=10;
        }
        String cost=Arts.passive(selection)?"심법 · 상시 적용":(a.school()==5?"영력 ":"내공 ")+a.cost()+" · "+a.cooldown()/20f+"초";
        line(d,ready(selection)?cost:learned(selection)?"입문 비급 필요":"비급 미습득",171,109,ready(selection)?JADE:MUTED);
        line(d,"비급 선택 후 슬롯 클릭 · 같은 비급은 해제",14,199,MUTED);
    }
    void gearPage(DrawContext d,int mx,int my){
        if(client.player==null)return;
        var p=client.player;
        InventoryScreen.drawEntity(d,x+139,y+64,x+199,y+168,40,.06f,mx,my,p);
        line(d,Wuxia.SECTS[seen.sect()],15,69,GOLD);
        line(d,"방어  "+p.getArmor(),15,87,PAPER);
        line(d,"공격  "+Math.round(p.getAttributeValue(net.minecraft.entity.attribute.EntityAttributes.GENERIC_ATTACK_DAMAGE)*10)/10f,15,102,PAPER);
        line(d,"주무기",15,121,JADE);
        d.drawItem(p.getMainHandStack(),x+62,y+116);
        if(seen.sect()==0&&!p.isCreative()){
            line(d,"나침반으로 사부 탐색",15,145,GOLD);
            if(seen.school()!=5)line(d,"잠행 시 다른 문파",15,159,MUTED);
        }else if(seen.sect()!=0){
            int id=14+2*seen.sect();
            line(d,Arts.get(id).name(),15,147,JADE);line(d,Arts.get(id+1).name(),15,162,VIOLET);
        }else line(d,"입문은 한 번만 가능",15,186,GOLD);
        for(int i=0;i<5;i++){
            var slot=p.playerScreenHandler.getSlot(i==4?45:5+i);
            d.fill(x+204,y+69+20*i,x+222,y+87+20*i,0xff344c50);
            d.drawItem(slot.getStack(),x+205,y+70+20*i);
        }
        line(d,"주 손에 장비를 들고 교체 · 빈손으로 해제",14,201,MUTED);
    }
    @Override public boolean keyPressed(int key,int scan,int modifiers){
        if(training.matchesKey(key,scan)){close();return true;}
        return super.keyPressed(key,scan,modifiers);
    }
    @Override public boolean shouldPause(){return false;}
}
```

## src/client/java/kr/wuxia/client/MotionTrack.java

```java
package kr.wuxia.client;

import kr.wuxia.Gear;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.item.*;
import static kr.wuxia.Wire.Motion.*;

public final class MotionTrack {
    public interface Owner { MotionTrack wuxia$track(); }
    public static final int GUARD=11;
    private int start,kind,chain,lastSwing=-100;
    private float previousSwing;
    private Item previousItem;
    void tick(AbstractClientPlayerEntity p){
        var held=p.getMainHandStack();
        float swing=p.getHandSwingProgress(1);
        if(p.preferredHand==net.minecraft.util.Hand.OFF_HAND||Gear.form(held)==0)swing=0;
        if(swing>0&&(previousSwing<=0||swing<previousSwing)){
            chain=previousItem==held.getItem()&&p.age-lastSwing<=40?(chain+1)%3:0;
            previousItem=held.getItem();lastSwing=p.age;
        }
        previousSwing=swing;
    }
    public float pitch,yaw,roll,twist,off,lean,step,reach,weight;
    private ItemStack prop=ItemStack.EMPTY;
    public void start(int action,int tick,int rawId){
        kind=action;start=tick;
        prop=rawId>0 && Item.byRawId(rawId) instanceof Gear g?g.getDefaultStack():ItemStack.EMPTY;
    }
    public ItemStack display(int tick,ItemStack held){
        return !prop.isEmpty() && tick>=start && tick-start<duration(kind)?prop:held;
    }
    public static int duration(int k){
        return switch(k){case SABER->16;case READ,DRINK->18;case LEAP,STAFF,PALM->13;case SWORD->11;
            case DASH,FIST,STAR->9;case DART,PARRY->7;
            case SPEAR,RAIN,PRESS->10;case 22,23,24,25,26,27,28,29,30,SIGIL->14;case GLAIVE,EMBER->16;case SNOW,ROAR->12;case SPRING,IRON->18;default->0;};
    }
    public int sample(AbstractClientPlayerEntity player,float delta,float swing){
        int weapon=Gear.form(player.getMainHandStack());
        boolean block=Gear.guarding(player);
        float age=(player.age-start)+delta;
        int len=duration(kind);
        if(age>=0 && age<len && ((kind>STAFF&&kind<SPEAR)||(kind>=SNOW&&kind<SIGIL)||kind==weapon||(kind==PRESS&&weapon==SIGIL)) && (!block||kind==PARRY)){
            pose(kind,age/len,true);
            if(kind==weapon)grip(player);
            return kind;
        }
        if(block){pose(GUARD,Math.min(1,(player.getItemUseTime()+delta)/3f),true);return GUARD;}
        if(weapon==0||swing<=0||player.isUsingItem())return 0;
        combo(weapon,chain,swing,Gear.tempo(player.getMainHandStack()));
        grip(player);
        return weapon;
    }
    private void grip(AbstractClientPlayerEntity player){
        float angle=Gear.grip(player.getMainHandStack())*weight;
        roll+=angle;yaw+=angle*.5f;pitch-=angle*.6f;
        twist-=angle*.32f;step+=angle*.26f;
    }
    private static float smooth(float n){
        n=MathHelper.clamp(n,0,1);return n*n*(3-2*n);
    }
    void combo(int form,int beat,float time,float tempo){
        float t=time+(.13f*(tempo-1.6f))*MathHelper.sin(time*3.141593f);
        pose(form,t,false);
        float hit=smooth((t-.25f)/.26f)*weight;
        if(beat==1){
            yaw=-yaw;roll=-roll;twist=-twist;
            switch(form){
                case SWORD,SABER,GLAIVE -> {pitch+=.48f*weight-1.03f*hit;roll+=.3f*weight;}
                case STAFF,SPEAR -> {yaw+=1.6f*hit-.5f*weight;reach*=.55f;roll+=.65f*hit;}
                case FIST -> {pitch-=.42f*hit;yaw+=1.18f*hit;lean+=.13f*weight;}
                case DART,STAR -> {pitch+=.68f*weight;reach+=.15f*hit;}
            }
        }else if(beat==2){
            switch(form){
                case SWORD,SPEAR -> {yaw=.18f*weight;roll=.1f*weight;reach=.96f*hit;pitch=-1.26f*weight;lean=.36f*hit;}
                case SABER,GLAIVE,STAFF -> {pitch=-2.46f*weight+1.7f*hit;roll=.25f*weight;twist*=.46f;lean=.43f*hit;off=1.52f*weight;}
                case FIST -> {pitch=.32f*weight-1.98f*hit;reach=.61f*hit;lean=.4f*weight-.52f*hit;}
                case DART,STAR -> {roll+=1.13f*weight-1.85f*hit;reach=.79f*hit;twist*=1.5f;}
            }
        }
        step+=(beat==1?-.27f:.34f)*hit;
    }
    public void pose(int k,float t,boolean skill){
        k=switch(k){case 22->SWORD;case 23,27->EMBER;case 24,29->ROAR;case 25->RAIN;
            case 26->SNOW;case 28->PALM;case 30->SIGIL;default->k;};
        float prep=switch(k){case SABER,GLAIVE,EMBER->.36f;case DART,STAR,RAIN->.16f;
            case SPRING,IRON->.42f;default->.24f;};
        float raise=smooth(t/prep),strike=smooth((t-prep)/.24f),release=smooth((t-prep-.24f)/(.76f-prep));
        float w=raise-release,drive=strike-release,wind=raise-strike;
        weight=w;pitch=yaw=roll=twist=off=lean=step=reach=0;
        switch(k){
            case SWORD -> {pitch=-1.3f*wind-.85f*drive;yaw=-.62f*wind+1.15f*drive;roll=.54f*wind-.72f*drive;
                twist=.38f*wind-.46f*drive;reach=.38f*drive;off=.42f*w;}
            case SABER -> {pitch=-1.23f*w;yaw=-1.12f*wind+1.43f*drive;roll=1.08f*wind-.94f*drive;
                twist=.65f*wind-.68f*drive;lean=.26f*drive;off=.83f*w;reach=.25f*drive;}
            case FIST -> {pitch=-.38f*wind-1.25f*drive;yaw=.42f*w;roll=-.24f*w;twist=.4f*wind-.4f*drive;
                off=1.28f*w;reach=.55f*drive-.08f*wind;lean=.23f*drive;}
            case PALM -> {pitch=-.85f*wind-1.52f*drive;yaw=.88f*wind-.12f*drive;roll=-.9f*wind+.24f*drive;
                twist=.51f*wind-.43f*drive;off=1.14f*w;lean=.28f*drive;reach=.64f*drive-.19f*wind;}
            case STAFF -> {pitch=-.68f*wind-1.1f*drive;yaw=.42f*w;roll=.8f*w;twist=.54f*wind-.52f*drive;
                off=1.05f*w;reach=.61f*drive-.14f*wind;lean=.32f*drive;}
            case DART -> {pitch=-2.08f*wind-1.13f*drive;yaw=-.48f*wind+.54f*drive;roll=.6f*wind-.38f*drive;
                off=.83f*w;twist=.36f*wind-.27f*drive;reach=.46f*drive;}
            case SPEAR -> {pitch=-.8f*wind-1.37f*drive;yaw=.23f*w;roll=.15f*w;
                twist=.76f*wind-.58f*drive;off=1.23f*w;reach=.93f*drive-.29f*wind;lean=.4f*drive;}
            case GLAIVE -> {pitch=-1.85f*wind-.76f*drive;yaw=-1.1f*wind+1.26f*drive;
                roll=1.16f*wind-.85f*drive;off=1.4f*w;twist=.71f*wind-.81f*drive;reach=.42f*drive;lean=.28f*drive;}
            case STAR -> {pitch=-.92f*w;yaw=1.23f*wind-.64f*drive;roll=-1.2f*wind+.87f*drive;
                off=.52f*w;twist=-.49f*wind+.58f*drive;reach=.6f*drive;}
            case PRESS -> {pitch=-.77f*wind-1.48f*drive;yaw=.58f*wind-.13f*drive;roll=-.38f*wind+.07f*drive;
                twist=.27f*wind-.3f*drive;off=1.12f*w;reach=.83f*drive-.12f*wind;lean=.24f*drive;step=.24f*drive;}
            case SIGIL -> {pitch=-1.98f*wind-1.35f*drive;yaw=.72f*wind+.12f*drive;roll=.86f*wind-.5f*drive;
                twist=.27f*wind-.22f*drive;off=1.44f*w;reach=.52f*drive;}
            case SNOW -> {pitch=-1.9f*wind-.83f*drive;yaw=-1.25f*wind+1.45f*drive;roll=.88f*wind-1.14f*drive;
                twist=.65f*wind-.81f*drive;off=.69f*w;reach=.42f*drive;step=.54f*drive;}
            case EMBER -> {pitch=-1.3f*w;yaw=1.38f*wind-1.51f*drive;roll=-1.25f*wind+1.43f*drive;
                twist=-.93f*wind+1.04f*drive;off=1.26f*w;lean=.31f*drive;step=-.58f*drive;}
            case ROAR -> {pitch=-.46f*wind-1.36f*drive;yaw=.69f*wind-.76f*drive;roll=-.77f*drive;
                off=1.3f*w;lean=-.14f*wind+.38f*drive;reach=.72f*drive;step=.46f*w;}
            case RAIN -> {pitch=-2.3f*wind-1.26f*drive;yaw=-.68f*wind+.26f*drive;roll=.81f*wind-.81f*drive;
                off=1.12f*wind;twist=.5f*wind-.48f*drive;reach=.65f*drive;lean=.24f*drive;}
            case SPRING -> {pitch=-.73f*wind-1.85f*drive;yaw=.62f*w;roll=-.46f*drive;off=-pitch;lean=-.08f*w;}
            case IRON -> {pitch=-1.62f*wind-.83f*drive;yaw=.92f*wind+.23f*drive;roll=-.74f*wind+.32f*drive;
                off=-pitch;step=.48f*drive;lean=.16f*drive;}
            case DASH -> {pitch=.92f*w;off=1.64f*w;step=.86f*w;lean=.5f*w;roll=.26f*w;reach=-.18f*w;}
            case LEAP -> {pitch=-.86f*w;off=.78f*w;roll=1.3f*w;step=-.92f*w;lean=.16f*w;}
            case READ,DRINK -> {pitch=(k==READ?-1.12f:-1.86f)*w;yaw=.57f*w;roll=-.34f*w;
                off=(k==READ?1.36f:.4f)*w;lean=(k==READ?.13f:-.14f)*w;reach=-.08f*w;}
            case GUARD,PARRY -> {float recoil=k==PARRY?wind:0;
                weight=k==GUARD?smooth(t):1;pitch=-1.12f*weight-.32f*recoil;yaw=.72f*weight;
                roll=-.96f*weight;twist=.26f*weight;off=1.42f*weight;reach=.08f*weight-.24f*recoil;}
        }
        if(!skill){pitch*=.73f;yaw*=.76f;roll*=.75f;reach*=.7f;twist*=.68f;}
    }
}
```

## src/main/java/kr/wuxia/effect/MurimEffectManager.java

```java
package kr.wuxia.effect;

import kr.wuxia.Wuxia;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public final class MurimEffectManager {
    private MurimEffectManager(){}
    public static final EntityType<MurimEffectEntity> ENTITY=EntityType.Builder
        .<MurimEffectEntity>create(MurimEffectEntity::new,SpawnGroup.MISC)
        .dimensions(.01f,.01f).disableSaving().disableSummon()
        .maxTrackingRange(6).trackingTickInterval(20).build();

    public static void register(){
        Registry.register(Registries.ENTITY_TYPE,Wuxia.id("murim_effect"),ENTITY);
    }
    public static boolean spawn(MurimEffectType type,World level,Vec3d pos,float yaw,float pitch,double scale){
        return spawn(type,level,pos,yaw,pitch,scale,ItemStack.EMPTY,-1,0);
    }
    public static boolean spawn(MurimEffectType type,World level,Vec3d pos,float yaw,float pitch,double scale,ItemStack item,int anchor,int life){
        if(!(level instanceof ServerWorld world)||type==null||pos==null||!Double.isFinite(pos.lengthSquared())
            ||!Float.isFinite(yaw)||!Float.isFinite(pitch)||!Double.isFinite(scale)||scale<=0)return false;
        var entity=new MurimEffectEntity(ENTITY,world);
        entity.configure(type,Math.clamp((float)scale,.025f,24f));
        if(type==MurimEffectType.TALISMAN_ATTACH&&!item.isEmpty())entity.pin(item,anchor,life);
        entity.refreshPositionAndAngles(pos.x,pos.y,pos.z,yaw,pitch);
        return world.spawnEntity(entity);
    }
}
```

## src/main/java/kr/wuxia/effect/MurimEffectEntity.java

```java
package kr.wuxia.effect;

import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.world.World;

public final class MurimEffectEntity extends Entity {
    private static final TrackedData<Integer> TYPE=DataTracker.registerData(MurimEffectEntity.class,TrackedDataHandlerRegistry.INTEGER);
    private static final TrackedData<Float> SCALE=DataTracker.registerData(MurimEffectEntity.class,TrackedDataHandlerRegistry.FLOAT);

    private static final TrackedData<ItemStack> SEAL=DataTracker.registerData(MurimEffectEntity.class,TrackedDataHandlerRegistry.ITEM_STACK);
    private static final TrackedData<Integer> ANCHOR=DataTracker.registerData(MurimEffectEntity.class,TrackedDataHandlerRegistry.INTEGER);
    private static final TrackedData<Integer> LIFE=DataTracker.registerData(MurimEffectEntity.class,TrackedDataHandlerRegistry.INTEGER);

    public MurimEffectEntity(EntityType<? extends MurimEffectEntity> type,World world){
        super(type,world);
        noClip=true;
        setSilent(true);
        setNoGravity(true);
    }

    @Override protected void initDataTracker(DataTracker.Builder b){
        b.add(TYPE,0);
        b.add(SCALE,1f);
        b.add(SEAL,ItemStack.EMPTY);
        b.add(ANCHOR,-1);
        b.add(LIFE,0);
    }
    void pin(ItemStack item,int anchor,int life){
        dataTracker.set(SEAL,item.copy());
        dataTracker.set(ANCHOR,anchor);
        dataTracker.set(LIFE,Math.clamp(life,1,80));
    }
    public ItemStack seal(){return dataTracker.get(SEAL);}
    private int life(){
        int limit=dataTracker.get(LIFE);
        return limit>0?limit:kind().form.life;
    }
    void configure(MurimEffectType kind,float scale){
        dataTracker.set(TYPE,kind.ordinal());
        dataTracker.set(SCALE,scale);
    }
    public MurimEffectType kind(){return MurimEffectType.byId(dataTracker.get(TYPE));}
    public float scale(){return dataTracker.get(SCALE);}
    public float progress(float delta){return Math.clamp((age+delta)/life(),0f,1f);}
    @Override public void tick(){
        if(age>=life()){discard();return;}
        int id=dataTracker.get(ANCHOR);
        if(id<0)return;
        var anchor=getWorld().getEntityById(id);
        if(anchor==null||!anchor.isAlive()||squaredDistanceTo(anchor)>100){discard();return;}
        setPosition(anchor.getBoundingBox().getCenter().add(Vec3d.fromPolar(0,getYaw()).multiply(anchor.getWidth()*.5+.06)));
    }
    @Override public boolean isAttackable(){return false;}
    @Override public boolean isPushable(){return false;}
    @Override public boolean isCollidable(){return false;}
    @Override public boolean canHit(){return false;}
    @Override public boolean shouldRender(double distance){return distance<96*96;}
    @Override protected void writeCustomDataToNbt(NbtCompound nbt){}
    @Override protected void readCustomDataFromNbt(NbtCompound nbt){}
}
```

## src/client/java/kr/wuxia/effect/MurimEffectRenderer.java

```java
package kr.wuxia.effect;

import com.google.gson.JsonParser;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import kr.wuxia.Wuxia;
import net.minecraft.client.render.*;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;

public final class MurimEffectRenderer extends EntityRenderer<MurimEffectEntity> {
    private static final Identifier ATLAS=texture("effect_atlas"),GLOW=texture("model_glow"),SHARD=texture("model_shard");
    private static final int LIGHT=LightmapTextureManager.MAX_LIGHT_COORDINATE;
    private static final String[] FACES={"north","south","west","east","up","down"};
    private static final int[][] CORNERS={{5,4,0,1},{6,7,3,2},{4,6,2,0},{7,5,1,3},{4,5,7,6},{2,3,1,0}};
    private final Point[] model;

    private record Point(float x,float y,float z,float u,float v){}
    private static Identifier texture(String name){return Wuxia.id("textures/entity/effect/"+name+".png");}

    public MurimEffectRenderer(EntityRendererFactory.Context ctx){
        super(ctx);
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
        double r=e.scale()*e.kind().size*1.5+2;
        return e.shouldRender(e.squaredDistanceTo(x,y,z))&&frustum.isVisible(new Box(e.getPos(),e.getPos()).expand(r));
    }
    private static void vertex(VertexConsumer b,Matrix4f m,float x,float y,float z,int color,float u,float v){
        b.vertex(m,x,y,z).color(color).texture(u,v).overlay(OverlayTexture.DEFAULT_UV).light(LIGHT).normal(0,1,0);
    }
    private static void tile(MatrixStack m,VertexConsumerProvider out,int cell,int color,float w,float h){
        var b=out.getBuffer(RenderLayer.getEntityTranslucentEmissive(ATLAS));
        var matrix=m.peek().getPositionMatrix();
        float u=(cell%4*64+.5f)/256,v=(cell/4*64+.5f)/128;
        float right=u+63f/256,bottom=v+63f/128;
        vertex(b,matrix,-w,h,0,color,u,v);
        vertex(b,matrix,-w,-h,0,color,u,bottom);
        vertex(b,matrix,w,-h,0,color,right,bottom);
        vertex(b,matrix,w,h,0,color,right,v);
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
        float spin=form.spin*t;
        m.push();
        m.scale(size,size,size);
        switch(form){
            case ARC,SWEEP->{
                aim(m,e);
                m.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-62));
                m.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(spin-45));
                tile(m,out,0,color,.61f,.55f);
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
                if(form==MurimEffectType.Form.SEAL){
                    m.translate(0,0,.015f);
                    m.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(-spin*2));
                    tile(m,out,6,color,.32f,.32f);
                    int marks=switch(type){
                        case TALISMAN_FIRE->3;
                        case TALISMAN_ICE->6;
                        case TALISMAN_THUNDER->5;
                        case TALISMAN_BIND->8;
                        case TALISMAN_DETONATE->4;
                        case TALISMAN_HEAL->7;
                        default->0;
                    };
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
                        if(type==MurimEffectType.TALISMAN_ICE||type==MurimEffectType.TALISMAN_THUNDER)
                            crystal(m,out,color,true,spin,.18f);
                        m.pop();
                    }
                }
                if(form==MurimEffectType.Form.RISE||form==MurimEffectType.Form.AURA){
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
                aim(m,e);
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
                switch(form){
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
```

## src/main/resources/assets/wuxia_rpg/models/item/dagger.json

```json
{
  "textures": {
    "0": "wuxia_rpg:item/dagger",
    "particle": "#0"
  },
  "texture_size": [
    16,
    16
  ],
  "gui_light": "front",
  "display": {
    "gui": {
      "rotation": [
        22.5,
        -22.5,
        -22.5
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1.05,
        1.05,
        1.05
      ]
    },
    "ground": {
      "rotation": [
        0,
        0,
        45
      ],
      "translation": [
        0,
        2,
        0
      ],
      "scale": [
        0.42,
        0.42,
        0.42
      ]
    },
    "fixed": {
      "rotation": [
        22.5,
        -22.5,
        -22.5
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1.05,
        1.05,
        1.05
      ]
    },
    "firstperson_righthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        0.8,
        0.8,
        0.8
      ]
    },
    "firstperson_lefthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        0.8,
        0.8,
        0.8
      ]
    },
    "thirdperson_righthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        0.84,
        0.84,
        0.84
      ]
    },
    "thirdperson_lefthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        0.84,
        0.84,
        0.84
      ]
    }
  },
  "elements": [
    {
      "name": "흑철 손잡이",
      "from": [
        7.275,
        0.9,
        7.275
      ],
      "to": [
        8.725,
        5.5,
        8.725
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "환두",
      "from": [
        7.05,
        0.5,
        7.05
      ],
      "to": [
        8.95,
        1.5,
        8.95
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "금빛 가드",
      "from": [
        5.2,
        5.3,
        7.075
      ],
      "to": [
        10.8,
        6.1,
        8.925
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "날 중심",
      "from": [
        7.0,
        6.05,
        7.5
      ],
      "to": [
        9.0,
        13.15,
        8.5
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "예리한 날",
      "from": [
        6.8,
        6.05,
        7.7
      ],
      "to": [
        7.3,
        12.95,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "칼등",
      "from": [
        8.785,
        6.05,
        7.64
      ],
      "to": [
        9.135,
        12.95,
        8.36
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "날끝",
      "from": [
        7.225,
        12.325,
        7.52
      ],
      "to": [
        8.775,
        13.875,
        8.48
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          8,
          13.1,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "비취",
      "from": [
        7.5,
        5.23,
        8.83
      ],
      "to": [
        8.5,
        6.23,
        9.15
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          8,
          5.73,
          8.99
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "혈조",
      "from": [
        7.96,
        6.65,
        8.455
      ],
      "to": [
        8.2,
        11.75,
        8.605
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "감개0",
      "from": [
        7.22,
        4.48,
        7.2
      ],
      "to": [
        8.78,
        4.82,
        8.8
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          8,
          4.65,
          8
        ],
        "axis": "z",
        "angle": -22.5
      }
    },
    {
      "name": "감개1",
      "from": [
        7.22,
        3.52,
        7.2
      ],
      "to": [
        8.78,
        3.86,
        8.8
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          8,
          3.69,
          8
        ],
        "axis": "z",
        "angle": -22.5
      }
    },
    {
      "name": "감개2",
      "from": [
        7.22,
        2.56,
        7.2
      ],
      "to": [
        8.78,
        2.9,
        8.8
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          8,
          2.73,
          8
        ],
        "axis": "z",
        "angle": -22.5
      }
    },
    {
      "name": "감개3",
      "from": [
        7.22,
        1.6,
        7.2
      ],
      "to": [
        8.78,
        1.94,
        8.8
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          8,
          1.77,
          8
        ],
        "axis": "z",
        "angle": -22.5
      }
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/recipe/dagger.json

```json
{
  "type": "minecraft:crafting_shaped",
  "category": "equipment",
  "key": {
    "I": {
      "item": "minecraft:iron_ingot"
    },
    "N": {
      "item": "minecraft:iron_nugget"
    },
    "S": {
      "item": "minecraft:stick"
    }
  },
  "pattern": [
    " I",
    "NS"
  ],
  "result": {
    "id": "wuxia_rpg:dagger",
    "count": 1
  }
}
```

## src/main/resources/data/wuxia_rpg/advancement/recipes/dagger.json

```json
{
  "parent": "minecraft:recipes/root",
  "rewards": {
    "recipes": [
      "wuxia_rpg:dagger"
    ]
  },
  "criteria": {
    "material": {
      "trigger": "minecraft:inventory_changed",
      "conditions": {
        "items": [
          {
            "items": "minecraft:stick"
          }
        ]
      }
    }
  }
}
```

## src/main/resources/assets/wuxia_rpg/models/item/shuriken.json

```json
{
  "textures": {
    "0": "wuxia_rpg:item/shuriken",
    "particle": "#0"
  },
  "texture_size": [
    16,
    16
  ],
  "gui_light": "front",
  "display": {
    "gui": {
      "rotation": [
        22.5,
        -22.5,
        -22.5
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1.05,
        1.05,
        1.05
      ]
    },
    "ground": {
      "rotation": [
        0,
        0,
        45
      ],
      "translation": [
        0,
        2,
        0
      ],
      "scale": [
        0.42,
        0.42,
        0.42
      ]
    },
    "fixed": {
      "rotation": [
        22.5,
        -22.5,
        -22.5
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1.05,
        1.05,
        1.05
      ]
    },
    "firstperson_righthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        0.8,
        0.8,
        0.8
      ]
    },
    "firstperson_lefthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        0.8,
        0.8,
        0.8
      ]
    },
    "thirdperson_righthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        0.84,
        0.84,
        0.84
      ]
    },
    "thirdperson_lefthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        0.84,
        0.84,
        0.84
      ]
    }
  },
  "elements": [
    {
      "name": "칼날0",
      "from": [
        7.0,
        9.3,
        7.7
      ],
      "to": [
        9.0,
        14.3,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "날끝0",
      "from": [
        7.275,
        13.435,
        7.7
      ],
      "to": [
        8.725,
        14.885,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          8,
          14.16,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "갈고리0",
      "from": [
        8.8,
        9.1,
        7.7
      ],
      "to": [
        10.0,
        12.9,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          9.4,
          11,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "금테0",
      "from": [
        6.2,
        9.05,
        8.2
      ],
      "to": [
        9.8,
        9.95,
        8.44
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "각인0",
      "from": [
        7.79,
        10.8,
        8.25
      ],
      "to": [
        8.21,
        13.0,
        8.49
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "칼날1",
      "from": [
        1.7,
        7.0,
        7.7
      ],
      "to": [
        6.7,
        9.0,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "날끝1",
      "from": [
        1.115,
        7.275,
        7.7
      ],
      "to": [
        2.565,
        8.725,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          1.84,
          8,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "갈고리1",
      "from": [
        3.1,
        8.8,
        7.7
      ],
      "to": [
        6.9,
        10.0,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          5,
          9.4,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "금테1",
      "from": [
        6.05,
        6.2,
        8.2
      ],
      "to": [
        6.95,
        9.8,
        8.44
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "각인1",
      "from": [
        3.0,
        7.79,
        8.25
      ],
      "to": [
        5.2,
        8.21,
        8.49
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "칼날2",
      "from": [
        7.0,
        1.7,
        7.7
      ],
      "to": [
        9.0,
        6.7,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "날끝2",
      "from": [
        7.275,
        1.115,
        7.7
      ],
      "to": [
        8.725,
        2.565,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          8,
          1.84,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "갈고리2",
      "from": [
        6.0,
        3.1,
        7.7
      ],
      "to": [
        7.2,
        6.9,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          6.6,
          5,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "금테2",
      "from": [
        6.2,
        6.05,
        8.2
      ],
      "to": [
        9.8,
        6.95,
        8.44
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "각인2",
      "from": [
        7.79,
        3.0,
        8.25
      ],
      "to": [
        8.21,
        5.2,
        8.49
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "칼날3",
      "from": [
        9.3,
        7.0,
        7.7
      ],
      "to": [
        14.3,
        9.0,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "날끝3",
      "from": [
        13.435,
        7.275,
        7.7
      ],
      "to": [
        14.885,
        8.725,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          14.16,
          8,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "갈고리3",
      "from": [
        9.1,
        6.0,
        7.7
      ],
      "to": [
        12.9,
        7.2,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          11,
          6.6,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "금테3",
      "from": [
        9.05,
        6.2,
        8.2
      ],
      "to": [
        9.95,
        9.8,
        8.44
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "각인3",
      "from": [
        10.8,
        7.79,
        8.25
      ],
      "to": [
        13.0,
        8.21,
        8.49
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      }
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/recipe/shuriken.json

```json
{
  "type": "minecraft:crafting_shaped",
  "category": "equipment",
  "key": {
    "I": {
      "item": "minecraft:iron_ingot"
    },
    "N": {
      "item": "minecraft:iron_nugget"
    }
  },
  "pattern": [
    " N ",
    "NIN",
    " N "
  ],
  "result": {
    "id": "wuxia_rpg:shuriken",
    "count": 1
  }
}
```

## src/main/resources/data/wuxia_rpg/advancement/recipes/shuriken.json

```json
{
  "parent": "minecraft:recipes/root",
  "rewards": {
    "recipes": [
      "wuxia_rpg:shuriken"
    ]
  },
  "criteria": {
    "material": {
      "trigger": "minecraft:inventory_changed",
      "conditions": {
        "items": [
          {
            "items": "minecraft:iron_nugget"
          }
        ]
      }
    }
  }
}
```

## src/main/resources/assets/wuxia_rpg/models/item/fire_talisman.json

```json
{
  "textures": {
    "0": "wuxia_rpg:item/fire_talisman",
    "particle": "#0"
  },
  "texture_size": [
    16,
    16
  ],
  "gui_light": "front",
  "display": {
    "firstperson_righthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "firstperson_lefthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_righthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_lefthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "gui": {
      "rotation": [
        0,
        -22.5,
        -22.5
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        0.87,
        0.87,
        0.87
      ]
    },
    "ground": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        2,
        0
      ],
      "scale": [
        0.4,
        0.4,
        0.4
      ]
    },
    "fixed": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1,
        1,
        1
      ]
    }
  },
  "elements": [
    {
      "name": "한지",
      "from": [
        4.1,
        1.0,
        7.775
      ],
      "to": [
        11.9,
        15.0,
        8.225
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "주색 윗단",
      "from": [
        3.95,
        13.175,
        7.72
      ],
      "to": [
        12.05,
        15.025,
        8.28
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "금사",
      "from": [
        3.875,
        13.29,
        7.68
      ],
      "to": [
        12.125,
        13.61,
        8.32
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "인장",
      "from": [
        7.175,
        1.625,
        8.175
      ],
      "to": [
        8.825,
        3.275,
        8.425
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          8,
          2.45,
          8.3
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "호부",
      "from": [
        7.5,
        13.5,
        8.26
      ],
      "to": [
        8.5,
        14.5,
        8.48
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          8,
          14,
          8.37
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "테두리-1",
      "from": [
        4.365,
        1.26,
        8.22
      ],
      "to": [
        4.675,
        13.6,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "매듭-1",
      "from": [
        4.825,
        0.6,
        7.725
      ],
      "to": [
        5.535,
        3.0,
        8.275
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "테두리1",
      "from": [
        11.325,
        1.26,
        8.22
      ],
      "to": [
        11.635,
        13.6,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "매듭1",
      "from": [
        10.465,
        0.6,
        7.725
      ],
      "to": [
        11.175,
        3.0,
        8.275
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 1-3",
      "from": [
        7.435,
        11.24,
        8.245
      ],
      "to": [
        8.565,
        12.46,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 2-3",
      "from": [
        7.435,
        10.02,
        8.245
      ],
      "to": [
        8.565,
        11.24,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 2-5",
      "from": [
        9.695,
        10.02,
        8.245
      ],
      "to": [
        10.825,
        11.24,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 3-1",
      "from": [
        5.175,
        8.8,
        8.245
      ],
      "to": [
        6.305,
        10.02,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 3-3",
      "from": [
        7.435,
        8.8,
        8.245
      ],
      "to": [
        8.565,
        10.02,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 3-5",
      "from": [
        9.695,
        8.8,
        8.245
      ],
      "to": [
        10.825,
        10.02,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 4-2",
      "from": [
        6.305,
        7.58,
        8.245
      ],
      "to": [
        7.435,
        8.8,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 4-3",
      "from": [
        7.435,
        7.58,
        8.245
      ],
      "to": [
        8.565,
        8.8,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 4-4",
      "from": [
        8.565,
        7.58,
        8.245
      ],
      "to": [
        9.695,
        8.8,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 5-2",
      "from": [
        6.305,
        6.36,
        8.245
      ],
      "to": [
        7.435,
        7.58,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 5-3",
      "from": [
        7.435,
        6.36,
        8.245
      ],
      "to": [
        8.565,
        7.58,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 6-2",
      "from": [
        6.305,
        5.14,
        8.245
      ],
      "to": [
        7.435,
        6.36,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 6-3",
      "from": [
        7.435,
        5.14,
        8.245
      ],
      "to": [
        8.565,
        6.36,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 6-4",
      "from": [
        8.565,
        5.14,
        8.245
      ],
      "to": [
        9.695,
        6.36,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 7-1",
      "from": [
        5.175,
        3.92,
        8.245
      ],
      "to": [
        6.305,
        5.14,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 7-5",
      "from": [
        9.695,
        3.92,
        8.245
      ],
      "to": [
        10.825,
        5.14,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/recipe/fire_talisman.json

```json
{
  "type": "minecraft:crafting_shaped",
  "category": "equipment",
  "key": {
    "A": {
      "item": "minecraft:paper"
    },
    "B": {
      "item": "minecraft:blaze_powder"
    },
    "R": {
      "item": "minecraft:redstone"
    },
    "T": {
      "item": "minecraft:string"
    }
  },
  "pattern": [
    " B ",
    "TAT",
    " R "
  ],
  "result": {
    "id": "wuxia_rpg:fire_talisman",
    "count": 1
  }
}
```

## src/main/resources/data/wuxia_rpg/advancement/recipes/fire_talisman.json

```json
{
  "parent": "minecraft:recipes/root",
  "rewards": {
    "recipes": [
      "wuxia_rpg:fire_talisman"
    ]
  },
  "criteria": {
    "material": {
      "trigger": "minecraft:inventory_changed",
      "conditions": {
        "items": [
          {
            "items": "minecraft:paper"
          }
        ]
      }
    }
  }
}
```

## src/main/resources/assets/wuxia_rpg/models/item/ice_talisman.json

```json
{
  "textures": {
    "0": "wuxia_rpg:item/ice_talisman",
    "particle": "#0"
  },
  "texture_size": [
    16,
    16
  ],
  "gui_light": "front",
  "display": {
    "firstperson_righthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "firstperson_lefthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_righthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_lefthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "gui": {
      "rotation": [
        0,
        -22.5,
        -22.5
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        0.87,
        0.87,
        0.87
      ]
    },
    "ground": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        2,
        0
      ],
      "scale": [
        0.4,
        0.4,
        0.4
      ]
    },
    "fixed": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1,
        1,
        1
      ]
    }
  },
  "elements": [
    {
      "name": "한지",
      "from": [
        4.1,
        1.0,
        7.775
      ],
      "to": [
        11.9,
        15.0,
        8.225
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "주색 윗단",
      "from": [
        3.95,
        13.175,
        7.72
      ],
      "to": [
        12.05,
        15.025,
        8.28
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "금사",
      "from": [
        3.875,
        13.29,
        7.68
      ],
      "to": [
        12.125,
        13.61,
        8.32
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "인장",
      "from": [
        7.175,
        1.625,
        8.175
      ],
      "to": [
        8.825,
        3.275,
        8.425
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          8,
          2.45,
          8.3
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "호부",
      "from": [
        7.5,
        13.5,
        8.26
      ],
      "to": [
        8.5,
        14.5,
        8.48
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          8,
          14,
          8.37
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "테두리-1",
      "from": [
        4.365,
        1.26,
        8.22
      ],
      "to": [
        4.675,
        13.6,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "매듭-1",
      "from": [
        4.825,
        0.6,
        7.725
      ],
      "to": [
        5.535,
        3.0,
        8.275
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "테두리1",
      "from": [
        11.325,
        1.26,
        8.22
      ],
      "to": [
        11.635,
        13.6,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "매듭1",
      "from": [
        10.465,
        0.6,
        7.725
      ],
      "to": [
        11.175,
        3.0,
        8.275
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 1-3",
      "from": [
        7.435,
        11.24,
        8.245
      ],
      "to": [
        8.565,
        12.46,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 2-1",
      "from": [
        5.175,
        10.02,
        8.245
      ],
      "to": [
        6.305,
        11.24,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 2-3",
      "from": [
        7.435,
        10.02,
        8.245
      ],
      "to": [
        8.565,
        11.24,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 2-5",
      "from": [
        9.695,
        10.02,
        8.245
      ],
      "to": [
        10.825,
        11.24,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 3-2",
      "from": [
        6.305,
        8.8,
        8.245
      ],
      "to": [
        7.435,
        10.02,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 3-3",
      "from": [
        7.435,
        8.8,
        8.245
      ],
      "to": [
        8.565,
        10.02,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 3-4",
      "from": [
        8.565,
        8.8,
        8.245
      ],
      "to": [
        9.695,
        10.02,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 4-1",
      "from": [
        5.175,
        7.58,
        8.245
      ],
      "to": [
        6.305,
        8.8,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 4-2",
      "from": [
        6.305,
        7.58,
        8.245
      ],
      "to": [
        7.435,
        8.8,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 4-3",
      "from": [
        7.435,
        7.58,
        8.245
      ],
      "to": [
        8.565,
        8.8,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 4-4",
      "from": [
        8.565,
        7.58,
        8.245
      ],
      "to": [
        9.695,
        8.8,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 4-5",
      "from": [
        9.695,
        7.58,
        8.245
      ],
      "to": [
        10.825,
        8.8,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 5-2",
      "from": [
        6.305,
        6.36,
        8.245
      ],
      "to": [
        7.435,
        7.58,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 5-3",
      "from": [
        7.435,
        6.36,
        8.245
      ],
      "to": [
        8.565,
        7.58,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 5-4",
      "from": [
        8.565,
        6.36,
        8.245
      ],
      "to": [
        9.695,
        7.58,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 6-1",
      "from": [
        5.175,
        5.14,
        8.245
      ],
      "to": [
        6.305,
        6.36,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 6-3",
      "from": [
        7.435,
        5.14,
        8.245
      ],
      "to": [
        8.565,
        6.36,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 6-5",
      "from": [
        9.695,
        5.14,
        8.245
      ],
      "to": [
        10.825,
        6.36,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 7-3",
      "from": [
        7.435,
        3.92,
        8.245
      ],
      "to": [
        8.565,
        5.14,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/recipe/ice_talisman.json

```json
{
  "type": "minecraft:crafting_shaped",
  "category": "equipment",
  "key": {
    "A": {
      "item": "minecraft:paper"
    },
    "R": {
      "item": "minecraft:redstone"
    },
    "T": {
      "item": "minecraft:string"
    },
    "W": {
      "item": "minecraft:snowball"
    }
  },
  "pattern": [
    " W ",
    "TAT",
    " R "
  ],
  "result": {
    "id": "wuxia_rpg:ice_talisman",
    "count": 1
  }
}
```

## src/main/resources/data/wuxia_rpg/advancement/recipes/ice_talisman.json

```json
{
  "parent": "minecraft:recipes/root",
  "rewards": {
    "recipes": [
      "wuxia_rpg:ice_talisman"
    ]
  },
  "criteria": {
    "material": {
      "trigger": "minecraft:inventory_changed",
      "conditions": {
        "items": [
          {
            "items": "minecraft:paper"
          }
        ]
      }
    }
  }
}
```

## src/main/resources/assets/wuxia_rpg/models/item/lightning_talisman.json

```json
{
  "textures": {
    "0": "wuxia_rpg:item/lightning_talisman",
    "particle": "#0"
  },
  "texture_size": [
    16,
    16
  ],
  "gui_light": "front",
  "display": {
    "firstperson_righthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "firstperson_lefthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_righthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_lefthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "gui": {
      "rotation": [
        0,
        -22.5,
        -22.5
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        0.87,
        0.87,
        0.87
      ]
    },
    "ground": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        2,
        0
      ],
      "scale": [
        0.4,
        0.4,
        0.4
      ]
    },
    "fixed": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1,
        1,
        1
      ]
    }
  },
  "elements": [
    {
      "name": "한지",
      "from": [
        4.1,
        1.0,
        7.775
      ],
      "to": [
        11.9,
        15.0,
        8.225
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "주색 윗단",
      "from": [
        3.95,
        13.175,
        7.72
      ],
      "to": [
        12.05,
        15.025,
        8.28
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "금사",
      "from": [
        3.875,
        13.29,
        7.68
      ],
      "to": [
        12.125,
        13.61,
        8.32
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "인장",
      "from": [
        7.175,
        1.625,
        8.175
      ],
      "to": [
        8.825,
        3.275,
        8.425
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          8,
          2.45,
          8.3
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "호부",
      "from": [
        7.5,
        13.5,
        8.26
      ],
      "to": [
        8.5,
        14.5,
        8.48
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          8,
          14,
          8.37
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "테두리-1",
      "from": [
        4.365,
        1.26,
        8.22
      ],
      "to": [
        4.675,
        13.6,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "매듭-1",
      "from": [
        4.825,
        0.6,
        7.725
      ],
      "to": [
        5.535,
        3.0,
        8.275
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "테두리1",
      "from": [
        11.325,
        1.26,
        8.22
      ],
      "to": [
        11.635,
        13.6,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "매듭1",
      "from": [
        10.465,
        0.6,
        7.725
      ],
      "to": [
        11.175,
        3.0,
        8.275
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 1-3",
      "from": [
        7.435,
        11.24,
        8.245
      ],
      "to": [
        8.565,
        12.46,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 1-4",
      "from": [
        8.565,
        11.24,
        8.245
      ],
      "to": [
        9.695,
        12.46,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 1-5",
      "from": [
        9.695,
        11.24,
        8.245
      ],
      "to": [
        10.825,
        12.46,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 2-2",
      "from": [
        6.305,
        10.02,
        8.245
      ],
      "to": [
        7.435,
        11.24,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 2-3",
      "from": [
        7.435,
        10.02,
        8.245
      ],
      "to": [
        8.565,
        11.24,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 2-4",
      "from": [
        8.565,
        10.02,
        8.245
      ],
      "to": [
        9.695,
        11.24,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 3-2",
      "from": [
        6.305,
        8.8,
        8.245
      ],
      "to": [
        7.435,
        10.02,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 3-3",
      "from": [
        7.435,
        8.8,
        8.245
      ],
      "to": [
        8.565,
        10.02,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 4-1",
      "from": [
        5.175,
        7.58,
        8.245
      ],
      "to": [
        6.305,
        8.8,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 4-2",
      "from": [
        6.305,
        7.58,
        8.245
      ],
      "to": [
        7.435,
        8.8,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 4-3",
      "from": [
        7.435,
        7.58,
        8.245
      ],
      "to": [
        8.565,
        8.8,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 4-4",
      "from": [
        8.565,
        7.58,
        8.245
      ],
      "to": [
        9.695,
        8.8,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 4-5",
      "from": [
        9.695,
        7.58,
        8.245
      ],
      "to": [
        10.825,
        8.8,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 5-3",
      "from": [
        7.435,
        6.36,
        8.245
      ],
      "to": [
        8.565,
        7.58,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 5-4",
      "from": [
        8.565,
        6.36,
        8.245
      ],
      "to": [
        9.695,
        7.58,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 6-2",
      "from": [
        6.305,
        5.14,
        8.245
      ],
      "to": [
        7.435,
        6.36,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 6-3",
      "from": [
        7.435,
        5.14,
        8.245
      ],
      "to": [
        8.565,
        6.36,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 7-2",
      "from": [
        6.305,
        3.92,
        8.245
      ],
      "to": [
        7.435,
        5.14,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/recipe/lightning_talisman.json

```json
{
  "type": "minecraft:crafting_shaped",
  "category": "equipment",
  "key": {
    "A": {
      "item": "minecraft:paper"
    },
    "C": {
      "item": "minecraft:copper_ingot"
    },
    "R": {
      "item": "minecraft:redstone"
    },
    "T": {
      "item": "minecraft:string"
    }
  },
  "pattern": [
    " C ",
    "TAT",
    " R "
  ],
  "result": {
    "id": "wuxia_rpg:lightning_talisman",
    "count": 1
  }
}
```

## src/main/resources/data/wuxia_rpg/advancement/recipes/lightning_talisman.json

```json
{
  "parent": "minecraft:recipes/root",
  "rewards": {
    "recipes": [
      "wuxia_rpg:lightning_talisman"
    ]
  },
  "criteria": {
    "material": {
      "trigger": "minecraft:inventory_changed",
      "conditions": {
        "items": [
          {
            "items": "minecraft:paper"
          }
        ]
      }
    }
  }
}
```

## src/main/resources/assets/wuxia_rpg/models/item/binding_talisman.json

```json
{
  "textures": {
    "0": "wuxia_rpg:item/binding_talisman",
    "particle": "#0"
  },
  "texture_size": [
    16,
    16
  ],
  "gui_light": "front",
  "display": {
    "firstperson_righthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "firstperson_lefthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_righthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_lefthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "gui": {
      "rotation": [
        0,
        -22.5,
        -22.5
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        0.87,
        0.87,
        0.87
      ]
    },
    "ground": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        2,
        0
      ],
      "scale": [
        0.4,
        0.4,
        0.4
      ]
    },
    "fixed": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1,
        1,
        1
      ]
    }
  },
  "elements": [
    {
      "name": "한지",
      "from": [
        4.1,
        1.0,
        7.775
      ],
      "to": [
        11.9,
        15.0,
        8.225
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "주색 윗단",
      "from": [
        3.95,
        13.175,
        7.72
      ],
      "to": [
        12.05,
        15.025,
        8.28
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "금사",
      "from": [
        3.875,
        13.29,
        7.68
      ],
      "to": [
        12.125,
        13.61,
        8.32
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "인장",
      "from": [
        7.175,
        1.625,
        8.175
      ],
      "to": [
        8.825,
        3.275,
        8.425
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          8,
          2.45,
          8.3
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "호부",
      "from": [
        7.5,
        13.5,
        8.26
      ],
      "to": [
        8.5,
        14.5,
        8.48
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          8,
          14,
          8.37
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "테두리-1",
      "from": [
        4.365,
        1.26,
        8.22
      ],
      "to": [
        4.675,
        13.6,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "매듭-1",
      "from": [
        4.825,
        0.6,
        7.725
      ],
      "to": [
        5.535,
        3.0,
        8.275
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "테두리1",
      "from": [
        11.325,
        1.26,
        8.22
      ],
      "to": [
        11.635,
        13.6,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "매듭1",
      "from": [
        10.465,
        0.6,
        7.725
      ],
      "to": [
        11.175,
        3.0,
        8.275
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 1-1",
      "from": [
        5.175,
        11.24,
        8.245
      ],
      "to": [
        6.305,
        12.46,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 1-2",
      "from": [
        6.305,
        11.24,
        8.245
      ],
      "to": [
        7.435,
        12.46,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 1-3",
      "from": [
        7.435,
        11.24,
        8.245
      ],
      "to": [
        8.565,
        12.46,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 1-4",
      "from": [
        8.565,
        11.24,
        8.245
      ],
      "to": [
        9.695,
        12.46,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 1-5",
      "from": [
        9.695,
        11.24,
        8.245
      ],
      "to": [
        10.825,
        12.46,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 2-1",
      "from": [
        5.175,
        10.02,
        8.245
      ],
      "to": [
        6.305,
        11.24,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 2-5",
      "from": [
        9.695,
        10.02,
        8.245
      ],
      "to": [
        10.825,
        11.24,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 3-1",
      "from": [
        5.175,
        8.8,
        8.245
      ],
      "to": [
        6.305,
        10.02,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 3-2",
      "from": [
        6.305,
        8.8,
        8.245
      ],
      "to": [
        7.435,
        10.02,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 3-3",
      "from": [
        7.435,
        8.8,
        8.245
      ],
      "to": [
        8.565,
        10.02,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 3-4",
      "from": [
        8.565,
        8.8,
        8.245
      ],
      "to": [
        9.695,
        10.02,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 3-5",
      "from": [
        9.695,
        8.8,
        8.245
      ],
      "to": [
        10.825,
        10.02,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 4-3",
      "from": [
        7.435,
        7.58,
        8.245
      ],
      "to": [
        8.565,
        8.8,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 5-1",
      "from": [
        5.175,
        6.36,
        8.245
      ],
      "to": [
        6.305,
        7.58,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 5-2",
      "from": [
        6.305,
        6.36,
        8.245
      ],
      "to": [
        7.435,
        7.58,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 5-3",
      "from": [
        7.435,
        6.36,
        8.245
      ],
      "to": [
        8.565,
        7.58,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 5-4",
      "from": [
        8.565,
        6.36,
        8.245
      ],
      "to": [
        9.695,
        7.58,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 5-5",
      "from": [
        9.695,
        6.36,
        8.245
      ],
      "to": [
        10.825,
        7.58,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 6-3",
      "from": [
        7.435,
        5.14,
        8.245
      ],
      "to": [
        8.565,
        6.36,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 6-4",
      "from": [
        8.565,
        5.14,
        8.245
      ],
      "to": [
        9.695,
        6.36,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 7-3",
      "from": [
        7.435,
        3.92,
        8.245
      ],
      "to": [
        8.565,
        5.14,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 7-5",
      "from": [
        9.695,
        3.92,
        8.245
      ],
      "to": [
        10.825,
        5.14,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/recipe/binding_talisman.json

```json
{
  "type": "minecraft:crafting_shaped",
  "category": "equipment",
  "key": {
    "A": {
      "item": "minecraft:paper"
    },
    "E": {
      "item": "minecraft:ender_pearl"
    },
    "R": {
      "item": "minecraft:redstone"
    },
    "T": {
      "item": "minecraft:string"
    }
  },
  "pattern": [
    " E ",
    "TAT",
    " R "
  ],
  "result": {
    "id": "wuxia_rpg:binding_talisman",
    "count": 1
  }
}
```

## src/main/resources/data/wuxia_rpg/advancement/recipes/binding_talisman.json

```json
{
  "parent": "minecraft:recipes/root",
  "rewards": {
    "recipes": [
      "wuxia_rpg:binding_talisman"
    ]
  },
  "criteria": {
    "material": {
      "trigger": "minecraft:inventory_changed",
      "conditions": {
        "items": [
          {
            "items": "minecraft:paper"
          }
        ]
      }
    }
  }
}
```

## src/main/resources/assets/wuxia_rpg/models/item/detonation_talisman.json

```json
{
  "textures": {
    "0": "wuxia_rpg:item/detonation_talisman",
    "particle": "#0"
  },
  "texture_size": [
    16,
    16
  ],
  "gui_light": "front",
  "display": {
    "firstperson_righthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "firstperson_lefthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_righthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_lefthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "gui": {
      "rotation": [
        0,
        -22.5,
        -22.5
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        0.87,
        0.87,
        0.87
      ]
    },
    "ground": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        2,
        0
      ],
      "scale": [
        0.4,
        0.4,
        0.4
      ]
    },
    "fixed": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1,
        1,
        1
      ]
    }
  },
  "elements": [
    {
      "name": "한지",
      "from": [
        4.1,
        1.0,
        7.775
      ],
      "to": [
        11.9,
        15.0,
        8.225
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "주색 윗단",
      "from": [
        3.95,
        13.175,
        7.72
      ],
      "to": [
        12.05,
        15.025,
        8.28
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "금사",
      "from": [
        3.875,
        13.29,
        7.68
      ],
      "to": [
        12.125,
        13.61,
        8.32
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "인장",
      "from": [
        7.175,
        1.625,
        8.175
      ],
      "to": [
        8.825,
        3.275,
        8.425
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          8,
          2.45,
          8.3
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "호부",
      "from": [
        7.5,
        13.5,
        8.26
      ],
      "to": [
        8.5,
        14.5,
        8.48
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          8,
          14,
          8.37
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "테두리-1",
      "from": [
        4.365,
        1.26,
        8.22
      ],
      "to": [
        4.675,
        13.6,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "매듭-1",
      "from": [
        4.825,
        0.6,
        7.725
      ],
      "to": [
        5.535,
        3.0,
        8.275
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "테두리1",
      "from": [
        11.325,
        1.26,
        8.22
      ],
      "to": [
        11.635,
        13.6,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "매듭1",
      "from": [
        10.465,
        0.6,
        7.725
      ],
      "to": [
        11.175,
        3.0,
        8.275
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 1-1",
      "from": [
        5.175,
        11.24,
        8.245
      ],
      "to": [
        6.305,
        12.46,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 1-3",
      "from": [
        7.435,
        11.24,
        8.245
      ],
      "to": [
        8.565,
        12.46,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 1-5",
      "from": [
        9.695,
        11.24,
        8.245
      ],
      "to": [
        10.825,
        12.46,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 2-2",
      "from": [
        6.305,
        10.02,
        8.245
      ],
      "to": [
        7.435,
        11.24,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 2-3",
      "from": [
        7.435,
        10.02,
        8.245
      ],
      "to": [
        8.565,
        11.24,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 2-4",
      "from": [
        8.565,
        10.02,
        8.245
      ],
      "to": [
        9.695,
        11.24,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 3-1",
      "from": [
        5.175,
        8.8,
        8.245
      ],
      "to": [
        6.305,
        10.02,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 3-2",
      "from": [
        6.305,
        8.8,
        8.245
      ],
      "to": [
        7.435,
        10.02,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 3-3",
      "from": [
        7.435,
        8.8,
        8.245
      ],
      "to": [
        8.565,
        10.02,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 3-4",
      "from": [
        8.565,
        8.8,
        8.245
      ],
      "to": [
        9.695,
        10.02,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 3-5",
      "from": [
        9.695,
        8.8,
        8.245
      ],
      "to": [
        10.825,
        10.02,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 4-2",
      "from": [
        6.305,
        7.58,
        8.245
      ],
      "to": [
        7.435,
        8.8,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 4-4",
      "from": [
        8.565,
        7.58,
        8.245
      ],
      "to": [
        9.695,
        8.8,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 5-1",
      "from": [
        5.175,
        6.36,
        8.245
      ],
      "to": [
        6.305,
        7.58,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 5-2",
      "from": [
        6.305,
        6.36,
        8.245
      ],
      "to": [
        7.435,
        7.58,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 5-3",
      "from": [
        7.435,
        6.36,
        8.245
      ],
      "to": [
        8.565,
        7.58,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 5-4",
      "from": [
        8.565,
        6.36,
        8.245
      ],
      "to": [
        9.695,
        7.58,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 5-5",
      "from": [
        9.695,
        6.36,
        8.245
      ],
      "to": [
        10.825,
        7.58,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 6-2",
      "from": [
        6.305,
        5.14,
        8.245
      ],
      "to": [
        7.435,
        6.36,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 6-4",
      "from": [
        8.565,
        5.14,
        8.245
      ],
      "to": [
        9.695,
        6.36,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 7-1",
      "from": [
        5.175,
        3.92,
        8.245
      ],
      "to": [
        6.305,
        5.14,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 7-5",
      "from": [
        9.695,
        3.92,
        8.245
      ],
      "to": [
        10.825,
        5.14,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/recipe/detonation_talisman.json

```json
{
  "type": "minecraft:crafting_shaped",
  "category": "equipment",
  "key": {
    "A": {
      "item": "minecraft:paper"
    },
    "R": {
      "item": "minecraft:redstone"
    },
    "T": {
      "item": "minecraft:string"
    },
    "U": {
      "item": "minecraft:gunpowder"
    }
  },
  "pattern": [
    " U ",
    "TAT",
    " R "
  ],
  "result": {
    "id": "wuxia_rpg:detonation_talisman",
    "count": 1
  }
}
```

## src/main/resources/data/wuxia_rpg/advancement/recipes/detonation_talisman.json

```json
{
  "parent": "minecraft:recipes/root",
  "rewards": {
    "recipes": [
      "wuxia_rpg:detonation_talisman"
    ]
  },
  "criteria": {
    "material": {
      "trigger": "minecraft:inventory_changed",
      "conditions": {
        "items": [
          {
            "items": "minecraft:paper"
          }
        ]
      }
    }
  }
}
```

## src/main/resources/assets/wuxia_rpg/models/item/healing_talisman.json

```json
{
  "textures": {
    "0": "wuxia_rpg:item/healing_talisman",
    "particle": "#0"
  },
  "texture_size": [
    16,
    16
  ],
  "gui_light": "front",
  "display": {
    "firstperson_righthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "firstperson_lefthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_righthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_lefthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "gui": {
      "rotation": [
        0,
        -22.5,
        -22.5
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        0.87,
        0.87,
        0.87
      ]
    },
    "ground": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        2,
        0
      ],
      "scale": [
        0.4,
        0.4,
        0.4
      ]
    },
    "fixed": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1,
        1,
        1
      ]
    }
  },
  "elements": [
    {
      "name": "한지",
      "from": [
        4.1,
        1.0,
        7.775
      ],
      "to": [
        11.9,
        15.0,
        8.225
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "주색 윗단",
      "from": [
        3.95,
        13.175,
        7.72
      ],
      "to": [
        12.05,
        15.025,
        8.28
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "금사",
      "from": [
        3.875,
        13.29,
        7.68
      ],
      "to": [
        12.125,
        13.61,
        8.32
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "인장",
      "from": [
        7.175,
        1.625,
        8.175
      ],
      "to": [
        8.825,
        3.275,
        8.425
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            8,
            16,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            9,
            16,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          8,
          2.45,
          8.3
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "호부",
      "from": [
        7.5,
        13.5,
        8.26
      ],
      "to": [
        8.5,
        14.5,
        8.48
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          8,
          14,
          8.37
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "테두리-1",
      "from": [
        4.365,
        1.26,
        8.22
      ],
      "to": [
        4.675,
        13.6,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "매듭-1",
      "from": [
        4.825,
        0.6,
        7.725
      ],
      "to": [
        5.535,
        3.0,
        8.275
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "테두리1",
      "from": [
        11.325,
        1.26,
        8.22
      ],
      "to": [
        11.635,
        13.6,
        8.3
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "매듭1",
      "from": [
        10.465,
        0.6,
        7.725
      ],
      "to": [
        11.175,
        3.0,
        8.275
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 1-2",
      "from": [
        6.305,
        11.24,
        8.245
      ],
      "to": [
        7.435,
        12.46,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 1-3",
      "from": [
        7.435,
        11.24,
        8.245
      ],
      "to": [
        8.565,
        12.46,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 1-4",
      "from": [
        8.565,
        11.24,
        8.245
      ],
      "to": [
        9.695,
        12.46,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 2-1",
      "from": [
        5.175,
        10.02,
        8.245
      ],
      "to": [
        6.305,
        11.24,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 2-5",
      "from": [
        9.695,
        10.02,
        8.245
      ],
      "to": [
        10.825,
        11.24,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 3-3",
      "from": [
        7.435,
        8.8,
        8.245
      ],
      "to": [
        8.565,
        10.02,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 4-1",
      "from": [
        5.175,
        7.58,
        8.245
      ],
      "to": [
        6.305,
        8.8,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 4-2",
      "from": [
        6.305,
        7.58,
        8.245
      ],
      "to": [
        7.435,
        8.8,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 4-3",
      "from": [
        7.435,
        7.58,
        8.245
      ],
      "to": [
        8.565,
        8.8,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 4-4",
      "from": [
        8.565,
        7.58,
        8.245
      ],
      "to": [
        9.695,
        8.8,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 4-5",
      "from": [
        9.695,
        7.58,
        8.245
      ],
      "to": [
        10.825,
        8.8,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 5-3",
      "from": [
        7.435,
        6.36,
        8.245
      ],
      "to": [
        8.565,
        7.58,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 6-1",
      "from": [
        5.175,
        5.14,
        8.245
      ],
      "to": [
        6.305,
        6.36,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 6-5",
      "from": [
        9.695,
        5.14,
        8.245
      ],
      "to": [
        10.825,
        6.36,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 7-2",
      "from": [
        6.305,
        3.92,
        8.245
      ],
      "to": [
        7.435,
        5.14,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 7-3",
      "from": [
        7.435,
        3.92,
        8.245
      ],
      "to": [
        8.565,
        5.14,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "부문 7-4",
      "from": [
        8.565,
        3.92,
        8.245
      ],
      "to": [
        9.695,
        5.14,
        8.435
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            0,
            12,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            1,
            12,
            5
          ],
          "texture": "#0"
        }
      }
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/recipe/healing_talisman.json

```json
{
  "type": "minecraft:crafting_shaped",
  "category": "equipment",
  "key": {
    "A": {
      "item": "minecraft:paper"
    },
    "H": {
      "item": "minecraft:honeycomb"
    },
    "R": {
      "item": "minecraft:redstone"
    },
    "T": {
      "item": "minecraft:string"
    }
  },
  "pattern": [
    " H ",
    "TAT",
    " R "
  ],
  "result": {
    "id": "wuxia_rpg:healing_talisman",
    "count": 1
  }
}
```

## src/main/resources/data/wuxia_rpg/advancement/recipes/healing_talisman.json

```json
{
  "parent": "minecraft:recipes/root",
  "rewards": {
    "recipes": [
      "wuxia_rpg:healing_talisman"
    ]
  },
  "criteria": {
    "material": {
      "trigger": "minecraft:inventory_changed",
      "conditions": {
        "items": [
          {
            "items": "minecraft:paper"
          }
        ]
      }
    }
  }
}
```

## src/main/resources/assets/wuxia_rpg/models/item/whirlwind_manual.json

```json
{
  "textures": {
    "0": "wuxia_rpg:item/whirlwind_manual",
    "particle": "#0"
  },
  "texture_size": [
    16,
    16
  ],
  "gui_light": "front",
  "display": {
    "firstperson_righthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "firstperson_lefthand": {
      "rotation": [
        0,
        -22.5,
        22.5
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_righthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "thirdperson_lefthand": {
      "rotation": [
        0,
        -45,
        0
      ],
      "translation": [
        0,
        1,
        0
      ],
      "scale": [
        0.62,
        0.62,
        0.62
      ]
    },
    "gui": {
      "rotation": [
        0,
        -22.5,
        -22.5
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        0.87,
        0.87,
        0.87
      ]
    },
    "ground": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        2,
        0
      ],
      "scale": [
        0.4,
        0.4,
        0.4
      ]
    },
    "fixed": {
      "rotation": [
        0,
        0,
        0
      ],
      "translation": [
        0,
        0,
        0
      ],
      "scale": [
        1,
        1,
        1
      ]
    }
  },
  "elements": [
    {
      "name": "표지",
      "from": [
        2.5,
        1.5,
        7.3
      ],
      "to": [
        13.5,
        14.5,
        8.7
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            0,
            8,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            1,
            8,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "한지",
      "from": [
        3.15,
        1.8,
        7.45
      ],
      "to": [
        13.65,
        14.2,
        8.55
      ],
      "faces": {
        "north": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            12,
            0,
            16,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            12,
            1,
            16,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "책등",
      "from": [
        2.35,
        1.5,
        7.175
      ],
      "to": [
        3.65,
        14.5,
        8.825
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            0,
            4,
            8
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            1,
            4,
            5
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "명패",
      "from": [
        9.8,
        7.6,
        8.725
      ],
      "to": [
        12.4,
        13.6,
        8.875
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "표륜",
      "from": [
        4.8,
        6.55,
        8.71
      ],
      "to": [
        9.4,
        7.45,
        8.91
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          7.1,
          7,
          8.81
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "비화",
      "from": [
        6.65,
        4.7,
        8.72
      ],
      "to": [
        7.55,
        9.3,
        8.92
      ],
      "faces": {
        "north": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            8,
            8,
            12,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            8,
            9,
            12,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          7.1,
          7,
          8.82
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "낙관",
      "from": [
        6.25,
        6.15,
        8.845
      ],
      "to": [
        7.95,
        7.85,
        9.095
      ],
      "faces": {
        "north": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            0,
            8,
            4,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            0,
            9,
            4,
            13
          ],
          "texture": "#0"
        }
      },
      "rotation": {
        "origin": [
          7.1,
          7,
          8.97
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "책실0",
      "from": [
        2.3,
        12.815,
        7.05
      ],
      "to": [
        4.5,
        13.185,
        8.95
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "책실1",
      "from": [
        2.3,
        10.315,
        7.05
      ],
      "to": [
        4.5,
        10.685,
        8.95
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "책실2",
      "from": [
        2.3,
        7.815,
        7.05
      ],
      "to": [
        4.5,
        8.185,
        8.95
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "책실3",
      "from": [
        2.3,
        5.315,
        7.05
      ],
      "to": [
        4.5,
        5.685,
        8.95
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    },
    {
      "name": "책실4",
      "from": [
        2.3,
        2.815,
        7.05
      ],
      "to": [
        4.5,
        3.185,
        8.95
      ],
      "faces": {
        "north": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "south": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "east": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "west": {
          "uv": [
            4,
            8,
            8,
            16
          ],
          "texture": "#0"
        },
        "up": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        },
        "down": {
          "uv": [
            4,
            9,
            8,
            13
          ],
          "texture": "#0"
        }
      }
    }
  ]
}
```

## src/main/resources/catalog.tsv

```tsv
black_iron_ore	material
black_iron_ingot	material
meteor_iron_ore	material
meteor_iron_ingot	material
white_jade	material
frost_jade	material
refining_stone	material
viper_venom_sac	material
demonic_blood_crystal	material
ancient_martial_token	material
plum_essence	material
blood_lotus	material
copper_coin	material
silver_tael	material
gold_tael	material
thousand_year_snow_ginseng	pill
thousand_year_lingzhi	pill
dragon_blood_pill	pill
immortal_peach	pill
wound_ointment	pill
clear_mind_pill	pill
soul_return_pill	pill
antidote_pill	pill
enlightenment_tea	pill
basic_qi_manual	manual
step_swiftness_manual	manual
tread_snow_no_trace_manual	manual
sword_flight_manual	manual
plum_sword_art_manual	manual
black_moon_slash_manual	manual
heaven_mountain_dart_manual	manual
vajra_fist_manual	manual
blood_flame_palm_manual	manual
azure_jade_pendant	charm
crimson_jade_pendant	charm
ward_talisman	sigil
thunder_talisman	sigil
spirit_bell	charm
lightness_charm	charm
wooden_sword	sword
iron_wuxia_sword	sword
plum_blossom_sword	sword
azure_steel_sword	sword
purple_qi_sword	sword
heaven_sword	sword
broad_saber	saber
black_moon_saber	saber
blood_demon_saber	saber
dragon_slayer_saber	saber
traveler_staff	staff
shaolin_demon_staff	staff
white_flower_spear	staff
azure_dragon_glaive	staff
flying_dart	dart
poison_needle	dart
plum_shuriken	dart
heaven_net_needle	dart
iron_knuckle	fist
vajra_knuckle	fist
ice_soul_knuckle	fist
huashan_helmet	robe
huashan_chestplate	robe
huashan_leggings	robe
huashan_boots	robe
shaolin_helmet	robe
shaolin_chestplate	robe
shaolin_leggings	robe
shaolin_boots	robe
tang_helmet	robe
tang_chestplate	robe
tang_leggings	robe
tang_boots	robe
demonic_helmet	robe
demonic_chestplate	robe
demonic_leggings	robe
demonic_boots	robe
hermit_helmet	robe
hermit_chestplate	robe
hermit_leggings	robe
hermit_boots	robe
qinggang_sword	sword
xuanming_sword	sword
overlord_saber	saber
vajra_gauntlet	fist
sect_robe	robe
qingfeng_boots	robe
qianzhi_boots	robe
jade_talisman	charm
encounter_scroll	special
seal_talisman	special
faction_token	material
immortal_pill	pill
immortal_elixir	pill
martial_manual	manual
selection_book	special
sect_compass	special
moonfall_sword	sword
sunfire_saber	saber
tiger_knuckle	fist
lotus_dart	dart
storm_spear	staff
eclipse_glaive	staff
snow_arc_manual	manual
ember_wheel_manual	manual
lion_roar_manual	manual
jade_rain_manual	manual
spring_breath_manual	manual
iron_skin_manual	manual
constitution_ticket	special
tao_manual	manual
plum_rain_manual	manual
plum_heart_manual	manual
blood_scythe_manual	manual
demon_heart_manual	manual
vajra_chime_manual	manual
lotus_heart_manual	manual
venom_burst_manual	manual
toxin_heart_manual	manual
glacier_manual	manual
frost_heart_manual	manual
wind_reap_manual	manual
wind_heart_manual	manual
dragon_roar_manual	manual
winding_heart_manual	manual
miasma_manual	manual
viper_heart_manual	manual
thunder_array_manual	manual
spirit_heart_manual	manual
dagger	dart
shuriken	dart
fire_talisman	sigil
ice_talisman	sigil
lightning_talisman	sigil
binding_talisman	sigil
detonation_talisman	sigil
healing_talisman	sigil
whirlwind_manual	manual
```

## src/main/resources/fabric.mod.json

```json
{
  "schemaVersion": 1,
  "id": "wuxia_rpg",
  "version": "0.6.0",
  "name": "Rise of the Murim",
  "environment": "*",
  "entrypoints": {
    "main": [
      "kr.wuxia.Wuxia"
    ],
    "client": [
      "kr.wuxia.client.WuxiaClient"
    ]
  },
  "depends": {
    "java": ">=21",
    "minecraft": "=1.21.1",
    "fabricloader": ">=0.20.1",
    "fabric-api": ">=0.116.19"
  },
  "mixins": [
    "wuxia_rpg.mixins.json",
    {
      "config": "wuxia_rpg.client.mixins.json",
      "environment": "client"
    }
  ],
  "breaks": {
    "murim": "*"
  }
}
```

## src/main/resources/assets/wuxia_rpg/lang/ko_kr.json

```json
{
  "item.wuxia_rpg.black_iron_ore": "현철 원석",
  "item.wuxia_rpg.black_iron_ingot": "현철 주괴",
  "item.wuxia_rpg.meteor_iron_ore": "운철 원석",
  "item.wuxia_rpg.meteor_iron_ingot": "운철 주괴",
  "item.wuxia_rpg.white_jade": "백옥",
  "item.wuxia_rpg.frost_jade": "한옥",
  "item.wuxia_rpg.refining_stone": "정화석",
  "item.wuxia_rpg.viper_venom_sac": "독사 독낭",
  "item.wuxia_rpg.demonic_blood_crystal": "마교 혈정",
  "item.wuxia_rpg.ancient_martial_token": "고대 무사 패찰",
  "item.wuxia_rpg.plum_essence": "매화 꽃잎 정수",
  "item.wuxia_rpg.blood_lotus": "혈련",
  "item.wuxia_rpg.copper_coin": "동전",
  "item.wuxia_rpg.silver_tael": "은자",
  "item.wuxia_rpg.gold_tael": "금자",
  "item.wuxia_rpg.thousand_year_snow_ginseng": "만년설삼",
  "tip.wuxia_rpg.thousand_year_snow_ginseng": "최대 내공 +10 · 최대 3회",
  "item.wuxia_rpg.thousand_year_lingzhi": "천년영지",
  "tip.wuxia_rpg.thousand_year_lingzhi": "최대 HP +4 · 체력·내공 완전 회복 · 합산 3회",
  "item.wuxia_rpg.dragon_blood_pill": "용혈단",
  "tip.wuxia_rpg.dragon_blood_pill": "공격력 +1 · 최대 2회",
  "item.wuxia_rpg.immortal_peach": "선도 복숭아",
  "tip.wuxia_rpg.immortal_peach": "최대 HP +4 · 체력·내공 완전 회복 · 합산 3회",
  "item.wuxia_rpg.wound_ointment": "금창약",
  "tip.wuxia_rpg.wound_ointment": "즉시 HP +8 · 5초",
  "item.wuxia_rpg.clear_mind_pill": "청심환",
  "tip.wuxia_rpg.clear_mind_pill": "내공 +35 및 해독 · 6초",
  "item.wuxia_rpg.soul_return_pill": "환혼단",
  "tip.wuxia_rpg.soul_return_pill": "강호의 장비",
  "item.wuxia_rpg.antidote_pill": "해독단",
  "tip.wuxia_rpg.antidote_pill": "강호의 장비",
  "item.wuxia_rpg.enlightenment_tea": "오도차",
  "tip.wuxia_rpg.enlightenment_tea": "강호의 장비",
  "item.wuxia_rpg.basic_qi_manual": "기초 내공심법서",
  "tip.wuxia_rpg.basic_qi_manual": "심법 · 초당 내공 회복 +1 · 습득 후 K에서 장착",
  "item.wuxia_rpg.step_swiftness_manual": "축지보",
  "tip.wuxia_rpg.step_swiftness_manual": "심법 · 축지 비용 −3 · 습득 후 K에서 장착",
  "item.wuxia_rpg.tread_snow_no_trace_manual": "답설무흔",
  "tip.wuxia_rpg.tread_snow_no_trace_manual": "우클릭으로 습득 · 같은 비급은 숙련 +4",
  "item.wuxia_rpg.sword_flight_manual": "어검비행",
  "tip.wuxia_rpg.sword_flight_manual": "우클릭으로 습득 · 같은 비급은 숙련 +4",
  "item.wuxia_rpg.plum_sword_art_manual": "매화검결 초식",
  "tip.wuxia_rpg.plum_sword_art_manual": "우클릭으로 습득 · 같은 비급은 숙련 +4",
  "item.wuxia_rpg.black_moon_slash_manual": "흑월참",
  "tip.wuxia_rpg.black_moon_slash_manual": "우클릭으로 습득 · 같은 비급은 숙련 +4",
  "item.wuxia_rpg.heaven_mountain_dart_manual": "천산비표술",
  "tip.wuxia_rpg.heaven_mountain_dart_manual": "우클릭으로 습득 · 같은 비급은 숙련 +4",
  "item.wuxia_rpg.vajra_fist_manual": "금강권",
  "tip.wuxia_rpg.vajra_fist_manual": "우클릭으로 습득 · 같은 비급은 숙련 +4",
  "item.wuxia_rpg.blood_flame_palm_manual": "혈염장",
  "tip.wuxia_rpg.blood_flame_palm_manual": "혈염장 · 체력 2와 내공 18 소모 · 발화 3초 · 대기 5초",
  "item.wuxia_rpg.azure_jade_pendant": "청옥패",
  "tip.wuxia_rpg.azure_jade_pendant": "강호의 장비",
  "item.wuxia_rpg.crimson_jade_pendant": "적혈옥패",
  "tip.wuxia_rpg.crimson_jade_pendant": "강호의 장비",
  "item.wuxia_rpg.ward_talisman": "호신부",
  "tip.wuxia_rpg.ward_talisman": "근접 결계 · 밀치기와 저항",
  "item.wuxia_rpg.thunder_talisman": "벽력부",
  "tip.wuxia_rpg.thunder_talisman": "뇌전 두 갈래 · 약화",
  "item.wuxia_rpg.spirit_bell": "영수 방울",
  "tip.wuxia_rpg.spirit_bell": "강호의 장비",
  "item.wuxia_rpg.lightness_charm": "경공 신발 부적",
  "tip.wuxia_rpg.lightness_charm": "강호의 장비",
  "item.wuxia_rpg.wooden_sword": "목검",
  "tip.wuxia_rpg.wooden_sword": "초심자의 검로와 보법 · 숙련 획득 기대값 +10%",
  "item.wuxia_rpg.iron_wuxia_sword": "철검",
  "tip.wuxia_rpg.iron_wuxia_sword": "강호의 장비",
  "item.wuxia_rpg.plum_blossom_sword": "매화검",
  "tip.wuxia_rpg.plum_blossom_sword": "강호의 장비",
  "item.wuxia_rpg.azure_steel_sword": "청강검",
  "tip.wuxia_rpg.azure_steel_sword": "강호의 장비",
  "item.wuxia_rpg.purple_qi_sword": "자하검",
  "tip.wuxia_rpg.purple_qi_sword": "강호의 장비",
  "item.wuxia_rpg.heaven_sword": "의천검",
  "tip.wuxia_rpg.heaven_sword": "강호의 장비",
  "item.wuxia_rpg.broad_saber": "대도",
  "tip.wuxia_rpg.broad_saber": "강호의 장비",
  "item.wuxia_rpg.black_moon_saber": "흑월도",
  "tip.wuxia_rpg.black_moon_saber": "강호의 장비",
  "item.wuxia_rpg.blood_demon_saber": "혈마도",
  "tip.wuxia_rpg.blood_demon_saber": "강호의 장비",
  "item.wuxia_rpg.dragon_slayer_saber": "도룡도",
  "tip.wuxia_rpg.dragon_slayer_saber": "강호의 장비",
  "item.wuxia_rpg.traveler_staff": "행자봉",
  "tip.wuxia_rpg.traveler_staff": "강호의 장비",
  "item.wuxia_rpg.shaolin_demon_staff": "소림제마봉",
  "tip.wuxia_rpg.shaolin_demon_staff": "강호의 장비",
  "item.wuxia_rpg.white_flower_spear": "백화창",
  "tip.wuxia_rpg.white_flower_spear": "강호의 장비",
  "item.wuxia_rpg.azure_dragon_glaive": "청룡언월도",
  "tip.wuxia_rpg.azure_dragon_glaive": "강호의 장비",
  "item.wuxia_rpg.flying_dart": "비표",
  "tip.wuxia_rpg.flying_dart": "비황암기통 · 투척 4.5 · 확률 중독",
  "item.wuxia_rpg.poison_needle": "독침",
  "tip.wuxia_rpg.poison_needle": "강호의 장비",
  "item.wuxia_rpg.plum_shuriken": "매화수리검",
  "tip.wuxia_rpg.plum_shuriken": "강호의 장비",
  "item.wuxia_rpg.heaven_net_needle": "천라지망침",
  "tip.wuxia_rpg.heaven_net_needle": "강호의 장비",
  "item.wuxia_rpg.iron_knuckle": "철권갑",
  "tip.wuxia_rpg.iron_knuckle": "강호의 장비",
  "item.wuxia_rpg.vajra_knuckle": "금강권갑",
  "tip.wuxia_rpg.vajra_knuckle": "강호의 장비",
  "item.wuxia_rpg.ice_soul_knuckle": "한빙권갑",
  "tip.wuxia_rpg.ice_soul_knuckle": "강호의 장비",
  "item.wuxia_rpg.huashan_helmet": "화산파 도포 · 관",
  "tip.wuxia_rpg.huashan_helmet": "강호의 장비",
  "item.wuxia_rpg.huashan_chestplate": "화산파 도포 · 상의",
  "tip.wuxia_rpg.huashan_chestplate": "강호의 장비",
  "item.wuxia_rpg.huashan_leggings": "화산파 도포 · 하의",
  "tip.wuxia_rpg.huashan_leggings": "강호의 장비",
  "item.wuxia_rpg.huashan_boots": "화산파 도포 · 신발",
  "tip.wuxia_rpg.huashan_boots": "강호의 장비",
  "item.wuxia_rpg.shaolin_helmet": "소림사 승복 · 관",
  "tip.wuxia_rpg.shaolin_helmet": "강호의 장비",
  "item.wuxia_rpg.shaolin_chestplate": "소림사 승복 · 상의",
  "tip.wuxia_rpg.shaolin_chestplate": "강호의 장비",
  "item.wuxia_rpg.shaolin_leggings": "소림사 승복 · 하의",
  "tip.wuxia_rpg.shaolin_leggings": "강호의 장비",
  "item.wuxia_rpg.shaolin_boots": "소림사 승복 · 신발",
  "tip.wuxia_rpg.shaolin_boots": "강호의 장비",
  "item.wuxia_rpg.tang_helmet": "당가 야행의 · 관",
  "tip.wuxia_rpg.tang_helmet": "강호의 장비",
  "item.wuxia_rpg.tang_chestplate": "당가 야행의 · 상의",
  "tip.wuxia_rpg.tang_chestplate": "강호의 장비",
  "item.wuxia_rpg.tang_leggings": "당가 야행의 · 하의",
  "tip.wuxia_rpg.tang_leggings": "강호의 장비",
  "item.wuxia_rpg.tang_boots": "당가 야행의 · 신발",
  "tip.wuxia_rpg.tang_boots": "강호의 장비",
  "item.wuxia_rpg.demonic_helmet": "마교 흑포 · 관",
  "tip.wuxia_rpg.demonic_helmet": "강호의 장비",
  "item.wuxia_rpg.demonic_chestplate": "마교 흑포 · 상의",
  "tip.wuxia_rpg.demonic_chestplate": "강호의 장비",
  "item.wuxia_rpg.demonic_leggings": "마교 흑포 · 하의",
  "tip.wuxia_rpg.demonic_leggings": "강호의 장비",
  "item.wuxia_rpg.demonic_boots": "마교 흑포 · 신발",
  "tip.wuxia_rpg.demonic_boots": "강호의 장비",
  "item.wuxia_rpg.hermit_helmet": "은둔 고수 도포 · 관",
  "tip.wuxia_rpg.hermit_helmet": "강호의 장비",
  "item.wuxia_rpg.hermit_chestplate": "은둔 고수 도포 · 상의",
  "tip.wuxia_rpg.hermit_chestplate": "강호의 장비",
  "item.wuxia_rpg.hermit_leggings": "은둔 고수 도포 · 하의",
  "tip.wuxia_rpg.hermit_leggings": "강호의 장비",
  "item.wuxia_rpg.hermit_boots": "은둔 고수 도포 · 신발",
  "tip.wuxia_rpg.hermit_boots": "강호의 장비",
  "item.wuxia_rpg.qinggang_sword": "청강검",
  "tip.wuxia_rpg.qinggang_sword": "맑은 강철을 벼려 만든 날카로운 검 · 전방 검기 5.5",
  "item.wuxia_rpg.xuanming_sword": "현명철검",
  "tip.wuxia_rpg.xuanming_sword": "한빙 검기 7 · 둔화 II 3초",
  "item.wuxia_rpg.overlord_saber": "패왕대도",
  "tip.wuxia_rpg.overlord_saber": "광역 횡베기와 넉백",
  "item.wuxia_rpg.vajra_gauntlet": "금강권갑",
  "tip.wuxia_rpg.vajra_gauntlet": "강호의 장비",
  "item.wuxia_rpg.sect_robe": "문파 제식 도포",
  "tip.wuxia_rpg.sect_robe": "문파 무공 내공 소모 −10%",
  "item.wuxia_rpg.qingfeng_boots": "청풍경공화",
  "tip.wuxia_rpg.qingfeng_boots": "이속 +15% · 점프 +25% · 낙하 피해 −35%",
  "item.wuxia_rpg.qianzhi_boots": "축지보부",
  "tip.wuxia_rpg.qianzhi_boots": "이속 +20% · 점프 +35% · 낙하 피해 −50%",
  "item.wuxia_rpg.jade_talisman": "취선옥패",
  "tip.wuxia_rpg.jade_talisman": "보조 손 · 치명 +6% / 배율 +0.15 · 적중 내공 +2 (1.5초)",
  "item.wuxia_rpg.encounter_scroll": "기연 두루마리",
  "tip.wuxia_rpg.encounter_scroll": "미발견 지역 단서 · 10초",
  "item.wuxia_rpg.seal_talisman": "봉인 해제 부적",
  "tip.wuxia_rpg.seal_talisman": "봉인 석비에 사용",
  "item.wuxia_rpg.faction_token": "세력 공헌패",
  "item.wuxia_rpg.immortal_pill": "천년영지 선단",
  "tip.wuxia_rpg.immortal_pill": "최대 HP +4 · 체력·내공 완전 회복 · 합산 3회",
  "item.wuxia_rpg.immortal_elixir": "만년설삼 선단",
  "tip.wuxia_rpg.immortal_elixir": "최대 HP +4 · 체력·내공 완전 회복 · 합산 3회",
  "item.wuxia_rpg.martial_manual": "무공 비급서",
  "tip.wuxia_rpg.martial_manual": "우클릭으로 습득 · 같은 비급은 숙련 +4",
  "item.wuxia_rpg.selection_book": "기초 무공 선택서",
  "tip.wuxia_rpg.selection_book": "우클릭으로 계열 선택 · /wuxia guide",
  "item.wuxia_rpg.sect_compass": "문파 나침반",
  "tip.wuxia_rpg.sect_compass": "우클릭으로 문파 찾기",
  "item.wuxia_rpg.moonfall_sword": "월하빙검",
  "tip.wuxia_rpg.moonfall_sword": "냉기 검기 · 둔화 II",
  "item.wuxia_rpg.sunfire_saber": "적양환도",
  "tip.wuxia_rpg.sunfire_saber": "무거운 일격 · 전방 도기",
  "item.wuxia_rpg.tiger_knuckle": "백호권갑",
  "tip.wuxia_rpg.tiger_knuckle": "연속 권격 · 방어 +2",
  "item.wuxia_rpg.lotus_dart": "벽련비표",
  "tip.wuxia_rpg.lotus_dart": "고속 투척 · 중독 확률",
  "item.wuxia_rpg.storm_spear": "풍뢰창",
  "tip.wuxia_rpg.storm_spear": "긴 찌르기 · 세 번째 적중에 충격",
  "item.wuxia_rpg.eclipse_glaive": "흑일언월도",
  "tip.wuxia_rpg.eclipse_glaive": "묵직한 횡격 · 방어 +1",
  "item.wuxia_rpg.snow_arc_manual": "설화검결 비급",
  "tip.wuxia_rpg.snow_arc_manual": "검법 · 전방 부채꼴 한기와 둔화 · 습득 후 K에서 장착",
  "item.wuxia_rpg.ember_wheel_manual": "홍련도륜 비급",
  "tip.wuxia_rpg.ember_wheel_manual": "도법 · 원형 베기와 발화 · 습득 후 K에서 장착",
  "item.wuxia_rpg.lion_roar_manual": "사자후 비급",
  "tip.wuxia_rpg.lion_roar_manual": "권법 · 주변 적을 밀쳐내는 충격파 · 습득 후 K에서 장착",
  "item.wuxia_rpg.jade_rain_manual": "취우독침 비급",
  "tip.wuxia_rpg.jade_rain_manual": "암기 · 세 갈래 독침 · 습득 후 K에서 장착",
  "item.wuxia_rpg.spring_breath_manual": "회춘결 비급",
  "tip.wuxia_rpg.spring_breath_manual": "공통 · 체력 6 회복과 해독 · 습득 후 K에서 장착",
  "item.wuxia_rpg.iron_skin_manual": "철포삼 비급",
  "tip.wuxia_rpg.iron_skin_manual": "공통 · 6초간 저항 II · 습득 후 K에서 장착",
  "item.wuxia_rpg.constitution_ticket": "체질 뽑기권",
  "tip.wuxia_rpg.constitution_ticket": "우클릭 · 5장으로 체질 5개 중 둘 선택",
  "item.wuxia_rpg.tao_manual": "태극부법 입문서",
  "tip.wuxia_rpg.tao_manual": "무당 부법 입문 · 영력으로 부적 발동",
  "item.wuxia_rpg.plum_rain_manual": "매화난무 비급",
  "tip.wuxia_rpg.plum_rain_manual": "화산파 절기 · 세 갈래 꽃비 검기",
  "item.wuxia_rpg.plum_heart_manual": "매화심법 비급",
  "tip.wuxia_rpg.plum_heart_manual": "화산파 심법 · 치명타로 내공 2 회복",
  "item.wuxia_rpg.blood_scythe_manual": "혈월참 비급",
  "tip.wuxia_rpg.blood_scythe_manual": "마교 절기 · 흡혈하는 반월 도기",
  "item.wuxia_rpg.demon_heart_manual": "천마심법 비급",
  "tip.wuxia_rpg.demon_heart_manual": "마교 심법 · 체력 절반 이하 피해 +2",
  "item.wuxia_rpg.vajra_chime_manual": "금강진 비급",
  "tip.wuxia_rpg.vajra_chime_manual": "소림사 절기 · 금강 충격파와 약화",
  "item.wuxia_rpg.lotus_heart_manual": "반야심법 비급",
  "tip.wuxia_rpg.lotus_heart_manual": "소림사 심법 · 방어 내공 소모 −3",
  "item.wuxia_rpg.venom_burst_manual": "만천화우 비급",
  "tip.wuxia_rpg.venom_burst_manual": "당가 절기 · 중독된 적에게 추가 피해를 주는 독표",
  "item.wuxia_rpg.toxin_heart_manual": "독경 비급",
  "tip.wuxia_rpg.toxin_heart_manual": "당가 심법 · 암기 명중 시 맹독 II",
  "item.wuxia_rpg.glacier_manual": "빙백검강 비급",
  "tip.wuxia_rpg.glacier_manual": "북해빙궁 절기 · 관통하는 빙결 검기",
  "item.wuxia_rpg.frost_heart_manual": "한옥심결 비급",
  "tip.wuxia_rpg.frost_heart_manual": "북해빙궁 심법 · 둔화된 적에게 피해 +2",
  "item.wuxia_rpg.wind_reap_manual": "선풍참 비급",
  "tip.wuxia_rpg.wind_reap_manual": "풍운도문 절기 · 회오리 도기로 광역 밀치기",
  "item.wuxia_rpg.wind_heart_manual": "운해심법 비급",
  "tip.wuxia_rpg.wind_heart_manual": "풍운도문 심법 · 축지 대기시간 −1초",
  "item.wuxia_rpg.dragon_roar_manual": "항룡장 비급",
  "tip.wuxia_rpg.dragon_roar_manual": "개방 절기 · 직선으로 뻗는 장풍",
  "item.wuxia_rpg.winding_heart_manual": "취선공 비급",
  "tip.wuxia_rpg.winding_heart_manual": "개방 심법 · 세 번째 연타로 내공 4 회복",
  "item.wuxia_rpg.miasma_manual": "오독연무 비급",
  "tip.wuxia_rpg.miasma_manual": "오독교 절기 · 주변 독안개와 쇠약",
  "item.wuxia_rpg.viper_heart_manual": "만독심경 비급",
  "tip.wuxia_rpg.viper_heart_manual": "오독교 심법 · 중독된 적에게 피해 +2",
  "item.wuxia_rpg.thunder_array_manual": "천뢰진 비급",
  "tip.wuxia_rpg.thunder_array_manual": "무당파 절기 · 영력으로 뇌전 결계 전개",
  "item.wuxia_rpg.spirit_heart_manual": "태극심결 비급",
  "tip.wuxia_rpg.spirit_heart_manual": "무당파 심법 · 초당 영력 회복 +2",
  "block.wuxia_rpg.sect_altar_block": "문파 입문 비석",
  "block.wuxia_rpg.sealed_stone_block": "봉인 석비",
  "block.wuxia_rpg.alchemy_furnace_block": "연단로",
  "entity.wuxia_rpg.sect_master_npc": "문파 사부",
  "entity.wuxia_rpg.wuxia_merchant_npc": "강호 상인",
  "entity.wuxia_rpg.blacksmith_npc": "대장장이",
  "entity.wuxia_rpg.training_dummy": "수련용 목인",
  "entity.wuxia_rpg.bandit_warrior": "강호 도적",
  "entity.wuxia_rpg.demonic_footman": "흑풍 무사",
  "entity.wuxia_rpg.rogue_assassin": "암기 살수",
  "entity.wuxia_rpg.tomb_guardian": "고대 무덤 수호자",
  "entity.wuxia_rpg.frost_beast": "설산 야수",
  "entity.wuxia_rpg.boss_demonic_leader": "흑풍 대장",
  "subtitles.wuxia_rpg.cut": "검이 바람을 가름",
  "subtitles.wuxia_rpg.dash": "축지법으로 이동함",
  "subtitles.wuxia_rpg.hit": "무공이 적중함",
  "subtitles.wuxia_rpg.jade": "옥이 맑게 울림",
  "key.wuxia_rpg.dash": "축지법",
  "key.wuxia_rpg.rest": "운기조식",
  "key.wuxia_rpg.map": "강호 지도",
  "key.wuxia_rpg.heal": "금창약",
  "key.wuxia_rpg.qi": "청심환",
  "key.wuxia_rpg.cycle": "다음 무기",
  "key.wuxia_rpg.settings": "Rise of the Murim 설정",
  "key.wuxia_rpg.training": "수련 정보 및 강화",
  "key.wuxia_rpg.quick": "상황별 회복약 사용",
  "key.wuxia_rpg.palm": "혈염장",
  "category.wuxia_rpg": "Rise of the Murim",
  "itemGroup.wuxia_rpg.armory": "무림 · 병기와 비급",
  "key.wuxia_rpg.first": "장착 무공 첫째",
  "key.wuxia_rpg.second": "장착 무공 둘째",
  "key.wuxia_rpg.weapon": "무기 초식",
  "item.wuxia_rpg.dagger": "유성단검",
  "tip.wuxia_rpg.dagger": "좌클릭 근접 · Y 직선 투척, 한 번 관통",
  "item.wuxia_rpg.shuriken": "회풍수리검",
  "tip.wuxia_rpg.shuriken": "Y 연사 · 비화표륜 습득 시 세 갈래",
  "item.wuxia_rpg.fire_talisman": "화염부",
  "tip.wuxia_rpg.fire_talisman": "화염 폭발 · 4초 발화",
  "item.wuxia_rpg.ice_talisman": "빙결부",
  "tip.wuxia_rpg.ice_talisman": "주변 결빙과 속박",
  "item.wuxia_rpg.lightning_talisman": "뇌전부",
  "tip.wuxia_rpg.lightning_talisman": "부착 후 0.8초 뒤 낙뢰와 감전",
  "item.wuxia_rpg.binding_talisman": "봉인속박부",
  "tip.wuxia_rpg.binding_talisman": "회전 진법 · 약화와 4회 타격",
  "item.wuxia_rpg.detonation_talisman": "기폭부",
  "tip.wuxia_rpg.detonation_talisman": "지연 기폭 · 3회 연속 폭발",
  "item.wuxia_rpg.healing_talisman": "호신치유부",
  "tip.wuxia_rpg.healing_talisman": "자신과 파티원 회복 · 보호막",
  "item.wuxia_rpg.whirlwind_manual": "비화표륜 비급",
  "tip.wuxia_rpg.whirlwind_manual": "암기술 · 수리검 삼방 투척 · K에서 장착"
}
```

## src/main/resources/assets/wuxia_rpg/lang/en_us.json

```json
{
  "item.wuxia_rpg.black_iron_ore": "Black Iron Ore",
  "item.wuxia_rpg.black_iron_ingot": "Black Iron Ingot",
  "item.wuxia_rpg.meteor_iron_ore": "Meteor Iron Ore",
  "item.wuxia_rpg.meteor_iron_ingot": "Meteor Iron Ingot",
  "item.wuxia_rpg.white_jade": "White Jade",
  "item.wuxia_rpg.frost_jade": "Frost Jade",
  "item.wuxia_rpg.refining_stone": "Refining Stone",
  "item.wuxia_rpg.viper_venom_sac": "Viper Venom Sac",
  "item.wuxia_rpg.demonic_blood_crystal": "Demonic Blood Crystal",
  "item.wuxia_rpg.ancient_martial_token": "Ancient Martial Token",
  "item.wuxia_rpg.plum_essence": "Plum Essence",
  "item.wuxia_rpg.blood_lotus": "Blood Lotus",
  "item.wuxia_rpg.copper_coin": "Copper Coin",
  "item.wuxia_rpg.silver_tael": "Silver Tael",
  "item.wuxia_rpg.gold_tael": "Gold Tael",
  "item.wuxia_rpg.thousand_year_snow_ginseng": "Thousand Year Snow Ginseng",
  "tip.wuxia_rpg.thousand_year_snow_ginseng": "Thousand Year Snow Ginseng",
  "item.wuxia_rpg.thousand_year_lingzhi": "Thousand Year Lingzhi",
  "tip.wuxia_rpg.thousand_year_lingzhi": "Thousand Year Lingzhi",
  "item.wuxia_rpg.dragon_blood_pill": "Dragon Blood Pill",
  "tip.wuxia_rpg.dragon_blood_pill": "Dragon Blood Pill",
  "item.wuxia_rpg.immortal_peach": "Immortal Peach",
  "tip.wuxia_rpg.immortal_peach": "Immortal Peach",
  "item.wuxia_rpg.wound_ointment": "Wound Ointment",
  "tip.wuxia_rpg.wound_ointment": "Wound Ointment",
  "item.wuxia_rpg.clear_mind_pill": "Clear Mind Pill",
  "tip.wuxia_rpg.clear_mind_pill": "Clear Mind Pill",
  "item.wuxia_rpg.soul_return_pill": "Soul Return Pill",
  "tip.wuxia_rpg.soul_return_pill": "Soul Return Pill",
  "item.wuxia_rpg.antidote_pill": "Antidote Pill",
  "tip.wuxia_rpg.antidote_pill": "Antidote Pill",
  "item.wuxia_rpg.enlightenment_tea": "Enlightenment Tea",
  "tip.wuxia_rpg.enlightenment_tea": "Enlightenment Tea",
  "item.wuxia_rpg.basic_qi_manual": "Basic Qi Manual",
  "tip.wuxia_rpg.basic_qi_manual": "Right-click to learn",
  "item.wuxia_rpg.step_swiftness_manual": "Step Swiftness Manual",
  "tip.wuxia_rpg.step_swiftness_manual": "Right-click to learn",
  "item.wuxia_rpg.tread_snow_no_trace_manual": "Tread Snow No Trace Manual",
  "tip.wuxia_rpg.tread_snow_no_trace_manual": "Right-click to learn",
  "item.wuxia_rpg.sword_flight_manual": "Sword Flight Manual",
  "tip.wuxia_rpg.sword_flight_manual": "Right-click to learn",
  "item.wuxia_rpg.plum_sword_art_manual": "Plum Sword Art Manual",
  "tip.wuxia_rpg.plum_sword_art_manual": "Right-click to learn",
  "item.wuxia_rpg.black_moon_slash_manual": "Black Moon Slash Manual",
  "tip.wuxia_rpg.black_moon_slash_manual": "Right-click to learn",
  "item.wuxia_rpg.heaven_mountain_dart_manual": "Heaven Mountain Dart Manual",
  "tip.wuxia_rpg.heaven_mountain_dart_manual": "Right-click to learn",
  "item.wuxia_rpg.vajra_fist_manual": "Vajra Fist Manual",
  "tip.wuxia_rpg.vajra_fist_manual": "Right-click to learn",
  "item.wuxia_rpg.blood_flame_palm_manual": "Blood Flame Palm Manual",
  "tip.wuxia_rpg.blood_flame_palm_manual": "Blood Flame Palm · 2 HP and 18 Qi · Burns for 3s · 5s cooldown",
  "item.wuxia_rpg.azure_jade_pendant": "Azure Jade Pendant",
  "tip.wuxia_rpg.azure_jade_pendant": "Azure Jade Pendant",
  "item.wuxia_rpg.crimson_jade_pendant": "Crimson Jade Pendant",
  "tip.wuxia_rpg.crimson_jade_pendant": "Crimson Jade Pendant",
  "item.wuxia_rpg.ward_talisman": "Ward Talisman",
  "tip.wuxia_rpg.ward_talisman": "Ward Talisman",
  "item.wuxia_rpg.thunder_talisman": "Thunder Talisman",
  "tip.wuxia_rpg.thunder_talisman": "Thunder Talisman",
  "item.wuxia_rpg.spirit_bell": "Spirit Bell",
  "tip.wuxia_rpg.spirit_bell": "Spirit Bell",
  "item.wuxia_rpg.lightness_charm": "Lightness Charm",
  "tip.wuxia_rpg.lightness_charm": "Lightness Charm",
  "item.wuxia_rpg.wooden_sword": "Wooden Sword",
  "tip.wuxia_rpg.wooden_sword": "Wooden Sword",
  "item.wuxia_rpg.iron_wuxia_sword": "Iron Wuxia Sword",
  "tip.wuxia_rpg.iron_wuxia_sword": "Iron Wuxia Sword",
  "item.wuxia_rpg.plum_blossom_sword": "Plum Blossom Sword",
  "tip.wuxia_rpg.plum_blossom_sword": "Plum Blossom Sword",
  "item.wuxia_rpg.azure_steel_sword": "Azure Steel Sword",
  "tip.wuxia_rpg.azure_steel_sword": "Azure Steel Sword",
  "item.wuxia_rpg.purple_qi_sword": "Purple Qi Sword",
  "tip.wuxia_rpg.purple_qi_sword": "Purple Qi Sword",
  "item.wuxia_rpg.heaven_sword": "Heaven Sword",
  "tip.wuxia_rpg.heaven_sword": "Heaven Sword",
  "item.wuxia_rpg.broad_saber": "Broad Saber",
  "tip.wuxia_rpg.broad_saber": "Broad Saber",
  "item.wuxia_rpg.black_moon_saber": "Black Moon Saber",
  "tip.wuxia_rpg.black_moon_saber": "Black Moon Saber",
  "item.wuxia_rpg.blood_demon_saber": "Blood Demon Saber",
  "tip.wuxia_rpg.blood_demon_saber": "Blood Demon Saber",
  "item.wuxia_rpg.dragon_slayer_saber": "Dragon Slayer Saber",
  "tip.wuxia_rpg.dragon_slayer_saber": "Dragon Slayer Saber",
  "item.wuxia_rpg.traveler_staff": "Traveler Staff",
  "tip.wuxia_rpg.traveler_staff": "Traveler Staff",
  "item.wuxia_rpg.shaolin_demon_staff": "Shaolin Demon Staff",
  "tip.wuxia_rpg.shaolin_demon_staff": "Shaolin Demon Staff",
  "item.wuxia_rpg.white_flower_spear": "White Flower Spear",
  "tip.wuxia_rpg.white_flower_spear": "White Flower Spear",
  "item.wuxia_rpg.azure_dragon_glaive": "Azure Dragon Glaive",
  "tip.wuxia_rpg.azure_dragon_glaive": "Azure Dragon Glaive",
  "item.wuxia_rpg.flying_dart": "Flying Dart",
  "tip.wuxia_rpg.flying_dart": "Flying Dart",
  "item.wuxia_rpg.poison_needle": "Poison Needle",
  "tip.wuxia_rpg.poison_needle": "Poison Needle",
  "item.wuxia_rpg.plum_shuriken": "Plum Shuriken",
  "tip.wuxia_rpg.plum_shuriken": "Plum Shuriken",
  "item.wuxia_rpg.heaven_net_needle": "Heaven Net Needle",
  "tip.wuxia_rpg.heaven_net_needle": "Heaven Net Needle",
  "item.wuxia_rpg.iron_knuckle": "Iron Knuckle",
  "tip.wuxia_rpg.iron_knuckle": "Iron Knuckle",
  "item.wuxia_rpg.vajra_knuckle": "Vajra Knuckle",
  "tip.wuxia_rpg.vajra_knuckle": "Vajra Knuckle",
  "item.wuxia_rpg.ice_soul_knuckle": "Ice Soul Knuckle",
  "tip.wuxia_rpg.ice_soul_knuckle": "Ice Soul Knuckle",
  "item.wuxia_rpg.huashan_helmet": "Huashan Helmet",
  "tip.wuxia_rpg.huashan_helmet": "Huashan Helmet",
  "item.wuxia_rpg.huashan_chestplate": "Huashan Chestplate",
  "tip.wuxia_rpg.huashan_chestplate": "Huashan Chestplate",
  "item.wuxia_rpg.huashan_leggings": "Huashan Leggings",
  "tip.wuxia_rpg.huashan_leggings": "Huashan Leggings",
  "item.wuxia_rpg.huashan_boots": "Huashan Boots",
  "tip.wuxia_rpg.huashan_boots": "Huashan Boots",
  "item.wuxia_rpg.shaolin_helmet": "Shaolin Helmet",
  "tip.wuxia_rpg.shaolin_helmet": "Shaolin Helmet",
  "item.wuxia_rpg.shaolin_chestplate": "Shaolin Chestplate",
  "tip.wuxia_rpg.shaolin_chestplate": "Shaolin Chestplate",
  "item.wuxia_rpg.shaolin_leggings": "Shaolin Leggings",
  "tip.wuxia_rpg.shaolin_leggings": "Shaolin Leggings",
  "item.wuxia_rpg.shaolin_boots": "Shaolin Boots",
  "tip.wuxia_rpg.shaolin_boots": "Shaolin Boots",
  "item.wuxia_rpg.tang_helmet": "Tang Helmet",
  "tip.wuxia_rpg.tang_helmet": "Tang Helmet",
  "item.wuxia_rpg.tang_chestplate": "Tang Chestplate",
  "tip.wuxia_rpg.tang_chestplate": "Tang Chestplate",
  "item.wuxia_rpg.tang_leggings": "Tang Leggings",
  "tip.wuxia_rpg.tang_leggings": "Tang Leggings",
  "item.wuxia_rpg.tang_boots": "Tang Boots",
  "tip.wuxia_rpg.tang_boots": "Tang Boots",
  "item.wuxia_rpg.demonic_helmet": "Demonic Helmet",
  "tip.wuxia_rpg.demonic_helmet": "Demonic Helmet",
  "item.wuxia_rpg.demonic_chestplate": "Demonic Chestplate",
  "tip.wuxia_rpg.demonic_chestplate": "Demonic Chestplate",
  "item.wuxia_rpg.demonic_leggings": "Demonic Leggings",
  "tip.wuxia_rpg.demonic_leggings": "Demonic Leggings",
  "item.wuxia_rpg.demonic_boots": "Demonic Boots",
  "tip.wuxia_rpg.demonic_boots": "Demonic Boots",
  "item.wuxia_rpg.hermit_helmet": "Hermit Helmet",
  "tip.wuxia_rpg.hermit_helmet": "Hermit Helmet",
  "item.wuxia_rpg.hermit_chestplate": "Hermit Chestplate",
  "tip.wuxia_rpg.hermit_chestplate": "Hermit Chestplate",
  "item.wuxia_rpg.hermit_leggings": "Hermit Leggings",
  "tip.wuxia_rpg.hermit_leggings": "Hermit Leggings",
  "item.wuxia_rpg.hermit_boots": "Hermit Boots",
  "tip.wuxia_rpg.hermit_boots": "Hermit Boots",
  "item.wuxia_rpg.qinggang_sword": "Qinggang Sword",
  "tip.wuxia_rpg.qinggang_sword": "Qinggang Sword",
  "item.wuxia_rpg.xuanming_sword": "Xuanming Sword",
  "tip.wuxia_rpg.xuanming_sword": "Xuanming Sword",
  "item.wuxia_rpg.overlord_saber": "Overlord Saber",
  "tip.wuxia_rpg.overlord_saber": "Overlord Saber",
  "item.wuxia_rpg.vajra_gauntlet": "Vajra Gauntlet",
  "tip.wuxia_rpg.vajra_gauntlet": "Vajra Gauntlet",
  "item.wuxia_rpg.sect_robe": "Sect Robe",
  "tip.wuxia_rpg.sect_robe": "Sect Robe",
  "item.wuxia_rpg.qingfeng_boots": "Qingfeng Boots",
  "tip.wuxia_rpg.qingfeng_boots": "Qingfeng Boots",
  "item.wuxia_rpg.qianzhi_boots": "Qianzhi Boots",
  "tip.wuxia_rpg.qianzhi_boots": "Qianzhi Boots",
  "item.wuxia_rpg.jade_talisman": "Jade Talisman",
  "tip.wuxia_rpg.jade_talisman": "Jade Talisman",
  "item.wuxia_rpg.encounter_scroll": "Encounter Scroll",
  "tip.wuxia_rpg.encounter_scroll": "Encounter Scroll",
  "item.wuxia_rpg.seal_talisman": "Seal Talisman",
  "tip.wuxia_rpg.seal_talisman": "Seal Talisman",
  "item.wuxia_rpg.faction_token": "Faction Token",
  "item.wuxia_rpg.immortal_pill": "Immortal Pill",
  "tip.wuxia_rpg.immortal_pill": "Immortal Pill",
  "item.wuxia_rpg.immortal_elixir": "Immortal Elixir",
  "tip.wuxia_rpg.immortal_elixir": "Immortal Elixir",
  "item.wuxia_rpg.martial_manual": "Martial Manual",
  "tip.wuxia_rpg.martial_manual": "Right-click to learn",
  "item.wuxia_rpg.selection_book": "Selection Book",
  "tip.wuxia_rpg.selection_book": "Selection Book",
  "item.wuxia_rpg.sect_compass": "Sect Compass",
  "tip.wuxia_rpg.sect_compass": "Sect Compass",
  "item.wuxia_rpg.moonfall_sword": "Moonfall Sword",
  "tip.wuxia_rpg.moonfall_sword": "Moonfall Sword",
  "item.wuxia_rpg.sunfire_saber": "Sunfire Saber",
  "tip.wuxia_rpg.sunfire_saber": "Sunfire Saber",
  "item.wuxia_rpg.tiger_knuckle": "Tiger Knuckle",
  "tip.wuxia_rpg.tiger_knuckle": "Tiger Knuckle",
  "item.wuxia_rpg.lotus_dart": "Lotus Dart",
  "tip.wuxia_rpg.lotus_dart": "Lotus Dart",
  "item.wuxia_rpg.storm_spear": "Storm Spear",
  "tip.wuxia_rpg.storm_spear": "Storm Spear",
  "item.wuxia_rpg.eclipse_glaive": "Eclipse Glaive",
  "tip.wuxia_rpg.eclipse_glaive": "Eclipse Glaive",
  "item.wuxia_rpg.snow_arc_manual": "Snow Arc Manual",
  "tip.wuxia_rpg.snow_arc_manual": "Right-click to learn",
  "item.wuxia_rpg.ember_wheel_manual": "Ember Wheel Manual",
  "tip.wuxia_rpg.ember_wheel_manual": "Right-click to learn",
  "item.wuxia_rpg.lion_roar_manual": "Lion Roar Manual",
  "tip.wuxia_rpg.lion_roar_manual": "Right-click to learn",
  "item.wuxia_rpg.jade_rain_manual": "Jade Rain Manual",
  "tip.wuxia_rpg.jade_rain_manual": "Right-click to learn",
  "item.wuxia_rpg.spring_breath_manual": "Spring Breath Manual",
  "tip.wuxia_rpg.spring_breath_manual": "Right-click to learn",
  "item.wuxia_rpg.iron_skin_manual": "Iron Skin Manual",
  "tip.wuxia_rpg.iron_skin_manual": "Right-click to learn",
  "item.wuxia_rpg.constitution_ticket": "Constitution Ticket",
  "tip.wuxia_rpg.constitution_ticket": "Constitution Ticket",
  "item.wuxia_rpg.tao_manual": "Tao Manual",
  "tip.wuxia_rpg.tao_manual": "Right-click to learn",
  "item.wuxia_rpg.plum_rain_manual": "Plum Rain Manual",
  "tip.wuxia_rpg.plum_rain_manual": "Right-click to learn",
  "item.wuxia_rpg.plum_heart_manual": "Plum Heart Manual",
  "tip.wuxia_rpg.plum_heart_manual": "Right-click to learn",
  "item.wuxia_rpg.blood_scythe_manual": "Blood Scythe Manual",
  "tip.wuxia_rpg.blood_scythe_manual": "Right-click to learn",
  "item.wuxia_rpg.demon_heart_manual": "Demon Heart Manual",
  "tip.wuxia_rpg.demon_heart_manual": "Right-click to learn",
  "item.wuxia_rpg.vajra_chime_manual": "Vajra Chime Manual",
  "tip.wuxia_rpg.vajra_chime_manual": "Right-click to learn",
  "item.wuxia_rpg.lotus_heart_manual": "Lotus Heart Manual",
  "tip.wuxia_rpg.lotus_heart_manual": "Right-click to learn",
  "item.wuxia_rpg.venom_burst_manual": "Venom Burst Manual",
  "tip.wuxia_rpg.venom_burst_manual": "Right-click to learn",
  "item.wuxia_rpg.toxin_heart_manual": "Toxin Heart Manual",
  "tip.wuxia_rpg.toxin_heart_manual": "Right-click to learn",
  "item.wuxia_rpg.glacier_manual": "Glacier Manual",
  "tip.wuxia_rpg.glacier_manual": "Right-click to learn",
  "item.wuxia_rpg.frost_heart_manual": "Frost Heart Manual",
  "tip.wuxia_rpg.frost_heart_manual": "Right-click to learn",
  "item.wuxia_rpg.wind_reap_manual": "Wind Reap Manual",
  "tip.wuxia_rpg.wind_reap_manual": "Right-click to learn",
  "item.wuxia_rpg.wind_heart_manual": "Wind Heart Manual",
  "tip.wuxia_rpg.wind_heart_manual": "Right-click to learn",
  "item.wuxia_rpg.dragon_roar_manual": "Dragon Roar Manual",
  "tip.wuxia_rpg.dragon_roar_manual": "Right-click to learn",
  "item.wuxia_rpg.winding_heart_manual": "Winding Heart Manual",
  "tip.wuxia_rpg.winding_heart_manual": "Right-click to learn",
  "item.wuxia_rpg.miasma_manual": "Miasma Manual",
  "tip.wuxia_rpg.miasma_manual": "Right-click to learn",
  "item.wuxia_rpg.viper_heart_manual": "Viper Heart Manual",
  "tip.wuxia_rpg.viper_heart_manual": "Right-click to learn",
  "item.wuxia_rpg.thunder_array_manual": "Thunder Array Manual",
  "tip.wuxia_rpg.thunder_array_manual": "Right-click to learn",
  "item.wuxia_rpg.spirit_heart_manual": "Spirit Heart Manual",
  "tip.wuxia_rpg.spirit_heart_manual": "Right-click to learn",
  "block.wuxia_rpg.sect_altar_block": "Sect Altar Block",
  "block.wuxia_rpg.sealed_stone_block": "Sealed Stone Block",
  "block.wuxia_rpg.alchemy_furnace_block": "Alchemy Furnace Block",
  "entity.wuxia_rpg.sect_master_npc": "Sect Master Npc",
  "entity.wuxia_rpg.wuxia_merchant_npc": "Wuxia Merchant Npc",
  "entity.wuxia_rpg.blacksmith_npc": "Blacksmith Npc",
  "entity.wuxia_rpg.training_dummy": "Training Dummy",
  "entity.wuxia_rpg.bandit_warrior": "Bandit Warrior",
  "entity.wuxia_rpg.demonic_footman": "Demonic Footman",
  "entity.wuxia_rpg.rogue_assassin": "Rogue Assassin",
  "entity.wuxia_rpg.tomb_guardian": "Tomb Guardian",
  "entity.wuxia_rpg.frost_beast": "Frost Beast",
  "entity.wuxia_rpg.boss_demonic_leader": "Boss Demonic Leader",
  "subtitles.wuxia_rpg.cut": "Sword swishes",
  "subtitles.wuxia_rpg.dash": "Wind rushes",
  "subtitles.wuxia_rpg.hit": "Strike lands",
  "subtitles.wuxia_rpg.jade": "Jade chimes",
  "key.wuxia_rpg.dash": "Dash",
  "key.wuxia_rpg.rest": "Rest",
  "key.wuxia_rpg.map": "Map",
  "key.wuxia_rpg.heal": "Heal",
  "key.wuxia_rpg.qi": "Qi",
  "key.wuxia_rpg.cycle": "Cycle",
  "key.wuxia_rpg.settings": "Rise of the Murim Settings",
  "key.wuxia_rpg.training": "Training and upgrades",
  "key.wuxia_rpg.quick": "Smart recovery",
  "key.wuxia_rpg.palm": "Blood Flame Palm",
  "category.wuxia_rpg": "Rise of the Murim",
  "itemGroup.wuxia_rpg.armory": "Murim · Arms and Manuals",
  "key.wuxia_rpg.first": "Equipped art I",
  "key.wuxia_rpg.second": "Equipped art II",
  "key.wuxia_rpg.weapon": "Weapon technique",
  "item.wuxia_rpg.dagger": "Meteor Dagger",
  "item.wuxia_rpg.shuriken": "Gale Shuriken",
  "item.wuxia_rpg.fire_talisman": "Flame Seal",
  "item.wuxia_rpg.ice_talisman": "Frost Seal",
  "item.wuxia_rpg.lightning_talisman": "Lightning Seal",
  "item.wuxia_rpg.binding_talisman": "Binding Seal",
  "item.wuxia_rpg.detonation_talisman": "Detonation Seal",
  "item.wuxia_rpg.healing_talisman": "Healing Seal",
  "item.wuxia_rpg.whirlwind_manual": "Whirling Stars Manual",
  "tip.wuxia_rpg.dagger": "Melee or throw through one target",
  "tip.wuxia_rpg.shuriken": "Rapid throw. Learn Whirling Stars for a fan of three",
  "tip.wuxia_rpg.fire_talisman": "Burst and burn for 4s",
  "tip.wuxia_rpg.ice_talisman": "Freeze and immobilize nearby enemies",
  "tip.wuxia_rpg.lightning_talisman": "Lightning after 0.8s, shocks enemies",
  "tip.wuxia_rpg.binding_talisman": "Binds and weakens, strikes four times",
  "tip.wuxia_rpg.detonation_talisman": "Delayed chain of three explosions",
  "tip.wuxia_rpg.healing_talisman": "Heal and shield yourself and nearby party members",
  "tip.wuxia_rpg.whirlwind_manual": "Three shuriken in a fan. Equip from the training screen"
}
```

## src/main/resources/data/wuxia_rpg/loot_table/entities/rogue_assassin.json

```json
{
  "type": "minecraft:entity",
  "pools": [
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:flying_dart",
          "weight": 1
        }
      ],
      "conditions": [
        {
          "condition": "minecraft:random_chance",
          "chance": 0.1
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:poison_needle",
          "weight": 1
        }
      ],
      "conditions": [
        {
          "condition": "minecraft:random_chance",
          "chance": 0.2
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:viper_venom_sac",
          "weight": 1,
          "functions": [
            {
              "function": "minecraft:set_count",
              "count": {
                "type": "minecraft:uniform",
                "min": 1,
                "max": 2
              }
            }
          ]
        }
      ],
      "conditions": [
        {
          "condition": "minecraft:random_chance",
          "chance": 0.35
        }
      ]
    }
  ]
}
```

## src/gametest/java/kr/wuxia/Checks.java

```java
package kr.wuxia;

import net.fabricmc.fabric.api.gametest.v1.FabricGameTest;
import net.minecraft.test.*;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.registry.*;
import net.minecraft.entity.attribute.EntityAttributes;

public class Checks implements FabricGameTest {
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void directionalGuard(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Guard"));
        var mob=net.minecraft.entity.EntityType.ZOMBIE.create(w);
        var state=Wuxia.get(p);
        p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(1,1,1)),0,0);
        p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,new net.minecraft.item.ItemStack(Gear.item("vajra_gauntlet")));
        p.getMainHandStack().use(w,p,net.minecraft.util.Hand.MAIN_HAND);
        ctx.assertTrue(Gear.guarding(p),"use starts guard");
        mob.setPosition(p.getPos().add(0,0,-2));
        ctx.assertTrue(!Combat.guard(p,w.getDamageSources().mobAttack(mob),4),"exposed rear");
        mob.setPosition(p.getPos().add(0,0,2));
        ctx.assertTrue(Combat.guard(p,w.getDamageSources().mobAttack(mob),4)&&state.data.qi==54,"frontal parry");
        ctx.assertTrue(!Combat.guard(p,w.getDamageSources().mobAttack(mob),4),"parry cooldown");
        state.nextGuard=0;state.data.energy(5);
        ctx.assertTrue(!Combat.guard(p,w.getDamageSources().mobAttack(mob),4),"guard cost");
        p.stopUsingItem();ctx.assertTrue(!Gear.guarding(p),"released");
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void gearAndMovement(TestContext ctx){
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(ctx.getWorld());
        p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(1,1,1)),0,0);
        var s=Wuxia.get(p);
        s.data.school=1;s.data.books=2;s.data.attackEnd=0;s.data.energy(60);
        p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,new net.minecraft.item.ItemStack(Gear.item("xuanming_sword")));
        var g=(Gear)p.getMainHandStack().getItem();
        Combat.cast(p,g.spec);
        ctx.assertTrue(s.data.qi==48 && s.bolts[0]!=null,"frost qi");
        Combat.cast(p,g.spec);
        ctx.assertTrue(s.data.qi==48 && s.bolts[1]==null,"cooldown");
        for(int i=0;i<4;i++){s.data.attackEnd=0;Combat.cast(p,g.spec);}
        ctx.assertTrue(s.data.qi==24 && s.bolts[2]!=null,"3-owner cap");
        for(int i=0;i<=Bolt.MAX_AGE;i++)s.step(p,Wuxia.clock(p));
        ctx.assertTrue(s.bolts[0]==null,"projectile retirement");
        s.data.energy(0);s.data.attackEnd=0;Combat.cast(p,g.spec);
        ctx.assertTrue(s.bolts[0]==null,"cannot fire on empty");
        Wuxia.ONLINE.remove(p.getUuid());
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void partyAndGear(TestContext ctx){
        var w=ctx.getWorld();
        var a=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Host"));
        var b=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Member"));
        Social.execute(a,"party","create");
        Social.invites.put(b.getUuid(),new Social.Request(a.getUuid(),false,Wuxia.clock(b)+1200));
        Social.execute(b,"party","accept");
        ctx.assertTrue(Social.allies(a,b),"party acceptance");
        Social.execute(a,"party","leave");
        ctx.assertTrue(!Social.allies(a,b)&&Social.parties.get(b.getUuid()).getFirst().equals(b.getUuid()),"succession");
        Social.leave(b.getUuid());
        var mods=Gear.item("qianzhi_boots").getComponents().get(net.minecraft.component.DataComponentTypes.ATTRIBUTE_MODIFIERS);
        ctx.assertTrue(mods!=null&&mods.modifiers().size()==3,"boot attributes");
        var scan=new Hint.Search(1,false,a);
        var points=new java.util.HashSet<BlockPos>();
        for(int i=0;i<81;i++)points.add(scan.next());
        ctx.assertTrue(points.size()==81 && scan.spacing==768,"bounded spiral");
        Wuxia.ONLINE.remove(a.getUuid());Wuxia.ONLINE.remove(b.getUuid());
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void allTemplates(TestContext ctx){
        var world=ctx.getWorld();int count=0;
        for(var id:world.getRegistryManager().get(RegistryKeys.STRUCTURE).getIds()){
            if(!id.getNamespace().equals("wuxia_rpg"))continue;
            var nbt=world.getStructureTemplateManager().getTemplate(id).orElseThrow();
            ctx.assertTrue(nbt.getSize().getX()>0,id.toString());
            count++;
        }
        ctx.assertTrue(count==34,"all sites");
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void persistence(TestContext ctx){
        var d=new Profile();var regs=ctx.getWorld().getRegistryManager();
        ctx.assertTrue(d.writeNbt(new NbtCompound(),regs).isEmpty(),"defaults");
        d.energy(60);ctx.assertTrue(!d.isDirty(),"energy no-op");
        ctx.assertTrue(d.choose(1)&&!d.choose(2)&&!d.join(2)&&d.join(1)&&!d.join(1),"one choice and matching sect");
        d.energy(45);d.setDirty(false);d.energy(45);ctx.assertTrue(!d.isDirty(),"dirty");
        var spot=new Profile.Spot("minecraft:overworld",BlockPos.ORIGIN.asLong());
        d.remember("home",spot);d.setDirty(false);d.remember("home",spot);
        ctx.assertTrue(!d.isDirty(),"marker no-op");
        var copy=Profile.read(d.writeNbt(new NbtCompound(),regs),regs);
        ctx.assertTrue(copy.qi==45&&copy.school==1&&copy.sect==1&&spot.equals(copy.spots.get("home")),"roundtrip");
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void training(TestContext ctx){
        var d=new Profile();d.gain(12);
        ctx.assertTrue(!d.train(0)&&d.choose(1)&&d.train(0),"spent only after choosing");
        d.setDirty(false);
        ctx.assertTrue(!d.train(0)&&!d.train(3)&&!d.train(-1)&&!d.isDirty(),"invalid training");
        d.gain(238);
        ctx.assertTrue(d.train(0)&&!d.train(0)&&d.train(1)&&d.train(2)&&d.train(2)&&!d.train(1),"tier and point caps");
        var regs=ctx.getWorld().getRegistryManager();
        var n=d.writeNbt(new NbtCompound(),regs);var copy=Profile.read(n,regs);
        var h=new Wire.Hud(60,210,250,1,0,0,0,0,1|(copy.skills<<1));
        ctx.assertTrue(h.skills()==d.skills&&Profile.dashCost(h.skills())==11&&Profile.points(250,d.skills)==0,"profile and HUD");
        n.putInt("u",3);ctx.assertTrue(Profile.read(n,regs).skills==0,"bad tier");
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void recovery(TestContext ctx){
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(ctx.getWorld(),new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Potion"));
        var d=Wuxia.get(p).data;d.choose(1);
        var hp=new net.minecraft.item.ItemStack(Gear.item("wound_ointment"),2);
        var qi=new net.minecraft.item.ItemStack(Gear.item("clear_mind_pill"),2);
        hp.set(net.minecraft.component.DataComponentTypes.CUSTOM_NAME,net.minecraft.text.Text.literal("Test"));
        p.getInventory().setStack(1,hp);p.getInventory().setStack(2,qi);
        Gear.quick(p,7);Gear.quick(p,8);Gear.quick(p,14);
        ctx.assertTrue(hp.getCount()==2&&qi.getCount()==2,"no waste");
        d.energy(5);p.setHealth(5);Gear.quick(p,14);
        ctx.assertTrue(p.getHealth()==13&&hp.getCount()==1&&d.qi==5,"critical HP");
        Gear.quick(p,14);Gear.quick(p,14);
        ctx.assertTrue(d.qi==40&&hp.getCount()==1&&qi.getCount()==1,"fallback and cooldown");
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void palm(TestContext ctx){
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(ctx.getWorld(),new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Palm"));
        var s=Wuxia.get(p);s.data.choose(2);p.setHealth(20);
        Combat.cast(p,Combat.PALM);ctx.assertTrue(s.bolts[0]==null,"locked palm");
        s.data.books=128;p.setHealth(2);Combat.cast(p,Combat.PALM);
        ctx.assertTrue(s.bolts[0]==null&&s.data.qi==60,"avoid lethal cost");
        p.setHealth(20);Combat.cast(p,Combat.PALM);Combat.cast(p,Combat.PALM);
        ctx.assertTrue(s.bolts[0]!=null&&s.bolts[1]==null&&p.getHealth()==18&&s.data.qi==42,"palm cost and cooldown");
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void loadout(TestContext ctx){
        var d=new Profile();d.choose(1);
        ctx.assertTrue(!d.equip(0,10),"unknown art");
        d.books=(1<<10)|(1<<11)|(1<<8)|(1<<9)|(1<<14);
        ctx.assertTrue(!d.equip(0,10),"requires sword foundation");
        d.books|=2;
        ctx.assertTrue(!d.equip(0,11)&&!d.equip(2,10)&&!d.equip(0,8)&&!d.equip(3,10),"validation");
        ctx.assertTrue(d.equip(0,10)&&d.equip(1,10)&&Arts.at(d.slots,0)==0,"move between slots");
        ctx.assertTrue(d.equip(0,14)&&d.equip(2,9)&&d.dashCost()==12,"passive");
        var regs=ctx.getWorld().getRegistryManager();
        var n=d.writeNbt(new NbtCompound(),regs);
        ctx.assertTrue(Profile.read(n,regs).slots==d.slots,"loadout round trip");
        n.putInt("arts",0x3ffff);
        ctx.assertTrue(Profile.read(n,regs).slots==0,"invalid saved arts");
        n.remove("arts");
        var old=Profile.read(n,regs);
        ctx.assertTrue(old.slots==0&&old.books==d.books&&old.school==1,"legacy profile");
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void equippedArts(TestContext ctx){
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(ctx.getWorld(),new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Rain"));
        var s=Wuxia.get(p);var d=s.data;d.choose(4);d.books=(1<<4)|(1<<13)|(1<<14)|(1<<15);
        d.equip(0,13);d.equip(1,14);
        Arts.cast(p,s,0);Arts.cast(p,s,1);
        ctx.assertTrue(d.qi==60,"no use without weapon or missing HP");
        p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,Gear.item("lotus_dart").getDefaultStack());
        Arts.cast(p,s,0);
        ctx.assertTrue(d.qi==46&&s.bolts[2]!=null,"three needles");
        p.setHealth(5);Arts.cast(p,s,1);
        ctx.assertTrue(p.getHealth()==5&&d.qi==46,"shared cooldown");
        d.attackEnd=0;Arts.cast(p,s,1);
        ctx.assertTrue(p.getHealth()==11&&d.qi==24,"healing");
        d.attackEnd=0;d.equip(1,15);Arts.cast(p,s,1);
        ctx.assertTrue(d.qi==5&&p.hasStatusEffect(net.minecraft.entity.effect.StatusEffects.RESISTANCE),"iron skin");
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void constitution(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Ticket"));
        var d=Wuxia.get(p).data;
        var tickets=Gear.item("constitution_ticket");
        p.getInventory().setStack(1,new net.minecraft.item.ItemStack(tickets,4));
        Gear.drawTraits(p);
        ctx.assertTrue(p.getInventory().count(tickets)==4&&d.choices==0,"no partial spend");
        p.getInventory().setStack(2,tickets.getDefaultStack());
        Gear.drawTraits(p);
        int offered=d.choices;
        ctx.assertTrue(p.getInventory().count(tickets)==0&&Integer.bitCount(offered)==5,"5 distinct draws");
        var regs=w.getRegistryManager();var copy=Profile.read(d.writeNbt(new NbtCompound(),regs),regs);
        int first=Integer.lowestOneBit(offered),pair=first|Integer.lowestOneBit(offered^first);
        ctx.assertTrue(copy.choices==offered&&!copy.pick(first)&&!copy.pick(255^offered)&&copy.pick(pair)&&!copy.pick(pair),"locked pair");
        copy.choose(5);copy.join(9);copy.books=(1L<<34)|(1L<<33)|(1L<<32);
        ctx.assertTrue(copy.equip(0,32)&&copy.equip(2,33),"taoist loadout");
        copy.spirit(7);copy.blessings=7;
        var saved=Profile.read(copy.writeNbt(new NbtCompound(),regs),regs);
        ctx.assertTrue(saved.traits==pair&&saved.choices==0&&saved.passive()==33&&saved.spirit==7&&saved.blessings==7,"saved spirits");
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void weaponDamage(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Techniques"));
        p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(2,1,1)),0,0);
        var s=Wuxia.get(p);var d=s.data;
        int tested=0;
        for(var item:Gear.ALL.values()){
            if(!(item instanceof Gear g)||g.spec==null||g.technique.effect==Technique.Effect.SEAL)continue;
            var mob=Actors.ENEMIES.get("bandit_warrior").create(w);
            mob.setPosition(p.getPos().add(0,0,1.8));w.spawnEntity(mob);
            float start=mob.getHealth();
            d.school=g.spec.type();d.books=1L<<Arts.foundation(d.school);d.attackEnd=0;d.xp=0;
            d.energy(60);d.spirit(40);
            p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,g.getDefaultStack());
            Combat.cast(p,g.spec);
            for(int i=0;i<5;i++){
                for(int b=0;b<s.bolts.length;b++)if(s.bolts[b]!=null&&!s.bolts[b].tick(p,s))s.bolts[b]=null;
            }
            float delta=start-mob.getHealth();
            float base=g.spec.power()+(d.school==3?4:0);
            ctx.assertTrue(delta>=base-.01&&delta<=base*g.spec.mult()+.02,"weapon "+g.key+" damage "+delta+" base "+base);
            ctx.assertTrue(d.school==5?d.spirit<40&&d.qi==60:d.spirit==40&&d.qi<60,g.key+" resource");
            if(g.key.equals("poison_needle"))ctx.assertTrue(mob.hasStatusEffect(net.minecraft.entity.effect.StatusEffects.POISON),"poison");
            if(g.spec.cold())ctx.assertTrue(mob.hasStatusEffect(net.minecraft.entity.effect.StatusEffects.SLOWNESS),"frost");
            System.out.println("DAMAGE_OK "+g.key+" "+delta);
            java.util.Arrays.fill(s.bolts,null);mob.discard();tested++;
        }
        ctx.assertTrue(tested==35,"all weapons");
        var poisoned=Actors.ENEMIES.get("bandit_warrior").create(w);
        poisoned.setPosition(p.getPos().add(0,0,1.8));w.spawnEntity(poisoned);
        poisoned.addStatusEffect(new net.minecraft.entity.effect.StatusEffectInstance(net.minecraft.entity.effect.StatusEffects.POISON,60,0));
        d.school=4;d.books=16;d.attackEnd=0;d.xp=0;
        var lotus=(Gear)Gear.item("lotus_dart");
        p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,lotus.getDefaultStack());
        Combat.cast(p,lotus.spec);
        for(int i=0;i<3;i++)for(var b:s.bolts)if(b!=null)b.tick(p,s);
        ctx.assertTrue(poisoned.getMaxHealth()-poisoned.getHealth()>=9,"venom bonus on pre-poisoned enemy");
        poisoned.discard();
        var wall=p.getBlockPos().add(0,1,1);
        w.setBlockState(wall,net.minecraft.block.Blocks.STONE.getDefaultState());
        var protectedMob=Actors.ENEMIES.get("bandit_warrior").create(w);
        protectedMob.setPosition(p.getPos().add(0,0,2.8));w.spawnEntity(protectedMob);
        var bolt=new Bolt(p,((Gear)Gear.item("qinggang_sword")).spec);
        for(int i=0;i<6;i++)bolt.tick(p,s);
        ctx.assertTrue(protectedMob.getHealth()==protectedMob.getMaxHealth(),"no damage through wall");
        w.removeBlock(wall,false);protectedMob.discard();
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void sectDamage(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Sect"));
        p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(2,1,1)),0,0);
        var s=Wuxia.get(p);var d=s.data;
        for(int sect=1;sect<=9;sect++){
            int school=Wuxia.lineage(sect),book=14+2*sect;
            d.school=school;d.sect=0;d.books=(1L<<Arts.foundation(school))|(3L<<book);d.slots=0;
            ctx.assertTrue(!d.equip(0,book)&&d.join(sect)&&d.equip(0,book)&&d.equip(2,book+1),"sect "+sect);
            p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,Gear.item(Wuxia.START[school]).getDefaultStack());
            var mob=Actors.ENEMIES.get("bandit_warrior").create(w);
            mob.setPosition(p.getPos().add(0,0,1.8));w.spawnEntity(mob);
            d.attackEnd=0;d.energy(60);d.spirit(40);
            Arts.cast(p,s,0);
            for(int b=0;b<s.bolts.length;b++)if(s.bolts[b]!=null)for(int tick=0;tick<4;tick++)s.bolts[b].tick(p,s);
            ctx.assertTrue(mob.getHealth()<mob.getMaxHealth()&&d.attackEnd>Wuxia.clock(p),"sect hit "+sect);
            if(sect==4)ctx.assertTrue(mob.getStatusEffect(net.minecraft.entity.effect.StatusEffects.POISON).getAmplifier()==1,"venom synergy");
            System.out.println("SECT_OK "+sect+" "+(mob.getMaxHealth()-mob.getHealth()));
            java.util.Arrays.fill(s.bolts,null);mob.discard();
        }
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void fieldTraining(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Field"));
        p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(2,1,1)),0,0);
        var s=Wuxia.get(p);var d=s.data;
        for(int school=1;school<=4;school++){
            int id=school+9;
            d.school=school;d.books=(1L<<school)|(1L<<id);d.attackEnd=0;d.energy(60);
            p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,Gear.item(Wuxia.START[school]).getDefaultStack());
            ctx.assertTrue(d.equip(0,id),"equip school art");
            var mob=Actors.ENEMIES.get("bandit_warrior").create(w);
            mob.setPosition(p.getPos().add(0,0,1.8));w.spawnEntity(mob);
            Arts.cast(p,s,0);
            for(var b:s.bolts)if(b!=null)for(int tick=0;tick<4;tick++)b.tick(p,s);
            ctx.assertTrue(mob.getHealth()<mob.getMaxHealth()&&d.qi==60-Arts.get(id).cost(),"school art "+school);
            System.out.println("ART_OK "+id+" "+(mob.getMaxHealth()-mob.getHealth()));
            mob.discard();java.util.Arrays.fill(s.bolts,null);
        }
        for(int site=10;site<=12;site++){
            var altar=Relics.altar;
            var state=altar.getDefaultState().with(Relics.SCHOOL,site);
            altar.onUse(state,w,p.getBlockPos(),p,null);
            altar.onUse(state,w,p.getBlockPos(),p,null);
        }
        ctx.assertTrue(d.blessings==7&&d.spiritCap()==60&&d.spirit==60,"one boon per landscape");
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void fullMap(TestContext ctx){
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(ctx.getWorld(),new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Home"));
        var d=Wuxia.get(p).data;
        for(String k:Hint.POINTS)d.remember(k,Social.point(p));
        ctx.assertTrue(!Hint.request(p,0)&&!Hint.queue.containsKey(p.getUuid()),"no duplicate scroll search");
        for(int i=d.spots.size();i<64;i++)Social.execute(p,"sethome","h"+i);
        ctx.assertTrue(Social.execute(p,"homes","")==1&&Social.execute(p,"sethome","full")==0,"home limit");
        ctx.assertTrue(Social.execute(p,"delhome","missing")==0&&Social.execute(p,"sethome","h63")==1,"existing only");
        ctx.assertTrue(d.remember("back",Social.point(p))&&d.spots.size()==65,"reserved return");
        var regs=ctx.getWorld().getRegistryManager();
        ctx.assertTrue(Profile.read(d.writeNbt(new NbtCompound(),regs),regs).spots.size()==65,"return roundtrip");
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void trade(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Buyer"));
        p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(1,1,1)),0,0);
        var inv=p.getInventory();
        int total=0;
        for(int region=0;region<Market.TOWNS.length;region++)for(boolean forge:new boolean[]{false,true}){
            var npc=Actors.FRIENDS.get(forge?"blacksmith_npc":"wuxia_merchant_npc").create(w);
            npc.school=101+region;npc.setPosition(p.getPos().add(0,0,2));w.spawnEntity(npc);
            Market.open(p,npc,forge);
            var offers=Market.offers(region,forge);
            ctx.assertTrue(!Market.purchase(p,7)&&!Market.purchase(p,-1),"bad index");
            for(int i=0;i<offers.size();i++){
                var row=offers.get(i);
                var currency=Gear.item(row.currency());
                inv.clear();
                ctx.assertTrue(!Market.purchase(p,i),"insufficient funds");
                inv.setStack(1,new net.minecraft.item.ItemStack(currency,row.price()+1));
                npc.setPosition(p.getPos().add(0,0,8));
                ctx.assertTrue(!Market.purchase(p,i)&&inv.count(currency)==row.price()+1,"out of reach");
                npc.setPosition(p.getPos().add(0,0,2));
                ctx.assertTrue(Market.purchase(p,i)&&inv.count(currency)==1&&inv.count(Gear.item(row.item()))==1,row.item());
                total++;
            }
            npc.discard();
        }
        ctx.assertTrue(total==70,"regional price lists");
        System.out.println("TRADE_OK "+total);
        Wuxia.ONLINE.remove(p.getUuid());ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void wildChests(TestContext ctx){
        var w=ctx.getWorld();
        var params=new net.minecraft.loot.context.LootContextParameterSet.Builder(w)
            .add(net.minecraft.loot.context.LootContextParameters.ORIGIN,net.minecraft.util.math.Vec3d.ZERO)
            .build(net.minecraft.loot.context.LootContextTypes.CHEST);
        var names=new java.util.TreeSet<>(WildLoot.CAVES);
        names.addAll(WildLoot.WILD);names.add("village/village_plains_house");
        int totalBooks=0;
        for(String name:names){
            var key=RegistryKey.of(RegistryKeys.LOOT_TABLE,net.minecraft.util.Identifier.ofVanilla("chests/"+name));
            var loot=w.getServer().getReloadableRegistries().getLootTable(key);
            int pills=0,manuals=0,coins=0,vanilla=0;
            for(int seed=1;seed<=400;seed++){
                for(var stack:loot.generateLoot(params,(long)seed)){
                    var id=Registries.ITEM.getId(stack.getItem());
                    if(!id.getNamespace().equals("wuxia_rpg")){vanilla++;continue;}
                    switch(id.getPath()){
                        case "clear_mind_pill","immortal_elixir","dragon_blood_pill","immortal_pill"->pills++;
                        case "basic_qi_manual","martial_manual","step_swiftness_manual","snow_arc_manual","ember_wheel_manual",
                             "lion_roar_manual","jade_rain_manual","spring_breath_manual","iron_skin_manual","whirlwind_manual"->{
                            var m=stack.get(Manual.DATA);
                            ctx.assertTrue(m!=null&&m.art()==Manual.number(id.getPath()),"manual data "+id);
                            manuals++;totalBooks++;
                        }
                        case "copper_coin"->{coins++;ctx.assertTrue(stack.getCount()>=2&&stack.getCount()<=6,"coins");}
                        default->ctx.assertTrue(false,"unexpected loot "+id);
                    }
                }
            }
            System.out.println("CHEST_OK "+name+" "+pills+" "+manuals+" "+coins+" "+vanilla);
            boolean cave=WildLoot.CAVES.contains(name);
            ctx.assertTrue(vanilla>0,"vanilla items "+name);
            if(name.startsWith("village/"))ctx.assertTrue(pills+manuals+coins==0,"unmodified control");
            else ctx.assertTrue(Math.abs(pills-(cave?72:48))<35&&manuals<30&&Math.abs(coins-160)<50,name);
        }
        ctx.assertTrue(totalBooks>60&&totalBooks<190,"manual total "+totalBooks);
        ctx.complete();
    }
    private static void fly(net.minecraft.server.network.ServerPlayerEntity p,int ticks){
        var s=Wuxia.get(p);
        for(int t=0;t<ticks;t++)for(int b=0;b<s.bolts.length;b++)
            if(s.bolts[b]!=null&&!s.bolts[b].tick(p,s))s.bolts[b]=null;
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void thrown(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Throw"));
        p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(2,1,1)),0,0);
        var s=Wuxia.get(p);var d=s.data;
        d.school=4;d.books=16;d.energy(60);
        var dagger=(Gear)Gear.item("dagger");
        var star=(Gear)Gear.item("shuriken");
        p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,dagger.getDefaultStack());
        var mobs=new net.minecraft.entity.LivingEntity[3];
        for(int i=0;i<3;i++){
            var e=Actors.ENEMIES.get("bandit_warrior").create(w);
            e.setPosition(p.getPos().add(0,0,1+i*1.12));w.spawnEntity(e);mobs[i]=e;
        }
        Combat.cast(p,dagger.spec);fly(p,4);
        for(int i=0;i<3;i++){
            var e=mobs[i];float loss=e.getMaxHealth()-e.getHealth();
            ctx.assertTrue(i<2?loss>=9:loss==0,"pierce "+i+" "+loss);
            e.discard();
        }
        p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,star.getDefaultStack());
        d.attackEnd=0;
        Combat.cast(p,star.spec);
        ctx.assertTrue(java.util.Arrays.stream(s.bolts).filter(java.util.Objects::nonNull).count()==1,"untrained");
        java.util.Arrays.fill(s.bolts,null);
        var book=Manual.stack("whirlwind_manual",2);
        p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,book);
        book.use(w,p,net.minecraft.util.Hand.MAIN_HAND);
        ctx.assertTrue(d.equip(1,35)&&d.grade(35)==2,"shuriken art");
        var saved=Profile.read(d.writeNbt(new NbtCompound(),w.getRegistryManager()),w.getRegistryManager());
        ctx.assertTrue(saved.grade(35)==2&&Arts.at(saved.slots,1)==35,"slot persistence");
        var e=Actors.ENEMIES.get("bandit_warrior").create(w);
        e.setPosition(p.getPos().add(0,0,1.12));w.spawnEntity(e);
        p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,star.getDefaultStack());
        d.attackEnd=0;Combat.cast(p,star.spec);
        ctx.assertTrue(java.util.Arrays.stream(s.bolts).allMatch(java.util.Objects::nonNull),"fan");
        fly(p,12);
        float loss=e.getMaxHealth()-e.getHealth();
        ctx.assertTrue(loss>=4.5&&loss<=7.21,"overlap "+loss);
        ctx.assertTrue(!Combat.hit(p,e,star.spec,1,"test",Technique.shuriken.fx)&&e.getMaxHealth()-e.getHealth()==loss,"invulnerability");
        e.discard();
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void talismans(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Seals"));
        p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(2,1,1)),0,0);
        var s=Wuxia.get(p);var d=s.data;
        d.school=5;d.books=1L<<34;
        for(var type:TalismanType.values()){
            var g=(Gear)Gear.item(type.name().toLowerCase(java.util.Locale.ROOT)+"_talisman");
            var e=Actors.ENEMIES.get("bandit_warrior").create(w);
            e.setPosition(p.getPos().add(0,0,1.8));w.spawnEntity(e);
            p.setHealth(4);d.xp=0;d.spirit(40);d.attackEnd=0;
            p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,g.getDefaultStack());
            Combat.cast(p,g.spec);fly(p,4);
            ctx.assertTrue(s.seal!=null&&d.spirit==40-type.cost,"attach "+type);
            for(int i=1;i<type.delay;i++)ctx.assertTrue(s.seal.tick(p),"expired "+type);
            ctx.assertTrue(e.getHealth()==e.getMaxHealth()&&p.getHealth()==4,"premature "+type);
            ctx.assertTrue(s.seal.tick(p)==(type.pulses>1),"pulses "+type);
            float loss=e.getMaxHealth()-e.getHealth();
            if(type==TalismanType.HEALING){
                ctx.assertTrue(loss==0&&p.getHealth()==12&&p.getAbsorptionAmount()>=4,"heal and shield");
                var other=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Ally"));
                ctx.assertTrue(!TalismanType.ally(p,other),"nonmember");
                Social.parties.put(p.getUuid(),new java.util.LinkedHashSet<>(java.util.List.of(p.getUuid(),other.getUuid())));
                ctx.assertTrue(TalismanType.ally(p,other),"member");
                other.setHealth(3);s.seal.heal(p,other);
                ctx.assertTrue(other.getHealth()==11&&other.getAbsorptionAmount()>=4,"party shield");
                Social.leave(p.getUuid());
            }else{
                ctx.assertTrue(loss>=type.power-.01&&loss<=type.power*1.5+.01,"seal damage "+type+" "+loss);
                if(type==TalismanType.FIRE)ctx.assertTrue(e.isOnFire(),"flame");
                if(type==TalismanType.ICE)ctx.assertTrue(e.getFrozenTicks()>0,"freeze");
                if(type==TalismanType.LIGHTNING||type==TalismanType.BINDING)
                    ctx.assertTrue(e.hasStatusEffect(net.minecraft.entity.effect.StatusEffects.WEAKNESS)&&
                        e.hasStatusEffect(net.minecraft.entity.effect.StatusEffects.SLOWNESS),"status "+type);
            }
            System.out.println("SEAL_OK "+type+" "+loss+" "+p.getHealth());
            s.seal=null;e.discard();
        }
        var wall=p.getBlockPos().add(0,1,1);
        w.setBlockState(wall,net.minecraft.block.Blocks.STONE.getDefaultState());
        var e=Actors.ENEMIES.get("bandit_warrior").create(w);
        e.setPosition(p.getPos().add(0,0,2.8));w.spawnEntity(e);
        var seal=(Gear)Gear.item("fire_talisman");
        p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,seal.getDefaultStack());d.attackEnd=0;d.spirit(40);
        Combat.cast(p,seal.spec);fly(p,3);
        ctx.assertTrue(s.seal!=null,"wall attachment");
        for(int i=0;i<TalismanType.FIRE.delay;i++)s.seal.tick(p);
        ctx.assertTrue(e.getHealth()==e.getMaxHealth(),"damage behind wall");
        e.discard();s.seal=null;
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void directSeal(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Sealer"));
        p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(2,1,1)),0,0);
        var hand=net.minecraft.util.Hand.MAIN_HAND;
        var s=Wuxia.get(p);var d=s.data;
        var g=(Gear)Gear.item("binding_talisman");
        p.setStackInHand(hand,g.getDefaultStack());
        d.school=5;d.spirit(40);
        var mob=Actors.ENEMIES.get("bandit_warrior").create(w);
        mob.setAiDisabled(true);mob.setPosition(p.getPos().add(0,0,2.6));w.spawnEntity(mob);
        TalismanType.onBody(p,hand,mob);
        ctx.assertTrue(s.seal==null&&d.spirit==40,"locked school");
        d.books=1L<<34;
        p.setSneaking(true);
        ctx.assertTrue(TalismanType.onBody(p,hand,mob)==net.minecraft.util.ActionResult.PASS,"guard");
        p.setSneaking(false);
        TalismanType.onBody(p,net.minecraft.util.Hand.OFF_HAND,mob);
        ctx.assertTrue(s.seal==null,"offhand");
        mob.setPosition(p.getPos().add(0,0,7));
        TalismanType.onBody(p,hand,mob);
        ctx.assertTrue(s.seal==null&&d.spirit==40,"out of reach");
        mob.setPosition(p.getPos().add(0,0,2.6));
        var pos=p.getBlockPos().add(0,1,1);
        w.setBlockState(pos,net.minecraft.block.Blocks.STONE.getDefaultState());
        TalismanType.onBody(p,hand,mob);
        ctx.assertTrue(s.seal==null&&d.spirit==40,"target behind wall");
        var ray=w.raycast(new net.minecraft.world.RaycastContext(p.getEyePos(),pos.toCenterPos(),
            net.minecraft.world.RaycastContext.ShapeType.COLLIDER,net.minecraft.world.RaycastContext.FluidHandling.NONE,p));
        var forged=new net.minecraft.util.hit.BlockHitResult(ray.getPos(),ray.getSide().getOpposite(),pos,false);
        TalismanType.onBlock(p,hand,forged);
        ctx.assertTrue(s.seal==null&&d.spirit==40,"wrong face");
        TalismanType.onBlock(p,hand,ray);
        ctx.assertTrue(s.seal!=null&&d.spirit==26&&java.util.Arrays.stream(s.bolts).allMatch(java.util.Objects::isNull),"direct wall");
        var original=s.seal;
        Combat.cast(p,g.spec);TalismanType.onBlock(p,hand,ray);
        ctx.assertTrue(s.seal==original&&d.spirit==26&&java.util.Arrays.stream(s.bolts).allMatch(java.util.Objects::isNull),"shared cooldown");
        for(int t=0;t<4;t++)s.seal.tick(p);
        ctx.assertTrue(mob.getHealth()==mob.getMaxHealth(),"closed wall");
        w.setBlockState(pos,net.minecraft.block.Blocks.AIR.getDefaultState());
        s.seal=null;d.attackEnd=0;d.spirit(0);
        TalismanType.onBody(p,hand,mob);
        ctx.assertTrue(s.seal==null,"empty spirit");
        d.spirit(40);
        TalismanType.onBody(p,hand,mob);
        ctx.assertTrue(s.seal!=null&&d.spirit==26&&java.util.Arrays.stream(s.bolts).allMatch(java.util.Objects::isNull),"direct target");
        var marks=w.getEntitiesByClass(kr.wuxia.effect.MurimEffectEntity.class,mob.getBoundingBox().expand(.8),e->e.seal().isOf(g));
        ctx.assertTrue(!marks.isEmpty(),"paper model");
        var mark=marks.getFirst();double old=mark.getX();
        mob.setPosition(mob.getPos().add(1,0,0));mark.tick();
        ctx.assertTrue(Math.abs(mark.getX()-old-1)<.01,"paper follows target");
        for(int t=0;t<4;t++)s.seal.tick(p);
        ctx.assertTrue(mob.getHealth()<mob.getMaxHealth(),"binding damage");
        mob.discard();mark.tick();ctx.assertTrue(mark.isRemoved(),"anchor cleanup");
        s.seal=null;
        System.out.println("DIRECT_OK wall body tracking cooldown guard");
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void gradedManuals(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Reader"));
        var d=Wuxia.get(p).data;d.school=1;d.books=2;
        int[] percent={100,110,125,145,175};
        ctx.assertTrue(Profile.dashCost(0,0,0,4)==Profile.dashCost(0)&&
            Profile.dashCost(0,9<<12,0,4)==Profile.dashCost(0)-7,"equipped dash grade");
        for(int i=0;i<5;i++){
            var stack=Manual.stack("snow_arc_manual",i);
            var data=stack.encode(w.getRegistryManager());
            var loaded=net.minecraft.item.ItemStack.fromNbt(w.getRegistryManager(),data).orElseThrow();
            p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,loaded);
            loaded.use(w,p,net.minecraft.util.Hand.MAIN_HAND);
            ctx.assertTrue(d.grade(10)==i&&d.equip(0,10)&&Manual.power(d,10,100)==percent[i],"grade "+i);
        }
        var wrong=Manual.stack("snow_arc_manual",1);wrong.set(Manual.DATA,new Manual(11,4));
        ctx.assertTrue(!Manual.learn(p,(Gear)wrong.getItem(),wrong),"forged manual");
        var low=Manual.stack("snow_arc_manual",0);
        Manual.learn(p,(Gear)low.getItem(),low);
        var nbt=d.writeNbt(new NbtCompound(),w.getRegistryManager());
        var loaded=Profile.read(nbt,w.getRegistryManager());
        ctx.assertTrue(loaded.grade(10)==4&&Arts.at(loaded.slots,0)==10,"no downgrade");
        nbt.remove("grades");
        var old=Profile.read(nbt,w.getRegistryManager());
        ctx.assertTrue(old.grade(10)==0&&Arts.at(old.slots,0)==10,"legacy loadout");
        var kits=Practice.kits();
        var pages=new java.util.HashSet<Manual>();
        int weapons=0,pills=0;
        for(var kit:kits){
            var container=kit.get(net.minecraft.component.DataComponentTypes.CONTAINER);
            for(var stack:container.iterateNonEmpty()){
                if(stack.getItem() instanceof Gear g){
                    if(g.kind.equals("manual"))pages.add(stack.get(Manual.DATA));
                    if(g.spec!=null)weapons++;
                    if(g.kind.equals("pill"))pills++;
                }
            }
        }
        ctx.assertTrue(kits.size()==13&&weapons==41&&pills==11&&pages.size()==180,"contents "+weapons+" "+pills+" "+pages.size());
        var commands=w.getServer().getCommandManager();
        commands.executeWithPrefix(p.getCommandSource().withLevel(0),"murim testall");
        ctx.assertTrue(p.getInventory().main.stream().noneMatch(st->st.contains(net.minecraft.component.DataComponentTypes.CONTAINER)),"permission");
        commands.executeWithPrefix(p.getCommandSource().withLevel(2),"murim testall");
        ctx.assertTrue(p.getInventory().main.stream().filter(st->st.contains(net.minecraft.component.DataComponentTypes.CONTAINER)).count()==13,"operator grant");
        int filled=(int)p.getInventory().main.stream().filter(st->!st.isEmpty()).count();
        ctx.assertTrue(Practice.grant(p)==1&&Practice.grant(p)==0&&p.getInventory().main.stream().filter(st->!st.isEmpty()).count()==filled+13,"full inventory");
        System.out.println("MANUAL_OK "+pages.size()+" KITS "+kits.size());
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void crafting(TestContext ctx){
        var w=ctx.getWorld();
        String[] names={"wooden_sword","iron_wuxia_sword","broad_saber","traveler_staff","white_flower_spear",
            "iron_knuckle","flying_dart","thunder_talisman","ward_talisman","dagger","shuriken","fire_talisman",
            "ice_talisman","lightning_talisman","binding_talisman","detonation_talisman","healing_talisman"};
        String[] grids={"  P P ST ","  I I SL "," II IIS  ","  S S ST ","  I STS  ","NNNILI   ","  N N F  "," R CAC T "," G TAT R ",
            " I NS    "," N NIN N "," B TAT R "," W TAT R "," C TAT R "," E TAT R "," U TAT R "," H TAT R "};
        var ids="PSINTLFRACGBWEUH";
        var materials="oak_planks stick iron_ingot iron_nugget string leather feather redstone paper copper_ingot gold_nugget blaze_powder snowball ender_pearl gunpowder honeycomb".split(" ");
        for(int i=0;i<names.length;i++){
            var stacks=new java.util.ArrayList<net.minecraft.item.ItemStack>();
            for(char letter:grids[i].toCharArray()){
                stacks.add(letter==' '?net.minecraft.item.ItemStack.EMPTY:Registries.ITEM.get(
                    net.minecraft.util.Identifier.ofVanilla(materials[ids.indexOf(letter)])).getDefaultStack());
            }
            var input=net.minecraft.recipe.input.CraftingRecipeInput.create(3,3,stacks);
            var result=w.getRecipeManager().getFirstMatch(net.minecraft.recipe.RecipeType.CRAFTING,input,w).orElseThrow();
            ctx.assertTrue(result.id().equals(Wuxia.id(names[i]))&&result.value().craft(input,w.getRegistryManager()).isOf(Gear.item(names[i])),names[i]);
            System.out.println("CRAFT_OK "+names[i]);
        }
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void effectLifecycle(TestContext ctx){
        var world=ctx.getWorld();
        var here=ctx.getAbsolutePos(new BlockPos(2,1,2)).toCenterPos();
        var kinds=kr.wuxia.effect.MurimEffectType.values();
        var box=new net.minecraft.util.math.Box(here,here).expand(.5);
        for(var kind:kinds){
            ctx.assertTrue(kr.wuxia.effect.MurimEffectManager.spawn(kind,world,here,63,-12,1.25),kind.name());
            ctx.assertTrue(kind.form.cell>=0&&kind.form.cell<8&&kind.form.life>0,kind.name());
        }
        var entities=world.getEntitiesByClass(kr.wuxia.effect.MurimEffectEntity.class,box,e->true);
        ctx.assertTrue(entities.size()==kinds.length,"one instance per effect");
        for(var e:entities){
            ctx.assertTrue(!e.canHit()&&!e.isAttackable()&&!e.isCollidable()&&e.scale()==1.25f&&e.getYaw()==63&&e.getPitch()==-12,"noncombat effect");
            e.age=e.kind().form.life;
            e.tick();
            ctx.assertTrue(e.isRemoved(),"expiry "+e.kind());
        }
        ctx.assertTrue(!kr.wuxia.effect.MurimEffectManager.spawn(kinds[0],world,here,0,0,Double.NaN),"reject NaN");
        System.out.println("EFFECTS_OK "+kinds.length);
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void registries(TestContext ctx){
        var w=ctx.getWorld();
        for(String site:Hint.POINTS){
            ctx.assertTrue(w.getStructureTemplateManager().getTemplate(Wuxia.id(site)).isPresent(),site);
            ctx.assertTrue(w.getRegistryManager().get(RegistryKeys.STRUCTURE).containsId(Wuxia.id(site)),"worldgen "+site);
        }
        ctx.assertTrue(Gear.ALL.size()==137,"catalog");
        for(var type:Actors.FRIENDS.values()){
            var npc=type.create(w);ctx.assertTrue(npc!=null&&npc.getMaxHealth()==40,"npc");
        }
        for(var type:Actors.ENEMIES.values()){
            var mob=type.create(w);ctx.assertTrue(mob!=null&&mob.getAttributeValue(EntityAttributes.GENERIC_ATTACK_DAMAGE)>0,"enemy");
            if(mob.boss())ctx.assertTrue(mob.getMaxHealth()==250,"boss health");
        }
        ctx.complete();
    }
}
```

## src/clienttest/java/kr/wuxia/client/AssetCheck.java

```java
package kr.wuxia.client;

import kr.wuxia.Wuxia;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.registry.Registries;
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import kr.wuxia.Gear;
import java.util.*;
import net.minecraft.item.ArmorItem;

public final class AssetCheck implements ClientModInitializer {
    int ticks;
    boolean checked;
    static final class Display extends Screen {
        final ItemStack[][] sheets;
        int frames,page;
        static int category(ItemStack stack){
            if(Gear.style(stack)>0)return 0;
            if(stack.getItem() instanceof ArmorItem)return 1;
            String name=Registries.ITEM.getId(stack.getItem()).getPath();
            if(name.contains("manual") || name.equals("constitution_ticket") || name.endsWith("_talisman") || name.endsWith("_pendant")
                || name.endsWith("_block") || name.equals("spirit_bell") || name.equals("lightness_charm")
                || name.equals("selection_book") || name.equals("sect_compass") || name.equals("encounter_scroll"))return 2;
            return 3;
        }
        Display(){
            super(Text.literal("Wuxia"));
            sheets=new ItemStack[5][];
            sheets[0]=Registries.ITEM.stream().filter(i->Registries.ITEM.getId(i).getNamespace().equals("wuxia_rpg"))
                .map(ItemStack::new).sorted(Comparator.comparingInt(Display::category)).toArray(ItemStack[]::new);
            for(int k=1;k<=4;k++){
                int cat=k-1;
                sheets[k]=Arrays.stream(sheets[0]).filter(s->category(s)==cat).toArray(ItemStack[]::new);
                if(sheets[k].length>49)throw new AssertionError("too many items");
            }
        }
        @Override public void render(DrawContext d,int mouseX,int mouseY,float delta){
            d.fill(0,0,width,height,0xff11202b);
            if(page>=sheets.length)return;
            ItemStack[] pieces=sheets[page];
            int cols=page==0?12:7,rows=page==0?12:7;
            float s=Math.min((width-6f)/cols,(height-6f)/rows);
            for(int i=0;i<pieces.length;i++){
                var m=d.getMatrices();
                m.push();m.translate((width-cols*s)/2+s*(i%cols),(height-rows*s)/2+s*(i/cols),0);
                m.scale(s/20,s/20,1);
                d.fill(0,0,19,19,0xff253646);
                d.drawItem(pieces[i],2,2);m.pop();
            }
            if(++frames==6){
                d.draw();
                try(var pic=ScreenshotRecorder.takeScreenshot(client.getFramebuffer())){
                    pic.writeTo(java.nio.file.Path.of("catalog-"+page+".png"));
                }catch(java.io.IOException e){throw new AssertionError(e);}
                System.out.println("CATALOG_OK "+page+" "+pieces.length);
                frames=0;
                if(++page==sheets.length)client.setScreen(new Preview());
            }
        }
    }
    static final class Preview extends TrainingScreen {
        int frames;
        final kr.wuxia.Wire.Hud data=new kr.wuxia.Wire.Hud(86,135,108,1,1,0,0,10,10,0x3ffffL,10|(14<<6)|(17<<12),32,60,1,31,0);
        @Override public void tick(){update(data,18,26);}
        @Override public void render(DrawContext d,int mx,int my,float delta){
            super.render(d,mx,my,delta);
            if(++frames!=6)return;
            if(page==0&&(!buttons[0].active||!buttons[2].active||progress<=0))throw new AssertionError("training state");
            d.draw();
            try(var pic=ScreenshotRecorder.takeScreenshot(client.getFramebuffer())){
                pic.writeTo(java.nio.file.Path.of(page==0?"training.png":page==1?"arts.png":"traits.png"));
            }catch(java.io.IOException e){throw new AssertionError(e);}
            if(page!=3){frames=0;switchPage(page==0?1:3);return;}
            System.out.println("TRAINING_OK");client.scheduleStop();
        }
    }
    public void onInitializeClient(){
        ClientTickEvents.END_CLIENT_TICK.register(c->{
            if(++ticks>1200){c.scheduleStop();return;}
            if(checked||c.getOverlay()!=null||c.currentScreen==null||ticks<30)return;
            checked=true;
            for(var slot:new net.minecraft.entity.EquipmentSlot[]{net.minecraft.entity.EquipmentSlot.CHEST,
                    net.minecraft.entity.EquipmentSlot.LEGS,net.minecraft.entity.EquipmentSlot.HEAD,net.minecraft.entity.EquipmentSlot.FEET})
                for(String style:new String[]{"huashan_set","shaolin_set","tang_set","demonic_set","hermit_set","sect_robe","qianzhi_boots","qingfeng_boots"})
                    Clothes.bake(slot,style);
            var track=new MotionTrack();
            for(int i=1;i<=kr.wuxia.Wire.Motion.PRESS;i++){
                track.pose(i,.35f,true);
                if(!Float.isFinite(track.pitch)||track.weight<=0)throw new AssertionError("pose "+i);
                track.pose(i,1,true);
                if(i<10 && Math.abs(track.weight)>.0001f)throw new AssertionError("reset "+i);
            }
            for(int form:new int[]{1,2,3,4,5,13,14,15,31})for(int beat=0;beat<3;beat++){
                track.combo(form,beat,.47f,1.65f);
                if(!Float.isFinite(track.pitch+track.yaw+track.roll+track.twist)||track.weight<=0)throw new AssertionError("combo");
                track.combo(form,beat,1,1.65f);
                if(Math.abs(track.weight)>.0001f)throw new AssertionError("combo reset");
            }
            int count=0;
            for(var id:Registries.ITEM.getIds()){
                if(!id.getNamespace().equals("wuxia_rpg"))continue;
                var item=Registries.ITEM.get(id);
                if(c.getItemRenderer().getModels().getModel(item)==c.getBakedModelManager().getMissingModel())
                    throw new AssertionError("Missing model "+id);
                var quads=c.getItemRenderer().getModels().getModel(item).getQuads(null,null,net.minecraft.util.math.random.Random.create(2));
                if(quads.size()<48 || quads.stream().anyMatch(q->q.getSprite().getContents().getId().getPath().equals("missingno")))
                    throw new AssertionError("Missing geometry or texture "+id+" "+quads.size());
                count++;
            }
            for(String key:new String[]{"cut","hit","jade","dash"})
                if(c.getSoundManager().get(Wuxia.id(key))==null)throw new AssertionError("Missing sound "+key);
            if(count!=140)throw new AssertionError("models "+count);
            System.out.println("WUXIA_CLIENT_OK models="+count+" sounds=4");
            c.setScreen(new Display());
        });
    }
}
```

## src/field/java/kr/wuxia/Field.java

```java
package kr.wuxia;

import java.util.*;
import kr.wuxia.effect.*;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.*;
import net.minecraft.block.*;
import net.minecraft.network.*;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.server.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Hand;
import net.minecraft.util.math.*;
import net.minecraft.world.*;
import static kr.wuxia.Wuxia.*;

public final class Field implements ModInitializer {
    public record Slate(int index,String name) implements CustomPayload {
        public static final Id<Slate> ID=new Id<>(id("test_slate"));
        static final PacketCodec<RegistryByteBuf,Slate> CODEC=PacketCodec.of((v,b)->{
            b.writeInt(v.index);b.writeString(v.name);
        },b->new Slate(b.readInt(),b.readString()));
        public Id<Slate> getId(){return ID;}
    }
    public record Ready() implements CustomPayload {
        public static final Id<Ready> ID=new Id<>(id("test_ready"));
        public Id<Ready> getId(){return ID;}
    }
    private static final boolean gallery=Boolean.getBoolean("murim.gallery");
    private static final MurimEffectType[] FX=MurimEffectType.values();
    private static final boolean tour=Boolean.getBoolean("murim.tour");
    private final Set<String> ready=new HashSet<>();
    private final List<Gear> weapons=new ArrayList<>();
    private static final int[] ARTS={10,11,12,13,14,15,16,18,20,22,24,26,28,30,32,7};
    private final BlockPos[] altars=new BlockPos[4+Market.TOWNS.length];
    private int time=-1,index,until,site;
    private ServerPlayerEntity actor,viewer;
    private int y;
    private long warmup;
    private static void look(ServerPlayerEntity p,Vec3d eye,Vec3d focus){
        var d=focus.subtract(eye);
        float yaw=(float)Math.toDegrees(Math.atan2(-d.x,d.z)),pitch=(float)Math.toDegrees(Math.atan2(-d.y,d.horizontalLength()));
        p.teleport(p.getServerWorld(),eye.x,eye.y-1.62,eye.z,yaw,pitch);
    }
    private void stage(ServerWorld w){
        y=w.getTopY(Heightmap.Type.WORLD_SURFACE,0,0)+6;
        w.setTimeOfDay(1500);
        w.getGameRules().get(GameRules.DO_DAYLIGHT_CYCLE).set(false,w.getServer());
        w.setWeather(60000,0,false,false);
        actor.changeGameMode(GameMode.CREATIVE);viewer.changeGameMode(GameMode.SPECTATOR);
        for(int x=-12;x<=12;x++)for(int z=-10;z<=14;z++){
            double r=Math.hypot(x,z-1);
            boolean rim=x*x==144||z==-10||z==14;
            Block tile=r>5&&r<6?Blocks.POLISHED_BLACKSTONE_BRICKS:r<5?Blocks.SMOOTH_STONE:Blocks.SPRUCE_PLANKS;
            w.setBlockState(new BlockPos(x,y-1,z),tile.getDefaultState(),2);
            for(int h=0;h<=6;h++){
                Block b=Blocks.AIR;
                if(rim&&h==0)b=Blocks.DARK_OAK_FENCE;
                if(rim&&x%4==0&&(z-2)%4==0&&h<=2)b=h==2?Blocks.LANTERN:Blocks.STRIPPED_DARK_OAK_LOG;
                if(x==8&&z>=-7&&z<=9){
                    if(h<4)b=z%4==0?Blocks.STRIPPED_MANGROVE_LOG:h==0?Blocks.STONE_BRICKS:Blocks.SMOOTH_SANDSTONE;
                    if(h==4)b=Blocks.DEEPSLATE_TILE_SLAB;
                }
                for(int tree:new int[]{-6,8})if(x>=3){
                    if(x==6&&z==tree&&h<5)b=Blocks.CHERRY_LOG;
                    if(h>=3&&Math.abs(x-6)+Math.abs(z-tree)+Math.abs(h-4)<4)b=Blocks.CHERRY_LEAVES.getDefaultState().getBlock();
                }
                if(b!=Blocks.AIR||!w.isAir(new BlockPos(x,y+h,z)))
                    w.setBlockState(new BlockPos(x,y+h,z),b==Blocks.CHERRY_LEAVES?b.getDefaultState().with(LeavesBlock.PERSISTENT,true):b.getDefaultState(),2);
            }
        }
        actor.teleport(w,.5,y,.5,0,6);
        look(viewer,new Vec3d(-2.6,y+1.53,2.66),new Vec3d(.5,y+1.03,1.75));
        dummy=Actors.FRIENDS.get("training_dummy").create(w);
        dummy.refreshPositionAndAngles(.5,y,3.15,180,0);w.spawnEntity(dummy);
        for(var i:Gear.ALL.values())if(i instanceof Gear g&&g.spec!=null)weapons.add(g);
        if(weapons.size()!=41)throw new IllegalStateException("armory changed");
        System.out.println("ARENA "+y+" "+weapons.size());
    }
    private void slate(int i,String title){
        var card=new Slate(i,title);
        Wire.send(actor,card);if(viewer!=actor)Wire.send(viewer,card);
        System.out.println("TAKE "+i+" "+title+" "+System.currentTimeMillis());
    }
    private net.minecraft.entity.LivingEntity dummy,target;
    private int began;
    private float afterMelee;
    private void combat(int i){
        boolean arm=i<33||i>=49&&i<57||i>=63;
        int art=arm?0:i==57?35:i>=58?10:ARTS[i-33];
        int slot=art==35?1:0;
        int indexOfWeapon=i<33?i:i==69?37:i==70?40:i>=63?i-28:i-16;
        var g=arm?weapons.get(indexOfWeapon):(Gear)Gear.item(art==35?"shuriken":START[art==7?2:Math.max(1,Arts.get(art).school())]);
        var s=get(actor);var d=s.data;
        d.school=g.spec.type();d.sect=art>=16&&art<=33?Arts.sect(art):d.school==5?9:d.school;d.slots=0;
        d.books=(1L<<35)-1;d.xp=i<49?80:0;d.attackEnd=0;d.energy(d.cap());d.spirit(d.spiritCap());
        Arrays.fill(s.bolts,null);s.seal=null;
        actor.clearStatusEffects();actor.setHealth(i==56||i==68||i==70?6:art==14?10:actor.getMaxHealth());
        if(i>=49){
            var w=actor.getServerWorld();
            if(i==49){
                dummy.discard();
                w.getGameRules().get(GameRules.NATURAL_REGENERATION).set(false,w.getServer());
                actor.changeGameMode(GameMode.SURVIVAL);
            }
            actor.teleport(w,.5,y,.5,0,i==68?48:6);
            if(i==69)w.setBlockState(new BlockPos(0,y+1,3),Blocks.STONE_BRICKS.getDefaultState());
            if(i==70){
                w.setBlockState(new BlockPos(0,y+1,3),Blocks.AIR.getDefaultState());
                viewer.changeGameMode(GameMode.SURVIVAL);
                viewer.teleport(w,.5,y,3,180,12);
                viewer.setHealth(5);
                var group=new LinkedHashSet<>(List.of(actor.getUuid(),viewer.getUuid()));
                for(var id:group)Social.parties.put(id,group);
            }
            var mob=Actors.ENEMIES.get("bandit_warrior").create(w);
            mob.setAiDisabled(true);
            mob.getAttributeInstance(net.minecraft.entity.attribute.EntityAttributes.GENERIC_MAX_HEALTH).setBaseValue(300);
            mob.getAttributeInstance(net.minecraft.entity.attribute.EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE).setBaseValue(1);
            mob.setHealth(300);
            mob.refreshPositionAndAngles(i==69?1.7:i==70?6:.5,y,i==69?2.3:3,180,0);
            w.spawnEntity(mob);target=mob;afterMelee=300;began=time;
            if(art!=0){
                int grade=i==57?2:i-58;
                if(i==57||i==58)d.books&=~(1L<<art);
                var stack=Manual.stack(Arts.get(art).item(),grade);
                actor.setStackInHand(Hand.MAIN_HAND,stack);
                stack.use(w,actor,Hand.MAIN_HAND);
                if((d.books&(1L<<art))==0||d.grade(art)!=grade)throw new IllegalStateException("learn "+i);
            }
        }
        if(art>=10&&!d.equip(slot,art))throw new IllegalStateException("equip "+art);
        actor.setStackInHand(Hand.MAIN_HAND,g.getDefaultStack());s.dirty=true;
        slate(i,arm?g.key:art==7?"blood_flame_palm_manual":Arts.get(art).item());
    }
    private void measure(int i){
        float melee=300-afterMelee,skill=afterMelee-target.getHealth();
        System.out.println("HP_CHECK "+i+" "+melee+" "+skill+" "+actor.getHealth()+" "+actor.getAbsorptionAmount());
        if(i==70){
            System.out.println("ALLY_CHECK "+viewer.getHealth()+" "+viewer.getAbsorptionAmount());
            viewer.changeGameMode(GameMode.SPECTATOR);
            Social.leave(actor.getUuid());Social.leave(viewer.getUuid());
        }
        target.discard();target=null;
    }
    private BlockPos locate(ServerWorld w,int i){
        String name=Hint.POINTS[i==0?9:15+i];
        var key=id(name);
        var found=w.locateStructure(TagKey.of(RegistryKeys.STRUCTURE,key),BlockPos.ORIGIN,24,false);
        if(found==null)throw new IllegalStateException("not located "+name);
        var start=w.getChunk(found).getStructureStart(w.getRegistryManager().get(RegistryKeys.STRUCTURE).get(key));
        if(start==null||!start.hasChildren())throw new IllegalStateException("no start "+name+" "+found);
        var box=start.getBoundingBox();
        System.out.println("START "+name+" "+found+" "+box);
        if(i>=4){
            for(var pos:BlockPos.iterate(box.getMinX(),box.getMinY(),box.getMinZ(),box.getMaxX(),box.getMaxY(),box.getMaxZ())){
                if(w.getBlockState(pos).isOf(Blocks.LECTERN)){
                    System.out.println("NATURAL "+name+" "+w.getSeed()+" "+pos.toShortString());
                    return box.getCenter();
                }
            }
            throw new IllegalStateException("no village "+name);
        }
        for(var pos:BlockPos.iterate(box.getMinX(),box.getMinY(),box.getMinZ(),box.getMaxX(),box.getMaxY(),box.getMaxZ())){
            var state=w.getBlockState(pos);
            if(state.isOf(Relics.altar)&&state.get(Relics.SCHOOL)==9+i){
                if(i>0){
                    if(tour)actor.changeGameMode(GameMode.CREATIVE);
                    Relics.altar.onUse(state,w,pos,actor,null);
                    if(tour)actor.changeGameMode(GameMode.SPECTATOR);
                    if((get(actor).data.blessings&(1<<(i-1)))==0)throw new IllegalStateException("no boon");
                }
                System.out.println("NATURAL "+name+" "+w.getSeed()+" "+pos.toShortString()+" "+state+" boons="+get(actor).data.blessings);
                return pos.toImmutable();
            }
        }
        throw new IllegalStateException("missing altar "+name);
    }
    private void camera(int i,int t){
        var center=altars[i].toCenterPos();
        double a=.65+Math.clamp(t/84.,0,1)*1.5;
        double radius=i==3?3.8:i>=4?27:i==0?20:21;
        var eye=center.add(Math.cos(a)*radius,i==3?1.3:i>=4?20:i==0?11:10,Math.sin(a)*radius);
        look(viewer,eye,center.add(0,i==1||i==2?-5:1,0));
    }
    private void step(MinecraftServer server){
        if(ready.size()<(tour?1:2))return;
        ServerWorld w=server.getOverworld();
        if(++time==0){
            actor=server.getPlayerManager().getPlayer("Swordsman");
            viewer=server.getPlayerManager().getPlayer("Witness");
            if(gallery){
                viewer=actor;
                stage(w);
                look(viewer,new Vec3d(-2.8,y+2.25,5.55),new Vec3d(.5,y+.85,3.15));
            }else if(tour){
                viewer=actor;
                viewer.changeGameMode(GameMode.SPECTATOR);
                w.setTimeOfDay(1800);
                w.getGameRules().get(GameRules.DO_DAYLIGHT_CYCLE).set(false,w.getServer());
                w.setWeather(60000,0,false,false);
                index=71;
            }else{
                stage(w);
                if(Boolean.getBoolean("murim.focus"))index=49;
            }
            until=70;
        }
        if(target!=null&&index<=57&&time==began+36)afterMelee=target.getHealth();
        if(time<until)return;
        if(target!=null)measure(index-1);
        if(gallery){
            if(index==FX.length){
                slate(-2,"done");ready.clear();System.out.println("FIELD_DONE");return;
            }
            var kind=FX[index];
            boolean floor=switch(kind.form){case WAVE,PULSE,RISE,SEAL,AURA->true;default->false;};
            if(time==until)slate(200+index,kind.name());
            if(time==until+3){
                var pos=new Vec3d(.5,y+(floor?0:1.07),floor?3.15:3.68);
                if(!MurimEffectManager.spawn(kind,w,pos,45,0,floor?3.6:1.6))throw new IllegalStateException(kind.name());
            }
            if(time>=until+32){index++;until=time+1;}
            return;
        }
        if(index<71){
            combat(index);until=time+(index<33?65:index<49?41:index<57?100:index<63?48:76);index++;return;
        }
        if(!Boolean.getBoolean("murim.duel")&&site<altars.length){
            if(altars[site]==null){
                slate(-1,"loading");
                try{altars[site]=locate(w,site);}
                catch(IllegalStateException ex){
                    System.out.println("SITE_FAILED "+ex.getMessage());
                    site++;until=time+2;return;
                }
                camera(site,0);
                warmup=System.nanoTime()+18_000_000_000L;
                until=time+130;return;
            }
            if(System.nanoTime()<warmup){until=time+1;return;}
            int t=time-until;
            if(t==0&&site>=4){
                var traders=w.getEntitiesByClass(Actors.Friend.class,new Box(altars[site]).expand(20),f->f.school==101+site-4);
                System.out.println("TRADERS "+site+" "+traders.size());
                if(traders.size()!=2)System.out.println("SITE_FAILED village traders "+site);
            }
            if(t==0)slate(100+site,Hint.POINTS[site==0?9:15+site]);
            if(t<86){camera(site,t);return;}
            site++;until=time+1;return;
        }
        slate(-2,"done");ready.clear();System.out.println("FIELD_DONE");
    }
    @Override public void onInitialize(){
        PayloadTypeRegistry.playS2C().register(Slate.ID,Slate.CODEC);
        PayloadTypeRegistry.playC2S().register(Ready.ID,PacketCodec.unit(new Ready()));
        ServerPlayNetworking.registerGlobalReceiver(Ready.ID,(v,ctx)->{
            String name=ctx.player().getGameProfile().getName();
            if("Swordsman".equals(name)||"Witness".equals(name))ready.add(name);
            System.out.println("READY "+name);
        });
        ServerTickEvents.END_SERVER_TICK.register(this::step);
    }
}
```

## src/field/client/kr/wuxia/client/Film.java

```java
package kr.wuxia.client;

import kr.wuxia.Field;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.world.CreateWorldScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.util.Hand;
import java.nio.file.*;
import java.io.*;
import java.util.concurrent.*;

public final class Film implements ClientModInitializer {
    private static final boolean tour=Boolean.getBoolean("murim.tour");
    private static final boolean camera=Boolean.getBoolean("murim.camera");
    private static final Path dir=Path.of("frames");
    private static final ExecutorService io=Executors.newSingleThreadExecutor(r->{Thread t=new Thread(r);t.setDaemon(true);return t;});
    private static int index=-1,frame,tick,samples,received,kind,swings;
    private static long begin,lastFrame;
    private static boolean ready,creating,started;
    private static String previous="";
    private static void host(MinecraftClient client){
        if(client.getOverlay()!=null||started)return;
        if(!creating&&client.currentScreen instanceof TitleScreen title){
            creating=true;
            client.setScreen(new net.minecraft.client.gui.screen.world.SelectWorldScreen(title));
        }else if(creating&&client.currentScreen instanceof net.minecraft.client.gui.screen.world.SelectWorldScreen select){
            for(var element:select.children())if(element instanceof ButtonWidget button&&button.active&&button.getMessage().getString().equals(net.minecraft.text.Text.translatable("selectWorld.create").getString())){
                button.onPress();return;
            }
        }else if(creating&&client.currentScreen instanceof CreateWorldScreen screen){
            for(var element:screen.children()){
                if(element instanceof ButtonWidget button&&button.active&&button.getMessage().getString().equals(net.minecraft.text.Text.translatable("selectWorld.create").getString())){
                    screen.getWorldCreator().setSeed("20790401");
                    started=true;
                    button.onPress();
                    return;
                }
            }
        }
    }
    private static void listen(MinecraftClient client){
        var server=client.getServer();
        server.execute(()->{
            try{
                server.setOnlineMode(false);
                server.getNetworkIo().bind(java.net.InetAddress.getByName("127.0.0.1"),25586);
                System.out.println("LOOPBACK_READY");
            }catch(IOException ex){throw new UncheckedIOException(ex);}
        });
    }
    private static String shot="";
    private static final java.util.Set<String> rendered=new java.util.HashSet<>();
    public static void report(String text){
        if(index>=49&&text.contains("|"))System.out.println("ACTION "+index+" "+tick+" "+text.replaceAll("§.",""));
    }
    public static void effect(String type){
        if(index>=0&&rendered.add(index+" "+type))System.out.println("DRAW_FX "+index+" "+type);
    }
    public static void observe(int k,boolean render){
        if(index<0)return;
        if(render){
            if(received>0&&k==kind)samples++;
            else if(received==0)swings++;
        }else{
            received++;kind=k;
            System.out.println("CUE "+index+" "+k+" "+System.currentTimeMillis());
        }
    }
    private static void next(Field.Slate v){
        if(index>=0)System.out.println("RESULT "+index+" "+shot+" "+frame+" "+received+" "+kind+" "+samples+" "+swings+" "+(System.currentTimeMillis()-begin));
        index=v.index();shot=v.name();begin=System.currentTimeMillis();
        frame=tick=samples=received=kind=swings=0;
        System.out.println("SLATE "+index+" "+shot+" "+begin);
        if(index==-2){
            io.shutdown();
            try{io.awaitTermination(15,TimeUnit.SECONDS);}catch(InterruptedException e){Thread.currentThread().interrupt();}
            System.out.println("FILM_DONE");
            MinecraftClient.getInstance().scheduleStop();
        }
    }
    private static void capture(){
        long now=System.currentTimeMillis();
        if(index<0||now-lastFrame<31)return;
        lastFrame=now;
        var pic=ScreenshotRecorder.takeScreenshot(MinecraftClient.getInstance().getFramebuffer());
        var file=dir.resolve(index+"-"+(now-begin)+"-"+(frame++)+".png");
        io.execute(()->{
            try(pic){pic.writeTo(file);}
            catch(IOException ex){throw new UncheckedIOException(ex);}
        });
    }
    @Override public void onInitializeClient(){
        try{Files.createDirectories(dir);}catch(IOException ex){throw new UncheckedIOException(ex);}
        ClientPlayNetworking.registerGlobalReceiver(Field.Slate.ID,(v,c)->next(v));
        ClientTickEvents.END_CLIENT_TICK.register(c->{
            if(!ready){
                String screen=c.currentScreen==null?"play":c.currentScreen.getClass().getSimpleName();
                if(!previous.equals(screen)){System.out.println("SCREEN "+screen);previous=screen;}
                if(!camera)host(c);
            }
            if(c.world==null||c.player==null||c.getOverlay()!=null)return;
            if(!ready&&c.player.age>40&&c.currentScreen==null){
                if(!camera&&!tour)listen(c);
                c.options.hudHidden=camera||tour;
                ready=true;ClientPlayNetworking.send(new Field.Ready());
                System.out.println("FILM_READY "+c.player.getGameProfile().getName());
            }
            if(camera||index<0||index>=100)return;
            tick++;
            if(HitboxView.active()&&rendered.add("bounds "+index))System.out.println("BOUNDS "+index);
            boolean arm=index<33||index>=49&&index<57;
            if(tick==4&&(index==49||index==53||index==58))c.getNetworkHandler().sendChatCommand("murim hitbox on");
            if(tick==4&&(index==50||index==54||index==59))c.getNetworkHandler().sendChatCommand("murim hitbox off");
            if(arm&&(tick==10||tick==20||tick==30)){
                if(c.targetedEntity!=null)c.interactionManager.attackEntity(c.player,c.targetedEntity);
                c.player.swingHand(Hand.MAIN_HAND);
            }
            if(arm&&tick==41)WuxiaClient.send(18);
            if(index>=63&&tick==16){
                System.out.println("RIGHT_CLICK "+index+" "+c.crosshairTarget.getType());
                ((kr.wuxia.mixin.UseItemProbeMixin)c).wuxia$rightClick();
            }
            if(index<63&&!arm&&tick==11)WuxiaClient.send(index==48?15:index==57?17:16);
        });
        if(camera||tour)WorldRenderEvents.END.register(ctx->capture());
        else HudRenderCallback.EVENT.register((d,t)->{d.draw();capture();});
    }
}
```

## src/field/client/kr/wuxia/mixin/OverlayProbeMixin.java

```java
package kr.wuxia.mixin;

import kr.wuxia.client.Film;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
abstract class OverlayProbeMixin {
    @Inject(method="setOverlayMessage",at=@At("HEAD"))
    private void measured(Text text,boolean tinted,CallbackInfo ci){
        Film.report(text.getString());
    }
}
```

## src/field/client/kr/wuxia/mixin/UseItemProbeMixin.java

```java
package kr.wuxia.mixin;

import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(MinecraftClient.class)
public interface UseItemProbeMixin {
    @Invoker("doItemUse")
    void wuxia$rightClick();
}
```

## src/field/resources/wuxia_field.mixins.json

```json
{
  "required": true,
  "package": "kr.wuxia.mixin",
  "compatibilityLevel": "JAVA_21",
  "client": [
    "ProbeMixin",
    "EffectProbeMixin",
    "OverlayProbeMixin",
    "UseItemProbeMixin"
  ],
  "injectors": {
    "defaultRequire": 1
  }
}
```
