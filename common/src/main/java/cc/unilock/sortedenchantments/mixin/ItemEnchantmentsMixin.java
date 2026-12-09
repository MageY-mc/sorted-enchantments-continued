package cc.unilock.sortedenchantments.mixin;

import cc.unilock.sortedenchantments.SortedEnchantments;
import cc.unilock.sortedenchantments.SortedEnchantmentsConfig;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemEnchantments.class)
public final class ItemEnchantmentsMixin {
    @WrapOperation(
            method = "addToTooltip",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/enchantment/ItemEnchantments;getTagOrEmpty(Lnet/minecraft/core/HolderLookup$Provider;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/tags/TagKey;)Lnet/minecraft/core/HolderSet;"
            )
    )
    private HolderSet<Enchantment> sortedEnchantments$sortOrder(
            HolderLookup.Provider registries,
            ResourceKey<Registry<Enchantment>> registryKey,
            TagKey<Enchantment> tag,
            Operation<HolderSet<Enchantment>> original
    ) {
        SortedEnchantmentsConfig cfg = SortedEnchantments.getConfig();
        boolean isBook = Boolean.TRUE.equals(SortedEnchantments.IS_STORED_ENCHANTMENTS.get());
        boolean enabled = isBook ? cfg.enableBooks : cfg.enable;
        if (enabled && registries != null) {
            HolderSet<Enchantment> sorted = SortedEnchantments.getSortedEnchantments(registries);
            if (sorted != null) {
                return sorted;
            }
        }
        return original.call(registries, registryKey, tag);
    }
}
