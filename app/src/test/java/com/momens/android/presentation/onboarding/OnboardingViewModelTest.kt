package com.momens.android.presentation.onboarding

import androidx.lifecycle.SavedStateHandle
import com.momens.android.data.signin.repository.SignInRepository
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlinx.coroutines.withTimeout
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class OnboardingViewModelTest {
    private val mainDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(mainDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `completion event is delivered after collector returns`() = runTest {
        val repository = FakeSignInRepository()
        val viewModel = OnboardingViewModel(repository, SavedStateHandle())
        advanceToCompletionStep(viewModel)

        viewModel.onNextClick()
        repository.completeRequest.complete(Result.success(Unit))
        advanceUntilIdle()

        assertEquals(
            OnboardingSideEffect.NavigateToSignal,
            withTimeout(1_000) { viewModel.sideEffect.first() },
        )
        assertEquals(1, repository.completeCallCount)
    }

    @Test
    fun `failed completion can be retried`() = runTest {
        val repository = FakeSignInRepository()
        val viewModel = OnboardingViewModel(repository, SavedStateHandle())
        advanceToCompletionStep(viewModel)

        viewModel.onNextClick()
        repository.completeRequest.complete(Result.failure(IllegalStateException("failed")))
        advanceUntilIdle()

        assertTrue(viewModel.uiState.value.hasCompletionError)
        assertFalse(viewModel.uiState.value.isCompleting)

        repository.completeRequest = CompletableDeferred()
        viewModel.onNextClick()
        repository.completeRequest.complete(Result.success(Unit))
        advanceUntilIdle()

        assertFalse(viewModel.uiState.value.hasCompletionError)
        assertEquals(2, repository.completeCallCount)
        assertEquals(
            OnboardingSideEffect.NavigateToSignal,
            withTimeout(1_000) { viewModel.sideEffect.first() },
        )
    }

    @Test
    fun `repeated clicks while completing make one request`() = runTest {
        val repository = FakeSignInRepository()
        val viewModel = OnboardingViewModel(repository, SavedStateHandle())
        advanceToCompletionStep(viewModel)

        viewModel.onNextClick()
        advanceUntilIdle()
        viewModel.onNextClick()

        assertTrue(viewModel.uiState.value.isCompleting)
        assertEquals(1, repository.completeCallCount)

        repository.completeRequest.complete(Result.success(Unit))
        advanceUntilIdle()
    }

    private fun advanceToCompletionStep(viewModel: OnboardingViewModel) {
        viewModel.onNextClick()
        assertEquals(OnboardingCoachmarkStep.SIGNAL_CARD, viewModel.uiState.value.step)
    }

    @Test
    fun `coachmark step is restored from saved state`() = runTest {
        val savedStateHandle = SavedStateHandle()
        val repository = FakeSignInRepository()
        OnboardingViewModel(repository, savedStateHandle).onNextClick()

        val restoredViewModel = OnboardingViewModel(repository, savedStateHandle)

        assertEquals(OnboardingCoachmarkStep.SIGNAL_CARD, restoredViewModel.uiState.value.step)
    }

    private class FakeSignInRepository : SignInRepository {
        var completeRequest = CompletableDeferred<Result<Unit>>()
        var completeCallCount = 0

        override suspend fun completeOnboarding(): Result<Unit> {
            completeCallCount++
            return completeRequest.await()
        }

        override suspend fun signInWithGoogle(idToken: String): Result<Boolean> = error("Unused in test")

        override suspend fun refreshSession(): Result<Boolean> = error("Unused in test")

        override suspend fun signOut(): Result<Unit> = error("Unused in test")
    }
}
