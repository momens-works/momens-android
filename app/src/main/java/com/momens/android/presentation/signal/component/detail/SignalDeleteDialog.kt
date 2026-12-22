package com.momens.android.presentation.signal.component.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.momens.android.core.designsystem.component.modal.MomensModal
import com.momens.android.core.designsystem.theme.MomensTheme

@Composable
fun SignalDeleteDialog(
    onDismiss: () -> Unit,
    onConfirm: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        MomensModal(
            title = "시그널을 삭제하시겠습니까?",
            description = "삭제하면 복구할 수 없습니다.",
            onCancel = onDismiss,
            onConfirm = onConfirm,
            modifier = modifier.padding(horizontal = 20.dp),
        )
    }
}

@Preview(showBackground = false)
@Composable
private fun SignalDeleteDialogPreview() {
    MomensTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MomensTheme.colors.black.copy(alpha = 0.5f)),
            contentAlignment = Alignment.Center,
        ) {
            MomensModal(
                title = "시그널을 삭제하시겠습니까?",
                description = "삭제하면 복구할 수 없습니다.",
                onCancel = {},
                onConfirm = {},
                modifier = Modifier.padding(horizontal = 20.dp),
            )
        }
    }
}
