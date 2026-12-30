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
    int restorations,marrow,wonders;
    public long books;
    final Journal journal=new Journal();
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
    int cap(){return CAPS[rank()]+bonus+10*restorations+(has(1)?20:0);}
    void energy(int v){int q=Math.clamp(v,0,cap()); if(q!=qi){qi=q;markDirty();}}
    void gain(int v){if(v>0 && xp<1000000){xp=Math.min(1000000,xp+v+(has(7)?1:0));markDirty();}}
    boolean choose(int n){if(n<1||n>5||school!=0)return false;school=n;markDirty();return true;}
    boolean join(int n){if(n<1||n>12||Wuxia.lineage(n)!=school||sect!=0)return false;sect=n;markDirty();return true;}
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
        p.journal.load(n);
        p.wonders=n.getInt("wonders")&255;
        p.restorations=Math.clamp(n.getInt("restorations"),0,3);
        p.marrow=Math.clamp(n.getInt("marrow"),0,3);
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
        put(n,"x",xp);put(n,"s",school);put(n,"f",sect);put(n,"p",pills);if(books!=0){
            n.putLong("b",books);
            int last=grades.length;
            while(last>0&&grades[last-1]==0)last--;
            if(last>0)n.putByteArray("grades",Arrays.copyOf(grades,last));
        }
        journal.save(n);
        put(n,"wonders",wonders);put(n,"restorations",restorations);put(n,"marrow",marrow);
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
