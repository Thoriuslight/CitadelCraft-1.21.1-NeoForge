package net.thoriuslight.citadelcraft;

import com.simibubi.create.foundation.data.CreateRegistrate;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.FallingBlockRenderer;
import net.minecraft.client.renderer.entity.TntRenderer;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.thoriuslight.citadelcraft.block.ModBlocks;
import net.thoriuslight.citadelcraft.block.entity.ModBlockEntities;
import net.thoriuslight.citadelcraft.entity.ModEntities;
import net.thoriuslight.citadelcraft.fluid.ModFluids;
import net.thoriuslight.citadelcraft.item.ModCreativeModeTabs;
import net.thoriuslight.citadelcraft.item.ModItems;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import rbasamoyai.createbigcannons.munitions.big_cannon.BigCannonProjectileRenderer;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(CitadelCraft.MODID)
public class CitadelCraft {
    public static final String MODID = "citadelcraft";
    public static final CreateRegistrate REGISTRATE = CreateRegistrate.create("citadelcraft");
    public static final Logger LOGGER = LogUtils.getLogger();
    public CitadelCraft(IEventBus modEventBus, ModContainer modContainer) {
        // Register ourselves for server and other game events we are interested in.
        NeoForge.EVENT_BUS.register(this);
        REGISTRATE.defaultCreativeTab((ResourceKey<CreativeModeTab>) null);
        REGISTRATE.registerEventListeners(modEventBus);
        ModCreativeModeTabs.register(modEventBus);

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModEntities.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModFluids.register();
        ModRecipes.register(modEventBus);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);

        modEventBus.addListener(this::commonSetup);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(ModEntities::registerHandlers);
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }

    @EventBusSubscriber(modid = MODID, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event){
            EntityRenderers.register(ModEntities.SAND_SHOT.get(), BigCannonProjectileRenderer::new);
            EntityRenderers.register(ModEntities.FRAG_SHELL.get(), BigCannonProjectileRenderer::new);
            EntityRenderers.register(ModEntities.CHARGED_MANA_SHELL.get(), BigCannonProjectileRenderer::new);

           // EntityRenderers.register(ModEntities.PRIMED_MANA_BOMB.get(), TntRenderer::new);
        }
    }
    public static ResourceLocation rl(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
}
