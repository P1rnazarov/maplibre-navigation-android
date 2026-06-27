package org.maplibre.navigation.ui.compose

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.maplibre.navigation.ui.compose.components.AlertCard
import org.maplibre.navigation.ui.compose.components.InstructionBanner
import org.maplibre.navigation.ui.compose.components.RecenterButton
import org.maplibre.navigation.ui.compose.components.SoundButton
import org.maplibre.navigation.ui.compose.components.SummarySheet
import org.maplibre.navigation.ui.compose.map.DefaultMapStyleUri
import org.maplibre.navigation.ui.compose.map.NavigationMap
import org.maplibre.navigation.ui.compose.state.NavigationUiState
import org.maplibre.navigation.ui.compose.theme.NavigationTheme

/**
 * Полный экран навигации на Compose Multiplatform.
 *
 * Декларативно собирает карту (фон), баннер инструкций (сверху), сводку маршрута
 * (снизу) и оверлеи (звук, recenter, alert) из единого [NavigationUiState].
 * Состояние поставляет `NavigationViewModel`.
 */
@Composable
fun NavigationScreen(
    state: NavigationUiState,
    modifier: Modifier = Modifier,
    styleUri: String = DefaultMapStyleUri,
    onRecenter: () -> Unit = {},
    onToggleSound: () -> Unit = {},
    darkTheme: Boolean = isSystemInDarkTheme(),
) {
    NavigationTheme(darkTheme = darkTheme) {
        Box(modifier = Modifier.fillMaxSize().then(modifier)) {
            NavigationMap(
                routePoints = state.routePoints,
                userPosition = state.userPosition,
                userBearing = state.userBearing,
                followUser = state.following,
                styleUri = styleUri,
                modifier = Modifier.fillMaxSize(),
            )

            val primary = state.primaryInstruction
            if (primary != null) {
                InstructionBanner(
                    primaryText = primary,
                    distanceText = state.stepDistanceRemainingText,
                    secondaryText = state.secondaryInstruction,
                    maneuverType = state.maneuverType,
                    maneuverModifier = state.maneuverModifier,
                    modifier = Modifier.align(Alignment.TopCenter),
                )
            }

            AlertCard(
                visible = state.isOffRoute,
                text = "Rerouting…",
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 112.dp, start = 16.dp, end = 16.dp),
            )

            SoundButton(
                muted = state.muted,
                onToggle = onToggleSound,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 120.dp, end = 16.dp),
            )

            RecenterButton(
                visible = !state.following,
                onClick = onRecenter,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 96.dp),
            )

            SummarySheet(
                durationRemainingText = state.durationRemainingText,
                distanceRemainingText = state.distanceRemainingText,
                arrivalTimeText = state.arrivalTimeText,
                modifier = Modifier.align(Alignment.BottomCenter),
            )
        }
    }
}
