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

public class IceBall extends FruitAbility {
    public IceBall() { super(FruitType.HIE_HIE, "ice_ball", "Ice Ball", 40, 12, AbilityType.ACTIVE); }

    @Override
    public void onActivate(PlayerEntity p, World w, AbilityContext ctx) {
        Vec3d look = AbilityHelper.look(p);
        FruitProjectileEntity pr = new FruitProjectileEntity(w, p) {
            @Override protected void onHitEntity(ServerWorld sw, LivingEntity t) { t.setFrozenTicks(120); AbilityHelper.effect(t, StatusEffects.SLOWNESS, 60, 1); }
        };
        pr.cfg(5f, 2.0, 20, ParticleTypes.SNOWFLAKE, ModParticles.ICE_SHARD).launch(1.8);
        AbilityHelper.sound(w, p, SoundEvents.ENTITY_SNOWBALL_THROW, 1f, 0.8f);
    }

    @Override public void onTick(PlayerEntity p, World w, int t) {}
    @Override public void onDeactivate(PlayerEntity p, World w) {}
}
