package com.ryderbelserion.gradle.paper;

import com.ryderbelserion.gradle.core.CoreInstance;
import com.ryderbelserion.laser.core.objects.keys.LaserKey;
import org.bukkit.plugin.java.JavaPlugin;
import org.spongepowered.configurate.CommentedConfigurationNode;

public class GradleTemplate extends JavaPlugin {

    @Override
    public void onEnable() {
        getComponentLogger().warn("The plugin has enabled.");

        getComponentLogger().warn("Key: {}", LaserKey.of("testing123"));

        final CommentedConfigurationNode node = null;

        CoreInstance.log();
    }

    @Override
    public void onDisable() {
        getComponentLogger().warn("The plugin has disabled.");
    }
}