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
    public int qi=60, xp, skills, school, sect, pills, books, contribution, bonus, herbs;
    // Three four-bit book IDs. Zero is an empty slot, including on pre-0.4 saves.
    int slots;
    int passive(){return Arts.at(slots,2);}
    int dashCost(){return dashCost(skills)-(passive()==9?3:0);}
    boolean equip(int slot,int book){
        if(slot<0||slot>2||school==0)return false;
        if(book!=0&&(!Arts.unlocked(book,school,books)||(slot==2)!=(book<10)))return false;
        if(book!=0&&slot<2&&Arts.at(slots,1-slot)==book)slots&=~(15<<(4*(1-slot)));
        slots=(slots&~(15<<(4*slot)))|(book<<(4*slot));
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
    int cap(){return CAPS[rank()]+bonus;}
    void energy(int v){int q=Math.clamp(v,0,cap()); if(q!=qi){qi=q;markDirty();}}
    void gain(int v){if(v>0 && xp<1000000){xp=Math.min(1000000,xp+v);markDirty();}}
    boolean choose(int n){if(n<1||n>4||school!=0)return false;school=n;markDirty();return true;}
    boolean join(int n){if(n==0||n!=school||sect!=0)return false;sect=n;markDirty();return true;}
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
        p.pills=n.getInt("p");p.books=n.getInt("b");p.contribution=n.getInt("c");p.bonus=n.getInt("m");p.herbs=n.getInt("h");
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
        put(n,"x",xp);put(n,"s",school);put(n,"f",sect);put(n,"p",pills);put(n,"b",books);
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
