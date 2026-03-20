package com.customshop;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Arrays;

public class ShopGUI {

    public static final String MAIN_TITLE = ChatColor.DARK_GREEN + "» Shop Principal";
    public static final String MINERALS_TITLE = ChatColor.GOLD + "» Minerale";
    public static final String WOOD_TITLE = ChatColor.GREEN + "» Lemne";
    public static final String BLOCKS_TITLE = ChatColor.GRAY + "» Blocuri";

    public static void openMainMenu(Player player) {
        Inventory inv = Bukkit.createInventory(null, 27, MAIN_TITLE);

        inv.setItem(11, makeItem(Material.DIAMOND, ChatColor.AQUA + "Minerale", ChatColor.GRAY + "Click pentru minerale"));
        inv.setItem(13, makeItem(Material.OAK_LOG, ChatColor.GREEN + "Lemne", ChatColor.GRAY + "Click pentru lemne"));
        inv.setItem(15, makeItem(Material.STONE, ChatColor.GRAY + "Blocuri", ChatColor.GRAY + "Click pentru blocuri"));

        player.openInventory(inv);
    }

    public static void openMinerals(Player player) {
        Inventory inv = Bukkit.createInventory(null, 54, MINERALS_TITLE);

        // Pret: cat costa in iteme (ex: 1 diamond = 64 coal)
        inv.setItem(10, makeShopItem(Material.COAL, "Carbune", "Pret: 1 carbune = 1 piatra", 1));
        inv.setItem(11, makeShopItem(Material.IRON_INGOT, "Fier", "Pret: 1 fier = 8 piatra", 1));
        inv.setItem(12, makeShopItem(Material.GOLD_INGOT, "Aur", "Pret: 1 aur = 16 piatra", 1));
        inv.setItem(13, makeShopItem(Material.DIAMOND, "Diamant", "Pret: 1 diamant = 64 piatra", 1));
        inv.setItem(14, makeShopItem(Material.EMERALD, "Smarald", "Pret: 1 smarald = 32 piatra", 1));
        inv.setItem(15, makeShopItem(Material.LAPIS_LAZULI, "Lapis", "Pret: 1 lapis = 4 piatra", 1));
        inv.setItem(16, makeShopItem(Material.REDSTONE, "Redstone", "Pret: 1 redstone = 2 piatra", 1));

        inv.setItem(49, makeItem(Material.ARROW, ChatColor.RED + "Inapoi", ChatColor.GRAY + "Inapoi la meniu"));
        player.openInventory(inv);
    }

    public static void openWood(Player player) {
        Inventory inv = Bukkit.createInventory(null, 54, WOOD_TITLE);

        inv.setItem(10, makeShopItem(Material.OAK_LOG, "Stejar", "Pret: 1 bustean = 1 piatra", 1));
        inv.setItem(11, makeShopItem(Material.BIRCH_LOG, "Mesteacan", "Pret: 1 bustean = 1 piatra", 1));
        inv.setItem(12, makeShopItem(Material.SPRUCE_LOG, "Molid", "Pret: 1 bustean = 1 piatra", 1));
        inv.setItem(13, makeShopItem(Material.JUNGLE_LOG, "Jungla", "Pret: 1 bustean = 1 piatra", 1));
        inv.setItem(14, makeShopItem(Material.ACACIA_LOG, "Salcam", "Pret: 1 bustean = 1 piatra", 1));
        inv.setItem(15, makeShopItem(Material.DARK_OAK_LOG, "Stejar Inchis", "Pret: 1 bustean = 1 piatra", 1));
        inv.setItem(16, makeShopItem(Material.MANGROVE_LOG, "Mangrove", "Pret: 1 bustean = 1 piatra", 1));

        inv.setItem(49, makeItem(Material.ARROW, ChatColor.RED + "Inapoi", ChatColor.GRAY + "Inapoi la meniu"));
        player.openInventory(inv);
    }

    public static void openBlocks(Player player) {
        Inventory inv = Bukkit.createInventory(null, 54, BLOCKS_TITLE);

        inv.setItem(10, makeShopItem(Material.STONE, "Piatra", "Pret: 8 piatra = 1 fier", 8));
        inv.setItem(11, makeShopItem(Material.COBBLESTONE, "Bolovani", "Pret: 16 bolovani = 1 fier", 16));
        inv.setItem(12, makeShopItem(Material.DIRT, "Pamant", "Pret: 32 pamant = 1 fier", 32));
        inv.setItem(13, makeShopItem(Material.SAND, "Nisip", "Pret: 16 nisip = 1 fier", 16));
        inv.setItem(14, makeShopItem(Material.GRAVEL, "Pietris", "Pret: 16 pietris = 1 fier", 16));
        inv.setItem(15, makeShopItem(Material.GLASS, "Sticla", "Pret: 1 sticla = 1 nisip", 1));
        inv.setItem(16, makeShopItem(Material.OBSIDIAN, "Obsidian", "Pret: 1 obsidian = 4 diamante", 1));

        inv.setItem(49, makeItem(Material.ARROW, ChatColor.RED + "Inapoi", ChatColor.GRAY + "Inapoi la meniu"));
        player.openInventory(inv);
    }

    public static ItemStack makeItem(Material mat, String name, String lore) {
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(name);
        meta.setLore(Arrays.asList(lore));
        item.setItemMeta(meta);
        return item;
    }

    public static ItemStack makeShopItem(Material mat, String name, String price, int amount) {
        ItemStack item = new ItemStack(mat, amount);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.YELLOW + name);
        meta.setLore(Arrays.asList(
            ChatColor.GRAY + price,
            "",
            ChatColor.GREEN + "Click stanga: Cumpara",
            ChatColor.RED + "Click dreapta: Vinde"
        ));
        item.setItemMeta(meta);
        return item;
    }
}
