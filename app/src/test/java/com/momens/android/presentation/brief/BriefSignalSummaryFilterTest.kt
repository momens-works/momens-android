package com.momens.android.presentation.brief

import com.momens.android.core.model.signal.SignalFilterType
import com.momens.android.presentation.brief.model.BriefSignalSummaryFilter
import com.momens.android.presentation.brief.model.visibleBriefFilters
import kotlinx.collections.immutable.persistentListOf
import org.junit.Assert.assertEquals
import org.junit.Test

class BriefSignalSummaryFilterTest {
    @Test
    fun filtersUseDesignOrderAndHideEmptyTypes() {
        val filters = persistentListOf(
            BriefSignalSummaryFilter(SignalFilterType.QUESTION, "Question", 1),
            BriefSignalSummaryFilter(SignalFilterType.DECISION, "Decision", 1),
            BriefSignalSummaryFilter(SignalFilterType.CHANGE, "Change", 0),
            BriefSignalSummaryFilter(SignalFilterType.ALL, "All", 3),
            BriefSignalSummaryFilter(SignalFilterType.RISK, "Risk", 1),
        )

        assertEquals(
            listOf(
                SignalFilterType.ALL,
                SignalFilterType.RISK,
                SignalFilterType.DECISION,
                SignalFilterType.QUESTION,
            ),
            filters.visibleBriefFilters().map { it.type },
        )
    }
}
