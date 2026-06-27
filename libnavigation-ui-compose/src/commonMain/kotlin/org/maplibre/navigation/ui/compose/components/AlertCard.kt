package org.maplibre.navigation.ui.compose.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.maplibre.navigation.ui.compose.theme.NavigationTheme

/**
 * Карточка оповещения (например, «Сообщить о проблеме», «Перестроение») —
 * Compose-аналог `AlertView`. Появляется/исчезает с анимацией; опциональная
 * полоса прогресса (значение задаётся извне — например, таймером автоскрытия).
 */
@Composable
fun AlertCard(
    visible: Boolean,
    text: String,
    modifier: Modifier = Modifier,
    progress: Float? = null,
) {
    val colors = NavigationTheme.colors

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn() + expandVertically(),
        exit = fadeOut() + shrinkVertically(),
        modifier = modifier,
    ) {
        Surface(
            shape = RoundedCornerShape(8.dp),
            color = colors.bannerBackground,
            contentColor = colors.bannerPrimaryText,
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = text,
                    textAlign = TextAlign.Center,
                    fontSize = 14.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                )
                if (progress != null) {
                    LinearProgressIndicator(
                        progress = { progress },
                        color = colors.progress,
                        trackColor = colors.progressBackground,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        }
    }
}
