package com.customshop;

import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CustomShop extends JavaPlugin {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new ShopListener(this), this);
        getLogger().info("CustomShop pornit!");
    }

    @Override
    public void onDisable() {
        getLogger().info("CustomShop oprit!");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (cmd.getName().equalsIgnoreCase("shop")) {
            if (!(sender instanceof Player player)) {
                sender.sendMessage("Doar jucatorii pot folosi /shop!");
                return true;
            }
            ShopGUI.openMainMenu(player);
            return true;
        }
        return false;
    }
}
