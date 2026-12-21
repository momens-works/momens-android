package com.momens.android.presentation.mypage

import androidx.compose.runtime.Immutable
import com.momens.android.core.common.state.UiState
import com.momens.android.presentation.mypage.model.MyPageUserModel

@Immutable
data class MyPageUiState(
    val profileState: UiState<MyPageUserModel> = UiState.Loading
)
