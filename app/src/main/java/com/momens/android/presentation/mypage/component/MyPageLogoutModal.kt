package com.momens.android.presentation.mypage.component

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
import com.momens.android.presentation.mypage.LogoutModalState

@Composable
fun MyPageLogoutModal(
    isLoading: Boolean,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Dialog(
        onDismissRequest = { if (!isLoading) onDismiss() },
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        MomensModal(
            title = if (isLoading) "로그아웃 중입니다." else "로그아웃하시겠습니까?",
            description = if (isLoading) {
                "로그아웃이 완료될 때까지 잠시만 기다려 주세요."
            } else {
                "로그아웃하면 이 기기에서 알림을 받을 수 없습니다."
            },
            confirmText = "로그아웃",
            onCancel = onDismiss,
            onConfirm = onConfirm,
            isLoading = isLoading,
            modifier = modifier.padding(horizontal = 21.dp),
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
