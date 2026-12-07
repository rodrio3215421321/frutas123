package com.onepiece.fruits.ability.mera;

import com.onepiece.fruits.entity.FruitProjectileEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;

public class CrossFireProjectile extends FruitProjectileEntity {
    public CrossFireProjectile(World world, PlayerEntity owner) {
        super(world, owner);
        cfg(10f, 3.0, 25, ParticleTypes.FLAME, ParticleTypes.LAVA);
    }
    @Override protected void onHitEntity(ServerWorld sw, LivingEntity t) { t.setOnFireFor(6); }
}
