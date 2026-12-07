package com.onepiece.fruits.ability;

import com.onepiece.fruits.util.FruitPlayerData;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public abstract class FruitAbility {
    protected final FruitType fruitType;
    protected final String abilityId, displayName;
    protected final int cooldownTicks, staminaCost;
    protected final AbilityType type;

    public FruitAbility(FruitType ft, String id, String dn, int cd, int sc, AbilityType t) {
        fruitType = ft; abilityId = id; displayName = dn; cooldownTicks = cd; staminaCost = sc; type = t;
    }
    public abstract void onActivate(PlayerEntity player, World world, AbilityContext ctx);
    public abstract void onTick(PlayerEntity player, World world, int ticks);
    public abstract void onDeactivate(PlayerEntity player, World world);

    public boolean canActivate(PlayerEntity player) {
        FruitPlayerData data = FruitPlayerData.get(player);
        if (data == null) return false;
        if (data.getFruitType() != fruitType) return false;
        if (data.isOnCooldown(abilityId)) return false;
        if (data.getStamina() < staminaCost) return false;
        if (data.isInWater() && fruitType.getCategory() != FruitCategory.PARAMECIA) return false;
        return true;
    }

    public void activate(PlayerEntity player, World world, AbilityContext ctx) {
        if (!canActivate(player)) return;
        FruitPlayerData data = FruitPlayerData.get(player);
        data.setCooldown(abilityId, cooldownTicks);
        data.consumeStamina(staminaCost);
        // Only sustained abilities occupy the "active ability" slot
        if (type == AbilityType.TOGGLE || type == AbilityType.CHANNEL) data.setActiveAbility(abilityId);
        if (type == AbilityType.ACTIVE) data.incrementCombo();
        data.addMasteryExp(25);
        onActivate(player, world, ctx);
        playActivationSound(player, world);
    }

    public void tick(PlayerEntity player, World world) {
        FruitPlayerData data = FruitPlayerData.get(player);
        if (data == null || !data.isAbilityActive(abilityId)) return;
        onTick(player, world, data.getAbilityTicks(abilityId));
        data.incrementAbilityTicks(abilityId);
    }

    public void deactivate(PlayerEntity player, World world) {
        FruitPlayerData data = FruitPlayerData.get(player);
        if (data == null) return;
        data.setActiveAbility(null);
        data.resetAbilityTicks(abilityId);
        onDeactivate(player, world);
    }

    protected void playActivationSound(PlayerEntity player, World world) {
        world.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_PLAYER_ATTACK_STRONG, SoundCategory.PLAYERS, 1.0f, 1.0f);
    }

    public static class AbilityContext {
        public final HitResult target; public final Vec3d lookDir; public final boolean sneaking, sprinting;
        public AbilityContext(HitResult t, Vec3d ld, boolean s, boolean sp) { target=t; lookDir=ld; sneaking=s; sprinting=sp; }
    }
    public FruitType getFruitType() { return fruitType; }
    public String getAbilityId() { return abilityId; }
    public String getDisplayName() { return displayName; }
    public int getCooldownTicks() { return cooldownTicks; }
    public int getStaminaCost() { return staminaCost; }
    public AbilityType getType() { return type; }
}
