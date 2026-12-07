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

public class BlackHole extends FruitAbility {
    public BlackHole() { super(FruitType.YAMI_YAMI, "black_hole", "Black Hole (Kurouzu)", 300, 60, AbilityType.ACTIVE); }

    @Override
    public void onActivate(PlayerEntity p, World w, AbilityContext ctx) {
        Vec3d look = AbilityHelper.look(p);
        Vec3d c = AbilityHelper.targetPoint(p, 10);
        AbilityHelper.pull(p, w, c, 10.0, 0.9);
        AbilityHelper.damageArea(p, w, c, 3.0, 8f, 0);
        AbilityHelper.burst(w, ModParticles.DARKNESS, c, 80, 2.0, 0.1);
        AbilityHelper.sound(w, p, SoundEvents.ENTITY_ENDERMAN_TELEPORT, 2f, 0.3f);
    }

    @Override public void onTick(PlayerEntity p, World w, int t) {}
    @Override public void onDeactivate(PlayerEntity p, World w) {}
}
