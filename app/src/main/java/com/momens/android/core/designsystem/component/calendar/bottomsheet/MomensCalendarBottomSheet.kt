package com.momens.android.core.designsystem.component.calendar.bottomsheet

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.momens.android.core.designsystem.component.bottomsheet.MomensBottomSheet
import com.momens.android.core.designsystem.component.calendar.CalendarSelection
import com.momens.android.core.designsystem.component.calendar.CalendarSelectionMode
import com.momens.android.core.designsystem.theme.MomensTheme
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MomensCalendarBottomSheet(
    title: String,
    selectionMode: CalendarSelectionMode,
    originalSelection: CalendarSelection,
    onSelectionConfirm: (CalendarSelection) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    MomensBottomSheet(
        onDismiss = onDismiss,
        modifier = modifier,
    ) {
        MomensCalendarSection(
            title = title,
            selectionMode = selectionMode,
            originalSelection = originalSelection,
            onSelectionConfirm = onSelectionConfirm,
            modifier = Modifier
                .padding(horizontal = 20.dp, vertical = 16.dp),
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
private fun MomensCalendarBottomSheetPreview() {
    MomensTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            MomensCalendarBottomSheet(
                title = "마감일 수정",
                selectionMode = CalendarSelectionMode.SINGLE,
                originalSelection = CalendarSelection.Single(LocalDate.of(2026, 9, 30)),
                onSelectionConfirm = {},
                onDismiss = {},
            )
        }
    }
}
