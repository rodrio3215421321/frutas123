package com.onepiece.fruits.client;

import com.onepiece.fruits.ability.FruitAbility;
import com.onepiece.fruits.ability.FruitType;
import com.onepiece.fruits.util.FruitPlayerData;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.text.Text;

public class FruitHudRenderer {
    public static void renderFruitHud(DrawContext context, ClientPlayerEntity player, RenderTickCounter tickDelta) {
        FruitPlayerData data = FruitPlayerData.get(player);
        if (data == null || data.getFruitType() == null) return;

        FruitType fruitType = data.getFruitType();
        var tr = MinecraftClient.getInstance().textRenderer;
        int x = 10;
        int y = context.getScaledWindowHeight() - 62;

        context.drawTextWithShadow(tr, Text.literal(fruitType.getDisplayName() + "  (Mastery " + data.getMasteryLevel() + ")"), x, y, 0xFFD700);
        FruitAbility sel = FruitClientTickHandler.getSelected(data);
        if (sel != null) context.drawTextWithShadow(tr, Text.literal("[G] " + sel.getDisplayName() + "  - [R] use"), x, y + 11, 0xFFFFFF);

        int w = 100;
        int filled = data.getMaxStamina() <= 0 ? 0 : (int) (w * ((float) data.getStamina() / data.getMaxStamina()));
        context.fill(x - 1, y + 23, x + w + 1, y + 29, 0xFF000000);
        context.fill(x, y + 24, x + w, y + 28, 0xFF333333);
        context.fill(x, y + 24, x + filled, y + 28, 0xFF00C800);
    }
}
