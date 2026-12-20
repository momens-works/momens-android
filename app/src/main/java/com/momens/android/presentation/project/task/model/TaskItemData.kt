package com.momens.android.presentation.project.task.model

import androidx.compose.runtime.Immutable
import com.momens.android.core.designsystem.component.type.ImportantLevel
import com.momens.android.core.designsystem.component.type.ImportantTone
import com.momens.android.data.project.task.model.TaskItem
import com.momens.android.presentation.project.model.Assignee
import com.momens.android.presentation.project.task.extension.withAdditionalCount
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import java.time.LocalDate

@Immutable
data class TaskItemData(
    val id: String,
    val title: String,
    val role: MomensTaskButtonType?,
    val priority: ImportantLevel,
    val materialCount: Int,
    val tone: ImportantTone,
    val roles: ImmutableList<MomensTaskButtonType> = listOfNotNull(role).toImmutableList(),
    val assignee: Assignee? = null,
    val dueDate: LocalDate? = null,
) {
    val roleLabel: String?
        get() = roles.minByOrNull { it.ordinal }?.text
            ?.withAdditionalCount(roles.size) ?: role?.text

    fun isOverdue(today: LocalDate): Boolean = dueDate?.isBefore(today) == true
}

private const val TITLE_MAX_LENGTH = 15

fun TaskItem.toUiModel(): TaskItemData = TaskItemData(
    id = id,
    title = if (title.length > TITLE_MAX_LENGTH) "${title.take(TITLE_MAX_LENGTH)}..." else title,
    role = roles.firstOrNull()?.toButtonType(),
    priority = priority.toImportantLevel(),
    materialCount = materialCount,
    tone = ImportantTone.WHITE,
    roles = roles.map { it.toButtonType() }.toImmutableList(),
)

fun MomensTaskButtonType.toRequestValue(): String = name.lowercase()

fun ImportantLevel.toRequestValue(): String = name.lowercase()

private fun String.toButtonType(): MomensTaskButtonType =
    MomensTaskButtonType.entries.firstOrNull { it.name.equals(this, ignoreCase = true) }
        ?: MomensTaskButtonType.PM

private fun String.toImportantLevel(): ImportantLevel =
    ImportantLevel.entries.firstOrNull { it.name.equals(this, ignoreCase = true) }
        ?: ImportantLevel.LOW
