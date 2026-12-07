package com.onepiece.fruits.ability;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.List;

public final class AbilityHelper {
    private AbilityHelper() {}

    public static Vec3d look(PlayerEntity p) { return p.getRotationVec(1.0f).normalize(); }

    public static void burst(World w, ParticleEffect pe, Vec3d c, int count, double spread, double speed) {
        if (w instanceof ServerWorld sw) sw.spawnParticles(pe, c.x, c.y, c.z, count, spread, spread, spread, speed);
    }

    public static void sound(World w, PlayerEntity p, SoundEvent s, float vol, float pitch) {
        w.playSound(null, p.getBlockPos(), s, SoundCategory.PLAYERS, vol, pitch);
    }

    public static List<LivingEntity> nearby(PlayerEntity p, World w, Vec3d c, double r) {
        Box box = new Box(c.x - r, c.y - r, c.z - r, c.x + r, c.y + r, c.z + r);
        return w.getEntitiesByClass(LivingEntity.class, box, e -> e != p && e.isAlive());
    }

    public static void hurt(PlayerEntity p, World w, LivingEntity t, float dmg) {
        if (w instanceof ServerWorld sw) t.damage(sw, sw.getDamageSources().playerAttack(p), dmg);
    }

    public static void damageArea(PlayerEntity p, World w, Vec3d c, double r, float dmg, double knock) {
        for (LivingEntity e : nearby(p, w, c, r)) {
            hurt(p, w, e, dmg);
            if (knock > 0) e.takeKnockback(knock, c.x - e.getX(), c.z - e.getZ());
        }
    }

    public static void effect(LivingEntity e, RegistryEntry<StatusEffect> eff, int ticks, int amp) {
        e.addStatusEffect(new StatusEffectInstance(eff, ticks, amp));
    }

    public static void effectArea(PlayerEntity p, World w, Vec3d c, double r, RegistryEntry<StatusEffect> eff, int ticks, int amp) {
        for (LivingEntity e : nearby(p, w, c, r)) effect(e, eff, ticks, amp);
    }

    /** Pull (positive strength) or push (negative) living entities toward point c. */
    public static void pull(PlayerEntity p, World w, Vec3d c, double r, double strength) {
        for (LivingEntity e : nearby(p, w, c, r)) {
            Vec3d d = c.subtract(e.getPos()).normalize().multiply(strength);
            e.addVelocity(d.x, d.y * 0.5 + 0.1, d.z);
            e.velocityModified = true;
        }
    }

    public static void push(PlayerEntity p, Vec3d v) {
        p.setVelocity(v);
        p.velocityModified = true;
        p.fallDistance = 0;
        if (p instanceof ServerPlayerEntity sp) sp.networkHandler.sendPacket(new EntityVelocityUpdateS2CPacket(sp));
    }

    /** Where the player is looking (up to maxDist), or the end of the ray. */
    public static Vec3d targetPoint(PlayerEntity p, double maxDist) {
        HitResult hr = p.raycast(maxDist, 1.0f, false);
        return hr.getPos();
    }
}
