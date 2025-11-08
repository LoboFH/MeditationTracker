// 📍 Archivo: build.gradle.kts (el de la RAÍZ del proyecto)

plugins {
    // Definimos las versiones de los plugins aquí
    id("com.android.application") version "8.4.0" apply false
    id("org.jetbrains.kotlin.android") version "1.9.20" apply false
    id("com.google.devtools.ksp") version "1.9.20-1.0.14" apply false
    // CAMBIO: El plugin de Compose NO se define aquí, se define en el de la app.
}