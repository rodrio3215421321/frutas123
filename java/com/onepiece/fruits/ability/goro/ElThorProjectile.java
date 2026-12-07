package com.onepiece.fruits.ability.goro;

import com.onepiece.fruits.entity.FruitProjectileEntity;
import com.onepiece.fruits.particle.ModParticles;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

/** Stationary strike at the target position; detonates after a short fuse. */
public class ElThorProjectile extends FruitProjectileEntity {
    public ElThorProjectile(World world, PlayerEntity owner, Vec3d target) {
        super(world, owner);
        cfg(30f, 6.0, 40, ModParticles.ELECTRIC_SPARK, ParticleTypes.ELECTRIC_SPARK);
        knock(1.2);
        this.fuse = 10;
        this.setPosition(target);
        this.setVelocity(Vec3d.ZERO);
    }
    @Override protected void impact(ServerWorld sw, Vec3d pos) {
        for (int h = 0; h < 15; h++) sw.spawnParticles(ParticleTypes.ELECTRIC_SPARK, pos.x, pos.y + h, pos.z, 6, 0.3, 0.2, 0.3, 0.1);
        sw.playSound(null, net.minecraft.util.math.BlockPos.ofFloored(pos), SoundEvents.ENTITY_LIGHTNING_BOLT_THUNDER, SoundCategory.PLAYERS, 3f, 1f);
        super.impact(sw, pos);
    }
    @Override protected void onHitEntity(ServerWorld sw, LivingEntity t) {
        t.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 40, 3));
    }
}
