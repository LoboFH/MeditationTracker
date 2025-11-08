// 📍 Archivo: MainActivity.kt
package com.utng.meditationtracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.utng.meditationtracker.data.database.MeditationDatabase
import com.utng.meditationtracker.data.repository.MeditationRepository
import com.utng.meditationtracker.navigation.NavigationGraph
import com.utng.meditationtracker.ui.theme.MeditationTrackerTheme
import com.utng.meditationtracker.ui.viewmodel.MeditationViewModel
import com.utng.meditationtracker.ui.viewmodel.MeditationViewModelFactory

/**
 * MainActivity: El corazón de la aplicación Android
 *
 * Responsabilidades:
 * 1. Inicializar la base de datos
 * 2. Crear el repositorio
 * 3. Configurar el ViewModel
 * 4. Establecer el contenido de Compose
 */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Permite que el contenido use toda la pantalla
        enableEdgeToEdge()

        /**
         * Inicializar la base de datos (Singleton)
         * y el Repositorio
         */
        val database = MeditationDatabase.getDatabase(applicationContext)
        val repository = MeditationRepository(database.meditationDao())

        // setContent: Define la UI de Compose
        setContent {
            // Aplicar el tema
            MeditationTrackerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    /**
                     * Crear el ViewModel usando la Factory
                     * para inyectar el repositorio
                     */
                    val viewModel: MeditationViewModel = viewModel(
                        factory = MeditationViewModelFactory(repository)
                    )

                    /**
                     * Iniciar el sistema de navegación
                     */
                    NavigationGraph(viewModel = viewModel)
                }
            }
        }
    }
}