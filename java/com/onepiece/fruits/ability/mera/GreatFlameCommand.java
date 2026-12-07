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

public class GreatFlameCommand extends FruitAbility {
    private static final int MAX_DURATION = 200;
    
    public GreatFlameCommand() {
        super(FruitType.MERA_MERA, "great_flame_command", "Great Flame Command (Daienkai: Entei)", 600, 120, AbilityType.ULTIMATE);
    }
    
    @Override
    public boolean canActivate(PlayerEntity player) {
        if (!super.canActivate(player)) return false;
        FruitPlayerData data = FruitPlayerData.get(player);
        return data != null && data.getMasteryLevel() >= 40;
    }
    
    @Override
    public void onActivate(PlayerEntity player, World world, AbilityContext context) {
        FruitPlayerData data = FruitPlayerData.get(player);
        if (data != null) {
            data.triggerAnimation("great_flame_command", 50);
        }
        
        Vec3d direction = player.getRotationVec(1.0f).normalize();
        Vec3d startPos = player.getEyePos().add(direction.multiply(3.0)).add(0, 5, 0);
        
        if (world instanceof ServerWorld serverWorld) {
            GreatFlameCommandEntity entity = new GreatFlameCommandEntity(world, player, startPos);
            world.spawnEntity(entity);
        }
        
        world.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_ENDER_DRAGON_GROWL, SoundCategory.PLAYERS, 3.0f, 0.2f);
        world.playSound(null, player.getBlockPos(), SoundEvents.BLOCK_BEACON_ACTIVATE, SoundCategory.PLAYERS, 2.0f, 0.3f);
    }
    
    @Override
    public void onTick(PlayerEntity player, World world, int ticksActive) {}
    
    @Override
    public void onDeactivate(PlayerEntity player, World world) {}
}
