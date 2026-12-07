package com.onepiece.fruits.ability.hie;
import com.onepiece.fruits.ability.*;
import com.onepiece.fruits.particle.ModParticles;
import com.onepiece.fruits.util.FruitPlayerData;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class IceSpear extends FruitAbility {
    public IceSpear() { super(FruitType.HIE_HIE, "ice_spear", "Ice Spear (Koori no Yari)", 120, 30, AbilityType.ACTIVE); }
    @Override public boolean canActivate(PlayerEntity p){if(!super.canActivate(p))return false;FruitPlayerData d=FruitPlayerData.get(p);return d!=null&&d.isIceSwordActive();}
    @Override public void onActivate(PlayerEntity p, World w, AbilityContext ctx) { Vec3d dir=p.getRotationVec(1.0f).normalize(); Vec3d pos=p.getPos().add(0,p.getEyeHeight(p.getPose())*0.8,0).add(dir.multiply(1.0));
        if(w instanceof ServerWorld sw){for(int i=0;i<20;i++){Vec3d pp=pos.add(dir.multiply(i/20.0*5));sw.spawnParticles(ParticleTypes.SNOWFLAKE,pp.x,pp.y,pp.z,2,0.08,0.08,0.08,0.02);sw.spawnParticles(ModParticles.ICE_SHARD,pp.x,pp.y,pp.z,1,0.1,0.1,0.1,0.02);}}
        IceSpearProjectile pr=new IceSpearProjectile(w,p);pr.setPosition(pos);pr.setVelocity(dir.x*4,dir.y*4,dir.z*4);w.spawnEntity(pr);
        FruitPlayerData d=FruitPlayerData.get(p); if(d!=null)d.triggerAnimation("ice_spear",20);
        w.playSound(null,p.getBlockPos(),SoundEvents.BLOCK_GLASS_BREAK,SoundCategory.PLAYERS,1.5f,0.6f);w.playSound(null,p.getBlockPos(),SoundEvents.ENTITY_ARROW_SHOOT,SoundCategory.PLAYERS,1.0f,1.2f);
    } @Override public void onTick(PlayerEntity p, World w, int t) {} @Override public void onDeactivate(PlayerEntity p, World w) {}
}
