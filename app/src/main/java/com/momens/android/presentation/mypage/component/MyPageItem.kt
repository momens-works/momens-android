package com.momens.android.presentation.mypage.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.momens.android.core.common.extension.noRippleClickable
import com.momens.android.core.designsystem.theme.MomensTheme

@Composable
fun MyPageItem(
    @DrawableRes iconRes: Int,
    title: String,
    modifier: Modifier = Modifier,
    iconColor: Color = MomensTheme.colors.gray400,
    textColor: Color = MomensTheme.colors.gray900,
    onClick: (() -> Unit)? = null,
    trailing: @Composable (() -> Unit)? = null,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .then(
                if (onClick != null)
                    Modifier.noRippleClickable(onClick = onClick)
                else Modifier,
            )
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(id = iconRes),
            tint = iconColor,
            contentDescription = null,
        )

        Spacer(modifier = Modifier.width(4.dp))

        Text(
            text = title,
            color = textColor,
            style = MomensTheme.typography.bodyB14,
        )

        Spacer(modifier = Modifier.weight(1f))

        trailing?.invoke()
    }
}
