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

public class Nullify extends ToggleAbility {
    public Nullify() { super(FruitType.YAMI_YAMI, "nullify", "Nullify", 400, 40, 600, 5, 0); }
    @Override protected void setState(FruitPlayerData d, boolean on) { d.setNullifyActive(on); }
    @Override protected ParticleEffect aura() { return ModParticles.DARKNESS; }
    @Override protected void applyEffects(PlayerEntity p) {  }
    @Override
    protected void perTick(PlayerEntity p, World w, int t) {
        if (t % 10 != 0) return;
        for (LivingEntity e : AbilityHelper.nearby(p, w, p.getPos(), 12.0)) {
            if (e instanceof PlayerEntity o) {
                FruitPlayerData od = FruitPlayerData.get(o);
                String a = od.getActiveAbility();
                if (a != null) { FruitAbility fa = AbilityRegistry.getAbility(a); if (fa != null) fa.deactivate(o, w); }
                od.consumeStamina(3);
            }
        }
    }
}
