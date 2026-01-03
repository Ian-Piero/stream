pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()

        // ✅ Sintaxis Kotlin correcta
        maven(url = "https://jitpack.io")
    }
}

rootProject.name = "VideoTransmision"
include(":app")
