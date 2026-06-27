package org.maplibre.navigation.ui.compose.state

import androidx.compose.runtime.Immutable
import org.maplibre.navigation.core.models.ManeuverModifier
import org.maplibre.navigation.core.models.StepManeuver
import org.maplibre.spatialk.geojson.Position

/**
 * Единое состояние навигационного UI, потребляемое `NavigationScreen` и его компонентами.
 *
 * Заполняется [NavigationViewModel] из событий ядра (`ProgressChangeListener`,
 * `OffRouteListener`, milestones) — UI чисто декларативно отражает это состояние.
 */
@Immutable
data class NavigationUiState(
    // Карта
    val routePoints: List<Position> = emptyList(),
    val userPosition: Position? = null,
    val userBearing: Float? = null,
    val following: Boolean = true,
    // Баннер инструкций
    val primaryInstruction: String? = null,
    val secondaryInstruction: String? = null,
    val maneuverType: StepManeuver.Type? = null,
    val maneuverModifier: ManeuverModifier.Type? = null,
    val stepDistanceRemainingText: String = "",
    // Сводка
    val distanceRemainingText: String = "",
    val durationRemainingText: String = "",
    val arrivalTimeText: String = "",
    // Прочее
    val isOffRoute: Boolean = false,
    val muted: Boolean = false,
)
