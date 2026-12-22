package net.thoriuslight.citadelcraft.machines.refrigator;

import com.simibubi.create.content.fluids.tank.FluidTankBlockEntity;
import com.simibubi.create.content.processing.basin.BasinOperatingBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.thoriuslight.citadelcraft.fluid.ModFluids;

import java.util.Optional;

public class RefrigatorBlockEntity extends BasinOperatingBlockEntity {
    public int timer;

    public RefrigatorBlockEntity(BlockEntityType<?> typeIn, BlockPos pos, BlockState state) {
        super(typeIn, pos, state);
        timer = 5120;
    }

    @Override
    protected boolean isRunning() {
        return false;
    }

    @Override
    protected void onBasinRemoved() {

    }

    @Override
    protected boolean matchStaticFilters(RecipeHolder<? extends Recipe<?>> recipe) {
        return false;
    }

    @Override
    protected Object getRecipeCacheKey() {
        return null;
    }

    @Override
    public void tick() {
        super.tick();
        if (getSpeed() == 0)
            return;
        if (timer > 0) {
            timer -= getProcessingSpeed();

            if (level.isClientSide) {
                //spawnParticles();
                return;
            }
            if (timer <= 0) {
                timer = 5120;
                Optional<FluidTankBlockEntity> tank = getFluidTank();
                if(tank.isPresent()) {
                    IFluidHandler tankCapability = level.getCapability(Capabilities.FluidHandler.BLOCK, tank.get().getBlockPos(), null);
                    if (tankCapability == null) {
                        return;
                    }
                    tankCapability.fill(new FluidStack(ModFluids.LIQUID_AIR.getSource().getSource(), 100), IFluidHandler.FluidAction.EXECUTE);
                }
            }
        }
    }

    protected Optional<FluidTankBlockEntity> getFluidTank() {
        if (level == null)
            return Optional.empty();
        BlockEntity basinBE = level.getBlockEntity(worldPosition.above());
        if (!(basinBE instanceof FluidTankBlockEntity))
            return Optional.empty();
        return Optional.of((FluidTankBlockEntity) basinBE);
    }

    @Override
    public void write(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket) {
        compound.putInt("Timer", timer);
        super.write(compound, registries, clientPacket);
    }

    @Override
    protected void read(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket) {
        timer = compound.getInt("Timer");
        super.read(compound, registries, clientPacket);
    }

    public int getProcessingSpeed() {
        return Mth.clamp((int) Math.abs(getSpeed()), 1, 512);
    }
}
