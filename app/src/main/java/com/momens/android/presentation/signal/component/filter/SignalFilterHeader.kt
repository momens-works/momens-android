package com.momens.android.presentation.signal.component.filter

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.momens.android.core.designsystem.theme.MomensTheme
import com.momens.android.core.model.signal.SignalFilterType
import com.momens.android.presentation.signal.model.SignalSortType
import com.momens.android.presentation.signal.model.SignalTabStatus

@Composable
fun SignalFilterHeader(
    selectedTab: SignalTabStatus,
    needsReviewCount: Int,
    reviewedCount: Int,
    sortType: SignalSortType,
    selectedFilterType: SignalFilterType,
    onTabClick: (SignalTabStatus) -> Unit,
    onSortClick: () -> Unit,
    onFilterClick: (SignalFilterType) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(MomensTheme.colors.uiBg),
    ) {
        SignalTabBar(
            selectedTab = selectedTab,
            needsReviewCount = needsReviewCount,
            reviewedCount = reviewedCount,
            sortType = sortType,
            onTabClick = onTabClick,
            onSortClick = onSortClick,
        )

        SignalFilterChipRow(
            selectedFilterType = selectedFilterType,
            onFilterClick = onFilterClick,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SignalFilterHeaderPreview() {
    var selectedTab by remember { mutableStateOf(SignalTabStatus.NEEDS_REVIEW) }
    var selectedFilterType by remember { mutableStateOf(SignalFilterType.ALL) }

    MomensTheme {
        SignalFilterHeader(
            selectedTab = selectedTab,
            needsReviewCount = 12,
            reviewedCount = 1,
            sortType = SignalSortType.URGENCY,
            selectedFilterType = selectedFilterType,
            onTabClick = { selectedTab = it },
            onSortClick = {},
            onFilterClick = { selectedFilterType = it },
        )
    }
}
