package kr.wuxia;

import net.minecraft.entity.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.world.World;

public final class StarProjectile extends PersistentProjectileEntity {
    public static final EntityType<StarProjectile> TYPE=EntityType.Builder.<StarProjectile>create(StarProjectile::new,SpawnGroup.MISC)
        .dimensions(.29f,.13f).disableSaving().disableSummon().maxTrackingRange(2).trackingTickInterval(1).build();
    private Bolt flight;
    private boolean simulation;
    static StarProjectile sample(net.minecraft.server.world.ServerWorld w,net.minecraft.util.math.Vec3d start,net.minecraft.util.math.Vec3d velocity){
        var star=new StarProjectile(TYPE,w);
        star.simulation=true;star.setPosition(start);star.setVelocity(velocity);
        return star;
    }
    static void register(){Registry.register(Registries.ENTITY_TYPE,Wuxia.id("flying_star"),TYPE);}
    private StarProjectile(EntityType<? extends StarProjectile> type,World world){
        super(type,world);pickupType=PickupPermission.DISALLOWED;setNoGravity(true);
    }
    static StarProjectile fire(ServerPlayerEntity owner,Bolt bolt){
        var star=new StarProjectile(TYPE,owner.getWorld());
        star.setOwner(owner);star.flight=bolt;star.setPosition(bolt.position());star.setVelocity(bolt.speed());
        return owner.getWorld().spawnEntity(star)?star:null;
    }
    @Override protected ItemStack getDefaultItemStack(){return Gear.item("shuriken").getDefaultStack();}
    @Override public void onPlayerCollision(PlayerEntity p){}
    @Override public void tick(){
        if(getWorld().isClient()){setPosition(getPos().add(getVelocity()));return;}
        if(simulation){
            if(age>=10)discard();else setPosition(getPos().add(getVelocity()));
            return;
        }
        if(flight==null||age>32||!(getOwner() instanceof ServerPlayerEntity p)||!p.isAlive()||
            p.getWorld()!=getWorld()||p.isRemoved()||p.isSpectator()||!flight.tick(p,Wuxia.get(p))){discard();return;}
        setPosition(flight.position());
    }
}
