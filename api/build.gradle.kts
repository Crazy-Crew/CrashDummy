plugins {
    `shadow-plugin`
}

project.group = "${rootProject.group}.api"

dependencies {
    compileOnlyApi(project(":crashdummy-discord"))
}