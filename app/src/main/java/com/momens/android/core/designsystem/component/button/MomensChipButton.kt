package com.momens.android.core.designsystem.component.button

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.momens.android.core.common.extension.noRippleClickable
import com.momens.android.core.designsystem.component.type.MomensChipButtonType
import com.momens.android.core.designsystem.theme.MomensTheme

@Composable
fun MomensChipButton(
    label: String,
    type: MomensChipButtonType,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    count: Int? = null,
) {
    Box(
        modifier = modifier
            .background(color = type.containerColor, shape = CircleShape)
            .noRippleClickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(
                text = label,
                style = type.textStyle,
                color = type.contentColor,
            )
            count?.takeIf { it > 0 }?.let {
                Text(
                    text = it.toString(),
                    style = type.textStyle,
                    color = type.contentColor,
                )
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF666E74)
@Composable
private fun MomensChipButtonPreview() {
    MomensTheme {
        val signalSelected = MomensChipButtonType(
            containerColor = MomensTheme.colors.primary100,
            contentColor = MomensTheme.colors.white,
            textStyle = MomensTheme.typography.bodyB12,
        )
        val signalUnselected = MomensChipButtonType(
            containerColor = MomensTheme.colors.white,
            contentColor = MomensTheme.colors.gray400,
            textStyle = MomensTheme.typography.bodyB12,
        )
        val briefUnselected = MomensChipButtonType(
            containerColor = MomensTheme.colors.white,
            contentColor = MomensTheme.colors.gray800,
            textStyle = MomensTheme.typography.captionM10,
        )
        val briefSelectedChips = listOf(
            "All" to MomensTheme.colors.gray800,
            "Change" to MomensTheme.colors.pointYellow,
            "Decision" to MomensTheme.colors.pointPurple,
            "Question" to MomensTheme.colors.pointMint,
            "Risk" to MomensTheme.colors.pointRed,
        )

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                MomensChipButton(label = "All", type = signalSelected, onClick = {})
                MomensChipButton(label = "All", type = signalUnselected, onClick = {})
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                briefSelectedChips.forEach { (label, color) ->
                    MomensChipButton(
                        label = label,
                        type = briefUnselected.copy(
                            containerColor = color,
                            contentColor = MomensTheme.colors.white,
                        ),
                        count = 2,
                        onClick = {},
                    )
                }
            }

            MomensChipButton(label = "All", type = briefUnselected, count = 2, onClick = {})
        }
    }
}
