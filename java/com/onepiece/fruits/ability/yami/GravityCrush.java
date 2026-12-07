package com.onepiece.fruits.ability.yami;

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

public class GravityCrush extends FruitAbility {
    public GravityCrush() { super(FruitType.YAMI_YAMI, "gravity_crush", "Gravity Crush", 250, 50, AbilityType.ACTIVE); }

    @Override
    public void onActivate(PlayerEntity p, World w, AbilityContext ctx) {
        Vec3d look = AbilityHelper.look(p);
        Vec3d c = AbilityHelper.targetPoint(p, 15);
        for (LivingEntity e : AbilityHelper.nearby(p, w, c, 6.0)) {
            AbilityHelper.hurt(p, w, e, 8f);
            AbilityHelper.effect(e, StatusEffects.SLOWNESS, 80, 3);
            e.addVelocity(0, -1.0, 0); e.velocityModified = true;
        }
        AbilityHelper.burst(w, ModParticles.DARKNESS, c, 80, 3.0, 0.1);
        AbilityHelper.sound(w, p, SoundEvents.ENTITY_WARDEN_SONIC_BOOM, 1f, 0.6f);
    }

    @Override public void onTick(PlayerEntity p, World w, int t) {}
    @Override public void onDeactivate(PlayerEntity p, World w) {}
}
