package com.momens.android.presentation.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.momens.android.data.signin.repository.SignInRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import timber.log.Timber

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val signInRepository: SignInRepository,
) : ViewModel() {

    private val _sideEffect = MutableSharedFlow<OnboardingSideEffect>()
    val sideEffect: SharedFlow<OnboardingSideEffect> = _sideEffect.asSharedFlow()

    fun completeOnboarding() {
        viewModelScope.launch {
            signInRepository.completeOnboarding()
                .onSuccess {
                    _sideEffect.emit(OnboardingSideEffect.NavigateToSignal)
                }
                .onFailure { throwable ->
                    Timber.e(throwable, "온보딩 완료 기록 실패")
                }
        }
    }
}
