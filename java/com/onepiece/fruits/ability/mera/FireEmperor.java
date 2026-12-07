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

public class FireEmperor extends FruitAbility {
    private static final int MAX_TICKS = 100;
    
    public FireEmperor() {
        super(FruitType.MERA_MERA, "fire_emperor", "Fire Emperor (Entei)", 500, 100, AbilityType.CHANNEL);
    }
    
    @Override
    public boolean canActivate(PlayerEntity player) {
        if (!super.canActivate(player)) return false;
        FruitPlayerData data = FruitPlayerData.get(player);
        return data != null && data.getMasteryLevel() >= 30;
    }
    
    @Override
    public void onActivate(PlayerEntity player, World world, AbilityContext context) {
        FruitPlayerData data = FruitPlayerData.get(player);
        if (data != null) {
            data.setChanneling(true);
            data.triggerAnimation("fire_emperor_charge", 40);
        }
        
        if (world instanceof ServerWorld serverWorld) {
            Vec3d center = player.getPos().add(0, player.getEyeHeight(player.getPose()) * 0.5, 0);
            for (int ring = 0; ring < 4; ring++) {
                double ringRadius = 1.0 + ring * 0.5;
                for (int i = 0; i < 20; i++) {
                    double theta = i / 20.0 * Math.PI * 2;
                    double x = center.x + ringRadius * Math.cos(theta);
                    double z = center.z + ringRadius * Math.sin(theta);
                    double y = center.y + (Math.random() - 0.5) * 1.0;
                    serverWorld.spawnParticles(ParticleTypes.FLAME, x, y, z, 1, 0, 0.1, 0, 0.02);
                    serverWorld.spawnParticles(ModParticles.EMBER, x, y, z, 1, 0, 0.2, 0, 0.05);
                }
            }
        }
        
        world.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_BLAZE_AMBIENT, SoundCategory.PLAYERS, 2.0f, 0.4f);
    }
    
    @Override
    public void onTick(PlayerEntity player, World world, int ticksActive) {
        if (ticksActive > MAX_TICKS) {
            releaseFireEmperor(player, world);
            deactivate(player, world);
            return;
        }
        
        FruitPlayerData data = FruitPlayerData.get(player);
        if (data == null || !data.isChanneling()) {
            deactivate(player, world);
            return;
        }
        
        if (ticksActive % 10 == 0) {
            data.consumeStamina(10);
            if (data.getStamina() <= 0) {
                deactivate(player, world);
                return;
            }
        }
        
        if (world instanceof ServerWorld serverWorld && ticksActive % 3 == 0) {
            Vec3d center = player.getPos().add(0, player.getEyeHeight(player.getPose()) * 0.5, 0);
            double intensity = ticksActive / (double) MAX_TICKS;
            for (int i = 0; i < (int)(5 * intensity) + 2; i++) {
                double theta = Math.random() * Math.PI * 2;
                double r = 0.5 + intensity * 2.0;
                double x = center.x + r * Math.cos(theta);
                double z = center.z + r * Math.sin(theta);
                double y = center.y + Math.random() * player.getHeight();
                serverWorld.spawnParticles(ParticleTypes.FLAME, x, y, z, 1, 0, 0.15, 0, 0.03);
                serverWorld.spawnParticles(ModParticles.EMBER, x, y, z, 1, 0, 0.25, 0, 0.08);
            }
        }
        
        if (ticksActive % 20 == 0) {
            world.playSound(null, player.getBlockPos(), SoundEvents.BLOCK_BEACON_POWER_SELECT, SoundCategory.PLAYERS, 1.0f, 0.5f + ticksActive * 0.005f);
        }
    }
    
    private void releaseFireEmperor(PlayerEntity player, World world) {
        Vec3d direction = player.getRotationVec(1.0f).normalize();
        Vec3d startPos = player.getEyePos().add(direction.multiply(2.0));
        
        if (world instanceof ServerWorld serverWorld) {
            FireEmperorProjectile projectile = new FireEmperorProjectile(world, player);
            projectile.setPosition(startPos);
            projectile.setVelocity(direction.x * 2.5, direction.y * 2.5, direction.z * 2.5);
            world.spawnEntity(projectile);
        }
        
        FruitPlayerData data = FruitPlayerData.get(player);
        if (data != null) {
            data.triggerAnimation("fire_emperor_release", 30);
        }
        
        world.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_DRAGON_FIREBALL_EXPLODE, SoundCategory.PLAYERS, 3.0f, 0.3f);
        world.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_ENDER_DRAGON_GROWL, SoundCategory.PLAYERS, 2.0f, 0.5f);
    }
    
    @Override
    public void onDeactivate(PlayerEntity player, World world) {
        FruitPlayerData data = FruitPlayerData.get(player);
        if (data != null) {
            data.setChanneling(false);
        }
    }
}
