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

public class DarkWater extends ToggleAbility {
    public DarkWater() { super(FruitType.YAMI_YAMI, "dark_water", "Dark Water", 300, 30, 300, 4, 0); }
    @Override protected void setState(FruitPlayerData d, boolean on) { d.setDarkWaterActive(on); }
    @Override protected ParticleEffect aura() { return ModParticles.DARKNESS; }
    @Override protected void applyEffects(PlayerEntity p) {  }
    @Override
    protected void perTick(PlayerEntity p, World w, int t) {
        if (t % 10 == 0) AbilityHelper.pull(p, w, p.getPos(), 8.0, 0.3);
        if (t % 20 == 0) AbilityHelper.effectArea(p, w, p.getPos(), 6.0, StatusEffects.DARKNESS, 60, 0);
    }
}
