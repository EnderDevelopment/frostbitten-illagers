package com.enderdevelopment.frostillagers.client;

import com.enderdevelopment.frostillagers.FrostIllagersMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

/**
 * Client entry point: wires the icy variants to their renderers.
 */
public class FrostIllagersClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(FrostIllagersMod.FROST_VINDICATOR, FrostVindicatorRenderer::new);
        EntityRendererRegistry.register(FrostIllagersMod.FROST_PILLAGER, FrostPillagerRenderer::new);
        EntityRendererRegistry.register(FrostIllagersMod.FROST_EVOKER, FrostEvokerRenderer::new);
    }
}
