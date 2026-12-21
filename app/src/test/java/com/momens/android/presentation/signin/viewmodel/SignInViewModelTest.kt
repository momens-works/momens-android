package com.momens.android.presentation.signin.viewmodel

import com.momens.android.data.signin.repository.SignInRepository
import com.momens.android.presentation.signin.state.SignInSideEffect
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlinx.coroutines.withTimeout
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SignInViewModelTest {
    @Test
    fun `completed onboarding navigation waits for collector after sign in`() = runTest {
        assertNavigationAfterCollectorStops(true, SignInSideEffect.NavigateToSignal)
    }

    @Test
    fun `incomplete onboarding navigation waits for collector after sign in`() = runTest {
        assertNavigationAfterCollectorStops(false, SignInSideEffect.NavigateToOnboarding)
    }

    private suspend fun kotlinx.coroutines.test.TestScope.assertNavigationAfterCollectorStops(
        onboardingCompleted: Boolean,
        expected: SignInSideEffect,
    ) {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val viewModel = SignInViewModel(FakeSignInRepository(onboardingCompleted)) { true }

            viewModel.onGoogleSignInClick()
            advanceUntilIdle()
            assertEquals(SignInSideEffect.LaunchGoogleSignIn, withTimeout(1_000) { viewModel.sideEffect.first() })
            assertTrue(viewModel.signInState.value.isLoading)

            viewModel.onGoogleSignInResult(Result.success("google-token"))
            advanceUntilIdle()

            assertFalse(viewModel.signInState.value.isLoading)
            assertEquals(expected, withTimeout(1_000) { viewModel.sideEffect.first() })
        } finally {
            Dispatchers.resetMain()
        }
    }

    private class FakeSignInRepository(
        private val onboardingCompleted: Boolean,
    ) : SignInRepository {
        override suspend fun signInWithGoogle(idToken: String): Result<Boolean> = Result.success(onboardingCompleted)

        override suspend fun refreshSession(): Result<Boolean> = error("Unused in test")

        override suspend fun signOut(): Result<Unit> = error("Unused in test")

        override suspend fun completeOnboarding(): Result<Unit> = error("Unused in test")
    }
}
