package com.momens.android.presentation.splash

import com.momens.android.data.signin.repository.SignInRepository
import com.momens.android.presentation.splash.state.SplashSideEffect
import com.momens.android.presentation.splash.viewmodel.SplashViewModel
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.Assert.assertEquals
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SplashViewModelTest {
    @Test
    fun `completed onboarding navigates to signal after session refresh`() = runTest {
        assertNavigation(Result.success(true), SplashSideEffect.NavigateToSignal)
    }

    @Test
    fun `incomplete onboarding navigates to onboarding after session refresh`() = runTest {
        assertNavigation(Result.success(false), SplashSideEffect.NavigateToOnboarding)
    }

    @Test
    fun `failed session refresh navigates to sign in`() = runTest {
        assertNavigation(Result.failure(IllegalStateException()), SplashSideEffect.NavigateToSignIn)
    }

    private suspend fun kotlinx.coroutines.test.TestScope.assertNavigation(
        refreshResult: Result<Boolean>,
        expected: SplashSideEffect,
    ) {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val viewModel = SplashViewModel(FakeSignInRepository(refreshResult))
            val event = async(start = CoroutineStart.UNDISPATCHED) { viewModel.sideEffect.first() }

            advanceUntilIdle()

            assertEquals(expected, event.await())
        } finally {
            Dispatchers.resetMain()
        }
    }

    private class FakeSignInRepository(
        private val refreshResult: Result<Boolean>,
    ) : SignInRepository {
        override suspend fun refreshSession(): Result<Boolean> = refreshResult

        override suspend fun signInWithGoogle(idToken: String): Result<Boolean> = error("Unused in test")

        override suspend fun signOut(): Result<Unit> = error("Unused in test")

        override suspend fun completeOnboarding(): Result<Unit> = error("Unused in test")
    }
}
