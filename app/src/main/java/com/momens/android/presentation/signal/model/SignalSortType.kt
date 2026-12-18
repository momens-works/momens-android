package com.momens.android.presentation.signal.model

enum class SignalSortType(
    val label: String,
) {
    URGENCY(label = "민수 시급도순"),
    LATEST(label = "최신순"),
    OLDEST(label = "오래된 순"),
}
