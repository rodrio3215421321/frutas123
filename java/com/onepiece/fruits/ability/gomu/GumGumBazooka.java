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

public class GumGumBazooka extends FruitAbility {
    public GumGumBazooka() { super(FruitType.GOMU_GOMU, "gum_gum_bazooka", "Gum-Gum Bazooka", 100, 25, AbilityType.ACTIVE); }

    @Override
    public void onActivate(PlayerEntity p, World w, AbilityContext ctx) {
        Vec3d look = AbilityHelper.look(p);
        new FruitProjectileEntity(w, p).cfg(12f, 2.0, 6, ModParticles.RUBBER_STRETCH, ParticleTypes.EXPLOSION).knock(1.5).launch(2.2);
        AbilityHelper.sound(w, p, SoundEvents.ENTITY_DRAGON_FIREBALL_EXPLODE, 1f, 1.4f);
    }

    @Override public void onTick(PlayerEntity p, World w, int t) {}
    @Override public void onDeactivate(PlayerEntity p, World w) {}
}
