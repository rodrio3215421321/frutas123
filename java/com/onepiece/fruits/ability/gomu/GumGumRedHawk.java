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

public class GumGumRedHawk extends FruitAbility {
    public GumGumRedHawk() { super(FruitType.GOMU_GOMU, "gum_gum_red_hawk", "Gum-Gum Red Hawk", 300, 60, AbilityType.ACTIVE); }

    @Override
    public boolean canActivate(PlayerEntity p) {
        if (!super.canActivate(p)) return false;
        FruitPlayerData d = FruitPlayerData.get(p);
        return d != null && (d.isGearSecondActive());
    }

    @Override
    public void onActivate(PlayerEntity p, World w, AbilityContext ctx) {
        Vec3d look = AbilityHelper.look(p);
        FruitProjectileEntity pr = new FruitProjectileEntity(w, p) {
            @Override protected void onHitEntity(ServerWorld sw, LivingEntity t) { t.setOnFireFor(6); }
        };
        pr.cfg(14f, 3.0, 12, ParticleTypes.FLAME, ParticleTypes.LAVA).knock(1.2).launch(2.5);
        AbilityHelper.sound(w, p, SoundEvents.ENTITY_BLAZE_SHOOT, 1.5f, 0.6f);
    }

    @Override public void onTick(PlayerEntity p, World w, int t) {}
    @Override public void onDeactivate(PlayerEntity p, World w) {}
}
