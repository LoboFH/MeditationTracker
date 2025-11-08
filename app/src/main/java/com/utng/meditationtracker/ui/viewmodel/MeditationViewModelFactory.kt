// 📍 Archivo: ui/viewmodel/MeditationViewModelFactory.kt
package com.utng.meditationtracker.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.utng.meditationtracker.data.repository.MeditationRepository

/**
 * Factory para crear ViewModels con parámetros
 *
 * ¿Por qué necesitamos esto?
 * - ViewModel normalmente se crea sin parámetros
 * - Nuestro ViewModel necesita el repositorio
 * - Factory permite inyectar dependencias
 */
class MeditationViewModelFactory(
    private val repository: MeditationRepository
) : ViewModelProvider.Factory {

    /**
     * create: Método que Android llama para crear el ViewModel
     */
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MeditationViewModel::class.java)) {
            return MeditationViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}