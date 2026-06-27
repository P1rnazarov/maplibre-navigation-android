package org.maplibre.navigation.ui.compose.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.dp
import org.maplibre.navigation.core.models.ManeuverModifier
import org.maplibre.navigation.core.models.StepManeuver
import org.maplibre.navigation.ui.compose.theme.NavigationTheme

/**
 * Иконка манёвра — Compose-аналог Canvas-based `ManeuverView` из View-модуля.
 *
 * Рисует направленную стрелку, повёрнутую согласно [maneuverModifier]. Базовая
 * кроссплатформенная отрисовка; полный набор векторных иконок манёвров
 * (`ic_maneuver_*`) может быть подключён позже через Compose-ресурсы.
 */
@Composable
fun ManeuverIcon(
    type: StepManeuver.Type?,
    maneuverModifier: ManeuverModifier.Type?,
    modifier: Modifier = Modifier,
    color: Color = NavigationTheme.colors.bannerManeuverPrimary,
) {
    val rotationDegrees = maneuverModifier.toRotationDegrees()

    Canvas(modifier = modifier.size(NavigationTheme.dimens.maneuverSize)) {
        val w = size.width
        val h = size.height
        val strokeWidth = w * 0.10f
        val stroke = Stroke(width = strokeWidth, cap = StrokeCap.Round, join = StrokeJoin.Round)

        rotate(degrees = rotationDegrees) {
            // Вертикальная стрелка "вверх": стержень + наконечник.
            val cx = w / 2f
            val top = h * 0.18f
            val bottom = h * 0.82f
            val headHalf = w * 0.22f
            val headY = h * 0.42f

            val shaft = Path().apply {
                moveTo(cx, bottom)
                lineTo(cx, top)
            }
            val head = Path().apply {
                moveTo(cx - headHalf, headY)
                lineTo(cx, top)
                lineTo(cx + headHalf, headY)
            }
            drawPath(path = shaft, color = color, style = stroke)
            drawPath(path = head, color = color, style = stroke)
        }
    }
}

/** Угол поворота стрелки (по часовой, 0° = прямо) по модификатору манёвра. */
private fun ManeuverModifier.Type?.toRotationDegrees(): Float = when (this) {
    ManeuverModifier.Type.SLIGHT_RIGHT -> 45f
    ManeuverModifier.Type.RIGHT -> 90f
    ManeuverModifier.Type.SHARP_RIGHT -> 135f
    ManeuverModifier.Type.UTURN -> 180f
    ManeuverModifier.Type.SHARP_LEFT -> 225f
    ManeuverModifier.Type.LEFT -> 270f
    ManeuverModifier.Type.SLIGHT_LEFT -> 315f
    ManeuverModifier.Type.STRAIGHT, null -> 0f
}
