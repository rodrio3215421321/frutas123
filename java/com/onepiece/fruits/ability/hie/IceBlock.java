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

public class IceBlock extends FruitAbility {
    public IceBlock() { super(FruitType.HIE_HIE, "ice_block", "Ice Block (Pagoda)", 100, 30, AbilityType.ACTIVE); }

    @Override
    public void onActivate(PlayerEntity p, World w, AbilityContext ctx) {
        Vec3d look = AbilityHelper.look(p);
        Vec3d c = p.getPos().add(0, 1, 0);
        for (LivingEntity e : AbilityHelper.nearby(p, w, c, 4.0)) {
            AbilityHelper.hurt(p, w, e, 4f); e.setFrozenTicks(200);
            AbilityHelper.effect(e, StatusEffects.SLOWNESS, 60, 4);
        }
        AbilityHelper.burst(w, ModParticles.ICE_SHARD, c, 60, 2.5, 0.1);
        AbilityHelper.sound(w, p, SoundEvents.BLOCK_GLASS_BREAK, 1.5f, 0.6f);
    }

    @Override public void onTick(PlayerEntity p, World w, int t) {}
    @Override public void onDeactivate(PlayerEntity p, World w) {}
}
