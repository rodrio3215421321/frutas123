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

public class FireWall extends FruitAbility {
    public FireWall() { super(FruitType.MERA_MERA, "fire_wall", "Fire Wall (Kabe)", 200, 40, AbilityType.ACTIVE); }

    @Override
    public void onActivate(PlayerEntity p, World w, AbilityContext ctx) {
        Vec3d look = AbilityHelper.look(p);
        Vec3d c = p.getPos().add(look.multiply(5)).add(0, 1, 0);
        Vec3d right = new Vec3d(-look.z, 0, look.x).normalize();
        for (int i = -4; i <= 4; i++) for (int h = 0; h < 3; h++)
            AbilityHelper.burst(w, ParticleTypes.FLAME, c.add(right.multiply(i)).add(0, h, 0), 5, 0.3, 0.03);
        for (LivingEntity e : AbilityHelper.nearby(p, w, c, 4.0)) { AbilityHelper.hurt(p, w, e, 6f); e.setOnFireFor(4); }
        AbilityHelper.sound(w, p, SoundEvents.ITEM_FIRECHARGE_USE, 1.5f, 0.7f);
    }

    @Override public void onTick(PlayerEntity p, World w, int t) {}
    @Override public void onDeactivate(PlayerEntity p, World w) {}
}
