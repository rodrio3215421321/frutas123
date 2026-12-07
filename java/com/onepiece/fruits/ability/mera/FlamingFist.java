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

public class FlamingFist extends ToggleAbility {
    public FlamingFist() { super(FruitType.MERA_MERA, "flaming_fist", "Flaming Fist Aura", 300, 30, 400, 4, 0); }
    @Override protected void setState(FruitPlayerData d, boolean on) {  }
    @Override protected ParticleEffect aura() { return ParticleTypes.FLAME; }
    @Override protected void applyEffects(PlayerEntity p) {  }
    @Override
    protected void perTick(PlayerEntity p, World w, int t) {
        if (t % 20 == 0) for (LivingEntity e : AbilityHelper.nearby(p, w, p.getPos(), 3.0)) { AbilityHelper.hurt(p, w, e, 2f); e.setOnFireFor(3); }
    }
}
