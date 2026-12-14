package net.thoriuslight.citadelcraft.munition;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.thoriuslight.citadelcraft.block.entity.ModBlockEntities;
import net.thoriuslight.citadelcraft.entity.ModEntities;
import rbasamoyai.createbigcannons.index.CBCMunitionPropertiesHandlers;
import rbasamoyai.createbigcannons.munitions.big_cannon.FuzedBlockEntity;
import rbasamoyai.createbigcannons.munitions.big_cannon.ProjectileBlock;
import rbasamoyai.createbigcannons.munitions.big_cannon.SimpleShellBlock;
import rbasamoyai.createbigcannons.munitions.big_cannon.config.BigCannonCommonShellProperties;
import rbasamoyai.createbigcannons.munitions.big_cannon.he_shell.HEShellBlock;
import rbasamoyai.createbigcannons.munitions.big_cannon.he_shell.HEShellProjectile;

import java.util.function.Supplier;

public class FragmentationShellBlock extends SimpleShellBlock<FragmentationShellProjectile> {
    private static final MapCodec<ProjectileBlock> CODEC = simpleCodec(FragmentationShellBlock::new);
   // private final Supplier<EntityType<? extends FragmentationShellProjectile>> entityTypeSupplier;

    public FragmentationShellBlock(Properties properties) {
        super(properties);
    }

    public boolean isBaseFuze() {
        return ((BigCannonCommonShellProperties) CBCMunitionPropertiesHandlers.COMMON_SHELL_BIG_CANNON_PROJECTILE.getPropertiesOf(this.getAssociatedEntityType())).fuze().baseFuze();
    }

    protected MapCodec<? extends DirectionalBlock> codec() {
        return CODEC;
    }

    public BlockEntityType<? extends FuzedBlockEntity> getBlockEntityType() {
        return (BlockEntityType) ModBlockEntities.FUZED_BLOCK.get();
    }

    public EntityType<? extends FragmentationShellProjectile> getAssociatedEntityType() {
        return (EntityType) ModEntities.FRAG_SHELL.get();
    }
}
