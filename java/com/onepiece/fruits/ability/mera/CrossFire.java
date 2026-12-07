package com.onepiece.fruits.ability.mera;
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

public class CrossFire extends FruitAbility {
    public CrossFire() {
        super(FruitType.MERA_MERA, "cross_fire", "Cross Fire (Juujika)", 400, 80, AbilityType.COMBO);
    }
    
    @Override
    public boolean canActivate(PlayerEntity player) {
        if (!super.canActivate(player)) return false;
        FruitPlayerData data = FruitPlayerData.get(player);
        return data != null && data.getComboCount() >= 4;
    }
    
    @Override
    public void onActivate(PlayerEntity player, World world, AbilityContext context) {
        Vec3d direction = player.getRotationVec(1.0f).normalize();
        Vec3d right = new Vec3d(-direction.z, 0, direction.x).normalize();
        Vec3d startPos = player.getEyePos().add(direction.multiply(1.0));
        
        if (world instanceof ServerWorld serverWorld) {
            for (int arm = 0; arm < 2; arm++) {
                double angle = arm == 0 ? Math.PI / 4 : -Math.PI / 4;
                Vec3d armDir = direction.multiply(Math.cos(angle)).add(right.multiply(Math.sin(angle)));
                for (int i = 0; i < 15; i++) {
                    double progress = i / 15.0;
                    Vec3d particlePos = startPos.add(armDir.multiply(progress * 4));
                    serverWorld.spawnParticles(ParticleTypes.FLAME, particlePos.x, particlePos.y, particlePos.z, 2, 0.1, 0.1, 0.1, 0.05);
                    serverWorld.spawnParticles(ModParticles.EMBER, particlePos.x, particlePos.y, particlePos.z, 1, 0.15, 0.15, 0.15, 0.1);
                }
                CrossFireProjectile projectile = new CrossFireProjectile(world, player);
                projectile.setPosition(startPos);
                projectile.setVelocity(armDir.x * 3.5, armDir.y * 3.5, armDir.z * 3.5);
                world.spawnEntity(projectile);
            }
        }
        
        FruitPlayerData data = FruitPlayerData.get(player);
        if (data != null) {
            data.triggerAnimation("cross_fire", 25);
            data.resetComboCount();
        }
        
        world.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_BLAZE_SHOOT, SoundCategory.PLAYERS, 2.0f, 0.5f);
    }
    
    @Override
    public void onTick(PlayerEntity player, World world, int ticksActive) {}
    
    @Override
    public void onDeactivate(PlayerEntity player, World world) {}
}
