package org.maplibre.navigation.ui.compose.map

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.maplibre.compose.camera.CameraPosition
import org.maplibre.compose.camera.rememberCameraState
import org.maplibre.compose.expressions.dsl.const
import org.maplibre.compose.expressions.value.LineCap
import org.maplibre.compose.expressions.value.LineJoin
import org.maplibre.compose.layers.CircleLayer
import org.maplibre.compose.layers.LineLayer
import org.maplibre.compose.map.MaplibreMap
import org.maplibre.compose.sources.GeoJsonData
import org.maplibre.compose.sources.rememberGeoJsonSource
import org.maplibre.compose.style.BaseStyle
import org.maplibre.spatialk.geojson.LineString
import org.maplibre.spatialk.geojson.Point
import org.maplibre.spatialk.geojson.Position
import org.maplibre.navigation.ui.compose.theme.NavigationTheme
import kotlin.time.Duration.Companion.seconds

/** Стиль карты по умолчанию (demotiles MapLibre). Переопределяется через [styleUri]. */
const val DefaultMapStyleUri: String = "https://demotiles.maplibre.org/style.json"

private val FallbackPosition = Position(latitude = 0.0, longitude = 0.0)

/**
 * Карта навигации поверх MapLibre Compose.
 *
 * Рисует линию маршрута (GeoJSON-источник + [LineLayer], цвет из [NavigationTheme]),
 * маркер текущей позиции ([CircleLayer]) и ведёт камеру за пользователем.
 *
 * Привязка к реальному потоку данных навигации (`RouteProgress`/`Location` из ядра)
 * выполняется на этапе 4 — здесь компонент управляется переданным состоянием.
 *
 * @param routePoints точки линии маршрута (декодируются из `DirectionsRoute.geometry` на этапе 4)
 * @param userPosition текущая (привязанная к маршруту) позиция пользователя
 * @param userBearing курс пользователя в градусах — задаёт поворот камеры при следовании
 * @param followUser вести ли камеру за позицией пользователя
 */
@Composable
fun NavigationMap(
    routePoints: List<Position>,
    userPosition: Position?,
    userBearing: Float? = null,
    modifier: Modifier = Modifier,
    styleUri: String = DefaultMapStyleUri,
    followUser: Boolean = true,
    cameraZoom: Double = 16.0,
    cameraTilt: Double = 45.0,
) {
    val colors = NavigationTheme.colors

    val initialTarget = userPosition ?: routePoints.firstOrNull() ?: FallbackPosition
    val camera = rememberCameraState(
        firstPosition = CameraPosition(
            target = initialTarget,
            zoom = cameraZoom,
            tilt = cameraTilt,
        ),
    )

    LaunchedEffect(userPosition, userBearing, followUser) {
        if (followUser && userPosition != null) {
            camera.animateTo(
                finalPosition = camera.position.copy(
                    target = userPosition,
                    zoom = cameraZoom,
                    bearing = userBearing?.toDouble() ?: camera.position.bearing,
                    tilt = cameraTilt,
                ),
                duration = 1.seconds,
            )
        }
    }

    MaplibreMap(
        modifier = modifier,
        baseStyle = BaseStyle.Uri(styleUri),
        cameraState = camera,
    ) {
        if (routePoints.size >= 2) {
            val routeSource = rememberGeoJsonSource(
                data = GeoJsonData.Features(LineString(routePoints)),
            )
            LineLayer(
                id = "route-line",
                source = routeSource,
                color = const(colors.routeLine),
                width = const(6.dp),
                cap = const(LineCap.Round),
                join = const(LineJoin.Round),
            )
        }

        if (userPosition != null) {
            val userSource = rememberGeoJsonSource(
                data = GeoJsonData.Features(Point(userPosition)),
            )
            CircleLayer(
                id = "user-location",
                source = userSource,
                radius = const(8.dp),
                color = const(colors.accent),
                strokeColor = const(Color.White),
                strokeWidth = const(3.dp),
            )
        }
    }
}
