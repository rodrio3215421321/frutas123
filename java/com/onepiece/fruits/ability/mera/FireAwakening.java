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

public class FireAwakening extends FruitAbility {
    private static final int MAX_DURATION = 600;
    
    public FireAwakening() {
        super(FruitType.MERA_MERA, "fire_awakening", "Flame Awakening", 3600, 200, AbilityType.TOGGLE);
    }
    
    @Override
    public boolean canActivate(PlayerEntity player) {
        if (!super.canActivate(player)) return false;
        FruitPlayerData data = FruitPlayerData.get(player);
        return data != null && data.getMasteryLevel() >= 60;
    }
    
    @Override
    public void onActivate(PlayerEntity player, World world, AbilityContext context) {
        FruitPlayerData data = FruitPlayerData.get(player);
        if (data != null) {
            data.setAwakened(true);
            data.triggerAnimation("fire_awakening_activate", 60);
        }
        
        if (world instanceof ServerWorld serverWorld) {
            Vec3d center = player.getPos().add(0, player.getEyeHeight(player.getPose()) * 0.5, 0);
            for (int ring = 0; ring < 5; ring++) {
                double ringRadius = 1.0 + ring * 0.4;
                for (int i = 0; i < 25; i++) {
                    double theta = i / 25.0 * Math.PI * 2;
                    double x = center.x + ringRadius * Math.cos(theta);
                    double z = center.z + ringRadius * Math.sin(theta);
                    double y = center.y + (Math.random() - 0.5) * player.getHeight();
                    serverWorld.spawnParticles(ModParticles.BLUE_FLAME, x, y, z, 1, 0, 0, 0, 0);
                    serverWorld.spawnParticles(ModParticles.EMBER, x, y, z, 1, 0.1, 0.2, 0.1, 0.05);
                }
            }
        }
        
        world.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_ENDER_DRAGON_GROWL, SoundCategory.PLAYERS, 2.0f, 0.3f);
        world.playSound(null, player.getBlockPos(), SoundEvents.BLOCK_BEACON_ACTIVATE, SoundCategory.PLAYERS, 1.5f, 0.4f);
    }
    
    @Override
    public void onTick(PlayerEntity player, World world, int ticksActive) {
        FruitPlayerData data = FruitPlayerData.get(player);
        if (data == null || !data.isAwakened()) {
            deactivate(player, world);
            return;
        }
        
        if (ticksActive >= MAX_DURATION) {
            deactivate(player, world);
            return;
        }
        
        if (ticksActive % 10 == 0) {
            data.consumeStamina(5);
            if (data.getStamina() <= 0) {
                deactivate(player, world);
                return;
            }
        }
        
        if (world instanceof ServerWorld serverWorld && ticksActive % 2 == 0) {
            Vec3d center = player.getPos().add(0, player.getEyeHeight(player.getPose()) * 0.5, 0);
            for (int i = 0; i < 4; i++) {
                double theta = Math.random() * Math.PI * 2;
                double r = 0.6 + Math.random() * 0.8;
                double y = center.y + Math.random() * player.getHeight();
                double x = center.x + r * Math.cos(theta);
                double z = center.z + r * Math.sin(theta);
                serverWorld.spawnParticles(ModParticles.BLUE_FLAME, x, y, z, 1, 0, 0.1, 0, 0.02);
                serverWorld.spawnParticles(ParticleTypes.SOUL_FIRE_FLAME, x, y, z, 1, 0.05, 0.1, 0.05, 0.02);
            }
        }
    }
    
    @Override
    public void onDeactivate(PlayerEntity player, World world) {
        FruitPlayerData data = FruitPlayerData.get(player);
        if (data != null) {
            data.setAwakened(false);
            data.triggerAnimation("fire_awakening_deactivate", 40);
        }
        
        if (world instanceof ServerWorld serverWorld) {
            Vec3d center = player.getPos().add(0, player.getEyeHeight(player.getPose()) * 0.5, 0);
            for (int i = 0; i < 30; i++) {
                double theta = Math.random() * Math.PI * 2;
                double r = 1.0 + Math.random() * 1.0;
                double x = center.x + r * Math.cos(theta);
                double z = center.z + r * Math.sin(theta);
                double y = center.y + Math.random() * player.getHeight();
                serverWorld.spawnParticles(ParticleTypes.LARGE_SMOKE, x, y, z, 1, 0.2, 0.2, 0.2, 0.05);
            }
        }
        
        world.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_BLAZE_HURT, SoundCategory.PLAYERS, 1.5f, 0.5f);
    }
}
