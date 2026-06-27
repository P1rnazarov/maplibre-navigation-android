package org.maplibre.navigation.ui.compose.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.maplibre.navigation.core.models.ManeuverModifier
import org.maplibre.navigation.core.models.StepManeuver
import org.maplibre.navigation.ui.compose.theme.NavigationTheme

/**
 * Верхний баннер инструкций — Compose-аналог `InstructionView`.
 *
 * Слева — иконка манёвра и расстояние до него, справа — основной и
 * вспомогательный текст манёвра. Управляется UI-состоянием (этап 4).
 */
@Composable
fun InstructionBanner(
    primaryText: String,
    distanceText: String,
    modifier: Modifier = Modifier,
    secondaryText: String? = null,
    maneuverType: StepManeuver.Type? = null,
    maneuverModifier: ManeuverModifier.Type? = null,
) {
    val colors = NavigationTheme.colors

    Surface(
        modifier = modifier.fillMaxWidth(),
        color = colors.bannerBackground,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                ManeuverIcon(
                    type = maneuverType,
                    maneuverModifier = maneuverModifier,
                    color = colors.bannerManeuverPrimary,
                )
                Text(
                    text = distanceText,
                    color = colors.bannerSecondaryText,
                    fontSize = 14.sp,
                )
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 16.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = primaryText,
                    color = colors.bannerPrimaryText,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                if (secondaryText != null) {
                    Text(
                        text = secondaryText,
                        color = colors.bannerSecondaryText,
                        fontSize = 16.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}
