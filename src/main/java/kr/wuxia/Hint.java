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
        "plum_market","pine_village","red_dune_village","bamboo_village","moon_harbor","huashan_village","demon_village","ice_palace_village","central_village","millennial_cavern","golden_vault","north_sanctuary","cloud_range",
        "venom_grove","wudang_summit","orchard_hamlet","jianghu_fortress"};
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
        final TagKey<net.minecraft.world.biome.Biome> biomes;
        int tested,x,z,dx=1,dz;
        Search(int index,boolean scroll,ServerPlayerEntity p){
            this(index,scroll,p.getBlockPos(),p.getServerWorld());
        }
        Search(int index,boolean scroll,BlockPos origin,ServerWorld world){
            this.index=index;this.scroll=scroll;this.origin=origin;
            int district=index-Market.FIRST_SITE-Market.TOWNS.length;
            region=district<0||district>=Region.ALL.length?null:Region.ALL[district];
            var key=id(POINTS[index]);
            tag=TagKey.of(RegistryKeys.STRUCTURE,key);
            biomes=TagKey.of(RegistryKeys.BIOME,key);
            var set=world.getRegistryManager().get(RegistryKeys.STRUCTURE_SET).get(key);
            spread=set!=null&&set.placement() instanceof RandomSpreadStructurePlacement s?s:null;
            spacing=spread==null?0:spread.getSpacing()*16;
        }
        boolean more(){return spacing>0&&tested<(region==null?(index>=Wonders.FIRST?1681:81):9409);}
        private boolean possible(ServerWorld world,BlockPos origin){
            if(spread==null)return true;
            var chunk=spread.getStartChunk(world.getSeed(),origin.getX()>>4,origin.getZ()>>4);
            int x=chunk.getCenterX(),z=chunk.getCenterZ();
            if(index>=Wonders.FIRST){
                for(int dx=-24;dx<=24;dx+=24)for(int dz=-24;dz<=24;dz+=24)
                    if(world.getGeneratorStoredBiome((x+dx)>>2,index==Wonders.FIRST?6:24,(z+dz)>>2).isIn(biomes))return true;
                return false;
            }
            if(world.getGeneratorStoredBiome(x>>2,24,z>>2).matchesKey(region.key))return true;
            for(int dx=-17;dx<=17;dx+=34)for(int dz=-17;dz<=17;dz+=34){
                if(world.getGeneratorStoredBiome((x+dx)>>2,24,(z+dz)>>2).matchesKey(region.key))return true;
            }
            return false;
        }
        BlockPos scan(ServerWorld world){
            if(region==null&&index<Wonders.FIRST)return world.locateStructure(tag,next(),0,false);
            long start=System.nanoTime();
            for(int i=0;i<64&&more();i++){
                var candidate=next();
                if(possible(world,candidate))return world.locateStructure(tag,candidate,0,false);
                if(System.nanoTime()-start>2_000_000L)break;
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
        msg(p,"§b✦ "+(n>=Wonders.FIRST?Wonders.NAMES[n-Wonders.FIRST]:n>=Market.FIRST_SITE?Market.name(n-Market.FIRST_SITE):n>=1&&n<=9?SECTS[n]:POINTS[n])+"의 기운이 "+dir+"쪽 "+(int)Math.hypot(dx,dz)+"블록 앞에서 느껴집니다.");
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
