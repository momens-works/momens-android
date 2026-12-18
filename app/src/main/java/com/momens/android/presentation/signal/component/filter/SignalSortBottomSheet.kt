package com.momens.android.presentation.signal.component.filter

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.momens.android.core.common.extension.noRippleClickable
import com.momens.android.core.designsystem.component.bottomsheet.MomensBottomSheet
import com.momens.android.core.designsystem.theme.MomensTheme
import com.momens.android.presentation.signal.model.SignalSortType

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignalSortBottomSheet(
    selectedSortType: SignalSortType,
    onSortSelect: (SignalSortType) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    MomensBottomSheet(
        onDismiss = onDismiss,
        modifier = modifier,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp),
        ) {
            Text(
                text = "시그널 정렬",
                modifier = Modifier.padding(bottom = 20.dp),
                color = MomensTheme.colors.black,
                style = MomensTheme.typography.bodyB16,
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                SignalSortType.entries.forEach { sortType ->
                    SignalSortOption(
                        sortType = sortType,
                        isSelected = sortType == selectedSortType,
                        onClick = { onSortSelect(sortType) },
                    )
                }
            }
        }
    }
}

@Composable
private fun SignalSortOption(
    sortType: SignalSortType,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val backgroundColor = if (isSelected) MomensTheme.colors.primary10 else MomensTheme.colors.white
    val contentColor = if (isSelected) MomensTheme.colors.primary100 else MomensTheme.colors.gray500

    Text(
        text = sortType.label,
        modifier = modifier
            .fillMaxWidth()
            .noRippleClickable(onClick = onClick)
            .background(color = backgroundColor, shape = RoundedCornerShape(8.dp))
            .padding(horizontal = 12.dp, vertical = 8.dp),
        color = contentColor,
        style = MomensTheme.typography.captionM11,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
private fun SignalSortBottomSheetPreview() {
    MomensTheme {
        var sortType by remember { mutableStateOf(SignalSortType.LATEST) }

        Box(modifier = Modifier.fillMaxSize()) {
            SignalSortBottomSheet(
                selectedSortType = sortType,
                onSortSelect = { sortType = it },
                onDismiss = {},
            )
        }
    }
}
