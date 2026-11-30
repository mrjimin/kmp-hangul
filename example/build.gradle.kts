plugins {
    alias(libs.plugins.kotlinJvm)
    application
}

dependencies {
    implementation(project(":hangul"))
}

application {
    mainClass.set("MainKt")
}