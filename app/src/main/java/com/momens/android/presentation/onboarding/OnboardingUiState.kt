package com.momens.android.presentation.onboarding

data class OnboardingUiState(
    val step: OnboardingCoachmarkStep = OnboardingCoachmarkStep.SIGNAL_TITLE,
    val isCompleting: Boolean = false,
    val hasCompletionError: Boolean = false,
)
