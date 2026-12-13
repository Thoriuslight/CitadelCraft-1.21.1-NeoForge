package net.thoriuslight.citadelcraft.munition;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.DirectionalBlock;
import net.thoriuslight.citadelcraft.entity.ModEntities;
import rbasamoyai.createbigcannons.munitions.big_cannon.ProjectileBlock;
import rbasamoyai.createbigcannons.munitions.big_cannon.mortar_stone.MortarStoneBlock;
import rbasamoyai.createbigcannons.munitions.big_cannon.mortar_stone.MortarStoneProjectile;

public class SandShotBlock extends MortarStoneBlock {
    private static final MapCodec<ProjectileBlock> CODEC = simpleCodec(SandShotBlock::new);

    public SandShotBlock(Properties properties) {
        super(properties);
    }

    public EntityType<? extends MortarStoneProjectile> getAssociatedEntityType() {
        return (EntityType) ModEntities.SAND_SHOT.get();
    }

    protected MapCodec<? extends DirectionalBlock> codec() {
        return CODEC;
    }
}
