package com.enderdevelopment.frostillagers;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.monster.illager.Evoker;
import net.minecraft.world.entity.monster.illager.Pillager;
import net.minecraft.world.entity.monster.illager.Vindicator;
import com.enderdevelopment.frostillagers.entity.FrostEvoker;
import com.enderdevelopment.frostillagers.entity.FrostPillager;
import com.enderdevelopment.frostillagers.entity.FrostVindicator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Entry point of the Frost Illagers mod.
 * Registers the three icy illager variants, their attributes and their spawn eggs.
 */
public class FrostIllagersMod implements ModInitializer {
    public static final String MOD_ID = "frostillagers";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final EntityType<FrostVindicator> FROST_VINDICATOR = registerEntity(
            "frost_vindicator", FrostVindicator::new, MobCategory.MONSTER,
            Vindicator.createAttributes(), 0.6F, 1.95F);
    public static final EntityType<FrostPillager> FROST_PILLAGER = registerEntity(
            "frost_pillager", FrostPillager::new, MobCategory.MONSTER,
            Pillager.createAttributes(), 0.6F, 1.95F);
    public static final EntityType<FrostEvoker> FROST_EVOKER = registerEntity(
            "frost_evoker", FrostEvoker::new, MobCategory.MONSTER,
            Evoker.createAttributes(), 0.6F, 1.95F);

    private static <T extends net.minecraft.world.entity.monster.Monster> EntityType<T> registerEntity(
            String name, EntityType.EntityFactory<T> factory, MobCategory category,
            AttributeSupplier.Builder attributes, float width, float height) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(
                Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(MOD_ID, name));
        EntityType<T> type = EntityType.Builder.of(factory, category)
                .sized(width, height)
                .clientTrackingRange(8)
                .build(key);
        Registry.register(BuiltInRegistries.ENTITY_TYPE, key, type);
        FabricDefaultAttributeRegistry.register(type, attributes);
        return type;
    }

    @Override
    public void onInitialize() {
        LOGGER.info("Frost Illagers initialized: frost vindicator, frost pillager and frost evoker are ready.");
    }
}
