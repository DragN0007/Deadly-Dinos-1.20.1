package com.dragn0007.deadlydinos.client;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.client.gui.MountScreen;
import com.dragn0007.deadlydinos.client.gui.SmallInvScreen;
import com.dragn0007.deadlydinos.client.gui.TinyInvScreen;
import com.dragn0007.deadlydinos.common.gui.DDDMenuTypes;
import com.dragn0007.deadlydinos.entities.EntityTypes;
import com.dragn0007.deadlydinos.entities.dinos.acrocanthosaurus.AcrocanthosaurusRender;
import com.dragn0007.deadlydinos.entities.dinos.acrocanthosaurus.anomaly.AnomalyAcrocanthosaurusRender;
import com.dragn0007.deadlydinos.entities.dinos.amargasaurus.AmargasaurusRender;
import com.dragn0007.deadlydinos.entities.dinos.anurognathus.AnurognathusRender;
import com.dragn0007.deadlydinos.entities.dinos.ceratosaurus.CeratosaurusRender;
import com.dragn0007.deadlydinos.entities.dinos.diplodocus.DiplodocusRender;
import com.dragn0007.deadlydinos.entities.dinos.eocarcharia.EocarchariaRender;
import com.dragn0007.deadlydinos.entities.dinos.euphoberia.EuphoberiaRender;
import com.dragn0007.deadlydinos.entities.dinos.giant_crop_snail.CropSnailRender;
import com.dragn0007.deadlydinos.entities.dinos.gryposaurus.GryposaurusRender;
import com.dragn0007.deadlydinos.entities.dinos.libanoculex.LibanoculexRender;
import com.dragn0007.deadlydinos.entities.dinos.meganeura.MeganeuraRender;
import com.dragn0007.deadlydinos.entities.dinos.megaraptor.MegaraptorRender;
import com.dragn0007.deadlydinos.entities.dinos.mei_long.MeiLongRender;
import com.dragn0007.deadlydinos.entities.dinos.olorotitan.OlorotitanRender;
import com.dragn0007.deadlydinos.entities.dinos.oviraptor.OviraptorRender;
import com.dragn0007.deadlydinos.entities.dinos.parasaurolophus.ParasaurolophusRender;
import com.dragn0007.deadlydinos.entities.dinos.spinosaurus.SpinosaurusRender;
import com.dragn0007.deadlydinos.entities.dinos.tarbosaurus.TarbosaurusRender;
import com.dragn0007.deadlydinos.entities.dinos.triceratops.TriceratopsRender;
import com.dragn0007.deadlydinos.entities.dinos.utahraptor.UtahraptorRender;
import com.dragn0007.deadlydinos.entities.dinos.velociraptor.VelociraptorRender;
import com.dragn0007.deadlydinos.entities.dinos.yutyrannus.YutyrannusRender;
import com.dragn0007.deadlydinos.entities.reins.ReinsTieRenderer;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;


@Mod.EventBusSubscriber(modid = DeadlyDinos.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class DDDClientEvent {

    @SubscribeEvent
    public static void clientSetupEvent(FMLClientSetupEvent event) {
        EntityRenderers.register(EntityTypes.ACROCANTHOSAURUS.get(), AcrocanthosaurusRender::new);
        EntityRenderers.register(EntityTypes.ANOMALOUS_ACROCANTHOSAURUS.get(), AnomalyAcrocanthosaurusRender::new);
        EntityRenderers.register(EntityTypes.EOCARCHARIA.get(), EocarchariaRender::new);
        EntityRenderers.register(EntityTypes.MEGARAPTOR.get(), MegaraptorRender::new);
        EntityRenderers.register(EntityTypes.UTAHRAPTOR.get(), UtahraptorRender::new);
        EntityRenderers.register(EntityTypes.VELOCIRAPTOR.get(), VelociraptorRender::new);
        EntityRenderers.register(EntityTypes.YUTYRANNUS.get(), YutyrannusRender::new);
        EntityRenderers.register(EntityTypes.PARASAUROLOPHUS.get(), ParasaurolophusRender::new);
        EntityRenderers.register(EntityTypes.TRICERATOPS.get(), TriceratopsRender::new);
        EntityRenderers.register(EntityTypes.OLOROTITAN.get(), OlorotitanRender::new);
        EntityRenderers.register(EntityTypes.MEI_LONG.get(), MeiLongRender::new);
        EntityRenderers.register(EntityTypes.CERATOSAURUS.get(), CeratosaurusRender::new);
        EntityRenderers.register(EntityTypes.GRYPOSAURUS.get(), GryposaurusRender::new);
        EntityRenderers.register(EntityTypes.OVIRAPTOR.get(), OviraptorRender::new);
        EntityRenderers.register(EntityTypes.CROP_SNAIL.get(), CropSnailRender::new);
        EntityRenderers.register(EntityTypes.TARBOSAURUS.get(), TarbosaurusRender::new);
        EntityRenderers.register(EntityTypes.DIPLODOCUS.get(), DiplodocusRender::new);
        EntityRenderers.register(EntityTypes.AMARGASAURUS.get(), AmargasaurusRender::new);
        EntityRenderers.register(EntityTypes.ANUROGNATHUS.get(), AnurognathusRender::new);
        EntityRenderers.register(EntityTypes.EUPHOBERIA.get(), EuphoberiaRender::new);
        EntityRenderers.register(EntityTypes.MEGANEURA.get(), MeganeuraRender::new);
        EntityRenderers.register(EntityTypes.LIBANOCULEX.get(), LibanoculexRender::new);
        EntityRenderers.register(EntityTypes.SPINOSAURUS.get(), SpinosaurusRender::new);

        EntityRenderers.register(EntityTypes.REINS_TIE.get(), ReinsTieRenderer::new);

        MenuScreens.register(DDDMenuTypes.MOUNT_MENU.get(), MountScreen::new);
        MenuScreens.register(DDDMenuTypes.SMALL_INV_MENU.get(), SmallInvScreen::new);
        MenuScreens.register(DDDMenuTypes.TINY_INV_MENU.get(), TinyInvScreen::new);
    }

    public static final KeyMapping MOUNT_SPEED_UP = new KeyMapping("key.deadlydinos.mount_speed_up", InputConstants.KEY_LCONTROL, "key.deadlydinos.categories.deadlydinos");
    public static final KeyMapping MOUNT_SLOW_DOWN = new KeyMapping("key.deadlydinos.mount_slow_down", InputConstants.KEY_LALT, "key.deadlydinos.categories.deadlydinos");
    public static final KeyMapping SWIM_UP = new KeyMapping("key.deadlydinos.swim_up", InputConstants.KEY_SPACE, "key.deadlydinos.categories.deadlydinos");
    public static final KeyMapping SWIM_DOWN = new KeyMapping("key.deadlydinos.swim_down", InputConstants.KEY_LCONTROL, "key.deadlydinos.categories.deadlydinos");

    @SubscribeEvent
    public static void registerKeyBindings(RegisterKeyMappingsEvent event) {
        KeyMapping[] keyMappings = {MOUNT_SPEED_UP, MOUNT_SLOW_DOWN, SWIM_UP, SWIM_DOWN};
        for (KeyMapping keyMapping : keyMappings) {
            event.register(keyMapping);
        }
    }
}