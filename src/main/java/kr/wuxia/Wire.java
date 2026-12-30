package kr.wuxia;

import net.fabricmc.fabric.api.networking.v1.*;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.server.network.ServerPlayerEntity;

public final class Wire {
    private Wire(){}
    public record Bonds(net.minecraft.util.Identifier dimension,net.minecraft.util.math.Vec3d origin,
                        boolean formation,java.util.List<Integer> targets) implements CustomPayload {
        public static final Id<Bonds> ID=new Id<>(Wuxia.id("bonds"));
        public Bonds {
            if(!Double.isFinite(origin.lengthSquared())||targets.isEmpty()||targets.size()>12)
                throw new IllegalArgumentException("binding targets");
            targets=java.util.List.copyOf(targets);
        }
        public static final PacketCodec<RegistryByteBuf,Bonds> CODEC=PacketCodec.of((v,b)->{
            b.writeIdentifier(v.dimension);
            b.writeDouble(v.origin.x);b.writeDouble(v.origin.y);b.writeDouble(v.origin.z);
            b.writeBoolean(v.formation);b.writeByte(v.targets.size());
            for(int id:v.targets)b.writeVarInt(id);
        },b->{
            var dim=b.readIdentifier();
            var origin=new net.minecraft.util.math.Vec3d(b.readDouble(),b.readDouble(),b.readDouble());
            boolean formation=b.readBoolean();
            int n=b.readUnsignedByte();
            if(n<1||n>12)throw new IllegalArgumentException("binding count");
            var ids=new java.util.ArrayList<Integer>(n);
            for(int i=0;i<n;i++)ids.add(b.readVarInt());
            return new Bonds(dim,origin,formation,ids);
        });
        public Id<Bonds> getId(){return ID;}
    }
    public record Motion(int actor,int kind,int prop) implements CustomPayload {
        public static final int SWORD=1,SABER=2,FIST=3,DART=4,STAFF=5,DASH=6,LEAP=7,READ=8,DRINK=9,PARRY=10,PALM=12,
            SPEAR=13,GLAIVE=14,STAR=15,SNOW=16,EMBER=17,ROAR=18,RAIN=19,SPRING=20,IRON=21,SIGIL=31,PRESS=32,HEAVY=33,BACKSWING=34,DOWNCUT=35,UPCUT=36,SILK=37,TWIN=38,BELL=39,LAUNCHER=40;
        public static final Id<Motion> ID=new Id<>(Wuxia.id("motion"));
        public static final PacketCodec<RegistryByteBuf,Motion> CODEC=PacketCodec.of((v,b)->{
            b.writeVarInt(v.actor);b.writeByte(v.kind);
            if(v.kind==READ||v.kind==DRINK)b.writeVarInt(v.prop);
        },b->{
            int actor=b.readVarInt(),kind=b.readUnsignedByte();
            return new Motion(actor,kind,kind==READ||kind==DRINK?b.readVarInt():0);
        });
        public Id<Motion> getId(){return ID;}
    }
    static void cue(ServerPlayerEntity p,int action){
        cue(p,action,0);
    }
    static void cue(ServerPlayerEntity p,int action,int prop){
        Motion cue=new Motion(p.getId(),action,prop);
        send(p,cue);
        for(var viewer:PlayerLookup.tracking(p))if(viewer!=p && viewer.squaredDistanceTo(p)<=32*32) send(viewer,cue);
    }
    public record Number(int actor,float amount,int style) implements CustomPayload {
        public static final Id<Number> ID=new Id<>(Wuxia.id("number"));
        static final PacketCodec<RegistryByteBuf,Number> CODEC=PacketCodec.of((n,b)->{
            b.writeVarInt(n.actor);b.writeFloat(n.amount);b.writeByte(n.style);
        },b->new Number(b.readVarInt(),b.readFloat(),b.readUnsignedByte()));
        public Id<Number> getId(){return ID;}
    }
    public record Input(int action) implements CustomPayload {
        public static final Id<Input> ID=new Id<>(Wuxia.id("input"));
        public static final PacketCodec<RegistryByteBuf,Input> CODEC=PacketCodec.of((v,b)->b.writeByte(v.action),b->new Input(b.readUnsignedByte()));
        public Id<Input> getId(){return ID;}
    }
    public record Hud(int qi,int max,int xp,int school,int sect,int attack,int move,int cost,int flags,long books,int slots,int spirit,int spiritMax,int blessings,int choices,int traits) implements CustomPayload {
        public Hud(int qi,int max,int xp,int school,int sect,int attack,int move,int cost,int flags){
            this(qi,max,xp,school,sect,attack,move,cost,flags,0,0,40,40,0,0,0);
        }
        public int skills(){return (flags>>1)&63;}
        public static final Id<Hud> ID=new Id<>(Wuxia.id("hud"));
        public static final PacketCodec<RegistryByteBuf,Hud> CODEC=PacketCodec.of((v,b)->{
            b.writeVarInt(v.qi);b.writeVarInt(v.max);b.writeVarInt(v.xp);b.writeByte(v.school);b.writeByte(v.sect);
            b.writeVarInt(v.attack);b.writeVarInt(v.move);b.writeByte(v.cost);b.writeByte(v.flags);b.writeVarLong(v.books);b.writeVarInt(v.slots);
            b.writeByte(v.spirit);b.writeByte(v.spiritMax);b.writeByte(v.blessings);b.writeByte(v.choices);b.writeByte(v.traits);
        },b->new Hud(b.readVarInt(),b.readVarInt(),b.readVarInt(),b.readUnsignedByte(),b.readUnsignedByte(),
                      b.readVarInt(),b.readVarInt(),b.readUnsignedByte(),b.readUnsignedByte(),b.readVarLong(),b.readVarInt(),
                      b.readUnsignedByte(),b.readUnsignedByte(),b.readUnsignedByte(),b.readUnsignedByte(),b.readUnsignedByte()));
        public Id<Hud> getId(){return ID;}
    }
    public record Ledger(int active,int count,int lock,String weapon,int mastery) implements CustomPayload {
        public static final Id<Ledger> ID=new Id<>(Wuxia.id("ledger"));
        static final PacketCodec<RegistryByteBuf,Ledger> CODEC=PacketCodec.of((v,b)->{
            b.writeByte(v.active);b.writeVarInt(v.count);b.writeVarInt(v.lock);
            b.writeString(v.weapon,64);b.writeVarInt(v.mastery);
        },b->new Ledger(b.readUnsignedByte(),b.readVarInt(),b.readVarInt(),b.readString(64),b.readVarInt()));
        public Id<Ledger> getId(){return ID;}
    }
    public record Ranks(byte[] values) implements CustomPayload {
        public static final Id<Ranks> ID=new Id<>(Wuxia.id("ranks"));
        static final PacketCodec<RegistryByteBuf,Ranks> CODEC=PacketCodec.of((v,b)->{
            int end=v.values.length;
            while(end>0&&v.values[end-1]==0)end--;
            b.writeVarInt(end);b.writeBytes(v.values,0,end);
        },b->{
            int end=b.readVarInt();
            if(end<0||end>Manual.COUNT)throw new IllegalArgumentException("rank slots");
            byte[] values=new byte[Manual.COUNT];
            b.readBytes(values,0,end);
            return new Ranks(values);
        });
        public Id<Ranks> getId(){return ID;}
    }
    public record Bounds(net.minecraft.util.math.Box box,float yaw,float arc,int style) implements CustomPayload {
        public static final Id<Bounds> ID=new Id<>(Wuxia.id("bounds"));
        static final PacketCodec<RegistryByteBuf,Bounds> CODEC=PacketCodec.of((v,b)->{
            var q=v.box;
            b.writeDouble(q.minX);b.writeDouble(q.minY);b.writeDouble(q.minZ);
            b.writeDouble(q.maxX);b.writeDouble(q.maxY);b.writeDouble(q.maxZ);
            b.writeFloat(v.yaw);b.writeFloat(v.arc);b.writeInt(v.style);
        },b->new Bounds(new net.minecraft.util.math.Box(b.readDouble(),b.readDouble(),b.readDouble(),
            b.readDouble(),b.readDouble(),b.readDouble()),b.readFloat(),b.readFloat(),b.readInt()));
        public Id<Bounds> getId(){return ID;}
    }
    public record Stall(int region,boolean forge) implements CustomPayload {
        public static final Id<Stall> ID=new Id<>(Wuxia.id("stall"));
        static final PacketCodec<RegistryByteBuf,Stall> CODEC=PacketCodec.of((v,b)->{
            b.writeByte(v.region);b.writeBoolean(v.forge);
        },b->new Stall(b.readUnsignedByte(),b.readBoolean()));
        public Id<Stall> getId(){return ID;}
    }
    public record Marker(String key,long pos,boolean remove) implements CustomPayload {
        public static final Id<Marker> ID=new Id<>(Wuxia.id("marker"));
        public static final PacketCodec<RegistryByteBuf,Marker> CODEC=PacketCodec.of((v,b)->{
            b.writeString(v.key,48);b.writeLong(v.pos);b.writeBoolean(v.remove);
        },b->new Marker(b.readString(48),b.readLong(),b.readBoolean()));
        public Id<Marker> getId(){return ID;}
    }
    public record Trial(int id,int actor) implements CustomPayload {
        public static final Id<Trial> ID=new Id<>(Wuxia.id("trial"));
        public static final PacketCodec<RegistryByteBuf,Trial> CODEC=PacketCodec.of((v,b)->{
            b.writeInt(v.id);b.writeVarInt(v.actor);
        },b->new Trial(b.readInt(),b.readVarInt()));
        public Id<Trial> getId(){return ID;}
    }
    private static <T extends CustomPayload> PacketCodec<RegistryByteBuf,T> metered(PacketCodec<RegistryByteBuf,T> codec){
        return PacketCodec.of((v,b)->{
            int i=b.writerIndex();
            codec.encode(b,v);
            Benchmark.traffic(b.writerIndex()-i);
        },codec::decode);
    }
    static void register(){
        PayloadTypeRegistry.playS2C().register(Trial.ID,metered(Trial.CODEC));
        PayloadTypeRegistry.playC2S().register(Input.ID,Input.CODEC);
        PayloadTypeRegistry.playS2C().register(Bonds.ID,metered(Bonds.CODEC));
        PayloadTypeRegistry.playS2C().register(kr.wuxia.effect.EffectBatch.ID,metered(kr.wuxia.effect.EffectBatch.CODEC));
        PayloadTypeRegistry.playS2C().register(Number.ID,metered(Number.CODEC));
        PayloadTypeRegistry.playS2C().register(Hud.ID,metered(Hud.CODEC));
        PayloadTypeRegistry.playS2C().register(Marker.ID,metered(Marker.CODEC));
        PayloadTypeRegistry.playS2C().register(Stall.ID,metered(Stall.CODEC));
        PayloadTypeRegistry.playS2C().register(Motion.ID,metered(Motion.CODEC));
        PayloadTypeRegistry.playS2C().register(Ledger.ID,metered(Ledger.CODEC));
        PayloadTypeRegistry.playS2C().register(Ranks.ID,metered(Ranks.CODEC));
        PayloadTypeRegistry.playS2C().register(Bounds.ID,metered(Bounds.CODEC));
        ServerPlayNetworking.registerGlobalReceiver(Input.ID,(v,ctx)->{Benchmark.traffic(1);Wuxia.input(ctx.player(),v.action);});
    }
    static void send(ServerPlayerEntity p, CustomPayload payload){
        if(ServerPlayNetworking.canSend(p,payload.getId()))ServerPlayNetworking.send(p,payload);
    }
}
