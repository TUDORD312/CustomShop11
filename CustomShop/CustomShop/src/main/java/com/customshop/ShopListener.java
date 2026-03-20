package com.customshop;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class ShopListener implements Listener {

    private final CustomShop plugin;

    // Preturile in piatra (buy) si in piatra (sell)
    // Format: {Material, costCumparare(piatra), pretVanzare(piatra)}
    private static final Object[][] MINERAL_PRICES = {
        {Material.COAL,        1,  1},
        {Material.IRON_INGOT,  8,  6},
        {Material.GOLD_INGOT,  16, 12},
        {Material.DIAMOND,     64, 48},
        {Material.EMERALD,     32, 24},
        {Material.LAPIS_LAZULI,4,  3},
        {Material.REDSTONE,    2,  1},
    };

    private static final Object[][] WOOD_PRICES = {
        {Material.OAK_LOG,      1, 1},
        {Material.BIRCH_LOG,    1, 1},
        {Material.SPRUCE_LOG,   1, 1},
        {Material.JUNGLE_LOG,   1, 1},
        {Material.ACACIA_LOG,   1, 1},
        {Material.DARK_OAK_LOG, 1, 1},
        {Material.MANGROVE_LOG, 1, 1},
    };

    private static final Object[][] BLOCK_PRICES = {
        {Material.STONE,      8,  6},
        {Material.COBBLESTONE,16, 12},
        {Material.DIRT,       32, 24},
        {Material.SAND,       16, 12},
        {Material.GRAVEL,     16, 12},
        {Material.GLASS,      1,  1},
        {Material.OBSIDIAN,   4,  3},
    };

    // Sloturile corespunzatoare preturilor de mai sus
    private static final int[] SHOP_SLOTS = {10, 11, 12, 13, 14, 15, 16};

    public ShopListener(CustomShop plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent e) {
        if (!(e.getWhoClicked() instanceof Player player)) return;

        String title = ChatColor.stripColor(e.getView().getTitle());
        e.setCancelled(true);

        if (title.equals("» Shop Principal")) {
            handleMainMenu(player, e.getSlot());
        } else if (title.equals("» Minerale")) {
            handleShop(player, e, MINERAL_PRICES, Material.STONE);
        } else if (title.equals("» Lemne")) {
            handleShop(player, e, WOOD_PRICES, Material.STONE);
        } else if (title.equals("» Blocuri")) {
            handleShop(player, e, BLOCK_PRICES, Material.IRON_INGOT);
        }
    }

    private void handleMainMenu(Player player, int slot) {
        switch (slot) {
            case 11 -> ShopGUI.openMinerals(player);
            case 13 -> ShopGUI.openWood(player);
            case 15 -> ShopGUI.openBlocks(player);
        }
    }

    private void handleShop(Player player, InventoryClickEvent e, Object[][] prices, Material currency) {
        int slot = e.getSlot();

        // Buton inapoi
        if (slot == 49) {
            ShopGUI.openMainMenu(player);
            return;
        }

        // Gaseste indexul in SHOP_SLOTS
        int index = -1;
        for (int i = 0; i < SHOP_SLOTS.length; i++) {
            if (SHOP_SLOTS[i] == slot) {
                index = i;
                break;
            }
        }
        if (index == -1) return;

        Material item = (Material) prices[index][0];
        int buyCost = (int) prices[index][1];
        int sellPrice = (int) prices[index][2];

        boolean isLeftClick = e.isLeftClick();
        boolean isRightClick = e.isRightClick();

        if (isLeftClick) {
            // Cumpara: plateste cu currency, primeste item
            if (player.getInventory().containsAtLeast(new ItemStack(currency), buyCost)) {
                player.getInventory().removeItem(new ItemStack(currency, buyCost));
                player.getInventory().addItem(new ItemStack(item, 1));
                player.sendMessage(ChatColor.GREEN + "Ai cumparat 1x " + item.name() + " pentru " + buyCost + "x " + currency.name());
            } else {
                player.sendMessage(ChatColor.RED + "Nu ai destul " + currency.name() + "! Ai nevoie de " + buyCost + "x");
            }
        } else if (isRightClick) {
            // Vinde: da item, primeste currency
            if (player.getInventory().containsAtLeast(new ItemStack(item), 1)) {
                player.getInventory().removeItem(new ItemStack(item, 1));
                player.getInventory().addItem(new ItemStack(currency, sellPrice));
                player.sendMessage(ChatColor.GOLD + "Ai vandut 1x " + item.name() + " pentru " + sellPrice + "x " + currency.name());
            } else {
                player.sendMessage(ChatColor.RED + "Nu ai " + item.name() + " in inventar!");
            }
        }
    }
}
