# Rise of the Murim 0.8.0 · 사대 무림

Minecraft Java 1.21.1과 Java 21, Fabric Loader 0.20.1을 사용한다. 월드를 백업하고 서버와 참가자의 기존 JAR을 모두 같은 0.8.0으로 교체한다. 일반 오버월드에서 새로 생성되는 청크를 탐색한다. 이미 방문한 곳의 지형이나 개봉한 상자가 다시 생성되지는 않는다.

[두 플레이어의 탐방과 거래 영상](../release/Murim-Stage4.mp4) · [모드 JAR](../release/Rise-of-the-Murim-1.21.1-0.8.0.jar)

## 마을 찾기

**M**을 누른 뒤 지도 아래의 위쪽 줄에서 목적지를 선택한다. 아래쪽 줄의 기존 다섯 장터도 계속 이용할 수 있다. 지도는 생성 가능한 기후를 먼저 확인하고 후보지를 여러 틱에 나눠 탐색한다. 탐색에 실패하면 다른 지역으로 이동한 뒤 다시 시도한다. 권한이 있으면 다음 명령어로 가장 가까운 바이옴이나 마을을 찾을 수 있다.

| 마을 | 바이옴 찾기 | 마을 찾기 |
|---|---|---|
| 화산 매향촌 | `/locate biome wuxia_rpg:volcanic_peaks` | `/locate structure wuxia_rpg:huashan_village` |
| 마교 혈월채 | `/locate biome wuxia_rpg:demonic_wastes` | `/locate structure wuxia_rpg:demon_village` |
| 빙궁 설련촌 | `/locate biome wuxia_rpg:north_sea_ice` | `/locate structure wuxia_rpg:ice_palace_village` |
| 중원 청풍진 | `/locate biome wuxia_rpg:central_plains` | `/locate structure wuxia_rpg:central_village` |

멀티에서는 먼저 지도를 권장한다. 바닐라 명령어로 멀리 있는 구조물을 한 번에 찾으면 서버가 잠시 멈출 수 있다.

화산은 매화빛 고산과 장경각·연무장, 마교는 붉은 황야와 흑석 제단·수련장, 북해는 설원과 빙벽·한빙동굴, 중원은 대나무 숲과 객잔·표국·비무대로 구별된다. 각 마을은 35×35블록 규모로 본당, 약초밭, 화로와 용광로, 상자 두 개가 있다. 지형과 경사 조건이 맞을 때 마을이 생긴다. 모든 바이옴 조각에 마을이 생기는 것은 아니다.

## 장로 거래와 채집

본당의 금색 이름을 단 장로를 우클릭한다. 첫 세 지역에서는 문파 사부와 입문용 비석도 만날 수 있다. 중원 표국 장로는 문파 가입 없이 거래한다. 마을 바깥의 야생 약초나 마을 약초밭의 식물을 캐면 표의 첫 재료를 얻는다. 약재는 [연단술](alchemy.md)에 사용한다.

| 장로 | 은자 3개 | 은자 4개 | 은자 5개 | 은자 6개 | 금자 1개씩 | 은자 8개 |
|---|---|---|---|---|---|---|
| 매화 장로 | 매화 꽃잎 정수 | 블레이즈 가루 | 화염부 | 매화검결 초식 | 매화난무, 매화심법 | 홍련도륜 |
| 혈월 장로 | 혈련 | 마교 혈정 | 기폭부 | 혈염장 | 혈월참, 천마심법 | 흑월참 |
| 한옥 장로 | 만년설삼 | 한옥 | 빙결부 | 설화검결 | 빙백검강, 한옥심결 | 답설무흔 |
| 표국 장로 | 천년영지 | 백옥 | 호신치유부 | 무공 비급서 | 천산비표술, 비화표륜 | 취우독침 |

금자 1개 열에 있는 비급 두 권은 각각 별도 상품이다. 장로 판매 비급은 일반 등급이며 계열과 문파별 학습 조건은 유지된다. 거래 전에 아이템 설명을 확인한다. 재료와 비급을 사려면 소지품에 화폐와 물건을 받을 공간이 필요하다. 기존 장터에서 동전 10개를 은자 1개로, 은자 10개를 금자 1개로 교환할 수 있다.

## 문파 상자

마을 상자 한 개에서 지역 주재료 1~3개와 은자 1~4개를 얻는다. 보조 재료 1~2개는 45%, 지역 부적은 15%, 금자 1개는 8% 확률로 추가된다. 비급은 상자당 최대 한 권이다. 해당 지역의 네 무공 중 하나를 같은 확률로 뽑는다. 등급별 확률은 모든 상자에 대한 절대 확률이다.

| 일반 | 희귀 | 에픽 | 전설 | 신화 | 합계 |
|---:|---:|---:|---:|---:|---:|
| 2% | 0.2% | 0.02% | 0.002% | 0.0002% | 2.2222% |

서버의 `config/murim-manuals.properties`에서 `common`, `rare`, `epic`, `legendary`, `mythic`을 백분율로 지정한 뒤 서버를 재시작한다. 다섯 값의 합은 100 이하여야 한다. 기존 야생 보상에도 같은 설정이 적용된다. 수치는 모드의 기본 데이터팩 기준이다.

기존 화산파 산문, 마교 본산, 북해 궁전·빙굴, 객잔의 미개봉 상자도 각각 같은 지역 보상 한 세트를 사용한다. 이 다섯 거점에서는 기존 장비와 봉인 해제 부적 등을 추가로 얻을 수 있다. 같은 상자를 여러 명이 열어도 보상이 다시 추첨되지 않는다.

## 0.8.0 검사 기록

[서버 및 클라이언트 검사](https://github.com/pjm1563/Rise-of-the-Murim/actions/runs/52394493223)에서 서버 GameTest 30건과 클라이언트 아이템 모델 150종이 통과했다. 구조물 38종의 로딩, 장로 상품 28건과 기존 거래 70건, 야생 약재 4종 채집 결과를 확인했다. 지역 전리품을 쓰는 신구 거점 9종을 각각 2,000회 검사했다. 비급의 무공 ID와 지역 일치 여부, 필수 재료 수량과 비급 중복 여부를 확인했다.

[멀티플레이 검사](https://github.com/pjm1563/Rise-of-the-Murim/actions/runs/52395858798)에서는 같은 장비에서 Minecraft Java 클라이언트 두 개를 통합 서버에 연결했다. 일반 오버월드 시드 20790401에서 생성된 마을을 탐색했다. 구조물 강제 배치는 사용하지 않았다. 각 마을의 상자 두 개에 대해 지역 전리품 지정과 주재료 수량을 검사하고, 다른 플레이어가 같은 상자를 열어도 보상이 다시 생기지 않는지 확인했다. 두 플레이어는 생존 모드에서 같은 장로의 거래 화면으로 약재와 비급을 각각 구입했다. 은자는 12개에서 9개로, 금자는 2개에서 1개로 차감됐다.

| 마을 | 중심 X, Y, Z | 보조 재료 | 부적 | 금자 | 일반 | 희귀 | 에픽 | 전설 | 신화 |
|---|---|---:|---:|---:|---:|---:|---:|---:|---:|
| 매향촌 | -1273, 78, -807 | 44.845% | 15.042% | 7.949% | 9,920 | 984 | 96 | 9 | 1 |
| 혈월채 | -3959, 66, -3561 | 44.946% | 15.048% | 7.942% | 9,862 | 993 | 107 | 12 | 1 |
| 설련촌 | -617, 64, 23 | 45.054% | 15.056% | 8.068% | 10,052 | 1,018 | 93 | 7 | 1 |
| 청풍진 | 471, 66, 329 | 45.151% | 15.037% | 7.950% | 10,117 | 987 | 106 | 7 | 1 |

드롭 통계는 자연 생성 상자 8개와 별도로 같은 멀티 서버의 전리품 테이블을 지역별 50만 회씩 추출한 결과다. 등급 열은 횟수다. 200만 회 합산 관측률은 일반부터 신화 순으로 1.99755%, 0.19910%, 0.02010%, 0.00175%, 0.00020%다. 신화처럼 표본이 적은 등급은 관측률의 오차가 크다. 다른 시드에서의 평균 마을 간격이나 외부 서버 지연, 대규모 접속 부하는 측정하지 않았다.

테스트 중 멀리 있는 새 청크로 이동할 때 서버 틱 지연 경고가 기록됐다. 지도 검색은 기후 후보를 나눠서 검사한다. 검사 도구도 두 플레이어가 이동한 뒤 청크 로딩을 기다린다. 최종 실행에서 두 플레이어 모두 연결을 유지했다. 바이옴 경계에서는 다른 마을이 바로 이웃할 수 있다.

게임 JAR SHA-256  129051275898c56da4f58a79dc9c16c1bbd578adab8e95104c0561310062a418

## .github/workflows/field.yml

```yml
name: Murim field capture
on:
  push:
    branches: [feature/murim-0.4]
  workflow_dispatch:
permissions:
  contents: read
jobs:
  field:
    if: github.event_name == 'workflow_dispatch' || contains(github.event.head_commit.message, '[field]')
    runs-on: ubuntu-latest
    timeout-minutes: 22
    env:
      ALSOFT_DRIVERS: "null"
      LIBGL_ALWAYS_SOFTWARE: "1"
      MURIM_REGIONS: ${{ contains(github.event.head_commit.message, '[regions]') }}
      MURIM_GALLERY: ${{ contains(github.event.head_commit.message, '[gallery]') }}
      MURIM_ALCHEMY: ${{ contains(github.event.head_commit.message, '[alchemy]') }}
      MURIM_FOCUS: ${{ contains(github.event.head_commit.message, '[seals]') }}
      MURIM_DUEL: ${{ contains(github.event.head_commit.message, '[duel]') }}
      MURIM_TOUR: ${{ contains(github.event.head_commit.message, '[tour]') }}
      LP_NUM_THREADS: "2"
    steps:
      - uses: actions/checkout@v5
        with:
          persist-credentials: false
      - uses: actions/setup-java@v5
        with:
          distribution: temurin
          java-version: '21'
          cache: gradle
      - name: Compile field probes and resolve Loom launches
        run: bash gradlew --no-daemon -PfieldChecks runClient
      - name: Play on loopback and record
        run: |
          python3 -m pip install --quiet imageio-ffmpeg
          xvfb-run -a -s "-screen 0 1366x768x24" python3 tools/field.py
      - uses: actions/upload-artifact@v6
        if: always()
        with:
          name: field
          path: |
            out/field/*.log
            out/field/*.mp4
            out/field/*.tsv
            out/field/*.png
          retention-days: 4
```

## .github/workflows/murim.yml

```yml
name: Murim checks
on:
  push:
    branches: [feature/murim-0.4]
  workflow_dispatch:
permissions:
  contents: read
jobs:
  verify:
    if: "!contains(github.event.head_commit.message, '[field]') || contains(github.event.head_commit.message, '[both]')"
    runs-on: ubuntu-latest
    timeout-minutes: 15
    steps:
      - uses: actions/checkout@v5
        with:
          persist-credentials: false
      - uses: actions/setup-java@v5
        with:
          distribution: temurin
          java-version: '21'
          cache: gradle
      - name: Build and verify the distributable
        run: |
          bash gradlew build
          python3 tools/package_release.py
      - name: Server GameTest
        run: bash gradlew -PgameChecks runGameTest
      - name: Client models, poses and screens
        run: |
          export ALSOFT_DRIVERS=null
          timeout 240 xvfb-run -a bash gradlew -PclientChecks runClient
          test -s run/training.png && test -s run/arts.png && test -s run/traits.png
      - uses: actions/upload-artifact@v6
        if: always()
        with:
          name: murim-checks
          path: |
            release/*-0.8.0.jar
            out/gametest.xml
            run/*.png
            run/logs/latest.log
            run-test/logs/latest.log
          retention-days: 7
```

## build.gradle

```gradle
plugins {
    id 'fabric-loom' version '1.11.8'
}
version = '0.8.0'
group = 'kr.wuxia'
layout.buildDirectory = layout.projectDirectory.dir('out')
base { archivesName = "Rise-of-the-Murim-1.21.1" }

repositories { mavenCentral() }
dependencies {
    minecraft 'com.mojang:minecraft:1.21.1'
    mappings 'net.fabricmc:yarn:1.21.1+build.3:v2'
    modImplementation 'net.fabricmc:fabric-loader:0.20.1'
    def api = 'net.fabricmc.fabric-api:fabric-api:0.116.19+1.21.1'
    modImplementation api
    include api
}
loom {
    splitEnvironmentSourceSets()
    runs {
        gameTest {
            server()
            name 'Rise of the Murim GameTest'
            runDir 'run-test'
            vmArg '-Dfabric-api.gametest'
            vmArg "-Dfabric-api.gametest.report-file=${project.file('out/gametest.xml')}"
        }
    }
    mods { wuxia_rpg {
        sourceSet sourceSets.main
        sourceSet sourceSets.client
    }}
}
if (project.hasProperty('fieldChecks')) {
    sourceSets.main.java.srcDir 'src/field/java'
    sourceSets.client.java.srcDir 'src/field/client'
    sourceSets.main.resources.srcDir 'src/field/resources'
    processResources {
        inputs.property('fieldChecks',true)
        include 'wuxia_field.mixins.json'
        filesMatching('fabric.mod.json') {
            filter { line -> line.replace('"kr.wuxia.Wuxia"', '"kr.wuxia.Wuxia","kr.wuxia.Field"')
                .replace('"kr.wuxia.client.WuxiaClient"', '"kr.wuxia.client.WuxiaClient","kr.wuxia.client.Film"')
                .replace('"mixins":[','"mixins":[{"config":"wuxia_field.mixins.json","environment":"client"},') }
        }
    }
    tasks.named('jar') { doFirst { throw new GradleException('Never package the field harness') } }
    // Export the same dev-launch arguments as Loom. Each process gets its own game directory.
    ['runServer','runClient'].each { run ->
        tasks.named(run) {
            onlyIf {
                def argsList = jvmArguments.get() + [mainClass.get()] + argumentProviders.collectMany { it.asArguments().toList() }
                project.file("out/${run}.json").text = groovy.json.JsonOutput.toJson(argsList)
                return false
            }
        }
    }
}
if (project.hasProperty('gameChecks')) {
    sourceSets.main.java.srcDir 'src/gametest/java'
    processResources {
        inputs.property('gameChecks',true)
        filesMatching('fabric.mod.json') {
            filter { line -> line.replace('"entrypoints":{','"entrypoints":{"fabric-gametest":["kr.wuxia.Checks"],') }
        }
    }
    tasks.named('jar') { doFirst { throw new GradleException('Run release build without -PgameChecks') } }
}
if (project.hasProperty('clientChecks')) {
    sourceSets.client.java.srcDir 'src/clienttest/java'
    processResources {
        inputs.property('clientChecks',true)
        filesMatching('fabric.mod.json') {
            filter { line -> line.replace('"kr.wuxia.client.WuxiaClient"', '"kr.wuxia.client.WuxiaClient","kr.wuxia.client.AssetCheck"') }
        }
    }
    tasks.named('jar') { doFirst { throw new GradleException('Run release build without -PclientChecks') } }
}
java { toolchain.languageVersion = JavaLanguageVersion.of(21) }
tasks.withType(JavaCompile).configureEach {
    options.release = 21
    options.encoding = 'UTF-8'
    options.compilerArgs += ['-Xlint:deprecation','-Werror','-g:source,lines']
}
tasks.withType(AbstractArchiveTask).configureEach {
    preserveFileTimestamps = false
    reproducibleFileOrder = true
    includeEmptyDirs = false
}
processResources {
    include 'fabric.mod.json', 'assets/wuxia_rpg/**', 'data/wuxia_rpg/**', 'data/minecraft/tags/worldgen/biome/is_overworld.json', 'wuxia_rpg.mixins.json', 'catalog.tsv'
    exclude '**/*.bak', '**/*.psd', '**/*.bbmodel', '**/test/**', '**/.DS_Store', '**/*.md'
    exclude '**/tags/worldgen/structure/*_patch.json', '**/tags/worldgen/structure/*_vein.json',
        '**/tags/worldgen/structure/martial_stele.json', '**/tags/worldgen/structure/inn.json',
        '**/tags/worldgen/structure/caravan.json'
    duplicatesStrategy = DuplicatesStrategy.FAIL
}
tasks.named('wrapper') {
    gradleVersion = '8.14.3'
    distributionSha256Sum = 'bd71102213493060956ec229d946beee57158dbd89d0e62b91bca0fa2c5f3531'
}

tasks.named('remapJar') {
    doLast {
        File target = archiveFile.get().asFile
        File staging = new File(temporaryDir, 'compact.jar')
        def input = new java.util.zip.ZipFile(target)
        try {
            staging.withOutputStream { stream ->
                new java.util.zip.ZipOutputStream(stream).withCloseable { output ->
                    output.setLevel(9)
                    input.entries().each { original ->
                        if (original.directory) return
                        String path = original.name
                        if (path.endsWith('/Checks.class') || path.contains('AssetCheck') ||
                            path.endsWith('.java') || path.endsWith('.py') || path.endsWith('.wav') ||
                            path.endsWith('.dat') || path.endsWith('.log') || (path.endsWith('.jar') && path != 'META-INF/jars/fabric-api-0.116.19+1.21.1.jar')) {
                            throw new GradleException("Unexpected release member " + path)
                        }
                        byte[] bytes = input.getInputStream(original).withCloseable { it.bytes }
                        if (path == 'fabric.mod.json' && new String(bytes, 'UTF-8').contains('fabric-gametest')) {
                            throw new GradleException('Unexpected test entrypoint')
                        }
                        def entry = new java.util.zip.ZipEntry(path)
                        entry.setTimeLocal(java.time.LocalDateTime.of(1980,1,2,0,0))
                        output.putNextEntry(entry)
                        output.write(bytes)
                        output.closeEntry()
                    }
                }
            }
        } finally { input.close() }
        logger.lifecycle("Loom JAR: ${target.length()} bytes; compact JAR: ${staging.length()} bytes")
        java.nio.file.Files.move(staging.toPath(),target.toPath(),java.nio.file.StandardCopyOption.REPLACE_EXISTING)
    }
}
```

## src/client/java/kr/wuxia/client/Atlas.java

```java
package kr.wuxia.client;

import kr.wuxia.Wire;
import kr.wuxia.Market;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.minecraft.util.math.*;
import net.minecraft.world.Heightmap;
import java.util.*;

final class Atlas {
    record Pin(String name,int x,int z){}
    final Map<String,Pin> pins=new LinkedHashMap<>();
    Pin[] visible=new Pin[0];
    static final int LIMIT=2048;
    final int[] xs=new int[LIMIT],zs=new int[LIMIT],colors=new int[LIMIT];
    int size,cursor,zoom=16,lastX,lastZ;
    boolean sampled;
    Object dimension;
    void clear(){pins.clear();visible=new Pin[0];size=cursor=0;dimension=null;sampled=false;}
    void marker(Wire.Marker m){
        if(m.key().isEmpty()){clear();return;}
        if(m.remove())pins.remove(m.key());
        else {var pos=BlockPos.fromLong(m.pos());pins.put(m.key(),new Pin(m.key(),pos.getX(),pos.getZ()));}
        visible=pins.values().toArray(Pin[]::new);
    }
    void sample(MinecraftClient c){
        if(c.world.getRegistryKey()!=dimension){dimension=c.world.getRegistryKey();size=cursor=0;sampled=false;}
        var chunk=c.player.getChunkPos();
        if(sampled&&lastX==chunk.x&&lastZ==chunk.z)return;
        lastX=chunk.x;lastZ=chunk.z;sampled=true;
        for(int dx=-1;dx<=1;dx++)for(int dz=-1;dz<=1;dz++){
            int x=chunk.x+dx,z=chunk.z+dz;
            if(!c.world.getChunkManager().isChunkLoaded(x,z)){sampled=false;continue;}
            int i=0;while(i<size&&(xs[i]!=x||zs[i]!=z))i++;
            if(i<size)continue;
            int bx=x*16+8,bz=z*16+8;
            int h=c.world.getTopY(Heightmap.Type.WORLD_SURFACE,bx,bz)-1;
            var pos=new BlockPos(bx,h,bz);
            int rgb=c.world.getBlockState(pos).getMapColor(c.world,pos).color;
            xs[cursor]=x;zs[cursor]=z;colors[cursor]=0xff000000|rgb;
            cursor=(cursor+1)%LIMIT;size=Math.min(LIMIT,size+1);
        }
    }
    void draw(DrawContext d,MinecraftClient c,int x,int y,int r,int scale){
        if(c.player==null)return;
        int px=c.player.getBlockX(),pz=c.player.getBlockZ();
        int west=x-r,north=y-r,east=x+r,south=y+r;
        d.fill(west-1,north-1,east+1,south+1,0xffb19562);
        d.fill(west,north,east,south,0xeb101d22);
        d.enableScissor(west,north,east,south);
        int cell=Math.max(1,16/scale);
        int range=(r+cell)*scale;
        for(int i=0;i<size;i++){
            if(Math.abs(xs[i]*16-px)>range||Math.abs(zs[i]*16-pz)>range)continue;
            int a=x+Math.floorDiv(xs[i]*16-px,scale),b=y+Math.floorDiv(zs[i]*16-pz,scale);
            if(a>=east||b>=south||a+cell<=west||b+cell<=north)continue;
            d.fill(a,b,a+cell,b+cell,colors[i]);
        }
        for(Pin p:visible){
            int a=x+(p.x-px)/scale,b=y+(p.z-pz)/scale;
            if(a<west||a>=east||b<north||b>=south)continue;
            d.fill(a-2,b-2,a+3,b+3,0xffffb954);
            if(r>50){
                String label=p.name;
                for(var region:kr.wuxia.Region.values())if(region.village.equals(label))label=region.town;
                d.drawTextWithShadow(c.textRenderer,label,a+4,b-4,0xffffedc1);
            }
        }
        d.fill(x-2,y-2,x+3,y+3,0xffffffff);
        float yaw=c.player.getYaw()*.01745329f;
        int ax=x-Math.round(MathHelper.sin(yaw)*6),az=y+Math.round(MathHelper.cos(yaw)*6);
        d.fill(ax-1,az-1,ax+2,az+2,0xff70f6e0);
        d.drawTextWithShadow(c.textRenderer,"N",x-3,north+3,0xffffffff);
        d.disableScissor();
    }
    static final class Full extends Screen {
        Full(){super(Text.literal("강호 지도  ·  휠로 확대 / 축소  ·  ESC 닫기"));}
        @Override protected void init(){
            int w=Math.min(82,(width-10)/5);
            for(int i=0;i<Market.routes();i++){
                int index=i;
                boolean regional=i>=Market.TOWNS.length;
                int x=regional?(width-w*4)/2+w*(i-Market.TOWNS.length):(width-w*5)/2+w*i;
                addDrawableChild(new Ink.Button(x,height-(regional?42:22),w-2,18,Market.name(i),()->{
                    WuxiaClient.send(210+index);close();
                }));
            }
        }
        @Override public boolean shouldPause(){return false;}
        @Override public boolean mouseScrolled(double x,double y,double h,double v){
            var a=WuxiaClient.atlas;a.zoom=Math.clamp(v>0?a.zoom/2:a.zoom*2,1,128);return true;
        }
        @Override public void render(DrawContext d,int x,int y,float delta){
            super.render(d,x,y,delta);int r=Math.min(width,height)/2-46;
            var a=WuxiaClient.atlas;a.draw(d,client,width/2,height/2,r,a.zoom);
            d.drawCenteredTextWithShadow(textRenderer,title,width/2,6,0xffffeabc);
        }
    }
}
```

## src/client/java/kr/wuxia/client/StallScreen.java

```java
package kr.wuxia.client;

import java.util.List;
import kr.wuxia.*;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

final class StallScreen extends Screen {
    private final List<Market.Offer> offers;
    private final Ink.Button[] buy=new Ink.Button[7];
    private final ItemStack[] icons=new ItemStack[7];
    private int x,y;
    StallScreen(Wire.Stall stall){
        super(Text.literal(Market.title(stall.region(),stall.forge())));
        offers=Market.offers(stall.region(),stall.forge());
    }
    @Override protected void init(){
        x=(width-290)/2;y=(height-224)/2;
        for(int i=0;i<offers.size();i++){
            int row=i;
            icons[i]=offers.get(i).product();
            buy[i]=addDrawableChild(new Ink.Button(x+226,y+43+i*22,49,18,"구매",()->WuxiaClient.send(220+row)));
        }
        tick();
    }
    @Override public void tick(){
        if(client.player==null){close();return;}
        for(int i=0;i<offers.size();i++){
            var offer=offers.get(i);
            buy[i].active=client.player.getInventory().count(Gear.item(offer.currency()))>=offer.price();
        }
    }
    @Override public void renderBackground(DrawContext d,int mx,int my,float delta){
        d.fill(0,0,width,height,0xaf071015);Ink.frame(d,x,y,290,224);
        d.drawTextWithShadow(textRenderer,title,x+15,y+13,Ink.GOLD);
        d.drawTextWithShadow(textRenderer,"가격  /  보유",x+152,y+29,Ink.JADE);
        for(int i=0;i<offers.size();i++){
            var offer=offers.get(i);var currency=Gear.item(offer.currency());
            int top=y+43+i*22,owned=client.player.getInventory().count(currency);
            d.fill(x+11,top,x+222,top+18,i%2==0?0xff1a3235:0xff20383b);
            d.drawItem(icons[i],x+14,top+1);
            d.drawTextWithShadow(textRenderer,textRenderer.trimToWidth(icons[i].getName().getString(),104),x+35,top+5,Ink.PAPER);
            d.drawItem(currency.getDefaultStack(),x+143,top+1);
            d.drawTextWithShadow(textRenderer,offer.price()+" / "+owned,x+164,top+5,buy[i].active?Ink.GOLD:0xffdf9282);
        }
        d.drawTextWithShadow(textRenderer,"상인 근처에서 거래하세요.  ·  Esc 닫기",x+15,y+204,Ink.MUTED);
    }
    @Override public void render(DrawContext d,int mx,int my,float delta){
        super.render(d,mx,my,delta);
        for(int i=0;i<offers.size();i++){
            int top=y+43+i*22;
            if(my>=top&&my<top+18&&mx>=x+12&&mx<x+220)
                d.drawItemTooltip(textRenderer,mx<x+140?icons[i]:Gear.item(offers.get(i).currency()).getDefaultStack(),mx,my);
        }
    }
    @Override public boolean shouldPause(){return false;}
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
    private static final boolean regions=Boolean.getBoolean("murim.regions");
    private static final boolean alchemy=Boolean.getBoolean("murim.alchemy");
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
        if(regions){
            net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AFTER_INIT.register((client,screen,width,height)->{
                if(screen instanceof StallScreen)org.lwjgl.glfw.GLFW.glfwSetCursorPos(client.getWindow().getHandle(),12,12);
                if(screen instanceof StallScreen)net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.afterRender(screen).register((scr,draw,mx,my,delta)->{
                    draw.draw();capture();
                });
            });
        }
        if(alchemy){
            net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback.EVENT.register((stack,context,type,lines)->{
                if(index<300||index>302)return;
                for(var line:lines)if(line.getString().contains("정련 남음"))
                    System.out.println("LIVE_TIP "+index+" "+line.getString().replaceAll("§.",""));
            });
            net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AFTER_INIT.register((client,screen,width,height)->{
                if(!(screen instanceof net.minecraft.client.gui.screen.ingame.AbstractFurnaceScreen<?> furnace))return;
                net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.afterRender(screen).register((scr,draw,mx,my,delta)->{
                    var stack=furnace.getScreenHandler().getSlot(0).getStack();
                    if(!stack.isEmpty())draw.drawItemTooltip(client.textRenderer,stack,width/2-33,height/2-46);
                    draw.draw();capture();
                });
            });
        }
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
            if(regions){
                if(index<410||index>=414)return;
                tick++;
                if(tick==8){
                    var npc=c.world.getEntityById(Integer.parseInt(shot));
                    if(npc==null)throw new IllegalStateException("missing elder");
                    c.interactionManager.interactEntity(c.player,npc,Hand.MAIN_HAND);
                }
                if(tick==17&&c.currentScreen instanceof StallScreen)org.lwjgl.glfw.GLFW.glfwSetCursorPos(c.getWindow().getHandle(),15,15);
                if(tick==28&&c.currentScreen instanceof StallScreen screen){
                    var rows=screen.children().stream().filter(e->e instanceof ButtonWidget).map(e->(ButtonWidget)e).toList();
                    var button=rows.get(camera?4:0);
                    System.out.println("ELDER_UI "+index+" "+screen.getTitle().getString()+" "+rows.size()+" "+button.active);
                    if(button.active)button.onPress();
                }
                if(tick==73&&c.currentScreen instanceof StallScreen screen)screen.close();
                return;
            }
            if(alchemy){
                if(camera||index<310||index>314)return;
                tick++;
                if(tick==12)c.interactionManager.interactItem(c.player,Hand.MAIN_HAND);
                if(tick==46&&(index==311||index==312||index==313))WuxiaClient.send(index==313?18:16);
                return;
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
        if(camera||tour)WorldRenderEvents.END.register(ctx->{if(regions?index<410:!alchemy||index>=310)capture();});
        else HudRenderCallback.EVENT.register((d,t)->{if(regions?index<410:!alchemy||index>=310){d.draw();capture();}});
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
    private static final boolean alchemy=Boolean.getBoolean("murim.alchemy");
    private final net.minecraft.block.entity.AbstractFurnaceBlockEntity[] ovens=new net.minecraft.block.entity.AbstractFurnaceBlockEntity[10];
    private final net.minecraft.item.ItemStack[] doses=new net.minecraft.item.ItemStack[5];
    private final Elixir[] order={Elixir.RESTORATION,Elixir.SOLAR,Elixir.FROST,Elixir.BLOOD,Elixir.MARROW};
    private void laboratory(ServerWorld w,int t){
        if(t<0)return;
        if(t==0){
            dummy.discard();
            w.getGameRules().get(GameRules.NATURAL_REGENERATION).set(false,w.getServer());
            actor.changeGameMode(GameMode.SURVIVAL);
            viewer.changeGameMode(GameMode.CREATIVE);
            viewer.teleport(w,-2.5,y,.5,0,12);
            for(int i=0;i<10;i++){
                var pos=new BlockPos(i%5-2,y,i<5?2:3);
                w.setBlockState(pos,(i<5?Blocks.FURNACE:Blocks.BLAST_FURNACE).getDefaultState());
                var oven=(net.minecraft.block.entity.AbstractFurnaceBlockEntity)w.getBlockEntity(pos);
                ovens[i]=oven;
                oven.setStack(0,Gear.item(Elixir.values()[i%5].raw).getDefaultStack());
                oven.setStack(1,new net.minecraft.item.ItemStack(net.minecraft.item.Items.COAL,5));
            }
        }
        if(t<=2400){
            for(int i=0;i<10;i++){
                var pill=Elixir.values()[i%5];
                var result=ovens[i].getStack(2);
                if(t<pill.ticks&&!result.isEmpty())throw new IllegalStateException("early output "+i+" "+t);
                if(t==pill.ticks){
                    if(!result.isOf(Gear.item(pill.key))||result.getCount()!=1||!ovens[i].getStack(0).isEmpty())
                        throw new IllegalStateException("wrong output "+i+" "+t);
                    System.out.println("LIVE_COOK "+i+" "+pill.key+" "+t);
                }
            }
        }
        if(t==10||t==90||t==2330){
            int scene=t==10?300:t==90?301:302;
            int slot=t==10?0:9;
            slate(scene,scene==300?"furnace":scene==301?"blast_furnace":"finish");
            actor.openHandledScreen(ovens[slot]);
            viewer.openHandledScreen(ovens[t==2330?4:slot]);
        }
        if(t==170||t==2410){
            actor.closeHandledScreen();viewer.closeHandledScreen();
            slate(-1,"wait");
        }
        if(t==2412){
            for(int i=0;i<10;i++){
                if(i<5)doses[i]=ovens[i].removeStack(2);
                ovens[i].clear();w.setBlockState(ovens[i].getPos(),Blocks.AIR.getDefaultState());
            }
            viewer.changeGameMode(GameMode.SPECTATOR);
            look(viewer,new Vec3d(-2.6,y+1.53,2.66),new Vec3d(.5,y+1.03,1.45));
            actor.teleport(w,.5,y,.5,0,6);
            actor.clearStatusEffects();actor.setHealth(4);
            var d=get(actor).data;d.energy(0);d.xp=0;d.skills=0;d.sect=0;
        }
        if(t<2440)return;
        int scene=(t-2440)/80,phase=(t-2440)%80;
        if(scene>=5){
            if(phase==0)slate(-1,"expire");
            if(t==3110){
                var blood=actor.hasStatusEffect(Elixir.BLOOD.effect);
                System.out.println("BLOOD_END "+blood+" "+actor.getHealth()+" "+actor.getAttributeValue(net.minecraft.entity.attribute.EntityAttributes.GENERIC_ATTACK_DAMAGE));
                slate(-2,"done");ready.clear();System.out.println("FIELD_DONE");
            }
            return;
        }
        Elixir pill=order[scene];
        var s=get(actor);var d=s.data;
        if(phase==0){
            int school=scene==1?2:scene==3?4:1;
            d.school=school;d.books=(1L<<school)|(1L<<10)|(1L<<11);d.slots=0;d.attackEnd=0;
            if(scene==1||scene==2)d.equip(0,scene==1?11:10);
            if(scene>0)d.energy(d.cap());
            actor.setStackInHand(Hand.MAIN_HAND,doses[pill.ordinal()]);s.dirty=true;
            slate(310+scene,pill.key);
        }
        if(phase==32){
            boolean buff=pill.effect==null||actor.hasStatusEffect(pill.effect);
            System.out.println("LIVE_PILL "+scene+" "+actor.getMainHandStack().isEmpty()+" "+buff+" "+actor.getHealth()+" "+d.qi+" "+d.cap()+" "+actor.getArmor()+" "+actor.getMaxHealth()+" "+actor.getAttributeValue(net.minecraft.entity.attribute.EntityAttributes.GENERIC_ATTACK_DAMAGE));
            if(scene>=1&&scene<=3){
                var mob=Actors.ENEMIES.get("bandit_warrior").create(w);
                mob.setAiDisabled(true);
                mob.refreshPositionAndAngles(.5,y,3,180,0);w.spawnEntity(mob);target=mob;
                actor.setStackInHand(Hand.MAIN_HAND,Gear.item(scene==1?"broad_saber":scene==2?"wooden_sword":"dagger").getDefaultStack());
            }
        }
        if(phase==72&&target!=null){
            System.out.println("LIVE_ART "+scene+" "+(target.getMaxHealth()-target.getHealth())+" "+actor.getHealth());
            target.discard();target=null;
        }
    }
    private static final boolean regions=Boolean.getBoolean("murim.regions");
    private RegionalOdds odds;
    private BlockPos plaza;
    private int district;
    private Hint.Search search;
    private BlockPos arrival;
    private long deadline;
    private Actors.Friend elder;
    private void district(ServerWorld w,int t){
        if(t<0)return;
        if(viewer.isDisconnected())throw new IllegalStateException("witness disconnected");
        if(district==Region.ALL.length){
            slate(-2,"done");ready.clear();System.out.println("FIELD_DONE");return;
        }
        var r=Region.ALL[district];
        int route=Market.TOWNS.length+district;
        if(t==0){
            actor.changeGameMode(GameMode.SPECTATOR);viewer.changeGameMode(GameMode.SPECTATOR);
            var key=id(r.village);
            if(arrival==null){
                if(search==null)search=new Hint.Search(Market.FIRST_SITE+route,false,BlockPos.ORIGIN,w);
                arrival=search.scan(w);
                if(arrival==null){
                    if(!search.more())throw new IllegalStateException("not located "+key);
                    until=time+1;return;
                }
                System.out.println("ROUTE "+r+" candidates="+search.tested);
                search=null;
                var sky=arrival.withY(260).toCenterPos();
                look(actor,sky,sky.add(0,-10,1));
                look(viewer,sky.add(2,0,0),sky.add(2,-10,1));
                deadline=System.nanoTime()+125_000_000_000L;
                until=time+10;return;
            }
            for(int dx=-2;dx<=2;dx++)for(int dz=-2;dz<=2;dz++){
                if(!w.getChunkManager().isChunkLoaded((arrival.getX()>>4)+dx,(arrival.getZ()>>4)+dz)){
                    if(System.nanoTime()>deadline)throw new IllegalStateException("unloaded "+arrival+" "+dx+" "+dz);
                    until=time+5;return;
                }
            }
            var found=arrival;
            arrival=null;
            var start=w.getChunk(found).getStructureStart(w.getRegistryManager().get(RegistryKeys.STRUCTURE).get(key));
            if(start==null||!start.hasChildren())throw new IllegalStateException("no start "+found);
            var box=start.getChildren().getFirst().getBoundingBox();
            plaza=box.getCenter().withY(box.getMinY()+1);
            var center=plaza.toCenterPos();
            int caches=0,herbs=0;
            for(var pos:BlockPos.iterate(box.getMinX(),plaza.getY(),box.getMinZ(),box.getMaxX(),plaza.getY(),box.getMaxZ())){
                var state=w.getBlockState(pos);
                if(state.isOf(RegionalFlora.HERBS.get(r)))herbs++;
                if(!state.isOf(Blocks.CHEST))continue;
                var chest=(net.minecraft.block.entity.ChestBlockEntity)w.getBlockEntity(pos);
                if(chest==null||chest.getLootTable()==null||!chest.getLootTable().getValue().equals(id("chests/"+r.village)))
                    throw new IllegalStateException("wrong table "+r+" "+pos);
                chest.generateLoot(actor);
                int n=chest.count(Gear.item(r.herb));
                chest.generateLoot(viewer);
                if(n<1||n>3||chest.count(Gear.item(r.herb))!=n)throw new IllegalStateException("chest refill "+pos);
                caches++;
            }
            var biome=w.getBiome(plaza);
            System.out.println("NATURAL "+r+" "+w.getSeed()+" "+plaza.toShortString()+" "+biome.getKey().orElseThrow().getValue()+" chests="+caches+" plants="+herbs+" "+box);
            if(caches!=2||herbs==0||!biome.matchesKey(r.key))throw new IllegalStateException("village contents "+key);
            look(actor,center.add(0,26,23),center);look(viewer,center.add(23,23,-16),center);
            odds=new RegionalOdds(w,r,plaza);
        }
        if(t==194&&System.nanoTime()<warmup){until++;return;}
        if(t>=10&&t<210)odds.sample();
        if(t==125){
            var traders=w.getEntitiesByClass(Actors.Friend.class,new Box(plaza).expand(24),f->f.school==101+route);
            if(traders.size()!=1)throw new IllegalStateException("elders "+r+" "+traders.size());
            elder=traders.getFirst();
            int wild=0;
            for(int dx=-48;dx<=48;dx++)for(int dz=-48;dz<=48;dz++){
                if(Math.abs(dx)<=18&&Math.abs(dz)<=18)continue;
                int x=plaza.getX()+dx,z=plaza.getZ()+dz;
                if(!w.getChunkManager().isChunkLoaded(x>>4,z>>4))continue;
                var terrain=new BlockPos(x,w.getTopY(Heightmap.Type.WORLD_SURFACE,x,z)-1,z);
                if(w.getBlockState(terrain).isOf(RegionalFlora.HERBS.get(r))&&w.getBiome(terrain).matchesKey(r.key))wild++;
            }
            System.out.println("WILD_HERBS "+r+" "+wild);
            var center=plaza.toCenterPos();
            var d=center.subtract(elder.getPos()).multiply(1,0,1).normalize();
            var side=new Vec3d(-d.z,0,d.x);
            look(actor,center.add(d.multiply(24)).add(side.multiply(11)).add(0,27,0),center.add(0,1.5,0));
            look(viewer,center.add(d.multiply(-15)).add(side.multiply(18)).add(0,33,0),center);
            warmup=System.nanoTime()+24_000_000_000L;
        }
        if(t==195)slate(400+district,r.village);
        if(t==260){
            slate(-1,"enter");
            odds.report();
            var d=plaza.toCenterPos().subtract(elder.getPos()).multiply(1,0,1).normalize();
            var side=new Vec3d(-d.z,0,d.x);
            for(var p:List.of(actor,viewer)){
                var eye=elder.getPos().add(d.multiply(1.9)).add(side.multiply(p==actor?-.78:.78)).add(0,1.62,0);
                look(p,eye,elder.getEyePos());
                p.changeGameMode(GameMode.SURVIVAL);
                p.getInventory().clear();
                p.getInventory().setStack(7,new net.minecraft.item.ItemStack(Gear.item("silver_tael"),12));
                p.getInventory().setStack(8,new net.minecraft.item.ItemStack(Gear.item("gold_tael"),2));
                p.currentScreenHandler.sendContentUpdates();
            }
        }
        if(t==295)slate(410+district,Integer.toString(elder.getId()));
        if(t==390){
            for(var p:List.of(actor,viewer)){
                var inv=p.getInventory();
                var item=p==actor?r.herb:r.books.get(1);
                int silver=inv.count(Gear.item("silver_tael")),gold=inv.count(Gear.item("gold_tael"));
                System.out.println("LIVE_TRADE "+r+" "+p.getGameProfile().getName()+" "+item+" "+inv.count(Gear.item(item))+" "+silver+" "+gold);
                if(inv.count(Gear.item(item))!=1||silver!=(p==actor?9:12)||gold!=(p==actor?2:1))throw new IllegalStateException("purchase "+r);
            }
            slate(-1,"travel");district++;until=time+1;
        }
    }
    private void step(MinecraftServer server){
        if(ready.size()<(tour?1:2))return;
        ServerWorld w=server.getOverworld();
        if(++time==0){
            actor=server.getPlayerManager().getPlayer("Swordsman");
            viewer=server.getPlayerManager().getPlayer("Witness");
            if(regions){
                w.setTimeOfDay(2400);w.setWeather(60000,0,false,false);
                w.getGameRules().get(GameRules.DO_DAYLIGHT_CYCLE).set(false,server);
                w.getGameRules().get(GameRules.DO_MOB_SPAWNING).set(false,server);
            }else if(gallery){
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
        if(regions){district(w,time-until);return;}
        if(alchemy){laboratory(w,time-70);return;}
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

## src/field/java/kr/wuxia/RegionalOdds.java

```java
package kr.wuxia;

import java.util.*;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.*;
import net.minecraft.registry.*;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import static kr.wuxia.Wuxia.id;

final class RegionalOdds {
    private final Region r;
    private final LootTable table;
    private final LootContextParameterSet params;
    private final SplittableRandom draws;
    private final int[] grades=new int[5],books=new int[4];
    private int secondary,seals,gold,count;
    RegionalOdds(ServerWorld w,Region region,BlockPos pos){
        r=region;
        draws=new SplittableRandom(20790401L+r.ordinal());
        table=w.getServer().getReloadableRegistries().getLootTable(RegistryKey.of(RegistryKeys.LOOT_TABLE,id("chests/"+r.village)));
        params=new LootContextParameterSet.Builder(w).add(LootContextParameters.ORIGIN,pos.toCenterPos()).build(LootContextTypes.CHEST);
    }
    void sample(){
        for(int i=0;i<2500;i++){
            int herbs=0,silver=0,manuals=0;
            for(var stack:table.generateLoot(params,draws.nextLong())){
                var item=Registries.ITEM.getId(stack.getItem());
                String key=item.getNamespace().equals("wuxia_rpg")?item.getPath():item.toString();
                if(key.equals(r.herb))herbs+=stack.getCount();
                else if(key.equals("silver_tael"))silver+=stack.getCount();
                else if(key.equals("gold_tael"))gold++;
                else if(key.equals(r.secondary))secondary++;
                else if(key.equals(r.talisman))seals++;
                else{
                    var data=stack.get(Manual.DATA);
                    int slot=r.books.indexOf(key);
                    if(slot<0||data==null||data.art()!=Manual.number(key)||++manuals!=1)throw new IllegalStateException("foreign manual "+key);
                    grades[data.grade()]++;books[slot]++;
                }
            }
            if(herbs<1||herbs>3||silver<1||silver>4)throw new IllegalStateException("mandatory drops "+r);
            count++;
        }
    }
    void report(){
        System.out.println("ODDS "+r+" "+count+" "+secondary+" "+seals+" "+gold+" "+Arrays.toString(grades)+" "+Arrays.toString(books));
    }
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
        ctx.assertTrue(count==38,"all sites");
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
    public void regionalClimate(TestContext ctx){
        var w=ctx.getWorld();
        var source=w.getChunkManager().getChunkGenerator().getBiomeSource();
        var list=w.getRegistryManager().get(RegistryKeys.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST).get(net.minecraft.util.Identifier.ofVanilla("overworld"));
        var biomes=list.getEntries().getEntries().stream().map(pair->pair.getSecond()).distinct().toList();
        System.out.println("CLIMATE source="+source.getClass()+" size="+biomes.size());
        for(var r:Region.ALL){
            boolean present=biomes.stream().anyMatch(b->b.matchesKey(r.key));
            System.out.println("CLIMATE "+r.key.getValue()+" "+present);
            ctx.assertTrue(present,"missing from overworld "+r.key);
        }
        ctx.assertTrue(biomes.stream().anyMatch(b->b.matchesKey(net.minecraft.world.biome.BiomeKeys.PLAINS)),"lost vanilla plains");
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void elderMarket(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Pupil"));
        p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(1,1,1)),0,0);
        var inv=p.getInventory();
        for(var r:Region.ALL){
            int route=Market.TOWNS.length+r.ordinal();
            var npc=Actors.FRIENDS.get("sect_master_npc").create(w);
            npc.school=101+route;npc.setPosition(p.getPos().add(0,0,2));w.spawnEntity(npc);
            var offers=Market.offers(route,false);
            ctx.assertTrue(offers.size()==7&&Market.offers(route,true).isEmpty()&&Hint.POINTS[Market.FIRST_SITE+route].equals(r.village),"route "+route);
            Market.open(p,npc,false);
            ctx.assertTrue(!Market.purchase(p,7)&&!Market.purchase(p,-1),"elder invalid index");
            for(int i=0;i<offers.size();i++){
                var row=offers.get(i);
                var currency=Gear.item(row.currency());
                inv.clear();
                inv.setStack(1,new net.minecraft.item.ItemStack(currency,row.price()-1));
                ctx.assertTrue(!Market.purchase(p,i)&&inv.count(currency)==row.price()-1,"insufficient funds");
                inv.setStack(1,new net.minecraft.item.ItemStack(currency,row.price()+1));
                npc.setPosition(p.getPos().add(0,0,8));
                ctx.assertTrue(!Market.purchase(p,i)&&inv.count(currency)==row.price()+1,"out of reach");
                npc.setPosition(p.getPos().add(0,0,2));
                for(int slot=0;slot<36;slot++)if(slot!=1)inv.setStack(slot,new net.minecraft.item.ItemStack(net.minecraft.item.Items.STONE,64));
                ctx.assertTrue(!Market.purchase(p,i)&&inv.count(currency)==row.price()+1,"no room");
                inv.removeStack(0);
                ctx.assertTrue(Market.purchase(p,i)&&inv.count(currency)==1&&inv.count(row.product().getItem())==1,row.item());
                if(i>=3)ctx.assertTrue(inv.getStack(0).get(Manual.DATA).equals(new Manual(Manual.number(r.books.get(i-3)),0)),"elder grade");
            }
            npc.discard();
            ctx.assertTrue(!Market.purchase(p,0),"removed elder");
            System.out.println("ELDER_OK "+r+" "+offers.size());
        }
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
    public void wildIngredients(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Forager"));
        var pos=ctx.getAbsolutePos(new BlockPos(1,1,1));
        for(var r:Region.ALL){
            var block=RegionalFlora.HERBS.get(r);
            var drops=net.minecraft.block.Block.getDroppedStacks(block.getDefaultState(),w,pos,null,p,net.minecraft.item.ItemStack.EMPTY);
            ctx.assertTrue(drops.size()==1&&drops.getFirst().isOf(Gear.item(r.herb)),"ingredient "+r);
        }
        ctx.complete();
    }
    @GameTest(templateName=EMPTY_STRUCTURE)
    public void sectChests(TestContext ctx){
        var w=ctx.getWorld();
        var params=new net.minecraft.loot.context.LootContextParameterSet.Builder(w)
            .add(net.minecraft.loot.context.LootContextParameters.ORIGIN,net.minecraft.util.math.Vec3d.ZERO)
            .build(net.minecraft.loot.context.LootContextTypes.CHEST);
        String[][] sites={{"huashan_sect"},{"demonic_citadel"},{"north_palace","ice_cavern"},{"inn"}};
        for(var r:Region.ALL){
            var names=new java.util.ArrayList<>(java.util.List.of(sites[r.ordinal()]));
            names.add(r.village);
            for(String name:names){
                var key=RegistryKey.of(RegistryKeys.LOOT_TABLE,Wuxia.id("chests/"+name));
                var table=w.getServer().getReloadableRegistries().getLootTable(key);
                int manuals=0;
                for(long seed=1;seed<=2000;seed++){
                    int herbs=0,books=0;
                    for(var stack:table.generateLoot(params,seed)){
                        var item=Registries.ITEM.getId(stack.getItem()).getPath();
                        if(item.equals(r.herb))herbs+=stack.getCount();
                        if(item.endsWith("_manual")){
                            var m=stack.get(Manual.DATA);
                            ctx.assertTrue(r.books.contains(item)&&m!=null&&m.art()==Manual.number(item),"foreign book "+name+" "+item);
                            books++;manuals++;
                        }
                        for(var other:Region.ALL)if(other!=r)ctx.assertTrue(!item.equals(other.herb)&&!item.equals(other.secondary),"foreign ingredient "+name);
                    }
                    ctx.assertTrue(books<=1&&herbs>=1&&herbs<=3,"chest "+name);
                }
                ctx.assertTrue(manuals>10&&manuals<90,"unexpected rates "+name+" "+manuals);
                System.out.println("SECT_CHEST "+name+" "+manuals);
            }
        }
        ctx.complete();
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
        ctx.assertTrue(kits.size()==13&&weapons==41&&pills==21&&pages.size()==180,"contents "+weapons+" "+pills+" "+pages.size());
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
    public void alchemyRecipes(TestContext ctx){
        var w=ctx.getWorld();
        String[] ingredients={"thousand_year_lingzhi honey_bottle wheat","plum_essence blaze_powder honey_bottle",
            "blood_lotus demonic_blood_crystal ghast_tear","thousand_year_snow_ginseng frost_jade snowball",
            "white_jade thousand_year_lingzhi blood_lotus amethyst_shard"};
        var here=ctx.getAbsolutePos(new BlockPos(2,1,2));
        for(var pill:Elixir.values()){
            var stacks=new java.util.ArrayList<net.minecraft.item.ItemStack>();
            for(String name:ingredients[pill.ordinal()].split(" ")){
                var material=Gear.ALL.getOrDefault(name,Registries.ITEM.get(net.minecraft.util.Identifier.ofVanilla(name)));
                stacks.add(material.getDefaultStack());
            }
            var input=net.minecraft.recipe.input.CraftingRecipeInput.create(stacks.size()==4?2:3,stacks.size()==4?2:1,stacks);
            var recipe=w.getRecipeManager().getFirstMatch(net.minecraft.recipe.RecipeType.CRAFTING,input,w).orElseThrow();
            var raw=recipe.value().craft(input,w.getRegistryManager());
            ctx.assertTrue(Elixir.input(raw)==pill&&raw.getCount()==1,"knead "+pill);
            for(var block:new net.minecraft.block.Block[]{net.minecraft.block.Blocks.FURNACE,net.minecraft.block.Blocks.BLAST_FURNACE}){
                w.setBlockState(here,block.getDefaultState());
                var oven=(net.minecraft.block.entity.AbstractFurnaceBlockEntity)w.getBlockEntity(here);
                oven.setStack(0,raw.copy());
                oven.setStack(1,new net.minecraft.item.ItemStack(net.minecraft.item.Items.COAL,5));
                for(int t=1;t<pill.ticks;t++)net.minecraft.block.entity.AbstractFurnaceBlockEntity.tick(w,here,w.getBlockState(here),oven);
                ctx.assertTrue(oven.getStack(2).isEmpty()&&oven.getStack(0).isOf(raw.getItem()),"early "+pill+" "+block);
                net.minecraft.block.entity.AbstractFurnaceBlockEntity.tick(w,here,w.getBlockState(here),oven);
                ctx.assertTrue(oven.getStack(0).isEmpty()&&oven.getStack(2).isOf(Gear.item(pill.key))&&oven.getStack(2).getCount()==1,
                    "late "+pill+" "+block);
                System.out.println("COOK_OK "+pill+" "+block+" "+pill.ticks);
                oven.clear();w.setBlockState(here,net.minecraft.block.Blocks.AIR.getDefaultState());
            }
        }
        ctx.complete();
    }

    @GameTest(templateName=EMPTY_STRUCTURE)
    public void alchemyDoses(TestContext ctx){
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(java.util.UUID.randomUUID(),"Alchemist"));
        p.refreshPositionAndAngles(ctx.getAbsolutePos(new BlockPos(1,1,1)),0,0);
        var d=Wuxia.get(p).data;
        d.choose(1);d.energy(0);p.setHealth(3);
        for(var pill:Elixir.values()){
            var raw=Gear.item(pill.raw).getDefaultStack();
            ((Gear)raw.getItem()).consume(p,raw);
            ctx.assertTrue(raw.getCount()==1&&d.restorations==0&&d.marrow==0&&p.getHealth()==3,"raw "+pill);
        }
        double attack=p.getAttributeValue(EntityAttributes.GENERIC_ATTACK_DAMAGE);
        var recovery=new net.minecraft.item.ItemStack(Gear.item(Elixir.RESTORATION.key),4);
        var marrow=new net.minecraft.item.ItemStack(Gear.item(Elixir.MARROW.key),4);
        for(int i=0;i<4;i++){
            ((Gear)recovery.getItem()).consume(p,recovery);
            if(i==0)ctx.assertTrue(p.getHealth()==15&&d.qi==40&&d.cap()==70,"restoration");
            ((Gear)marrow.getItem()).consume(p,marrow);
        }
        Gear.restore(p,d);
        ctx.assertTrue(recovery.getCount()==1&&marrow.getCount()==1&&d.cap()==90&&p.getMaxHealth()==26&&
            p.getAttributeValue(EntityAttributes.GENERIC_ATTACK_DAMAGE)==attack+3,"permanent caps");
        var copy=Profile.read(d.writeNbt(new NbtCompound(),w.getRegistryManager()),w.getRegistryManager());
        ctx.assertTrue(copy.cap()==90&&copy.marrow==3,"save bonuses");
        for(var pill:new Elixir[]{Elixir.SOLAR,Elixir.FROST,Elixir.BLOOD}){
            var doses=new net.minecraft.item.ItemStack(Gear.item(pill.key),2);
            ((Gear)doses.getItem()).consume(p,doses);((Gear)doses.getItem()).consume(p,doses);
            ctx.assertTrue(doses.getCount()==1&&p.hasStatusEffect(pill.effect),"no duplicate "+pill);
            if(pill!=Elixir.BLOOD){
                var active=pill==Elixir.SOLAR?Technique.fire_talisman:Technique.ice_talisman;
                var other=pill==Elixir.FROST?Technique.fire_talisman:Technique.ice_talisman;
                ctx.assertTrue(p.hasStatusEffect(net.minecraft.entity.effect.StatusEffects.FIRE_RESISTANCE)&&
                    Elixir.amplify(p,active.fx,10)==13&&Elixir.amplify(p,other.fx,10)==10,"element "+pill);
                if(pill==Elixir.FROST)ctx.assertTrue(p.getArmor()==4,"ice armor");
            }else{
                ctx.assertTrue(Math.abs(Elixir.amplify(p,Technique.dagger.fx,10)-13.5)<.01&&
                    Math.abs(p.getAttributeValue(EntityAttributes.GENERIC_ATTACK_DAMAGE)-(attack+3)*1.35)<.001,"blood attack");
            }
            p.clearStatusEffects();
            ctx.assertTrue(!Elixir.blood(p)&&p.getArmor()==0&&p.getAttributeValue(EntityAttributes.GENERIC_ATTACK_DAMAGE)==attack+3,"cleanup");
        }
        var seen=new java.util.HashSet<String>();
        for(var kit:Practice.kits())for(var stack:kit.get(net.minecraft.component.DataComponentTypes.CONTAINER).iterateNonEmpty())
            if(stack.getItem() instanceof Gear g&&Elixir.find(g.key)!=null)seen.add(g.key);
        ctx.assertTrue(seen.size()==10,"testall");
        System.out.println("PILLS_OK 10 cap="+d.cap()+" maxHp="+p.getMaxHealth());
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
        ctx.assertTrue(Gear.ALL.size()==147,"catalog");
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
                    if(Market.elder(school)){
                        var s=get(p);
                        if(clock(p)>=s.nextNpc&&p.squaredDistanceTo(this)<=36&&p.canSee(this)){
                            s.nextNpc=clock(p)+10;
                            Market.open(p,this,false);
                        }
                    }else if(school>0&&school<=9&&get(p).data.sect==school&&p.isSneaking()){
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

## src/main/java/kr/wuxia/Hint.java

```java
package kr.wuxia;

import net.minecraft.registry.*;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.chunk.placement.RandomSpreadStructurePlacement;
import net.minecraft.world.gen.structure.Structure;
import java.util.*;
import static kr.wuxia.Wuxia.*;

final class Hint {
    static final String[] POINTS={"ancient_tomb","huashan_sect","demonic_citadel","shaolin_temple","tang_manor",
        "ice_cavern","cloud_pavilion","bamboo_grotto","demon_palace","wudang_peak","imperial_guard","north_palace","south_port","ancient_immortal_ruins","celestial_isle","abyssal_demonic_realm","spirit_mountain","cliff_edge","training_cave",
        "plum_market","pine_village","red_dune_village","bamboo_village","moon_harbor","huashan_village","demon_village","ice_palace_village","central_village"};
    static void tradingRoute(ServerPlayerEntity p,int index){
        request(p,Market.FIRST_SITE+index);
    }
    static final class Search {
        final int index,spacing;
        final boolean scroll;
        final Region region;
        final RandomSpreadStructurePlacement spread;
        final BlockPos origin;
        final TagKey<Structure> tag;
        int tested,x,z,dx=1,dz;
        Search(int index,boolean scroll,ServerPlayerEntity p){
            this(index,scroll,p.getBlockPos(),p.getServerWorld());
        }
        Search(int index,boolean scroll,BlockPos origin,ServerWorld world){
            this.index=index;this.scroll=scroll;this.origin=origin;
            int district=index-Market.FIRST_SITE-Market.TOWNS.length;
            region=district<0?null:Region.ALL[district];
            var key=id(POINTS[index]);
            tag=TagKey.of(RegistryKeys.STRUCTURE,key);
            var set=world.getRegistryManager().get(RegistryKeys.STRUCTURE_SET).get(key);
            spread=set!=null&&set.placement() instanceof RandomSpreadStructurePlacement s?s:null;
            spacing=spread==null?0:spread.getSpacing()*16;
        }
        boolean more(){return spacing>0&&tested<(region==null?81:9409);}
        private boolean possible(ServerWorld world,BlockPos origin){
            if(spread==null)return true;
            var chunk=spread.getStartChunk(world.getSeed(),origin.getX()>>4,origin.getZ()>>4);
            int x=chunk.getCenterX(),z=chunk.getCenterZ();
            if(world.getGeneratorStoredBiome(x>>2,24,z>>2).matchesKey(region.key))return true;
            for(int dx=-17;dx<=17;dx+=34)for(int dz=-17;dz<=17;dz+=34){
                if(world.getGeneratorStoredBiome((x+dx)>>2,24,(z+dz)>>2).matchesKey(region.key))return true;
            }
            return false;
        }
        BlockPos scan(ServerWorld world){
            if(region==null)return world.locateStructure(tag,next(),0,false);
            long start=System.nanoTime();
            for(int i=0;i<64&&more();i++){
                var candidate=next();
                if(possible(world,candidate))return world.locateStructure(tag,candidate,0,false);
                if(System.nanoTime()-start>6_000_000L)break;
            }
            return null;
        }
        BlockPos next(){
            BlockPos candidate=origin.add(x*spacing,0,z*spacing);
            if(x==z&&x!=0 || x<0&&x==-z || x>0&&x==1-z){int old=dx;dx=-dz;dz=old;}
            x+=dx;z+=dz;tested++;
            return candidate;
        }
    }
    static final Map<UUID,Search> queue=new LinkedHashMap<>();
    static final Map<Integer,BlockPos> found=new HashMap<>();
    static void reset(){queue.clear();found.clear();}
    static void cancel(UUID u){queue.remove(u);}
    static boolean request(ServerPlayerEntity p,int n){
        var s=get(p);long now=clock(p);
        if(p.getWorld().getRegistryKey()!=World.OVERWORLD){msg(p,"§e중원에서 사용하세요.");return false;}
        boolean scroll=n==0;
        if(scroll){
            n=-1;boolean advanced=s.data.rank()>=5;int start=p.getRandom().nextInt(POINTS.length);
            for(int i=0;i<POINTS.length;i++){
                int k=(start+i)%POINTS.length;
                if(!s.data.spots.containsKey(POINTS[k])&&(k<13||k>=16||advanced)){n=k;break;}
            }
            if(n<0){msg(p,"§e현재 경지에서 찾을 수 있는 장소를 모두 발견했습니다.");return false;}
        }
        if(!s.data.hasSpace(POINTS[n])){msg(p,"§e지도 공간이 부족합니다. /delhome 으로 거점을 삭제하세요.");return false;}
        var spot=s.data.spots.get(POINTS[n]);
        if(spot!=null){show(p,n,BlockPos.fromLong(spot.pos()));return false;}
        if(now<s.nextMarker||queue.containsKey(p.getUuid())||queue.size()>=32){msg(p,"§e잠시 후 나침반을 확인하세요.");return false;}
        s.nextMarker=now+200;queue.put(p.getUuid(),new Search(n,scroll,p));
        msg(p,"§b기운의 방향을 살피는 중입니다.");return true;
    }
    static void show(ServerPlayerEntity p,int n,BlockPos pos){
        mark(p,POINTS[n],pos);
        int dx=pos.getX()-p.getBlockX(),dz=pos.getZ()-p.getBlockZ();
        if(dx==0&&dz==0){msg(p,"§b✦ 바로 이곳에서 기운이 느껴집니다.");return;}
        String dir=(dz==0?"":dz<0?"북":"남")+(dx==0?"":dx<0?"서":"동");
        msg(p,"§b✦ "+(n>=Market.FIRST_SITE?Market.name(n-Market.FIRST_SITE):n>=1&&n<=9?SECTS[n]:POINTS[n])+"의 기운이 "+dir+"쪽 "+(int)Math.hypot(dx,dz)+"블록 앞에서 느껴집니다.");
    }
    static void pump(MinecraftServer server){
        if(queue.isEmpty())return;
        var it=queue.entrySet().iterator();var task=it.next();
        UUID owner=task.getKey();
        var p=server.getPlayerManager().getPlayer(owner);Search search=task.getValue();int n=search.index;it.remove();
        if(p==null||p.getWorld().getRegistryKey()!=World.OVERWORLD)return;
        BlockPos pos=found.get(n);
        if(pos==null||!pos.isWithinDistance(p.getBlockPos(),4800)){
            pos=search.scan(server.getOverworld());
            if(pos==null&&search.more()){queue.put(owner,search);return;}
            if(pos!=null)found.put(n,pos);
        }
        if(pos==null){
            msg(p,"§e가까운 거점이 없습니다. 다른 지역에서 다시 탐색하세요.");
        }else{
            var d=get(p).data;String key=POINTS[n];
            if(d.spots.containsKey(key)){msg(p,"§e이미 기록된 장소입니다.");return;}
            if(!d.hasSpace(key)){msg(p,"§e지도가 가득 찼습니다. 두루마리는 소모되지 않았습니다.");return;}
            if(!search.scroll||p.isCreative()||Social.pay(p,"encounter_scroll",1))show(p,n,pos);
            else msg(p,"§e기연 두루마리가 필요합니다.");
        }
    }
}
```

## src/main/java/kr/wuxia/Market.java

```java
package kr.wuxia;

import java.util.*;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import static kr.wuxia.Wuxia.*;

public final class Market {
    public static final String[] TOWNS={"중원 매화장","북방 설송촌","서역 적사채","남강 청죽리","동해 해월진"};
    public static final int FIRST_SITE=19;
    public static int routes(){return TOWNS.length+Region.ALL.length;}
    public static String name(int region){
        return region<TOWNS.length?TOWNS[region]:Region.ALL[region-TOWNS.length].town;
    }
    static boolean elder(int school){
        return school>=101+TOWNS.length&&school<101+routes();
    }
    public static String title(int region,boolean forge){
        return name(region)+" · "+(region>=TOWNS.length?Region.ALL[region-TOWNS.length].elder:forge?"대장간":"장터");
    }
    public record Offer(String currency,int price,String item){
        public ItemStack product(){
            if(item.equals("minecraft:blaze_powder"))return Items.BLAZE_POWDER.getDefaultStack();
            return item.endsWith("_manual")?Manual.stack(item,0):Gear.item(item).getDefaultStack();
        }
    }
    private static Offer coin(int n,String id){return new Offer("copper_coin",n,id);}
    private static Offer silver(int n,String id){return new Offer("silver_tael",n,id);}
    private static Offer gold(int n,String id){return new Offer("gold_tael",n,id);}
    private static final Offer[][] LOCAL={
        {silver(3,"plum_sword_art_manual"),silver(4,"plum_essence"),gold(1,"plum_blossom_sword")},
        {silver(3,"frost_jade"),silver(6,"snow_arc_manual"),gold(2,"ice_soul_knuckle")},
        {silver(3,"black_moon_slash_manual"),silver(5,"black_iron_ingot"),gold(1,"black_moon_saber")},
        {silver(2,"antidote_pill"),silver(4,"heaven_mountain_dart_manual"),gold(1,"poison_needle")},
        {silver(2,"enlightenment_tea"),silver(4,"tao_manual"),gold(1,"ward_talisman")}
    };
    public static List<Offer> offers(int region,boolean forge){
        if(region<0||region>=routes())return List.of();
        if(region>=TOWNS.length){
            if(forge)return List.of();
            var r=Region.ALL[region-TOWNS.length];
            return List.of(silver(3,r.herb),silver(4,r.secondary),silver(5,r.talisman),
                silver(6,r.books.get(0)),gold(1,r.books.get(1)),gold(1,r.books.get(2)),silver(8,r.books.get(3)));
        }
        if(forge)return List.of(coin(6,"wooden_sword"),silver(2,"iron_wuxia_sword"),silver(2,"broad_saber"),
            silver(2,"iron_knuckle"),coin(8,"traveler_staff"),coin(8,"flying_dart"),silver(4,"thunder_talisman"));
        var items=LOCAL[region];
        return List.of(coin(10,"silver_tael"),silver(10,"gold_tael"),coin(3,"wound_ointment"),
            coin(4,"clear_mind_pill"),items[0],items[1],items[2]);
    }
    static void open(ServerPlayerEntity player,Actors.Friend trader,boolean forge){
        var state=get(player);
        state.trader=trader.getId();
        Wire.send(player,new Wire.Stall(trader.school-101,forge));
    }
    static boolean purchase(ServerPlayerEntity p,int index){
        var e=p.getWorld().getEntityById(get(p).trader);
        if(!(e instanceof Actors.Friend f)||!f.isAlive()||!p.isAlive()||p.isSpectator()||
            p.squaredDistanceTo(f)>36||!p.canSee(f))return false;
        boolean forge=f.getType()==Actors.FRIENDS.get("blacksmith_npc");
        if(elder(f.school)){
            if(f.getType()!=Actors.FRIENDS.get("sect_master_npc"))return false;
        }else if(!forge&&f.getType()!=Actors.FRIENDS.get("wuxia_merchant_npc"))return false;
        var rows=offers(f.school-101,forge);
        if(index<0||index>=rows.size())return false;
        var offer=rows.get(index);
        var product=offer.product();
        var inventory=p.getInventory();
        if(inventory.getEmptySlot()<0&&inventory.getOccupiedSlotWithRoomForStack(product)<0){
            msg(p,"§e거래할 물품을 넣을 빈칸이 필요합니다.");return false;
        }
        if(!Social.pay(p,offer.currency,offer.price)){msg(p,"§e거래에 필요한 화폐가 부족합니다.");return false;}
        inventory.offerOrDrop(product);
        get(p).sound.play(p,p.getPos(),ModSounds.JADE,1.25f);
        return true;
    }
}
```

## src/main/java/kr/wuxia/mixin/OverworldRegionsMixin.java

```java
package kr.wuxia.mixin;

import com.mojang.datafixers.util.Pair;
import java.util.ArrayList;
import kr.wuxia.Region;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.biome.source.MultiNoiseBiomeSourceParameterList;
import net.minecraft.world.biome.source.util.MultiNoiseUtil.*;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MultiNoiseBiomeSourceParameterList.class)
abstract class OverworldRegionsMixin {
    @Shadow @Final @Mutable private Entries<RegistryEntry<Biome>> entries;

    @Inject(method="<init>",at=@At("RETURN"))
    private void murim$splitInland(MultiNoiseBiomeSourceParameterList.Preset preset,RegistryEntryLookup<Biome> lookup,CallbackInfo ci){
        if(preset!=MultiNoiseBiomeSourceParameterList.Preset.OVERWORLD||!lookup.getOrThrow(BiomeKeys.PLAINS).hasKeyAndValue())return;
        var result=new ArrayList<Pair<NoiseHypercube,RegistryEntry<Biome>>>();
        for(var pair:entries.getEntries()){
            var region=Region.host(pair.getSecond());
            if(region==null){result.add(pair);continue;}
            var area=pair.getFirst();
            var c=area.continentalness();
            long low=Math.max(c.min(),region.low),high=Math.min(c.max(),region.high);
            if(low>=high){result.add(pair);continue;}
            if(c.min()<low)result.add(Pair.of(murim$slice(area,c.min(),low-1),pair.getSecond()));
            result.add(Pair.of(murim$slice(area,low,high),lookup.getOrThrow(region.key)));
            if(high<c.max())result.add(Pair.of(murim$slice(area,high+1,c.max()),pair.getSecond()));
        }
        entries=new Entries<>(result);
    }

    @Unique private static NoiseHypercube murim$slice(NoiseHypercube a,long min,long max){
        return new NoiseHypercube(a.temperature(),a.humidity(),new ParameterRange(min,max),a.erosion(),a.depth(),a.weirdness(),a.offset());
    }
}
```

## src/main/java/kr/wuxia/Region.java

```java
package kr.wuxia;

import java.util.*;
import net.minecraft.registry.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.world.biome.Biome;
import static kr.wuxia.Wuxia.id;

public enum Region {
    HUASHAN("volcanic_peaks","huashan_village","화산 매향촌","매화 장로",900,4400,
        "meadow cherry_grove jagged_peaks stony_peaks windswept_hills windswept_forest",
        "plum_essence","minecraft:blaze_powder","fire_talisman",
        "plum_sword_art_manual","plum_rain_manual","plum_heart_manual","ember_wheel_manual"),
    DEMON("demonic_wastes","demon_village","마교 혈월채","혈월 장로",200,3400,
        "savanna_plateau windswept_savanna badlands eroded_badlands wooded_badlands desert",
        "blood_lotus","demonic_blood_crystal","detonation_talisman",
        "blood_flame_palm_manual","blood_scythe_manual","demon_heart_manual","black_moon_slash_manual"),
    NORTH("north_sea_ice","ice_palace_village","빙궁 설련촌","한옥 장로",200,3800,
        "snowy_plains snowy_taiga snowy_slopes frozen_peaks grove",
        "thousand_year_snow_ginseng","frost_jade","ice_talisman",
        "snow_arc_manual","glacier_manual","frost_heart_manual","tread_snow_no_trace_manual"),
    CENTRAL("central_plains","central_village","중원 청풍진","표국 장로",1400,3200,
        "plains sunflower_plains forest birch_forest",
        "thousand_year_lingzhi","white_jade","healing_talisman",
        "martial_manual","heaven_mountain_dart_manual","whirlwind_manual","jade_rain_manual");

    public final RegistryKey<Biome> key;
    public final String village,town,elder,herb,secondary,talisman;
    public final int low,high;
    public final List<String> books;
    private final Set<String> hosts;
    static final Region[] ALL=values();
    Region(String name,String village,String town,String elder,int low,int high,String hosts,
           String herb,String secondary,String talisman,String... books){
        this.key=RegistryKey.of(RegistryKeys.BIOME,id(name));
        this.village=village;this.town=town;this.elder=elder;
        this.low=low;this.high=high;this.hosts=Set.of(hosts.split(" "));
        this.herb=herb;this.secondary=secondary;this.talisman=talisman;this.books=List.of(books);
    }
    public static Region host(RegistryEntry<Biome> biome){
        var name=biome.getKey().orElseThrow().getValue();
        if(name.getNamespace().equals("minecraft"))for(var r:ALL)if(r.hosts.contains(name.getPath()))return r;
        return null;
    }
    static Region chest(String path){
        for(var r:ALL)if(path.equals("chests/"+r.village))return r;
        return null;
    }
}
```

## src/main/java/kr/wuxia/RegionalFlora.java

```java
package kr.wuxia;

import java.util.EnumMap;
import net.minecraft.block.*;
import net.minecraft.registry.*;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.math.*;
import net.minecraft.util.shape.*;
import net.minecraft.world.*;
import net.minecraft.world.gen.feature.*;
import net.minecraft.world.gen.feature.util.FeatureContext;
import static kr.wuxia.Wuxia.id;

final class RegionalFlora extends Feature<DefaultFeatureConfig> {
    static final EnumMap<Region,Block> HERBS=new EnumMap<>(Region.class);
    private static final class Herb extends Block {
        private static final VoxelShape SHAPE=createCuboidShape(2,0,2,14,13,14);
        Herb(){super(Settings.create().noCollision().nonOpaque().breakInstantly().sounds(BlockSoundGroup.GRASS));}
        @Override protected VoxelShape getOutlineShape(BlockState state,BlockView world,BlockPos pos,ShapeContext context){
            return SHAPE;
        }
        @Override protected BlockState getStateForNeighborUpdate(BlockState state,Direction side,BlockState neighbor,WorldAccess world,BlockPos pos,BlockPos other){
            return side==Direction.DOWN&&!neighbor.isSideSolidFullSquare(world,other,Direction.UP)?Blocks.AIR.getDefaultState():state;
        }
    }
    private RegionalFlora(){super(DefaultFeatureConfig.CODEC);}
    static void register(){
        for(var r:Region.ALL)HERBS.put(r,Registry.register(Registries.BLOCK,id("wild_"+r.herb),new Herb()));
        Registry.register(Registries.FEATURE,id("regional_flora"),new RegionalFlora());
    }
    private static boolean ground(BlockState s){
        return s.isOf(Blocks.GRASS_BLOCK)||s.isOf(Blocks.DIRT)||s.isOf(Blocks.STONE)||s.isOf(Blocks.SNOW_BLOCK)
            ||s.isOf(Blocks.RED_TERRACOTTA)||s.isOf(Blocks.COARSE_DIRT)||s.isOf(Blocks.GRAVEL);
    }
    @Override public boolean generate(FeatureContext<DefaultFeatureConfig> ctx){
        var w=ctx.getWorld();
        var origin=ctx.getOrigin();
        var rng=ctx.getRandom();
        int startX=origin.getX()&~15,startZ=origin.getZ()&~15;
        boolean changed=false;
        for(int x=0;x<16;x++)for(int z=0;z<16;z++){
            var top=w.getTopPosition(Heightmap.Type.WORLD_SURFACE_WG,new BlockPos(startX+x,0,startZ+z));
            if(top.getY()<63||!w.isAir(top)||!ground(w.getBlockState(top.down())))continue;
            var biome=w.getBiome(top);
            Region region=null;
            for(var r:Region.ALL)if(biome.matchesKey(r.key)){region=r;break;}
            if(region==null)continue;
            boolean north=region==Region.NORTH,demon=region==Region.DEMON;
            if(north||demon){
                var tile=north?Blocks.SNOW_BLOCK:rng.nextInt(6)==0?Blocks.COARSE_DIRT:Blocks.RED_TERRACOTTA;
                setBlockState(w,top.down(),tile.getDefaultState());
                changed=true;
                if(rng.nextInt(north?175:120)==0){
                    int height=3+rng.nextInt(6);
                    for(int y=0;y<height&&w.isAir(top.up(y));y++){
                        var material=north?(y==height-1?Blocks.SNOW_BLOCK:Blocks.PACKED_ICE):y%3==0?Blocks.BLACKSTONE:Blocks.BASALT;
                        setBlockState(w,top.up(y),material.getDefaultState());
                    }
                    continue;
                }
            }
            if(rng.nextInt(380)==0){
                setBlockState(w,top,HERBS.get(region).getDefaultState());
                changed=true;
            }
        }
        return changed;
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
    private static LootPool.Builder manuals(java.util.List<String> pages){
        var pool=bonus(total/100000000f);
        for(int g=0;g<5;g++)if(WEIGHTS[g]>0)for(String key:pages)
            pool.with(ItemEntry.builder(Gear.item(key)).weight(WEIGHTS[g])
                .apply(SetComponentsLootFunction.builder(Manual.DATA,new Manual(Manual.number(key),g))));
        return pool;
    }
    static void register(){
        load();
        LootTableEvents.MODIFY.register((key,builder,source,registries)->{
            var id=key.getValue();
            if(!source.isBuiltin())return;
            if(id.getNamespace().equals("wuxia_rpg")){
                var region=Region.chest(id.getPath());
                if(region!=null){
                    if(total>0)builder.pool(manuals(region.books));
                    return;
                }
            }
            if(id.getNamespace().equals("wuxia_rpg")&&id.getPath().startsWith("entities/")){
                if(total>0)builder.pool(manuals(java.util.List.of(PAGES)));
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
            if(total>0)builder.pool(manuals(java.util.List.of(PAGES)));
            builder.pool(bonus(.4f).with(ItemEntry.builder(Gear.item("copper_coin"))
                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2,6)))));
        });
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
            Elixir.step(p);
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
        else if(action>=210&&action<210+Market.routes())Hint.tradingRoute(p,action-210);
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
        ModSounds.init(); Elixir.register(); Manual.register(); MurimEffectManager.register(); Gear.register(); TalismanType.register(); WildLoot.register(); Relics.register(); Gear.registerGroup(); Actors.register(); SectStructure.register(); RegionalFlora.register(); Wire.register();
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

## src/main/resources/assets/wuxia_rpg/blockstates/wild_blood_lotus.json

```json
{
  "variants": {
    "": {
      "model": "wuxia_rpg:block/wild_blood_lotus"
    }
  }
}
```

## src/main/resources/assets/wuxia_rpg/blockstates/wild_plum_essence.json

```json
{
  "variants": {
    "": {
      "model": "wuxia_rpg:block/wild_plum_essence"
    }
  }
}
```

## src/main/resources/assets/wuxia_rpg/blockstates/wild_thousand_year_lingzhi.json

```json
{
  "variants": {
    "": {
      "model": "wuxia_rpg:block/wild_thousand_year_lingzhi"
    }
  }
}
```

## src/main/resources/assets/wuxia_rpg/blockstates/wild_thousand_year_snow_ginseng.json

```json
{
  "variants": {
    "": {
      "model": "wuxia_rpg:block/wild_thousand_year_snow_ginseng"
    }
  }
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
  "tip.wuxia_rpg.whirlwind_manual": "Three shuriken in a fan. Equip from the training screen",
  "item.wuxia_rpg.unrefined_restoration_pill": "Unrefined Lesser Restoration Pill",
  "tip.wuxia_rpg.unrefined_restoration_pill": "→ Lesser Restoration Pill · Restore 12 HP and 40 Qi. +10 maximum Qi for the first three doses.",
  "item.wuxia_rpg.restoration_pill": "Lesser Restoration Pill",
  "tip.wuxia_rpg.restoration_pill": "Restore 12 HP and 40 Qi. +10 maximum Qi for the first three doses.",
  "item.wuxia_rpg.unrefined_solar_pill": "Unrefined Solar Pill",
  "tip.wuxia_rpg.unrefined_solar_pill": "→ Solar Pill · Fire arts +30% and fire resistance for 60s.",
  "item.wuxia_rpg.solar_pill": "Solar Pill",
  "tip.wuxia_rpg.solar_pill": "Fire arts +30% and fire resistance for 60s.",
  "effect.wuxia_rpg.solar": "Solar Qi",
  "item.wuxia_rpg.unrefined_blood_fiend_pill": "Unrefined Blood Fiend Pill",
  "tip.wuxia_rpg.unrefined_blood_fiend_pill": "→ Blood Fiend Pill · Attack +35%, critical chance +25 points for 20s. Lose 1 HP per 2s, down to 1.",
  "item.wuxia_rpg.blood_fiend_pill": "Blood Fiend Pill",
  "tip.wuxia_rpg.blood_fiend_pill": "Attack +35%, critical chance +25 points for 20s. Lose 1 HP per 2s, down to 1.",
  "effect.wuxia_rpg.blood_fiend": "Blood Frenzy",
  "item.wuxia_rpg.unrefined_glacial_pill": "Unrefined Glacial Pill",
  "tip.wuxia_rpg.unrefined_glacial_pill": "→ Glacial Pill · Ice arts +30%, armor +4 and fire resistance for 60s.",
  "item.wuxia_rpg.glacial_pill": "Glacial Pill",
  "tip.wuxia_rpg.glacial_pill": "Ice arts +30%, armor +4 and fire resistance for 60s.",
  "effect.wuxia_rpg.glacial": "Glacial Qi",
  "item.wuxia_rpg.unrefined_marrow_pill": "Unrefined Marrow Cleansing Pill",
  "tip.wuxia_rpg.unrefined_marrow_pill": "→ Marrow Cleansing Pill · Permanent +1 attack and +2 max HP, up to three doses.",
  "item.wuxia_rpg.marrow_pill": "Marrow Cleansing Pill",
  "tip.wuxia_rpg.marrow_pill": "Permanent +1 attack and +2 max HP, up to three doses.",
  "biome.wuxia_rpg.volcanic_peaks": "Huashan Peaks",
  "biome.wuxia_rpg.demonic_wastes": "Demonic Wastes",
  "biome.wuxia_rpg.north_sea_ice": "North Sea Icefields",
  "biome.wuxia_rpg.central_plains": "Central Murim Plains",
  "block.wuxia_rpg.wild_plum_essence": "Wild Plum Essence",
  "block.wuxia_rpg.wild_blood_lotus": "Wild Blood Lotus",
  "block.wuxia_rpg.wild_thousand_year_snow_ginseng": "Wild Thousand Year Snow Ginseng",
  "block.wuxia_rpg.wild_thousand_year_lingzhi": "Wild Thousand Year Lingzhi"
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
  "tip.wuxia_rpg.whirlwind_manual": "암기술 · 수리검 삼방 투척 · K에서 장착",
  "item.wuxia_rpg.unrefined_restoration_pill": "미정련 소환단",
  "tip.wuxia_rpg.unrefined_restoration_pill": "→ 소환단 · 회복 · 체력 +12, 내공 +40, 내공 상한 +10 (최대 3회)",
  "item.wuxia_rpg.restoration_pill": "소환단",
  "tip.wuxia_rpg.restoration_pill": "회복 · 체력 +12, 내공 +40, 내공 상한 +10 (최대 3회)",
  "item.wuxia_rpg.unrefined_solar_pill": "미정련 화양단",
  "tip.wuxia_rpg.unrefined_solar_pill": "→ 화양단 · 화양 · 화염 무공 +30%, 화염 저항 60초",
  "item.wuxia_rpg.solar_pill": "화양단",
  "tip.wuxia_rpg.solar_pill": "화양 · 화염 무공 +30%, 화염 저항 60초",
  "effect.wuxia_rpg.solar": "화양진기",
  "item.wuxia_rpg.unrefined_blood_fiend_pill": "미정련 혈마단",
  "tip.wuxia_rpg.unrefined_blood_fiend_pill": "→ 혈마단 · 마성 · 20초간 공격 +35%, 치명타 +25%p · 2초마다 체력 −1 (최소 1)",
  "item.wuxia_rpg.blood_fiend_pill": "혈마단",
  "tip.wuxia_rpg.blood_fiend_pill": "마성 · 20초간 공격 +35%, 치명타 +25%p · 2초마다 체력 −1 (최소 1)",
  "effect.wuxia_rpg.blood_fiend": "혈마진기",
  "item.wuxia_rpg.unrefined_glacial_pill": "미정련 한빙단",
  "tip.wuxia_rpg.unrefined_glacial_pill": "→ 한빙단 · 한기 · 빙결 무공 +30%, 방어 +4, 화염 저항 60초",
  "item.wuxia_rpg.glacial_pill": "한빙단",
  "tip.wuxia_rpg.glacial_pill": "한기 · 빙결 무공 +30%, 방어 +4, 화염 저항 60초",
  "effect.wuxia_rpg.glacial": "한빙진기",
  "item.wuxia_rpg.unrefined_marrow_pill": "미정련 세수단",
  "tip.wuxia_rpg.unrefined_marrow_pill": "→ 세수단 · 세수 · 기본 공격력 +1, 최대 체력 +2 영구 증가 (최대 3회)",
  "item.wuxia_rpg.marrow_pill": "세수단",
  "tip.wuxia_rpg.marrow_pill": "세수 · 기본 공격력 +1, 최대 체력 +2 영구 증가 (최대 3회)",
  "biome.wuxia_rpg.volcanic_peaks": "화산파 매화고봉",
  "biome.wuxia_rpg.demonic_wastes": "마교 적혈황야",
  "biome.wuxia_rpg.north_sea_ice": "북해빙궁 빙원",
  "biome.wuxia_rpg.central_plains": "강호 중원 평원",
  "block.wuxia_rpg.wild_plum_essence": "야생 매화 꽃잎 정수",
  "block.wuxia_rpg.wild_blood_lotus": "야생 혈련",
  "block.wuxia_rpg.wild_thousand_year_snow_ginseng": "야생 만년설삼",
  "block.wuxia_rpg.wild_thousand_year_lingzhi": "야생 천년영지"
}
```

## src/main/resources/assets/wuxia_rpg/models/block/wild_blood_lotus.json

```json
{
  "textures": {
    "0": "wuxia_rpg:item/blood_lotus",
    "particle": "#0"
  },
  "gui_light": "front",
  "elements": [
    {
      "name": "꽃술",
      "from": [
        6.725,
        7.285,
        7.71
      ],
      "to": [
        9.275,
        9.835,
        10.29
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
      },
      "rotation": {
        "origin": [
          8,
          8.56,
          9
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "겉꽃잎 1",
      "from": [
        6.52,
        9.495,
        7.315
      ],
      "to": [
        9.48,
        13.445,
        8.685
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
      "name": "겉꽃잎 2",
      "from": [
        8.9737,
        8.4787,
        7.315
      ],
      "to": [
        11.9337,
        12.4287,
        8.685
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
      },
      "rotation": {
        "origin": [
          10.4537,
          10.4537,
          8
        ],
        "axis": "z",
        "angle": -45
      }
    },
    {
      "name": "속꽃잎 1",
      "from": [
        8.6006,
        8.1906,
        8.5
      ],
      "to": [
        10.5106,
        10.9206,
        9.54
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
      },
      "rotation": {
        "origin": [
          9.5556,
          9.5556,
          9.02
        ],
        "axis": "z",
        "angle": -45
      }
    },
    {
      "name": "겉꽃잎 3",
      "from": [
        9.495,
        6.52,
        7.315
      ],
      "to": [
        13.445,
        9.48,
        8.685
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
      "name": "겉꽃잎 4",
      "from": [
        8.9737,
        3.5713,
        7.315
      ],
      "to": [
        11.9337,
        7.5213,
        8.685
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
      },
      "rotation": {
        "origin": [
          10.4537,
          5.5463,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "속꽃잎 3",
      "from": [
        8.6006,
        5.0794,
        8.5
      ],
      "to": [
        10.5106,
        7.8094,
        9.54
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
      },
      "rotation": {
        "origin": [
          9.5556,
          6.4444,
          9.02
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "겉꽃잎 5",
      "from": [
        6.52,
        2.555,
        7.315
      ],
      "to": [
        9.48,
        6.505,
        8.685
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
      "name": "겉꽃잎 6",
      "from": [
        4.0663,
        3.5713,
        7.315
      ],
      "to": [
        7.0263,
        7.5213,
        8.685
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
      },
      "rotation": {
        "origin": [
          5.5463,
          5.5463,
          8
        ],
        "axis": "z",
        "angle": -45
      }
    },
    {
      "name": "속꽃잎 5",
      "from": [
        5.4894,
        5.0794,
        8.5
      ],
      "to": [
        7.3994,
        7.8094,
        9.54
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
      },
      "rotation": {
        "origin": [
          6.4444,
          6.4444,
          9.02
        ],
        "axis": "z",
        "angle": -45
      }
    },
    {
      "name": "겉꽃잎 7",
      "from": [
        2.555,
        6.52,
        7.315
      ],
      "to": [
        6.505,
        9.48,
        8.685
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
      "name": "겉꽃잎 8",
      "from": [
        4.0663,
        8.4787,
        7.315
      ],
      "to": [
        7.0263,
        12.4287,
        8.685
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
      },
      "rotation": {
        "origin": [
          5.5463,
          10.4537,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "속꽃잎 7",
      "from": [
        5.4894,
        8.1906,
        8.5
      ],
      "to": [
        7.3994,
        10.9206,
        9.54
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
      },
      "rotation": {
        "origin": [
          6.4444,
          9.5556,
          9.02
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "꽃심",
      "from": [
        7.32,
        7.88,
        10.29
      ],
      "to": [
        8.68,
        9.24,
        10.69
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
          8.56,
          10.49
        ],
        "axis": "z",
        "angle": 45
      }
    }
  ]
}
```

## src/main/resources/assets/wuxia_rpg/models/block/wild_plum_essence.json

```json
{
  "textures": {
    "0": "wuxia_rpg:item/plum_essence",
    "particle": "#0"
  },
  "gui_light": "front",
  "elements": [
    {
      "name": "꽃술",
      "from": [
        6.725,
        7.285,
        7.71
      ],
      "to": [
        9.275,
        9.835,
        10.29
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
      },
      "rotation": {
        "origin": [
          8,
          8.56,
          9
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "겉꽃잎 1",
      "from": [
        6.52,
        9.495,
        7.315
      ],
      "to": [
        9.48,
        13.445,
        8.685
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
      "name": "겉꽃잎 2",
      "from": [
        8.9737,
        8.4787,
        7.315
      ],
      "to": [
        11.9337,
        12.4287,
        8.685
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
      },
      "rotation": {
        "origin": [
          10.4537,
          10.4537,
          8
        ],
        "axis": "z",
        "angle": -45
      }
    },
    {
      "name": "속꽃잎 1",
      "from": [
        8.6006,
        8.1906,
        8.5
      ],
      "to": [
        10.5106,
        10.9206,
        9.54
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
          9.5556,
          9.5556,
          9.02
        ],
        "axis": "z",
        "angle": -45
      }
    },
    {
      "name": "겉꽃잎 3",
      "from": [
        9.495,
        6.52,
        7.315
      ],
      "to": [
        13.445,
        9.48,
        8.685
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
      "name": "겉꽃잎 4",
      "from": [
        8.9737,
        3.5713,
        7.315
      ],
      "to": [
        11.9337,
        7.5213,
        8.685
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
      },
      "rotation": {
        "origin": [
          10.4537,
          5.5463,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "속꽃잎 3",
      "from": [
        8.6006,
        5.0794,
        8.5
      ],
      "to": [
        10.5106,
        7.8094,
        9.54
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
          9.5556,
          6.4444,
          9.02
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "겉꽃잎 5",
      "from": [
        6.52,
        2.555,
        7.315
      ],
      "to": [
        9.48,
        6.505,
        8.685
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
      "name": "겉꽃잎 6",
      "from": [
        4.0663,
        3.5713,
        7.315
      ],
      "to": [
        7.0263,
        7.5213,
        8.685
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
      },
      "rotation": {
        "origin": [
          5.5463,
          5.5463,
          8
        ],
        "axis": "z",
        "angle": -45
      }
    },
    {
      "name": "속꽃잎 5",
      "from": [
        5.4894,
        5.0794,
        8.5
      ],
      "to": [
        7.3994,
        7.8094,
        9.54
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
          6.4444,
          6.4444,
          9.02
        ],
        "axis": "z",
        "angle": -45
      }
    },
    {
      "name": "겉꽃잎 7",
      "from": [
        2.555,
        6.52,
        7.315
      ],
      "to": [
        6.505,
        9.48,
        8.685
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
      "name": "겉꽃잎 8",
      "from": [
        4.0663,
        8.4787,
        7.315
      ],
      "to": [
        7.0263,
        12.4287,
        8.685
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
      },
      "rotation": {
        "origin": [
          5.5463,
          10.4537,
          8
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "속꽃잎 7",
      "from": [
        5.4894,
        8.1906,
        8.5
      ],
      "to": [
        7.3994,
        10.9206,
        9.54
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
          6.4444,
          9.5556,
          9.02
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "꽃심",
      "from": [
        7.32,
        7.88,
        10.29
      ],
      "to": [
        8.68,
        9.24,
        10.69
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
          8.56,
          10.49
        ],
        "axis": "z",
        "angle": 45
      }
    }
  ]
}
```

## src/main/resources/assets/wuxia_rpg/models/block/wild_thousand_year_lingzhi.json

```json
{
  "textures": {
    "0": "wuxia_rpg:item/thousand_year_lingzhi",
    "particle": "#0"
  },
  "gui_light": "front",
  "elements": [
    {
      "name": "영지 줄기",
      "from": [
        6.16,
        2.6,
        6.8
      ],
      "to": [
        8.36,
        9.4,
        9.2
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
          7.26,
          6,
          8
        ],
        "axis": "z",
        "angle": 22.5
      }
    },
    {
      "name": "줄기 밑동",
      "from": [
        6.72,
        2.675,
        6.225
      ],
      "to": [
        10.36,
        3.985,
        9.775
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
      "name": "영지 갓 1 층 1",
      "from": [
        2.585,
        9.875,
        5.5202
      ],
      "to": [
        10.215,
        10.885,
        10.4797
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
      "name": "영지 갓 1 층 2",
      "from": [
        2.7376,
        10.515,
        5.6194
      ],
      "to": [
        10.0624,
        11.525,
        10.3806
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
      "name": "영지 갓 1 층 3",
      "from": [
        3.4243,
        11.365,
        6.0658
      ],
      "to": [
        9.3757,
        12.375,
        9.9342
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
      "name": "영지 갓 1 층 4",
      "from": [
        4.3399,
        12.135,
        6.6609
      ],
      "to": [
        8.4601,
        13.145,
        9.3391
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
      "name": "영지 갓 2 층 1",
      "from": [
        7.83,
        7.915,
        7.008
      ],
      "to": [
        13.19,
        8.925,
        10.492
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
      "name": "영지 갓 2 층 2",
      "from": [
        7.9372,
        8.555,
        7.0777
      ],
      "to": [
        13.0828,
        9.565,
        10.4223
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
      "name": "영지 갓 2 층 3",
      "from": [
        8.4196,
        9.405,
        7.3912
      ],
      "to": [
        12.6004,
        10.415,
        10.1088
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
      "name": "영지 갓 2 층 4",
      "from": [
        9.0628,
        10.175,
        7.8093
      ],
      "to": [
        11.9572,
        11.185,
        9.6907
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

## src/main/resources/assets/wuxia_rpg/models/block/wild_thousand_year_snow_ginseng.json

```json
{
  "textures": {
    "0": "wuxia_rpg:item/thousand_year_snow_ginseng",
    "particle": "#0"
  },
  "gui_light": "front",
  "elements": [
    {
      "name": "설삼 뿌리",
      "from": [
        6.41,
        4.61,
        6.52
      ],
      "to": [
        9.59,
        10.61,
        9.48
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
      },
      "rotation": {
        "origin": [
          8,
          7.61,
          8
        ],
        "axis": "z",
        "angle": -22.5
      }
    },
    {
      "name": "설삼 줄기",
      "from": [
        8.42,
        8.92,
        7.68
      ],
      "to": [
        9.08,
        13.1,
        8.32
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
      "name": "왼쪽 잎",
      "from": [
        4.18,
        11.265,
        7.115
      ],
      "to": [
        8.62,
        13.075,
        8.885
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
      },
      "rotation": {
        "origin": [
          6.4,
          12.17,
          8
        ],
        "axis": "z",
        "angle": -22.5
      }
    },
    {
      "name": "왼쪽 잔뿌리",
      "from": [
        4.98,
        1.585,
        7.915
      ],
      "to": [
        5.8,
        5.955,
        8.845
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
          5.39,
          3.77,
          8.38
        ],
        "axis": "z",
        "angle": -22.5
      }
    },
    {
      "name": "왼쪽 곁뿌리",
      "from": [
        4.57,
        7.005,
        7.525
      ],
      "to": [
        7.37,
        7.955,
        8.975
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
      },
      "rotation": {
        "origin": [
          5.97,
          7.48,
          8.25
        ],
        "axis": "z",
        "angle": 22.5
      }
    },
    {
      "name": "왼쪽 열매",
      "from": [
        7.29,
        12.985,
        7.98
      ],
      "to": [
        8.55,
        14.235,
        9.44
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
          7.92,
          13.61,
          8.71
        ],
        "axis": "z",
        "angle": 45
      }
    },
    {
      "name": "오른쪽 잎",
      "from": [
        8.58,
        11.265,
        7.115
      ],
      "to": [
        13.02,
        13.075,
        8.885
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
      },
      "rotation": {
        "origin": [
          10.8,
          12.17,
          8
        ],
        "axis": "z",
        "angle": 22.5
      }
    },
    {
      "name": "오른쪽 잔뿌리",
      "from": [
        8.72,
        1.585,
        7.915
      ],
      "to": [
        9.54,
        5.955,
        8.845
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
          9.13,
          3.77,
          8.38
        ],
        "axis": "z",
        "angle": 22.5
      }
    },
    {
      "name": "오른쪽 곁뿌리",
      "from": [
        8.63,
        7.005,
        7.525
      ],
      "to": [
        11.43,
        7.955,
        8.975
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
      },
      "rotation": {
        "origin": [
          10.03,
          7.48,
          8.25
        ],
        "axis": "z",
        "angle": -22.5
      }
    },
    {
      "name": "오른쪽 열매",
      "from": [
        8.89,
        12.985,
        7.98
      ],
      "to": [
        10.15,
        14.235,
        9.44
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
          9.52,
          13.61,
          8.71
        ],
        "axis": "z",
        "angle": 45
      }
    }
  ]
}
```

## src/main/resources/data/minecraft/tags/worldgen/biome/is_overworld.json

```json
{
  "replace": false,
  "values": [
    "wuxia_rpg:volcanic_peaks",
    "wuxia_rpg:demonic_wastes",
    "wuxia_rpg:north_sea_ice",
    "wuxia_rpg:central_plains"
  ]
}
```

## src/main/resources/data/wuxia_rpg/loot_table/blocks/wild_blood_lotus.json

```json
{
  "type": "minecraft:block",
  "pools": [
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:blood_lotus",
          "weight": 1
        }
      ]
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/loot_table/blocks/wild_plum_essence.json

```json
{
  "type": "minecraft:block",
  "pools": [
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:plum_essence",
          "weight": 1
        }
      ]
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/loot_table/blocks/wild_thousand_year_lingzhi.json

```json
{
  "type": "minecraft:block",
  "pools": [
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:thousand_year_lingzhi",
          "weight": 1
        }
      ]
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/loot_table/blocks/wild_thousand_year_snow_ginseng.json

```json
{
  "type": "minecraft:block",
  "pools": [
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:thousand_year_snow_ginseng",
          "weight": 1
        }
      ]
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/loot_table/chests/central_village.json

```json
{
  "type": "minecraft:chest",
  "pools": [
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:thousand_year_lingzhi",
          "weight": 1,
          "functions": [
            {
              "function": "minecraft:set_count",
              "count": {
                "type": "minecraft:uniform",
                "min": 1,
                "max": 3
              }
            }
          ]
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:white_jade",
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
          "chance": 0.45
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:healing_talisman",
          "weight": 1
        }
      ],
      "conditions": [
        {
          "condition": "minecraft:random_chance",
          "chance": 0.15
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:silver_tael",
          "weight": 1,
          "functions": [
            {
              "function": "minecraft:set_count",
              "count": {
                "type": "minecraft:uniform",
                "min": 1,
                "max": 4
              }
            }
          ]
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:gold_tael",
          "weight": 1
        }
      ],
      "conditions": [
        {
          "condition": "minecraft:random_chance",
          "chance": 0.08
        }
      ]
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/loot_table/chests/demon_village.json

```json
{
  "type": "minecraft:chest",
  "pools": [
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:blood_lotus",
          "weight": 1,
          "functions": [
            {
              "function": "minecraft:set_count",
              "count": {
                "type": "minecraft:uniform",
                "min": 1,
                "max": 3
              }
            }
          ]
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:demonic_blood_crystal",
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
          "chance": 0.45
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:detonation_talisman",
          "weight": 1
        }
      ],
      "conditions": [
        {
          "condition": "minecraft:random_chance",
          "chance": 0.15
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:silver_tael",
          "weight": 1,
          "functions": [
            {
              "function": "minecraft:set_count",
              "count": {
                "type": "minecraft:uniform",
                "min": 1,
                "max": 4
              }
            }
          ]
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:gold_tael",
          "weight": 1
        }
      ],
      "conditions": [
        {
          "condition": "minecraft:random_chance",
          "chance": 0.08
        }
      ]
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/loot_table/chests/demonic_citadel.json

```json
{
  "type": "minecraft:chest",
  "pools": [
    {
      "rolls": 3,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:wooden_sword",
          "weight": 10
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:copper_coin",
          "weight": 10
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:wound_ointment",
          "weight": 10
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:black_iron_ore",
          "weight": 10
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:azure_steel_sword",
          "weight": 4
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:clear_mind_pill",
          "weight": 4
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:silver_tael",
          "weight": 4
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:black_iron_ingot",
          "weight": 4
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:heaven_sword",
          "weight": 1
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:dragon_slayer_saber",
          "weight": 1
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:immortal_peach",
          "weight": 1
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:gold_tael",
          "weight": 1
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:loot_table",
          "value": "wuxia_rpg:chests/demon_village"
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:seal_talisman",
          "weight": 1
        }
      ],
      "conditions": [
        {
          "condition": "minecraft:random_chance",
          "chance": 0.35
        }
      ]
    },
    {
      "rolls": 1,
      "conditions": [
        {
          "condition": "minecraft:random_chance",
          "chance": 0.3333333333333333
        }
      ],
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:blood_demon_saber",
          "weight": 1
        }
      ]
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/loot_table/chests/huashan_sect.json

```json
{
  "type": "minecraft:chest",
  "pools": [
    {
      "rolls": 3,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:wooden_sword",
          "weight": 10
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:copper_coin",
          "weight": 10
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:wound_ointment",
          "weight": 10
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:black_iron_ore",
          "weight": 10
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:azure_steel_sword",
          "weight": 4
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:clear_mind_pill",
          "weight": 4
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:silver_tael",
          "weight": 4
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:black_iron_ingot",
          "weight": 4
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:heaven_sword",
          "weight": 1
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:dragon_slayer_saber",
          "weight": 1
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:immortal_peach",
          "weight": 1
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:gold_tael",
          "weight": 1
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:loot_table",
          "value": "wuxia_rpg:chests/huashan_village"
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:seal_talisman",
          "weight": 1
        }
      ],
      "conditions": [
        {
          "condition": "minecraft:random_chance",
          "chance": 0.35
        }
      ]
    },
    {
      "rolls": 1,
      "conditions": [
        {
          "condition": "minecraft:random_chance",
          "chance": 0.5
        }
      ],
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:plum_blossom_sword",
          "weight": 1
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:plum_shuriken",
          "weight": 1
        }
      ]
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/loot_table/chests/huashan_village.json

```json
{
  "type": "minecraft:chest",
  "pools": [
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:plum_essence",
          "weight": 1,
          "functions": [
            {
              "function": "minecraft:set_count",
              "count": {
                "type": "minecraft:uniform",
                "min": 1,
                "max": 3
              }
            }
          ]
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "minecraft:blaze_powder",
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
          "chance": 0.45
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:fire_talisman",
          "weight": 1
        }
      ],
      "conditions": [
        {
          "condition": "minecraft:random_chance",
          "chance": 0.15
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:silver_tael",
          "weight": 1,
          "functions": [
            {
              "function": "minecraft:set_count",
              "count": {
                "type": "minecraft:uniform",
                "min": 1,
                "max": 4
              }
            }
          ]
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:gold_tael",
          "weight": 1
        }
      ],
      "conditions": [
        {
          "condition": "minecraft:random_chance",
          "chance": 0.08
        }
      ]
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/loot_table/chests/ice_cavern.json

```json
{
  "type": "minecraft:chest",
  "pools": [
    {
      "rolls": 3,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:wooden_sword",
          "weight": 10
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:copper_coin",
          "weight": 10
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:wound_ointment",
          "weight": 10
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:black_iron_ore",
          "weight": 10
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:azure_steel_sword",
          "weight": 4
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:clear_mind_pill",
          "weight": 4
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:silver_tael",
          "weight": 4
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:black_iron_ingot",
          "weight": 4
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:heaven_sword",
          "weight": 1
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:dragon_slayer_saber",
          "weight": 1
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:immortal_peach",
          "weight": 1
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:gold_tael",
          "weight": 1
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:loot_table",
          "value": "wuxia_rpg:chests/ice_palace_village"
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:seal_talisman",
          "weight": 1
        }
      ],
      "conditions": [
        {
          "condition": "minecraft:random_chance",
          "chance": 0.35
        }
      ]
    },
    {
      "rolls": 1,
      "conditions": [
        {
          "condition": "minecraft:random_chance",
          "chance": 0.25
        }
      ],
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:ice_soul_knuckle",
          "weight": 1
        }
      ]
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/loot_table/chests/ice_palace_village.json

```json
{
  "type": "minecraft:chest",
  "pools": [
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:thousand_year_snow_ginseng",
          "weight": 1,
          "functions": [
            {
              "function": "minecraft:set_count",
              "count": {
                "type": "minecraft:uniform",
                "min": 1,
                "max": 3
              }
            }
          ]
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:frost_jade",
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
          "chance": 0.45
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:ice_talisman",
          "weight": 1
        }
      ],
      "conditions": [
        {
          "condition": "minecraft:random_chance",
          "chance": 0.15
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:silver_tael",
          "weight": 1,
          "functions": [
            {
              "function": "minecraft:set_count",
              "count": {
                "type": "minecraft:uniform",
                "min": 1,
                "max": 4
              }
            }
          ]
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:gold_tael",
          "weight": 1
        }
      ],
      "conditions": [
        {
          "condition": "minecraft:random_chance",
          "chance": 0.08
        }
      ]
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/loot_table/chests/inn.json

```json
{
  "type": "minecraft:chest",
  "pools": [
    {
      "rolls": 3,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:wooden_sword",
          "weight": 10
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:copper_coin",
          "weight": 10
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:wound_ointment",
          "weight": 10
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:black_iron_ore",
          "weight": 10
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:azure_steel_sword",
          "weight": 4
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:clear_mind_pill",
          "weight": 4
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:silver_tael",
          "weight": 4
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:black_iron_ingot",
          "weight": 4
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:heaven_sword",
          "weight": 1
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:dragon_slayer_saber",
          "weight": 1
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:immortal_peach",
          "weight": 1
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:gold_tael",
          "weight": 1
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:loot_table",
          "value": "wuxia_rpg:chests/central_village"
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:seal_talisman",
          "weight": 1
        }
      ],
      "conditions": [
        {
          "condition": "minecraft:random_chance",
          "chance": 0.35
        }
      ]
    },
    {
      "rolls": 1,
      "conditions": [
        {
          "condition": "minecraft:random_chance",
          "chance": 0.75
        }
      ],
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:wound_ointment",
          "weight": 1
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:iron_wuxia_sword",
          "weight": 1
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:copper_coin",
          "weight": 1
        }
      ]
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/loot_table/chests/north_palace.json

```json
{
  "type": "minecraft:chest",
  "pools": [
    {
      "rolls": 3,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:wooden_sword",
          "weight": 10
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:copper_coin",
          "weight": 10
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:wound_ointment",
          "weight": 10
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:black_iron_ore",
          "weight": 10
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:azure_steel_sword",
          "weight": 4
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:clear_mind_pill",
          "weight": 4
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:silver_tael",
          "weight": 4
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:black_iron_ingot",
          "weight": 4
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:heaven_sword",
          "weight": 1
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:dragon_slayer_saber",
          "weight": 1
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:immortal_peach",
          "weight": 1
        },
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:gold_tael",
          "weight": 1
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:loot_table",
          "value": "wuxia_rpg:chests/ice_palace_village"
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:seal_talisman",
          "weight": 1
        }
      ],
      "conditions": [
        {
          "condition": "minecraft:random_chance",
          "chance": 0.35
        }
      ]
    },
    {
      "rolls": 1,
      "entries": [
        {
          "type": "minecraft:item",
          "name": "wuxia_rpg:faction_token",
          "weight": 1
        }
      ]
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/structure/central_village.nbt

SHA-256  6db0e496796985d37d2a06542687e8555910a6e9c2f56e1d22e10221cd9e3547

## src/main/resources/data/wuxia_rpg/structure/demon_village.nbt

SHA-256  7fc6e0e596e9cce60953492548c73ad2e489adc2ca59d39408a884e8a164aac2

## src/main/resources/data/wuxia_rpg/structure/huashan_village.nbt

SHA-256  7d7d5dd0d08687afeff3047ed6ff8fe3a6824fc7b0c9c6c7669e761b837020c5

## src/main/resources/data/wuxia_rpg/structure/ice_palace_village.nbt

SHA-256  f387052761aee277346dc7dc00ab8ae621a87dcf8e1491fef66f2c733d7fa2f5

## src/main/resources/data/wuxia_rpg/tags/worldgen/biome/central_village.json

```json
{
  "values": [
    "wuxia_rpg:central_plains"
  ]
}
```

## src/main/resources/data/wuxia_rpg/tags/worldgen/biome/demon_village.json

```json
{
  "values": [
    "wuxia_rpg:demonic_wastes"
  ]
}
```

## src/main/resources/data/wuxia_rpg/tags/worldgen/biome/huashan_village.json

```json
{
  "values": [
    "wuxia_rpg:volcanic_peaks"
  ]
}
```

## src/main/resources/data/wuxia_rpg/tags/worldgen/biome/ice_palace_village.json

```json
{
  "values": [
    "wuxia_rpg:north_sea_ice"
  ]
}
```

## src/main/resources/data/wuxia_rpg/tags/worldgen/biome/spawns/bandit_warrior.json

```json
{
  "values": [
    "minecraft:forest",
    "minecraft:plains",
    "minecraft:meadow",
    "wuxia_rpg:volcanic_peaks",
    "wuxia_rpg:central_plains"
  ]
}
```

## src/main/resources/data/wuxia_rpg/tags/worldgen/biome/spawns/demonic_footman.json

```json
{
  "values": [
    "minecraft:badlands",
    "minecraft:eroded_badlands",
    "minecraft:wooded_badlands",
    "wuxia_rpg:demonic_wastes"
  ]
}
```

## src/main/resources/data/wuxia_rpg/tags/worldgen/biome/spawns/frost_beast.json

```json
{
  "values": [
    "minecraft:frozen_peaks",
    "minecraft:snowy_slopes",
    "minecraft:snowy_plains",
    "wuxia_rpg:north_sea_ice"
  ]
}
```

## src/main/resources/data/wuxia_rpg/tags/worldgen/biome/spawns/rogue_assassin.json

```json
{
  "values": [
    "minecraft:bamboo_jungle",
    "minecraft:swamp",
    "minecraft:mangrove_swamp",
    "wuxia_rpg:central_plains"
  ]
}
```

## src/main/resources/data/wuxia_rpg/tags/worldgen/structure/central_village.json

```json
{
  "values": [
    "wuxia_rpg:central_village"
  ]
}
```

## src/main/resources/data/wuxia_rpg/tags/worldgen/structure/demon_village.json

```json
{
  "values": [
    "wuxia_rpg:demon_village"
  ]
}
```

## src/main/resources/data/wuxia_rpg/tags/worldgen/structure/huashan_village.json

```json
{
  "values": [
    "wuxia_rpg:huashan_village"
  ]
}
```

## src/main/resources/data/wuxia_rpg/tags/worldgen/structure/ice_palace_village.json

```json
{
  "values": [
    "wuxia_rpg:ice_palace_village"
  ]
}
```

## src/main/resources/data/wuxia_rpg/worldgen/biome/central_plains.json

```json
{
  "has_precipitation": true,
  "temperature": 0.82,
  "downfall": 0.8,
  "effects": {
    "sky_color": 8699632,
    "fog_color": 12576479,
    "water_color": 3251353,
    "water_fog_color": 811366,
    "grass_color": 8565853,
    "foliage_color": 5545559
  },
  "carvers": {
    "air": [
      "minecraft:cave",
      "minecraft:cave_extra_underground",
      "minecraft:canyon"
    ]
  },
  "features": [
    [],
    [
      "minecraft:lake_lava_underground",
      "minecraft:lake_lava_surface"
    ],
    [
      "minecraft:amethyst_geode"
    ],
    [
      "minecraft:monster_room",
      "minecraft:monster_room_deep"
    ],
    [],
    [],
    [
      "minecraft:ore_dirt",
      "minecraft:ore_gravel",
      "minecraft:ore_granite_upper",
      "minecraft:ore_granite_lower",
      "minecraft:ore_diorite_upper",
      "minecraft:ore_diorite_lower",
      "minecraft:ore_andesite_upper",
      "minecraft:ore_andesite_lower",
      "minecraft:ore_tuff",
      "minecraft:ore_coal_upper",
      "minecraft:ore_coal_lower",
      "minecraft:ore_iron_upper",
      "minecraft:ore_iron_middle",
      "minecraft:ore_iron_small",
      "minecraft:ore_gold",
      "minecraft:ore_gold_lower",
      "minecraft:ore_redstone",
      "minecraft:ore_redstone_lower",
      "minecraft:ore_diamond",
      "minecraft:ore_diamond_medium",
      "minecraft:ore_diamond_large",
      "minecraft:ore_diamond_buried",
      "minecraft:ore_lapis",
      "minecraft:ore_lapis_buried",
      "minecraft:ore_copper",
      "minecraft:ore_magma"
    ],
    [],
    [
      "minecraft:spring_water",
      "minecraft:spring_lava"
    ],
    [
      "minecraft:glow_lichen",
      "wuxia_rpg:central_plains_groves",
      "minecraft:patch_grass_plain",
      "wuxia_rpg:regional_flora"
    ],
    [
      "minecraft:freeze_top_layer"
    ]
  ],
  "spawn_costs": {},
  "spawners": {
    "creature": [
      {
        "type": "minecraft:sheep",
        "weight": 12,
        "minCount": 4,
        "maxCount": 4
      },
      {
        "type": "minecraft:cow",
        "weight": 8,
        "minCount": 4,
        "maxCount": 4
      },
      {
        "type": "minecraft:chicken",
        "weight": 10,
        "minCount": 4,
        "maxCount": 4
      },
      {
        "type": "minecraft:pig",
        "weight": 10,
        "minCount": 4,
        "maxCount": 4
      },
      {
        "type": "minecraft:horse",
        "weight": 5,
        "minCount": 2,
        "maxCount": 5
      }
    ],
    "ambient": [
      {
        "type": "minecraft:bat",
        "weight": 10,
        "minCount": 8,
        "maxCount": 8
      }
    ],
    "monster": [
      {
        "type": "minecraft:spider",
        "weight": 100,
        "minCount": 4,
        "maxCount": 4
      },
      {
        "type": "minecraft:zombie",
        "weight": 95,
        "minCount": 4,
        "maxCount": 4
      },
      {
        "type": "minecraft:skeleton",
        "weight": 100,
        "minCount": 4,
        "maxCount": 4
      },
      {
        "type": "minecraft:creeper",
        "weight": 100,
        "minCount": 4,
        "maxCount": 4
      },
      {
        "type": "minecraft:enderman",
        "weight": 10,
        "minCount": 1,
        "maxCount": 4
      },
      {
        "type": "minecraft:witch",
        "weight": 5,
        "minCount": 1,
        "maxCount": 1
      },
      {
        "type": "minecraft:slime",
        "weight": 100,
        "minCount": 4,
        "maxCount": 4
      }
    ]
  }
}
```

## src/main/resources/data/wuxia_rpg/worldgen/biome/demonic_wastes.json

```json
{
  "has_precipitation": false,
  "temperature": 1.6,
  "downfall": 0.0,
  "effects": {
    "sky_color": 14383196,
    "fog_color": 10771045,
    "water_color": 6822962,
    "water_fog_color": 4855598,
    "grass_color": 10175285,
    "foliage_color": 11087927
  },
  "carvers": {
    "air": [
      "minecraft:cave",
      "minecraft:cave_extra_underground",
      "minecraft:canyon"
    ]
  },
  "features": [
    [],
    [
      "minecraft:lake_lava_underground",
      "minecraft:lake_lava_surface"
    ],
    [
      "minecraft:amethyst_geode"
    ],
    [
      "minecraft:monster_room",
      "minecraft:monster_room_deep"
    ],
    [],
    [],
    [
      "minecraft:ore_dirt",
      "minecraft:ore_gravel",
      "minecraft:ore_granite_upper",
      "minecraft:ore_granite_lower",
      "minecraft:ore_diorite_upper",
      "minecraft:ore_diorite_lower",
      "minecraft:ore_andesite_upper",
      "minecraft:ore_andesite_lower",
      "minecraft:ore_tuff",
      "minecraft:ore_coal_upper",
      "minecraft:ore_coal_lower",
      "minecraft:ore_iron_upper",
      "minecraft:ore_iron_middle",
      "minecraft:ore_iron_small",
      "minecraft:ore_gold",
      "minecraft:ore_gold_lower",
      "minecraft:ore_redstone",
      "minecraft:ore_redstone_lower",
      "minecraft:ore_diamond",
      "minecraft:ore_diamond_medium",
      "minecraft:ore_diamond_large",
      "minecraft:ore_diamond_buried",
      "minecraft:ore_lapis",
      "minecraft:ore_lapis_buried",
      "minecraft:ore_copper",
      "minecraft:ore_magma"
    ],
    [],
    [
      "minecraft:spring_water",
      "minecraft:spring_lava"
    ],
    [
      "minecraft:glow_lichen",
      "wuxia_rpg:regional_flora"
    ],
    [
      "minecraft:freeze_top_layer"
    ]
  ],
  "spawn_costs": {},
  "spawners": {
    "creature": [
      {
        "type": "minecraft:rabbit",
        "weight": 4,
        "minCount": 2,
        "maxCount": 3
      }
    ],
    "ambient": [
      {
        "type": "minecraft:bat",
        "weight": 10,
        "minCount": 8,
        "maxCount": 8
      }
    ],
    "monster": [
      {
        "type": "minecraft:spider",
        "weight": 100,
        "minCount": 4,
        "maxCount": 4
      },
      {
        "type": "minecraft:zombie",
        "weight": 95,
        "minCount": 4,
        "maxCount": 4
      },
      {
        "type": "minecraft:skeleton",
        "weight": 100,
        "minCount": 4,
        "maxCount": 4
      },
      {
        "type": "minecraft:creeper",
        "weight": 100,
        "minCount": 4,
        "maxCount": 4
      },
      {
        "type": "minecraft:enderman",
        "weight": 10,
        "minCount": 1,
        "maxCount": 4
      },
      {
        "type": "minecraft:witch",
        "weight": 5,
        "minCount": 1,
        "maxCount": 1
      },
      {
        "type": "minecraft:slime",
        "weight": 100,
        "minCount": 4,
        "maxCount": 4
      }
    ]
  }
}
```

## src/main/resources/data/wuxia_rpg/worldgen/biome/north_sea_ice.json

```json
{
  "has_precipitation": true,
  "temperature": -0.6,
  "downfall": 0.85,
  "effects": {
    "sky_color": 10141404,
    "fog_color": 14284031,
    "water_color": 2653107,
    "water_fog_color": 476785,
    "grass_color": 11851485,
    "foliage_color": 8306371
  },
  "carvers": {
    "air": [
      "minecraft:cave",
      "minecraft:cave_extra_underground",
      "minecraft:canyon"
    ]
  },
  "features": [
    [],
    [
      "minecraft:lake_lava_underground",
      "minecraft:lake_lava_surface"
    ],
    [
      "minecraft:amethyst_geode"
    ],
    [
      "minecraft:monster_room",
      "minecraft:monster_room_deep"
    ],
    [],
    [],
    [
      "minecraft:ore_dirt",
      "minecraft:ore_gravel",
      "minecraft:ore_granite_upper",
      "minecraft:ore_granite_lower",
      "minecraft:ore_diorite_upper",
      "minecraft:ore_diorite_lower",
      "minecraft:ore_andesite_upper",
      "minecraft:ore_andesite_lower",
      "minecraft:ore_tuff",
      "minecraft:ore_coal_upper",
      "minecraft:ore_coal_lower",
      "minecraft:ore_iron_upper",
      "minecraft:ore_iron_middle",
      "minecraft:ore_iron_small",
      "minecraft:ore_gold",
      "minecraft:ore_gold_lower",
      "minecraft:ore_redstone",
      "minecraft:ore_redstone_lower",
      "minecraft:ore_diamond",
      "minecraft:ore_diamond_medium",
      "minecraft:ore_diamond_large",
      "minecraft:ore_diamond_buried",
      "minecraft:ore_lapis",
      "minecraft:ore_lapis_buried",
      "minecraft:ore_copper",
      "minecraft:ore_magma"
    ],
    [],
    [
      "minecraft:spring_water",
      "minecraft:spring_lava"
    ],
    [
      "minecraft:glow_lichen",
      "minecraft:patch_grass_plain",
      "wuxia_rpg:regional_flora"
    ],
    [
      "minecraft:freeze_top_layer"
    ]
  ],
  "spawn_costs": {},
  "spawners": {
    "creature": [
      {
        "type": "minecraft:polar_bear",
        "weight": 1,
        "minCount": 1,
        "maxCount": 2
      },
      {
        "type": "minecraft:rabbit",
        "weight": 8,
        "minCount": 2,
        "maxCount": 3
      },
      {
        "type": "minecraft:fox",
        "weight": 3,
        "minCount": 1,
        "maxCount": 2
      }
    ],
    "ambient": [
      {
        "type": "minecraft:bat",
        "weight": 10,
        "minCount": 8,
        "maxCount": 8
      }
    ],
    "monster": [
      {
        "type": "minecraft:spider",
        "weight": 100,
        "minCount": 4,
        "maxCount": 4
      },
      {
        "type": "minecraft:zombie",
        "weight": 95,
        "minCount": 4,
        "maxCount": 4
      },
      {
        "type": "minecraft:skeleton",
        "weight": 100,
        "minCount": 4,
        "maxCount": 4
      },
      {
        "type": "minecraft:creeper",
        "weight": 100,
        "minCount": 4,
        "maxCount": 4
      },
      {
        "type": "minecraft:enderman",
        "weight": 10,
        "minCount": 1,
        "maxCount": 4
      },
      {
        "type": "minecraft:witch",
        "weight": 5,
        "minCount": 1,
        "maxCount": 1
      },
      {
        "type": "minecraft:slime",
        "weight": 100,
        "minCount": 4,
        "maxCount": 4
      }
    ]
  }
}
```

## src/main/resources/data/wuxia_rpg/worldgen/biome/volcanic_peaks.json

```json
{
  "has_precipitation": true,
  "temperature": 0.65,
  "downfall": 0.65,
  "effects": {
    "sky_color": 15838894,
    "fog_color": 15194349,
    "water_color": 3701650,
    "water_fog_color": 1459806,
    "grass_color": 13799765,
    "foliage_color": 15500440
  },
  "carvers": {
    "air": [
      "minecraft:cave",
      "minecraft:cave_extra_underground",
      "minecraft:canyon"
    ]
  },
  "features": [
    [],
    [
      "minecraft:lake_lava_underground",
      "minecraft:lake_lava_surface"
    ],
    [
      "minecraft:amethyst_geode"
    ],
    [
      "minecraft:monster_room",
      "minecraft:monster_room_deep"
    ],
    [],
    [],
    [
      "minecraft:ore_dirt",
      "minecraft:ore_gravel",
      "minecraft:ore_granite_upper",
      "minecraft:ore_granite_lower",
      "minecraft:ore_diorite_upper",
      "minecraft:ore_diorite_lower",
      "minecraft:ore_andesite_upper",
      "minecraft:ore_andesite_lower",
      "minecraft:ore_tuff",
      "minecraft:ore_coal_upper",
      "minecraft:ore_coal_lower",
      "minecraft:ore_iron_upper",
      "minecraft:ore_iron_middle",
      "minecraft:ore_iron_small",
      "minecraft:ore_gold",
      "minecraft:ore_gold_lower",
      "minecraft:ore_redstone",
      "minecraft:ore_redstone_lower",
      "minecraft:ore_diamond",
      "minecraft:ore_diamond_medium",
      "minecraft:ore_diamond_large",
      "minecraft:ore_diamond_buried",
      "minecraft:ore_lapis",
      "minecraft:ore_lapis_buried",
      "minecraft:ore_copper",
      "minecraft:ore_magma"
    ],
    [],
    [
      "minecraft:spring_water",
      "minecraft:spring_lava"
    ],
    [
      "minecraft:glow_lichen",
      "wuxia_rpg:volcanic_peaks_groves",
      "minecraft:patch_grass_plain",
      "wuxia_rpg:regional_flora"
    ],
    [
      "minecraft:freeze_top_layer"
    ]
  ],
  "spawn_costs": {},
  "spawners": {
    "creature": [
      {
        "type": "minecraft:goat",
        "weight": 8,
        "minCount": 1,
        "maxCount": 3
      },
      {
        "type": "minecraft:rabbit",
        "weight": 4,
        "minCount": 2,
        "maxCount": 4
      },
      {
        "type": "minecraft:sheep",
        "weight": 8,
        "minCount": 2,
        "maxCount": 3
      }
    ],
    "ambient": [
      {
        "type": "minecraft:bat",
        "weight": 10,
        "minCount": 8,
        "maxCount": 8
      }
    ],
    "monster": [
      {
        "type": "minecraft:spider",
        "weight": 100,
        "minCount": 4,
        "maxCount": 4
      },
      {
        "type": "minecraft:zombie",
        "weight": 95,
        "minCount": 4,
        "maxCount": 4
      },
      {
        "type": "minecraft:skeleton",
        "weight": 100,
        "minCount": 4,
        "maxCount": 4
      },
      {
        "type": "minecraft:creeper",
        "weight": 100,
        "minCount": 4,
        "maxCount": 4
      },
      {
        "type": "minecraft:enderman",
        "weight": 10,
        "minCount": 1,
        "maxCount": 4
      },
      {
        "type": "minecraft:witch",
        "weight": 5,
        "minCount": 1,
        "maxCount": 1
      },
      {
        "type": "minecraft:slime",
        "weight": 100,
        "minCount": 4,
        "maxCount": 4
      }
    ]
  }
}
```

## src/main/resources/data/wuxia_rpg/worldgen/configured_feature/regional_flora.json

```json
{
  "type": "wuxia_rpg:regional_flora",
  "config": {}
}
```

## src/main/resources/data/wuxia_rpg/worldgen/placed_feature/central_plains_groves.json

```json
{
  "feature": "minecraft:bamboo_some_podzol",
  "placement": [
    {
      "type": "minecraft:count",
      "count": 3
    },
    {
      "type": "minecraft:in_square"
    },
    {
      "type": "minecraft:heightmap",
      "heightmap": "WORLD_SURFACE_WG"
    },
    {
      "type": "minecraft:block_predicate_filter",
      "predicate": {
        "type": "minecraft:matching_blocks",
        "offset": [
          0,
          -1,
          0
        ],
        "blocks": [
          "minecraft:grass_block",
          "minecraft:dirt",
          "minecraft:coarse_dirt",
          "minecraft:podzol"
        ]
      }
    },
    {
      "type": "minecraft:biome"
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/worldgen/placed_feature/regional_flora.json

```json
{
  "feature": "wuxia_rpg:regional_flora",
  "placement": []
}
```

## src/main/resources/data/wuxia_rpg/worldgen/placed_feature/volcanic_peaks_groves.json

```json
{
  "feature": "minecraft:cherry",
  "placement": [
    {
      "type": "minecraft:count",
      "count": 2
    },
    {
      "type": "minecraft:in_square"
    },
    {
      "type": "minecraft:heightmap",
      "heightmap": "WORLD_SURFACE_WG"
    },
    {
      "type": "minecraft:block_predicate_filter",
      "predicate": {
        "type": "minecraft:matching_blocks",
        "offset": [
          0,
          -1,
          0
        ],
        "blocks": [
          "minecraft:grass_block",
          "minecraft:dirt",
          "minecraft:coarse_dirt",
          "minecraft:podzol"
        ]
      }
    },
    {
      "type": "minecraft:biome"
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/worldgen/structure/central_village.json

```json
{
  "type": "wuxia_rpg:sect_jigsaw",
  "biomes": "#wuxia_rpg:central_village",
  "start_pool": "wuxia_rpg:central_village",
  "min_y": 64,
  "max_y": 242,
  "slope": 9,
  "step": "surface_structures",
  "spawn_overrides": {},
  "terrain_adaptation": "beard_box"
}
```

## src/main/resources/data/wuxia_rpg/worldgen/structure/demon_village.json

```json
{
  "type": "wuxia_rpg:sect_jigsaw",
  "biomes": "#wuxia_rpg:demon_village",
  "start_pool": "wuxia_rpg:demon_village",
  "min_y": 64,
  "max_y": 242,
  "slope": 9,
  "step": "surface_structures",
  "spawn_overrides": {},
  "terrain_adaptation": "beard_box"
}
```

## src/main/resources/data/wuxia_rpg/worldgen/structure/huashan_village.json

```json
{
  "type": "wuxia_rpg:sect_jigsaw",
  "biomes": "#wuxia_rpg:huashan_village",
  "start_pool": "wuxia_rpg:huashan_village",
  "min_y": 64,
  "max_y": 242,
  "slope": 9,
  "step": "surface_structures",
  "spawn_overrides": {},
  "terrain_adaptation": "beard_box"
}
```

## src/main/resources/data/wuxia_rpg/worldgen/structure/ice_palace_village.json

```json
{
  "type": "wuxia_rpg:sect_jigsaw",
  "biomes": "#wuxia_rpg:ice_palace_village",
  "start_pool": "wuxia_rpg:ice_palace_village",
  "min_y": 64,
  "max_y": 242,
  "slope": 9,
  "step": "surface_structures",
  "spawn_overrides": {},
  "terrain_adaptation": "beard_box"
}
```

## src/main/resources/data/wuxia_rpg/worldgen/structure_set/central_village.json

```json
{
  "structures": [
    {
      "structure": "wuxia_rpg:central_village",
      "weight": 1
    }
  ],
  "placement": {
    "type": "minecraft:random_spread",
    "spacing": 14,
    "separation": 7,
    "salt": 749223
  }
}
```

## src/main/resources/data/wuxia_rpg/worldgen/structure_set/demon_village.json

```json
{
  "structures": [
    {
      "structure": "wuxia_rpg:demon_village",
      "weight": 1
    }
  ],
  "placement": {
    "type": "minecraft:random_spread",
    "spacing": 14,
    "separation": 7,
    "salt": 749221
  }
}
```

## src/main/resources/data/wuxia_rpg/worldgen/structure_set/huashan_village.json

```json
{
  "structures": [
    {
      "structure": "wuxia_rpg:huashan_village",
      "weight": 1
    }
  ],
  "placement": {
    "type": "minecraft:random_spread",
    "spacing": 14,
    "separation": 7,
    "salt": 749220
  }
}
```

## src/main/resources/data/wuxia_rpg/worldgen/structure_set/ice_palace_village.json

```json
{
  "structures": [
    {
      "structure": "wuxia_rpg:ice_palace_village",
      "weight": 1
    }
  ],
  "placement": {
    "type": "minecraft:random_spread",
    "spacing": 14,
    "separation": 7,
    "salt": 749222
  }
}
```

## src/main/resources/data/wuxia_rpg/worldgen/template_pool/central_village.json

```json
{
  "name": "wuxia_rpg:central_village",
  "fallback": "minecraft:empty",
  "elements": [
    {
      "weight": 1,
      "element": {
        "element_type": "minecraft:single_pool_element",
        "projection": "rigid",
        "processors": "minecraft:empty",
        "location": "wuxia_rpg:central_village"
      }
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/worldgen/template_pool/demon_village.json

```json
{
  "name": "wuxia_rpg:demon_village",
  "fallback": "minecraft:empty",
  "elements": [
    {
      "weight": 1,
      "element": {
        "element_type": "minecraft:single_pool_element",
        "projection": "rigid",
        "processors": "minecraft:empty",
        "location": "wuxia_rpg:demon_village"
      }
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/worldgen/template_pool/huashan_village.json

```json
{
  "name": "wuxia_rpg:huashan_village",
  "fallback": "minecraft:empty",
  "elements": [
    {
      "weight": 1,
      "element": {
        "element_type": "minecraft:single_pool_element",
        "projection": "rigid",
        "processors": "minecraft:empty",
        "location": "wuxia_rpg:huashan_village"
      }
    }
  ]
}
```

## src/main/resources/data/wuxia_rpg/worldgen/template_pool/ice_palace_village.json

```json
{
  "name": "wuxia_rpg:ice_palace_village",
  "fallback": "minecraft:empty",
  "elements": [
    {
      "weight": 1,
      "element": {
        "element_type": "minecraft:single_pool_element",
        "projection": "rigid",
        "processors": "minecraft:empty",
        "location": "wuxia_rpg:ice_palace_village"
      }
    }
  ]
}
```

## src/main/resources/fabric.mod.json

```json
{
  "schemaVersion": 1,
  "id": "wuxia_rpg",
  "version": "0.8.0",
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

## src/main/resources/wuxia_rpg.mixins.json

```json
{
  "required": true,
  "package": "kr.wuxia.mixin",
  "compatibilityLevel": "JAVA_21",
  "mixins": [
    "MeleeMixin",
    "OverworldRegionsMixin"
  ],
  "injectors": {
    "defaultRequire": 1
  }
}
```

## tools/field.py

```py
# Run two Loom clients against a new loopback-only test world.
import os, json, subprocess, time
from pathlib import Path
from imageio_ffmpeg import get_ffmpeg_exe

root=Path('out/field').resolve()
root.mkdir(exist_ok=False)
processes={}
regions=os.getenv('MURIM_REGIONS')=='true'
alchemy=os.getenv('MURIM_ALCHEMY')=='true'
gallery=os.getenv('MURIM_GALLERY')=='true'
tour=gallery or os.getenv('MURIM_TOUR')=='true'
def start(name,side,flags,extra):
    args=json.loads(Path('out/run'+side+'.json').read_text())
    log=(root/(name+'.log')).open('w')
    processes[name]=subprocess.Popen(['java','-XX:ActiveProcessorCount=2','-Xmx2800m' if name=='Swordsman' else '-Xmx1650m',*flags,*args,*extra],
                                      cwd=root/name,stdout=log,stderr=subprocess.STDOUT)
def wait_for(names,token,timeout):
    end=time.monotonic()+timeout
    while time.monotonic()<end:
        if all(token in (root/(n+'.log')).read_text(errors='replace') for n in names):return
        for name,proc in processes.items():
            log=(root/(name+'.log')).read_text(errors='replace')
            if regions and ('Encountered an unexpected exception' in log or 'Client disconnected with reason:' in log and 'FIELD_DONE' not in (root/'Swordsman.log').read_text(errors='replace')):
                raise RuntimeError(name+' lost session')
            if proc.poll() is not None and 'FILM_DONE' not in log:
                raise RuntimeError(name+' stopped unexpectedly')
        time.sleep(2)
    raise TimeoutError(token)
def encode(name):
    lines=[]
    groups={}
    for f in (root/name/'frames').glob('*.png'):
        n,t,_=map(int,f.stem.split('-'))
        groups.setdefault(n,[]).append((t,f))
    if not groups:return
    with (root/(name+'.tsv')).open('w') as info:
        for n,files in sorted(groups.items()):
            files.sort()
            length=(3250 if n<410 else 3800) if regions else 4000 if alchemy else 3250 if n<33 else 2050 if n<49 else 5000 if n<57 else 2400 if n<63 else 3800 if n<100 else 4300 if n<200 else 1650
            print(n,len(lines),length//50,len(files),files[0][0],files[-1][0],sep='\t',file=info)
            for ms in range(0,length,50):
                lines.append(min(files,key=lambda f:abs(f[0]-ms))[1])
    command=[get_ffmpeg_exe(),'-loglevel','error','-f','image2pipe','-vcodec','png','-r','20','-i','-',
             '-an','-pix_fmt','yuv420p','-c:v','libx264','-preset','veryfast','-crf','17','-movflags','+faststart',str(root/(name+'.mp4'))]
    with subprocess.Popen(command,stdin=subprocess.PIPE) as proc:
        for pic in lines:proc.stdin.write(pic.read_bytes())
        proc.stdin.close()
        if proc.wait():raise RuntimeError('encoding failed')
    print(name,len(groups),len(lines))
try:
    for name in (['Swordsman'] if tour else ['Swordsman','Witness']):
        (root/name).mkdir()
        (root/name/'options.txt').write_text('''version:3955
enableVsync:false
graphicsMode:0
mipmapLevels:0
biomeBlendRadius:0
renderDistance:6
simulationDistance:5
guiScale:1
maxFps:30
clouds:false
pauseOnLostFocus:false
entityShadows:true
particles:0
tutorialStep:none
joinedFirstServer:true
skipMultiplayerWarning:true
onboardAccessibility:false
bobView:false
'''.replace('Distance:6','Distance:6' if tour else 'Distance:4' if regions else 'Distance:2').replace('guiScale:1','guiScale:2' if regions else 'guiScale:1'))
        if not tour:
            with (root/name/'options.txt').open('a') as f:f.write('lang:ko_kr\n')
        extra=['--quickPlayMultiplayer','127.0.0.1:25586'] if name=='Witness' else []
        start(name,'Client',['-Dmurim.regions='+str(regions).lower(),'-Dmurim.alchemy='+str(alchemy).lower(),'-Dmurim.focus='+os.getenv('MURIM_FOCUS','false'),'-Dmurim.gallery='+str(gallery).lower(),'-Dmurim.duel='+os.getenv('MURIM_DUEL','false'),'-Dmurim.tour='+str(tour).lower(),'-Dmurim.camera='+str(name=='Witness').lower()],
              ['--username',name,'--width','864' if regions else '640','--height','486' if regions else '360',*extra])
        if name=='Swordsman' and not tour:wait_for([name],'LOOPBACK_READY',180)
    wait_for(list(processes),'FILM_READY',180)
    wait_for(list(processes),'FILM_DONE',790)
    host=(root/'Swordsman.log').read_text(errors='replace')
    if gallery:
        import re
        types={int(i):name for i,name in re.findall(r'RESULT (2\d+) (\w+)',host)}
        seen={(int(i),name) for i,name in re.findall(r'DRAW_FX (2\d+) (\w+)',host)}
        missing=set(types.items())-seen
        print('GALLERY',len(types),'missing',missing)
        if not types or missing:raise RuntimeError('Effect renderer skipped a model')
    if 'SITE_FAILED' in host:raise RuntimeError('Natural generation or NPC validation failed')
    if regions:
        from verify_regions import check
        check(root)
    elif alchemy:
        from verify_alchemy import check
        check(root)
    elif not gallery:
        from verify_field import check
        check(root)
finally:
    for proc in processes.values():
        if proc.poll() is None:proc.terminate()
    for log in root.glob('*.log'):
        content=log.read_text(errors='replace')
        for line in content.splitlines():
            if any(s in line for s in ['ROUTE ','WILD_HERBS ','ODDS ','ELDER_UI ','LIVE_','BLOOD_END ','NATURAL ','START ','READY ','RESULT ','ARENA ','FIELD_DONE','TRADERS ','SITE_FAILED ']):print(line[:230])
        print(log.name,content[-3000:])
    for name in ['Witness','Swordsman']:encode(name)
```

## tools/generate.py

```py
"""Generate only owned src/main/resources files. No game assets copied."""
from pathlib import Path
import json,sys,gzip,struct,zlib
ROOT=Path(__file__).resolve().parents[1]
sys.path.insert(0,str(ROOT/'src'))
from content import ITEMS, SITES, NODES, REGIONS, LOCAL, LOW, MID, RARE
from world import nbt
R=ROOT/'src/main/resources'
A=R/'assets/wuxia_rpg'
D=R/'data/wuxia_rpg'
def put(path,obj):
    path.parent.mkdir(parents=True,exist_ok=True)
    if isinstance(obj,bytes):path.write_bytes(obj)
    else:path.write_text(obj if isinstance(obj,str) else json.dumps(obj,separators=(',',':'),ensure_ascii=False),encoding='utf-8')
def data(name,obj):put(D/(name+'.json'),obj)
def asset(name,obj):put(A/(name+'.json'),obj)
def wid(name):return 'wuxia_rpg:'+name
def chunk(s,b):return struct.pack('>I',len(b))+s+b+struct.pack('>I',zlib.crc32(s+b))
def png(path,rows,palette):
    h,w=len(rows),len(rows[0])
    assert all(len(row)==w for row in rows),path
    keys=list(dict.fromkeys(c for row in rows for c in row))
    if '.' in keys:keys.remove('.');keys.insert(0,'.')
    raw=b''.join(b'\0'+bytes(keys.index(c) for c in row) for row in rows)
    rgb=bytes.fromhex(''.join(palette.get(c,'000000') for c in keys))
    put(A/'textures'/(path+'.png'),b'\x89PNG\r\n\x1a\n'+chunk(b'IHDR',struct.pack('>2I5B',w,h,8,3,0,0,0))+
        chunk(b'PLTE',rgb)+(chunk(b'tRNS',b'\0') if keys[0]=='.' else b'')+chunk(b'IDAT',zlib.compress(raw,9))+chunk(b'IEND',b''))
def rect(a,x,y,w,h,c):
    for row in a[y:y+h]:row[x:x+w]=[c]*w
def blank(w=16,h=16):return [['.']*w for _ in range(h)]
pal=dict(k='192635',b='335679',m='63AFC1',l='CAF8FF',g='D6A24E',w='FFF0AD',r='AC3040',p='F77E8E',s='995938',v='25886B',t='58E4A9')
for key,color in [('sect_robe','22465E'),('qingfeng_boots','377976'),('qianzhi_boots','C4DFEE')]:
    a=blank(64,32)
    rect(a,0,0,48,11,'b')
    for x,y,w,h in [(0,9,24,1),(26,6,10,1),(38,4,4,1),(0,3,12,1)]:rect(a,x,y,w,h,'g')
    for i in range(4):a[5-i][27+i]='l';a[6+i][8+i]='m'
    if key!='sect_robe':
        rect(a,26,0,20,8,'l');rect(a,26,5,20,1,'g');rect(a,26,6,20,1,'m')
    for x,y,w,h in ([(16,16,24,16),(40,16,16,16)] if key=='sect_robe' else [(0,25,16,7)]):
        rect(a,x,y,w,h,'b');rect(a,x,y+h-2,w,1,'g');rect(a,x,y+h-1,w,1,'k')
    if key=='sect_robe':
        rect(a,16,27,24,2,'k');rect(a,23,27,2,2,'g')
        for i in range(6):a[20+i][21+i]='l';a[20+i][26-i]='m'
        rect(a,30,23,5,1,'g');rect(a,32,21,1,5,'g')
    png('models/armor/'+key+'_layer_1',a,pal|dict(b=color))
    if key=='sect_robe':
        for i,(base,thread) in enumerate([('84293C','FFC1D3'),('271A27','E34442'),('AC5323','FFE59B'),('164339','61F4B9'),('3F556B','CCEAD6')],1):
            uniform=[row[:] for row in a]
            rect(uniform,29,21,7,6,'b')
            for j in range(5):
                uniform[21+j][30+((j*i)%5)]='g'
                uniform[25-j][30+((j*i)%5)]='g'
            if i<=4:png(f'models/armor/sect_robe_{i}_layer_1',uniform,pal|dict(b=base,g=thread))
            sect=['huashan','demonic','shaolin','tang','hermit'][i-1]
            rect(uniform,0,16,16,16,'b');rect(uniform,0,23,16,2,'k');rect(uniform,0,29,16,1,'g')
            rect(uniform,34,0,6,4,'g');rect(uniform,5,8,6,1,'g')
            png('models/armor/'+sect+'_set_layer_1',uniform,pal|dict(b=base,g=thread))
for k,n,b,kind in [
 ('qinggang_sword','청강검','iron_sword','sword'),('xuanming_sword','현명철검','diamond_sword','sword'),
 ('overlord_saber','패왕대도','iron_axe','saber'),('vajra_gauntlet','금강권갑','gold_ingot','fist'),
 ('sect_robe','문파 제식 도포','leather_chestplate','robe'),('qingfeng_boots','청풍경공화','leather_boots','robe'),
 ('qianzhi_boots','축지보부','leather_boots','robe'),('jade_talisman','취선옥패','emerald','charm'),
 ('encounter_scroll','기연 두루마리','paper','special'),('seal_talisman','봉인 해제 부적','paper','special'),
 ('faction_token','세력 공헌패','gold_nugget','material'),('immortal_pill','천년영지 선단','slime_ball','pill'),
 ('immortal_elixir','만년설삼 선단','slime_ball','pill'),('martial_manual','무공 비급서','book','manual'),
 ('selection_book','기초 무공 선택서','book','special'),('sect_compass','문파 나침반','compass','special'),
 ('moonfall_sword','월하빙검','diamond_sword','sword'),('sunfire_saber','적양환도','diamond_sword','saber'),
 ('tiger_knuckle','백호권갑','iron_ingot','fist'),('lotus_dart','벽련비표','arrow','dart'),
 ('storm_spear','풍뢰창','trident','staff'),('eclipse_glaive','흑일언월도','trident','staff'),
 ('snow_arc_manual','설화검결 비급','book','manual'),('ember_wheel_manual','홍련도륜 비급','book','manual'),
 ('lion_roar_manual','사자후 비급','book','manual'),('jade_rain_manual','취우독침 비급','book','manual'),
 ('spring_breath_manual','회춘결 비급','book','manual'),('iron_skin_manual','철포삼 비급','book','manual')]:
    ITEMS[k]=(n,b,kind)
ITEMS['constitution_ticket']=('체질 뽑기권','paper','special')
ITEMS['tao_manual']=('태극부법 입문서','book','manual')
for k in ('thunder_talisman','ward_talisman'):
    ITEMS[k]=(*ITEMS[k][:2],'sigil')
SECT_BOOKS={
    'plum_rain_manual':('매화난무','세 갈래 꽃비 검기'),
    'plum_heart_manual':('매화심법','치명타로 내공 2 회복'),
    'blood_scythe_manual':('혈월참','흡혈하는 반월 도기'),
    'demon_heart_manual':('천마심법','체력 절반 이하 피해 +2'),
    'vajra_chime_manual':('금강진','금강 충격파와 약화'),
    'lotus_heart_manual':('반야심법','방어 내공 소모 −3'),
    'venom_burst_manual':('만천화우','중독된 적에게 추가 피해를 주는 독표'),
    'toxin_heart_manual':('독경','암기 명중 시 맹독 II'),
    'glacier_manual':('빙백검강','관통하는 빙결 검기'),
    'frost_heart_manual':('한옥심결','둔화된 적에게 피해 +2'),
    'wind_reap_manual':('선풍참','회오리 도기로 광역 밀치기'),
    'wind_heart_manual':('운해심법','축지 대기시간 −1초'),
    'dragon_roar_manual':('항룡장','직선으로 뻗는 장풍'),
    'winding_heart_manual':('취선공','세 번째 연타로 내공 4 회복'),
    'miasma_manual':('오독연무','주변 독안개와 쇠약'),
    'viper_heart_manual':('만독심경','중독된 적에게 피해 +2'),
}
SECT_BOOKS.update({'thunder_array_manual':('천뢰진','영력으로 뇌전 결계 전개'),
                   'spirit_heart_manual':('태극심결','초당 영력 회복 +2')})
for k,(name,_) in SECT_BOOKS.items():ITEMS[k]=(name+' 비급','book','manual')
put(R/'catalog.tsv',''.join(k+'\t'+v[2]+'\n' for k,v in ITEMS.items()))
ko={};en={}
tips={'qinggang_sword':'맑은 강철을 벼려 만든 날카로운 검 · 전방 검기 5.5','wooden_sword':'초심자의 검로와 보법 · 숙련 획득 기대값 +10%',
    'xuanming_sword':'한빙 검기 7 · 둔화 II 3초','overlord_saber':'광역 횡베기와 넉백','flying_dart':'비황암기통 · 투척 4.5 · 확률 중독',
    'sect_robe':'문파 무공 내공 소모 −10%','qianzhi_boots':'이속 +20% · 점프 +35% · 낙하 피해 −50%',
    'qingfeng_boots':'이속 +15% · 점프 +25% · 낙하 피해 −35%','jade_talisman':'보조 손 · 치명 +6% / 배율 +0.15 · 적중 내공 +2 (1.5초)',
    'wound_ointment':'즉시 HP +8 · 5초','clear_mind_pill':'내공 +35 및 해독 · 6초','encounter_scroll':'미발견 지역 단서 · 10초',
    'seal_talisman':'봉인 석비에 사용','selection_book':'우클릭으로 계열 선택 · /wuxia guide','sect_compass':'우클릭으로 문파 찾기',
    'thousand_year_snow_ginseng':'최대 내공 +10 · 최대 3회','dragon_blood_pill':'공격력 +1 · 최대 2회'}
for k,(name,base,kind) in ITEMS.items():
    ko['item.wuxia_rpg.'+k]=name.replace('_',' ');en['item.wuxia_rpg.'+k]=k.replace('_',' ').title()
    if kind!='material':
        tip='우클릭으로 습득 · 같은 비급은 숙련 +4' if kind=='manual' else '강호의 장비'
        if k in ['immortal_pill','immortal_elixir','thousand_year_lingzhi','immortal_peach']:tip='최대 HP +4 · 체력·내공 완전 회복 · 합산 3회'
        ko['tip.wuxia_rpg.'+k]=tips.get(k,tip)
        en['tip.wuxia_rpg.'+k]='Right-click to learn' if kind=='manual' else en['item.wuxia_rpg.'+k]
for k,name in [('sect_altar_block','문파 입문 비석'),('sealed_stone_block','봉인 석비'),('alchemy_furnace_block','연단로')]:
    ko['block.wuxia_rpg.'+k]=name;en['block.wuxia_rpg.'+k]=k.replace('_',' ').title()
    asset('blockstates/'+k,{'variants':{'':{'model':wid('block/'+k)}}})
    if k.startswith('alchemy'):data('loot_table/blocks/'+k,{'type':'minecraft:block','pools':[{'rolls':1,'entries':[{'type':'minecraft:item','name':wid(k)}]}]})
names={'sect_master_npc':'문파 사부','wuxia_merchant_npc':'강호 상인','blacksmith_npc':'대장장이','training_dummy':'수련용 목인',
 'bandit_warrior':'강호 도적','demonic_footman':'흑풍 무사','rogue_assassin':'암기 살수','tomb_guardian':'고대 무덤 수호자','frost_beast':'설산 야수','boss_demonic_leader':'흑풍 대장'}
for i,(k,name) in enumerate(names.items()):
    ko['entity.wuxia_rpg.'+k]=name;en['entity.wuxia_rpg.'+k]=k.replace('_',' ').title()
    a=blank(64,64)
    for x,y,w,h in [(0,0,32,16),(16,16,24,16),(0,16,16,16),(40,16,16,16)]:rect(a,x,y,w,h,'b')
    rect(a,8,10,8,5,'s');rect(a,9,11,2,1,'k');rect(a,13,11,2,1,'k')
    rect(a,8,9,8,1,'g');rect(a,16,27,24,2,'k');rect(a,23,27,2,2,'g')
    for j in range(6):a[20+j][21+j]='g';a[20+j][26-j]='k'
    rect(a,0,30,16,2,'k');rect(a,40,30,16,2,'g')
    if i==3:rect(a,20,21,8,6,'r');rect(a,22,22,4,4,'g')
    col=['7B3348','4C6F71','724329','B37C4E','765343','4C1D31','205041','635F64','659BC1','250F25'][i]
    png('entity/'+k,a,pal|dict(b=col,s='DCA373' if i<8 else 'B6D5EA',g='E84242' if i in (5,9) else 'E0AB52'))
sounds={}
for k,label,english in [('cut','검이 바람을 가름','Sword swishes'),('dash','축지법으로 이동함','Wind rushes'),('hit','무공이 적중함','Strike lands'),('jade','옥이 맑게 울림','Jade chimes')]:
    key='subtitles.wuxia_rpg.'+k
    sounds[k]={'subtitle':key,'sounds':[wid(k) if k!='jade' else {'type':'event','name':'minecraft:block.amethyst_block.chime'}]}
    ko[key]=label;en[key]=english
asset('sounds',sounds)
for k,name in dict(dash='축지법',rest='운기조식',map='강호 지도',heal='금창약',qi='청심환',cycle='다음 무기').items():
    ko['key.wuxia_rpg.'+k]=name;en['key.wuxia_rpg.'+k]=k.title()
ko['key.wuxia_rpg.settings']='Rise of the Murim 설정';en['key.wuxia_rpg.settings']='Rise of the Murim Settings'
ko['key.wuxia_rpg.training']='수련 정보 및 강화';en['key.wuxia_rpg.training']='Training and upgrades'
ko['key.wuxia_rpg.quick']='상황별 회복약 사용';en['key.wuxia_rpg.quick']='Smart recovery'
ko['key.wuxia_rpg.palm']='혈염장';en['key.wuxia_rpg.palm']='Blood Flame Palm'
ko['category.wuxia_rpg']='Rise of the Murim';en['category.wuxia_rpg']='Rise of the Murim'
ko['tip.wuxia_rpg.blood_flame_palm_manual']='혈염장 · 체력 2와 내공 18 소모 · 발화 3초 · 대기 5초'
en['tip.wuxia_rpg.blood_flame_palm_manual']='Blood Flame Palm · 2 HP and 18 Qi · Burns for 3s · 5s cooldown'
ko['itemGroup.wuxia_rpg.armory']='무림 · 병기와 비급'
en['itemGroup.wuxia_rpg.armory']='Murim · Arms and Manuals'
for suffix,name,english in [('first','장착 무공 첫째','Equipped art I'),('second','장착 무공 둘째','Equipped art II')]:
    ko['key.wuxia_rpg.'+suffix]=name
    en['key.wuxia_rpg.'+suffix]=english
for key,tip in {
    'snow_arc':'검법 · 전방 부채꼴 한기와 둔화','ember_wheel':'도법 · 원형 베기와 발화',
    'lion_roar':'권법 · 주변 적을 밀쳐내는 충격파','jade_rain':'암기 · 세 갈래 독침',
    'spring_breath':'공통 · 체력 6 회복과 해독','iron_skin':'공통 · 6초간 저항 II',
    'basic_qi':'심법 · 초당 내공 회복 +1','step_swiftness':'심법 · 축지 비용 −3'}.items():
    ko['tip.wuxia_rpg.'+key+'_manual']=tip+' · 습득 후 K에서 장착'
tips={'moonfall_sword':'냉기 검기 · 둔화 II','sunfire_saber':'무거운 일격 · 전방 도기',
      'tiger_knuckle':'연속 권격 · 방어 +2','lotus_dart':'고속 투척 · 중독 확률',
      'storm_spear':'긴 찌르기 · 세 번째 적중에 충격','eclipse_glaive':'묵직한 횡격 · 방어 +1'}
for key,tip in tips.items():ko['tip.wuxia_rpg.'+key]=tip
ko['key.wuxia_rpg.weapon']='무기 초식';en['key.wuxia_rpg.weapon']='Weapon technique'
for i,(k,(_,tip)) in enumerate(SECT_BOOKS.items()):
    sect=['화산파','마교','소림사','당가','북해빙궁','풍운도문','개방','오독교','무당파'][i//2]
    ko['tip.wuxia_rpg.'+k]=sect+(' 심법' if i%2 else ' 절기')+' · '+tip
for k,tip in {'constitution_ticket':'우클릭 · 5장으로 체질 5개 중 둘 선택',
              'tao_manual':'무당 부법 입문 · 영력으로 부적 발동',
              'thunder_talisman':'뇌전 두 갈래 · 약화','ward_talisman':'근접 결계 · 밀치기와 저항'}.items():
    ko['tip.wuxia_rpg.'+k]=tip
asset('lang/ko_kr',ko);asset('lang/en_us',en)
from recipes import generate as generate_recipes
generate_recipes(data)
from sites_data import generate
generate(D,data,put)
from armory import generate as generate_armory
generate_armory(ITEMS,asset,png,wid)

from collection import generate as generate_collection
generate_collection(ITEMS,asset,png,wid)
from phase2 import generate as phase_two
phase_two(R,asset,png)
from alchemy import generate as generate_alchemy
generate_alchemy(R,asset,data,png)
from regions import generate as generate_regions
generate_regions()
```

## tools/package_release.py

```py
"""Verify the remapped mod and its embedded Fabric API before releasing a single JAR."""
from pathlib import Path
import gzip, hashlib, json, io, shutil, struct, zipfile
from export_models import models

root=Path(__file__).resolve().parents[1]
release=root/'release'
release.mkdir(exist_ok=True)
tag='1.21.1-0.8.0'
jar=root/'out/libs'/f'Rise-of-the-Murim-{tag}.jar'
asset='assets/wuxia_rpg/'
data='data/wuxia_rpg/'
api_name='fabric-api-0.116.19+1.21.1.jar'

def verify(ok,what):
    if not ok:raise ValueError(str(what))

with zipfile.ZipFile(jar) as z:
    names=set(z.namelist())
    verify(z.testzip() is None and len(names)==len(z.namelist()),'CRC or duplicate member')
    meta=json.loads(z.read('fabric.mod.json'))
    verify(meta['id']=='wuxia_rpg' and meta['version']=='0.8.0' and meta['entrypoints']=={
        'main':['kr.wuxia.Wuxia'],'client':['kr.wuxia.client.WuxiaClient']},'entrypoints')
    rows=dict(line.split('\t') for line in z.read('catalog.tsv').decode().splitlines())
    for entry in meta['mixins']:
        cfg=json.loads(z.read(entry if isinstance(entry,str) else entry['config']))
        mappings=json.loads(z.read(cfg['refmap']))['mappings']
        for mixin in cfg.get('client',[])+cfg.get('mixins',[]):
            key=cfg['package'].replace('.','/')+'/'+mixin
            verify(key+'.class' in names,key)
            if mixin!='MotionPlayerMixin':verify(key in mappings and mappings[key],key+' missing production mappings')
    verify(len(rows)==147,'catalog')
    for key in rows:verify(asset+'models/item/'+key+'.json' in names,key)
    verified=list(models())
    verify(len(verified)==150,'expected 150 complete item models')
    for file in (root/'src/main/resources/assets/wuxia_rpg').rglob('*'):
        if file.is_file() and file.suffix in ('.png','.json'):
            key=file.relative_to(root/'src/main/resources').as_posix()
            verify(z.read(key)==file.read_bytes(),'Rebuild before packaging: '+key)
    print('Checked',len(verified),'models and',sum(m[3] for m in verified),'cuboids')
    for prefix,count in [('blockstates/',7),('textures/entity/',13),('models/item/form/',13),('sounds/',3)]:
        verify(sum(n.startswith(asset+prefix) for n in names)==count,prefix)
    for prefix,count in [('recipe/',32),('advancement/recipes/',32),('loot_table/entities/',6),('structure/',38),('worldgen/biome/',4),('worldgen/template_pool/',38),
                         ('worldgen/structure/',38),('worldgen/structure_set/',38)]:
        verify(sum(n.startswith(data+prefix) for n in names)==count,prefix)
    for cls in ['MurimEffectType','MurimEffectManager','MurimEffectEntity','MurimEffectRenderer']:
        verify('kr/wuxia/effect/'+cls+'.class' in names,cls)
    verify(asset+'effect/core.json' in names,'Blockbench model')
    for n in names:
        if n=='META-INF/jars/'+api_name:continue
        verify(not n.endswith(('.java','.jar','.py','.wav','.dat','.log','.psd')) and
               'AssetCheck' not in n and '/Checks' not in n and not n.startswith(('kr/wuxia/Field','kr/wuxia/client/Film')) and 'ProbeMixin' not in n,n)
        b=z.read(n)
        if n.endswith('.json'):json.loads(b)
        if n.endswith('.class'):verify(b[:4]==bytes.fromhex('cafebabe') and int.from_bytes(b[6:8])==65,n)
        if n.endswith('.nbt'):verify(gzip.decompress(b)[0]==10,n)
        if n.endswith('.png'):
            size=(18,18) if "/mob_effect/" in n else (256,128) if n.endswith('/effect_atlas.png') else (32,32) if '/entity/effect/' in n else (64,32) if '/models/armor/' in n else (64,64) if '/entity/' in n else (16,16)
            verify(struct.unpack('>II',b[16:24])==size,n)
        if n.endswith('.ogg'):
            off=b.index(b'\x01vorbis')
            verify(b.startswith(b'OggS') and b[off+11]==1 and int.from_bytes(b[off+12:off+16],'little')==22050,n)
    for file in (root/'src/main/resources/data/wuxia_rpg').rglob('*'):
        if file.is_file() and file.suffix in ('.json','.nbt'):
            key=file.relative_to(root/'src/main/resources').as_posix()
            if key in names:verify(z.read(key)==file.read_bytes(),'Rebuild before packaging: '+key)
    for key,info in json.loads(z.read(asset+'sounds.json')).items():
        for locale in ['ko_kr','en_us']:
            verify(info['subtitle'] in json.loads(z.read(asset+'lang/'+locale+'.json')),key)
    for n in ['motion','model']:
        print(n, sum(x.compress_size for x in z.infolist() if n in x.filename.lower()))
    api_path='META-INF/jars/'+api_name
    verify(meta['name']=='Rise of the Murim' and meta.get('jars')==[{'file':api_path}],'single JAR metadata')
    api=z.read(api_path)
    verify(hashlib.sha1(api).hexdigest()=='4f99f687dd94ef664b6c43f7ad038f1cf861e8cf','Fabric API digest')
    with zipfile.ZipFile(io.BytesIO(api)) as nested:
        verify(json.loads(nested.read('fabric.mod.json'))['id']=='fabric-api' and nested.testzip() is None,'nested API')
    for lang in ['ko_kr','en_us']:
        strings=json.loads(z.read(asset+'lang/'+lang+'.json'))
        verify(strings['category.wuxia_rpg']==meta['name'],lang)
        for key in ['training','quick','palm']:verify('key.wuxia_rpg.'+key in strings,key)
target=release/jar.name
shutil.copyfile(jar,target)
verify(target.read_bytes()==jar.read_bytes(),'release copy')
print(target.name,target.stat().st_size,hashlib.sha256(target.read_bytes()).hexdigest())
```

## tools/regions.py

```py
from pathlib import Path
import json, gzip, sys

root=Path(__file__).resolve().parents[1]
sys.path.insert(0,str(root/'src'))
from world import nbt
from sites_data import item, pool, w

R=root/'src/main/resources'
D=R/'data/wuxia_rpg'
A=R/'assets/wuxia_rpg'
REGIONS=[
    ('volcanic_peaks','화산파 매화고봉','Huashan Peaks','huashan_village','plum_essence','minecraft:blaze_powder','fire_talisman',.65,.65,'f1aeae e7d8ed 387b92 16465e d29155 ec8498'),
    ('demonic_wastes','마교 적혈황야','Demonic Wastes','demon_village','blood_lotus','demonic_blood_crystal','detonation_talisman',1.6,0.,'db785c a45a65 681c32 4a172e 9b4335 a93037'),
    ('north_sea_ice','북해빙궁 빙원','North Sea Icefields','ice_palace_village','thousand_year_snow_ginseng','frost_jade','ice_talisman',-.6,.85,'9abedc d9f4ff 287bb3 074671 b4d6dd 7ebec3'),
    ('central_plains','강호 중원 평원','Central Murim Plains','central_village','thousand_year_lingzhi','white_jade','healing_talisman',.82,.8,'84bef0 bfe6df 319c99 0c6166 82b45d 549e57')
]
def put(file,obj):
    file.parent.mkdir(parents=True,exist_ok=True)
    if isinstance(obj,bytes):file.write_bytes(obj)
    else:file.write_text(json.dumps(obj,separators=(',',':'),ensure_ascii=False),encoding='utf8')
def data(name,obj):put(D/(name+'.json'),obj)
def mobs(spec):
    return [dict(type='minecraft:'+name,weight=weight,minCount=lo,maxCount=hi) for name,weight,lo,hi in spec]
def biome(i):
    name,ko,en,_,herb,secondary,talisman,temp,rain,colors=REGIONS[i]
    effects=dict(zip(['sky_color','fog_color','water_color','water_fog_color','grass_color','foliage_color'],[int(c,16) for c in colors.split()]))
    enemies=[('spider',100,4,4),('zombie',95,4,4),('skeleton',100,4,4),('creeper',100,4,4),('enderman',10,1,4),('witch',5,1,1),('slime',100,4,4)]
    animals=[[('goat',8,1,3),('rabbit',4,2,4),('sheep',8,2,3)],[('rabbit',4,2,3)],[('polar_bear',1,1,2),('rabbit',8,2,3),('fox',3,1,2)],[('sheep',12,4,4),('cow',8,4,4),('chicken',10,4,4),('pig',10,4,4),('horse',5,2,5)]][i]
    stages=[[] for _ in range(11)]
    def vanilla(step,items):stages[step].extend('minecraft:'+key for key in items.split())
    vanilla(1,'lake_lava_underground lake_lava_surface')
    vanilla(2,'amethyst_geode')
    vanilla(3,'monster_room monster_room_deep')
    vanilla(6,'ore_dirt ore_gravel ore_granite_upper ore_granite_lower ore_diorite_upper ore_diorite_lower ore_andesite_upper ore_andesite_lower ore_tuff ore_coal_upper ore_coal_lower ore_iron_upper ore_iron_middle ore_iron_small ore_gold ore_gold_lower ore_redstone ore_redstone_lower ore_diamond ore_diamond_medium ore_diamond_large ore_diamond_buried ore_lapis ore_lapis_buried ore_copper ore_magma')
    vanilla(8,'spring_water spring_lava')
    vanilla(9,'glow_lichen')
    if i in (0,3):
        tree=name+'_groves'
        data('worldgen/placed_feature/'+tree,dict(feature='minecraft:'+('cherry' if i==0 else 'bamboo_some_podzol'),placement=[
            dict(type='minecraft:count',count=2 if i==0 else 3),dict(type='minecraft:in_square'),
            dict(type='minecraft:heightmap',heightmap='WORLD_SURFACE_WG'),
            dict(type='minecraft:block_predicate_filter',predicate=dict(type='minecraft:matching_blocks',offset=[0,-1,0],
                blocks=['minecraft:grass_block','minecraft:dirt','minecraft:coarse_dirt','minecraft:podzol'])),
            dict(type='minecraft:biome')]))
        stages[9].append(w(tree))
    if i!=1:vanilla(9,'patch_grass_plain')
    stages[9].append(w('regional_flora'))
    vanilla(10,'freeze_top_layer')
    plant='wild_'+herb
    data('loot_table/blocks/'+plant,dict(type='minecraft:block',pools=[pool(herb)]))
    put(A/('blockstates/'+plant+'.json'),dict(variants={'':dict(model=w('block/'+plant))}))
    model=json.loads((A/('models/item/'+herb+'.json')).read_text('utf8'))
    model.pop('display',None)
    model['textures']['particle']='#0'
    put(A/('models/block/'+plant+'.json'),model)
    data('worldgen/biome/'+name,dict(has_precipitation=rain>0,temperature=temp,downfall=rain,effects=effects,
         carvers={'air':['minecraft:cave','minecraft:cave_extra_underground','minecraft:canyon']},
         features=stages,spawn_costs={},spawners=dict(creature=mobs(animals),ambient=mobs([('bat',10,8,8)]),monster=mobs(enemies))))
    for locale,label in [('ko_kr',ko),('en_us',en)]:
        file=A/('lang/'+locale+'.json')
        strings=json.loads(file.read_text('utf8'))
        strings['biome.wuxia_rpg.'+name]=label
        strings['block.wuxia_rpg.'+plant]=('야생 ' if locale=='ko_kr' else 'Wild ')+strings['item.wuxia_rpg.'+herb]
        put(file,strings)
PALETTES=[
    ('stone_bricks','stripped_mangrove_log','red_nether_bricks','white_terracotta','red_wool','cherry_planks','lantern'),
    ('polished_blackstone_bricks','crimson_stem','deepslate_tiles','red_nether_bricks','crimson_hyphae','polished_basalt','soul_lantern'),
    ('quartz_bricks','stripped_warped_stem','prismarine_bricks','white_concrete','light_blue_wool','packed_ice','soul_lantern'),
    ('mossy_stone_bricks','dark_oak_log','dark_prismarine','white_terracotta','green_wool','bamboo_planks','lantern')
]
def temple(i):
    _,_,_,site,herb,*_=REGIONS[i]
    stone,post,roof,wall,silk,inlay,light=PALETTES[i]
    blocks={};entities=[]
    def b(x,y,z,name,tag=None):blocks[x,y,z]=(name,tag)
    def fill(x,y,z,X,Y,Z,name):
        for a in range(x,X+1):
            for h in range(y,Y+1):
                for c in range(z,Z+1):b(a,h,c,name)
    def npc(x,y,z,kind,school=0,label=None):
        tag=dict(id=w(kind),School=school,PersistenceRequired=1)
        if label:tag.update(CustomName=json.dumps(dict(text=label,color='gold'),ensure_ascii=False),CustomNameVisible=1)
        entities.append(dict(pos=[x+.5,float(y),z+.5],blockPos=[x,y,z],nbt=tag))
    def cache(x,z):b(x,1,z,'chest',dict(id='minecraft:chest',LootTable=w('chests/'+site)))
    def hall(x,z,rx,rz,h,facing):
        fill(x-rx,0,z-rz,x+rx,0,z+rz,'spruce_planks')
        back=z-facing*rz
        fill(x-rx,1,back,x+rx,h,back,wall)
        for d in (-rx,rx):
            fill(x+d,1,z-rz,x+d,h,z+rz,wall)
            fill(x+d,2,z-1,x+d,3,z+1,'tinted_glass' if i==1 else 'glass')
            for e in (-rz,rz):
                fill(x+d,1,z+e,x+d,h+1,z+e,post)
        front=z+facing*rz
        for d in (-2,2):
            fill(x+d,1,front,x+d,h,front,post)
            b(x+d,1,front+facing,stone);b(x+d,2,front+facing,light)
        for d in range(-rx,rx+1):
            b(x+d,h,front,silk if d%2==0 else inlay)
        for level in range(rz+1):
            dx=rx+1-level//2
            dz=rz+1-level
            y=h+1+level
            fill(x-dx,y,z-dz,x+dx,y,z+dz,roof)
            for side in (-1,1):
                for end in (-1,1):b(x+dx*side,y+1,z+dz*end,roof)
        fill(x-rx+1,h+rz+2,z,x+rx-1,h+rz+2,z,inlay)
        for d in (-rx+1,rx-1):b(x+d,h+rz+3,z,stone)
        b(x,h,z,'shroomlight' if i<2 else 'sea_lantern')
    fill(0,0,0,34,0,34,stone)
    fill(0,1,0,34,11,34,'air')
    for d in (0,34):
        fill(d,1,0,d,1,34,inlay)
        fill(0,1,d,13,1,d,inlay);fill(21,1,d,34,1,d,inlay)
        for e in (0,10,24,34):
            fill(d,1,e,d,3,e,post);b(d,4,e,light)
    for d in (12,22):
        fill(d,0,0,d,0,34,inlay);fill(0,0,d,34,0,d,inlay)
    hall(17,6,7,4,5,1)
    npc(17,1,8,'sect_master_npc',106+i,['매화 장로','혈월 장로','한옥 장로','표국 장로'][i])
    if i<3:
        school=[1,2,5][i]
        b(12,1,6,w('sect_altar_block')+'@'+str(school))
        npc(13,1,6,'sect_master_npc',school)
    else:
        fill(11,1,3,13,2,4,'hay_block');b(13,1,6,'barrel')
    cache(21,6)
    fill(20,1,3,23,3,3,'bookshelf')
    for x in (6,28):
        hall(x,28,4,3,4,-1)
        b(x-2,1,29,'furnace' if x==6 else 'smoker')
        b(x+2,1,29,'blast_furnace' if x==6 else 'cauldron')
        if x==6:
            b(x,1,30,'crafting_table');b(x,1,28,'brewing_stand')
        else:
            fill(x-1,1,28,x+1,1,28,'spruce_slab')
            for dx in (-1,1):b(x+dx,1,30,'spruce_stairs')
    for x in (14,20):
        fill(x,1,32,x,5,32,post)
        b(x,1,31,stone);b(x,2,31,light)
    fill(12,5,31,22,5,33,roof);fill(13,6,32,21,6,32,roof)
    fill(16,4,32,18,4,32,silk)
    for x in (12,22):b(x,6,32,roof)
    for x in (3,30):
        fill(x,0,3,x+2,0,9,'grass_block')
        for dx,dz in ((0,4),(1,6),(2,8)):b(x+dx,1,dz,w('wild_'+herb))
    fill(13,0,14,21,0,22,inlay)
    fill(14,0,15,20,0,21,stone)
    for x in (13,21):
        for z in (14,22):b(x,1,z,stone);b(x,2,z,light)
    if i==0:
        hall(6,17,4,3,4,1)
        for x in (3,9):fill(x,1,15,x,3,18,'bookshelf')
        b(6,1,17,'lectern');cache(4,18)
        for x,z in ((27,15),(30,20),(7,6)):
            fill(x,1,z,x,4,z,'cherry_log')
            for h,r in ((4,3),(5,3),(6,2),(7,1)):
                for dx in range(-r,r+1):
                    for dz in range(-r,r+1):
                        if dx*dx+dz*dz<=r*r+1 and (dx or dz or h>4):b(x+dx,h,z+dz,'cherry_leaves')
        for x in (15,19):npc(x,1,18,'training_dummy')
    if i==1:
        for x in (4,8,26,30):
            for z in (14,21):
                h=7 if x in (4,30) else 4
                fill(x,1,z,x,h,z,'polished_blackstone_bricks');b(x,h+1,z,'shroomlight')
        for d in range(3):fill(14+d,1+d,15+d,20-d,1+d,21-d,'red_nether_bricks' if d==1 else 'chiseled_polished_blackstone')
        b(17,4,18,'crying_obsidian')
        for x in (15,19):
            for z in (16,20):b(x,3,z,'shroomlight')
        for z in (16,18,20):npc(6,1,z,'training_dummy')
        fill(26,0,16,30,0,19,'crying_obsidian');cache(28,17)
    if i==2:
        for x in range(24,34):
            for z in range(12,23):
                height=8-abs(x-29)//2-abs(z-17)//2
                fill(x,1,z,x,height,z,'packed_ice')
                b(x,height+1,z,'snow_block')
        fill(26,1,14,31,4,20,'air');fill(24,1,16,27,3,18,'air')
        for z in (15,19):b(30,3,z,'sea_lantern')
        cache(30,17)
        for x,z,h in ((4,14,7),(7,17,9),(3,21,5),(9,20,4)):
            fill(x-1,1,z-1,x+1,h//2,z+1,'packed_ice')
            fill(x,1,z,x,h,z,'blue_ice');b(x,h+1,z,'snow_block')
        fill(15,0,16,19,0,20,'blue_ice')
        for x in (14,20):npc(x,1,18,'training_dummy')
    if i==3:
        hall(28,17,4,3,4,1)
        fill(25,1,15,27,2,16,'hay_block');b(30,1,15,'cartography_table')
        b(28,1,16,'lectern');cache(31,18)
        fill(2,0,13,9,0,21,'grass_block')
        for x in range(2,10):
            for z in range(13,22):
                if (x*7+z*3)%5<2:fill(x,1,z,x,3+(x*z)%6,z,'bamboo')
        for x in (15,19):npc(x,1,18,'training_dummy')
        for d in range(-3,4):
            b(17+d,0,18+d,'white_terracotta');b(17+d,0,18-d,'white_terracotta')
    states={};rows=[];palette=[]
    for pos,(name,tag) in sorted(blocks.items(),key=lambda row:(row[0][1],row[0][2],row[0][0])):
        if name not in states:
            states[name]=len(states)
            key,*prop=name.split('@')
            state={'Name':key if ':' in key else 'minecraft:'+key}
            if prop:state['Properties']=dict(school=prop[0])
            if key.endswith('_leaves'):state['Properties']=dict(persistent='true')
            palette.append(state)
        entry=dict(pos=list(pos),state=states[name])
        if tag:entry['nbt']=tag
        rows.append(entry)
    assert len([1 for name,tag in blocks.values() if name=='chest'])==2
    obj=dict(DataVersion=3955,size=[35,13,35],palette=palette,blocks=rows,entities=entities)
    return gzip.compress(bytes([10,0,0])+nbt(obj)[1],compresslevel=9,mtime=0)
def village(i):
    name,_,_,site,herb,secondary,talisman,*_=REGIONS[i]
    data('tags/worldgen/biome/'+site,dict(values=[w(name)]))
    data('tags/worldgen/structure/'+site,dict(values=[w(site)]))
    data('worldgen/structure/'+site,dict(type=w('sect_jigsaw'),biomes='#'+w(site),start_pool=w(site),min_y=64,max_y=242,slope=9,
        step='surface_structures',spawn_overrides={},terrain_adaptation='beard_box'))
    data('worldgen/structure_set/'+site,dict(structures=[dict(structure=w(site),weight=1)],placement=dict(
        type='minecraft:random_spread',spacing=14,separation=7,salt=749220+i)))
    data('worldgen/template_pool/'+site,dict(name=w(site),fallback='minecraft:empty',elements=[dict(weight=1,element=dict(
        element_type='minecraft:single_pool_element',projection='rigid',processors='minecraft:empty',location=w(site)))]))
    put(D/('structure/'+site+'.nbt'),temple(i))
    data('loot_table/chests/'+site,dict(type='minecraft:chest',pools=[pool(herb,1,3),pool(secondary,1,2,.45),
        pool(talisman,1,1,.15),pool('silver_tael',1,4),pool('gold_tael',1,1,.08)]))
def legacy_chests():
    shared=dict(rolls=3,entries=[item(key,weight) for key,weight in [
        ('wooden_sword',10),('copper_coin',10),('wound_ointment',10),('black_iron_ore',10),
        ('azure_steel_sword',4),('clear_mind_pill',4),('silver_tael',4),
        ('black_iron_ingot',4),('heaven_sword',1),('dragon_slayer_saber',1),('immortal_peach',1),('gold_tael',1)]])
    for i,site,equipment,token in [
        (0,'huashan_sect','plum_blossom_sword plum_shuriken',False),
        (1,'demonic_citadel','blood_demon_saber',False),
        (2,'north_palace','',True),
        (2,'ice_cavern','ice_soul_knuckle',False),
        (3,'inn','wound_ointment iron_wuxia_sword copper_coin',False)]:
        pools=[shared,dict(rolls=1,entries=[dict(type='minecraft:loot_table',value=w('chests/'+REGIONS[i][3]))]),pool('seal_talisman',1,1,.35)]
        if token:pools.append(pool('faction_token'))
        if equipment:
            rate={'huashan_sect':.5,'demonic_citadel':1/3,'ice_cavern':.25,'inn':.75}[site]
            pools.append(dict(rolls=1,conditions=[dict(condition='minecraft:random_chance',chance=rate)],entries=[item(k) for k in equipment.split()]))
        data('loot_table/chests/'+site,dict(type='minecraft:chest',pools=pools))
def generate():
    legacy_chests()
    data('worldgen/configured_feature/regional_flora',dict(type=w('regional_flora'),config={}))
    data('worldgen/placed_feature/regional_flora',dict(feature=w('regional_flora'),placement=[]))
    for i in range(4):
        biome(i)
        village(i)
    for enemy,indices in {'bandit_warrior':[0,3],'demonic_footman':[1],'frost_beast':[2],'rogue_assassin':[3]}.items():
        file=D/('tags/worldgen/biome/spawns/'+enemy+'.json')
        obj=json.loads(file.read_text())
        obj['values']=list(dict.fromkeys(obj['values']+[w(REGIONS[i][0]) for i in indices]))
        put(file,obj)
    put(R/'data/minecraft/tags/worldgen/biome/is_overworld.json',dict(replace=False,values=[w(r[0]) for r in REGIONS]))
if __name__=='__main__':generate()
```

## tools/regions_video.py

```py
from film_titles import timeline,header,label,encode,Path,gold,jade,ivory,slate,re
from verify_regions import check

check(Path.cwd())
actor=timeline('Swordsman')
observer=timeline('Witness')
server=Path('Swordsman.log').read_text('utf8',errors='replace')
cards=[
    ('화산파   /   매향촌','장경각과 연무장','매화 꽃잎 정수','매화난무','HUASHAN'),
    ('마교   /   혈월채','흑석 제단과 마공 수련장','혈련','혈월참','DEMON'),
    ('북해빙궁   /   설련촌','설궁과 한빙동굴','만년설삼','빙백검강','NORTH'),
    ('강호 중원   /   청풍진','객잔과 표국, 비무대','천년영지','천산비표술','CENTRAL')
]
subs=header(1280,536)
frames=0
filters=[]
for n,(town,land,herb,book,region) in enumerate(cards):
    xyz=re.search(r'NATURAL '+region+r' 20790401 ([-0-9, ]+) wuxia_rpg:',server)[1]
    for purchase in (False,True):
        index=(410 if purchase else 400)+n
        assert actor[index]==observer[index]
        offset,length=actor[index]
        if purchase:
            offset+=19;length-=23
        s,e=frames,frames+length
        frames=e
        for player in (0,1):
            crop=',scale=640:360:flags=lanczos'
            filters.append(f'[{player}:v]trim=start_frame={offset}:end_frame={offset+length},setpts=PTS-STARTPTS{crop},setsar=1[t{index}_{player}]')
        filters.append(f'[t{index}_0][t{index}_1]hstack[p{index}]')
        subs+=label(s,e,24,28,'무림   /   04   강호 탐방',22,jade,4)
        subs+=label(s,e,640,28,town,31,gold)
        subs+=label(s,e,1256,28,f'0{n+1}     /     04',21,slate,6)
        subs+=label(s,e,320,70,'플레이어 1   ·   약재 구입' if purchase else '플레이어 1   ·   본당 정면',20,ivory)
        subs+=label(s,e,960,70,'플레이어 2   ·   비급 구입' if purchase else '플레이어 2   ·   마을 전경',20,ivory)
        subs+=label(s,e,24,477,herb+'   /   은자 12 → 9' if purchase else land,24,jade,4)
        subs+=label(s,e,1256,477,book+'   /   금자 2 → 1' if purchase else '마을 중심    '+xyz,24,gold,6)
        subs+=label(s,e,24,510,'Minecraft Java 1.21.1     /     Fabric     /     Rise of the Murim 0.8.0',18,slate,4)
        subs+=label(s,e,1256,510,'동일한 장로와 동시 거래' if purchase else '자연 생성     /     시드 20790401',19,slate,6)
filters.append(''.join(f'[p{j+i}]' for i in range(4) for j in (400,410))+'concat=n=8:v=1:a=0,pad=1280:536:0:90:color=0x0b1b20,drawbox=x=639:y=90:w=2:h=360:c=0xc7b48b:t=fill')
encode(['-i','Swordsman.mp4','-i','Witness.mp4'],';'.join(filters),'Murim-Stage4',subs,frames)
print(frames,frames/20)
```

## tools/stage_four.py

```py
from pathlib import Path
from zipfile import ZipFile,ZIP_DEFLATED
import gzip,json,hashlib,subprocess

root=Path(__file__).resolve().parents[1]
release=root/'release'
game=release/'Rise-of-the-Murim-1.21.1-0.8.0.jar'
markup=release/'Murim-Stage4.md'
source=release/'Murim-Stage4-source.zip'
def rel(path):return path.relative_to(root).as_posix()
def paths(*args):
    data=subprocess.check_output(['git',args[0],'-z',*args[1:]],cwd=root)
    return [root/n for n in data.decode().split(chr(0)) if n]
files=sorted(p for p in paths('diff','--name-only','fc733c7','--','src','tools','.github','build.gradle') if p.is_file())
assert any(p.name=='Region.java' for p in files)
text=(root/'docs/regions.md').read_text('utf8').strip()+'\n'
with ZipFile(game) as jar:
    assert jar.testzip() is None
    for p in files:
        if p.is_relative_to(root/'src/main/resources') and p.name not in ('fabric.mod.json','wuxia_rpg.mixins.json'):
            assert jar.read(p.relative_to(root/'src/main/resources').as_posix())==p.read_bytes(),p
        if p.suffix=='.nbt':
            assert gzip.decompress(p.read_bytes())[0]==10
            text+='\n## '+rel(p)+'\n\nSHA-256  '+hashlib.sha256(p.read_bytes()).hexdigest()+'\n'
        elif p.suffix in ('.java','.json','.py','.gradle','.yml'):
            body=p.read_text('utf8')
            if p.suffix=='.json':body=json.dumps(json.loads(body),ensure_ascii=False,indent=2)
            if p.suffix=='.java':assert 'ParticleTypes' not in body and '/*' not in body and '//' not in body,p
            text+='\n## '+rel(p)+'\n\n'+chr(96)*3+p.suffix[1:]+'\n'+body.rstrip()+'\n'+chr(96)*3+'\n'
markup.write_text(text,encoding='utf8',newline='\n')
with ZipFile(source,'w',compression=ZIP_DEFLATED,compresslevel=9) as out:
    for p in paths('ls-files','--','src','gradle','tools','docs','.github/workflows','*.gradle','gradle.properties','gradlew','gradlew.bat','README.md','License.md','WUXIA_1.21.1.md'):
        if p.is_file():out.write(p,rel(p))
    out.write(markup,rel(markup))
with ZipFile(source) as out:
    assert out.testzip() is None
    assert len(out.namelist())==len(set(out.namelist()))
    for p in files:assert out.read(rel(p))==p.read_bytes()
    print(len(files),'changed files',len(out.namelist()),'entries',source.stat().st_size,'bytes')
```

## tools/verify_regions.py

```py
from pathlib import Path
import re, math, json

def near(n,rate,hits):
    sigma=math.sqrt(n*rate*(1-rate))
    if abs(hits-n*rate)>6*sigma+2:raise ValueError((hits,n*rate))
def check(folder):
    logs=[(folder/(name+'.log')).read_text(encoding='utf8',errors='replace') for name in ('Swordsman','Witness')]
    for s in logs:
        assert 'FILM_DONE' in s
        assert sorted(re.findall(r'ELDER_UI (41[0-3]) [^\n]+ 7 true',s))==['410','411','412','413']
    host=logs[0]
    for region,biome in zip(('HUASHAN','DEMON','NORTH','CENTRAL'),('volcanic_peaks','demonic_wastes','north_sea_ice','central_plains')):
        assert re.search(r'NATURAL '+region+r' [^\n]+ wuxia_rpg:'+biome+r' chests=2 plants=[1-9]',host)
        for player,sums in [('Swordsman','1 9 2'),('Witness','1 12 1')]:
            assert re.search('LIVE_TRADE '+region+' '+player+r' \w+ '+sums,host)
        m=re.search(r'ODDS '+region+r' (\d+) (\d+) (\d+) (\d+) (\[.+?\]) (\[.+?\])',host)
        assert m,region
        n=int(m[1]);grades=json.loads(m[5]);books=json.loads(m[6])
        assert n==500000 and sum(grades)==sum(books)
        for j,prob in enumerate([.45,.15,.08]):near(n,prob,int(m[j+2]))
        for j in range(5):near(n,.02/10**j,grades[j])
        for seen in books:near(sum(grades),.25,seen)
        print(m[0])
if __name__=='__main__':
    import sys
    check(Path(sys.argv[1]))
```
