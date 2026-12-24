package com.momens.android.presentation.project.task

import com.momens.android.core.common.state.UiState
import com.momens.android.core.designsystem.component.type.ImportantLevel
import com.momens.android.core.local.model.ProjectContextModel
import com.momens.android.core.local.project.ProjectManager
import com.momens.android.data.project.task.remote.datasourceimpl.TaskRemoteDataSourceImpl
import com.momens.android.data.project.task.remote.dto.request.TaskCreateRequest
import com.momens.android.data.project.task.remote.dto.response.CreatedTaskResponse
import com.momens.android.data.project.task.remote.dto.response.TaskBoardResponse
import com.momens.android.data.project.task.remote.dto.response.TaskCreateResponse
import com.momens.android.data.project.task.remote.dto.response.TaskGroupResponse
import com.momens.android.data.project.task.remote.service.TaskService
import com.momens.android.data.project.task.repositoryimpl.TaskRepositoryImpl
import com.momens.android.presentation.project.task.model.MomensTaskButtonType
import kotlinx.collections.immutable.persistentSetOf
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import org.junit.Assert.assertEquals
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class TaskViewModelTest {
    @Test
    fun `creating a task sends all selected roles and displays the returned roles`() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val taskService = FakeTaskService()
            val viewModel = TaskViewModel(
                projectManager = FakeProjectManager(),
                taskRepository = TaskRepositoryImpl(TaskRemoteDataSourceImpl(taskService)),
            )
            viewModel.loadTaskBoard("project-id")
            advanceUntilIdle()

            viewModel.addTask(
                title = "새 태스크",
                roles = persistentSetOf(MomensTaskButtonType.FRONTEND, MomensTaskButtonType.DESIGN),
                priority = ImportantLevel.LOW,
            )
            advanceUntilIdle()

            val request = Json.encodeToJsonElement(TaskCreateRequest.serializer(), taskService.requests.single())
            val requestRoles = request.jsonObject.getValue("roles").jsonArray.map { it.jsonPrimitive.content }
            assertEquals(listOf("design", "frontend"), requestRoles)
            val board = (viewModel.uiState.value as UiState.Success).data
            assertEquals(
                listOf(MomensTaskButtonType.DESIGN, MomensTaskButtonType.FRONTEND),
                board.sections.single().tasks.single().roles,
            )
        } finally {
            Dispatchers.resetMain()
        }
    }

    private class FakeProjectManager : ProjectManager {
        override val currentProjectContext = ProjectContextModel(projectId = "project-id")

        override suspend fun saveProjectContext(projectContext: ProjectContextModel) = error("Unused in test")

        override fun observeProjectContext() = flowOf(currentProjectContext)

        override suspend fun clearProjectContext() = error("Unused in test")
    }

    private class FakeTaskService : TaskService {
        val requests = mutableListOf<TaskCreateRequest>()

        override suspend fun getTaskBoard(projectId: String): TaskBoardResponse = TaskBoardResponse(
            title = "프로젝트 태스크",
            groups = listOf(TaskGroupResponse(groupKey = "todo", label = "투두", count = 0, tasks = emptyList())),
        )

        override suspend fun createTask(projectId: String, request: TaskCreateRequest): TaskCreateResponse {
            requests += request
            return TaskCreateResponse(
                task = CreatedTaskResponse(
                    id = "task-id",
                    projectId = projectId,
                    title = request.title,
                    roles = request.roles,
                    priority = request.priority,
                    status = "todo",
                ),
            )
        }
    }
}
