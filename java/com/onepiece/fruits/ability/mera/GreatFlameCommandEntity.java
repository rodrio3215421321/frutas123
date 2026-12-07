package com.onepiece.fruits.ability.mera;

import com.onepiece.fruits.entity.FruitProjectileEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

/** Giant fireball that falls from above in the direction the player is looking. */
public class GreatFlameCommandEntity extends FruitProjectileEntity {
    public GreatFlameCommandEntity(World world, PlayerEntity owner, Vec3d start) {
        super(world, owner);
        cfg(25f, 8.0, 80, ParticleTypes.FLAME, ParticleTypes.EXPLOSION_EMITTER);
        knock(1.5);
        Vec3d look = owner.getRotationVec(1.0f);
        this.setPosition(start);
        this.setVelocity(look.x * 1.2, -0.9, look.z * 1.2);
    }
    @Override protected void onHitEntity(ServerWorld sw, LivingEntity t) { t.setOnFireFor(10); }
}
