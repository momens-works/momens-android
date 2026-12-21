package com.momens.android.presentation.project.task.extension

import com.momens.android.core.designsystem.component.calendar.CalendarSelection
import java.time.LocalDate

fun String.withAdditionalCount(selectedCount: Int): String =
    if (selectedCount > 1) "$this +${selectedCount - 1}" else this

fun LocalDate.toFilterText(): String = "$monthValue/$dayOfMonth"

fun CalendarSelection.toFilterText(): String? = when (this) {
    CalendarSelection.None -> null
    is CalendarSelection.Single -> date.toFilterText()
    is CalendarSelection.Range -> "${start.toFilterText()}-${end.toFilterText()}"
}
