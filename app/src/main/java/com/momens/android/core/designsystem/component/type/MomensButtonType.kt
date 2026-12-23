package com.momens.android.core.designsystem.component.type

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.momens.android.R
import com.momens.android.core.designsystem.theme.MomensTheme

enum class MomensButtonType(
    val textColor: @Composable () -> Color,
    val background: @Composable () -> Color,
    val textStyle: @Composable () -> TextStyle = { MomensTheme.typography.bodyM12 },
    val trailingIcon: MomensButtonTrailingIcon? = null,
) {
    PRIMARY(
        textStyle = { MomensTheme.typography.bodyB12 },
        textColor = { MomensTheme.colors.white },
        background = { MomensTheme.colors.primary50 },
    ),
    GRAY(
        textColor = { MomensTheme.colors.gray700 },
        background = { MomensTheme.colors.gray100 },
    ),
    BLACK(
        textColor = { MomensTheme.colors.white },
        background = { MomensTheme.colors.gray800 },
    ),
    WHITE(
        textColor = { MomensTheme.colors.gray500 },
        background = { MomensTheme.colors.white },
    ),
    PRIMARY_DROPDOWN(
        textColor = { MomensTheme.colors.white },
        background = { MomensTheme.colors.primary50 },
        trailingIcon = MomensButtonTrailingIcon.DROPDOWN,
    ),
    WHITE_DROPDOWN(
        textColor = { MomensTheme.colors.gray800 },
        background = { MomensTheme.colors.white },
        trailingIcon = MomensButtonTrailingIcon.DROPDOWN,
    ),
    GRAY_DELETE(
        textColor = { MomensTheme.colors.gray700 },
        background = { MomensTheme.colors.gray100 },
        trailingIcon = MomensButtonTrailingIcon.DELETE,
    ),
    WHITE_EDIT(
        textColor = { MomensTheme.colors.gray500 },
        background = { MomensTheme.colors.white },
        trailingIcon = MomensButtonTrailingIcon.EDIT,
    ),
    WHITE_EDIT_EMPTY(
        textColor = { MomensTheme.colors.gray300 },
        background = { MomensTheme.colors.white },
        trailingIcon = MomensButtonTrailingIcon.EDIT,
    ),
    GRAY_EMPTY(
        textColor = { MomensTheme.colors.gray400 },
        background = { MomensTheme.colors.gray100 },
    )
}

enum class MomensButtonTrailingIcon(
    @param:DrawableRes val iconRes: Int,
    val size: Dp,
    val spacing: Dp = 2.dp,
    val tint: (@Composable () -> Color)? = null,
) {
    DROPDOWN(
        iconRes = R.drawable.ic_down,
        size = 18.dp,
    ),
    DELETE(
        iconRes = R.drawable.ic_cancel,
        size = 12.dp,
        tint = { MomensTheme.colors.gray500 },
    ),
    EDIT(
        iconRes = R.drawable.ic_write,
        size = 14.dp,
        spacing = 4.dp,
        tint = { MomensTheme.colors.gray300 },
    ),
}
