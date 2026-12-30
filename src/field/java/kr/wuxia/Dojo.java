package kr.wuxia;

import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.world.GameMode;
import net.minecraft.util.Hand;
import static kr.wuxia.Wuxia.*;

final class Dojo {
    static final boolean enabled=Boolean.getBoolean("murim.dojo");
    static final String[] items={"heaven_sword","crescent_saber","twin_swords","vajra_gauntlet","storm_spear",
        "dagger","formation_talisman","shuriken","war_fan","chain_whip","solar_pill","rice_wine","dumpling","iron_wuxia_sword","diamond_sword","black_iron_greatsword","bamboo_sword","sunset_saber","plum_blossom_sword","binding_talisman"};
    private final LoadTrial load=new LoadTrial();
    private int duelTime;
    private final DuelTest bouts=new DuelTest();
    boolean tick(Field f,int time,int y,ServerPlayerEntity p,LivingEntity dummy){
        if(time<0)return false;
        int index=time/85,t=time%85;
        if(!Boolean.getBoolean("murim.remote")&&index==14)return true;
        if(index>=items.length)return load.step(f,p,dummy)&&bouts.tick(f,duelTime++,y,p,dummy);
        var s=get(p);var d=s.data;String key=items[index];
        if(t==0){
            p.changeGameMode(GameMode.SURVIVAL);p.stopUsingItem();p.getInventory().clear();p.clearStatusEffects();
            p.teleport(p.getServerWorld(),.5,y,.5,0,9);
            dummy.extinguish();dummy.clearStatusEffects();dummy.setFrozenTicks(0);
            dummy.setPosition(.5,y,2.48);
            var g=(Gear)Gear.item(index==14?"iron_wuxia_sword":key);
            d.school=g.spec==null?1:g.spec.type();d.sect=0;d.books=(1L<<Arts.foundation(d.school))|(1L<<35);d.attackEnd=d.moveEnd=0;
            d.energy(index>=10&&index<13?15:60);d.spirit(40);p.setHealth(index==12?8:p.getMaxHealth());
            p.setStackInHand(Hand.MAIN_HAND,index==14?net.minecraft.item.Items.DIAMOND_SWORD.getDefaultStack():g.getDefaultStack());s.dirty=true;
            if(index==18){
                p.equipStack(net.minecraft.entity.EquipmentSlot.CHEST,Gear.item("huashan_chestplate").getDefaultStack());
                p.equipStack(net.minecraft.entity.EquipmentSlot.LEGS,Gear.item("huashan_leggings").getDefaultStack());
                p.equipStack(net.minecraft.entity.EquipmentSlot.FEET,Gear.item("huashan_boots").getDefaultStack());
                Field.look(f.viewer(),new net.minecraft.util.math.Vec3d(-2.9,y+1.45,2.75),new net.minecraft.util.math.Vec3d(.5,y+1.04,1.25));
            }
            if(index==19){
                d.books|=1L<<34;
                Field.look(f.viewer(),new net.minecraft.util.math.Vec3d(-1.87,y+1.64,4.97),new net.minecraft.util.math.Vec3d(.5,y+.79,2.4));
            }
            f.slate(800+index,key);
        }
        if(t==82){
            var held=p.getMainHandStack();
            boolean ok=index==14?held.isOf(net.minecraft.item.Items.DIAMOND_SWORD):index>=15?held.getDamage()>0:index==13?d.moveEnd>0:index>=10?held.isEmpty():held.getDamage()>0;
            System.out.println("DOJO_CHECK "+key+" "+held.getDamage()+" "+held.getMaxDamage()+" "+held.getCount()+" "+d.qi+" "+ok);
        }
        return false;
    }
}
