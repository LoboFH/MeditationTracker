// 📍 Archivo: build.gradle.kts (el de la carpeta "app")

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.devtools.ksp")
}

android {
    namespace = "com.utng.meditationtracker"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.utng.meditationtracker"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        compose = true // Activamos Jetpack Compose
    }

    // Este es el bloque que funciona con Kotlin 1.9.20
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.4"
    }

    // Volvemos a Java 1.8
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {
    // Compose - La base de nuestra UI moderna
    val composeBom = platform("androidx.compose:compose-bom:2024.02.00")
    implementation(composeBom)
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.ui:ui-tooling-preview")
    debugImplementation("androidx.compose.ui:ui-tooling")
    implementation("androidx.compose.material:material-icons-extended-android:1.6.8")

    // Room - Nuestra base de datos local
    val roomVersion = "2.6.1"
    implementation("androidx.room:room-runtime:$roomVersion")
    implementation("androidx.room:room-ktx:$roomVersion")
    ksp("androidx.room:room-compiler:$roomVersion")

    // ViewModel - Para manejar la lógica de negocio
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.7.0")

    // Gráficos - Para nuestros charts hermosos
    implementation("com.github.PhilJay:MPAndroidChart:v3.1.0")

    // Navegación
    implementation("androidx.navigation:navigation-compose:2.7.6")

    // Coroutines - Para operaciones asíncronas
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

    // --- Dependencias estándar que ya estaban ---
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
    implementation("androidx.activity:activity-compose:1.8.2")
}