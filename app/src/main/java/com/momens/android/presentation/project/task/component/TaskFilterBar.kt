package com.momens.android.presentation.project.task.component

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.momens.android.R
import com.momens.android.core.common.extension.noRippleClickable
import com.momens.android.core.designsystem.component.calendar.CalendarSelection
import com.momens.android.core.designsystem.component.divider.MomensDivider
import com.momens.android.core.designsystem.component.type.ImportantLevel
import com.momens.android.core.designsystem.theme.MomensTheme
import com.momens.android.presentation.project.model.Assignee
import com.momens.android.presentation.project.model.TaskRole
import com.momens.android.presentation.project.task.model.TaskFilterUiModel
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import java.time.LocalDate

@Composable
fun TaskFilterBar(
    filters: ImmutableList<TaskFilterUiModel>,
    onFilterClick: (TaskFilterUiModel) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, top = 12.dp, bottom = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = "필터",
                color = MomensTheme.colors.gray800,
                style = MomensTheme.typography.bodyM12,
            )
            Row(
                modifier = Modifier
                    .weight(1f)
                    .horizontalScroll(rememberScrollState())
                    .padding(end = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                filters.forEach { filter ->
                    TaskFilterChip(
                        filter = filter,
                        onClick = { onFilterClick(filter) },
                    )
                }
            }
        }
        MomensDivider(height = 1.dp, color = MomensTheme.colors.gray200)
    }
}

@Composable
private fun TaskFilterChip(
    filter: TaskFilterUiModel,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val backgroundColor = if (filter.isSelected) MomensTheme.colors.primary50 else MomensTheme.colors.white
    val contentColor = if (filter.isSelected) MomensTheme.colors.white else MomensTheme.colors.gray800

    Row(
        modifier = modifier
            .background(backgroundColor, RoundedCornerShape(4.dp))
            .noRippleClickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Text(
            text = filter.displayText,
            color = contentColor,
            style = MomensTheme.typography.bodyM12,
        )
        Icon(
            painter = painterResource(id = R.drawable.ic_down),
            contentDescription = null,
            tint = contentColor,
            modifier = Modifier.size(18.dp),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun TaskFilterBarPreview() {
    MomensTheme {
        TaskFilterBar(
            filters = persistentListOf(
                TaskFilterUiModel.Assignee(),
                TaskFilterUiModel.Role(),
                TaskFilterUiModel.DueDate(),
                TaskFilterUiModel.Priority(),
            ),
            onFilterClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun TaskFilterBarSelectedPreview() {
    MomensTheme {
        TaskFilterBar(
            filters = persistentListOf(
                TaskFilterUiModel.Assignee(
                    persistentListOf(
                        Assignee(id = "assignee-1", name = "강채원", url = null),
                        Assignee(id = "assignee-2", name = "김혜민", url = null),
                    ),
                ),
                TaskFilterUiModel.Role(persistentListOf(TaskRole.DESIGN, TaskRole.FRONTEND)),
                TaskFilterUiModel.DueDate(
                    CalendarSelection.Range(LocalDate.of(2026, 10, 20), LocalDate.of(2026, 11, 2)),
                ),
                TaskFilterUiModel.Priority(persistentListOf(ImportantLevel.HIGH)),
            ),
            onFilterClick = {},
        )
    }
}
