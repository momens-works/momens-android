package com.momens.android.presentation.signal.component.filter

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.momens.android.core.designsystem.component.divider.MomensDivider
import com.momens.android.core.designsystem.theme.MomensTheme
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
    Column(modifier = modifier.fillMaxWidth()) {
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

            Spacer(modifier = Modifier.weight(1f))

            SignalSortButton(
                sortType = sortType,
                onClick = onSortClick,
            )
        }

        MomensDivider(
            thickness = 1.dp,
            color = MomensTheme.colors.gray200,
        )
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
