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

public class PheasantBeak extends FruitAbility {
    public PheasantBeak() { super(FruitType.HIE_HIE, "pheasant_beak", "Pheasant Beak (Hidori)", 120, 30, AbilityType.ACTIVE); }

    @Override
    public void onActivate(PlayerEntity p, World w, AbilityContext ctx) {
        Vec3d look = AbilityHelper.look(p);
        AbilityHelper.push(p, look.multiply(2.5).add(0, 0.1, 0));
        Vec3d c = p.getPos().add(look.multiply(3)).add(0, 1, 0);
        for (LivingEntity e : AbilityHelper.nearby(p, w, c, 3.0)) { AbilityHelper.hurt(p, w, e, 9f); e.setFrozenTicks(100); e.takeKnockback(1.0, p.getX() - e.getX(), p.getZ() - e.getZ()); }
        AbilityHelper.burst(w, ModParticles.ICE_SHARD, c, 30, 1.0, 0.2);
        AbilityHelper.sound(w, p, SoundEvents.ENTITY_ARROW_SHOOT, 1.5f, 0.8f);
    }

    @Override public void onTick(PlayerEntity p, World w, int t) {}
    @Override public void onDeactivate(PlayerEntity p, World w) {}
}
