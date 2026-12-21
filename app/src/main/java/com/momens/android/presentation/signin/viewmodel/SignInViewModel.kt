package com.momens.android.presentation.signin.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.momens.android.core.sdk.google.GoogleSignInCancelledException
import com.momens.android.core.util.suspendRunCatching
import com.momens.android.data.signin.repository.SignInRepository
import com.momens.android.presentation.signin.state.SignInFeedback
import com.momens.android.presentation.signin.state.SignInSideEffect
import com.momens.android.presentation.signin.state.SignInUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import timber.log.Timber
import java.io.IOException
import javax.inject.Inject

@HiltViewModel
class SignInViewModel internal constructor(
    private val signInRepository: SignInRepository,
    private val hasInternetConnection: () -> Boolean,
) : ViewModel() {
    @Inject constructor(
        signInRepository: SignInRepository,
        networkChecker: SignInNetworkChecker,
    ) : this(signInRepository, networkChecker::hasInternetConnection)

    private val _signInState = MutableStateFlow(SignInUiState())
    val signInState: StateFlow<SignInUiState> = _signInState.asStateFlow()

    private val _sideEffect = Channel<SignInSideEffect>(Channel.BUFFERED)
    val sideEffect: Flow<SignInSideEffect> = _sideEffect.receiveAsFlow()

    fun onGoogleSignInClick() {
        if (_signInState.value.isLoading) return

        if (!hasInternetConnection()) {
            showSignInFailure(SignInFeedback.NETWORK_FAILED)
            return
        }

        _signInState.value = SignInUiState(isLoading = true)

        viewModelScope.launch {
            _sideEffect.send(SignInSideEffect.LaunchGoogleSignIn)
        }
    }

    fun onGoogleSignInResult(result: Result<String>) {
        result.fold(
            onSuccess = ::signInWithGoogle,
            onFailure = { throwable ->
                if (throwable is CancellationException) {
                    onGoogleSignInInterrupted()
                    throw throwable
                }
                if (throwable is GoogleSignInCancelledException) {
                    onGoogleSignInInterrupted()
                    return@fold
                }

                val feedback = if (throwable is IOException || !hasInternetConnection()) {
                    SignInFeedback.NETWORK_FAILED
                } else {
                    SignInFeedback.AUTHENTICATION_FAILED
                }
                showSignInFailure(feedback)
            },
        )
    }

    fun onGoogleSignInInterrupted() {
        _signInState.value = SignInUiState()
    }

    private fun showSignInFailure(feedback: SignInFeedback) {
        _signInState.value = SignInUiState()
        viewModelScope.launch {
            _sideEffect.send(SignInSideEffect.ShowSnackbar(feedback))
        }
    }

    private fun signInWithGoogle(idToken: String) {
        viewModelScope.launch {
            suspendRunCatching {
                signInRepository.signInWithGoogle(idToken).getOrThrow()
            }
                .onSuccess { onboardingCompleted ->
                    _signInState.value = SignInUiState()
                    val sideEffect = if (onboardingCompleted) {
                        SignInSideEffect.NavigateToSignal
                    } else {
                        SignInSideEffect.NavigateToOnboarding
                    }
                    _sideEffect.send(sideEffect)
                }
                .onFailure { throwable ->
                    Timber.e(throwable, "Google 로그인 또는 bootstrap 처리 실패")
                    val feedback = when {
                        throwable is IOException -> SignInFeedback.NETWORK_FAILED
                        throwable is HttpException && throwable.code() in listOf(401, 403) ->
                            SignInFeedback.AUTHENTICATION_FAILED

                        else -> SignInFeedback.SERVICE_FAILED
                    }
                    showSignInFailure(feedback)
                }
        }
    }
}
