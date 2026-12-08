plugins {
    `shadow-plugin`
}

project.group = "${rootProject.group}"

dependencies {
    implementation(libs.configurate.yaml)
}

tasks {
    shadowJar {
        relocate("org.spongepowered", "${project.group}.internal.configurate")
    }
}

configurations.apiElements {
    outgoing.artifacts.clear()

    outgoing.artifact(tasks.shadowJar)
}

configurations.runtimeElements {
    outgoing.artifacts.clear()

    outgoing.artifact(tasks.shadowJar)

    setExtendsFrom(emptySet())
}