plugins {
    `paper-plugin`
}

project.group = "${rootProject.group}.paper"

dependencies {
    compileOnly(project(":core"))
}