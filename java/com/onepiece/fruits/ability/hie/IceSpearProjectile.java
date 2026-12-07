package com.onepiece.fruits.ability.hie;

import com.onepiece.fruits.entity.FruitProjectileEntity;
import com.onepiece.fruits.particle.ModParticles;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;

public class IceSpearProjectile extends FruitProjectileEntity {
    public IceSpearProjectile(World world, PlayerEntity owner) {
        super(world, owner);
        cfg(8f, 1.5, 20, ParticleTypes.SNOWFLAKE, ModParticles.ICE_SHARD);
    }
    @Override protected void onHitEntity(ServerWorld sw, LivingEntity t) {
        t.setFrozenTicks(200);
        t.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 60, 2));
    }
}
