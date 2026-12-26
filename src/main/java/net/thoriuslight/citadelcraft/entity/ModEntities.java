package net.thoriuslight.citadelcraft.entity;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.thoriuslight.citadelcraft.CitadelCraft;
import net.thoriuslight.citadelcraft.munition.ChargedManaProjectile;
import net.thoriuslight.citadelcraft.munition.FragmentationShellProjectile;
import net.thoriuslight.citadelcraft.munition.SandShotProjectile;
import rbasamoyai.createbigcannons.index.CBCMunitionPropertiesHandlers;
import rbasamoyai.createbigcannons.munitions.config.MunitionPropertiesHandler;

import java.util.function.Supplier;


public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, CitadelCraft.MODID);

    public static final Supplier<EntityType<SandShotProjectile>> SAND_SHOT = ENTITY_TYPES.register("sand_shot",
            () -> EntityType.Builder.of(SandShotProjectile::new, MobCategory.MISC)
            .sized(0.8f, 0.8f).fireImmune().clientTrackingRange(16)
            .build("sand_shot"));

    public static final Supplier<EntityType<FragmentationShellProjectile>> FRAG_SHELL = ENTITY_TYPES.register("frag_shell",
            () -> EntityType.Builder.of(FragmentationShellProjectile::new, MobCategory.MISC)
                    .sized(0.8f, 0.8f).fireImmune().clientTrackingRange(16)
                    .build("frag_shell"));

    public static final Supplier<EntityType<ChargedManaProjectile>> CHARGED_MANA_SHELL = ENTITY_TYPES.register("charged_mana_shell",
            () -> EntityType.Builder.of(ChargedManaProjectile::new, MobCategory.MISC)
                    .sized(0.8f, 0.8f).fireImmune().clientTrackingRange(16)
                    .build("charged_mana_shell"));

/*    public static final Supplier<EntityType<PrimedChargedManaBomb>> PRIMED_MANA_BOMB = ENTITY_TYPES.register("primed_mana_bomb",
            () -> EntityType.Builder.<PrimedChargedManaBomb>of(PrimedChargedManaBomb::new, MobCategory.MISC)
                    .fireImmune().sized(0.98F, 0.98F).eyeHeight(0.15F).clientTrackingRange(10).updateInterval(10)
            .build("primed_mana_shell"));*/

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
    public static void registerHandlers() {
        MunitionPropertiesHandler.registerProjectileHandler((EntityType)ModEntities.SAND_SHOT.get(), CBCMunitionPropertiesHandlers.MORTAR_STONE);
        MunitionPropertiesHandler.registerProjectileHandler((EntityType)ModEntities.FRAG_SHELL.get(), CBCMunitionPropertiesHandlers.COMMON_SHELL_BIG_CANNON_PROJECTILE);
        MunitionPropertiesHandler.registerProjectileHandler((EntityType)ModEntities.CHARGED_MANA_SHELL.get(), CBCMunitionPropertiesHandlers.COMMON_SHELL_BIG_CANNON_PROJECTILE);
    }
}
