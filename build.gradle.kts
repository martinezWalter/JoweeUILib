// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.compose.compiler)
    id("maven-publish")
}
version = providers.gradleProperty("version")
    .orElse("0.0.0-local")
    .get()