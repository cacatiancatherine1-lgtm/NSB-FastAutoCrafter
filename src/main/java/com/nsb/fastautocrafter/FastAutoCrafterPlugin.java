
package com.nsb.fastautocrafter;

import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.CrafterCraftEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public final class FastAutoCrafterPlugin
        extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager()
                .registerEvents(this, this);

        getLogger().info("NSB-FastAutoCrafter enabled!");
    }

    @EventHandler
    public void onCrafterCraft(CrafterCraftEvent event) {
        ItemStack result = event.getResult().clone();

        if (result.getType() == Material.AIR) {
            return;
        }

        if (result.getMaxStackSize() < 16) {
            return;
        }

        result.setAmount(16);
        event.setResult(result);
    }
}

