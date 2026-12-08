plugins {
    `shadow-plugin`
}

project.group = "${rootProject.group}"

dependencies {
    implementation(libs.configurate.yaml)

    compileOnlyApi(libs.fusion.core)
}

tasks {
    shadowJar {
        relocate("org.spongepowered", "${project.group}.internal.configurate")
    }
}