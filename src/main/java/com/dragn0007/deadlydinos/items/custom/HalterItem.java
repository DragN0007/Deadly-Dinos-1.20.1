package com.dragn0007.deadlydinos.items.custom;

import com.dragn0007.deadlydinos.entities.AbstractDinoMount;
import com.dragn0007.deadlydinos.items.DDDItems;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class HalterItem extends Item {
    public HalterItem(Properties properties) {super(properties);}

    public static boolean removeFrom(AbstractDinoMount mount) {
        if (mount.level().isClientSide || !mount.isHaltered()) return false;
        mount.setHaltered(false);
        mount.spawnAtLocation(DDDItems.DINO_HALTER.get());
        mount.playSound(SoundEvents.LEASH_KNOT_BREAK, 0.5f, 1f);
        return true;
    }

    @Override
    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {
        pTooltipComponents.add(Component.translatable("tooltip.deadlydinos.halter.tooltip").withStyle(ChatFormatting.GRAY));
    }
}
