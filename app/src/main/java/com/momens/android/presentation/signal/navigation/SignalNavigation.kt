package com.momens.android.presentation.signal.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import com.momens.android.core.common.navigation.MainTabRoute
import com.momens.android.presentation.signal.SignalRoute
import kotlinx.serialization.Serializable

@Serializable
data object Signal : MainTabRoute

fun NavController.navigateToSignal(
    navOptions: NavOptions? = null,
) {
    navigate(
        route = Signal,
        navOptions = navOptions,
    )
}

fun NavGraphBuilder.signalNavGraph(
    paddingValues: PaddingValues,
    pendingSignalId: String? = null,
    onPendingSignalConsumed: () -> Unit = {},
    navigateToTaskDetail: (String) -> Unit,
    navigateToMyPage: () -> Unit,
) {
    composable<Signal> {
        SignalRoute(
            paddingValues = paddingValues,
            pendingSignalId = pendingSignalId,
            onPendingSignalConsumed = onPendingSignalConsumed,
            navigateToTaskDetail = navigateToTaskDetail,
            navigateToMyPage = navigateToMyPage,
        )
    }
}
