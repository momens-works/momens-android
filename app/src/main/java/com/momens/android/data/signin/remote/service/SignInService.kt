package com.momens.android.data.signin.remote.service

import com.momens.android.data.signin.remote.dto.request.SignInTokenRequest
import com.momens.android.data.signin.remote.dto.request.TokenRefreshRequest
import com.momens.android.data.signin.remote.dto.response.TokenResponse
import com.momens.android.data.signin.remote.dto.response.MobileBootstrapResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT

interface SignInService {

    @POST("/api/auth/google/token")
    suspend fun postGoogleToken(
        @Body request: SignInTokenRequest,
    ): TokenResponse

    @POST("/api/auth/refresh")
    suspend fun getNewAccessToken(
        @Body request: TokenRefreshRequest,
    ): TokenResponse

    @GET("/api/mobile/bootstrap")
    suspend fun getMobileBootstrap(): MobileBootstrapResponse

    @PUT("/api/mobile/me/onboarding-completion")
    suspend fun completeOnboarding()
}
