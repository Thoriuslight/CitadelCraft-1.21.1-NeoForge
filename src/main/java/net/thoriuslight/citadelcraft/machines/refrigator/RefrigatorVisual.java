package net.thoriuslight.citadelcraft.machines.refrigator;

import static com.simibubi.create.content.kinetics.base.HorizontalKineticBlock.HORIZONTAL_FACING;
import static net.minecraft.world.level.block.state.properties.BlockStateProperties.FACING;

import java.util.function.Consumer;

import com.mojang.math.Axis;
import com.simibubi.create.AllPartialModels;
import com.simibubi.create.content.kinetics.base.KineticBlockEntityVisual;
import com.simibubi.create.content.kinetics.base.RotatingInstance;
import com.simibubi.create.content.kinetics.fan.EncasedFanBlockEntity;
import com.simibubi.create.foundation.render.AllInstanceTypes;

import dev.engine_room.flywheel.api.instance.Instance;
import dev.engine_room.flywheel.api.visualization.VisualizationContext;
import dev.engine_room.flywheel.lib.model.Models;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.util.Mth;
import net.thoriuslight.citadelcraft.block.ModBlocks;

public class RefrigatorVisual extends KineticBlockEntityVisual<RefrigatorBlockEntity> {

    protected final RotatingInstance shaft;
    protected final RotatingInstance fan;
    final Direction direction;
    private final Direction opposite;

    public RefrigatorVisual(VisualizationContext context, RefrigatorBlockEntity blockEntity, float partialTick) {
        super(context, blockEntity, partialTick);

        direction = blockState.getValue(HORIZONTAL_FACING);

        opposite = direction.getClockWise();
        shaft = instancerProvider().instancer(AllInstanceTypes.ROTATING, Models.partial(AllPartialModels.SHAFT))
                .createInstance();
        fan = instancerProvider().instancer(AllInstanceTypes.ROTATING, Models.partial(ModBlocks.MINI_FAN))
                .createInstance();

        shaft.setup(blockEntity)
                .setPosition(getVisualPosition())
                .rotateToFace(Direction.UP, direction)
                .setChanged();
        float distance = 0.2F;
        fan.setup(blockEntity, opposite.getAxis(), getFanSpeed())
                .setPosition(getVisualPosition()).nudge(opposite.getStepX() * distance, opposite.getStepY() * distance, opposite.getStepZ() * distance)
                .rotateToFace(Direction.NORTH, opposite)
                .setChanged();
    }

    private float getFanSpeed() {
        float speed = blockEntity.getSpeed() * 2;
        if (speed > 0)
            speed = Mth.clamp(speed, 40, 256 * 2);
        if (speed < 0)
            speed = Mth.clamp(speed, -64 * 20, -80);
        return speed;
    }

    @Override
    public void update(float pt) {
        Direction.Axis axis = blockState.getValue(HORIZONTAL_FACING).getClockWise().getAxis();

        shaft.setup(blockEntity)
                .setChanged();
        fan.setup(blockEntity, axis, getFanSpeed())
                .setChanged();
    }

    @Override
    public void updateLight(float partialTick) {
        BlockPos behind = pos.relative(opposite);
        relight(behind, shaft);

        BlockPos inFront = pos.relative(direction);
        relight(inFront, fan);
    }

    @Override
    protected void _delete() {
        shaft.delete();
        fan.delete();
    }

    @Override
    public void collectCrumblingInstances(Consumer<Instance> consumer) {
        consumer.accept(shaft);
        consumer.accept(fan);
    }
}