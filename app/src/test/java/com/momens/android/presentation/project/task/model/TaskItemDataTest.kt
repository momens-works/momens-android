package com.momens.android.presentation.project.task.model

import com.momens.android.data.project.task.model.TaskItem
import org.junit.Assert.assertEquals
import org.junit.Test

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
}
