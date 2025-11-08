// 📍 Archivo: data/database/MeditationDao.kt
package com.utng.meditationtracker.data.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow

/**
 * DAO: Define TODAS las operaciones con la base de datos [cite: 8]
 * Es como el menú de un restaurante: lista todo lo que puedes pedir [cite: 8]
 */
@Dao
interface MeditationDao {

    /**
     * Insertar una nueva sesión [cite: 8]
     * @return el ID de la sesión insertada [cite: 8]
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSession(session: MeditationSession): Long

    /**
     * Obtener TODAS las sesiones ordenadas por fecha (más reciente primero) [cite: 8]
     * Flow = flujo de datos reactivo (se actualiza automáticamente) [cite: 8]
     */
    @Query("SELECT * FROM meditation_sessions ORDER BY date DESC")
    fun getAllSessions(): Flow<List<MeditationSession>>

    /**
     * Obtener sesiones de los últimos N días [cite: 8]
     */
    @Query("""
        SELECT * FROM meditation_sessions
        WHERE date >= :startDate
        ORDER BY date DESC
    """)
    fun getSessionsSince(startDate: Long): Flow<List<MeditationSession>>

    /**
     * Obtener sesiones por tipo [cite: 8]
     */
    @Query("SELECT * FROM meditation_sessions WHERE type = :type ORDER BY date DESC")
    fun getSessionsByType(type: SessionType): Flow<List<MeditationSession>>

    /**
     * Obtener estadísticas: total de minutos por tipo [cite: 8]
     */
    @Query("""
        SELECT type, SUM(durationMinutes) as total
        FROM meditation_sessions
        WHERE date >= :startDate
        GROUP BY type
    """)
    fun getTotalMinutesByType(startDate: Long): Flow<List<TypeDuration>>

    /**
     * Obtener minutos diarios para el gráfico de barras [cite: 8]
     */
    @Query("""
        SELECT date, SUM(durationMinutes) as totalMinutes
        FROM meditation_sessions
        WHERE date >= :startDate
        GROUP BY DATE(date / 1000, 'unixepoch')
        ORDER BY date ASC
    """)
    fun getDailyMinutes(startDate: Long): Flow<List<DailyMinutes>>

    /**
     * Eliminar una sesión [cite: 8]
     */
    @Delete
    suspend fun deleteSession(session: MeditationSession)

    /**
     * Actualizar una sesión existente [cite: 8]
     */
    @Update
    suspend fun updateSession(session: MeditationSession)
}

/**
 * Clases auxiliares para queries específicas [cite: 8]
 */
data class TypeDuration(
    val type: SessionType,
    val total: Int
)

data class DailyMinutes(
    val date: Long,
    val totalMinutes: Int
)