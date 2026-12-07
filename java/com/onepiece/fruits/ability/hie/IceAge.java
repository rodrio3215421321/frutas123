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

public class IceAge extends FruitAbility {
    public IceAge() { super(FruitType.HIE_HIE, "ice_age", "Ice Age", 1200, 120, AbilityType.ULTIMATE); }

    @Override
    public boolean canActivate(PlayerEntity p) {
        if (!super.canActivate(p)) return false;
        FruitPlayerData d = FruitPlayerData.get(p);
        return d != null && (d.getMasteryLevel() >= 40);
    }

    @Override
    public void onActivate(PlayerEntity p, World w, AbilityContext ctx) {
        Vec3d look = AbilityHelper.look(p);
        Vec3d c = p.getPos().add(0, 1, 0);
        for (LivingEntity e : AbilityHelper.nearby(p, w, c, 14.0)) {
            AbilityHelper.hurt(p, w, e, 12f); e.setFrozenTicks(400);
            AbilityHelper.effect(e, StatusEffects.SLOWNESS, 200, 3);
        }
        AbilityHelper.burst(w, ModParticles.ICE_SHARD, c, 200, 7.0, 0.1);
        AbilityHelper.sound(w, p, SoundEvents.ENTITY_ENDER_DRAGON_GROWL, 2f, 0.4f);
    }

    @Override public void onTick(PlayerEntity p, World w, int t) {}
    @Override public void onDeactivate(PlayerEntity p, World w) {}
}
