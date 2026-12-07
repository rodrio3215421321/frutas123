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

public class FireGun extends FruitAbility {
    public FireGun() { super(FruitType.MERA_MERA, "fire_gun", "Fire Gun (Hihiken)", 60, 20, AbilityType.ACTIVE); }

    @Override
    public void onActivate(PlayerEntity p, World w, AbilityContext ctx) {
        Vec3d look = AbilityHelper.look(p);
        for (int i = 0; i < 5; i++) {
            FruitProjectileEntity pr = new FruitProjectileEntity(w, p) {
            @Override protected void onHitEntity(ServerWorld sw, LivingEntity t) { t.setOnFireFor(3); }
        };
            pr.cfg(2.5f, 0, 15, ParticleTypes.FLAME, ParticleTypes.SMALL_FLAME).knock(0.2).launch(2.5, 0.15);
        }
        AbilityHelper.sound(w, p, SoundEvents.ENTITY_BLAZE_SHOOT, 1f, 1.4f);
    }

    @Override public void onTick(PlayerEntity p, World w, int t) {}
    @Override public void onDeactivate(PlayerEntity p, World w) {}
}
