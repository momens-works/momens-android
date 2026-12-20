package com.momens.android.presentation.project.task.extension

import java.time.LocalDate

fun String.withAdditionalCount(selectedCount: Int): String =
    if (selectedCount > 1) "$this +${selectedCount - 1}" else this

fun LocalDate.toFilterText(): String = "$monthValue/$dayOfMonth"
