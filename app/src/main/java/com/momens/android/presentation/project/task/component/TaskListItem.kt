package com.momens.android.presentation.project.task.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.momens.android.R
import com.momens.android.core.common.extension.noRippleClickable
import com.momens.android.core.designsystem.component.divider.MomensDivider
import com.momens.android.core.designsystem.component.type.ImportantLevel
import com.momens.android.core.designsystem.effect.momensUiShadow
import com.momens.android.core.designsystem.theme.MomensTheme
import com.momens.android.presentation.project.task.extension.toFilterText
import java.time.LocalDate

@Composable
fun TaskListItem(
    text: String,
    label: String?,
    level: ImportantLevel,
    count: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    assigneeName: String? = null,
    dueDate: LocalDate? = null,
    isOverdue: Boolean = false,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .momensUiShadow()
            .background(
                color = MomensTheme.colors.white,
                shape = RoundedCornerShape(8.dp),
            )
            .noRippleClickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    text = text,
                    color = MomensTheme.colors.gray900,
                    style = MomensTheme.typography.bodyB14,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    label?.let {
                        TaskListItemLabel(label = it)
                    }
                    TaskListItemLabel(label = assigneeName ?: "미지정")
                }
            }
            Icon(
                painter = painterResource(id = R.drawable.ic_next),
                contentDescription = null,
                tint = MomensTheme.colors.black,
                modifier = Modifier.size(24.dp),
            )
        }

        MomensDivider(height = 1.dp)

        Row(verticalAlignment = Alignment.CenterVertically) {
            TaskListItemDueDate(dueDate = dueDate, isOverdue = isOverdue)
            Spacer(modifier = Modifier.weight(1f))
            TaskListItemPriority(level = level)
            TaskListItemCount(count = count)
        }
    }
}

@Composable
private fun TaskListItemDueDate(
    dueDate: LocalDate?,
    isOverdue: Boolean,
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            painter = painterResource(id = R.drawable.ic_calendar),
            contentDescription = null,
            tint = MomensTheme.colors.gray600,
            modifier = Modifier.size(18.dp),
        )
        Text(
            text = dueDate?.toFilterText() ?: "-",
            color = if (isOverdue && dueDate != null) MomensTheme.colors.pointRed else MomensTheme.colors.gray600,
            style = MomensTheme.typography.bodyM12,
            modifier = Modifier.padding(start = 4.dp),
        )
    }
}

@Composable
private fun TaskListItemPriority(level: ImportantLevel) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Icon(
            painter = painterResource(id = level.grayIcon),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = Modifier.size(24.dp),
        )
        Text(
            text = level.text,
            color = MomensTheme.colors.gray600,
            style = MomensTheme.typography.bodyM12,
        )
    }
}

@Composable
private fun TaskListItemLabel(
    label: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .background(
                color = MomensTheme.colors.gray100,
                shape = RoundedCornerShape(4.dp),
            )
            .padding(horizontal = 10.dp, vertical = 4.dp),
    ) {
        Text(
            text = label,
            color = MomensTheme.colors.gray700,
            style = MomensTheme.typography.bodyM12,
        )
    }
}

@Composable
private fun TaskListItemCount(
    count: Int,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.padding(start = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_clip),
            contentDescription = null,
            modifier = Modifier.size(18.dp),
            tint = MomensTheme.colors.gray600,
        )

        Text(
            text = count.toString(),
            color = MomensTheme.colors.gray600,
            style = MomensTheme.typography.bodyM12,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun TaskListItemPreview() {
    MomensTheme {
        Row(
            modifier = Modifier
                .background(color = MomensTheme.colors.uiBg)
                .padding(10.dp),
        ) {
            TaskListItem(
                text = "text",
                label = "Android",
                level = ImportantLevel.LOW,
                count = 2,
                onClick = {},
                assigneeName = "강채원",
                dueDate = LocalDate.of(2026, 9, 25),
                isOverdue = true,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TaskListItemUnassignedWithoutDueDatePreview() {
    MomensTheme {
        Row(
            modifier = Modifier
                .background(color = MomensTheme.colors.uiBg)
                .padding(10.dp),
        ) {
            TaskListItem(
                text = "123456789012345...",
                label = null,
                level = ImportantLevel.HIGH,
                count = 0,
                onClick = {},
            )
        }
    }
}
