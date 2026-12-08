package com.momens.android.presentation.signal.component.filter

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.momens.android.core.designsystem.theme.MomensTheme
import com.momens.android.presentation.signal.component.SignalTab
import com.momens.android.presentation.signal.model.SignalSortType
import com.momens.android.presentation.signal.model.SignalTabStatus

@Composable
fun SignalTabBar(
    selectedTab: SignalTabStatus,
    needsReviewCount: Int,
    reviewedCount: Int,
    sortType: SignalSortType,
    onTabClick: (SignalTabStatus) -> Unit,
    onSortClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.fillMaxWidth()) {
        HorizontalDivider(
            modifier = Modifier.align(Alignment.BottomCenter),
            thickness = 1.dp,
            color = MomensTheme.colors.gray200,
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SignalTabStatus.entries.forEach { tab ->
                SignalTab(
                    title = tab.title,
                    count = when (tab) {
                        SignalTabStatus.NEEDS_REVIEW -> needsReviewCount
                        SignalTabStatus.REVIEWED -> reviewedCount
                    },
                    isSelected = tab == selectedTab,
                    onClick = { onTabClick(tab) },
                )
            }

            Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.CenterEnd,
            ) {
                SignalSortButton(
                    sortType = sortType,
                    onClick = onSortClick,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SignalTabBarPreview() {
    MomensTheme {
        SignalTabBar(
            selectedTab = SignalTabStatus.NEEDS_REVIEW,
            needsReviewCount = 12,
            reviewedCount = 1,
            sortType = SignalSortType.URGENCY,
            onTabClick = {},
            onSortClick = {},
        )
    }
}
