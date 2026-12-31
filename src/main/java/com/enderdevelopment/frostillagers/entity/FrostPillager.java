package com.enderdevelopment.frostillagers.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.illager.Pillager;
import net.minecraft.world.level.Level;

/**
 * Icy variant of the Pillager. Extends the vanilla class, so it keeps the
 * crossbow weapon behavior, patrol logic, illager/raid affiliations and it can
 * be promoted to a raid or patrol captain exactly like its warm counterpart.
 */
public class FrostPillager extends Pillager {
    public FrostPillager(EntityType<? extends Pillager> type, Level level) {
        super(type, level);
    }
}
