package com.momens.android.presentation.onboarding

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.momens.android.data.signin.repository.SignInRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import timber.log.Timber

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val signInRepository: SignInRepository,
    private val savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val _sideEffect = Channel<OnboardingSideEffect>(Channel.BUFFERED)
    val sideEffect: Flow<OnboardingSideEffect> = _sideEffect.receiveAsFlow()

    private val _uiState = MutableStateFlow(
        OnboardingUiState(step = savedStateHandle[STEP_KEY] ?: OnboardingCoachmarkStep.SIGNAL_TITLE),
    )
    val uiState: StateFlow<OnboardingUiState> = _uiState.asStateFlow()

    fun onNextClick() {
        if (_uiState.value.isCompleting) return

        when (_uiState.value.step) {
            OnboardingCoachmarkStep.SIGNAL_TITLE -> {
                savedStateHandle[STEP_KEY] = OnboardingCoachmarkStep.SIGNAL_CARD
                _uiState.update { it.copy(step = OnboardingCoachmarkStep.SIGNAL_CARD) }
            }

            OnboardingCoachmarkStep.SIGNAL_CARD -> completeOnboarding()
        }
    }

    private fun completeOnboarding() {
        _uiState.update { it.copy(isCompleting = true, hasCompletionError = false) }

        viewModelScope.launch {
            signInRepository.completeOnboarding()
                .onSuccess {
                    _sideEffect.send(OnboardingSideEffect.NavigateToSignal)
                }
                .onFailure { throwable ->
                    Timber.e(throwable, "온보딩 완료 기록 실패")
                    _uiState.update {
                        it.copy(isCompleting = false, hasCompletionError = true)
                    }
                }
        }
    }

    private companion object {
        const val STEP_KEY = "onboarding_step"
    }
}
