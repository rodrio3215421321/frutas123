package com.onepiece.fruits.ability.mera;

import com.onepiece.fruits.entity.FruitProjectileEntity;
import com.onepiece.fruits.particle.ModParticles;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;

public class FireEmperorProjectile extends FruitProjectileEntity {
    public FireEmperorProjectile(World world, PlayerEntity owner) {
        super(world, owner);
        cfg(14f, 4.0, 30, ParticleTypes.FLAME, ParticleTypes.LAVA);
        knock(1.0);
    }
    @Override protected void onHitEntity(ServerWorld sw, LivingEntity t) { t.setOnFireFor(8); }
}
