package com.dragn0007.deadlydinos.items.eggs;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

// fertilized egg for any dino
public class DinoEggItem extends Item {

    private final String tooltip;

    //tooltip: tamable, semi_tamable, or not_tamable
    public DinoEggItem(Properties properties, String tooltip) {
        super(properties);
        this.tooltip = tooltip;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.deadlydinos." + this.tooltip + ".tooltip").withStyle(ChatFormatting.GOLD));
    }
}
