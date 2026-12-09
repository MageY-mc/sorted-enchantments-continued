package cc.unilock.sortedenchantments.fabric;

import cc.unilock.sortedenchantments.SortedEnchantments;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;

public final class SortedEnchantmentsFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        SortedEnchantments.init(FabricLoader.getInstance().getConfigDir());
    }
}
