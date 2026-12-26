package com.momens.android.core.designsystem.component.type

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.momens.android.core.designsystem.theme.MomensTheme

enum class MomensListItemType(
    val backgroundColor: @Composable () -> Color,
    val textColor: @Composable () -> Color,
) {
    DEFAULT(
        backgroundColor =  { MomensTheme.colors.white },
        textColor = { MomensTheme.colors.black },
    ),
    ASSIGNED(
        backgroundColor =  { MomensTheme.colors.uiBg },
        textColor = { MomensTheme.colors.gray500 },
    ),
}
