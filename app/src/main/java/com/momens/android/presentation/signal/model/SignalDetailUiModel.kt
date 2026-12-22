package com.momens.android.presentation.signal.model

import androidx.compose.runtime.Immutable
import com.momens.android.core.designsystem.component.type.SignalTagType
import com.momens.android.data.signal.model.SignalDetailModel
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@Immutable
data class SignalDetailUiModel(
    val id: String,
    val type: SignalTagType,
    val title: String,
    val impact: String,
    val minsuSuggestion: String = "",
    val evidences: ImmutableList<SignalEvidenceUiModel> = persistentListOf(),
)

fun SignalDetailModel.toUiModel(): SignalDetailUiModel = SignalDetailUiModel(
    id = id,
    type = type.toUiType(),
    title = title,
    impact = impact.orEmpty(),
    minsuSuggestion = minsuSuggestion.orEmpty(),
    evidences = evidence.toUiModels(),
)
