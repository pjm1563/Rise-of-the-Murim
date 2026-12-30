package kr.wuxia.effect;

import java.util.*;
import kr.wuxia.Wuxia;
import net.fabricmc.fabric.api.networking.v1.*;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public record EffectBatch(Identifier dimension,List<Mark> marks,int run) implements CustomPayload {
    public EffectBatch(Identifier dimension,List<Mark> marks){this(dimension,marks,0);}
    public static final Id<EffectBatch> ID=new Id<>(Wuxia.id("ink_strokes"));
    public static final int MAX=96;
    private static final Map<ServerPlayerEntity,Pending> pending=new IdentityHashMap<>();
    public record Mark(MurimEffectType type,Vec3d pos,float yaw,float pitch,float scale,int stroke){
        public Mark {
            if(type==null||!Double.isFinite(pos.lengthSquared())||!Float.isFinite(yaw)||!Float.isFinite(pitch)
                ||!Float.isFinite(scale)||scale<.025f||scale>24||Math.abs((long)stroke)>9)throw new IllegalArgumentException("invalid effect");
        }
        public MurimEffectEntity entity(World world){
            var e=new MurimEffectEntity(MurimEffectManager.ENTITY,world);
            e.configure(type,scale);
            if(stroke!=0)e.stroke(stroke);
            e.refreshPositionAndAngles(pos.x,pos.y,pos.z,yaw,pitch);
            return e;
        }
    }
    public EffectBatch {
        if(marks.isEmpty()||marks.size()>MAX)throw new IllegalArgumentException("effect count");
        marks=List.copyOf(marks);
    }
    public static final PacketCodec<RegistryByteBuf,EffectBatch> CODEC=PacketCodec.of((packet,b)->{
        b.writeIdentifier(packet.dimension);
        b.writeVarInt(packet.run);
        b.writeByte(packet.marks.size());
        var base=packet.marks.getFirst().pos;
        b.writeDouble(base.x);b.writeDouble(base.y);b.writeDouble(base.z);
        for(int i=0;i<packet.marks.size();i++){
            var m=packet.marks.get(i);
            b.writeVarInt(m.type.ordinal());
            if(i!=0){
                b.writeFloat((float)(m.pos.x-base.x));b.writeFloat((float)(m.pos.y-base.y));b.writeFloat((float)(m.pos.z-base.z));
            }
            b.writeFloat(m.yaw);b.writeFloat(m.pitch);b.writeFloat(m.scale);b.writeByte(m.stroke);
        }
    },b->{
        var dim=b.readIdentifier();
        int run=b.readVarInt();
        int count=b.readUnsignedByte();
        if(count==0||count>MAX)throw new IllegalArgumentException("effect count");
        var base=new Vec3d(b.readDouble(),b.readDouble(),b.readDouble());
        var marks=new ArrayList<Mark>(count);
        for(int i=0;i<count;i++){
            int type=b.readVarInt();
            var kind=MurimEffectType.byId(type);
            if(type!=kind.ordinal())throw new IllegalArgumentException("unknown effect");
            marks.add(new Mark(kind,i==0?base:base.add(b.readFloat(),b.readFloat(),b.readFloat()),b.readFloat(),b.readFloat(),b.readFloat(),b.readByte()));
        }
        return new EffectBatch(dim,marks,run);
    });
    public Id<EffectBatch> getId(){return ID;}
    private static final class Pending {
        final ServerWorld world;
        final List<Mark> marks=new ArrayList<>(8);
        Pending(ServerWorld w){world=w;}
        void add(Mark mark){
            if(marks.size()<MAX){marks.add(mark);return;}
            if(mark.stroke==0)return;
            for(int i=MAX-1;i>=0;i--)if(marks.get(i).stroke==0){marks.set(i,mark);return;}
        }
    }
    static boolean queue(ServerWorld world,Mark mark){
        var players=world.getPlayers();
        if(players.isEmpty())return false;
        for(var p:players)if(p.squaredDistanceTo(mark.pos)<32*32&&!pending.containsKey(p)&&!ServerPlayNetworking.canSend(p,ID))return false;
        for(var p:players){
            if(p.squaredDistanceTo(mark.pos)>=32*32)continue;
            Pending batch=pending.get(p);
            if(batch==null||batch.world!=world)pending.put(p,batch=new Pending(world));
            batch.add(mark);
        }
        return true;
    }
    public static void flush(){
        if(pending.isEmpty())return;
        try{
            pending.forEach((p,b)->{
                if(!p.isRemoved()&&p.getWorld()==b.world&&ServerPlayNetworking.canSend(p,ID))
                    ServerPlayNetworking.send(p,new EffectBatch(b.world.getRegistryKey().getValue(),b.marks));
            });
        }finally{pending.clear();}
    }
    public static void reset(){pending.clear();}
}
