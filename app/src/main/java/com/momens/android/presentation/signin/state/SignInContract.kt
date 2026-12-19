package com.momens.android.presentation.signin.state

enum class SignInFeedback(val message: String) {
    AUTHENTICATION_FAILED("Google 로그인에 실패했어요. 다시 시도해 주세요."),
    NETWORK_FAILED("인터넷 연결을 확인해 주세요."),
    SERVICE_FAILED("지금은 로그인할 수 없어요. 잠시 후 다시 시도해 주세요."),
}

data class SignInUiState(
    val isLoading: Boolean = false,
)

sealed interface SignInSideEffect {
    data object LaunchGoogleSignIn : SignInSideEffect

    data class ShowSnackbar(val feedback: SignInFeedback) : SignInSideEffect

    data object NavigateToOnboarding : SignInSideEffect

    data object NavigateToSignal : SignInSideEffect
}
