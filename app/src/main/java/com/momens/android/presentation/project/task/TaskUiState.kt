package com.momens.android.presentation.project.task

import androidx.compose.runtime.Immutable
import com.momens.android.core.designsystem.component.type.ImportantLevel
import com.momens.android.core.designsystem.component.type.ImportantTone
import com.momens.android.core.designsystem.component.type.MomensStatusEditType
import com.momens.android.core.designsystem.component.calendar.CalendarSelection
import com.momens.android.data.project.task.model.TaskBoard
import com.momens.android.presentation.project.model.Assignee
import com.momens.android.presentation.project.model.TaskRole
import com.momens.android.presentation.project.task.model.MomensTaskButtonType
import com.momens.android.presentation.project.task.model.TaskFilterUiModel
import com.momens.android.presentation.project.task.model.TaskItemData
import com.momens.android.presentation.project.task.model.TaskSectionUiModel
import com.momens.android.presentation.project.task.model.toUiModel
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toPersistentList
import java.time.LocalDate

@Immutable
data class TaskUiState(
    val filters: ImmutableList<TaskFilterUiModel> = persistentListOf(
        TaskFilterUiModel.Assignee(),
        TaskFilterUiModel.Role(),
        TaskFilterUiModel.DueDate(),
        TaskFilterUiModel.Priority(),
    ),
    val sections: ImmutableList<TaskSectionUiModel> = persistentListOf(),
) {
    val visibleSections: ImmutableList<TaskSectionUiModel>
        get() = sections
            .sortedBy { sectionOrder.indexOf(it.type) }
            .toPersistentList()

    val isFilteredEmpty: Boolean
        get() = filters.any { it.isSelected } && sections.all { it.tasks.isEmpty() }

    companion object {
        private val sectionOrder = listOf(
            MomensStatusEditType.IN_PROGRESS,
            MomensStatusEditType.TODO,
            MomensStatusEditType.DONE,
            MomensStatusEditType.CANCELED,
            MomensStatusEditType.BACKLOG,
        )

        private val fakeTasks = persistentListOf(
            TaskItemData(
                id = "3fa85f64-5717-4562-b3fc-2c963f66afa6",
                title = "text",
                role = MomensTaskButtonType.FRONTEND,
                roles = persistentListOf(MomensTaskButtonType.FRONTEND, MomensTaskButtonType.DESIGN),
                priority = ImportantLevel.LOW,
                materialCount = 2,
                tone = ImportantTone.WHITE,
                assignee = Assignee(id = "preview-assignee", name = "강채원", url = null),
                dueDate = LocalDate.of(2026, 9, 25),
            ),
            TaskItemData(
                id = "6f9c1a2b-8e3d-4f5a-9b1c-1d2e3f4a5b6c",
                title = "text",
                role = MomensTaskButtonType.FRONTEND,
                priority = ImportantLevel.LOW,
                materialCount = 2,
                tone = ImportantTone.WHITE,
                assignee = Assignee(id = "preview-assignee", name = "강채원", url = null),
                dueDate = LocalDate.of(2026, 9, 25),
            ),
            TaskItemData(
                id = "a1b2c3d4-e5f6-4a7b-8c9d-0e1f2a3b4c5d",
                title = "text",
                role = MomensTaskButtonType.FRONTEND,
                priority = ImportantLevel.LOW,
                materialCount = 2,
                tone = ImportantTone.WHITE,
                assignee = Assignee(id = "preview-assignee", name = "강채원", url = null),
                dueDate = LocalDate.of(2026, 9, 25),
            ),
        )

        val Fake = TaskUiState(
            sections = persistentListOf(
                TaskSectionUiModel(type = MomensStatusEditType.IN_PROGRESS, tasks = fakeTasks),
                TaskSectionUiModel(type = MomensStatusEditType.TODO, tasks = fakeTasks),
                TaskSectionUiModel(type = MomensStatusEditType.DONE, tasks = fakeTasks),
                TaskSectionUiModel(type = MomensStatusEditType.CANCELED, tasks = fakeTasks),
                TaskSectionUiModel(type = MomensStatusEditType.BACKLOG, tasks = fakeTasks),
            ),
        )

        val FakeEmpty = TaskUiState(
            sections = persistentListOf(
                TaskSectionUiModel(type = MomensStatusEditType.IN_PROGRESS),
                TaskSectionUiModel(type = MomensStatusEditType.TODO),
                TaskSectionUiModel(type = MomensStatusEditType.DONE),
                TaskSectionUiModel(type = MomensStatusEditType.CANCELED),
                TaskSectionUiModel(type = MomensStatusEditType.BACKLOG),
            ),
        )

        val FakeFilterEmpty = FakeEmpty.copy(
            filters = persistentListOf(
                TaskFilterUiModel.Assignee(
                    persistentListOf(
                        Assignee(id = "preview-assignee", name = "강채원", url = null),
                        Assignee(id = "preview-assignee-2", name = "김혜민", url = null),
                    ),
                ),
                TaskFilterUiModel.Role(persistentListOf(TaskRole.DESIGN, TaskRole.FRONTEND)),
                TaskFilterUiModel.DueDate(
                    CalendarSelection.Range(LocalDate.of(2026, 10, 20), LocalDate.of(2026, 11, 2)),
                ),
                TaskFilterUiModel.Priority(persistentListOf(ImportantLevel.HIGH, ImportantLevel.MEDIUM)),
            ),
        )
    }
}

fun TaskBoard.toUiModel(): TaskUiState = TaskUiState(
    sections = groups.map { it.toUiModel() }.toPersistentList(),
)

sealed interface TaskSideEffect {
    data class ShowActionSnackbar(
        val message: String,
        val description: String,
        val taskId: String,
    ) : TaskSideEffect

    data class ShowSnackbar(val message: String) : TaskSideEffect

    data class NavigateToTaskDetail(val taskId: String) : TaskSideEffect
}
