package com.momens.android.presentation.brief

import com.momens.android.data.brief.model.BriefModel
import com.momens.android.data.brief.model.BriefPriorityModel
import com.momens.android.data.brief.model.BriefProjectModel
import com.momens.android.data.brief.model.BriefSignalSummaryModel
import com.momens.android.presentation.brief.state.toUiState
import org.junit.Assert.assertEquals
import org.junit.Test

class BriefUiStateTest {
    @Test
    fun prioritiesShowHighestFourByRank() {
        val brief = BriefModel(
            project = BriefProjectModel("project", "Project", null, 0, null),
            signalSummary = BriefSignalSummaryModel(null, emptyList(), emptyList(), null),
            priorities = listOf(5, 3, 1, 4, 2).map { rank ->
                BriefPriorityModel(rank = rank, title = "Task $rank", taskId = "$rank")
            },
        )

        assertEquals(listOf(1, 2, 3, 4), brief.toUiState().priorities.map { it.rank })
    }
}
