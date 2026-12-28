package net.thoriuslight.citadelcraft.fluid;

import com.simibubi.create.content.fluids.VirtualFluid;
import com.tterrag.registrate.util.entry.FluidEntry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.DispensibleContainerItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.core.dispenser.DispenseItemBehavior;
import net.thoriuslight.citadelcraft.CitadelCraft;
import org.checkerframework.checker.nullness.qual.NonNull;

import static net.thoriuslight.citadelcraft.CitadelCraft.REGISTRATE;

public class ModFluids {
    public static final FluidEntry<BaseFlowingFluid.Flowing> LIQUID_AIR = REGISTRATE.fluid("liquid_air",
                    ResourceLocation.fromNamespaceAndPath(CitadelCraft.MODID,"block/fluid/liquid_air"),
                    ResourceLocation.fromNamespaceAndPath(CitadelCraft.MODID,"block/fluid/liquid_air_flow"))
            .properties(b -> b.viscosity(500)
                    .density(870))
            .fluidProperties(p -> p.levelDecreasePerBlock(1)
                    .tickRate(25)
                    .slopeFindDistance(3)
                    .explosionResistance(1f))
            .source(BaseFlowingFluid.Source::new)
            .block()
            .build()
            .bucket()
            .onRegister(ModFluids::registerFluidDispenseBehavior)
            .build()
            .register();
    public static final FluidEntry<BaseFlowingFluid.Flowing> LIQUID_NITROGEN = REGISTRATE.fluid("liquid_nitrogen",
                    ResourceLocation.fromNamespaceAndPath(CitadelCraft.MODID,"block/fluid/liquid_nitrogen"),
                    ResourceLocation.fromNamespaceAndPath(CitadelCraft.MODID,"block/fluid/liquid_nitrogen_flow"))
            .properties(b -> b.viscosity(500)
                    .density(870))
            .fluidProperties(p -> p.levelDecreasePerBlock(1)
                    .tickRate(25)
                    .slopeFindDistance(3)
                    .explosionResistance(1f))
            .source(BaseFlowingFluid.Source::new)
            .block()
            .build()
            .bucket()
            .onRegister(ModFluids::registerFluidDispenseBehavior)
            .build()
            .register();

    public static final FluidEntry<VirtualFluid> NITROGEN = REGISTRATE.virtualFluid("nitrogen",
                    ResourceLocation.fromNamespaceAndPath(CitadelCraft.MODID,"block/fluid/nitrogen"),
                    ResourceLocation.fromNamespaceAndPath(CitadelCraft.MODID,"block/fluid/nitrogen"))
            .register();
    public static final FluidEntry<VirtualFluid> COMPORESSED_AIR = REGISTRATE.virtualFluid("compressed_air",
                    ResourceLocation.fromNamespaceAndPath(CitadelCraft.MODID,"block/fluid/compressed_air"),
                    ResourceLocation.fromNamespaceAndPath(CitadelCraft.MODID,"block/fluid/compressed_air"))
            .register();
    public static final FluidEntry<VirtualFluid> OXYGEN = REGISTRATE.virtualFluid("oxygen",
                    ResourceLocation.fromNamespaceAndPath(CitadelCraft.MODID,"block/fluid/oxygen"),
                    ResourceLocation.fromNamespaceAndPath(CitadelCraft.MODID,"block/fluid/oxygen"))
            .register();

    private static final DispenseItemBehavior DEFAULT = new DefaultDispenseItemBehavior();
    private static final DispenseItemBehavior DISPENSE_FLUID = new DefaultDispenseItemBehavior(){
        @Override
        protected @NonNull ItemStack execute(BlockSource pSource, ItemStack pStack) {
            DispensibleContainerItem dispensibleContainerItem = (DispensibleContainerItem) pStack.getItem();
            BlockPos pos = pSource.pos().relative(pSource.state().getValue(DispenserBlock.FACING));
            Level level = pSource.level();
            if (dispensibleContainerItem.emptyContents(null, level, pos, null, pStack)) {
                return new ItemStack(Items.BUCKET);
            }
            return DEFAULT.dispense(pSource, pStack);
        }
    };
    private static void registerFluidDispenseBehavior(BucketItem bucket) {
        DispenserBlock.registerBehavior(bucket, DISPENSE_FLUID);
    }

    public static void register() {}
}
