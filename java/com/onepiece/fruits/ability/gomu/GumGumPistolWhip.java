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

public class GumGumPistolWhip extends FruitAbility {
    public GumGumPistolWhip() { super(FruitType.GOMU_GOMU, "gum_gum_pistol_whip", "Gum-Gum Pistol Whip", 60, 15, AbilityType.ACTIVE); }

    @Override
    public void onActivate(PlayerEntity p, World w, AbilityContext ctx) {
        Vec3d look = AbilityHelper.look(p);
        Vec3d c = p.getPos().add(look.multiply(2.5)).add(0, 1, 0);
        AbilityHelper.damageArea(p, w, c, 3.0, 8f, 0.8);
        AbilityHelper.burst(w, ModParticles.RUBBER_BOUNCE, c, 25, 1.2, 0.1);
        AbilityHelper.sound(w, p, SoundEvents.ENTITY_PLAYER_ATTACK_SWEEP, 1f, 0.8f);
    }

    @Override public void onTick(PlayerEntity p, World w, int t) {}
    @Override public void onDeactivate(PlayerEntity p, World w) {}
}
