package org.maplibre.navigation.ui.compose.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/**
 * Цветовая палитра навигационного UI.
 *
 * Перенесена из `libandroid-navigation-ui/src/main/res/values/colors.xml`.
 * Цвета маршрута общие для светлой и тёмной темы; цвета поверхностей/баннера/прогресса
 * имеют отдельные тёмные варианты (см. [lightNavigationColors] / [darkNavigationColors]).
 */
@Immutable
data class NavigationColors(
    // Маршрут (рисуется на карте)
    val routeLine: Color,
    val routeModerateCongestion: Color,
    val routeSevereCongestion: Color,
    val routeShield: Color,
    val alternativeRoute: Color,
    val alternativeRouteModerateCongestion: Color,
    val alternativeRouteSevereCongestion: Color,
    val alternativeRouteShield: Color,
    val maneuverArrow: Color,
    val maneuverArrowBorder: Color,
    // Поверхности
    val primary: Color,
    val secondary: Color,
    val accent: Color,
    val primaryText: Color,
    val accentText: Color,
    val divider: Color,
    val listBackground: Color,
    // Баннер инструкций
    val bannerBackground: Color,
    val bannerPrimaryText: Color,
    val bannerSecondaryText: Color,
    val bannerManeuverPrimary: Color,
    val bannerManeuverSecondary: Color,
    // Alert / прогресс
    val progress: Color,
    val progressBackground: Color,
)

private val RouteLine = Color(0xFF56A8FB)
private val RouteModerateCongestion = Color(0xFFF3A64F)
private val RouteSevereCongestion = Color(0xFFE93340)
private val RouteShield = Color(0xFF2F7AC6)
private val AlternativeRoute = Color(0xFF8694A5)
private val AlternativeRouteModerateCongestion = Color(0xFFBEA087)
private val AlternativeRouteSevereCongestion = Color(0xFFB58281)
private val AlternativeRouteShield = Color(0xFF727E8D)
private val ManeuverArrow = Color(0xFFFFFFFF)
private val ManeuverArrowBorder = Color(0xFF2D3F53)

fun lightNavigationColors(): NavigationColors = NavigationColors(
    routeLine = RouteLine,
    routeModerateCongestion = RouteModerateCongestion,
    routeSevereCongestion = RouteSevereCongestion,
    routeShield = RouteShield,
    alternativeRoute = AlternativeRoute,
    alternativeRouteModerateCongestion = AlternativeRouteModerateCongestion,
    alternativeRouteSevereCongestion = AlternativeRouteSevereCongestion,
    alternativeRouteShield = AlternativeRouteShield,
    maneuverArrow = ManeuverArrow,
    maneuverArrowBorder = ManeuverArrowBorder,
    primary = Color(0xFFFFFFFF),
    secondary = Color(0xFF28353D),
    accent = Color(0xFF4882C6),
    primaryText = Color(0xFF424242),
    accentText = Color(0xFF424242),
    divider = Color(0xFFD8D8D8),
    listBackground = Color(0xFF2D3F53),
    bannerBackground = Color(0xFF37516F),
    bannerPrimaryText = Color(0xFFFFFFFF),
    bannerSecondaryText = Color(0xE6FFFFFF),
    bannerManeuverPrimary = Color(0xFFFFFFFF),
    bannerManeuverSecondary = Color(0x4DFFFFFF),
    progress = Color(0xFF4B75A4),
    progressBackground = Color(0xFF39587B),
)

fun darkNavigationColors(): NavigationColors = NavigationColors(
    routeLine = RouteLine,
    routeModerateCongestion = RouteModerateCongestion,
    routeSevereCongestion = RouteSevereCongestion,
    routeShield = RouteShield,
    alternativeRoute = AlternativeRoute,
    alternativeRouteModerateCongestion = AlternativeRouteModerateCongestion,
    alternativeRouteSevereCongestion = AlternativeRouteSevereCongestion,
    alternativeRouteShield = AlternativeRouteShield,
    maneuverArrow = ManeuverArrow,
    maneuverArrowBorder = ManeuverArrowBorder,
    primary = Color(0xFF2D3F53),
    secondary = Color(0xFFD8D8D8),
    accent = Color(0xFFFFFFFF),
    primaryText = Color(0xFF424242),
    accentText = Color(0xFFFFFFFF),
    divider = Color(0xFFD8D8D8),
    listBackground = Color(0xFF2D3F53),
    bannerBackground = Color(0xFF37516F),
    bannerPrimaryText = Color(0xFFFFFFFF),
    bannerSecondaryText = Color(0xE6FFFFFF),
    bannerManeuverPrimary = Color(0xFFFFFFFF),
    bannerManeuverSecondary = Color(0x4DFFFFFF),
    progress = Color(0xFF4B75A4),
    progressBackground = Color(0xFF39587B),
)
