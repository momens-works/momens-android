package com.momens.android.presentation.project.taskedit.model

import androidx.compose.runtime.Immutable
import com.momens.android.core.common.extension.limitLength
import com.momens.android.core.designsystem.component.type.ImportantLevel
import com.momens.android.core.designsystem.component.type.MomensStatusEditType
import com.momens.android.data.project.taskedit.model.ChecklistItemsModel
import com.momens.android.data.project.taskedit.model.TaskEditModel
import com.momens.android.presentation.project.model.Assignee
import com.momens.android.presentation.project.model.TaskRole
import com.momens.android.presentation.project.taskdetail.model.TaskDetailModel
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.PersistentList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toPersistentList
import java.time.LocalDate
import java.util.UUID

const val PURPOSE_MAX_LENGTH = 300

@Immutable
data class TaskEditUiModel(
    val taskId: String,
    val titleState: String,
    val status: MomensStatusEditType,
    val assignee: Assignee?,
    val priority: ImportantLevel,
    val dueDate: LocalDate?,
    val purposeState: String,
    val checklist: PersistentList<ChecklistItemState>,
    val originalRoles: ImmutableList<TaskRole>,
) {
    val visiblePurpose: String get() = purposeState.limitLength(PURPOSE_MAX_LENGTH)
    val checklistTotalCount: Int get() = checklist.size
    val checklistCompletedCount: Int get() = checklist.count { it.completed }

    companion object {
        val Fake = TaskEditUiModel(
            taskId = "1",
            titleState = "로그인 화면 구현",
            status = MomensStatusEditType.TODO,
            assignee = Assignee("1", "김민지", null),
            priority = ImportantLevel.MEDIUM,
            dueDate = LocalDate.of(2026, 12, 10),
            purposeState = "사용자 인증 플로우 완성",
            checklist = persistentListOf(
                ChecklistItemState(id = "1", localId = "1", title = "로그인 API 연동 완료", completed = true),
                ChecklistItemState(id = "2", localId = "2", title = "에러 핸들링 처리", completed = false),
            ),
            originalRoles = persistentListOf(TaskRole.BACKEND, TaskRole.PM),
        )
    }
}

fun TaskDetailModel.toEditTask(
    title: String,
    purpose: String?,
    dueDate: LocalDate?,
): TaskEditUiModel = TaskEditUiModel(
    taskId = id,
    titleState = title,
    status = status,
    assignee = assignee?.let { Assignee(id = it.id, name = it.name, url = it.avatarUrl) },
    priority = priority,
    dueDate = dueDate,
    purposeState = purpose ?: "",
    checklist = checklist.items.map {
        ChecklistItemState(
            id = it.id,
            localId = UUID.randomUUID().toString(),
            title = it.title,
            completed = it.completed,
        )
    }.toPersistentList(),
    originalRoles = roles,
)

fun TaskEditUiModel.purposeToSave(input: String): String =
    if (input == visiblePurpose) purposeState else input

fun TaskEditUiModel.hasChangesFrom(original: TaskEditUiModel): Boolean =
    originalRoles.toSet() != original.originalRoles.toSet() ||
        toTaskEditModel().copy(roles = emptyList()) != original.toTaskEditModel().copy(roles = emptyList())

fun TaskEditUiModel.toTaskEditModel(): TaskEditModel = TaskEditModel(
    title = titleState,
    roles = originalRoles.map { it.name.lowercase() },
    assigneeId = assignee?.id,
    priority = priority.label,
    dueDate = dueDate?.toString(),
    status = status.key,
    purpose = purposeState,
    checklistItems = checklist
        .filter { it.title.isNotBlank() }
        .map { ChecklistItemsModel(id = it.id, title = it.title, completed = it.completed) },
)
