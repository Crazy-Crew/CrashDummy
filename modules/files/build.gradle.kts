plugins {
    `shadow-plugin`
}

project.group = "${rootProject.group}.files"

dependencies {
    api(project(":crashdummy-watcher"))
}