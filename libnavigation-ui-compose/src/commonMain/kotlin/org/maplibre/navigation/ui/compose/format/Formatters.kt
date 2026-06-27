package org.maplibre.navigation.ui.compose.format

import kotlin.math.roundToInt
import kotlin.math.roundToLong

/**
 * Простые кроссплатформенные форматтеры расстояния и времени.
 *
 * Аналог `DistanceFormatter`/локали из View-модуля, но без Android-зависимостей.
 * Локализованное форматирование (единицы измерения, язык) может быть добавлено
 * позже через ресурсы Compose Multiplatform.
 */
object Formatters {

    /** Метры → человекочитаемая строка ("850 m", "1.2 km"). */
    fun distance(meters: Double): String =
        if (meters >= 1000.0) {
            val km = (meters / 100.0).roundToInt() / 10.0
            "$km km"
        } else {
            "${(meters / 5.0).roundToInt() * 5} m"
        }

    /** Секунды → строка длительности ("3 min", "1 h 12 min"). */
    fun duration(seconds: Double): String {
        val total = seconds.roundToLong().coerceAtLeast(0)
        val hours = total / 3600
        val minutes = (total % 3600) / 60
        return if (hours > 0) "$hours h $minutes min" else "$minutes min"
    }
}
