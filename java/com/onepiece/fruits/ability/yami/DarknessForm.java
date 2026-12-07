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

public class DarknessForm extends ToggleAbility {
    public DarknessForm() { super(FruitType.YAMI_YAMI, "darkness_form", "Darkness Form", 600, 60, 600, 6, 0); }
    @Override protected void setState(FruitPlayerData d, boolean on) { d.setDarknessFormActive(on); }
    @Override protected ParticleEffect aura() { return ModParticles.DARKNESS; }
    @Override protected void applyEffects(PlayerEntity p) { buff(p, StatusEffects.RESISTANCE, 1); buff(p, StatusEffects.SPEED, 0); buff(p, StatusEffects.INVISIBILITY, 0); }
}
