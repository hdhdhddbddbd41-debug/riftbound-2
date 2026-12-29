package me.riftborn;

import java.util.List;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public class Items {
    private final NamespacedKey type;
    private final NamespacedKey recipe;
    private final NamespacedKey upgradeRecipe;
    private final java.util.Map<String, NamespacedKey> weaponRecipes = new java.util.LinkedHashMap<>();

    public Items(RiftbornPlugin plugin) {
        type = new NamespacedKey(plugin, "item");
        recipe = new NamespacedKey(plugin, "reroll_core");
        upgradeRecipe = new NamespacedKey(plugin, "rift_upgrader");
        for (String id : List.of("void_reaver", "bloodfang", "stormbreaker", "soul_harvester")) {
            weaponRecipes.put(id, new NamespacedKey(plugin, "weapon_" + id));
        }
    }

    public ItemStack shard() {
        return make(Material.ECHO_SHARD, "shard", "Rift Shard", NamedTextColor.LIGHT_PURPLE,
                "Right-click to absorb");
    }

    public ItemStack core() {
        return make(Material.HEART_OF_THE_SEA, "core", "Rift Reroller", NamedTextColor.AQUA,
                "Right-click for a new Rift");
    }

    public ItemStack upgrader() {
        return make(Material.NETHER_STAR, "upgrader", "Rift Upgrader", NamedTextColor.GOLD,
                "Right-click to upgrade your Rift to Tier II");
    }

    public ItemStack weapon(String id) {
        return switch (id) {
            case "void_reaver" -> make(Material.NETHERITE_SWORD, "weapon_" + id, "Void Reaver", NamedTextColor.DARK_PURPLE,
                    "Right-click: Rift dash and void burst", "A custom Riftborn weapon");
            case "bloodfang" -> make(Material.NETHERITE_SWORD, "weapon_" + id, "Bloodfang", NamedTextColor.DARK_RED,
                    "Right-click: Blood lunge and lifesteal", "A custom Riftborn weapon");
            case "stormbreaker" -> make(Material.NETHERITE_AXE, "weapon_" + id, "Stormbreaker", NamedTextColor.YELLOW,
                    "Right-click: Lightning slam", "A custom Riftborn weapon");
            case "soul_harvester" -> make(Material.NETHERITE_HOE, "weapon_" + id, "Soul Harvester", NamedTextColor.AQUA,
                    "Right-click: Reap nearby souls", "A custom Riftborn weapon");
            default -> make(Material.BARRIER, "unknown", "Unknown Weapon", NamedTextColor.RED, "Invalid weapon");
        };
    }

    public void discover(Player p) {
        p.discoverRecipe(recipe);
        p.discoverRecipe(upgradeRecipe);
        for (NamespacedKey key : weaponRecipes.values()) p.discoverRecipe(key);
    }

    private ItemStack make(Material m, String id, String name, NamedTextColor color, String... hints) {
        ItemStack item = new ItemStack(m);
        ItemMeta meta = item.getItemMeta();
        meta.displayName(Component.text(name, color).decoration(TextDecoration.ITALIC, false));
        meta.lore(java.util.Arrays.stream(hints).map(hint -> Component.text(hint, NamedTextColor.GRAY)).toList());
        meta.setEnchantmentGlintOverride(true);
        meta.getPersistentDataContainer().set(type, PersistentDataType.STRING, id);
        item.setItemMeta(meta);
        return item;
    }

    public String idOf(ItemStack item) {
        if (item == null || !item.hasItemMeta()) return null;
        return item.getItemMeta().getPersistentDataContainer().get(type, PersistentDataType.STRING);
    }

    public void registerRecipe() {
        Bukkit.removeRecipe(recipe);
        Bukkit.removeRecipe(upgradeRecipe);
        for (NamespacedKey key : weaponRecipes.values()) Bukkit.removeRecipe(key);

        // Reroller: four Echo Shards, four Netherite Ingots and an End Crystal.
        ShapedRecipe r = new ShapedRecipe(recipe, core());
        r.shape("ENE", "NCN", "ENE");
        r.setIngredient('E', Material.ECHO_SHARD);
        r.setIngredient('N', Material.NETHERITE_INGOT);
        r.setIngredient('C', Material.END_CRYSTAL);
        Bukkit.addRecipe(r);

        // Upgrader: four Netherite Blocks, four Echo Shards and a Nether Star.
        ShapedRecipe u = new ShapedRecipe(upgradeRecipe, upgrader());
        u.shape("NEN", "ESE", "NEN");
        u.setIngredient('N', Material.NETHERITE_BLOCK);
        u.setIngredient('E', Material.ECHO_SHARD);
        u.setIngredient('S', Material.NETHER_STAR);
        Bukkit.addRecipe(u);

        // Every weapon has a separate, expensive recipe.
        addWeaponRecipe("void_reaver", new String[]{"ANA", "ECR", "ANA"},
                'A', Material.ANCIENT_DEBRIS, 'N', Material.NETHERITE_INGOT,
                'E', Material.ECHO_SHARD, 'C', Material.END_CRYSTAL, 'R', Material.RESPAWN_ANCHOR);
        addWeaponRecipe("bloodfang", new String[]{"BNA", "HSH", "ANB"},
                'B', Material.BEACON, 'N', Material.NETHERITE_INGOT,
                'A', Material.ANCIENT_DEBRIS, 'H', Material.HEART_OF_THE_SEA, 'S', Material.NETHER_STAR);
        addWeaponRecipe("stormbreaker", new String[]{"LNL", "CEC", "ANA"},
                'L', Material.LIGHTNING_ROD, 'N', Material.NETHERITE_BLOCK,
                'C', Material.END_CRYSTAL, 'E', Material.ECHO_SHARD, 'A', Material.ANCIENT_DEBRIS);
        addWeaponRecipe("soul_harvester", new String[]{"WAW", "ENE", "ASA"},
                'W', Material.WITHER_SKELETON_SKULL, 'A', Material.ANCIENT_DEBRIS,
                'E', Material.ECHO_SHARD, 'N', Material.NETHERITE_INGOT, 'S', Material.NETHER_STAR);
    }

    private void addWeaponRecipe(String id, String[] shape, Object... ingredients) {
        ShapedRecipe r = new ShapedRecipe(weaponRecipes.get(id), weapon(id));
        r.shape(shape);
        for (int i = 0; i < ingredients.length; i += 2) {
            r.setIngredient((Character) ingredients[i], (Material) ingredients[i + 1]);
        }
        Bukkit.addRecipe(r);
    }

    public java.util.Map<String, NamespacedKey> weaponRecipes() {
        return java.util.Collections.unmodifiableMap(weaponRecipes);
    }
}
