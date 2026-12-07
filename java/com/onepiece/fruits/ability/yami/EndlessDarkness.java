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

public class EndlessDarkness extends FruitAbility {
    public EndlessDarkness() { super(FruitType.YAMI_YAMI, "endless_darkness", "Endless Darkness", 2400, 150, AbilityType.ULTIMATE); }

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
        for (LivingEntity e : AbilityHelper.nearby(p, w, c, 15.0)) {
            AbilityHelper.hurt(p, w, e, 15f);
            AbilityHelper.effect(e, StatusEffects.BLINDNESS, 160, 0);
            AbilityHelper.effect(e, StatusEffects.DARKNESS, 200, 0);
        }
        AbilityHelper.burst(w, ModParticles.DARKNESS, c, 250, 8.0, 0.1);
        AbilityHelper.sound(w, p, SoundEvents.ENTITY_WITHER_SPAWN, 1.5f, 0.5f);
    }

    @Override public void onTick(PlayerEntity p, World w, int t) {}
    @Override public void onDeactivate(PlayerEntity p, World w) {}
}
