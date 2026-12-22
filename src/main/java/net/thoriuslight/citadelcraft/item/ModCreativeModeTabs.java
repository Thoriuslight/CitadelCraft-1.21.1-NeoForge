package net.thoriuslight.citadelcraft.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.thoriuslight.citadelcraft.CitadelCraft;
import net.thoriuslight.citadelcraft.block.ModBlocks;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CitadelCraft.MODID);

    public static final Supplier<CreativeModeTab> CITADEL_CRAFT = CREATIVE_MODE_TAB.register("combine_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModBlocks.FRAGMENTATION_SHELL.asItem()))
                    .title(Component.translatable("creativetab.citadelcraft.combine"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.GRAVEL_SLAB);
                        output.accept(ModBlocks.SAND_SHOT);
                        output.accept(ModBlocks.FRAGMENTATION_SHELL);
                        output.accept(ModBlocks.CHARGED_MANA_BOMB);
                        output.accept(ModBlocks.CHARGED_MANA_SHELL);
                        output.accept(ModBlocks.REFRIGATOR.asItem());
                        output.accept(ModItems.ENCHANTED_SILVER_DUST);
                        output.accept(ModItems.STABILISED_SILVER_DUST);
                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
