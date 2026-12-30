package com.dragn0007.deadlydinos;

import com.dragn0007.deadlydinos.blocks.DDDBlocks;
import com.dragn0007.deadlydinos.common.gui.DDDMenuTypes;
import com.dragn0007.deadlydinos.effects.DDDEffects;
import com.dragn0007.deadlydinos.entities.EntityTypes;
import com.dragn0007.deadlydinos.items.DDDItemGroup;
import com.dragn0007.deadlydinos.items.DDDItems;
import com.dragn0007.deadlydinos.util.DDDSoundEvents;
import com.dragn0007.deadlydinos.util.DeadlyDinosClientConfig;
import com.dragn0007.deadlydinos.util.DeadlyDinosCommonConfig;
import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import software.bernie.geckolib.GeckoLib;

@Mod(DeadlyDinos.MODID)
public class DeadlyDinos {
    public static final String MODID = "deadlydinos";
    public static final Logger LOGGER = LogUtils.getLogger();

    public DeadlyDinos() {
        IEventBus eventBus = FMLJavaModLoadingContext.get().getModEventBus();

        DDDItems.register(eventBus);
        DDDItemGroup.register(eventBus);
        DDDBlocks.register(eventBus);
        DDDMenuTypes.register(eventBus);
        DDDSoundEvents.register(eventBus);
        DDDEffects.register(eventBus);
        EntityTypes.ENTITY_TYPES.register(eventBus);

        GeckoLib.initialize();
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, DeadlyDinosClientConfig.SPEC, "deadly-dinos-client.toml");
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, DeadlyDinosCommonConfig.SPEC, "deadly-dinos-common.toml");

        MinecraftForge.EVENT_BUS.register(this);

        LOGGER.info("[DragN's Deadly Dinos] Registered DragN's Deadly Dinos!");
    }
}
