package com.momens.android.presentation.project.task

import com.momens.android.core.designsystem.component.type.MomensStatusEditType
import com.momens.android.presentation.project.task.model.TaskSectionUiModel
import kotlinx.collections.immutable.persistentListOf
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TaskUiStateTest {
    @Test
    fun `visible sections follow board order including empty sections`() {
        val tasks = TaskUiState.Fake.sections.first().tasks
        val state = TaskUiState(
            sections = persistentListOf(
                TaskSectionUiModel(MomensStatusEditType.BACKLOG, tasks),
                TaskSectionUiModel(MomensStatusEditType.CANCELED),
                TaskSectionUiModel(MomensStatusEditType.TODO, tasks),
                TaskSectionUiModel(MomensStatusEditType.IN_PROGRESS, tasks),
                TaskSectionUiModel(MomensStatusEditType.DONE, tasks),
            ),
        )

        assertEquals(
            listOf(
                MomensStatusEditType.IN_PROGRESS,
                MomensStatusEditType.TODO,
                MomensStatusEditType.DONE,
                MomensStatusEditType.CANCELED,
                MomensStatusEditType.BACKLOG,
            ),
            state.visibleSections.map { it.type },
        )
    }

    @Test
    fun `filtered empty state requires an active filter and no tasks`() {
        assertTrue(TaskUiState.FakeFilterEmpty.isFilteredEmpty)
        assertFalse(TaskUiState.FakeEmpty.isFilteredEmpty)
        assertFalse(TaskUiState.Fake.isFilteredEmpty)
    }
}
