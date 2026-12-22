package com.momens.android.presentation.project.taskdetail.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import coil3.util.CoilUtils.result
import com.momens.android.core.common.extension.updateSuccess
import com.momens.android.core.common.state.UiState
import com.momens.android.core.common.util.successData
import com.momens.android.data.project.taskdetail.repository.TaskDetailRepository
import com.momens.android.presentation.project.model.toUiModel
import com.momens.android.presentation.project.taskdetail.model.toUiModel
import com.momens.android.presentation.project.taskdetail.navigation.TaskDetail
import com.momens.android.presentation.project.taskdetail.state.TaskDetailSideEffect
import com.momens.android.presentation.project.taskdetail.state.TaskDetailState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.toPersistentList
import kotlinx.collections.immutable.toPersistentSet
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import javax.inject.Inject

@HiltViewModel
class TaskDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val taskDetailRepository: TaskDetailRepository,
) : ViewModel() {
    val taskId: String = savedStateHandle.toRoute<TaskDetail>().taskId

    private val _state = MutableStateFlow<UiState<TaskDetailState>>(UiState.Loading)
    val state: StateFlow<UiState<TaskDetailState>> = _state.asStateFlow()

    private val _sideEffect = Channel<TaskDetailSideEffect>(Channel.BUFFERED)
    val sideEffect = _sideEffect.receiveAsFlow()

    fun loadTaskDetail() {
        viewModelScope.launch {
            taskDetailRepository.getTaskDetail(taskId = taskId)
                .onSuccess { detail ->
                    _state.update { currentState ->
                        val currentData = currentState.successData ?: TaskDetailState()
                        UiState.Success(
                            currentData.copy(taskDetail = detail.toUiModel()),
                        )
                    }
                }
                .onFailure {
                    if (_state.value !is UiState.Success) {
                        _state.value = UiState.Failure
                    }
                    _sideEffect.send(TaskDetailSideEffect.ShowSnackbar(message = "태스크를 불러오지 못했습니다."))
                }
        }
    }

    fun setDeleteConfirmationVisible(visible: Boolean) {
        _state.updateSuccess { current ->
            if (current.isDeleting || (visible && current.taskDetail?.canDelete != true)) {
                current
            } else {
                current.copy(isDeleteConfirmationVisible = visible, deleteError = null)
            }
        }
    }

    fun deleteTask() {
        val current = _state.value.successData ?: return
        val task = current.taskDetail ?: return
        if (!current.isDeleteConfirmationVisible || current.isDeleting || !task.canDelete) return
        if (current.mutatingChecklistItemIds.isNotEmpty()) return

        _state.updateSuccess { it.copy(isDeleting = true, deleteError = null) }
        viewModelScope.launch {
            taskDetailRepository.deleteTask(taskId = taskId, version = task.version)
                .onSuccess {
                    _state.updateSuccess { it.copy(isDeleteConfirmationVisible = false) }
                    _sideEffect.send(TaskDetailSideEffect.NavigateAfterDelete)
                }
                .onFailure { error ->
                    val status = (error as? HttpException)?.code()
                    if (status == 409) {
                        _state.updateSuccess { it.copy(isDeleting = false, isDeleteConfirmationVisible = false) }
                        loadTaskDetail()
                        _sideEffect.send(
                            TaskDetailSideEffect.ShowSnackbar("태스크가 변경됐어요. 내용을 확인한 뒤 다시 시도해 주세요."),
                        )
                    } else {
                        val message = when (status) {
                            403 -> "이 태스크를 삭제할 권한이 없어요."
                            404 -> "이미 삭제됐거나 찾을 수 없는 태스크예요."
                            else -> "태스크를 삭제하지 못했어요. 다시 시도해 주세요."
                        }
                        _state.updateSuccess { it.copy(isDeleting = false, deleteError = message) }
                    }
                }
        }
    }

    fun toggleChecklistItem(itemId: String, completed: Boolean) {
        val state = _state.value.successData ?: return
        if (state.isDeleting || itemId in state.mutatingChecklistItemIds) return
        val previousChecklist = state.taskDetail?.checklist ?: return

        _state.updateSuccess { current ->
            val optimisticItems = previousChecklist.items.map { item ->
                if (item.id == itemId) item.copy(completed = completed) else item
            }.toPersistentList()

            current.copy(
                taskDetail = current.taskDetail?.copy(
                    checklist = previousChecklist.copy(
                        completedCount = if (completed) previousChecklist.completedCount + 1
                        else previousChecklist.completedCount - 1,
                        items = optimisticItems,
                    ),
                ),
                mutatingChecklistItemIds = (current.mutatingChecklistItemIds + itemId).toPersistentSet(),
            )
        }

        viewModelScope.launch {
            taskDetailRepository.updateChecklistItem(
                taskId = taskId,
                itemId = itemId,
                completed = completed,
            )
                .onSuccess { result ->
                    _state.updateSuccess { current ->
                        val currentChecklist = current.taskDetail?.checklist ?: return@updateSuccess current
                        val newItems = currentChecklist.items
                            .map { if (it.id == result.item.id) result.item.toUiModel() else it }
                            .toPersistentList()

                        current.copy(
                            taskDetail = current.taskDetail?.copy(
                                checklist = currentChecklist.copy(
                                    completedCount = newItems.count {it.completed},
                                    totalCount = result.totalCount,
                                    items = currentChecklist.items
                                        .map { if (it.id == result.item.id) result.item.toUiModel() else it }
                                        .toPersistentList(),
                                ),
                            ),
                        )
                    }
                }
                .onFailure {
                    _state.updateSuccess { current ->
                        val currentChecklist = current.taskDetail?.checklist ?: return@updateSuccess current
                        val rollBackItems = currentChecklist.items
                            .map { if (it.id == itemId) it.copy(completed = !completed) else it }
                            .toPersistentList()

                        current.copy(
                            taskDetail = current.taskDetail?.copy(
                                checklist = currentChecklist.copy(
                                    completedCount = rollBackItems.count { it.completed },
                                    items = rollBackItems
                                ),
                            ),
                        )
                    }
                    _sideEffect.send(TaskDetailSideEffect.ShowSnackbar(message = "완료 상태 변경에 실패했습니다."))
                }
            _state.updateSuccess { current ->
                current.copy(mutatingChecklistItemIds = (current.mutatingChecklistItemIds - itemId).toPersistentSet())
            }
        }
    }
}
