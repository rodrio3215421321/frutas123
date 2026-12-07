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

public class IceTime extends FruitAbility {
    public IceTime() { super(FruitType.HIE_HIE, "ice_time", "Ice Time", 400, 60, AbilityType.ACTIVE); }

    @Override
    public void onActivate(PlayerEntity p, World w, AbilityContext ctx) {
        Vec3d look = AbilityHelper.look(p);
        Vec3d c = p.getPos().add(0, 1, 0);
        for (LivingEntity e : AbilityHelper.nearby(p, w, c, 10.0)) {
            AbilityHelper.hurt(p, w, e, 3f); e.setFrozenTicks(300);
            AbilityHelper.effect(e, StatusEffects.SLOWNESS, 100, 5);
            AbilityHelper.effect(e, StatusEffects.WEAKNESS, 100, 1);
        }
        AbilityHelper.burst(w, ParticleTypes.SNOWFLAKE, c, 120, 5.0, 0.05);
        AbilityHelper.sound(w, p, SoundEvents.BLOCK_GLASS_BREAK, 2f, 0.4f);
    }

    @Override public void onTick(PlayerEntity p, World w, int t) {}
    @Override public void onDeactivate(PlayerEntity p, World w) {}
}
