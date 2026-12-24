package com.momens.android.presentation.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.rememberLottieComposition
import com.momens.android.R
import com.momens.android.core.designsystem.theme.MomensTheme
import com.momens.android.presentation.splash.state.SplashSideEffect
import com.momens.android.presentation.splash.viewmodel.SplashViewModel

@Composable
fun SplashRoute(
    paddingValues: PaddingValues,
    navigateToSignal: () -> Unit,
    navigateToOnboarding: () -> Unit,
    navigateToSignIn: () -> Unit,
    viewModel: SplashViewModel = hiltViewModel(),
) {
    LaunchedEffect(viewModel) {
        viewModel.sideEffect.collect { sideEffect ->
            when (sideEffect) {
                SplashSideEffect.NavigateToSignIn ->
                    navigateToSignIn()
                SplashSideEffect.NavigateToOnboarding ->
                    navigateToOnboarding()
                SplashSideEffect.NavigateToSignal ->
                    navigateToSignal()
            }
        }
    }

    SplashScreen(
        paddingValues = paddingValues,
    )
}

@Composable
private fun SplashScreen(
    paddingValues: PaddingValues,
    modifier: Modifier = Modifier,
) {
    val composition by rememberLottieComposition(
        spec = LottieCompositionSpec.RawRes(R.raw.momens_logo_animation),
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(color = MomensTheme.colors.primary100)
            .padding(paddingValues),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.weight(145f))

        LottieAnimation(
            composition = composition,
            iterations = 1,
            modifier = Modifier.width(176.dp),
        )

        Spacer(modifier = Modifier.weight(382f))
    }
}

@Preview(showBackground = true)
@Composable
private fun SplashScreenPreview() {
    MomensTheme {
        Scaffold { innerPadding ->
            SplashScreen(
                paddingValues = innerPadding,
            )
        }
    }
}
