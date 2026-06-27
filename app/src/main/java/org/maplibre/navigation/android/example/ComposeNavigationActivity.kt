package org.maplibre.navigation.android.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.add
import kotlinx.serialization.json.addJsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonArray
import kotlinx.serialization.json.putJsonObject
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.maplibre.navigation.core.location.replay.ReplayRouteLocationEngine
import org.maplibre.navigation.core.models.DirectionsResponse
import org.maplibre.navigation.core.models.DirectionsRoute
import org.maplibre.navigation.core.models.RouteOptions
import org.maplibre.navigation.core.navigation.AndroidMapLibreNavigation
import org.maplibre.navigation.core.navigation.MapLibreNavigationOptions
import org.maplibre.navigation.ui.compose.NavigationScreen
import org.maplibre.navigation.ui.compose.state.NavigationViewModel
import org.maplibre.navigation.ui.compose.voice.AndroidSpeechPlayer
import org.maplibre.spatialk.geojson.Position

/**
 * Демо навигационного UI на Compose Multiplatform.
 *
 * Загружает маршрут (Valhalla), воспроизводит его через [ReplayRouteLocationEngine]
 * (без GPS), связывает ядро с [NavigationViewModel] и рендерит [NavigationScreen].
 */
class ComposeNavigationActivity : ComponentActivity() {

    private val replayEngine = ReplayRouteLocationEngine()
    private lateinit var navigation: AndroidMapLibreNavigation
    private lateinit var viewModel: NavigationViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        navigation = AndroidMapLibreNavigation(
            context = this,
            locationEngine = replayEngine,
            options = MapLibreNavigationOptions(defaultMilestonesEnabled = true),
        )
        viewModel = NavigationViewModel(
            navigation = navigation,
            speechPlayer = AndroidSpeechPlayer(this),
        )

        setContent {
            val state by viewModel.uiState.collectAsState()
            NavigationScreen(
                state = state,
                styleUri = MAP_STYLE_URI,
                onRecenter = { viewModel.recenter() },
                onToggleSound = { viewModel.toggleMute() },
            )
        }

        lifecycleScope.launch {
            runCatching { fetchRoute() }
                .onSuccess { route ->
                    replayEngine.assign(route)
                    viewModel.startNavigation(route)
                }
        }
    }

    override fun onDestroy() {
        viewModel.onCleared()
        super.onDestroy()
    }

    private suspend fun fetchRoute(): DirectionsRoute = withContext(Dispatchers.IO) {
        val requestBody = buildJsonObject {
            put("format", "osrm")
            put("costing", "auto")
            put("banner_instructions", true)
            put("voice_instructions", true)
            put("language", "en-US")
            putJsonObject("directions_options") { put("units", "kilometers") }
            putJsonArray("locations") {
                addJsonObject {
                    put("lon", 9.6935451); put("lat", 52.3758408); put("type", "break")
                }
                addJsonObject {
                    put("lon", 9.9769191); put("lat", 53.5426183); put("type", "break")
                }
            }
        }.toString()

        val request = Request.Builder()
            .header("User-Agent", "ML Nav - Compose Sample")
            .url("https://valhalla1.openstreetmap.de/route")
            .post(requestBody.toRequestBody("application/json; charset=utf-8".toMediaType()))
            .build()

        OkHttpClient().newCall(request).execute().use { response ->
            val body = response.body?.string().orEmpty()
            val directionsResponse = DirectionsResponse.fromJson(body)
            directionsResponse.routes.first().copy(
                // Фиктивные RouteOptions необходимы ядру для старта навигации и работы
                // banner/voice инструкций (требование фреймворка).
                routeOptions = RouteOptions(
                    baseUrl = "https://valhalla.routing",
                    profile = "valhalla",
                    user = "valhalla",
                    accessToken = "valhalla",
                    voiceInstructions = true,
                    bannerInstructions = true,
                    language = "en-US",
                    coordinates = listOf(
                        Position(9.6935451, 52.3758408),
                        Position(9.9769191, 53.5426183),
                    ),
                    requestUuid = "0000-0000-0000-0000",
                ),
            )
        }
    }

    private companion object {
        const val MAP_STYLE_URI = "https://tiles.versatiles.org/assets/styles/colorful/style.json"
    }
}
