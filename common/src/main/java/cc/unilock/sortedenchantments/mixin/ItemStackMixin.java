package cc.unilock.sortedenchantments.mixin;

import cc.unilock.sortedenchantments.SortedEnchantments;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.function.Consumer;

@Mixin(ItemStack.class)
public final class ItemStackMixin {
    @WrapOperation(
            method = "addToTooltip(Lnet/minecraft/core/component/DataComponentType;Lnet/minecraft/world/item/component/TooltipProvider$Getter;Lnet/minecraft/world/item/Item$TooltipContext;Lnet/minecraft/world/item/component/TooltipDisplay;Ljava/util/function/Consumer;Lnet/minecraft/world/item/TooltipFlag;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/component/TooltipProvider;addToTooltip(Lnet/minecraft/world/item/Item$TooltipContext;Ljava/util/function/Consumer;Lnet/minecraft/world/item/TooltipFlag;Lnet/minecraft/core/component/DataComponentGetter;)V"
            )
    )
    private void sortedEnchantments$trackStoredEnchantments(
            TooltipProvider instance,
            Item.TooltipContext context,
            Consumer<Component> consumer,
            TooltipFlag flag,
            DataComponentGetter components,
            Operation<Void> original,
            @Local(argsOnly = true) DataComponentType<?> type
    ) {
        boolean isStored = DataComponents.STORED_ENCHANTMENTS.equals(type);
        if (isStored) {
            SortedEnchantments.IS_STORED_ENCHANTMENTS.set(Boolean.TRUE);
        }
        try {
            original.call(instance, context, consumer, flag, components);
        } finally {
            if (isStored) {
                SortedEnchantments.IS_STORED_ENCHANTMENTS.remove();
            }
        }
    }
}
