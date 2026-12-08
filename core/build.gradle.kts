plugins {
    `shadow-plugin`
}

project.group = "${rootProject.group}.core"

dependencies {
    compileOnlyApi(project(":api"))
}