package com.ryderbelserion.gradle.files;

import com.ryderbelserion.fusion.api.FusionProvider;
import com.ryderbelserion.fusion.api.enums.Level;

public class FileInstance {

    public static void log() {
        FusionProvider.api().log(true, Level.warn, "<green>Files module is enabled!");
    }
}