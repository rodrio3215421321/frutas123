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

public class GumGumGearFourth extends ToggleAbility {
    public GumGumGearFourth() { super(FruitType.GOMU_GOMU, "gum_gum_gear_fourth", "Gear Fourth", 1800, 80, 400, 8, 30); }
    @Override protected void setState(FruitPlayerData d, boolean on) { d.setGearFourthActive(on); }
    @Override protected ParticleEffect aura() { return ModParticles.HAKI_ARMAMENT; }
    @Override protected void applyEffects(PlayerEntity p) { buff(p, StatusEffects.STRENGTH, 2); buff(p, StatusEffects.RESISTANCE, 1); buff(p, StatusEffects.SPEED, 0); }
    @Override
    public boolean canActivate(PlayerEntity p) {
        if (!super.canActivate(p)) return false;
        FruitPlayerData d = FruitPlayerData.get(p);
        return d != null && !d.isPostGearFourthExhaustion();
    }
    @Override
    protected void onEnd(PlayerEntity p, World w) {
        FruitPlayerData d = FruitPlayerData.get(p);
        if (d != null) { d.setPostGearFourthExhaustion(true); d.setExhaustionTicks(600); }
        p.addStatusEffect(new net.minecraft.entity.effect.StatusEffectInstance(StatusEffects.SLOWNESS, 600, 1));
        p.addStatusEffect(new net.minecraft.entity.effect.StatusEffectInstance(StatusEffects.WEAKNESS, 600, 0));
    }
}
