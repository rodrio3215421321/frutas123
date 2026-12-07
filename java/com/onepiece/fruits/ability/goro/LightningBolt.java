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

public class LightningBolt extends FruitAbility {
    public LightningBolt() { super(FruitType.GORO_GORO, "lightning_bolt", "Lightning Bolt (Raitei)", 80, 25, AbilityType.ACTIVE); }

    @Override
    public void onActivate(PlayerEntity p, World w, AbilityContext ctx) {
        Vec3d look = AbilityHelper.look(p);
        Vec3d t = AbilityHelper.targetPoint(p, 30);
        for (int h = 0; h < 15; h++) AbilityHelper.burst(w, ParticleTypes.ELECTRIC_SPARK, t.add(0, h, 0), 6, 0.3, 0.1);
        AbilityHelper.damageArea(p, w, t.add(0, 1, 0), 3.0, 12f, 0.5);
        AbilityHelper.sound(w, p, SoundEvents.ENTITY_LIGHTNING_BOLT_THUNDER, 2f, 1f);
    }

    @Override public void onTick(PlayerEntity p, World w, int t) {}
    @Override public void onDeactivate(PlayerEntity p, World w) {}
}
