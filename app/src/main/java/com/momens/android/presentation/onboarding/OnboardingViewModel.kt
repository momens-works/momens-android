package com.momens.android.presentation.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.momens.android.data.signin.repository.SignInRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import timber.log.Timber

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val signInRepository: SignInRepository,
) : ViewModel() {

    private val _sideEffect = MutableSharedFlow<OnboardingSideEffect>()
    val sideEffect: SharedFlow<OnboardingSideEffect> = _sideEffect.asSharedFlow()

    private val _uiState = MutableStateFlow(OnboardingUiState())
    val uiState: StateFlow<OnboardingUiState> = _uiState.asStateFlow()

    fun onNextClick() {
        if (_uiState.value.isCompleting) return

        when (_uiState.value.step) {
            OnboardingCoachmarkStep.SIGNAL_TITLE -> {
                _uiState.update { it.copy(step = OnboardingCoachmarkStep.SIGNAL_CARD) }
            }

            OnboardingCoachmarkStep.SIGNAL_CARD -> {
                _uiState.update { it.copy(step = OnboardingCoachmarkStep.MINSU_SUGGESTION) }
            }

            OnboardingCoachmarkStep.MINSU_SUGGESTION -> completeOnboarding()
        }
    }

    private fun completeOnboarding() {
        _uiState.update { it.copy(isCompleting = true, hasCompletionError = false) }

        viewModelScope.launch {
            signInRepository.completeOnboarding()
                .onSuccess {
                    _sideEffect.emit(OnboardingSideEffect.NavigateToSignal)
                }
                .onFailure { throwable ->
                    Timber.e(throwable, "온보딩 완료 기록 실패")
                    _uiState.update {
                        it.copy(isCompleting = false, hasCompletionError = true)
                    }
                }
        }
    }
}
