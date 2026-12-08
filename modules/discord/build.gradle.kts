plugins {
    `shadow-plugin`
}

project.group = "${rootProject.group}.discord"

dependencies {
    api(project(":crashdummy-files"))
    api(libs.laser.core)
}