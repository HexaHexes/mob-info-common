pluginManagement {
    repositories {
        gradlePluginPortal()
        maven("https://maven.minecraftforge.net")
        maven("https://maven.neoforged.net/releases")
        // Loom (the fabric toolchain) publishes its plugin markers here.
        maven("https://maven.fabricmc.net/")
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
    // 0.10.x requires a Java 25 Gradle daemon; 0.9.8 is the latest line that
    // runs on this repo's Java 21 (both need Gradle 9+, which the forge
    // target's move to ModDevGradle LegacyForge enables).
    id("dev.kikugie.stonecutter") version "0.9.8"
}

stonecutter {
    create(rootProject) {
        // Node name "<mc>-<loader>"; the version used by version predicates is
        // the Minecraft version alone. Each node builds through its own
        // loader-native script (the split-buildscript shape).
        version("1.21.1-neoforge", "1.21.1").buildscript = "build.neoforge.gradle"
        version("1.20.1-forge", "1.20.1").buildscript = "build.forge.gradle"
        version("1.21.1-fabric", "1.21.1").buildscript = "build.fabric.gradle"
        version("1.20.1-fabric", "1.20.1").buildscript = "build.fabric.gradle"
        vcsVersion = "1.21.1-neoforge"
    }
}

rootProject.name = "mob_info_common"
