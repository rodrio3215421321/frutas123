package com.onepiece.fruits.ability.goro;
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

public class ElThor extends FruitAbility {
    private static final int MAX_TICKS = 60;
    
    public ElThor() {
        super(FruitType.GORO_GORO, "el_thor", "El Thor (God's Judgment)", 200, 40, AbilityType.CHANNEL);
    }
    
    @Override
    public void onActivate(PlayerEntity player, World world, AbilityContext context) {
        FruitPlayerData data = FruitPlayerData.get(player);
        if (data != null) {
            data.setChanneling(true);
            data.triggerAnimation("el_thor_charge", 30);
        }
        world.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_LIGHTNING_BOLT_THUNDER, SoundCategory.PLAYERS, 0.5f, 0.5f);
    }
    
    @Override
    public void onTick(PlayerEntity player, World world, int ticksActive) {
        if (ticksActive > MAX_TICKS) {
            releaseElThor(player, world);
            deactivate(player, world);
            return;
        }
        
        FruitPlayerData data = FruitPlayerData.get(player);
        if (data == null || !data.isChanneling()) {
            deactivate(player, world);
            return;
        }
        
        if (ticksActive % 10 == 0) {
            data.consumeStamina(8);
            if (data.getStamina() <= 0) {
                deactivate(player, world);
                return;
            }
        }
        
        if (world instanceof ServerWorld serverWorld && ticksActive % 3 == 0) {
            Vec3d direction = player.getRotationVec(1.0f).normalize();
            Vec3d targetPos = player.getEyePos().add(direction.multiply(20));
            
            for (int h = 0; h < 10; h++) {
                double y = world.getTopY() - h * 3;
                double r = 0.5 + Math.random() * 1.0;
                for (int i = 0; i < 4; i++) {
                    double theta = Math.random() * Math.PI * 2;
                    double x = targetPos.x + r * Math.cos(theta);
                    double z = targetPos.z + r * Math.sin(theta);
                    serverWorld.spawnParticles(ModParticles.ELECTRIC_SPARK, x, y, z, 1, 0.2, 0, 0.2, 0.05);
                    serverWorld.spawnParticles(ParticleTypes.ELECTRIC_SPARK, x, y, z, 1, 0.1, 0, 0.1, 0.02);
                }
            }
        }
        
        if (ticksActive % 15 == 0) {
            world.playSound(null, player.getBlockPos(), SoundEvents.BLOCK_BEACON_POWER_SELECT, SoundCategory.PLAYERS, 1.0f, 0.6f + ticksActive * 0.01f);
        }
    }
    
    private void releaseElThor(PlayerEntity player, World world) {
        Vec3d direction = player.getRotationVec(1.0f).normalize();
        Vec3d targetPos = player.getEyePos().add(direction.multiply(20));
        
        if (world instanceof ServerWorld serverWorld) {
            ElThorProjectile projectile = new ElThorProjectile(world, player, targetPos);
            world.spawnEntity(projectile);
        }
        
        FruitPlayerData data = FruitPlayerData.get(player);
        if (data != null) {
            data.triggerAnimation("el_thor_release", 20);
        }
        
        world.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_LIGHTNING_BOLT_THUNDER, SoundCategory.PLAYERS, 3.0f, 0.3f);
        world.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_DRAGON_FIREBALL_EXPLODE, SoundCategory.PLAYERS, 2.0f, 0.4f);
    }
    
    @Override
    public void onDeactivate(PlayerEntity player, World world) {
        FruitPlayerData data = FruitPlayerData.get(player);
        if (data != null) {
            data.setChanneling(false);
        }
    }
}
