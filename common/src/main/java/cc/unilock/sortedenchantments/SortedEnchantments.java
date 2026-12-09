package cc.unilock.sortedenchantments;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.item.enchantment.Enchantment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.ref.WeakReference;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;

public final class SortedEnchantments {
    public static final String MOD_ID = "sortedenchantments";
    public static final Logger LOGGER = LoggerFactory.getLogger("SortedEnchantments");

    public static final ThreadLocal<Boolean> IS_STORED_ENCHANTMENTS = ThreadLocal.withInitial(() -> Boolean.FALSE);

    private static volatile SortedEnchantmentsConfig config = new SortedEnchantmentsConfig();
    private static WeakReference<HolderLookup.Provider> cachedRegistries = new WeakReference<>(null);
    private static volatile HolderSet<Enchantment> cachedSortedSet = null;

    private static final Comparator<Holder.Reference<Enchantment>> COMPARATOR = Comparator
            .<Holder.Reference<Enchantment>, Boolean>comparing(
                    ref -> config.sortCursesBelow && ref.is(EnchantmentTags.CURSE)
            )
            .thenComparing(ref -> ref.value().description().getString(), String.CASE_INSENSITIVE_ORDER);

    private SortedEnchantments() {
    }

    public static void init(Path configDir) {
        config = SortedEnchantmentsConfig.load(configDir.resolve("sorted_enchantments.json").toFile());
        cachedRegistries = new WeakReference<>(null);
        cachedSortedSet = null;
        LOGGER.info(
                "Sorted Enchantments loaded config: enable={}, enableBooks={}, sortCursesBelow={}",
                config.enable,
                config.enableBooks,
                config.sortCursesBelow
        );
    }

    public static SortedEnchantmentsConfig getConfig() {
        return config;
    }

    public static HolderSet<Enchantment> getSortedEnchantments(HolderLookup.Provider registries) {
        if (registries == null) {
            return null;
        }
        HolderSet<Enchantment> current = cachedSortedSet;
        if (current != null && cachedRegistries.get() == registries) {
            return current;
        }
        synchronized (SortedEnchantments.class) {
            if (cachedSortedSet != null && cachedRegistries.get() == registries) {
                return cachedSortedSet;
            }
            var lookupOpt = registries.lookup(Registries.ENCHANTMENT);
            if (lookupOpt.isEmpty()) {
                return null;
            }
            List<Holder.Reference<Enchantment>> sorted = lookupOpt.get()
                    .listElements()
                    .sorted(COMPARATOR)
                    .toList();
            HolderSet<Enchantment> result = HolderSet.direct(sorted);
            cachedRegistries = new WeakReference<>(registries);
            cachedSortedSet = result;
            return result;
        }
    }
}
