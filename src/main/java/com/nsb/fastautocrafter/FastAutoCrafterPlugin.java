
package com.nsb.fastautocrafter;

import org.bukkit.plugin.java.JavaPlugin;

public final class FastAutoCrafterPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("NSB-FastAutoCrafter enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("NSB-FastAutoCrafter disabled!");
    }
}
