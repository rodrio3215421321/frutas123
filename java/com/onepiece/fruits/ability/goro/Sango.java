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

public class Sango extends FruitAbility {
    public Sango() { super(FruitType.GORO_GORO, "sango", "Sango (Chain Lightning)", 160, 40, AbilityType.ACTIVE); }

    @Override
    public void onActivate(PlayerEntity p, World w, AbilityContext ctx) {
        Vec3d look = AbilityHelper.look(p);
        List<LivingEntity> targets = AbilityHelper.nearby(p, w, p.getPos(), 10.0).stream()
            .sorted(Comparator.comparingDouble(e -> e.squaredDistanceTo(p))).limit(5).toList();
        for (LivingEntity e : targets) {
            AbilityHelper.hurt(p, w, e, 8f);
            Vec3d from = p.getPos().add(0, 1, 0), to = e.getPos().add(0, 1, 0);
            for (int i = 0; i <= 10; i++) AbilityHelper.burst(w, ParticleTypes.ELECTRIC_SPARK, from.lerp(to, i / 10.0), 2, 0.1, 0.02);
        }
        AbilityHelper.sound(w, p, SoundEvents.ENTITY_LIGHTNING_BOLT_IMPACT, 1.5f, 1f);
    }

    @Override public void onTick(PlayerEntity p, World w, int t) {}
    @Override public void onDeactivate(PlayerEntity p, World w) {}
}
