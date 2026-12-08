plugins {
    `paper-plugin`
}

project.group = "${rootProject.group}.paper"

dependencies {
    implementation(libs.fusion.paper)

    compileOnly(project(":core"))
}