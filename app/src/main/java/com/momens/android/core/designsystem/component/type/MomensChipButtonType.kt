package com.momens.android.core.designsystem.component.type

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle

@Immutable
data class MomensChipButtonType(
    val containerColor: Color,
    val contentColor: Color,
    val textStyle: TextStyle,
)
