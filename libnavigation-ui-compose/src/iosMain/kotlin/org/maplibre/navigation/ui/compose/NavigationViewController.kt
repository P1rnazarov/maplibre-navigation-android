package org.maplibre.navigation.ui.compose

import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.window.ComposeUIViewController
import org.maplibre.navigation.core.location.replay.ReplayRouteLocationEngine
import org.maplibre.navigation.core.models.DirectionsResponse
import org.maplibre.navigation.core.models.RouteOptions
import org.maplibre.navigation.core.navigation.IOSMapLibreNavigation
import org.maplibre.navigation.core.navigation.MapLibreNavigationOptions
import org.maplibre.navigation.ui.compose.map.DefaultMapStyleUri
import org.maplibre.navigation.ui.compose.state.NavigationViewModel
import org.maplibre.navigation.ui.compose.voice.IosSpeechPlayer
import org.maplibre.spatialk.geojson.Position
import platform.UIKit.UIViewController

/**
 * Точка входа iOS-демо: создаёт [UIViewController], хостящий [NavigationScreen]
 * на Compose Multiplatform.
 *
 * Вызывается из Swift (через сгенерированный фреймворк). Маршрут передаётся как
 * JSON-ответ директора (Swift получает его, например, через Alamofire) плюс
 * координаты origin/destination для `RouteOptions`, которые ядро требует для
 * старта навигации и работы banner/voice инструкций.
 *
 * Воспроизведение идёт через [ReplayRouteLocationEngine] (без GPS) — как и в
 * Android-демо. Для реальной навигации замените на `AppleLocationEngine()`.
 */
fun NavigationDemoViewController(
    directionsResponseJson: String,
    originLongitude: Double,
    originLatitude: Double,
    destinationLongitude: Double,
    destinationLatitude: Double,
    styleUri: String = DefaultMapStyleUri,
): UIViewController {
    val route = DirectionsResponse.fromJson(directionsResponseJson).routes.first().copy(
        routeOptions = RouteOptions(
            baseUrl = "https://valhalla.routing",
            profile = "valhalla",
            user = "valhalla",
            accessToken = "valhalla",
            voiceInstructions = true,
            bannerInstructions = true,
            language = "en-US",
            coordinates = listOf(
                Position(originLongitude, originLatitude),
                Position(destinationLongitude, destinationLatitude),
            ),
            requestUuid = "0000-0000-0000-0000",
        ),
    )

    val replayEngine = ReplayRouteLocationEngine()
    val navigation = IOSMapLibreNavigation(
        options = MapLibreNavigationOptions(defaultMilestonesEnabled = true),
        locationEngine = replayEngine,
    )
    val viewModel = NavigationViewModel(
        navigation = navigation,
        speechPlayer = IosSpeechPlayer(),
    )

    replayEngine.assign(route)
    viewModel.startNavigation(route)

    return ComposeUIViewController {
        val state by viewModel.uiState.collectAsState()
        NavigationScreen(
            state = state,
            styleUri = styleUri,
            onRecenter = { viewModel.recenter() },
            onToggleSound = { viewModel.toggleMute() },
        )
    }
}
