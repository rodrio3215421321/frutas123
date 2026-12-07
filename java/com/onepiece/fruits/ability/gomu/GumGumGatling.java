package com.onepiece.fruits.ability.gomu;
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

public class GumGumGatling extends FruitAbility {
    private static final int MAX_TICKS = 60;
    private static final int PUNCH_INTERVAL = 3;
    
    public GumGumGatling() {
        super(FruitType.GOMU_GOMU, "gum_gum_gatling", "Gum-Gum Gatling", 300, 50, AbilityType.CHANNEL);
    }
    
    @Override
    public void onActivate(PlayerEntity player, World world, AbilityContext context) {
        FruitPlayerData data = FruitPlayerData.get(player);
        if (data != null) {
            data.triggerAnimation("gum_gum_gatling_start", 10);
            data.setChanneling(true);
        }
        world.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_PLAYER_ATTACK_SWEEP, SoundCategory.PLAYERS, 1.0f, 1.2f);
    }
    
    @Override
    public void onTick(PlayerEntity player, World world, int ticksActive) {
        if (ticksActive > MAX_TICKS) {
            deactivate(player, world);
            return;
        }
        
        FruitPlayerData data = FruitPlayerData.get(player);
        if (data == null || !data.isChanneling()) {
            deactivate(player, world);
            return;
        }
        
        // Consumir stamina
        if (ticksActive % 10 == 0) {
            data.consumeStamina(2);
            if (data.getStamina() <= 0) {
                deactivate(player, world);
                return;
            }
        }
        
        // Focar puñetazos
        if (ticksActive % PUNCH_INTERVAL == 0) {
            Vec3d direction = player.getRotationVec(1.0f).normalize();
            Vec3d startPos = player.getEyePos().add(direction.multiply(0.5));
            
            if (world instanceof ServerWorld serverWorld) {
                for (int i = 0; i < 8; i++) {
                    Vec3d particlePos = startPos.add(direction.multiply(i / 8.0 * 3));
                    serverWorld.spawnParticles(ModParticles.RUBBER_STRETCH,
                        particlePos.x, particlePos.y, particlePos.z, 2, 0.08, 0.08, 0.08, 0.02);
                }
            }
            
            GumGumGatlingProjectile projectile = new GumGumGatlingProjectile(world, player);
            projectile.setPosition(startPos);
            double spread = 0.15;
            projectile.setVelocity(
                direction.x * 4.0 + (Math.random() - 0.5) * spread,
                direction.y * 4.0 + (Math.random() - 0.5) * spread,
                direction.z * 4.0 + (Math.random() - 0.5) * spread
            );
            world.spawnEntity(projectile);
            
            if (ticksActive % 6 == 0) {
                world.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_PLAYER_ATTACK_KNOCKBACK, SoundCategory.PLAYERS, 0.5f, 1.5f);
            }
        }
        
        // Partículas continuas
        if (world instanceof ServerWorld serverWorld && ticksActive % 2 == 0) {
            Vec3d direction = player.getRotationVec(1.0f).normalize();
            Vec3d pos = player.getEyePos().add(direction.multiply(1.5));
            serverWorld.spawnParticles(ModParticles.RUBBER_STRETCH,
                pos.x, pos.y, pos.z, 3, 0.2, 0.2, 0.2, 0.05);
        }
    }
    
    @Override
    public void onDeactivate(PlayerEntity player, World world) {
        FruitPlayerData data = FruitPlayerData.get(player);
        if (data != null) {
            data.setChanneling(false);
            data.triggerAnimation("gum_gum_gatling_end", 15);
        }
        world.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_PLAYER_ATTACK_SWEEP, SoundCategory.PLAYERS, 0.8f, 0.7f);
    }
}
