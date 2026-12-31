package com.enderdevelopment.frostillagers.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.illager.Evoker;
import net.minecraft.world.level.Level;

/**
 * Icy variant of the Evoker. Extends the vanilla class, so it keeps the fang
 * and vex summoning spells, illager/raid affiliations and it can serve as a
 * raid or patrol captain exactly like its warm counterpart.
 */
public class FrostEvoker extends Evoker {
    public FrostEvoker(EntityType<? extends Evoker> type, Level level) {
        super(type, level);
    }
}
