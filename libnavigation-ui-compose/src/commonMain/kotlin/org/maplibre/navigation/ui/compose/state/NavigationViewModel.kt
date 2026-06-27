package org.maplibre.navigation.ui.compose.state

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import org.maplibre.navigation.core.location.Location
import org.maplibre.navigation.core.models.DirectionsRoute
import org.maplibre.navigation.core.navigation.MapLibreNavigation
import org.maplibre.navigation.core.offroute.OffRouteListener
import org.maplibre.navigation.core.routeprogress.ProgressChangeListener
import org.maplibre.navigation.core.routeprogress.RouteProgress
import org.maplibre.navigation.core.utils.Constants
import org.maplibre.navigation.core.utils.RouteUtils
import org.maplibre.navigation.ui.compose.format.Formatters
import org.maplibre.navigation.ui.compose.voice.NoOpSpeechPlayer
import org.maplibre.navigation.ui.compose.voice.SpeechPlayer
import org.maplibre.spatialk.polyline.PolylineEncoding

/**
 * Держатель состояния навигационного UI поверх ядра [MapLibreNavigation].
 *
 * Подписывается на прогресс/off-route, отображает события в [NavigationUiState]
 * и предоставляет его как [StateFlow] для `NavigationScreen`. Замена связки
 * `NavigationViewModel` + LiveData из View-модуля (теперь StateFlow, KMP).
 */
class NavigationViewModel(
    private val navigation: MapLibreNavigation,
    private val speechPlayer: SpeechPlayer = NoOpSpeechPlayer(),
) : ViewModel() {

    private val routeUtils = RouteUtils()

    private val _uiState = MutableStateFlow(NavigationUiState())
    val uiState: StateFlow<NavigationUiState> = _uiState.asStateFlow()

    private var lastAnnouncement: String? = null

    private val progressListener = ProgressChangeListener { location, routeProgress ->
        onProgressChange(location, routeProgress)
    }

    private val offRouteListener = OffRouteListener {
        _uiState.update { it.copy(isOffRoute = true) }
    }

    init {
        navigation.addProgressChangeListener(progressListener)
        navigation.addOffRouteListener(offRouteListener)
    }

    /** Декодирует геометрию маршрута, обновляет состояние и запускает навигацию ядра. */
    fun startNavigation(route: DirectionsRoute) {
        val points = PolylineEncoding.decode(
            encoded = route.geometry,
            precision = Constants.PRECISION_6,
        )
        _uiState.update {
            it.copy(
                routePoints = points,
                isOffRoute = false,
                distanceRemainingText = Formatters.distance(route.distance),
                durationRemainingText = Formatters.duration(route.duration),
            )
        }
        navigation.startNavigation(route)
    }

    fun toggleMute() {
        val muted = !_uiState.value.muted
        _uiState.update { it.copy(muted = muted) }
        speechPlayer.setMuted(muted)
    }

    fun setFollowing(following: Boolean) = _uiState.update { it.copy(following = following) }

    fun recenter() = setFollowing(true)

    private fun onProgressChange(location: Location, routeProgress: RouteProgress) {
        val legProgress = routeProgress.currentLegProgress
        val currentStep = legProgress.currentStep
        val stepDistanceRemaining = legProgress.currentStepProgress.distanceRemaining

        val banner = routeUtils.findCurrentBannerInstructions(currentStep, stepDistanceRemaining)
        val primary = banner?.primary
        val secondary = banner?.secondary

        val announcement = routeUtils
            .findCurrentVoiceInstructions(currentStep, stepDistanceRemaining)
            ?.announcement
        if (announcement != null && announcement != lastAnnouncement) {
            lastAnnouncement = announcement
            speechPlayer.play(announcement)
        }

        _uiState.update { state ->
            state.copy(
                userPosition = location.position,
                userBearing = location.bearing,
                primaryInstruction = primary?.text ?: currentStep.maneuver.instruction,
                secondaryInstruction = secondary?.text,
                maneuverType = primary?.type ?: currentStep.maneuver.type,
                maneuverModifier = primary?.modifier ?: currentStep.maneuver.modifier,
                stepDistanceRemainingText = Formatters.distance(stepDistanceRemaining),
                distanceRemainingText = Formatters.distance(routeProgress.distanceRemaining),
                durationRemainingText = Formatters.duration(routeProgress.durationRemaining),
                isOffRoute = false,
            )
        }
    }

    public override fun onCleared() {
        navigation.removeProgressChangeListener(progressListener)
        navigation.removeOffRouteListener(offRouteListener)
        speechPlayer.shutdown()
        super.onCleared()
    }
}
