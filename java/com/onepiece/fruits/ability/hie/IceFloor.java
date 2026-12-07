package com.onepiece.fruits.ability.hie;

import com.onepiece.fruits.ability.*;
import com.onepiece.fruits.entity.FruitProjectileEntity;
import com.onepiece.fruits.particle.ModParticles;
import com.onepiece.fruits.util.FruitPlayerData;
import net.minecraft.block.Blocks;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import java.util.Comparator;
import java.util.List;

public class IceFloor extends ToggleAbility {
    public IceFloor() { super(FruitType.HIE_HIE, "ice_floor", "Ice Floor", 200, 20, 600, 2, 0); }
    @Override protected void setState(FruitPlayerData d, boolean on) { d.setIceFloorActive(on); }
    @Override protected ParticleEffect aura() { return ParticleTypes.SNOWFLAKE; }
    @Override protected void applyEffects(PlayerEntity p) { buff(p, StatusEffects.SPEED, 0); }
    @Override
    protected void perTick(PlayerEntity p, World w, int t) {
        if (t % 5 != 0) return;
        BlockPos base = p.getBlockPos().down();
        for (int dx = -3; dx <= 3; dx++) for (int dz = -3; dz <= 3; dz++) {
            BlockPos bp = base.add(dx, 0, dz);
            if (w.getBlockState(bp).isOf(Blocks.WATER) && w.getBlockState(bp.up()).isAir())
                w.setBlockState(bp, Blocks.FROSTED_ICE.getDefaultState());
        }
    }
}
