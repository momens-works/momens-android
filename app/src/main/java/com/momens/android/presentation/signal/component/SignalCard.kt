package com.momens.android.presentation.signal.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.momens.android.core.common.extension.noRippleClickable
import com.momens.android.core.designsystem.component.tag.MomensSignalTag
import com.momens.android.core.designsystem.component.type.SignalTagType
import com.momens.android.core.designsystem.effect.momensUiShadow
import com.momens.android.core.designsystem.theme.MomensTheme
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@Composable
fun SignalCard(
    type: SignalTagType,
    title: String,
    impact: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    sources: ImmutableList<String> = persistentListOf(),
    evidenceCount: Int? = null,
    timeLabel: String? = null,
) {
    val shape = RoundedCornerShape(8.dp)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .momensUiShadow(shape = shape)
            .background(
                color = MomensTheme.colors.white,
                shape = shape,
            )
            .noRippleClickable(onClick = onClick)
            .padding(all = 16.dp),
    ) {
        MomensSignalTag(type = type)

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = title,
            style = MomensTheme.typography.bodyB14,
            color = MomensTheme.colors.black,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )

        Spacer(modifier = Modifier.height(2.dp))

        Text(
            text = impact,
            style = MomensTheme.typography.bodyM12,
            color = MomensTheme.colors.gray500,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )

        if (sources.isNotEmpty() || evidenceCount != null || timeLabel != null) {
            Spacer(modifier = Modifier.height(8.dp))

            SignalCardMeta(
                sources = sources,
                evidenceCount = evidenceCount,
                timeLabel = timeLabel,
            )
        }
    }
}

@Composable
private fun SignalCardMeta(
    sources: ImmutableList<String>,
    evidenceCount: Int?,
    timeLabel: String?,
    modifier: Modifier = Modifier,
) {
    val metaStyle = MomensTheme.typography.captionM10
    val metaColor = MomensTheme.colors.gray300
    val metaItems = sources + listOfNotNull(evidenceCount?.let { "근거 $it" })

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            metaItems.forEachIndexed { index, item ->
                if (index > 0) {
                    Text(
                        text = "·",
                        style = metaStyle,
                        color = metaColor,
                    )
                }

                Text(
                    text = item,
                    style = metaStyle,
                    color = metaColor,
                )
            }
        }

        timeLabel?.let {
            Text(
                text = it,
                style = metaStyle,
                color = metaColor,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SignalCardPreview() {
    MomensTheme {
        SignalCard(
            type = SignalTagType.RISK,
            title = "Android 13+ 권한 요청 플로우에서 이탈 가능성 발견",
            impact = "MVP 완료율과 온보딩 품질에 영향을 줄 수 있습니다.",
            onClick = {},
            modifier = Modifier.padding(16.dp),
            sources = persistentListOf("Slack", "Figma"),
            evidenceCount = 3,
            timeLabel = "2시간 전",
        )
    }
}
