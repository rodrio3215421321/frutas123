package com.onepiece.fruits.client;

import com.onepiece.fruits.ability.AbilityRegistry;
import com.onepiece.fruits.ability.AbilityType;
import com.onepiece.fruits.ability.FruitAbility;
import com.onepiece.fruits.networking.ActivateAbilityPayload;
import com.onepiece.fruits.util.FruitKeyBindings;
import com.onepiece.fruits.util.FruitPlayerData;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.text.Text;

import java.util.List;

/** Client-side key handling. R = use selected, G = cycle, V = ultimate, F = strongest form, K = list. */
public class FruitClientTickHandler {
    private static int selected = 0;

    public static FruitAbility getSelected(FruitPlayerData d) {
        if (d == null || d.getFruitType() == null) return null;
        List<FruitAbility> list = AbilityRegistry.getAbilities(d.getFruitType());
        if (list.isEmpty()) return null;
        return list.get(Math.floorMod(selected, list.size()));
    }

    private static void send(FruitAbility a) {
        if (a != null) ClientPlayNetworking.send(new ActivateAbilityPayload(a.getAbilityId()));
    }

    public static void onClientTick(ClientPlayerEntity player) {
        FruitPlayerData d = FruitPlayerData.get(player);
        List<FruitAbility> list = (d == null || d.getFruitType() == null)
            ? List.of() : AbilityRegistry.getAbilities(d.getFruitType());
        if (list.isEmpty()) {
            while (FruitKeyBindings.PRIMARY_ABILITY.wasPressed()) {}
            while (FruitKeyBindings.SECONDARY_ABILITY.wasPressed()) {}
            while (FruitKeyBindings.ULTIMATE_ABILITY.wasPressed()) {}
            while (FruitKeyBindings.TOGGLE_FORM.wasPressed()) {}
            while (FruitKeyBindings.ABILITY_MENU.wasPressed()) {}
            return;
        }
        selected = Math.floorMod(selected, list.size());

        while (FruitKeyBindings.SECONDARY_ABILITY.wasPressed()) {
            selected = (selected + 1) % list.size();
            player.sendMessage(Text.literal("Selected: " + list.get(selected).getDisplayName()), true);
        }
        while (FruitKeyBindings.PRIMARY_ABILITY.wasPressed()) send(list.get(selected));
        while (FruitKeyBindings.ULTIMATE_ABILITY.wasPressed()) {
            list.stream().filter(a -> a.getType() == AbilityType.ULTIMATE).findFirst().ifPresent(FruitClientTickHandler::send);
        }
        while (FruitKeyBindings.TOGGLE_FORM.wasPressed()) {
            FruitAbility form = null;
            for (FruitAbility a : list) if (a.getType() == AbilityType.TOGGLE) form = a;
            send(form);
        }
        while (FruitKeyBindings.ABILITY_MENU.wasPressed()) {
            player.sendMessage(Text.literal("--- " + d.getFruitType().getDisplayName() + " (mastery " + d.getMasteryLevel() + ") ---"), false);
            for (int i = 0; i < list.size(); i++) {
                FruitAbility a = list.get(i);
                player.sendMessage(Text.literal((i == selected ? "> " : "  ") + (i + 1) + ". " + a.getDisplayName()
                    + " [" + a.getType().name().toLowerCase() + ", " + a.getStaminaCost() + " stamina]"), false);
            }
        }
    }
}
