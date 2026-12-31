package com.enderdevelopment.frostillagers.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.illager.Vindicator;
import net.minecraft.world.level.Level;

/**
 * Icy variant of the Vindicator. Extends the vanilla class, so it keeps the
 * original melee axe behavior, door breaking, illager/raid affiliations and it
 * can be promoted to a raid or patrol captain exactly like its warm counterpart.
 */
public class FrostVindicator extends Vindicator {
    public FrostVindicator(EntityType<? extends Vindicator> type, Level level) {
        super(type, level);
    }
}
