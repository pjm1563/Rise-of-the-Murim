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
        var quest=literal("quest");
        for(String verb:List.of("take","cancel","claim")){
            quest.then(literal(verb).then(net.minecraft.server.command.CommandManager.argument("id",
                com.mojang.brigadier.arguments.IntegerArgumentType.integer(1,Journal.JOBS.length)).executes(ctx->
                Journal.act(ctx.getSource().getPlayerOrThrow(),verb,com.mojang.brigadier.arguments.IntegerArgumentType.getInteger(ctx,"id")))));
        }
        dispatcher.register(literal("murim").then(quest).then(Benchmark.command())
            .then(literal("brew").executes(c->Brews.book(c.getSource().getPlayerOrThrow())))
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
        report(p,label,fx,e,amount,heal,false);
    }
    static void report(ServerPlayerEntity p,String label,MurimEffectType fx,LivingEntity e,float amount,boolean heal,boolean crit){
        if(amount>0)Wire.send(p,new Wire.Number(e.getId(),amount,heal?2:crit?1:fx.name().contains("POISON")?3:0));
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
        pack(boxes,"영약 · 미정련과 완성 영단",Items.GREEN_SHULKER_BOX,pills);
        Item[] dyes={Items.WHITE_SHULKER_BOX,Items.CYAN_SHULKER_BOX,Items.PURPLE_SHULKER_BOX,Items.YELLOW_SHULKER_BOX,Items.RED_SHULKER_BOX};
        for(int grade=0;grade<5;grade++){
            List<ItemStack> pages=new ArrayList<>();
            for(String key:books)pages.add(Manual.stack(key,grade));
            pack(boxes,Manual.NAMES[grade]+" 비급",dyes[grade],pages);
        }
        pack(boxes,"무림 양조 · 투척 독과 약수",Items.LIME_SHULKER_BOX,Brews.kit());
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
