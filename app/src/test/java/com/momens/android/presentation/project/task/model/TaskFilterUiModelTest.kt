package com.momens.android.presentation.project.task.model

import com.momens.android.core.designsystem.component.calendar.CalendarSelection
import com.momens.android.core.designsystem.component.type.ImportantLevel
import com.momens.android.presentation.project.model.Assignee
import com.momens.android.presentation.project.model.TaskRole
import java.time.LocalDate
import kotlinx.collections.immutable.persistentListOf
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TaskFilterUiModelTest {
    @Test
    fun `multiple selections show the first value and remaining count`() {
        val assignee = TaskFilterUiModel.Assignee(
            persistentListOf(
                Assignee(id = "1", name = "강채원", url = null),
                Assignee(id = "2", name = "김혜민", url = null),
                Assignee(id = "3", name = "박민수", url = null),
            ),
        )
        val role = TaskFilterUiModel.Role(
            persistentListOf(TaskRole.DESIGN, TaskRole.FRONTEND),
        )
        val priority = TaskFilterUiModel.Priority(persistentListOf(ImportantLevel.HIGH))

        assertEquals("강채원 +2", assignee.displayText)
        assertEquals("Design +1", role.displayText)
        assertEquals("높음", priority.displayText)
        assertTrue(assignee.isSelected)
    }

    @Test
    fun `calendar selection formats a day or a range`() {
        val start = LocalDate.of(2026, 10, 20)
        val end = LocalDate.of(2026, 11, 2)

        assertEquals("10/20", TaskFilterUiModel.DueDate(CalendarSelection.Single(start)).displayText)
        assertEquals("10/20-11/2", TaskFilterUiModel.DueDate(CalendarSelection.Range(start, end)).displayText)
        assertEquals("마감일", TaskFilterUiModel.DueDate().displayText)
        assertFalse(TaskFilterUiModel.DueDate().isSelected)
    }
}
