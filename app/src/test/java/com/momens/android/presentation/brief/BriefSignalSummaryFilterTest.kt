package com.momens.android.presentation.brief

import com.momens.android.core.model.signal.SignalFilterType
import com.momens.android.presentation.brief.model.BriefSignalSummaryFilter
import com.momens.android.presentation.brief.model.visibleBriefFilters
import kotlinx.collections.immutable.persistentListOf
import org.junit.Assert.assertEquals
import org.junit.Test

class BriefSignalSummaryFilterTest {
    @Test
    fun filtersUseUnifiedSignalOrder() {
        val filters = persistentListOf(
            BriefSignalSummaryFilter(SignalFilterType.QUESTION, "Question", 1),
            BriefSignalSummaryFilter(SignalFilterType.DECISION, "Decision", 1),
            BriefSignalSummaryFilter(SignalFilterType.CHANGE, "Change", 1),
            BriefSignalSummaryFilter(SignalFilterType.ALL, "All", 4),
            BriefSignalSummaryFilter(SignalFilterType.RISK, "Risk", 1),
        )

        assertEquals(
            listOf(
                SignalFilterType.ALL,
                SignalFilterType.RISK,
                SignalFilterType.CHANGE,
                SignalFilterType.QUESTION,
                SignalFilterType.DECISION,
            ),
            filters.visibleBriefFilters().map { it.type },
        )
    }

    @Test
    fun filtersHideTypesWithoutSignals() {
        val filters = persistentListOf(
            BriefSignalSummaryFilter(SignalFilterType.DECISION, "Decision", 0),
            BriefSignalSummaryFilter(SignalFilterType.ALL, "All", 1),
            BriefSignalSummaryFilter(SignalFilterType.RISK, "Risk", 1),
        )

        assertEquals(
            listOf(SignalFilterType.ALL, SignalFilterType.RISK),
            filters.visibleBriefFilters().map { it.type },
        )
    }
}
