package net.thoriuslight.citadelcraft.block;

import com.simibubi.create.Create;
import com.simibubi.create.api.stress.BlockStressValues;
import com.simibubi.create.content.kinetics.mixer.MechanicalMixerBlock;
import com.simibubi.create.content.processing.AssemblyOperatorBlockItem;
import com.simibubi.create.foundation.data.AssetLookup;
import com.simibubi.create.foundation.data.SharedProperties;
import com.simibubi.create.infrastructure.config.CStress;
import com.tterrag.registrate.util.entry.BlockEntry;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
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
import net.thoriuslight.citadelcraft.machines.refrigator.RefrigatorBlock;
import net.thoriuslight.citadelcraft.munition.ChargedManaShellBlock;
import net.thoriuslight.citadelcraft.munition.FragmentationShellBlock;
import net.thoriuslight.citadelcraft.munition.SandShotBlock;

import java.util.function.Supplier;

import static com.simibubi.create.foundation.data.ModelGen.customItemModel;
import static com.simibubi.create.foundation.data.TagGen.axeOrPickaxe;
import static com.simibubi.create.foundation.data.TagGen.pickaxeOnly;
import static net.thoriuslight.citadelcraft.CitadelCraft.REGISTRATE;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(CitadelCraft.MODID);

    public static final DeferredBlock<Block> GRAVEL_SLAB = registerBlock("gravel_slab",
            ()-> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRAVEL)));
    public static final DeferredBlock<Block> SAND_SHOT = registerBlock("sand_shot",
            ()-> new SandShotBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOL).strength(0.8f).sound(SoundType.WOOL)));
    public static final DeferredBlock<Block> FRAGMENTATION_SHELL = registerBlock("frag_shell",
            ()-> new FragmentationShellBlock(BlockBehaviour.Properties.of().strength(2.0F, 3.0F).sound(SoundType.NETHERITE_BLOCK).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> CHARGED_MANA_BOMB = registerBlock("charged_mana_bomb",
            ()-> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.TNT)));
    public static final DeferredBlock<ChargedManaShellBlock> CHARGED_MANA_SHELL = registerBlock("charged_mana_shell",
            ()-> new ChargedManaShellBlock(BlockBehaviour.Properties.of().strength(2.0F, 3.0F).sound(SoundType.NETHERITE_BLOCK).requiresCorrectToolForDrops()));

    public static final PartialModel MINI_FAN = block("mini_fan");

    //public static final DeferredBlock<Block> REFRIGATOR = registerBlock("refrigator",
    //        ()-> new RefrigatorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)));

    public static final BlockEntry<RefrigatorBlock> REFRIGATOR =
            REGISTRATE.block("refrigator", RefrigatorBlock::new)
                    .initialProperties(SharedProperties::copperMetal)
                    .properties(p -> p.noOcclusion()
                            .mapColor(MapColor.COLOR_ORANGE))
                    .transform(pickaxeOnly())
                    .blockstate((c, p) -> p.simpleBlock(c.getEntry(), AssetLookup.partialBaseModel(c, p)))
                    .onRegister(b -> BlockStressValues.IMPACTS.register(b, () -> 8))
                    .simpleItem()
                    .register();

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

    private static PartialModel block(String path) {
        return PartialModel.of(ResourceLocation.fromNamespaceAndPath(CitadelCraft.MODID, ("block/" + path)));
    }
}
