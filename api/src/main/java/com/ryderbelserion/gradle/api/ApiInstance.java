package com.ryderbelserion.gradle.api;

import com.ryderbelserion.gradle.discord.CrashDummy;
import org.spongepowered.configurate.CommentedConfigurationNode;

public class ApiInstance {

    public static void log() {
        CrashDummy.log();

        final CommentedConfigurationNode node = null;
    }
}