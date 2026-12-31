package com.enderdevelopment.frostillagers.client;

import com.enderdevelopment.frostillagers.FrostIllagersMod;
import com.enderdevelopment.frostillagers.entity.FrostVindicator;
import net.minecraft.client.renderer.entity.VindicatorRenderer;
import net.minecraft.client.renderer.entity.state.IllagerRenderState;
import net.minecraft.resources.Identifier;

/**
 * Renders the frost vindicator with the vanilla vindicator model and an icy
 * texture with glowing blue eyes.
 */
public class FrostVindicatorRenderer extends VindicatorRenderer {
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(
            FrostIllagersMod.MOD_ID, "textures/entity/frost_vindicator.png");

    public FrostVindicatorRenderer(net.minecraft.client.renderer.entity.EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public Identifier getTextureLocation(IllagerRenderState state) {
        return TEXTURE;
    }
}
