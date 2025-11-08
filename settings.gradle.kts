// 📍 Archivo: settings.gradle.kts (el de la RAÍZ del proyecto)

pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal() // Esta línea es la que encuentra KSP
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") } // Para MPAndroidChart
    }
}
rootProject.name = "MeditationTracker"
include(":app")