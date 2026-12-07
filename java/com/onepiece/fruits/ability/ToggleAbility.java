package com.onepiece.fruits.ability;

import com.onepiece.fruits.util.FruitPlayerData;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

/** Shared logic for sustained buffs/forms: stamina drain, max duration, aura particles. */
public abstract class ToggleAbility extends FruitAbility {
    protected final int maxTicks, drain, minMastery;

    protected ToggleAbility(FruitType ft, String id, String dn, int cd, int cost, int maxTicks, int drain, int minMastery) {
        super(ft, id, dn, cd, cost, AbilityType.TOGGLE);
        this.maxTicks = maxTicks; this.drain = drain; this.minMastery = minMastery;
    }

    protected abstract void setState(FruitPlayerData d, boolean on);
    protected ParticleEffect aura() { return ParticleTypes.CLOUD; }
    protected SoundEvent startSound() { return SoundEvents.BLOCK_BEACON_ACTIVATE; }
    /** Re-applied every 10 ticks while active. */
    protected void applyEffects(PlayerEntity p) {}
    protected void perTick(PlayerEntity p, World w, int t) {}
    protected void onStart(PlayerEntity p, World w) {}
    protected void onEnd(PlayerEntity p, World w) {}

    protected static void buff(PlayerEntity p, RegistryEntry<StatusEffect> e, int amp) {
        p.addStatusEffect(new StatusEffectInstance(e, 30, amp, false, false, true));
    }

    @Override
    public boolean canActivate(PlayerEntity p) {
        if (!super.canActivate(p)) return false;
        FruitPlayerData d = FruitPlayerData.get(p);
        return d != null && d.getMasteryLevel() >= minMastery;
    }

    @Override
    public void onActivate(PlayerEntity p, World w, AbilityContext ctx) {
        FruitPlayerData d = FruitPlayerData.get(p);
        if (d != null) { setState(d, true); d.triggerAnimation(abilityId + "_on", 20); }
        AbilityHelper.burst(w, aura(), p.getPos().add(0, 1, 0), 40, 0.8, 0.05);
        AbilityHelper.sound(w, p, startSound(), 1.5f, 0.7f);
        applyEffects(p);
        onStart(p, w);
    }

    @Override
    public void onTick(PlayerEntity p, World w, int t) {
        FruitPlayerData d = FruitPlayerData.get(p);
        if (d == null) { deactivate(p, w); return; }
        if (t >= maxTicks) { deactivate(p, w); return; }
        if (t % 10 == 0) {
            d.consumeStamina(drain);
            if (d.getStamina() <= 0) { deactivate(p, w); return; }
            applyEffects(p);
        }
        if (t % 4 == 0) AbilityHelper.burst(w, aura(), p.getPos().add(0, 1, 0), 3, 0.5, 0.02);
        perTick(p, w, t);
    }

    @Override
    public void onDeactivate(PlayerEntity p, World w) {
        FruitPlayerData d = FruitPlayerData.get(p);
        if (d != null) { setState(d, false); d.triggerAnimation(abilityId + "_off", 15); }
        AbilityHelper.sound(w, p, SoundEvents.BLOCK_BEACON_DEACTIVATE, 1.0f, 0.8f);
        onEnd(p, w);
    }
}
