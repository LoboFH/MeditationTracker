// 📍 Archivo: ui/components/PieChartCard.kt
package com.utng.meditationtracker.ui.components

import android.graphics.Paint
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background // <-- Asegúrate que este import esté
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.utng.meditationtracker.data.database.SessionType
import com.utng.meditationtracker.data.database.TypeDuration
import com.utng.meditationtracker.ui.theme.getColorForSessionType

/**
 * Gráfico de pastel personalizado para mostrar la distribución de actividades
 */
@Composable
fun PieChartCard(
    data: List<TypeDuration>,
    modifier: Modifier = Modifier
) {
    // Suma total de minutos para calcular porcentajes
    val total = data.sumOf { it.total }

    // Si no hay datos, muestra un mensaje
    if (data.isEmpty() || total == 0) {
        EmptyChartMessage(
            message = if (data.isEmpty()) "No hay datos suficientes para mostrar el gráfico"
            else "Aún no has registrado sesiones"
        )
        return
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Text(
                text = "📈 Distribución de Actividades",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Últimos 30 días",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(24.dp))

            // El gráfico
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp),
                contentAlignment = Alignment.Center
            ) {
                PieChart(
                    data = data,
                    total = total,
                    modifier = Modifier.size(220.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Leyenda
            Legend(data = data, total = total)
        }
    }
}

/**
 * El componente Canvas que dibuja el gráfico de pastel
 */
@Composable
private fun PieChart(
    data: List<TypeDuration>,
    total: Int,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val canvasSize = size.minDimension
        val radius = canvasSize / 2f
        val center = Offset(size.width / 2f, size.height / 2f)

        // Empezamos a dibujar desde arriba (-90 grados)
        var startAngle = -90f

        data.forEach { item ->
            // Calcular el ángulo de este segmento
            val sweepAngle = (item.total.toFloat() / total.toFloat()) * 360f
            val color = getColorForSessionType(item.type)

            // Dibuja el arco (pedazo de círculo)
            drawArc(
                color = color,
                startAngle = startAngle,
                sweepAngle = sweepAngle,
                useCenter = true,
                topLeft = Offset(center.x - radius, center.y - radius),
                size = Size(radius * 2, radius * 2)
            )

            // Borde blanco entre segmentos
            drawArc(
                color = Color.White,
                startAngle = startAngle,
                sweepAngle = sweepAngle,
                useCenter = true,
                topLeft = Offset(center.x - radius, center.y - radius),
                size = Size(radius * 2, radius * 2),
                style = Stroke(width = 2f) // Estilo de borde
            )

            // Dibujar el porcentaje en el centro del segmento
            if (sweepAngle > 20f) { // Solo si el segmento es lo bastante grande
                val angle = Math.toRadians((startAngle + sweepAngle / 2).toDouble())
                val textRadius = radius * 0.7f // 70% del radio
                val textX = center.x + (textRadius * kotlin.math.cos(angle)).toFloat()
                val textY = center.y + (textRadius * kotlin.math.sin(angle)).toFloat()

                val percentage = ((item.total.toFloat() / total.toFloat()) * 100).toInt()

                // Usamos nativeCanvas para dibujar texto complejo
                drawContext.canvas.nativeCanvas.apply {
                    val paint = Paint().apply {
                        this.color = Color.White.toArgb()
                        textSize = 32f // Tamaño del texto (en píxeles)
                        textAlign = Paint.Align.CENTER
                        isFakeBoldText = true
                    }

                    drawText(
                        "$percentage%",
                        textX,
                        textY + 12f, // Ajuste vertical para centrar
                        paint
                    )
                }
            }

            // Mover el ángulo de inicio para el siguiente segmento
            startAngle += sweepAngle
        }
    }
}

/**
 * Leyenda del gráfico (los textos debajo)
 */
@Composable
private fun Legend(
    data: List<TypeDuration>,
    total: Int
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        data.forEach { item ->
            val percentage = ((item.total.toFloat() / total.toFloat()) * 100).toInt()

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Cuadro de color
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .background(getColorForSessionType(item.type))
                )

                Spacer(modifier = Modifier.width(12.dp))

                // Nombre de la actividad
                Text(
                    text = getSessionTypeName(item.type),
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.weight(1f)
                )

                // Minutos y porcentaje
                Text(
                    text = "${item.total} min ($percentage%)",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = getColorForSessionType(item.type)
                )
            }
        }
    }
}

/**
 * Mensaje para cuando el gráfico está vacío
 */
@Composable
fun EmptyChartMessage(message: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(40.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = message,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

// Helper para traducir el tipo de sesión
private fun getSessionTypeName(type: SessionType): String {
    return when(type) {
        SessionType.MEDITATION -> "Meditación"
        SessionType.BREATHING -> "Respiración"
        SessionType.YOGA -> "Yoga"
        SessionType.JOURNALING -> "Diario"
        SessionType.GRATITUDE -> "Gratitud"
    }
}