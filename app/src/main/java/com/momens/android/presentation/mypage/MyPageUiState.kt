package com.momens.android.presentation.mypage

import androidx.compose.runtime.Immutable
import com.momens.android.BuildConfig
import com.momens.android.core.common.state.UiState
import com.momens.android.presentation.mypage.model.MyPageUserModel

@Immutable
data class MyPageUiState(
    val profileState: UiState<MyPageUserModel> = UiState.Loading,
    val isAlarmOn: Boolean = true,
    val isAlarmSwitching: Boolean = false,
    val version: String = BuildConfig.VERSION_NAME,
    val logoutModalState: LogoutModalState = LogoutModalState.HIDDEN,
)

enum class LogoutModalState { HIDDEN, CONFIRM, LOADING }

sealed interface MyPageSideEffect {
    data object NavigateToSignIn : MyPageSideEffect
    data class LogoutFailed(val message: String) : MyPageSideEffect
}
