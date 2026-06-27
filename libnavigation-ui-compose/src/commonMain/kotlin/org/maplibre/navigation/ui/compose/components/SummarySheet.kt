package org.maplibre.navigation.ui.compose.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.maplibre.navigation.ui.compose.theme.NavigationTheme

/**
 * Нижняя сводка маршрута — Compose-аналог peek-состояния `SummaryBottomSheet`.
 *
 * Показывает оставшееся время (крупно), оставшееся расстояние и время прибытия.
 * Полное поведение bottom sheet (раскрытие в список инструкций) собирается на
 * этапе 4 через `BottomSheetScaffold`.
 */
@Composable
fun SummarySheet(
    durationRemainingText: String,
    distanceRemainingText: String,
    arrivalTimeText: String,
    modifier: Modifier = Modifier,
) {
    val colors = NavigationTheme.colors

    Surface(
        modifier = modifier.fillMaxWidth(),
        color = colors.primary,
        contentColor = colors.primaryText,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = NavigationTheme.dimens.summaryPeekHeight)
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = durationRemainingText,
                    color = colors.accent,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = "$distanceRemainingText  •  $arrivalTimeText",
                    color = colors.primaryText,
                    fontSize = 15.sp,
                )
            }
        }
    }
}
