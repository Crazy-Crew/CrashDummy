package com.ryderbelserion.gradle.api;

import com.ryderbelserion.fusion.api.FusionProvider;
import com.ryderbelserion.fusion.api.enums.Level;
import com.ryderbelserion.gradle.discord.CrashDummy;

public class ApiInstance {

    public static void log() {
        CrashDummy.log();

        FusionProvider.api().log(true, Level.warn, "<green>Api Module is ready!");
    }
}