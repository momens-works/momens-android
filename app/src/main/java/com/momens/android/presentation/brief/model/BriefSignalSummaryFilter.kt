package com.momens.android.presentation.brief.model

import androidx.compose.runtime.Immutable
import com.momens.android.core.model.signal.SignalFilterType
import com.momens.android.data.brief.model.BriefSignalSummaryFilterModel
import com.momens.android.presentation.brief.extension.toFilterType
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList

private val briefFilterOrder = listOf(
    SignalFilterType.ALL,
    SignalFilterType.RISK,
    SignalFilterType.CHANGE,
    SignalFilterType.QUESTION,
    SignalFilterType.DECISION,
)

@Immutable
data class BriefSignalSummaryFilter(
    val type: SignalFilterType,
    val label: String,
    val count: Int,
)

fun BriefSignalSummaryFilterModel.toUiModel(): BriefSignalSummaryFilter {
    val type = key.toFilterType()

    return BriefSignalSummaryFilter(
        type = type,
        label = label.ifBlank { type.name.lowercase().replaceFirstChar(Char::uppercaseChar) },
        count = count,
    )
}

fun ImmutableList<BriefSignalSummaryFilter>.visibleBriefFilters(): ImmutableList<BriefSignalSummaryFilter> =
    filter { it.type == SignalFilterType.ALL || it.count > 0 }
        .sortedBy { briefFilterOrder.indexOf(it.type) }
        .toImmutableList()
