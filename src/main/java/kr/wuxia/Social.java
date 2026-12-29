package kr.wuxia;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.*;
import net.minecraft.util.math.*;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import java.util.*;
import static net.minecraft.server.command.CommandManager.*;
import static kr.wuxia.Wuxia.*;

final class Social {
    record Request(UUID from,boolean here,long until){}
    static final Map<UUID,Request> requests=new HashMap<>(),invites=new HashMap<>();
    static final Set<UUID> disabled=new HashSet<>();
    static final Map<UUID,LinkedHashSet<UUID>> parties=new HashMap<>();
    static void reset(){requests.clear();invites.clear();disabled.clear();parties.clear();}
    static void cancel(UUID u){
        for(var m:List.of(requests,invites))m.entrySet().removeIf(e->e.getKey().equals(u)||e.getValue().from.equals(u));
    }
    static void expire(long now){requests.values().removeIf(r->r.until<=now);invites.values().removeIf(r->r.until<=now);}
    static void leave(UUID u){cancel(u);disabled.remove(u);quit(u);}
    static void quit(UUID u){var team=parties.remove(u);if(team!=null)team.remove(u);}
    static boolean allies(ServerPlayerEntity a,ServerPlayerEntity b){
        var team=parties.get(a.getUuid());return a!=b && team!=null && team.contains(b.getUuid());
    }
    static void reward(ServerPlayerEntity p,boolean boss){
        payReward(p,boss);
        var team=parties.get(p.getUuid());
        if(team!=null)for(UUID u:team){
            var v=p.getServer().getPlayerManager().getPlayer(u);
            if(v!=null&&v!=p&&v.getWorld()==p.getWorld()&&v.squaredDistanceTo(p)<=32*32)payReward(v,boss);
        }
    }
    static void payReward(ServerPlayerEntity p,boolean boss){
        var d=get(p).data;d.gain(boss?20:2);
        if(boss){d.contribution+=10;d.markDirty();give(p,"faction_token");}
        else give(p,"copper_coin");
    }
    static Text link(String label,String command){
        return Text.literal(" §b["+label+"]").styled(s->s.withClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND,command)));
    }
    static void guide(ServerPlayerEntity p){
        if(get(p).data.school==0){Wire.send(p,new Wire.Hud(0,0,0,0,0,0,0,0,128));return;}
        p.sendMessage(Text.literal(SECTS[get(p).data.sect]).formatted(net.minecraft.util.Formatting.GOLD)
            .append(" · ").append(Text.keybind("key.wuxia_rpg.dash")).append(" 축지법 · ")
            .append(Text.keybind("key.wuxia_rpg.rest")).append(" 명상 · ")
            .append(Text.keybind("key.wuxia_rpg.training")).append(" 수련 · ")
            .append(Text.keybind("key.wuxia_rpg.quick")).append(" 회복 · ")
            .append(Text.keybind("key.wuxia_rpg.palm")).append(" 혈염장 · ")
            .append(Text.keybind("key.wuxia_rpg.map")).append(" 지도 · /homes 거점"));
    }
    static void register(CommandDispatcher<ServerCommandSource> dispatcher){
        for(String cmd:"wuxia party p tpa tpahere tpaccept tpyes tpdeny tpno tpcancel tptoggle sethome home homes delhome spawn back warp setwarp".split(" ")){
            if(dispatcher.getRoot().getChild(cmd)!=null)continue;
            var node=literal(cmd);
            if(cmd.equals("setwarp"))node.requires(s->s.hasPermissionLevel(2));
            node.executes(c->execute(c.getSource().getPlayerOrThrow(),cmd,""))
                .then(argument("arg",StringArgumentType.greedyString()).executes(c->execute(c.getSource().getPlayerOrThrow(),cmd,StringArgumentType.getString(c,"arg").trim())));
            dispatcher.register(node);
        }
    }
    static int execute(ServerPlayerEntity p,String cmd,String arg){
        var s=get(p);long now=clock(p);var u=p.getUuid();
        if(!p.isAlive()||p.isSpectator())return 0;
        if(cmd.equals("party")||cmd.equals("p")){party(p,cmd,arg);return 1;}
        if(cmd.equals("wuxia")){
            if(arg.startsWith("buy "))buy(p,arg.substring(4));
            else if(arg.equals("compass")&&s.data.school!=0)Hint.request(p,s.data.school==5?9:s.data.school);
            else if(arg.equals("guide") || arg.isEmpty()){
                if(now>=s.nextGuide && !p.getInventory().contains(new ItemStack(Gear.item("selection_book")))){
                    give(p,"selection_book");s.nextGuide=now+200;
                }
                guide(p);
            }
            return 1;
        }
        if(arg.length()>28||!arg.matches("[\\p{L}\\p{N}_-]*"))return 0;
        var manager=p.getServer().getPlayerManager();
        switch(cmd){
            case "tpa","tpahere"->{
                var v=manager.getPlayer(arg);
                if(v==null||v==p||disabled.contains(v.getUuid())||requests.containsKey(v.getUuid())||
                    requests.values().stream().anyMatch(r->r.from.equals(u))){msg(p,"§e요청을 보낼 수 없습니다.");return 0;}
                boolean here=cmd.equals("tpahere");
                requests.put(v.getUuid(),new Request(u,here,now+1200));
                v.sendMessage(Text.literal(p.getName().getString()+(here?" 님에게 이동하시겠습니까?":" 님이 당신에게 오려 합니다."))
                    .append(link("수락","/tpaccept")).append(link("거절","/tpdeny")));
                msg(p,"§a60초간 유효한 요청을 보냈습니다.");
            }
            case "tpaccept","tpyes","tpdeny","tpno"->{
                var r=requests.remove(u);
                if(r==null||r.until<=now){msg(p,"요청이 없거나 만료되었습니다.");return 0;}
                var v=manager.getPlayer(r.from);if(v==null||v.isSpectator()||v.isRemoved()||!v.isAlive())return 0;
                if(cmd.equals("tpdeny")||cmd.equals("tpno")){msg(v,"이동 요청이 거절되었습니다.");return 1;}
                var target=r.here?v:p;move(r.here?p:v,point(target));
            }
            case "tpcancel"->{Travel.cancel(u);requests.values().removeIf(r->r.from.equals(u));msg(p,"이동 요청을 취소했습니다.");}
            case "tptoggle"->{if(!disabled.remove(u))disabled.add(u);requests.remove(u);msg(p,disabled.contains(u)?"수신 끔":"수신 켬");}
            case "spawn"->{var w=p.getServer().getOverworld();move(p,new Profile.Spot("minecraft:overworld",w.getSpawnPos().asLong()));}
            case "back"->move(p,s.data.spots.get("back"));
            case "homes"->{
                Travel.prepare(p,s.data.spots.get("집 기본"));
                var list=Text.literal("§6내 거점");
                for(String key:s.data.spots.keySet())if(key.startsWith("집 ")){
                    String name=key.substring(2);
                    list.append(link(name,"/home "+name));
                }
                if(list.getSiblings().isEmpty())list.append(" §7/sethome 이름 으로 저장하세요.");
                p.sendMessage(list);
            }
            case "home","sethome","delhome"->{
                String k="집 "+(arg.isEmpty()?"기본":arg);
                if(cmd.equals("home"))move(p,s.data.spots.get(k));
                else if(cmd.equals("delhome")){
                    if(k.equals("집 기본"))Travel.forgetPreview(p);
                    if(!s.data.forget(k)){msg(p,"§e저장된 거점이 없습니다.");return 0;}
                    Wire.send(p,new Wire.Marker(k,0,true));msg(p,"거점을 삭제했습니다.");
                }
                else if(!s.data.hasSpace(k)){msg(p,"§e지도 공간이 부족합니다. /delhome 으로 거점을 삭제하세요.");return 0;}
                else {if(k.equals("집 기본"))Travel.forgetPreview(p);mark(p,k,p.getBlockPos());msg(p,"§a"+k+" 위치를 저장했습니다.");}
            }
            case "warp","setwarp"->{
                var warps=p.getServer().getOverworld().getPersistentStateManager().getOrCreate(Profile.TYPE,"wuxia_rpg_warps");
                if(arg.isEmpty())p.sendMessage(Text.literal("공용 워프 "+String.join(", ",warps.spots.keySet())));
                else if(cmd.equals("warp"))move(p,warps.spots.get(arg));
                else if(p.hasPermissionLevel(2)){
                    if(warps.spots.size()>=64&&!warps.spots.containsKey(arg)){msg(p,"§e워프 저장 한도에 도달했습니다.");return 0;}
                    warps.remember(arg,point(p));msg(p,"§a워프를 저장했습니다.");
                }
            }
        }
        return 1;
    }
    static Profile.Spot point(ServerPlayerEntity p){return new Profile.Spot(dim(p),p.getBlockPos().asLong());}
    static void move(ServerPlayerEntity p,Profile.Spot dest){
        var s=get(p);
        if(dest==null||clock(p)<s.nextTravel){msg(p,"§e목적지가 없거나 이동 대기 중입니다.");return;}
        var pos=BlockPos.fromLong(dest.pos());
        for(ServerWorld w:p.getServer().getWorlds())if(w.getRegistryKey().getValue().toString().equals(dest.dim())){
            if(!w.getWorldBorder().contains(pos))break;
            Travel.request(p,w,pos);return;
        }
        msg(p,"§c이동할 수 없는 지역입니다.");
    }
    static boolean arrive(ServerPlayerEntity p,ServerWorld w,BlockPos pos){
        for(int dy:new int[]{0,1,-1,2,-2,3,-3}){
            var q=pos.up(dy);
            if(!w.getBlockState(q.down()).isSideSolidFullSquare(w,q.down(),net.minecraft.util.math.Direction.UP)
                ||!w.isAir(q)||!w.isAir(q.up()))continue;
            var before=point(p);
            if(p.teleport(w,q.getX()+.5,q.getY(),q.getZ()+.5,Set.of(),p.getYaw(),p.getPitch())){
                get(p).data.remember("back",before);p.fallDistance=0;
                msg(p,"§a이동했습니다. /back 으로 돌아갈 수 있습니다.");return true;
            }
            msg(p,"§c이동할 수 없습니다.");return false;
        }
        msg(p,"§c안전하게 설 곳이 없습니다.");return false;
    }
    static void party(ServerPlayerEntity p,String cmd,String arg){
        UUID u=p.getUuid();var g=parties.get(u);var pm=p.getServer().getPlayerManager();
        if(cmd.equals("p")){
            if(g!=null&&!arg.isBlank())for(UUID id:g){var v=pm.getPlayer(id);if(v!=null)v.sendMessage(Text.literal("§b[파티] "+p.getName().getString()+" §f"+arg.replace("§","")));}
            return;
        }
        String[] a=arg.split(" ",2);var other=a.length==2?pm.getPlayer(a[1]):null;
        if(a[0].equals("create")&&g==null){g=new LinkedHashSet<>();g.add(u);parties.put(u,g);msg(p,"§a파티 생성 완료");return;}
        if(a[0].equals("deny")){invites.remove(u);msg(p,"초대를 거절했습니다.");return;}
        if(a[0].equals("accept")&&g==null){
            var r=invites.remove(u);
            if(r!=null&&r.until>clock(p)){
                var team=parties.get(r.from);
                if(team!=null&&team.getFirst().equals(r.from)&&team.size()<8){team.add(u);parties.put(u,team);msg(p,"§a파티에 합류했습니다.");return;}
            }
        }
        if(g==null){msg(p,"/party create · /party accept · /party deny");return;}
        boolean lead=g.getFirst().equals(u);
        switch(a[0]){
            case "leave"->{quit(u);invites.values().removeIf(r->r.from.equals(u));msg(p,"파티를 떠났습니다.");}
            case "invite"->{
                if(lead&&other!=null&&!parties.containsKey(other.getUuid())&&g.size()<8&&!invites.containsKey(other.getUuid())){
                    invites.put(other.getUuid(),new Request(u,false,clock(p)+1200));
                    other.sendMessage(Text.literal(p.getName().getString()+" 님의 파티 초대").append(link("수락","/party accept")).append(link("거절","/party deny")));
                }
            }
            case "kick"->{if(lead&&other!=null&&other!=p&&g.contains(other.getUuid())){quit(other.getUuid());msg(other,"파티에서 제외되었습니다.");}}
            case "tp"->{if(a.length==1)other=pm.getPlayer(g.getFirst());
                else if(other==null||!g.contains(other.getUuid())){msg(p,"접속 중인 파티원을 찾을 수 없습니다.");return;}
                if(other!=null&&g.contains(other.getUuid()))execute(p,"tpa",other.getName().getString());}
            default->{for(UUID id:g){var v=pm.getPlayer(id);if(v!=null)p.sendMessage(Text.literal((g.getFirst().equals(id)?"★ ":"· ")+v.getName().getString()+" HP "+(int)v.getHealth()+" "+v.getBlockPos().toShortString()));}}
        }
    }
    static final int FORGE_START=19;
    static final String[][] OFFERS={
        {"copper_coin","3","wound_ointment"},{"copper_coin","4","clear_mind_pill"},{"silver_tael","1","flying_dart"},
        {"silver_tael","1","wooden_sword"},{"gold_tael","1","sect_robe"},{"faction_token","1","immortal_pill"},
        {"copper_coin","10","silver_tael"},{"silver_tael","10","gold_tael"},{"silver_tael","2","encounter_scroll"},
        {"silver_tael","2","seal_talisman"},{"faction_token","1","sword_flight_manual"},
        {"silver_tael","4","snow_arc_manual"},{"silver_tael","4","ember_wheel_manual"},
        {"silver_tael","4","lion_roar_manual"},{"silver_tael","4","jade_rain_manual"},
        {"silver_tael","5","spring_breath_manual"},{"silver_tael","5","iron_skin_manual"},
        {"silver_tael","2","basic_qi_manual"},{"silver_tael","2","step_swiftness_manual"},
        {"meteor_iron_ingot","3","moonfall_sword"},{"meteor_iron_ingot","3","sunfire_saber"},
        {"refining_stone","3","tiger_knuckle"},{"white_jade","3","lotus_dart"},
        {"black_iron_ingot","4","storm_spear"},{"meteor_iron_ingot","3","eclipse_glaive"},
        {"black_iron_ore","2","black_iron_ingot"},{"meteor_iron_ore","2","meteor_iron_ingot"},
        {"black_iron_ingot","2","qinggang_sword"},{"meteor_iron_ingot","2","xuanming_sword"},
        {"refining_stone","2","vajra_gauntlet"},{"black_iron_ingot","3","overlord_saber"},
        {"refining_stone","3","qingfeng_boots"},{"meteor_iron_ingot","3","qianzhi_boots"},{"white_jade","3","jade_talisman"}};
    static void shop(ServerPlayerEntity p,Actors.Friend npc,boolean forge){
        if(clock(p)<get(p).nextNpc)return;get(p).nextNpc=clock(p)+10;
        if(npc.school>=101&&npc.school<101+Market.TOWNS.length){
            Market.open(p,npc,forge);return;
        }
        p.sendMessage(Text.literal(forge?"§6대장간 · 제련과 강화":"§6강호 상단 · 교환할 물품을 누르세요."));
        for(int i=forge?FORGE_START:0;i<(forge?OFFERS.length:FORGE_START);i++){
            var o=OFFERS[i];
            p.sendMessage(Text.empty().append(Gear.item(o[0]).getName()).append(" ×"+o[1]+" → ")
                .append(Gear.item(o[2]).getName()).append(link("교환","/wuxia buy "+npc.getId()+" "+i)));
        }
    }
    static boolean pay(ServerPlayerEntity p,String k,int qty){
        var inv=p.getInventory();var item=Gear.item(k);if(inv.count(item)<qty)return false;
        for(int i=0;i<inv.size()&&qty>0;i++)if(inv.getStack(i).isOf(item)){
            int n=Math.min(qty,inv.getStack(i).getCount());inv.removeStack(i,n);qty-=n;
        }
        return qty==0;
    }
    static void buy(ServerPlayerEntity p,String input){
        try{
            var args=input.split(" ",2);if(args.length!=2)return;
            var e=p.getWorld().getEntityById(Integer.parseInt(args[0]));int i=Integer.parseInt(args[1]);
            if(i<0||i>=OFFERS.length||!(e instanceof Actors.Friend npc)||npc.school>=101||!npc.isAlive()||p.squaredDistanceTo(e)>36||
                e.getType()!=Actors.FRIENDS.get(i>=FORGE_START?"blacksmith_npc":"wuxia_merchant_npc")||!p.canSee(e))return;
            var o=OFFERS[i];if(pay(p,o[0],Integer.parseInt(o[1])))give(p,o[2]);else msg(p,"§e교환 재료가 부족합니다.");
        }catch(NumberFormatException ignored){}
    }
}
