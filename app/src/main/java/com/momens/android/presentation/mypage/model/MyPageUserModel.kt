package com.momens.android.presentation.mypage.model

import androidx.compose.runtime.Immutable

@Immutable
data class MyPageUserModel(
    val imgUrl: String?,
    val name: String,
    val email: String,
)
