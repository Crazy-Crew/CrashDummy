package com.ryderbelserion.gradle.core;

import com.ryderbelserion.gradle.api.ApiInstance;
import org.spongepowered.configurate.CommentedConfigurationNode;

public class CoreInstance {

    public static void log() {
        ApiInstance.log();

        final CommentedConfigurationNode node = null;
    }
}