package net.thoriuslight.citadelcraft.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.level.Level;

public class PrimedManaBomb extends PrimedTnt {
    public PrimedManaBomb(EntityType<? extends PrimedTnt> entityType, Level level) {
        super(entityType, level);
    }
}
