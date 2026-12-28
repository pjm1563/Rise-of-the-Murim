package kr.wuxia;

import java.util.*;
import net.minecraft.server.network.ServerPlayerEntity;
import static kr.wuxia.Wuxia.*;

/** The server resolves every purchase from the actual trader, never from a client-supplied price. */
public final class Market {
    public static final String[] TOWNS={"중원 매화장","북방 설송촌","서역 적사채","남강 청죽리","동해 해월진"};
    public static final int FIRST_SITE=19;
    public record Offer(String currency,int price,String item){}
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
        if(region<0||region>=LOCAL.length)return List.of();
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
        if(!forge&&f.getType()!=Actors.FRIENDS.get("wuxia_merchant_npc"))return false;
        var rows=offers(f.school-101,forge);
        if(index<0||index>=rows.size())return false;
        var offer=rows.get(index);
        if(!Social.pay(p,offer.currency,offer.price)){msg(p,"§e거래에 필요한 화폐가 부족합니다.");return false;}
        give(p,offer.item);
        get(p).sound.play(p,p.getPos(),ModSounds.JADE,1.25f);
        return true;
    }
}
