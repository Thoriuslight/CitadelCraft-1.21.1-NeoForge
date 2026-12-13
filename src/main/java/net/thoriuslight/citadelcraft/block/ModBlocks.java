package net.thoriuslight.citadelcraft.block;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.thoriuslight.citadelcraft.CitadelCraft;
import net.thoriuslight.citadelcraft.item.ModItems;
import net.thoriuslight.citadelcraft.munition.FragmentationShellBlock;
import net.thoriuslight.citadelcraft.munition.SandShotBlock;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(CitadelCraft.MODID);

    public static final DeferredBlock<Block> GRAVEL_SLAB = registerBlock("gravel_slab",
            ()-> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRAVEL)));
    public static final DeferredBlock<Block> SAND_SHOT = registerBlock("sand_shot",
            ()-> new SandShotBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOL).strength(0.8f).sound(SoundType.WOOL)));
    public static final DeferredBlock<Block> FRAGMENTATION_SHELL = registerBlock("frag_shell",
            ()-> new FragmentationShellBlock(BlockBehaviour.Properties.of().strength(2.0F, 3.0F).sound(SoundType.NETHERITE_BLOCK).requiresCorrectToolForDrops()));

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }
}
