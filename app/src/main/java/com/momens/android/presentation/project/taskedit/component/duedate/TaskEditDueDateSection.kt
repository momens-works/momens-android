package com.momens.android.presentation.project.taskedit.component.duedate

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.momens.android.core.designsystem.component.button.MomensCtaButton
import com.momens.android.core.designsystem.component.calendar.CalendarSelection
import com.momens.android.core.designsystem.component.calendar.CalendarSelectionMode
import com.momens.android.core.designsystem.component.calendar.MomensCalendar
import com.momens.android.core.designsystem.component.type.MomensCtaType
import com.momens.android.core.designsystem.theme.MomensTheme
import java.time.LocalDate
import java.time.YearMonth

@Composable
fun TaskEditDueDateSection(
    originalDate: LocalDate?,
    onDueDateChange: (LocalDate?) -> Unit,
    modifier: Modifier = Modifier,
) {
    var yearMonth by remember(originalDate) { mutableStateOf(YearMonth.from(originalDate ?: LocalDate.now())) }
    var selection by remember { mutableStateOf<CalendarSelection>(CalendarSelection.None) }
    val selectedDate = (selection as? CalendarSelection.Single)?.date

    Column(
        modifier = modifier.fillMaxWidth(),
    ) {
        Text(
            text = "마감일 수정",
            modifier = Modifier.padding(bottom = 20.dp),
            color = MomensTheme.colors.black,
            style = MomensTheme.typography.bodyB16,
        )

        MomensCalendar(
            yearMonth = yearMonth,
            selectionMode = CalendarSelectionMode.SINGLE,
            selection = selection,
            onSelectionChange = { selection = it },
            onMonthChange = { yearMonth = it },
            originalDate = originalDate,
            modifier = Modifier.padding(bottom = 32.dp),
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            MomensCtaButton(
                onClick = { onDueDateChange(null) },
                modifier = Modifier.weight(1f),
                type = MomensCtaType.CANCEL,
            ) {
                Text(
                    text = "미지정",
                    color = MomensTheme.colors.white,
                    style = MomensTheme.typography.bodyB16,
                )
            }

            MomensCtaButton(
                onClick = { onDueDateChange(selectedDate) },
                modifier = Modifier.weight(1f),
                enabled = selectedDate != null && selectedDate != originalDate,
            ) {
                Text(
                    text = "수정하기",
                    color = MomensTheme.colors.white,
                    style = MomensTheme.typography.bodyB16,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TaskEditDueDateSectionPreview() {
    MomensTheme {
        Box(
            modifier = Modifier
                .background(color = MomensTheme.colors.white)
                .padding(10.dp),
        ) {
            TaskEditDueDateSection(
                originalDate = LocalDate.of(2026, 9, 30),
                onDueDateChange = {},
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TaskEditDueDateSectionEmptyPreview() {
    MomensTheme {
        Box(
            modifier = Modifier
                .background(color = MomensTheme.colors.white)
                .padding(10.dp),
        ) {
            TaskEditDueDateSection(
                originalDate = null,
                onDueDateChange = {},
            )
        }
    }
}
