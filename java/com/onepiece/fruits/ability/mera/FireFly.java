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

public class FireFly extends FruitAbility {
    private static final int MAX_DURATION = 400;
    
    public FireFly() {
        super(FruitType.MERA_MERA, "fire_fly", "Fire Fly (Hiken: Flight)", 300, 40, AbilityType.TOGGLE);
    }
    
    @Override
    public void onActivate(PlayerEntity player, World world, AbilityContext context) {
        FruitPlayerData data = FruitPlayerData.get(player);
        if (data != null) {
            data.setFlightMode(true);
            data.triggerAnimation("fire_fly_activate", 20);
        }
        
        if (world instanceof ServerWorld serverWorld) {
            Vec3d center = player.getPos().add(0, player.getEyeHeight(player.getPose()) * 0.5, 0);
            for (int wing = 0; wing < 2; wing++) {
                double wingAngle = wing == 0 ? -Math.PI / 4 : Math.PI / 4;
                for (int i = 0; i < 15; i++) {
                    double progress = i / 15.0;
                    double r = 1.5 * progress;
                    double theta = wingAngle + (Math.random() - 0.5) * 0.5;
                    double x = center.x + r * Math.cos(theta);
                    double z = center.z + r * Math.sin(theta);
                    double y = center.y + progress * 1.0;
                    serverWorld.spawnParticles(ParticleTypes.FLAME, x, y, z, 1, 0.1, 0.1, 0.1, 0.02);
                    serverWorld.spawnParticles(ModParticles.EMBER, x, y, z, 1, 0.1, 0.2, 0.1, 0.05);
                }
            }
        }
        
        world.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_BLAZE_AMBIENT, SoundCategory.PLAYERS, 1.0f, 0.6f);
    }
    
    @Override
    public void onTick(PlayerEntity player, World world, int ticksActive) {
        FruitPlayerData data = FruitPlayerData.get(player);
        if (data == null || !data.isFlightMode()) {
            deactivate(player, world);
            return;
        }
        
        if (ticksActive >= MAX_DURATION) {
            deactivate(player, world);
            return;
        }
        
        if (ticksActive % 10 == 0) {
            data.consumeStamina(3);
            if (data.getStamina() <= 0) {
                deactivate(player, world);
                return;
            }
        }
        
        if (!player.isOnGround()) {
            player.setVelocity(player.getVelocity().x, Math.max(player.getVelocity().y, -0.05), player.getVelocity().z);
            player.velocityModified = true;
        }
        
        if (player.isSprinting()) {
            Vec3d dir = player.getRotationVec(1.0f).normalize();
            player.addVelocity(dir.x * 0.15, 0, dir.z * 0.15);
        }
        
        if (world instanceof ServerWorld serverWorld && ticksActive % 2 == 0) {
            Vec3d pos = player.getPos().add(0, 0.5, 0);
            serverWorld.spawnParticles(ParticleTypes.FLAME, pos.x, pos.y, pos.z, 2, 0.3, 0.2, 0.3, 0.05);
            serverWorld.spawnParticles(ModParticles.EMBER, pos.x, pos.y, pos.z, 2, 0.4, 0.3, 0.4, 0.1);
        }
    }
    
    @Override
    public void onDeactivate(PlayerEntity player, World world) {
        FruitPlayerData data = FruitPlayerData.get(player);
        if (data != null) {
            data.setFlightMode(false);
            data.triggerAnimation("fire_fly_deactivate", 15);
        }
        
        if (world instanceof ServerWorld serverWorld) {
            Vec3d center = player.getPos().add(0, player.getEyeHeight(player.getPose()) * 0.5, 0);
            for (int i = 0; i < 20; i++) {
                double theta = Math.random() * Math.PI * 2;
                double r = 1.0 + Math.random() * 0.5;
                double x = center.x + r * Math.cos(theta);
                double z = center.z + r * Math.sin(theta);
                double y = center.y + Math.random() * player.getHeight();
                serverWorld.spawnParticles(ParticleTypes.LARGE_SMOKE, x, y, z, 1, 0.2, 0.2, 0.2, 0.05);
            }
        }
        
        world.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_BLAZE_HURT, SoundCategory.PLAYERS, 1.0f, 0.7f);
    }
}
