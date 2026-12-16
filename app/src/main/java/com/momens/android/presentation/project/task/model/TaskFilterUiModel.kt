package com.momens.android.presentation.project.task.model

import androidx.compose.runtime.Immutable
import com.momens.android.core.designsystem.component.calendar.CalendarSelection
import com.momens.android.core.designsystem.component.type.ImportantLevel
import com.momens.android.presentation.project.model.Assignee as ProjectAssignee
import com.momens.android.presentation.project.model.TaskRole
import com.momens.android.presentation.project.task.extension.toFilterText
import com.momens.android.presentation.project.task.extension.withAdditionalCount
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@Immutable
sealed interface TaskFilterUiModel {
    val label: String
    val displayText: String
    val isSelected: Boolean

    data class Assignee(
        val assignees: ImmutableList<ProjectAssignee> = persistentListOf(),
    ) : TaskFilterUiModel {
        override val label: String = "담당자"
        override val displayText: String get() = assignees.firstOrNull()?.name?.withAdditionalCount(assignees.size) ?: label
        override val isSelected: Boolean get() = assignees.isNotEmpty()
    }

    data class Role(
        val roles: ImmutableList<TaskRole> = persistentListOf(),
    ) : TaskFilterUiModel {
        override val label: String = "역할"
        override val displayText: String get() = roles.firstOrNull()?.label?.withAdditionalCount(roles.size) ?: label
        override val isSelected: Boolean get() = roles.isNotEmpty()
    }

    data class DueDate(
        val selection: CalendarSelection = CalendarSelection.None,
    ) : TaskFilterUiModel {
        override val label: String = "마감일"
        override val displayText: String get() = when (selection) {
            CalendarSelection.None -> label
            is CalendarSelection.Single -> selection.date.toFilterText()
            is CalendarSelection.Range -> "${selection.start.toFilterText()}-${selection.end.toFilterText()}"
        }
        override val isSelected: Boolean get() = selection != CalendarSelection.None
    }

    data class Priority(
        val levels: ImmutableList<ImportantLevel> = persistentListOf(),
    ) : TaskFilterUiModel {
        override val label: String = "우선순위"
        override val displayText: String get() = levels.firstOrNull()?.text?.withAdditionalCount(levels.size) ?: label
        override val isSelected: Boolean get() = levels.isNotEmpty()
    }
}
