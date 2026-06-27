package org.maplibre.navigation.ui.compose.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf

/**
 * Тема навигационного UI — Compose-аналог styleable-атрибутов `NavigationView` /
 * `NavigationMapRoute` / `ManeuverView` из старого View-модуля.
 *
 * Доступ к значениям внутри Composable: `NavigationTheme.colors` и `NavigationTheme.dimens`.
 */
val LocalNavigationColors = staticCompositionLocalOf { lightNavigationColors() }
val LocalNavigationDimens = staticCompositionLocalOf { NavigationDimens() }

object NavigationTheme {
    val colors: NavigationColors
        @Composable @ReadOnlyComposable get() = LocalNavigationColors.current

    val dimens: NavigationDimens
        @Composable @ReadOnlyComposable get() = LocalNavigationDimens.current
}

@Composable
fun NavigationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    colors: NavigationColors = if (darkTheme) darkNavigationColors() else lightNavigationColors(),
    dimens: NavigationDimens = NavigationDimens(),
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(
        LocalNavigationColors provides colors,
        LocalNavigationDimens provides dimens,
    ) {
        MaterialTheme(content = content)
    }
}
