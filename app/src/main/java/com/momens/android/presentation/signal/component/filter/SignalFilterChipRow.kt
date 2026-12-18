package com.momens.android.presentation.signal.component.filter

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.momens.android.core.designsystem.component.button.MomensChipButton
import com.momens.android.core.designsystem.component.type.MomensChipButtonType
import com.momens.android.core.designsystem.theme.MomensTheme
import com.momens.android.core.model.signal.SignalFilterType
import kotlinx.collections.immutable.persistentListOf

private val signalFilterTypes = persistentListOf(
    SignalFilterType.ALL,
    SignalFilterType.RISK,
    SignalFilterType.QUESTION,
    SignalFilterType.CHANGE,
    SignalFilterType.DECISION,
)

@Composable
fun SignalFilterChipRow(
    selectedFilterType: SignalFilterType,
    onFilterClick: (SignalFilterType) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyRow(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(
            items = signalFilterTypes,
            key = { filterType -> filterType },
        ) { filterType ->
            MomensChipButton(
                label = filterType.signalLabel(),
                type = signalChipButtonType(isSelected = filterType == selectedFilterType),
                onClick = { onFilterClick(filterType) },
            )
        }
    }
}

private fun SignalFilterType.signalLabel(): String = when (this) {
    SignalFilterType.ALL -> "All"
    SignalFilterType.RISK -> "Risk"
    SignalFilterType.QUESTION -> "Question"
    SignalFilterType.CHANGE -> "Change"
    SignalFilterType.DECISION -> "Decision"
}

@Composable
private fun signalChipButtonType(isSelected: Boolean) = MomensChipButtonType(
    containerColor = if (isSelected) MomensTheme.colors.primary100 else MomensTheme.colors.white,
    contentColor = if (isSelected) MomensTheme.colors.white else MomensTheme.colors.gray400,
    textStyle = MomensTheme.typography.bodyB12,
)

@Preview(showBackground = true)
@Composable
private fun SignalFilterChipRowPreview() {
    MomensTheme {
        SignalFilterChipRow(
            selectedFilterType = SignalFilterType.ALL,
            onFilterClick = {},
        )
    }
}
