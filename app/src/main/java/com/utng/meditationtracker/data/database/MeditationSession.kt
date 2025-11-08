// 📍 Archivo: data/database/MeditationSession.kt
package com.utng.meditationtracker.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

/**
 * Entidad que representa una sesión de meditación [cite: 1]
 * @property id: Identificador único (como tu número de estudiante) [cite: 1]
 * @property type: Tipo de práctica (meditación, respiración, yoga) [cite: 1]
 * @property durationMinutes: Duración en minutos [cite: 1]
 * @property date: Fecha y hora de la sesión [cite: 1]
 * @property mood: Estado de ánimo después (1-5) [cite: 1]
 * @property notes: Notas personales opcionales [cite: 1]
 */
@Entity(tableName = "meditation_sessions")
data class MeditationSession(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val type: SessionType,
    val durationMinutes: Int,
    val date: Long = System.currentTimeMillis(), // Timestamp
    val mood: Int, // 1 (muy mal) a 5 (excelente)
    val notes: String = ""
)

/**
 * Tipos de sesiones disponibles [cite: 1]
 * Enum = lista fija de opciones (como días de la semana) [cite: 1]
 */
enum class SessionType {
    MEDITATION,      // Meditación guiada
    BREATHING,       // Ejercicios de respiración
    YOGA,            // Práctica de yoga
    JOURNALING,      // Escritura reflexiva
    GRATITUDE        // Práctica de gratitud
}