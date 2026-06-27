package org.maplibre.navigation.ui.compose.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.foundation.Canvas
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.maplibre.navigation.ui.compose.theme.NavigationTheme

/**
 * Кнопка «Вернуть камеру к позиции» — Compose-аналог `RecenterButton`.
 * Появляется/скрывается с анимацией (замена `TranslateAnimation`).
 */
@Composable
fun RecenterButton(
    visible: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    label: String = "Recenter",
) {
    val colors = NavigationTheme.colors
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn() + scaleIn(),
        exit = fadeOut() + scaleOut(),
        modifier = modifier,
    ) {
        Surface(
            onClick = onClick,
            shape = RoundedCornerShape(24.dp),
            color = colors.primary,
            contentColor = colors.primaryText,
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(text = label, fontSize = 14.sp)
            }
        }
    }
}

/**
 * Кнопка звука/мута — Compose-аналог `SoundButton`.
 * Круглая, рисует иконку динамика (с «перечёркиванием» в состоянии mute).
 */
@Composable
fun SoundButton(
    muted: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = NavigationTheme.colors
    Surface(
        onClick = onToggle,
        shape = CircleShape,
        color = colors.primary,
        contentColor = colors.accent,
        modifier = modifier.size(48.dp),
    ) {
        SpeakerIcon(
            muted = muted,
            color = colors.accent,
            modifier = Modifier.padding(12.dp).size(24.dp),
        )
    }
}

@Composable
private fun SpeakerIcon(
    muted: Boolean,
    color: Color,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val stroke = Stroke(width = w * 0.09f, cap = StrokeCap.Round, join = StrokeJoin.Round)

        // Корпус динамика (прямоугольник + раструб-треугольник).
        val body = Path().apply {
            moveTo(w * 0.12f, h * 0.38f)
            lineTo(w * 0.30f, h * 0.38f)
            lineTo(w * 0.50f, h * 0.20f)
            lineTo(w * 0.50f, h * 0.80f)
            lineTo(w * 0.30f, h * 0.62f)
            lineTo(w * 0.12f, h * 0.62f)
            close()
        }
        drawPath(path = body, color = color, style = stroke)

        if (muted) {
            // Перечёркивание.
            val slash = Path().apply {
                moveTo(w * 0.62f, h * 0.35f)
                lineTo(w * 0.88f, h * 0.65f)
            }
            drawPath(path = slash, color = color, style = stroke)
        } else {
            // Звуковые волны.
            val waves = Path().apply {
                moveTo(w * 0.64f, h * 0.40f)
                lineTo(w * 0.70f, h * 0.50f)
                lineTo(w * 0.64f, h * 0.60f)
            }
            drawPath(path = waves, color = color, style = stroke)
        }
    }
}
