package com.momens.android.presentation.signal.component.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.momens.android.R
import com.momens.android.core.common.extension.noRippleClickable
import com.momens.android.core.designsystem.component.button.MomensCtaButton
import com.momens.android.core.designsystem.component.type.MomensCtaType
import com.momens.android.core.designsystem.theme.MomensTheme

@Composable
fun SignalDetailActionButtons(
    onDeleteClick: () -> Unit,
    onReviewedClick: () -> Unit,
    onRegisterTaskClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        SignalDeleteIconButton(onClick = onDeleteClick)

        MomensCtaButton(
            onClick = onReviewedClick,
            type = MomensCtaType.CANCEL,
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
        ) {
            Text(
                text = "검토 완료",
                style = MomensTheme.typography.bodyB16,
                color = MomensTheme.colors.white,
            )
        }

        MomensCtaButton(
            onClick = onRegisterTaskClick,
            type = MomensCtaType.DEFAULT,
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
        ) {
            Text(
                text = "태스크 등록",
                style = MomensTheme.typography.bodyB16,
                color = MomensTheme.colors.white,
            )
        }
    }
}

@Composable
private fun SignalDeleteIconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(8.dp)

    Box(
        modifier = modifier
            .background(
                color = MomensTheme.colors.gray100,
                shape = shape,
            )
            .border(
                width = 1.dp,
                color = MomensTheme.colors.gray200,
                shape = shape,
            )
            .noRippleClickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_trash),
            contentDescription = "삭제",
            tint = MomensTheme.colors.gray500,
            modifier = Modifier
                .padding(all = 16.dp)
                .size(24.dp),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SignalDetailActionButtonsPreview() {
    MomensTheme {
        SignalDetailActionButtons(
            onDeleteClick = {},
            onReviewedClick = {},
            onRegisterTaskClick = {},
        )
    }
}
