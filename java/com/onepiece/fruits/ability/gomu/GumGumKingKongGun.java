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

public class GumGumKingKongGun extends FruitAbility {
    public GumGumKingKongGun() { super(FruitType.GOMU_GOMU, "gum_gum_king_kong_gun", "Gum-Gum King Kong Gun", 1200, 150, AbilityType.ULTIMATE); }

    @Override
    public boolean canActivate(PlayerEntity p) {
        if (!super.canActivate(p)) return false;
        FruitPlayerData d = FruitPlayerData.get(p);
        return d != null && (d.isGearFourthActive() && d.getMasteryLevel() >= 40);
    }

    @Override
    public void onActivate(PlayerEntity p, World w, AbilityContext ctx) {
        Vec3d look = AbilityHelper.look(p);
        Vec3d c = p.getPos().add(look.multiply(4)).add(0, 1, 0);
        AbilityHelper.damageArea(p, w, c, 7.0, 30f, 2.0);
        AbilityHelper.burst(w, ParticleTypes.EXPLOSION_EMITTER, c, 3, 2.0, 0);
        AbilityHelper.burst(w, ModParticles.HAKI_ARMAMENT, c, 60, 3.0, 0.2);
        AbilityHelper.sound(w, p, SoundEvents.ENTITY_DRAGON_FIREBALL_EXPLODE, 3f, 0.5f);
    }

    @Override public void onTick(PlayerEntity p, World w, int t) {}
    @Override public void onDeactivate(PlayerEntity p, World w) {}
}
