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

public class DarknessAwakening extends ToggleAbility {
    public DarknessAwakening() { super(FruitType.YAMI_YAMI, "darkness_awakening", "Darkness Awakening", 3600, 200, 600, 5, 60); }
    @Override protected void setState(FruitPlayerData d, boolean on) { d.setAwakened(on); }
    @Override protected ParticleEffect aura() { return ModParticles.DARKNESS; }
    @Override protected void applyEffects(PlayerEntity p) { buff(p, StatusEffects.STRENGTH, 2); buff(p, StatusEffects.RESISTANCE, 2); buff(p, StatusEffects.SPEED, 1); }
}
