package com.momens.android.core.designsystem.component.indicator

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition
import com.momens.android.R
import com.momens.android.core.designsystem.theme.MomensTheme

@Composable
fun MomensLoadingIndicator(
    modifier: Modifier = Modifier,
) {
    val composition by rememberLottieComposition(
        spec = LottieCompositionSpec.RawRes(R.raw.loading_animation),
    )

    LottieAnimation(
        composition = composition,
        modifier = modifier
            .height(17.dp)
            .width(60.dp),
        iterations = LottieConstants.IterateForever,
    )
}

@Preview(showBackground = true)
@Composable
private fun MomensLoadingIndicatorPreview() {
    MomensTheme {
        MomensLoadingIndicator()
    }
}
