package com.momens.android.core.common.extension

import java.time.LocalDate
import java.time.format.DateTimeFormatter

private val monthDayFormatter = DateTimeFormatter.ofPattern("MM/dd")

fun LocalDate.toMonthDay(): String = format(monthDayFormatter)
