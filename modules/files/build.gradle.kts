plugins {
    `shadow-plugin`
}

project.group = "${rootProject.group}.files"

dependencies {
    implementation(project(":crashdummy-watcher"))
}