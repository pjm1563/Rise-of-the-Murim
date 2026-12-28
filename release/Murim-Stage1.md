# Rise of the Murim · 1단계 이펙트 코어

## 파일 분석

| 파일 | 확인 결과 |
|---|---|
| `catalog.tsv` · `Technique.java` | 전투 장비 33종, 문파 절기 9종. 무기별 색과 크기는 제공된 `WeaponFxPalette.java`와 일치 |
| `effect_atlas.png` | 256×128, 64×64 타일 8개. 참격·섬광·궤적·충돌·진법·충격파·파동·별빛 순서 |
| `effect_core.bbmodel` → `assets/wuxia_rpg/effect/core.json` | 원본 JSON과 동일. `core`와 `ring_x`의 치수, 각 면의 UV를 로딩할 때 읽음 |
| `model_glow.png` · `model_shard.png` | 32×32 발광 코어·파편 재질 |
| `MurimEffectManager` · `MurimEffectEntity` | 서버에서 생성하고 종류·크기·방향을 동기화. 충돌·저장 없이 수명 종료 시 제거 |
| `MurimEffectRenderer` | 1.21.1 렌더 버퍼 사용. 엔티티 위치를 행렬에 중복 적용하지 않고 월드 방향·카메라·지면 기준으로 렌더링 |
| `ArtEffects.java` | 기존 클라이언트 입자 루프 삭제. 시전 성공 시 서버에서 이펙트를 생성 |

`MurimEffectManager.spawn(type, level, pos, yaw, pitch, scale)`

## MurimEffectType 매핑

총 80개. 단검·수리검, 신규 부적 6종과 신규 영단은 이번 단계에서 시각 효과만 등록했다. 아이템 동작·등급·제작법과 바이옴은 다음 단계에 속한다.

| 종류 | 연결 대상 | 형태 | 칸 | RGB | 배율 |
|---|---|---|---:|---|---:|
| `ELIXIR_BLOOD` | 혈기 폭발 | BURST | 3 | `#FF183E` | 1 |
| `ELIXIR_BREAKTHROUGH` | 돌파 | RISE | 4 | `#E6A3FF` | 1 |
| `ELIXIR_FIRE` | 화염 승천 | RISE | 4 | `#FF8027` | 1 |
| `ELIXIR_ICE` | 한기 | AURA | 6 | `#60E7FF` | 1 |
| `ELIXIR_RECOVERY` | 회복 | AURA | 6 | `#64FFB3` | 1 |
| `SKILL_ARRAY` | 천뢰진 | SEAL | 4 | `#FFE75B` | 1 |
| `SKILL_BARRAGE` | 만천화우 | STAR | 7 | `#99FF46` | 1 |
| `SKILL_BLOSSOMS` | 매화난무 | ARC | 0 | `#FF90BE` | 1 |
| `SKILL_CENTRAL` | 중원 충격파 | WAVE | 5 | `#42F4BF` | 1 |
| `SKILL_CHIME` | 금강진 | WAVE | 5 | `#FFF570` | 1 |
| `SKILL_DEMON` | 마교 충격파 | WAVE | 5 | `#BD2158` | 1 |
| `SKILL_DRAGON` | 항룡장 | ARC | 0 | `#FFA230` | 1 |
| `SKILL_EMBER` | 홍련도륜 | WAVE | 5 | `#FF6534` | 1 |
| `SKILL_FOG` | 오독연무 | WAVE | 5 | `#C55CFF` | 1 |
| `SKILL_GLACIER` | 빙백검강 | ARC | 0 | `#26DBFF` | 1 |
| `SKILL_IRON` | 철포삼 | SEAL | 4 | `#FFC558` | 1 |
| `SKILL_MANUAL` | 비급 습득·기연 | SEAL | 4 | `#FFD075` | 1 |
| `SKILL_MEDITATE` | 운기조식 | AURA | 6 | `#94F5DD` | 1 |
| `SKILL_NORTH` | 빙원 충격파 | WAVE | 5 | `#74DFFF` | 1 |
| `SKILL_PALM` | 혈염장 | CORE | 7 | `#FF6527` | 1 |
| `SKILL_RAIN` | 취우독침 | NEEDLE | 2 | `#A1FF3C` | 1 |
| `SKILL_ROAR` | 사자후 | WAVE | 5 | `#FFE483` | 1 |
| `SKILL_SCYTHE` | 혈월참 | SWEEP | 0 | `#F52761` | 1 |
| `SKILL_SNOW` | 설화검결 | SWEEP | 0 | `#8BEAFF` | 1 |
| `SKILL_SPRING` | 회춘결 | AURA | 6 | `#81FFAC` | 1 |
| `SKILL_STEP` | 도약 | PULSE | 6 | `#D7FFF6` | 1 |
| `SKILL_TORNADO` | 선풍참 | SWEEP | 0 | `#C5FFF7` | 1 |
| `SKILL_VOLCANIC` | 화산 충격파 | WAVE | 5 | `#FF753E` | 1 |
| `SLASH_AZURE` | 청강검 · 청류 | ARC | 0 | `#59FAD4` | 1.04 |
| `SLASH_BLACK_MOON` | 흑월도 · 흑월 | SWEEP | 0 | `#E5CBFF` | 1.14 |
| `SLASH_BLOOD` | 혈마도 · 혈식 | SWEEP | 0 | `#FF3644` | 1.16 |
| `SLASH_CRITICAL` | 치명타 | HIT | 3 | `#FFA352` | 1 |
| `SLASH_DRAGON` | 도룡도 · 용염 | ARC | 0 | `#FFE891` | 1.18 |
| `SLASH_ECLIPSE` | 흑일언월도 · 일식 | SWEEP | 0 | `#FF5733` | 1.14 |
| `SLASH_FROST` | 현명철검 · 현명 | ARC | 0 | `#6BE3FF` | 1.08 |
| `SLASH_GAUNTLET` | 금강권갑 · 금강벽 | WAVE | 5 | `#61F9BD` | 0.96 |
| `SLASH_GLAIVE` | 청룡언월도 · 청룡 | SWEEP | 0 | `#86FCD6` | 1.12 |
| `SLASH_HEAVEN` | 의천검 · 천강 | ARC | 0 | `#78FFF6` | 1.16 |
| `SLASH_ICE_FIST` | 한빙권갑 · 빙혼 | HIT | 3 | `#64E3FF` | 0.92 |
| `SLASH_IRON` | 철검 · 철선 | ARC | 0 | `#E3BC7C` | 1.00 |
| `SLASH_KNUCKLE` | 철권갑 · 철산고 | HIT | 3 | `#D5E7EC` | 0.86 |
| `SLASH_MOON` | 월하빙검 · 빙월쌍섬 | ARC | 0 | `#8EFFF5` | 1.15 |
| `SLASH_NORMAL` | 일반 검기 | ARC | 0 | `#85FFF3` | 1 |
| `SLASH_OVERLORD` | 패왕대도 · 패왕 | SWEEP | 0 | `#FFDA77` | 1.20 |
| `SLASH_PLUM` | 매화검 · 매화삼련 | ARC | 0 | `#FFDCE9` | 1.02 |
| `SLASH_PURPLE` | 자하검 · 자하 | ARC | 0 | `#D599FF` | 1.08 |
| `SLASH_QINGGANG` | 청강검 · 청강일섬 | ARC | 0 | `#49F4CC` | 1.04 |
| `SLASH_SABER` | 대도 · 횡단 | SWEEP | 0 | `#FBD38B` | 1.12 |
| `SLASH_SHAOLIN` | 소림제마봉 · 복마 | SWEEP | 0 | `#FFF59C` | 1.02 |
| `SLASH_SPARK` | 적중·받아치기 | SPARK | 1 | `#FFF2AC` | 1 |
| `SLASH_SPEAR` | 백화창 · 백화 | NEEDLE | 2 | `#FFBCBE` | 1.02 |
| `SLASH_STAFF` | 행자봉 · 소풍 | SWEEP | 0 | `#FFE3AA` | 0.96 |
| `SLASH_STORM` | 풍뢰창 · 벽력 | NEEDLE | 2 | `#71F4FF` | 1.14 |
| `SLASH_SUN` | 적양환도 · 적양 | SWEEP | 0 | `#FFD969` | 1.20 |
| `SLASH_TIGER` | 백호권갑 · 호아 | ARC | 0 | `#FFF8AB` | 0.94 |
| `SLASH_VAJRA` | 금강권갑 · 금강쇄 | HIT | 3 | `#5BE0AA` | 0.90 |
| `SLASH_WOOD` | 목검 · 목엽 | ARC | 0 | `#EBC47D` | 0.92 |
| `TALISMAN_ATTACH` | 부착 발광 | MARK | 4 | `#FFFF9F` | 1 |
| `TALISMAN_BIND` | 속박부 | SEAL | 4 | `#B488FF` | 1 |
| `TALISMAN_DETONATE` | 기폭부 | SEAL | 4 | `#FF2456` | 1 |
| `TALISMAN_FIRE` | 화염부 | SEAL | 4 | `#FF6326` | 1 |
| `TALISMAN_FLIGHT` | 부적 비행 | CORE | 7 | `#FFE7A4` | 1 |
| `TALISMAN_HEAL` | 치유부 | SEAL | 4 | `#6AFFBD` | 1 |
| `TALISMAN_ICE` | 빙결부 | SEAL | 4 | `#61DEFF` | 1 |
| `TALISMAN_THUNDER` | 뇌전부 | SEAL | 4 | `#F6E14B` | 1 |
| `TALISMAN_THUNDER_BOLT` | 벽력부 · 뢰부 | CORE | 7 | `#FFD062` | 1.10 |
| `TALISMAN_WARD` | 호신부 · 호신결계 | SEAL | 4 | `#83FFD3` | 1.06 |
| `THROW_DAGGER` | 단검 투척 | NEEDLE | 2 | `#8DFCE8` | 1 |
| `THROW_DART` | 비표 · 비황 | NEEDLE | 2 | `#4BE8D2` | 0.78 |
| `THROW_FRAGMENT` | 파편 | SHARD | 3 | `#95EFFF` | 1 |
| `THROW_LOTUS` | 벽련비표 · 벽련 | STAR | 7 | `#EDFF9B` | 0.84 |
| `THROW_NET` | 천라지망침 · 천라 | NEEDLE | 2 | `#D590FF` | 0.76 |
| `THROW_PLUM` | 매화수리검 · 매화표 | STAR | 7 | `#FFBCD2` | 0.82 |
| `THROW_POISON` | 독침 · 독사 | NEEDLE | 2 | `#ACFF45` | 0.72 |
| `THROW_SHURIKEN` | 수리검 회전 | STAR | 7 | `#AAD6FF` | 1 |
| `TRAIL_DAGGER` | 단검 잔상 | STREAK | 2 | `#94FFF3` | 1 |
| `TRAIL_DASH` | 축지 | STREAK | 2 | `#F1FFF4` | 1 |
| `TRAIL_FROST` | 빙결 잔상 | STREAK | 2 | `#6FACFF` | 1 |
| `TRAIL_SHURIKEN` | 수리검 잔상 | STAR | 7 | `#D4A8FF` | 1 |
| `TRAIL_VENOM` | 독기 잔상 | STREAK | 2 | `#B1FF38` | 1 |

## src/main/java/kr/wuxia/effect/MurimEffectType.java

```java
package kr.wuxia.effect;

import static kr.wuxia.effect.MurimEffectType.Form.*;

public enum MurimEffectType {
    SLASH_WOOD(ARC,0xEBC47D,0.92F),
    SLASH_IRON(ARC,0xE3BC7C,1.00F),
    SLASH_PLUM(ARC,0xFFDCE9,1.02F),
    SLASH_AZURE(ARC,0x59FAD4,1.04F),
    SLASH_QINGGANG(ARC,0x49F4CC,1.04F),
    SLASH_FROST(ARC,0x6BE3FF,1.08F),
    SLASH_PURPLE(ARC,0xD599FF,1.08F),
    SLASH_HEAVEN(ARC,0x78FFF6,1.16F),
    SLASH_MOON(ARC,0x8EFFF5,1.15F),
    SLASH_SABER(SWEEP,0xFBD38B,1.12F),
    SLASH_BLACK_MOON(SWEEP,0xE5CBFF,1.14F),
    SLASH_BLOOD(SWEEP,0xFF3644,1.16F),
    SLASH_DRAGON(ARC,0xFFE891,1.18F),
    SLASH_OVERLORD(SWEEP,0xFFDA77,1.20F),
    SLASH_SUN(SWEEP,0xFFD969,1.20F),
    SLASH_STAFF(SWEEP,0xFFE3AA,0.96F),
    SLASH_SHAOLIN(SWEEP,0xFFF59C,1.02F),
    SLASH_SPEAR(NEEDLE,0xFFBCBE,1.02F),
    SLASH_GLAIVE(SWEEP,0x86FCD6,1.12F),
    SLASH_STORM(NEEDLE,0x71F4FF,1.14F),
    SLASH_ECLIPSE(SWEEP,0xFF5733,1.14F),
    THROW_DART(NEEDLE,0x4BE8D2,0.78F),
    THROW_POISON(NEEDLE,0xACFF45,0.72F),
    THROW_PLUM(STAR,0xFFBCD2,0.82F),
    THROW_NET(NEEDLE,0xD590FF,0.76F),
    THROW_LOTUS(STAR,0xEDFF9B,0.84F),
    SLASH_KNUCKLE(HIT,0xD5E7EC,0.86F),
    SLASH_VAJRA(HIT,0x5BE0AA,0.90F),
    SLASH_ICE_FIST(HIT,0x64E3FF,0.92F),
    SLASH_GAUNTLET(WAVE,0x61F9BD,0.96F),
    SLASH_TIGER(ARC,0xFFF8AB,0.94F),
    TALISMAN_WARD(SEAL,0x83FFD3,1.06F),
    TALISMAN_THUNDER_BOLT(CORE,0xFFD062,1.10F),
    SLASH_NORMAL(ARC,0x85FFF3,1f),
    SLASH_SPARK(SPARK,0xFFF2AC,1f),
    SLASH_CRITICAL(HIT,0xFFA352,1f),
    THROW_DAGGER(NEEDLE,0x8DFCE8,1f),
    THROW_SHURIKEN(STAR,0xAAD6FF,1f),
    THROW_FRAGMENT(SHARD,0x95EFFF,1f),
    TRAIL_DAGGER(STREAK,0x94FFF3,1f),
    TRAIL_SHURIKEN(STAR,0xD4A8FF,1f),
    TRAIL_DASH(STREAK,0xF1FFF4,1f),
    TRAIL_FROST(STREAK,0x6FACFF,1f),
    TRAIL_VENOM(STREAK,0xB1FF38,1f),
    TALISMAN_FLIGHT(CORE,0xFFE7A4,1f),
    TALISMAN_ATTACH(MARK,0xFFFF9F,1f),
    TALISMAN_FIRE(SEAL,0xFF6326,1f),
    TALISMAN_ICE(SEAL,0x61DEFF,1f),
    TALISMAN_THUNDER(SEAL,0xF6E14B,1f),
    TALISMAN_BIND(SEAL,0xB488FF,1f),
    TALISMAN_DETONATE(SEAL,0xFF2456,1f),
    TALISMAN_HEAL(SEAL,0x6AFFBD,1f),
    SKILL_MANUAL(SEAL,0xFFD075,1f),
    SKILL_MEDITATE(AURA,0x94F5DD,1f),
    SKILL_STEP(PULSE,0xD7FFF6,1f),
    SKILL_PALM(CORE,0xFF6527,1f),
    SKILL_SNOW(SWEEP,0x8BEAFF,1f),
    SKILL_EMBER(WAVE,0xFF6534,1f),
    SKILL_ROAR(WAVE,0xFFE483,1f),
    SKILL_RAIN(NEEDLE,0xA1FF3C,1f),
    SKILL_SPRING(AURA,0x81FFAC,1f),
    SKILL_IRON(SEAL,0xFFC558,1f),
    SKILL_BLOSSOMS(ARC,0xFF90BE,1f),
    SKILL_SCYTHE(SWEEP,0xF52761,1f),
    SKILL_CHIME(WAVE,0xFFF570,1f),
    SKILL_BARRAGE(STAR,0x99FF46,1f),
    SKILL_GLACIER(ARC,0x26DBFF,1f),
    SKILL_TORNADO(SWEEP,0xC5FFF7,1f),
    SKILL_DRAGON(ARC,0xFFA230,1f),
    SKILL_FOG(WAVE,0xC55CFF,1f),
    SKILL_ARRAY(SEAL,0xFFE75B,1f),
    SKILL_VOLCANIC(WAVE,0xFF753E,1f),
    SKILL_DEMON(WAVE,0xBD2158,1f),
    SKILL_NORTH(WAVE,0x74DFFF,1f),
    SKILL_CENTRAL(WAVE,0x42F4BF,1f),
    ELIXIR_RECOVERY(AURA,0x64FFB3,1f),
    ELIXIR_FIRE(RISE,0xFF8027,1f),
    ELIXIR_BLOOD(BURST,0xFF183E,1f),
    ELIXIR_ICE(AURA,0x60E7FF,1f),
    ELIXIR_BREAKTHROUGH(RISE,0xE6A3FF,1f);

    public enum Form {
        ARC(0,9,0.72f,1.36f,55), SWEEP(0,12,0.65f,1.75f,117),
        SPARK(1,7,0.36f,1.1f,87), HIT(3,8,0.4f,1.38f,128),
        NEEDLE(2,6,1f,0.68f,0), STAR(7,7,1.1f,0.58f,320),
        SHARD(3,8,0.8f,1.3f,118), STREAK(2,6,0.85f,0.24f,0),
        CORE(7,9,0.68f,1.18f,195), MARK(4,22,0.28f,1f,220),
        SEAL(4,28,0.5f,1f,154), WAVE(5,14,0.14f,1f,0),
        PULSE(6,12,0.24f,1f,125), AURA(6,24,0.64f,1f,240),
        RISE(4,26,0.6f,1.12f,290), BURST(3,15,0.2f,1.62f,145);
        public final int cell,life;
        public final float start,end,spin;
        Form(int cell,int life,float start,float end,float spin){
            this.cell=cell;this.life=life;this.start=start;this.end=end;this.spin=spin;
        }
    }

    private static final MurimEffectType[] TYPES=values();
    public final Form form;
    public final int rgb;
    public final float size;
    MurimEffectType(Form form,int rgb,float size){
        this.form=form;this.rgb=rgb;this.size=size;
    }
    public static MurimEffectType byId(int n){
        return n>=0&&n<TYPES.length?TYPES[n]:SLASH_NORMAL;
    }
}
```

## src/main/java/kr/wuxia/effect/MurimEffectEntity.java

```java
package kr.wuxia.effect;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.world.World;

public final class MurimEffectEntity extends Entity {
    private static final TrackedData<Integer> TYPE=DataTracker.registerData(MurimEffectEntity.class,TrackedDataHandlerRegistry.INTEGER);
    private static final TrackedData<Float> SCALE=DataTracker.registerData(MurimEffectEntity.class,TrackedDataHandlerRegistry.FLOAT);

    public MurimEffectEntity(EntityType<? extends MurimEffectEntity> type,World world){
        super(type,world);
        noClip=true;
        setSilent(true);
        setNoGravity(true);
    }

    @Override protected void initDataTracker(DataTracker.Builder b){
        b.add(TYPE,0);
        b.add(SCALE,1f);
    }
    void configure(MurimEffectType kind,float scale){
        dataTracker.set(TYPE,kind.ordinal());
        dataTracker.set(SCALE,scale);
    }
    public MurimEffectType kind(){return MurimEffectType.byId(dataTracker.get(TYPE));}
    public float scale(){return dataTracker.get(SCALE);}
    public float progress(float delta){return Math.clamp((age+delta)/kind().form.life,0f,1f);}
    @Override public void tick(){
        if(age>=kind().form.life)discard();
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
        if(!(level instanceof ServerWorld world)||type==null||pos==null||!Double.isFinite(pos.lengthSquared())
            ||!Float.isFinite(yaw)||!Float.isFinite(pitch)||!Double.isFinite(scale)||scale<=0)return false;
        var entity=new MurimEffectEntity(ENTITY,world);
        entity.configure(type,Math.clamp((float)scale,.025f,24f));
        entity.refreshPositionAndAngles(pos.x,pos.y,pos.z,yaw,pitch);
        return world.spawnEntity(entity);
    }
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
        ModSounds.init(); MurimEffectManager.register(); Gear.register(); WildLoot.register(); Relics.register(); Gear.registerGroup(); Actors.register(); SectStructure.register(); Wire.register();
        CommandRegistrationCallback.EVENT.register((dispatcher,access,env)->Social.register(dispatcher));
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
                var p=list.get(i);if(p.isAlive())get(p).step(p,now);
            }
            if(now%3==0)Hint.pump(server);
            if(now%20==0)Social.expire(now);
        });
        ServerLifecycleEvents.SERVER_STOPPED.register(server->{ONLINE.clear();Social.reset();Hint.reset();});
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
    fog("오독연무",0,180,0,4.5,SKILL_FOG,Effect.FOG);

    enum Effect {PLAIN,PIERCE,PUSH,WEAK,FROST,BURN,DRAIN,LAUNCH,DART,POISON,SNARE,VENOM,ICE,FOG}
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
        if(!Combat.hit(p,target,spec,power))return false;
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
    private double remaining;
    private boolean dead;
    Bolt(ServerPlayerEntity p,Gear.Spec spec){
        this(p,spec,0,null,spec.power(),new Volley());
    }
    Bolt(ServerPlayerEntity p,Gear.Spec spec,float yawOffset,Technique technique,float power,Volley volley){
        this.volley=volley;
        this.spec=spec;this.technique=technique;this.power=power;
        remaining=technique==null?48:technique.range;
        pos=last=p.getEyePos();
        velocity=p.getRotationVec(1).rotateY(yawOffset).multiply(technique!=null?technique.speed:spec.type()==4?1.35:.85);
        maxHits=technique!=null&&(technique.effect==Technique.Effect.PIERCE||technique.effect==Technique.Effect.ICE)?3:
            spec.type()==4||spec==Combat.PALM?1:Math.min(3,1+Wuxia.get(p).data.rank()/2);
    }
    @Override public boolean test(Entity e){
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
        while(count<maxHits){
            var hit=ProjectileUtil.getEntityCollision(world,owner,pos,end,bounds,this,.18f);
            if(hit==null)break;
            LivingEntity target=(LivingEntity)hit.getEntity();volley.targets[volley.size++]=target.getId();count++;
            if(technique!=null)technique.strike(owner,target,spec,power);
            else if(Combat.hit(owner,target,spec,power)){
                if(spec.type()==4 && (spec==Arts.NEEDLE||owner.getRandom().nextFloat()<(s.data.sect==4?.55f:.35f)))
                    target.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON,s.data.sect==8?120:60,s.data.passive()==23?1:0,false,false,true));
            }
            if(count>=maxHits)return discard();
        }
        if(wall.getType()!=HitResult.Type.MISS||remaining<=0)return discard();
        pos=end;
        if(last.squaredDistanceTo(pos)>=1){
            MurimEffectType type=technique!=null?technique.fx:spec==Arts.NEEDLE?SKILL_RAIN:spec==Combat.PALM?SKILL_PALM:spec.cold()?SLASH_FROST:SLASH_NORMAL;
            float yaw=(float)Math.toDegrees(Math.atan2(-velocity.x,velocity.z));
            float pitch=(float)Math.toDegrees(Math.atan2(-velocity.y,velocity.horizontalLength()));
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
    static void cast(ServerPlayerEntity p,Gear.Spec spec){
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
            s.bolts[slot]=new Bolt(p,spec);
            p.setHealth(p.getHealth()-2);
        }else{
            if(!(p.getMainHandStack().getItem() instanceof Gear weapon)||weapon.spec!=spec)return;
            float power=spec.type()==3?spec.power()+4:spec.power();
            if(!weapon.technique.launch(p,spec,power))return;
        }
        if(spec.type()==5)d.spirit(d.spirit-cost);else d.energy(d.qi-cost);
        d.attackEnd=clock(p)+(spec.type()==3?60:spec.cool());s.dirty=true;
        Wire.cue(p,palm?Wire.Motion.PALM:Gear.form(p.getMainHandStack()));
        if(palm)MurimEffectManager.spawn(SKILL_PALM,p.getWorld(),p.getEyePos().add(p.getRotationVec(1)),p.getYaw(),p.getPitch(),1.1);
        else if(p.getMainHandStack().getItem() instanceof Gear g&&g.technique.shots>0)
            MurimEffectManager.spawn(g.technique.fx,p.getWorld(),p.getEyePos().add(p.getRotationVec(1).multiply(1.25)),p.getYaw(),p.getPitch(),1.12);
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
    static boolean hit(ServerPlayerEntity p,LivingEntity target,Gear.Spec spec,float base){
        if(target instanceof ServerPlayerEntity other && Social.allies(p,other))return false;
        base+=conditionBonus(get(p).data,target);
        boolean critical=crit(p,spec);
        float damage=power(p,spec,base,critical);
        if(!target.damage(p.getDamageSources().playerAttack(p),damage))return false;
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
        msg(p,(crit?"§6✦ 치명타 ":"§f피해 ")+Math.round(damage*10)/10f+(spec.cold()?" §b한기":""));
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
        if(fly||cliff)p.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOW_FALLING,fly?120:50,0,false,false,true));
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
    public static Art get(int id){return id>=8&&id<=33?LIST[id-8]:null;}
    static int bookId(String key){
        for(int i=0;i<LIST.length;i++)if(LIST[i].item.equals(key))return i+8;
        return 0;
    }
    public static int at(int slots,int slot){return (slots>>(slot*6))&63;}
    public static boolean matches(int id,int school){
        Art a=get(id);
        return a!=null&&school>=1&&school<=5&&(a.school==0||a.school==school);
    }
    public static int sect(int id){return id<16?0:(id-14)/2;}
    public static boolean passive(int id){return id==8||id==9||(id>=16&&(id&1)==1);}
    public static int foundation(int school){return school==5?34:school;}
    public static boolean unlocked(int id,int school,int membership,long books){
        return matches(id,school)&&(id<16||membership==sect(id))&&(books&(1L<<id))!=0&&(get(id).school==0||(books&(1L<<foundation(school)))!=0);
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
        if(id>=16){
            int i=sect(id)-1;
            Gear weapon=(Gear)p.getMainHandStack().getItem();
            if(!SECT_ATTACKS[i].launch(p,weapon.spec,DAMAGE[i]))return;
        }else switch(a.cue){
            case RAIN -> {
                for(var bolt:s.bolts)if(bolt!=null){msg(p,"§e발사한 암기가 날아가고 있습니다.");return;}
                var volley=new Bolt.Volley();
                for(int i=0;i<3;i++)s.bolts[i]=new Bolt(p,NEEDLE,(i-1)*.21f,null,NEEDLE.power(),volley);
            }
            case SPRING -> {
                if(p.getHealth()>=p.getMaxHealth()&&!p.hasStatusEffect(StatusEffects.POISON)){
                    msg(p,"§a회복이 필요하지 않습니다.");return;
                }
                p.heal(6);p.removeStatusEffect(StatusEffects.POISON);
            }
            case IRON -> p.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE,120,1,false,false,true));
            case SNOW,EMBER,ROAR -> sweep(p,a.cue);
            default -> {return;}
        }
        if(a.school==5)d.spirit(d.spirit-a.cost);else d.energy(d.qi-a.cost);
        d.attackEnd=clock(p)+a.cooldown;
        s.meditating=false;s.dirty=true;
        MurimEffectType fx=switch(a.cue){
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
        super(settings(spec,k));key=k;this.kind=kind;this.spec=spec;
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
        if(g.key.equals("lotus_dart")||g.key.equals("plum_shuriken"))return Wire.Motion.STAR;
        return style(stack);
    }

    public static float grip(ItemStack stack){
        if(!(stack.getItem() instanceof Gear g)||g.technique==null)return 0;
        return switch(g.technique){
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
                entries.add(Relics.altar);entries.add(Relics.seal);entries.add(Relics.furnace);
            }).build();
        Registry.register(Registries.ITEM_GROUP,id("armory"),group);
    }
    @Override public void appendTooltip(ItemStack stack,TooltipContext c,List<Text> lines,TooltipType type){
        if(spec!=null)lines.add(Text.literal("§6치명타 "+Math.round(100*spec.chance)+"% × "+spec.mult+
            (spec.cost>0?(spec.type==5?"  §d영력 ":"  §b내공 ")+spec.cost+" · "+(spec.cool/20f)+"초":"  §e3연타 충격")));
        if(!kind.equals("material"))lines.add(Text.translatable("tip.wuxia_rpg."+key));
        if(spec!=null)lines.add(Text.literal("§b"+technique.title+" · "+(technique.shots==0?"범위":technique.shots+"갈래")+
            " "+technique.range+"칸"+(spec.type==3?" · 내공 12 · 3초":"")));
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
            int n=switch(key){
                case "plum_sword_art_manual"->1;case "black_moon_slash_manual"->2;
                case "vajra_fist_manual"->3;case "heaven_mountain_dart_manual"->4;
                case "tread_snow_no_trace_manual"->5;case "sword_flight_manual"->6;
                case "blood_flame_palm_manual"->7;case "basic_qi_manual"->8;
                case "step_swiftness_manual"->9;case "martial_manual"->Arts.foundation(d.school);case "tao_manual"->34;
                default->Arts.bookId(key);
            };
            if(n==0)return;
            if(n==34&&d.school!=5)return;
            if(n>=16&&n<=33&&Arts.sect(n)!=d.sect){msg(p,"§e"+SECTS[Arts.sect(n)]+" 전용 비급입니다.");return;}
            if((n<=4 && d.school!=n)||(n>=10 && n!=34 && !Arts.matches(n,d.school))){msg(p,"§c다른 계열의 비급입니다.");return;}
            long bit=1L<<n;
            if((d.books&bit)!=0){d.gain(4);msg(p,"§b숙련 +4");}
            else {
                d.books|=bit;
                msg(p,n>=8&&n!=34?"§6✦ 비급 습득 · K에서 장착하세요.":"§6✦ 무공을 익혔습니다.");
            }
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
            Combat.success(p,target,s.melee,s.critical,spec);
        }
        return true;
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

## src/main/java/kr/wuxia/Relics.java

```java
package kr.wuxia;

import kr.wuxia.effect.MurimEffectManager;
import static kr.wuxia.effect.MurimEffectType.*;

import net.minecraft.block.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.registry.*;
import net.minecraft.util.*;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import static kr.wuxia.Wuxia.*;

public final class Relics extends Block {
    static final IntProperty SCHOOL=IntProperty.of("school",0,12);
    static Relics altar,seal,furnace;
    Relics(float strength){super(Settings.create().strength(strength,3600000).nonOpaque());}
    @Override protected void appendProperties(StateManager.Builder<Block,BlockState> b){b.add(SCHOOL);}
    static Relics add(String name,float strength){
        var b=Registry.register(Registries.BLOCK,id(name),new Relics(strength));
        Registry.register(Registries.ITEM,id(name),new BlockItem(b,new Item.Settings()));return b;
    }
    static void register(){
        altar=add("sect_altar_block",-1);seal=add("sealed_stone_block",-1);furnace=add("alchemy_furnace_block",3);
    }
    @Override protected ActionResult onUse(BlockState state,World w,BlockPos pos,PlayerEntity user,BlockHitResult hit){
        if(!(user instanceof ServerPlayerEntity p)||p.isSpectator())return ActionResult.SUCCESS;
        var held=p.getMainHandStack();
        if(this==altar){
            int site=state.get(SCHOOL);
            if(site<=9)enter(p,site,pos);
            else{
                var session=get(p);var d=session.data;
                int bit=1<<(site-10);
                if((d.blessings&bit)!=0){msg(p,"§7이미 깨달음을 얻은 비석입니다.");return ActionResult.SUCCESS;}
                d.blessings|=bit;d.markDirty();session.dirty=true;
                if(site==10)d.spirit(d.spiritCap());
                mark(p,Hint.POINTS[site+6],pos);
                MurimEffectManager.spawn(SKILL_MANUAL,p.getWorld(),p.getPos(),0,0,2.6);
                msg(p,"§6깨달음 · "+switch(site){case 10->"영맥 개방 · 최대 영력 +20";
                    case 11->"낙엽보 · 공중 도약 후 느린 낙하";default->"일주천 · 초당 내공 +1";});
            }
        }
        if(this==seal){
            if(!held.isOf(Gear.item("seal_talisman"))){msg(p,"§c봉인 해제 부적이 필요합니다.");return ActionResult.FAIL;}
            if(!get(p).data.hasSpace("봉인 해제")){msg(p,"§e먼저 지도에 빈 공간을 확보하세요.");return ActionResult.FAIL;}
            if(w.removeBlock(pos,false)){
                held.decrementUnlessCreative(1,p);give(p,"faction_token");mark(p,"봉인 해제",pos);
                MurimEffectManager.spawn(THROW_FRAGMENT,p.getWorld(),pos.toCenterPos(),0,0,1.3);
            }
        }
        if(this==furnace){
            if(held.isOf(Items.HONEY_BOTTLE)){held.decrementUnlessCreative(1,p);give(p,"wound_ointment");}
            else if(held.isOf(Items.AMETHYST_SHARD)){held.decrementUnlessCreative(1,p);give(p,"clear_mind_pill");}
            else if(held.isOf(Gear.item("thousand_year_lingzhi")) && Social.pay(p,"blood_lotus",1)){
                held.decrementUnlessCreative(1,p);give(p,"immortal_pill");
            }else {msg(p,"§6꿀병 → 금창약 · 자수정 → 청심환 · 영지와 혈련 → 선단");return ActionResult.SUCCESS;}
            MurimEffectManager.spawn(ELIXIR_FIRE,p.getWorld(),pos.up().toCenterPos(),0,0,1.1);
        }
        get(p).sound.play(p,pos.toCenterPos(),ModSounds.JADE,1);
        return ActionResult.SUCCESS;
    }
}
```

## src/main/java/kr/wuxia/Actors.java

```java
package kr.wuxia;

import kr.wuxia.effect.MurimEffectManager;
import static kr.wuxia.effect.MurimEffectType.*;

import java.util.*;
import net.fabricmc.fabric.api.biome.v1.*;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.boss.*;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.*;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.*;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.util.math.*;
import net.minecraft.world.*;
import static kr.wuxia.Wuxia.*;
import static net.minecraft.entity.attribute.EntityAttributes.*;

public final class Actors {
    public static final Map<String,EntityType<Friend>> FRIENDS=new LinkedHashMap<>();
    public static final Map<String,EntityType<Enemy>> ENEMIES=new LinkedHashMap<>();
    static void register(){
        for(String k:new String[]{"sect_master_npc","wuxia_merchant_npc","blacksmith_npc","training_dummy"}){
            EntityType<Friend> type=EntityType.Builder.<Friend>create(Friend::new,SpawnGroup.MISC).dimensions(.6f,1.9f).maxTrackingRange(6).build();
            FRIENDS.put(k,Registry.register(Registries.ENTITY_TYPE,id(k),type));
            FabricDefaultAttributeRegistry.register(type,MobEntity.createMobAttributes().add(GENERIC_MAX_HEALTH,40)
                .add(GENERIC_ATTACK_DAMAGE,0).add(GENERIC_MOVEMENT_SPEED,0).add(GENERIC_FOLLOW_RANGE,12).add(GENERIC_KNOCKBACK_RESISTANCE,1));
        }
        enemy("bandit_warrior",24,4,.25,8,3);enemy("demonic_footman",36,6,.29,6,2);
        enemy("rogue_assassin",28,5,.28,5,2);enemy("tomb_guardian",45,7,.19,0,1);
        enemy("frost_beast",32,5,.31,6,3);enemy("boss_demonic_leader",250,10,.26,0,1);
    }
    static void enemy(String k,int hp,int atk,double speed,int weight,int group){
        EntityType<Enemy> type=EntityType.Builder.<Enemy>create(Enemy::new,SpawnGroup.MONSTER).dimensions(.65f,1.95f)
            .maxTrackingRange(8).build();
        ENEMIES.put(k,Registry.register(Registries.ENTITY_TYPE,id(k),type));
        var a=HostileEntity.createHostileAttributes().add(GENERIC_MAX_HEALTH,hp).add(GENERIC_ATTACK_DAMAGE,atk)
            .add(GENERIC_MOVEMENT_SPEED,speed).add(GENERIC_FOLLOW_RANGE,28);
        if(k.equals("tomb_guardian"))a.add(GENERIC_ARMOR,10).add(GENERIC_KNOCKBACK_RESISTANCE,.85);
        FabricDefaultAttributeRegistry.register(type,a);
        if(weight>0){
            SpawnRestriction.register(type,SpawnLocationTypes.ON_GROUND,Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,HostileEntity::canSpawnInDark);
            BiomeModifications.addSpawn(BiomeSelectors.tag(TagKey.of(RegistryKeys.BIOME,id("spawns/"+k))),SpawnGroup.MONSTER,type,weight,1,group);
        }
    }
    public static final class Friend extends PathAwareEntity {
        int school;long lastTraining;
        public Friend(EntityType<? extends Friend> type,World w){super(type,w);setPersistent();setAiDisabled(true);}
        public boolean dummy(){return getType()==FRIENDS.get("training_dummy");}
        @Override public boolean isPushable(){return false;}
        @Override public boolean damage(DamageSource src,float amount){
            if(dummy()&&src.getAttacker() instanceof ServerPlayerEntity p){
                msg(p,"§e목인 피해 "+Math.round(amount*10)/10f);
                if(clock(p)>=lastTraining){get(p).data.gain(1);lastTraining=clock(p)+30;}
                return true;
            }
            return false;
        }
        @Override public void writeCustomDataToNbt(NbtCompound n){super.writeCustomDataToNbt(n);n.putInt("School",school);}
        @Override public void readCustomDataFromNbt(NbtCompound n){super.readCustomDataFromNbt(n);school=n.getInt("School");}
        @Override protected ActionResult interactMob(PlayerEntity user,Hand hand){
            if(user instanceof ServerPlayerEntity p && hand==Hand.MAIN_HAND && !p.isSpectator()){
                if(dummy())msg(p,"§e무기로 타격해 피해량과 숙련도를 확인하세요.");
                else if(getType()==FRIENDS.get("sect_master_npc")){
                    if(school>0&&school<=9&&get(p).data.sect==school&&p.isSneaking()){
                        var d=get(p).data;
                        for(int id=14+2*school;id<=15+2*school;id++){
                            var manual=Arts.get(id).item();
                            if((d.books&(1L<<id))==0&&!p.getInventory().contains(Gear.item(manual).getDefaultStack()))give(p,manual);
                        }
                    }else if(get(p).data.sect!=0)msg(p,"§6"+SECTS[get(p).data.sect]+" · 수련과 토벌로 다음 경지에 도전하세요.");
                    else enter(p,school,getBlockPos());
                }else Social.shop(p,this,getType()==FRIENDS.get("blacksmith_npc"));
            }
            return ActionResult.SUCCESS;
        }
    }
    public static final class Enemy extends HostileEntity {
        private ServerBossBar bar;
        private int next,retreat;
        private boolean phase;
        private final SoundHelper sounds=new SoundHelper();
        public Enemy(EntityType<? extends Enemy> type,World w){
            super(type,w);
            if(boss())bar=new ServerBossBar(getName(),BossBar.Color.RED,BossBar.Style.NOTCHED_10);
        }
        boolean is(String key){return getType()==ENEMIES.get(key);}
        boolean boss(){return is("boss_demonic_leader");}
        @Override protected void initGoals(){
            goalSelector.add(1,new SwimGoal(this));
            goalSelector.add(2,new MeleeAttackGoal(this,1.08,false));
            goalSelector.add(5,new WanderAroundFarGoal(this,.75));
            targetSelector.add(1,new ActiveTargetGoal<>(this,PlayerEntity.class,true));
        }
        @Override public void onStartedTrackingBy(ServerPlayerEntity p){super.onStartedTrackingBy(p);if(bar!=null)bar.addPlayer(p);}
        @Override public void onStoppedTrackingBy(ServerPlayerEntity p){super.onStoppedTrackingBy(p);if(bar!=null)bar.removePlayer(p);}
        @Override public void writeCustomDataToNbt(NbtCompound n){super.writeCustomDataToNbt(n);if(phase)n.putBoolean("Phase2",true);}
        @Override public void readCustomDataFromNbt(NbtCompound n){
            super.readCustomDataFromNbt(n);phase=n.getBoolean("Phase2");if(phase&&boss())getAttributeInstance(GENERIC_MOVEMENT_SPEED).setBaseValue(.35);
        }
        @Override public boolean tryAttack(Entity target){
            boolean ok=super.tryAttack(target);
            if(ok && target instanceof LivingEntity v && is("frost_beast"))v.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS,60,1,false,false,true));
            return ok;
        }
        @Override public void tick(){
            super.tick();
            if(!(getWorld() instanceof ServerWorld w)||!isAlive())return;
            if(bar!=null&&(age&3)==0)bar.setPercent(MathHelper.clamp(getHealth()/getMaxHealth(),0,1));
            LivingEntity t=getTarget();
            if(t==null||!t.isAlive()||age<next||((age+getId())%5)!=0)return;
            next=age+10;
            double dist=squaredDistanceTo(t);
            if(dist>400 || !canSee(t))return;
            Vec3d toward=t.getPos().subtract(getPos()).normalize();
            if(boss()&&!phase&&getHealth()<=125){
                phase=true;getAttributeInstance(GENERIC_MOVEMENT_SPEED).setBaseValue(.35);
                for(int i:new int[]{-1,1}){
                    Enemy e=ENEMIES.get("demonic_footman").create(w);
                    if(e!=null){e.refreshPositionAndAngles(getX()+i,getY(),getZ(),0,0);e.setTarget(t);w.spawnEntity(e);}
                }
            }
            if(boss()||is("tomb_guardian")){
                next=age+(phase?45:75);
                double radius=phase?5:3.5;
                for(var p:w.getPlayers(p->!p.isSpectator() && squaredDistanceTo(p)<radius*radius && canSee(p)
                        && (phase || p.getPos().subtract(getPos()).dotProduct(toward)>0))){
                    if(p.damage(getDamageSources().mobAttack(this),boss()?10:7))
                        p.takeKnockback(1,getX()-p.getX(),getZ()-p.getZ());
                }
                MurimEffectManager.spawn(SKILL_DEMON,w,getPos(),getYaw(),0,2*radius);
                if(boss()&&!phase)shoot(w,t,false);
            }else if(is("rogue_assassin")){
                next=age+50;if(dist<36)addVelocity(toward.multiply(-.58));shoot(w,t,true);
            }else if(is("bandit_warrior")&&getHealth()<9&&retreat==0){
                addVelocity(toward.multiply(-.65));retreat=1;next=age+18;
            }else if(dist>=4&&dist<=81){
                next=age+55;addVelocity(toward.multiply(.76).add(0,is("frost_beast")?.45:.12,0));
                MurimEffectManager.spawn(is("frost_beast")?SKILL_NORTH:SKILL_STEP,w,getPos(),getYaw(),0,1.8);
            }else return;
            sounds.play(this,getPos(),ModSounds.CUT,.78f);
        }
        private void shoot(ServerWorld world,LivingEntity target,boolean poison){
            Vec3d delta=target.getEyePos().subtract(getEyePos());int steps=Math.min(20,(int)delta.length());
            for(int i=1;i<=steps;i+=2)MurimEffectManager.spawn(poison?TRAIL_VENOM:SKILL_PALM,world,
                getEyePos().add(delta.multiply((double)i/steps)),getYaw(),getPitch(),1.25);
            if(target.damage(getDamageSources().mobAttack(this),poison?5:10)&&poison)
                target.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON,60,0,false,false,true));
        }
    }
}
```

## src/main/java/kr/wuxia/SoundHelper.java

```java
package kr.wuxia;

import net.minecraft.entity.Entity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.*;
import net.minecraft.util.math.Vec3d;

public final class SoundHelper {
    SoundHelper(){}
    private long next;
    public void play(Entity source,Vec3d at,SoundEvent sound,float pitch){
        if(!(source.getWorld() instanceof ServerWorld w)||w.getTime()<next)return;
        next=w.getTime()+4;
        w.playSound(null,at.x,at.y,at.z,sound,SoundCategory.PLAYERS,.55f,pitch);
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
    static int cooldown,move,elapsed;
    static boolean jumped;
    static String label="";
    static final Atlas atlas=new Atlas();
    static KeyBinding key(String id,int code){return KeyBindingHelper.registerKeyBinding(new KeyBinding("key.wuxia_rpg."+id,code,"category.wuxia_rpg"));}
    static void send(int n){if(ClientPlayNetworking.canSend(Wire.Input.ID))ClientPlayNetworking.send(new Wire.Input(n));}
    static String time(int ticks){int t=(ticks+1)/2;return t==0?"준비":t/10+"."+t%10+"초";}
    static void refresh(){
        var v=snapshot;if(v==null)return;
        int dashCost=Profile.dashCost(v.skills())-(Arts.at(v.slots(),2)==9?3:0)-((v.traits()&16)!=0?3:0);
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
        ClientPlayConnectionEvents.DISCONNECT.register((h,c)->{atlas.clear();snapshot=null;label="";jumped=false;});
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
            case SPEAR,RAIN->10;case 22,23,24,25,26,27,28,29,30,SIGIL->14;case GLAIVE,EMBER->16;case SNOW,ROAR->12;case SPRING,IRON->18;default->0;};
    }
    public int sample(AbstractClientPlayerEntity player,float delta,float swing){
        int weapon=Gear.form(player.getMainHandStack());
        boolean block=Gear.guarding(player);
        float age=(player.age-start)+delta;
        int len=duration(kind);
        if(age>=0 && age<len && ((kind>STAFF&&kind<SPEAR)||(kind>=SNOW&&kind<SIGIL)||kind==weapon) && (!block||kind==PARRY)){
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

## src/client/java/kr/wuxia/mixin/HandMixin.java

```java
package kr.wuxia.mixin;

import kr.wuxia.client.MotionTrack;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import static kr.wuxia.Wire.Motion.*;

@Mixin(HeldItemRenderer.class)
abstract class HandMixin {
    @ModifyVariable(method="renderFirstPersonItem",at=@At("HEAD"),argsOnly=true,ordinal=3)
    private float wuxia$steady(float equip,AbstractClientPlayerEntity p,float delta,float pitch,Hand hand,
                               float swing,ItemStack stack,float original,MatrixStack matrices,VertexConsumerProvider vertices,int light){
        if(hand!=Hand.MAIN_HAND||stack.getItem()!=p.getMainHandStack().getItem()||kr.wuxia.Gear.form(stack)==0)return equip;
        return equip*.15f;
    }
    @ModifyVariable(method="renderFirstPersonItem",at=@At("HEAD"),argsOnly=true)
    private ItemStack wuxia$prop(ItemStack stack,AbstractClientPlayerEntity p,float delta,float pitch,Hand hand,
                                  float swing,ItemStack original,float equip,MatrixStack matrices,VertexConsumerProvider vertices,int light){
        if(hand!=Hand.MAIN_HAND || p.isUsingItem())return stack;
        return ((MotionTrack.Owner)p).wuxia$track().display(p.age,stack);
    }
    @Inject(method="renderFirstPersonItem",at=@At(value="INVOKE",ordinal=1,
        target="Lnet/minecraft/client/render/item/HeldItemRenderer;renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/render/model/json/ModelTransformationMode;ZLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V"))
    private void wuxia$hand(AbstractClientPlayerEntity p,float delta,float pitch,Hand hand,float swing,ItemStack stack,
                            float equip,MatrixStack matrices,VertexConsumerProvider vertices,int light,CallbackInfo ci){
        if(hand!=Hand.MAIN_HAND)return;
        var a=((MotionTrack.Owner)p).wuxia$track();
        int kind=a.sample(p,delta,swing);
        if(kind==0 || (kind!=READ && kind!=DRINK && stack.getItem()!=p.getMainHandStack().getItem()))return;
        int side=p.getMainArm()==Arm.RIGHT?1:-1;
        boolean blocking=kind==MotionTrack.GUARD||kind==PARRY;
        float x=blocking?-.37f*a.weight:-.21f*a.yaw;
        float y=blocking?.23f*a.weight:(kind==DRINK||kind==READ?.32f*a.weight:-.1f*a.pitch);
        matrices.translate(side*x,y,-a.reach*.65f);
        float rx=(kind==DRINK?.62f:-.43f)*a.pitch,ry=-side*.55f*a.yaw,rz=side*(blocking?.94f*a.weight:.73f*a.roll);
        matrices.peek().getPositionMatrix().rotateXYZ(rx,ry,rz);
        matrices.peek().getNormalMatrix().rotateXYZ(rx,ry,rz);
    }
}
```

## src/main/resources/assets/wuxia_rpg/effect/core.json

```json
{
  "meta": {
    "format_version": "4.10",
    "model_format": "free",
    "box_uv": false
  },
  "name": "wuxia_effect_core",
  "resolution": { "width": 32, "height": 32 },
  "elements": [
    {
      "name": "core",
      "box_uv": false,
      "rescale": false,
      "locked": false,
      "from": [-2, -2, -2],
      "to": [2, 2, 2],
      "autouv": 0,
      "color": 0,
      "origin": [0, 0, 0],
      "faces": {
        "north": { "uv": [0, 0, 8, 8], "texture": 0 },
        "east":  { "uv": [0, 0, 8, 8], "texture": 0 },
        "south": { "uv": [0, 0, 8, 8], "texture": 0 },
        "west":  { "uv": [0, 0, 8, 8], "texture": 0 },
        "up":    { "uv": [0, 0, 8, 8], "texture": 0 },
        "down":  { "uv": [0, 0, 8, 8], "texture": 0 }
      },
      "uuid": "a1000000-0000-4000-8000-000000000001",
      "type": "cube"
    },
    {
      "name": "ring_x",
      "box_uv": false,
      "rescale": false,
      "locked": false,
      "from": [-6, -0.5, -0.5],
      "to": [6, 0.5, 0.5],
      "autouv": 0,
      "color": 0,
      "origin": [0, 0, 0],
      "faces": {
        "north": { "uv": [0, 0, 24, 4], "texture": 0 },
        "east":  { "uv": [0, 0, 4, 4], "texture": 0 },
        "south": { "uv": [0, 0, 24, 4], "texture": 0 },
        "west":  { "uv": [0, 0, 4, 4], "texture": 0 },
        "up":    { "uv": [0, 0, 24, 4], "texture": 0 },
        "down":  { "uv": [0, 0, 24, 4], "texture": 0 }
      },
      "uuid": "a1000000-0000-4000-8000-000000000002",
      "type": "cube"
    }
  ],
  "outliner": [
    { "name": "core", "origin": [0, 0, 0], "uuid": "a1000000-0000-4000-8000-000000000001", "export": true, "mirror_uv": false, "isOpen": true, "locked": false, "visibility": true, "autouv": 0, "color": 0 },
    { "name": "ring_x", "origin": [0, 0, 0], "uuid": "a1000000-0000-4000-8000-000000000002", "export": true, "mirror_uv": false, "isOpen": true, "locked": false, "visibility": true, "autouv": 0, "color": 0 }
  ],
  "textures": [
    {
      "path": "model_glow.png",
      "name": "model_glow.png",
      "folder": "",
      "namespace": "",
      "id": "0",
      "width": 32,
      "height": 32,
      "uv_width": 32,
      "uv_height": 32,
      "saved": true,
      "uuid": "b1000000-0000-4000-8000-000000000001",
      "relative_path": "model_glow.png"
    }
  ]
}
```
