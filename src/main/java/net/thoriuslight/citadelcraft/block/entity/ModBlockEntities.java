package net.thoriuslight.citadelcraft.block.entity;

import com.mojang.datafixers.types.Type;
import com.simibubi.create.content.kinetics.base.ShaftVisual;
import com.tterrag.registrate.util.entry.BlockEntityEntry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.thoriuslight.citadelcraft.CitadelCraft;
import net.thoriuslight.citadelcraft.block.ModBlocks;
import net.thoriuslight.citadelcraft.machines.refrigator.RefrigatorBlockEntity;
import net.thoriuslight.citadelcraft.machines.refrigator.RefrigatorRenderer;
import net.thoriuslight.citadelcraft.machines.refrigator.RefrigatorVisual;
import rbasamoyai.createbigcannons.munitions.big_cannon.FuzedBlockEntity;

import java.util.function.Supplier;

import static net.thoriuslight.citadelcraft.CitadelCraft.REGISTRATE;

public class ModBlockEntities {
    private static DeferredHolder<BlockEntityType<?>, BlockEntityType<FuzedBlockEntity>> fuzedRef;

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, CitadelCraft.MODID);


    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<FuzedBlockEntity>> FUZED_BLOCK = BLOCK_ENTITIES.register("fuzed_block",  () -> BlockEntityType.Builder.of((pos, state) -> new FuzedBlockEntity((BlockEntityType)fuzedRef.get(), pos, state), new Block[]{(Block) ModBlocks.FRAGMENTATION_SHELL.get(), ModBlocks.CHARGED_MANA_SHELL.get()}).build((Type)null));
    static {
        fuzedRef = FUZED_BLOCK;
    }

    //public static final Supplier<BlockEntityType<RefrigatorBlockEntity>> REFRIGATOR_BE = BLOCK_ENTITIES.register("refrigator_be", () -> BlockEntityType.Builder.of(
     //       RefrigatorBlockEntity::new, ModBlocks.REFRIGATOR.get()).build(null)
    //);
    public static final BlockEntityEntry<RefrigatorBlockEntity> REFRIGATOR_BE = REGISTRATE.blockEntity("refrigator", RefrigatorBlockEntity::new)
            .visual(() -> RefrigatorVisual::new, false)
            .validBlocks(ModBlocks.REFRIGATOR)
            //.renderer(() -> RefrigatorRenderer::new)
            .register();

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
