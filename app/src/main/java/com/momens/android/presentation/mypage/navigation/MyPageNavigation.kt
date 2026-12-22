package com.momens.android.presentation.mypage.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import com.momens.android.core.common.navigation.Route
import com.momens.android.presentation.mypage.MyPageRoute
import kotlinx.serialization.Serializable

@Serializable
data object MyPage : Route

fun NavController.navigateToMyPage(
    navOptions: NavOptions? = null,
) {
    navigate(
        route = MyPage,
        navOptions = navOptions,
    )
}

fun NavGraphBuilder.myPageNavGraph(
    paddingValues: PaddingValues,
    navigateUp: () -> Unit,
    navigateToSignIn: () -> Unit,
) {
    composable<MyPage> {
        MyPageRoute(
            paddingValues = paddingValues,
            navigateUp = navigateUp,
            navigateToSignIn = navigateToSignIn,
        )
    }
}
