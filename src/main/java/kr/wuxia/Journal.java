package kr.wuxia;

import java.util.*;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import static kr.wuxia.Wuxia.*;

public final class Journal {
    public enum Job {
        HUNT("산적 토벌","산적 무사 4명 처치",4,12,"silver_tael",4),
        FOCUS("내공 다지기","30초 운기조식",30,6,"clear_mind_pill",2),
        PATH("강호 순례","다른 기연 비석 2곳에서 수련",2,15,"gold_tael",1),
        DRILL("실전 연무","병기로 적대 몹 10회 적중",10,10,"wound_ointment",4),
        SERPENT("흑수사 토벌","흑수사 처치에 직접 참여",1,30,"marrow_pill",1),
        FORTRESS("강호성 입문","강호성 비석에서 수련",1,12,"silver_tael",5),
        REGENT("잔양의 끝","적양무군 토벌",1,35,"sunset_saber",1),
        WARDEN("설원 검증","설령수호장 토벌",1,35,"bamboo_sword",1),
        CIRCUIT("팔경 순례","서로 다른 기연 비석 8곳 수련",8,45,"gold_tael",3);
        public final String title,goal,item;
        public final int target,xp,amount;
        Job(String title,String goal,int target,int xp,String item,int amount){
            this.title=title;this.goal=goal;this.target=target;this.xp=xp;this.item=item;this.amount=amount;
        }
        public int id(){return ordinal()+1;}
        public static Job byId(int id){return id>=1&&id<=JOBS.length?JOBS[id-1]:null;}
    }
    public static final Job[] JOBS=Job.values();
    private static final int[] LEVELS={0,10,35,80,160,300};
    public static final String[] RANK={"초학","입문","소성","숙련","대성","통달"};
    public static int rank(int xp){
        int i=0;while(i+1<LEVELS.length&&xp>=LEVELS[i+1])i++;return i;
    }
    public static int next(int xp){return LEVELS[Math.min(rank(xp)+1,LEVELS.length-1)];}
    final Map<String,Integer> weapons=new HashMap<>();
    final long[] cooldown=new long[JOBS.length];
    int active,count,visited;
    private int ticks;
    private long nextHit;
    int score(String key){return weapons.getOrDefault(key,0);}
    float factor(Gear.Spec spec){
        String key=Gear.weaponKey(spec);
        return key==null?1:1+.02f*rank(score(key));
    }
    Wire.Ledger snapshot(ServerPlayerEntity p,long now){return snapshot(p,now,null);}
    Wire.Ledger snapshot(ServerPlayerEntity p,long now,Wire.Ledger old){
        String key=p.getMainHandStack().getItem() instanceof Gear g&&g.spec!=null?g.key:"";
        int lock=0;
        for(int i=0;i<JOBS.length;i++)if(now<cooldown[i])lock|=1<<i;
        int mastery=score(key);
        if(old!=null&&active==old.active()&&count==old.count()&&lock==old.lock()
            &&mastery==old.mastery()&&key.equals(old.weapon()))return old;
        return new Wire.Ledger(active,count,lock,key,mastery);
    }
    void save(NbtCompound n){
        if(!weapons.isEmpty()){
            var values=new NbtCompound();
            weapons.forEach(values::putInt);
            n.put("weapons",values);
        }
        int last=cooldown.length;
        while(last>0&&cooldown[last-1]==0)last--;
        if(last>0)n.putLongArray("questTimers",java.util.Arrays.copyOf(cooldown,last));
        if(active!=0){
            n.putInt("contract",active);n.putInt("steps",count);n.putInt("visited",visited);
        }
    }
    void load(NbtCompound n){
        var data=n.getCompound("weapons");
        for(String k:data.getKeys())if(Gear.ALL.get(k) instanceof Gear g&&g.spec!=null)
            weapons.put(k,Math.clamp(data.getInt(k),0,300));
        var times=n.getLongArray("questTimers");
        System.arraycopy(times,0,cooldown,0,Math.min(times.length,cooldown.length));
        var job=Job.byId(n.getInt("contract"));
        if(job!=null){
            active=job.id();count=Math.clamp(n.getInt("steps"),0,job.target);
            visited=n.getInt("visited")&255;
        }
    }
    static int act(ServerPlayerEntity p,String verb,int id){
        Job job=Job.byId(id);var s=get(p);var d=s.data;var j=d.journal;long now=clock(p);
        if(job==null||!p.isAlive()||p.isSpectator()||d.school==0)return 0;
        if(verb.equals("take")){
            if(j.active!=0||j.cooldown[id-1]>now)return 0;
            j.active=id;j.count=j.ticks=j.visited=0;
            msg(p,"§6의뢰 수락 · "+job.title);
        }else{
            if(j.active!=id)return 0;
            boolean done=j.count==job.target;
            if(!(verb.equals("claim")&&done||verb.equals("cancel")&&!done))return 0;
            j.active=j.count=j.visited=j.ticks=0;
            if(done){
                j.cooldown[id-1]=now+24000;
                d.gain(job.xp);d.contribution+=2;
                var stack=new ItemStack(Gear.item(job.item),job.amount);
                p.sendMessage(Text.literal("§6"+job.title+" 완료 · 숙련 +"+job.xp+" · 공헌 +2 · ").append(stack.getName()).append(" ×"+job.amount));
                p.getInventory().offerOrDrop(stack);
                s.sound.play(p,p.getPos(),ModSounds.JADE,1.15f);
            }else msg(p,"§7의뢰를 내려놓았습니다.");
        }
        d.markDirty();s.dirty=true;
        return 1;
    }
    void advance(ServerPlayerEntity p,Job job){
        if(active!=job.id()||count>=job.target)return;
        count++;var s=get(p);s.dirty=true;s.data.markDirty();
        if(count==job.target)p.sendMessage(Text.literal("§6"+job.title+" 달성 · ").append(Text.keybind("key.wuxia_rpg.training")).append(" → 의뢰에서 보상을 받으세요.")
            .append(Social.link("수령","/murim quest claim "+active)));
    }
    void focus(ServerPlayerEntity p){
        if(active==Job.FOCUS.id()&&++ticks==20){ticks=0;advance(p,Job.FOCUS);}
    }
    void visit(ServerPlayerEntity p,int i){
        if(i<0||i>=8)return;
        if(i==7)advance(p,Job.FORTRESS);
        var job=Job.byId(active);
        if((job!=Job.PATH&&job!=Job.CIRCUIT)||(visited&(1<<i))!=0)return;
        visited|=1<<i;advance(p,job);
    }
    void practice(ServerPlayerEntity p,LivingEntity target,Gear.Spec spec){
        if(!(target instanceof HostileEntity)&&!(target instanceof Actors.Friend f&&f.dummy()))return;
        String key=Gear.weaponKey(spec);
        long now=clock(p);
        if(key==null||now<nextHit||p.isSpectator())return;
        nextHit=now+10;
        if(target instanceof HostileEntity)advance(p,Job.DRILL);
        int old=score(key);
        if(old>=(target instanceof Actors.Friend?10:300))return;
        weapons.put(key,old+1);
        get(p).data.markDirty();get(p).dirty=true;
        if(rank(old)!=rank(old+1))p.sendMessage(Text.literal("§6병기 숙련 · ").append(Gear.item(key).getName()).append(" · "+RANK[rank(old+1)]));
    }
    static void killed(Actors.Enemy mob,ServerPlayerEntity killer){
        if(mob.is("bandit_warrior")&&killer!=null)get(killer).data.journal.advance(killer,Job.HUNT);
        if(mob.champion()&&killer!=null&&!killer.isSpectator())
            get(killer).data.journal.advance(killer,mob.frost()?Job.WARDEN:Job.REGENT);
        if(!mob.is("black_water_serpent"))return;
        for(var p:mob.getWorld().getPlayers()){
            if(p instanceof ServerPlayerEntity user&&user.isAlive()&&!user.isSpectator()&&mob.squaredDistanceTo(user)<=48*48&&
                (user==killer||mob.recent(user)))get(user).data.journal.advance(user,Job.SERPENT);
        }
    }
}
