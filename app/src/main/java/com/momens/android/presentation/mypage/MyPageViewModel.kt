package com.momens.android.presentation.mypage

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.momens.android.core.common.extension.updateSuccess
import com.momens.android.core.common.util.successData
import com.momens.android.data.pushdevice.repository.PushDeviceRepository
import com.momens.android.data.signin.repository.SignInRepository
import com.momens.android.presentation.project.taskedit.model.toTaskEditModel
import com.momens.android.presentation.project.taskedit.state.TaskEditSideEffect
import com.momens.android.core.common.state.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MyPageViewModel @Inject constructor(
    private val signInRepository: SignInRepository,
    private val pushDeviceRepository: PushDeviceRepository,
) : ViewModel() {
    private val _state = MutableStateFlow(MyPageUiState())
    val state: StateFlow<MyPageUiState> = _state.asStateFlow()

    private val _sideEffect = MutableSharedFlow<MyPageSideEffect>()
    val sideEffect = _sideEffect.asSharedFlow()

    fun changeAlarm(isOn: Boolean) {
        if (_state.value.isAlarmSwitching) return

        _state.update { it.copy(isAlarmOn = isOn, isAlarmSwitching = true) }

        viewModelScope.launch {
            val result = if (isOn) {
                pushDeviceRepository.registerCurrentDevice()
            } else {
                pushDeviceRepository.deactivateCurrentDevice()
            }

            result.onFailure {
                _state.update { it.copy(isAlarmOn = !isOn) }
            }

            _state.update { it.copy(isAlarmSwitching = false) }
        }
    }

    fun showLogoutModal() {
        _state.update { it.copy(logoutModalState = LogoutModalState.CONFIRM) }
    }

    fun dismissLogoutModal() {
        _state.update { it.copy(logoutModalState = LogoutModalState.HIDDEN) }
    }

    fun logout() {
        if (_state.value.logoutModalState == LogoutModalState.LOADING) return

        viewModelScope.launch {
            _state.update { it.copy(logoutModalState = LogoutModalState.LOADING) }

            signInRepository.signOut()
                .onSuccess {
                    _sideEffect.emit(MyPageSideEffect.NavigateToSignIn)
                }
                .onFailure {
                    _state.update { state -> state.copy(logoutModalState = LogoutModalState.HIDDEN) }
                    _sideEffect.emit(MyPageSideEffect.LogoutFailed(message = "로그아웃하지 못했어요. 다시 시도해 주세요."))
                }
        }
    }
}
