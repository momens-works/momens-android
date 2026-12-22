package com.momens.android.presentation.signal.model

enum class SignalTabStatus(
    val title: String,
) {
    NEEDS_REVIEW(title = "확인 필요"),
    REVIEWED(title = "검토 완료"),
}
