package net.thoriuslight.citadelcraft.machines.refrigator;

import com.simibubi.create.content.kinetics.base.HorizontalKineticBlock;
import com.simibubi.create.foundation.block.IBE;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.thoriuslight.citadelcraft.block.entity.ModBlockEntities;

public class RefrigatorBlock extends HorizontalKineticBlock implements IBE<RefrigatorBlockEntity> {
    //public static final BooleanProperty BELOW_A_BASIN = BooleanProperty.create("below_a_basin");
    public RefrigatorBlock(Properties properties) {
        super(properties);
    }

    @Override
    public Class<RefrigatorBlockEntity> getBlockEntityClass() {
        return RefrigatorBlockEntity.class;
    }

    @Override
    public BlockEntityType<? extends RefrigatorBlockEntity> getBlockEntityType() {
        return ModBlockEntities.REFRIGATOR_BE.get();
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Direction prefferedSide = getPreferredHorizontalFacing(context);
        if (prefferedSide != null)
            return defaultBlockState().setValue(HORIZONTAL_FACING, prefferedSide);
        return super.getStateForPlacement(context);
    }

    @Override
    public Direction.Axis getRotationAxis(BlockState state) {
        return state.getValue(HORIZONTAL_FACING)
                .getAxis();
    }

    @Override
    public boolean hasShaftTowards(LevelReader world, BlockPos pos, BlockState state, Direction face) {
        return face.getAxis() == state.getValue(HORIZONTAL_FACING)
                .getAxis();
    }

    @Override
    protected boolean isPathfindable(BlockState state, PathComputationType pathComputationType) {
        return false;
    }

}
