package com.onepiece.fruits.ability.goro;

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

public class Kiten extends FruitAbility {
    public Kiten() { super(FruitType.GORO_GORO, "kiten", "Kiten (Lightning Dash)", 60, 20, AbilityType.ACTIVE); }

    @Override
    public void onActivate(PlayerEntity p, World w, AbilityContext ctx) {
        Vec3d look = AbilityHelper.look(p);
        AbilityHelper.push(p, look.multiply(3.0).add(0, 0.1, 0));
        AbilityHelper.burst(w, ModParticles.ELECTRIC_SPARK, p.getPos().add(0, 1, 0), 30, 0.6, 0.2);
        AbilityHelper.sound(w, p, SoundEvents.ENTITY_LIGHTNING_BOLT_IMPACT, 1f, 1.5f);
    }

    @Override public void onTick(PlayerEntity p, World w, int t) {}
    @Override public void onDeactivate(PlayerEntity p, World w) {}
}
