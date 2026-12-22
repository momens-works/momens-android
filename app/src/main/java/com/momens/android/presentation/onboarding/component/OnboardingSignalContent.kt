package com.momens.android.presentation.onboarding.component

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.momens.android.core.designsystem.component.header.MomensDefaultHeader
import com.momens.android.core.designsystem.component.button.MomensChipButton
import com.momens.android.core.designsystem.component.tag.MomensSignalTag
import com.momens.android.core.designsystem.component.type.MomensChipButtonType
import com.momens.android.core.designsystem.component.type.SignalTagType
import com.momens.android.core.designsystem.effect.momensUiShadow
import com.momens.android.core.designsystem.theme.MomensTheme
import com.momens.android.presentation.onboarding.extension.coachmarkTarget
import com.momens.android.presentation.signal.component.filter.SignalTab

@Composable
fun OnboardingSignalContent(
    onSignalTitlePositioned: (Rect) -> Unit,
    onSignalTitleSectionPositioned: (Rect) -> Unit,
    onSignalCardPositioned: (Rect) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding(),
    ) {
        MomensDefaultHeader(onProfileClick = {})

        Spacer(modifier = Modifier.height(12.dp))

        OnboardingSignalTitleSection(
            onTitlePositioned = onSignalTitlePositioned,
            onSectionPositioned = onSignalTitleSectionPositioned,
            modifier = Modifier.padding(start = 12.dp, end = 20.dp),
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MomensTheme.colors.white)
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row {
                SignalTab(title = "확인 필요", count = 12, isSelected = true, onClick = {})
                SignalTab(title = "검토 완료", count = 1, isSelected = false, onClick = {})
            }
            Text(
                text = "민수 시급도순",
                style = MomensTheme.typography.bodyB12,
                color = MomensTheme.colors.gray600,
                modifier = Modifier.padding(top = 12.dp),
            )
        }

        val selectedChip = MomensChipButtonType(
            containerColor = MomensTheme.colors.primary100,
            contentColor = MomensTheme.colors.white,
            textStyle = MomensTheme.typography.bodyB12,
        )
        val unselectedChip = MomensChipButtonType(
            containerColor = MomensTheme.colors.white,
            contentColor = MomensTheme.colors.gray400,
            textStyle = MomensTheme.typography.bodyB12,
        )
        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            listOf("All", "Risk", "Question", "Change", "Decision").forEach { label ->
                MomensChipButton(
                    label = label,
                    type = if (label == "All") selectedChip else unselectedChip,
                    onClick = {},
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(top = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            OnboardingSignalCard(
                type = SignalTagType.RISK,
                modifier = Modifier.coachmarkTarget(onSignalCardPositioned),
            )

            repeat(3) { index ->
                OnboardingSignalCard(
                    type = if (index % 2 == 0) SignalTagType.CHANGE else SignalTagType.QUESTION,
                )
            }
        }
    }
}

@Composable
private fun OnboardingSignalTitleSection(
    onTitlePositioned: (Rect) -> Unit,
    onSectionPositioned: (Rect) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .coachmarkTarget(onSectionPositioned),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(
            text = "오늘 확인해야 할 시그널",
            modifier = Modifier
                .fillMaxWidth()
                .coachmarkTarget(onTitlePositioned)
                .padding(start = 8.dp),
            style = MomensTheme.typography.titleB20,
            color = MomensTheme.colors.black,
        )

        Text(
            text = "프로젝트의 의사결정에 영향을 줄 수 있는 변화입니다.",
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 8.dp, top = 4.dp),
            style = MomensTheme.typography.bodyM14,
            color = MomensTheme.colors.gray500,
        )
    }
}

@Composable
private fun OnboardingSignalCard(
    type: SignalTagType,
    modifier: Modifier = Modifier,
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
            .padding(all = 16.dp),
    ) {
        MomensSignalTag(type = type)

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "Android 13+ 권한 요청 플로우에서 이탈 가능성 발견",
            style = MomensTheme.typography.bodyB16,
            color = MomensTheme.colors.black,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )

        Spacer(modifier = Modifier.height(2.dp))

        Text(
            text = "MVP 완료율과 온보딩 품질에 영향을 줄 수 있습니다.",
            style = MomensTheme.typography.bodyM12,
            color = MomensTheme.colors.gray500,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Slack  ·  Figma  ·  근거 3",
            style = MomensTheme.typography.captionM10,
            color = MomensTheme.colors.gray400,
        )

    }
}

@Preview(showBackground = true, backgroundColor = 0xFFEFF1F1, widthDp = 320, heightDp = 720)
@Composable
private fun OnboardingSignalContentPreview() {
    MomensTheme {
        OnboardingSignalContent(
            onSignalTitlePositioned = {},
            onSignalTitleSectionPositioned = {},
            onSignalCardPositioned = {},
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFEFF1F1)
@Composable
private fun OnboardingSignalCardPreview() {
    MomensTheme {
        OnboardingSignalCard(
            type = SignalTagType.RISK,
            modifier = Modifier.padding(20.dp),
        )
    }
}
