package me.shahariar.bedrockbreaker;

import org.bukkit.plugin.java.JavaPlugin;

public final class BedrockBreaker extends JavaPlugin {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new BedrockListener(), this);
        getLogger().info("BedrockBreaker enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("BedrockBreaker disabled!");
    }
}
