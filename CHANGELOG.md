# Changelog

## 2.1.0+26.3
- Unofficial community continuation ported to **Minecraft 26.3** (Java 25, unobfuscated) for **Fabric** and **NeoForge**.
- Removed external runtime dependencies (standalone—no Fabric API or Kaleido required!).
- Updated `ItemStack` and `ItemEnchantments` tooltip mixins to Minecraft 26.3's `TooltipDisplay` and `DataComponentGetter` APIs with thread-safe `ThreadLocal` stored-enchantment tracking.
- Lazily computes and caches sorted enchantment order per registry instance (`config/sorted_enchantments.json`: `enable`, `enableBooks`, `sortCursesBelow`).
