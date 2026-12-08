package com.momens.android.data.signin.repository

interface SignInRepository {
    suspend fun signInWithGoogle(
        idToken: String,
    ): Result<Boolean>

    suspend fun refreshSession(): Result<Unit>

    suspend fun signOut(): Result<Unit>

    suspend fun completeOnboarding(): Result<Unit>
}
