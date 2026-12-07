package com.onepiece.fruits.ability.mera;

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

public class FirePillar extends FruitAbility {
    public FirePillar() { super(FruitType.MERA_MERA, "fire_pillar", "Fire Pillar (Hashira)", 120, 30, AbilityType.ACTIVE); }

    @Override
    public void onActivate(PlayerEntity p, World w, AbilityContext ctx) {
        Vec3d look = AbilityHelper.look(p);
        Vec3d t = AbilityHelper.targetPoint(p, 12);
        for (int h = 0; h < 7; h++) AbilityHelper.burst(w, ParticleTypes.FLAME, t.add(0, h, 0), 12, 0.6, 0.05);
        for (LivingEntity e : AbilityHelper.nearby(p, w, t.add(0, 1, 0), 3.0)) { AbilityHelper.hurt(p, w, e, 10f); e.setOnFireFor(5); }
        AbilityHelper.sound(w, p, SoundEvents.ENTITY_BLAZE_SHOOT, 1.5f, 0.5f);
    }

    @Override public void onTick(PlayerEntity p, World w, int t) {}
    @Override public void onDeactivate(PlayerEntity p, World w) {}
}
