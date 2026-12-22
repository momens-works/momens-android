package com.momens.android.presentation.mypage.component

import android.R.attr.description
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.momens.android.core.designsystem.component.modal.MomensModal
import com.momens.android.core.designsystem.theme.MomensTheme

@Composable
fun MyPageLogoutModal(
    isLoading: Boolean,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val (title, description) = if (isLoading) {
        "로그아웃 중입니다." to "로그아웃 중입니다. 잠시만 기다려 주시기 바랍니다."
    } else {
        "로그아웃하시겠습니까?" to "로그아웃하면 이 기기에서 알림을 받을 수 없습니다."
    }

    Dialog(
        onDismissRequest = { if (!isLoading) onDismiss() },
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        MomensModal(
            title = title,
            description = description,
            confirmText = "로그아웃",
            onCancel = onDismiss,
            onConfirm = onConfirm,
            isLoading = isLoading,
            modifier = modifier.padding(horizontal = 20.dp),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun MyPageLogoutModalPreview() {
    MomensTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            MyPageLogoutModal(
                isLoading = false,
                onDismiss = {},
                onConfirm = {},
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MyPageLogoutModalLoadingPreview() {
    MomensTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            MyPageLogoutModal(
                isLoading = true,
                onDismiss = {},
                onConfirm = {},
            )
        }
    }
}
