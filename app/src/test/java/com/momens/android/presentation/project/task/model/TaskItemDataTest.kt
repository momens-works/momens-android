package com.momens.android.presentation.project.task.model

import com.momens.android.core.designsystem.component.type.ImportantLevel
import com.momens.android.core.designsystem.component.type.ImportantTone
import com.momens.android.data.project.task.model.TaskItem
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class TaskItemDataTest {
    @Test
    fun `title longer than 15 characters ends with ellipsis`() {
        val task = TaskItem(
            id = "task-id",
            title = "1234567890123456",
            roles = emptyList(),
            priority = "low",
            materialCount = 0,
        )

        assertEquals("123456789012345...", task.toUiModel().title)
    }

    @Test
    fun `title of 15 characters stays unchanged`() {
        val task = TaskItem(
            id = "task-id",
            title = "123456789012345",
            roles = emptyList(),
            priority = "low",
            materialCount = 0,
        )

        assertEquals(task.title, task.toUiModel().title)
    }

    @Test
    fun `multiple roles show the earliest role in display order`() {
        val task = taskItemData(
            roles = persistentListOf(MomensTaskButtonType.BACKEND, MomensTaskButtonType.DESIGN),
        )

        assertEquals("Design +1", task.roleLabel)
    }

    @Test
    fun `due date is overdue only before today`() {
        val today = LocalDate.of(2026, 12, 21)

        assertTrue(taskItemData(dueDate = today.minusDays(1)).isOverdue(today))
        assertFalse(taskItemData(dueDate = today).isOverdue(today))
        assertFalse(taskItemData(dueDate = null).isOverdue(today))
    }

    private fun taskItemData(
        roles: ImmutableList<MomensTaskButtonType> = persistentListOf(),
        dueDate: LocalDate? = null,
    ) = TaskItemData(
        id = "task-id",
        title = "Task",
        role = null,
        roles = roles,
        priority = ImportantLevel.LOW,
        materialCount = 0,
        tone = ImportantTone.WHITE,
        dueDate = dueDate,
    )
}
