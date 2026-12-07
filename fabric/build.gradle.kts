plugins {
    alias(libs.plugins.fabric.loom)

    `shadow-plugin`
}

configurations {
    resolvable("shade") {
        extendsFrom(shadow)
    }
}

repositories {
    maven("https://maven.fabricmc.net/")
}

dependencies {
    compileOnly(libs.fabric.loader)
    compileOnly(libs.fabric.api)

    minecraft(libs.minecraft)
}

tasks {
    shadowJar {
        configurations.set(emptyList())
    }
}