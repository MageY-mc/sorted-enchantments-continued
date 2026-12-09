package cc.unilock.sortedenchantments.neoforge;

import cc.unilock.sortedenchantments.SortedEnchantments;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;

@Mod(SortedEnchantments.MOD_ID)
public final class SortedEnchantmentsNeoForge {
    public SortedEnchantmentsNeoForge() {
        SortedEnchantments.init(FMLPaths.CONFIGDIR.get());
    }
}
