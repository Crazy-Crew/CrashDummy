package com.ryderbelserion.gradle.paper;

import com.ryderbelserion.fusion.api.enums.Level;
import com.ryderbelserion.fusion.paper.FusionPaper;
import com.ryderbelserion.gradle.core.CoreInstance;
import com.ryderbelserion.laser.core.objects.keys.LaserKey;
import org.bukkit.plugin.java.JavaPlugin;

public class CrashDummy extends JavaPlugin {

    private FusionPaper fusion;

    @Override
    public void onEnable() {
        this.fusion = new FusionPaper(this);
        this.fusion.init();

        this.fusion.log(true, Level.warn, "<green>The plugin is enabled!");

        this.fusion.log(true, Level.warn, "<gold>Laser Key: %s", LaserKey.of("reload").name());

        CoreInstance.log();
    }

    @Override
    public void onDisable() {
        if (this.fusion == null) {
            return;
        }

        this.fusion.log(true, Level.warn, "<red>The plugin is disabled!");
    }
}