package com.momens.android.presentation.loading

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.momens.android.core.designsystem.component.indicator.MomensLoadingIndicator
import com.momens.android.core.designsystem.theme.MomensTheme

@Composable
fun LoadingScreen(
    modifier: Modifier = Modifier,
    background: Color = MomensTheme.colors.uiBg,
    text: String? = null,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(color = background),
    ) {
        Spacer(modifier = Modifier.weight(265f))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 100.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(30.dp),
        ) {
            MomensLoadingIndicator()

            if (text != null) {
                Text(
                    text = text,
                    style = MomensTheme.typography.titleB20,
                    color = MomensTheme.colors.primary100,
                )
            }
        }

        Spacer(modifier = Modifier.weight(340f))
    }
}

@Preview(showBackground = true)
@Composable
private fun LoadingScreenPreview() {
    MomensTheme {
        LoadingScreen(
            modifier = Modifier.fillMaxSize(),
        )
    }
}
