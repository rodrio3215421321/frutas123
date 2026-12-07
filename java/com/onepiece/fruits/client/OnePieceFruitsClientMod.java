package com.onepiece.fruits.client;

import com.onepiece.fruits.entity.ModEntities;
import com.onepiece.fruits.networking.SyncFruitDataPayload;
import com.onepiece.fruits.particle.ModParticles;
import com.onepiece.fruits.util.FruitKeyBindings;
import com.onepiece.fruits.util.FruitPlayerData;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.particle.EndRodParticle;
import net.minecraft.client.render.entity.EmptyEntityRenderer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OnePieceFruitsClientMod implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("OnePieceFruitsClient");

    @Override
    public void onInitializeClient() {
        FruitKeyBindings.registerClient();
        EntityRendererRegistry.register(ModEntities.FRUIT_PROJECTILE, EmptyEntityRenderer::new);

        ParticleFactoryRegistry particles = ParticleFactoryRegistry.getInstance();
        particles.register(ModParticles.RUBBER_STRETCH, EndRodParticle.Factory::new);
        particles.register(ModParticles.RUBBER_BOUNCE, EndRodParticle.Factory::new);
        particles.register(ModParticles.STEAM, EndRodParticle.Factory::new);
        particles.register(ModParticles.HAKI_ARMAMENT, EndRodParticle.Factory::new);
        particles.register(ModParticles.EMBER, EndRodParticle.Factory::new);
        particles.register(ModParticles.ELECTRIC_SPARK, EndRodParticle.Factory::new);
        particles.register(ModParticles.ICE_SHARD, EndRodParticle.Factory::new);
        particles.register(ModParticles.BLUE_FLAME, EndRodParticle.Factory::new);
        particles.register(ModParticles.DARKNESS, EndRodParticle.Factory::new);

        ClientPlayNetworking.registerGlobalReceiver(SyncFruitDataPayload.ID, (payload, context) ->
            context.client().execute(() -> {
                if (context.client().player != null) {
                    FruitPlayerData.applySync(context.client().player,
                        payload.fruit(), payload.stamina(), payload.maxStamina(), payload.mastery());
                }
            }));

        HudRenderCallback.EVENT.add((drawContext, tickCounter) -> {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player != null && !mc.options.hudHidden) {
                FruitHudRenderer.renderFruitHud(drawContext, mc.player, tickCounter);
            }
        });
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player != null && client.world != null) FruitClientTickHandler.onClientTick(client.player);
        });
        LOGGER.info("One Piece Devil Fruits Client Mod initialized!");
    }
}
