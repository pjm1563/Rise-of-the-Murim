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
    static final IntProperty SCHOOL=IntProperty.of("school",0,20);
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
            if(site>=13)return Wonders.train(p,site-13,pos);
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
