package com.dragn0007.deadlydinos.compat.jade.taming;

import com.dragn0007.deadlydinos.DeadlyDinos;
import com.dragn0007.deadlydinos.entities.AbstractDinoMount;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.IEntityComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public class MountDinoTamingMeterTooltip implements IEntityComponentProvider {
    public MountDinoTamingMeterTooltip() {}

    @Override
    public void appendTooltip(ITooltip tooltip, EntityAccessor entityAccessor, IPluginConfig iPluginConfig) {
        AbstractDinoMount animal = (AbstractDinoMount)entityAccessor.getEntity();
        if (animal.getTameMeter() >= 1 && !animal.isTamed())
            tooltip.add(Component.translatable("tooltip.deadlydinos.jade.taming.tooltip" + animal.getTameMeter() + "%"));
    }

    @Override
    public ResourceLocation getUid() {return new ResourceLocation(DeadlyDinos.MODID, "ddd_tooltips");}
}
