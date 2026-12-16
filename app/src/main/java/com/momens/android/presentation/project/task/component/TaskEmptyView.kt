package com.momens.android.presentation.project.task.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.momens.android.core.designsystem.component.button.MomensCtaButton
import com.momens.android.core.designsystem.component.emptyview.MomensEmptyView
import com.momens.android.core.designsystem.component.type.MomensCtaType
import com.momens.android.core.designsystem.theme.MomensTheme

@Composable
fun TaskEmptyView(
    onClearFilters: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(modifier = Modifier.weight(1f))
        MomensEmptyView(
            text = "조건에 맞는 태스크가 없습니다",
            textColor = MomensTheme.colors.gray400,
        )
        Spacer(modifier = Modifier.weight(0.5f))
        MomensCtaButton(
            onClick = onClearFilters,
            type = MomensCtaType.RESET,
        ) {
            Text(
                text = "필터 초기화",
                color = MomensTheme.colors.gray700,
                style = MomensTheme.typography.bodyB16,
            )
        }
        Spacer(modifier = Modifier.weight(1f))
    }
}

@Preview(showBackground = true)
@Composable
private fun TaskEmptyViewPreview() {
    MomensTheme {
        TaskEmptyView(
            onClearFilters = {},
            modifier = Modifier.height(600.dp),
        )
    }
}
