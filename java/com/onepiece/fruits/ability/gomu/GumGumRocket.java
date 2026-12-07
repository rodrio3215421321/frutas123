package com.onepiece.fruits.ability.gomu;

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

public class GumGumRocket extends FruitAbility {
    public GumGumRocket() { super(FruitType.GOMU_GOMU, "gum_gum_rocket", "Gum-Gum Rocket", 80, 20, AbilityType.ACTIVE); }

    @Override
    public void onActivate(PlayerEntity p, World w, AbilityContext ctx) {
        Vec3d look = AbilityHelper.look(p);
        AbilityHelper.push(p, look.multiply(2.2).add(0, 0.15, 0));
        AbilityHelper.damageArea(p, w, p.getPos().add(look.multiply(2)).add(0, 1, 0), 2.5, 6f, 0.6);
        AbilityHelper.burst(w, ModParticles.RUBBER_STRETCH, p.getPos().add(0, 1, 0), 20, 0.5, 0.1);
    }

    @Override public void onTick(PlayerEntity p, World w, int t) {}
    @Override public void onDeactivate(PlayerEntity p, World w) {}
}
