package com.onepiece.fruits.ability.gomu;

import com.onepiece.fruits.entity.FruitProjectileEntity;
import com.onepiece.fruits.particle.ModParticles;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.world.World;

public class GumGumGatlingProjectile extends FruitProjectileEntity {
    public GumGumGatlingProjectile(World world, PlayerEntity owner) {
        super(world, owner);
        cfg(2f, 0, 3, ModParticles.RUBBER_STRETCH, ParticleTypes.CRIT);
        knock(0.2);
    }
}
