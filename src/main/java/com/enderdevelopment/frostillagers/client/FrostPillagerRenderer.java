package com.enderdevelopment.frostillagers.client;

import com.enderdevelopment.frostillagers.FrostIllagersMod;
import com.enderdevelopment.frostillagers.entity.FrostPillager;
import net.minecraft.client.renderer.entity.PillagerRenderer;
import net.minecraft.client.renderer.entity.state.IllagerRenderState;
import net.minecraft.resources.Identifier;

/**
 * Renders the frost pillager with the vanilla pillager model and an icy
 * texture with glowing blue eyes.
 */
public class FrostPillagerRenderer extends PillagerRenderer {
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(
            FrostIllagersMod.MOD_ID, "textures/entity/frost_pillager.png");

    public FrostPillagerRenderer(net.minecraft.client.renderer.entity.EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public Identifier getTextureLocation(IllagerRenderState state) {
        return TEXTURE;
    }
}
