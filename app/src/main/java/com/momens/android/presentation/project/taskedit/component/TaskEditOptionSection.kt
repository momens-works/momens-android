package com.momens.android.presentation.project.taskedit.component

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.room.util.TableInfo
import com.momens.android.R
import com.momens.android.core.common.extension.noRippleClickable
import com.momens.android.core.common.extension.toMonthDay
import com.momens.android.core.designsystem.component.button.MomensButton
import com.momens.android.core.designsystem.component.importantstatus.MomensImportantStatus
import com.momens.android.core.designsystem.component.type.ImportantLevel
import com.momens.android.core.designsystem.component.type.ImportantTone
import com.momens.android.core.designsystem.component.type.MomensButtonType
import com.momens.android.core.designsystem.theme.MomensTheme
import com.momens.android.presentation.project.model.TaskRole
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toPersistentList
import java.time.LocalDate

@Composable
fun TaskEditOptionSection(
    selectedRoles: ImmutableList<TaskRole>,
    selectedPriority: ImportantLevel,
    assigneeName: String,
    dueDate: LocalDate,
    onRoleSelect: (TaskRole) -> Unit,
    onPrioritySelect: (ImportantLevel) -> Unit,
    onAssigneeClick: () -> Unit,
    onDueDateClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = MomensTheme.colors.gray100,
                shape = RoundedCornerShape(size = 8.dp),
            )
            .padding(horizontal = 20.dp, vertical = 16.dp),
    ) {
        Text(
            text = "역할",
            style = MomensTheme.typography.bodyB12,
            color = MomensTheme.colors.gray700,
            modifier = Modifier.padding(bottom = 10.dp),
        )

        Row(
            modifier = Modifier
                .padding(bottom = 16.dp)
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            TaskRole.entries.forEach { role ->
                val isSelected = role in selectedRoles

                MomensButton(
                    text = role.label,
                    onClick = { onRoleSelect(role) },
                    type = if (isSelected) {
                        MomensButtonType.PRIMARY
                    } else {
                        MomensButtonType.WHITE
                    },
                    isCheckVisible = isSelected,
                )
            }
        }

        Text(
            text = "우선순위",
            style = MomensTheme.typography.bodyB12,
            color = MomensTheme.colors.gray700,
            modifier = Modifier.padding(bottom = 10.dp),
        )

        Column(
            modifier = Modifier
                .padding(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            ImportantLevel.entries.chunked(2).forEach { rowPriorities ->
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    rowPriorities.forEach { priority ->
                        val isSelectedPriority = priority == selectedPriority

                        MomensImportantStatus(
                            level = priority,
                            tone = if (isSelectedPriority) {ImportantTone.BLUE}
                            else {ImportantTone.WHITE},
                            modifier = Modifier.noRippleClickable(onClick = {onPrioritySelect(priority)}),
                            isCheckVisible = isSelectedPriority,
                        )
                    }
                }
            }

        }

        Text(
            text = "담당",
            style = MomensTheme.typography.bodyB12,
            color = MomensTheme.colors.gray700,
            modifier = Modifier.padding(bottom = 8.dp),
        )

        Row(
            modifier = Modifier
                .padding(bottom = 16.dp)
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            MomensButton(
                text = assigneeName,
                onClick = {},
                type = MomensButtonType.WHITE,
                modifier = Modifier
            )

            Icon(
                painter = painterResource(id = R.drawable.ic_plus),
                contentDescription = null,
                tint = MomensTheme.colors.gray500,
                modifier = Modifier
                    .noRippleClickable(onClick = onAssigneeClick)
                    .clip(shape = RoundedCornerShape(4.dp))
                    .background(
                        color = MomensTheme.colors.gray200
                    )
                    .padding(horizontal = 6.dp, vertical = 7.dp)
                    .size(12.dp)
            )
        }

        Text(
            text = "마감일",
            style = MomensTheme.typography.bodyB12,
            color = MomensTheme.colors.gray700,
            modifier = Modifier.padding(bottom = 4.dp),
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Text(
                text = dueDate.toMonthDay(),
                style = MomensTheme.typography.bodyM14,
                color = MomensTheme.colors.gray300,
                modifier = Modifier
                    .noRippleClickable(onClick = onDueDateClick)
                    .padding(vertical = 6.dp),
            )

            HorizontalDivider(
                modifier = Modifier.fillMaxWidth(),
                thickness = 1.dp,
                color = MomensTheme.colors.gray300,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TaskEditOptionSectionPreview() {
    MomensTheme {
        var selectedRoles by remember { mutableStateOf(persistentListOf(TaskRole.BACKEND)) }
        var selectedPriority by remember { mutableStateOf(ImportantLevel.MEDIUM) }

        Box(
            modifier = Modifier.padding(40.dp)
        ){
            TaskEditOptionSection(
                modifier = Modifier,
                selectedRoles = selectedRoles,
                onRoleSelect = { role ->
                    if (role in selectedRoles) {
                        selectedRoles.remove(role)
                    } else {
                        selectedRoles.add(role).sortedBy { it.ordinal }.toPersistentList()
                    }
                },
                selectedPriority = selectedPriority,
                onPrioritySelect = { selectedPriority = it },
                assigneeName = "김민지",
                dueDate = LocalDate.now(),
                onAssigneeClick = {},
                onDueDateClick = {},
            )
        }
    }
}
