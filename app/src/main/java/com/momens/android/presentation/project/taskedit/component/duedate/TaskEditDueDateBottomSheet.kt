package com.momens.android.presentation.project.taskedit.component.duedate

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.momens.android.core.designsystem.component.bottomsheet.MomensBottomSheet
import com.momens.android.core.designsystem.theme.MomensTheme
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskEditDueDateBottomSheet(
    originalDate: LocalDate?,
    onDueDateChange: (LocalDate?) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    MomensBottomSheet(
        onDismiss = onDismiss,
        modifier = modifier
    ) {
        TaskEditDueDateSection(
            originalDate = originalDate,
            onDueDateChange = onDueDateChange,
            modifier = Modifier
                .padding(horizontal = 20.dp, vertical = 16.dp),
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
private fun TaskEditDueDateBottomSheetPreview() {
    MomensTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            TaskEditDueDateBottomSheet(
                originalDate = LocalDate.of(2026, 9, 30),
                onDueDateChange = {},
                onDismiss = {},
            )
        }
    }
}
