package com.momens.android.presentation.project.taskedit.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.momens.android.core.common.extension.updateSuccess
import com.momens.android.core.common.state.UiState
import com.momens.android.core.common.util.successData
import com.momens.android.core.designsystem.component.type.ImportantLevel
import com.momens.android.core.designsystem.component.type.MomensStatusEditType
import com.momens.android.core.local.project.ProjectManager
import com.momens.android.data.project.taskdetail.repository.TaskDetailRepository
import com.momens.android.data.project.taskedit.repository.TaskEditRepository
import com.momens.android.presentation.project.model.Assignee
import com.momens.android.presentation.project.model.TaskRole
import com.momens.android.presentation.project.model.toAssignee
import com.momens.android.presentation.project.taskdetail.model.toUiModel
import com.momens.android.presentation.project.taskedit.model.ChecklistItemState
import com.momens.android.presentation.project.taskedit.model.toEditTask
import com.momens.android.presentation.project.taskedit.model.toTaskEditModel
import com.momens.android.presentation.project.taskedit.navigation.TaskEdit
import com.momens.android.presentation.project.taskedit.state.TaskEditSideEffect
import com.momens.android.presentation.project.taskedit.state.TaskEditState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class TaskEditViewModel @Inject constructor(
    projectManager: ProjectManager,
    savedStateHandle: SavedStateHandle,
    private val taskEditRepository: TaskEditRepository,
    private val taskDetailRepository: TaskDetailRepository,
) : ViewModel() {
    val projectContext = projectManager.observeProjectContext().stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = projectManager.currentProjectContext,
    )

    private val taskId: String = savedStateHandle.toRoute<TaskEdit>().taskId
    private val cachedTask = taskDetailRepository.cachedTaskDetail.value
        ?.takeIf { it.id == taskId }
        ?.let { it.toUiModel().toEditTask(title = it.title, purpose = it.purpose, dueDate = it.dueDate) }

    private val _state = MutableStateFlow<UiState<TaskEditState>>(
        if (cachedTask != null) {
            UiState.Success(TaskEditState(task = cachedTask, assignees = persistentListOf()))
        } else {
            UiState.Loading
        },
    )
    val state = _state.asStateFlow()

    private val _sideEffect = MutableSharedFlow<TaskEditSideEffect>()
    val sideEffect = _sideEffect.asSharedFlow()

    init {
        if (cachedTask == null) loadTask()
    }

    private fun loadTask() {
        viewModelScope.launch {
            taskDetailRepository.getTaskDetail(taskId = taskId)
                .onSuccess { detail ->
                    _state.value = UiState.Success(
                        TaskEditState(
                            task = detail.toUiModel().toEditTask(
                                title = detail.title,
                                purpose = detail.purpose,
                                dueDate = detail.dueDate,
                            ),
                            assignees = persistentListOf(),
                        ),
                    )
                }
                .onFailure {
                    _state.value = UiState.Failure
                    _sideEffect.emit(TaskEditSideEffect.ShowSnackBar(message = "태스크 정보를 불러보지 못했습니다."))
                }
        }
    }

    fun changeRole(role: TaskRole) {
        val currentRoles = _state.value.successData?.task?.originalRoles ?: return

        if (currentRoles.singleOrNull() == role) {
            viewModelScope.launch {
                _sideEffect.emit(
                    TaskEditSideEffect.ShowSnackBar(
                        message = "역할은 1개 이상 선택해야 합니다.",
                    ),
                )
            }
            return
        }

        _state.updateSuccess { taskEditState ->
            val roles = taskEditState.task.originalRoles
            val newRoles = if (role in roles) {
                roles - role
            } else {
                (roles + role).sortedBy { it.ordinal }
            }
            taskEditState.copy(task = taskEditState.task.copy(originalRoles = newRoles.toImmutableList()))
        }
    }

    fun changePriority(priority: ImportantLevel) {
        val currentPriority = _state.value.successData?.task?.priority ?: return

        if (currentPriority == priority) {
            viewModelScope.launch {
                _sideEffect.emit(
                    TaskEditSideEffect.ShowSnackBar(
                        message = "우선순위는 1개 이상 선택해야 합니다.",
                    ),
                )
            }
            return
        }

        _state.updateSuccess { taskEditState ->
            taskEditState.copy(task = taskEditState.task.copy(priority = priority))
        }
    }

    fun changeStatus(status: MomensStatusEditType) {
        _state.updateSuccess { taskEditState ->
            taskEditState.copy(task = taskEditState.task.copy(status = status))
        }
    }

    fun changeDueDate(dueDate: LocalDate?) {
        _state.updateSuccess { taskEditState ->
            taskEditState.copy(task = taskEditState.task.copy(dueDate = dueDate))
        }
    }

    fun addChecklistItem() {
        val currentTask = _state.value.successData?.task ?: return

        if (currentTask.checklistTotalCount >= 5) {
            viewModelScope.launch {
                _sideEffect.emit(
                    TaskEditSideEffect.ShowSnackBar(
                        message = "항목은 최대 5개까지 등록할 수 있습니다.",
                    ),
                )
            }
            return
        }

        _state.updateSuccess { taskEditState ->
            val newItem = ChecklistItemState(
                id = null,
                localId = UUID.randomUUID().toString(),
                title = "",
                completed = false,
            )
            taskEditState.copy(
                task = taskEditState.task.copy(
                    checklist = taskEditState.task.checklist.add(newItem),
                ),
            )
        }
    }

    fun clearChecklistItem(localId: String) {
        _state.updateSuccess { taskEditState ->
            taskEditState.copy(
                task = taskEditState.task.copy(
                    checklist = taskEditState.task.checklist.removeAll { it.localId == localId },
                ),
            )
        }
    }

    fun updateChecklistTitle(localId: String, title: String) {
        _state.updateSuccess { taskEditState ->
            taskEditState.copy(
                task = taskEditState.task.copy(
                    checklist = taskEditState.task.checklist.map {
                        if (it.localId == localId) it.copy(title = title) else it
                    }.toPersistentList(),
                ),
            )
        }
    }

    fun changeCheck(localId: String, checked: Boolean) {
        _state.updateSuccess { taskEditState ->
            taskEditState.copy(
                task = taskEditState.task.copy(
                    checklist = taskEditState.task.checklist.map {
                        if (it.localId == localId) it.copy(completed = checked) else it
                    }.toPersistentList(),
                ),
            )
        }
    }

    fun reorderChecklist(fromIndex: Int, toIndex: Int) {
        _state.updateSuccess { taskEditState ->
            val checklist = taskEditState.task.checklist
            if (fromIndex !in checklist.indices || toIndex !in checklist.indices) {
                return@updateSuccess taskEditState
            }

            val reordered = checklist.toMutableList().apply {
                add(toIndex, removeAt(fromIndex))
            }.toPersistentList()

            taskEditState.copy(task = taskEditState.task.copy(checklist = reordered))
        }
    }

    fun updateAssignee(assignee: Assignee?) {
        _state.updateSuccess { it.copy(task = it.task.copy(assignee = assignee)) }
    }

    fun getAssignees(search: String) {
        viewModelScope.launch {
            val projectId = projectContext.value.projectId ?: run {
                _sideEffect.emit(TaskEditSideEffect.ShowSnackBar(message = "프로젝트 정보를 불러오지 못했습니다."))
                return@launch
            }

            taskEditRepository.getTaskEditMembers(
                projectId = projectId,
                query = search.ifBlank { null },
            ).onSuccess { response ->
                _state.updateSuccess {
                    it.copy(
                        assignees = response.map { member ->
                            member.toAssignee()
                        }.toImmutableList(),
                    )
                }
            }.onFailure { throwable ->
                _sideEffect.emit(
                    TaskEditSideEffect.ShowSnackBar(message = throwable.message ?: "담당자 검색에 실패했습니다."),
                )
            }
        }
    }

    fun navigateUp() {
        viewModelScope.launch {
            _sideEffect.emit(TaskEditSideEffect.NavigateUp)
        }
    }

    fun saveTask(title: String, purpose: String) {
        if (_state.value.successData?.isSaving == true) return

        _state.updateSuccess {
            it.copy(
                task = it.task.copy(titleState = title.ifBlank { "새 태스크" }, purposeState = purpose),
                isSaving = true,
            )
        }

        val task = _state.value.successData?.task ?: return

        viewModelScope.launch {
            taskEditRepository.patchTaskEdit(
                taskId = taskId,
                request = task.toTaskEditModel(),
            ).onSuccess {
                _sideEffect.emit(
                    TaskEditSideEffect.ShowSnackBar(
                        message = "저장되었습니다.",
                    ),
                )
                _sideEffect.emit(TaskEditSideEffect.NavigateUp)
            }.onFailure {
                _sideEffect.emit(
                    TaskEditSideEffect.ShowSnackBar(
                        message = "저장에 실패했습니다.",
                    ),
                )
            }
            _state.updateSuccess { it.copy(isSaving = false) }
        }
    }
}
