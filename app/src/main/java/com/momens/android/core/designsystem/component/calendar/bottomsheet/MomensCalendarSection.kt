package com.momens.android.core.designsystem.component.calendar.bottomsheet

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
fun MomensCalendarSection(
    title: String,
    selectionMode: CalendarSelectionMode,
    originalSelection: CalendarSelection,
    onSelectionConfirm: (CalendarSelection) -> Unit,
    modifier: Modifier = Modifier,
) {
    val originalStartDate = when (originalSelection) {
        CalendarSelection.None -> null
        is CalendarSelection.Single -> originalSelection.date
        is CalendarSelection.Range -> originalSelection.start
    }
    val initialSelection = when (selectionMode) {
        CalendarSelectionMode.SINGLE -> CalendarSelection.None
        CalendarSelectionMode.RANGE -> originalSelection
    }
    var yearMonth by remember(originalSelection) {
        mutableStateOf(YearMonth.from(originalStartDate ?: LocalDate.now()))
    }
    var selection by remember(originalSelection, selectionMode) { mutableStateOf(initialSelection) }

    Column(
        modifier = modifier.fillMaxWidth(),
    ) {
        Text(
            text = title,
            modifier = Modifier.padding(bottom = 20.dp),
            color = MomensTheme.colors.black,
            style = MomensTheme.typography.bodyB16,
        )

        MomensCalendar(
            yearMonth = yearMonth,
            selectionMode = selectionMode,
            selection = selection,
            onSelectionChange = { selection = it },
            onMonthChange = { yearMonth = it },
            originalDate = originalStartDate.takeIf { selectionMode == CalendarSelectionMode.SINGLE },
            modifier = Modifier.padding(bottom = 32.dp),
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            MomensCtaButton(
                onClick = { onSelectionConfirm(CalendarSelection.None) },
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
                onClick = { onSelectionConfirm(selection) },
                modifier = Modifier.weight(1f),
                enabled = selection != CalendarSelection.None && selection != originalSelection,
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
private fun MomensCalendarSectionSinglePreview() {
    MomensTheme {
        Box(
            modifier = Modifier
                .background(color = MomensTheme.colors.white)
                .padding(10.dp),
        ) {
            MomensCalendarSection(
                title = "마감일 수정",
                selectionMode = CalendarSelectionMode.SINGLE,
                originalSelection = CalendarSelection.Single(LocalDate.of(2026, 9, 30)),
                onSelectionConfirm = {},
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DueDateSectionRangePreview() {
    MomensTheme {
        Box(
            modifier = Modifier
                .background(color = MomensTheme.colors.white)
                .padding(10.dp),
        ) {
            MomensCalendarSection(
                title = "마감일 필터",
                selectionMode = CalendarSelectionMode.RANGE,
                originalSelection = CalendarSelection.Range(
                    start = LocalDate.of(2026, 10, 20),
                    end = LocalDate.of(2026, 11, 2),
                ),
                onSelectionConfirm = {},
            )
        }
    }
}
