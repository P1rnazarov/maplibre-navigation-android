package org.maplibre.navigation.ui.compose.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Размеры навигационного UI.
 *
 * Перенесены из `dimens.xml` и ключевых размеров лейаутов
 * (высота баннера инструкций, peek-высота summary, размер иконки манёвра).
 */
@Immutable
data class NavigationDimens(
    val bannerHeight: Dp = 96.dp,
    val summaryPeekHeight: Dp = 72.dp,
    val maneuverSize: Dp = 40.dp,
    val fabMarginBottom: Dp = 8.dp,
    val waynameBottomPadding: Dp = 8.dp,
    val waynamePadding: Dp = 16.dp,
    val waynamePaddingBottom: Dp = 2.dp,
)
