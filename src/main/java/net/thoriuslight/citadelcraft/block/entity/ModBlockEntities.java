package net.thoriuslight.citadelcraft.block.entity;

import com.mojang.datafixers.types.Type;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.thoriuslight.citadelcraft.CitadelCraft;
import net.thoriuslight.citadelcraft.block.ModBlocks;
import rbasamoyai.createbigcannons.munitions.big_cannon.FuzedBlockEntity;

import java.util.function.Supplier;

public class ModBlockEntities {
    private static DeferredHolder<BlockEntityType<?>, BlockEntityType<FuzedBlockEntity>> fuzedRef;

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, CitadelCraft.MODID);


    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<FuzedBlockEntity>> FUZED_BLOCK = BLOCK_ENTITIES.register("fuzed_block",  () -> BlockEntityType.Builder.of((pos, state) -> new FuzedBlockEntity((BlockEntityType)fuzedRef.get(), pos, state), new Block[]{(Block) ModBlocks.FRAGMENTATION_SHELL.get()}).build((Type)null));
    static {
        fuzedRef = FUZED_BLOCK;
    }
    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
