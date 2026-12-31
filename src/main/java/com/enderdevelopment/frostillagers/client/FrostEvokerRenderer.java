package com.enderdevelopment.frostillagers.client;

import com.enderdevelopment.frostillagers.FrostIllagersMod;
import com.enderdevelopment.frostillagers.entity.FrostEvoker;
import net.minecraft.client.renderer.entity.EvokerRenderer;
import net.minecraft.client.renderer.entity.state.EvokerRenderState;
import net.minecraft.resources.Identifier;

/**
 * Renders the frost evoker with the vanilla evoker model and an icy texture
 * with glowing blue eyes.
 */
public class FrostEvokerRenderer extends EvokerRenderer<FrostEvoker> {
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(
            FrostIllagersMod.MOD_ID, "textures/entity/frost_evoker.png");

    public FrostEvokerRenderer(net.minecraft.client.renderer.entity.EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public Identifier getTextureLocation(EvokerRenderState state) {
        return TEXTURE;
    }
}
