package com.momens.android.presentation.mypage

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.momens.android.R
import com.momens.android.core.designsystem.component.header.MomensHeader
import com.momens.android.core.designsystem.component.snackbar.model.MomensSnackbarModel
import com.momens.android.core.designsystem.component.switch.MomensSwitch
import com.momens.android.core.designsystem.theme.MomensTheme
import com.momens.android.core.designsystem.trigger.LocalGlobalUiEventTrigger
import com.momens.android.core.designsystem.trigger.SnackbarState
import com.momens.android.presentation.mypage.component.MyPageCard
import com.momens.android.presentation.mypage.component.MyPageItem
import com.momens.android.presentation.mypage.component.MyPageLogoutModal
import com.momens.android.presentation.mypage.component.MyPageProfileCard

@Composable
fun MyPageRoute(
    paddingValues: PaddingValues,
    navigateUp: () -> Unit,
    navigateToSignIn: () -> Unit,
    viewModel: MyPageViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val globalUiEvent = LocalGlobalUiEventTrigger.current

    LaunchedEffect(viewModel) {
        viewModel.sideEffect.collect { effect ->
            when (effect) {
                MyPageSideEffect.NavigateToSignIn -> navigateToSignIn()
                is MyPageSideEffect.LogoutFailed -> {
                    globalUiEvent.showSnackbar(
                        SnackbarState(content = MomensSnackbarModel(title = effect.message)),
                    )
                }
            }
        }
    }

    MyPageScreen(
        state = state,
        paddingValues = paddingValues,
        onBackClick = navigateUp,
        onAlarmChange = viewModel::changeAlarm,
        onPrivacyPolicyClick = {},
        onLogoutItemClick = viewModel::showLogoutModal,
        onLogoutDismiss = viewModel::dismissLogoutModal,
        onLogoutConfirm = viewModel::logout,
        onReLoadClick = {},
    )
}

@Composable
private fun MyPageScreen(
    state: MyPageUiState,
    paddingValues: PaddingValues,
    onBackClick: () -> Unit,
    onAlarmChange: (Boolean) -> Unit,
    onPrivacyPolicyClick: () -> Unit,
    onLogoutItemClick: () -> Unit,
    onLogoutDismiss: () -> Unit,
    onLogoutConfirm: () -> Unit,
    onReLoadClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(color = MomensTheme.colors.uiBg)
            .padding(paddingValues),
    ) {
        MomensHeader(
            text = "마이페이지",
            onBackClick = onBackClick,
            backgroundColor = MomensTheme.colors.uiBg,
        )

        Spacer(modifier = Modifier.height(12.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            MyPageProfileCard(
                profile = state.profileState,
                onReLoadClick = onReLoadClick,
            )

            MyPageCard {
                MyPageItem(
                    iconRes = R.drawable.ic_bell,
                    title = "알림설정",
                    trailing = {
                        MomensSwitch(
                            checked = state.isAlarmOn,
                            onCheckedChange = onAlarmChange,
                        )
                    },
                )
            }

            Column {
                Text(
                    text = "계정관리",
                    style = MomensTheme.typography.bodyB14,
                    color = MomensTheme.colors.gray900,
                )

                Spacer(modifier = Modifier.height(12.dp))

                MyPageCard {
                    MyPageItem(
                        iconRes = R.drawable.ic_phone,
                        title = "앱 버전",
                        trailing = {
                            Text(
                                text = "v${state.version}",
                                style = MomensTheme.typography.bodyM12,
                                color = MomensTheme.colors.gray500,
                            )
                        },
                    )

                    HorizontalDivider(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        thickness = 1.dp,
                        color = MomensTheme.colors.gray100,
                    )

                    MyPageItem(
                        iconRes = R.drawable.ic_shield_check,
                        title = "개인정보 처리방침",
                        onClick = onPrivacyPolicyClick,
                        trailing = {
                            Icon(
                                painter = painterResource(R.drawable.ic_down),
                                contentDescription = null,
                                tint = MomensTheme.colors.gray400,
                                modifier = Modifier
                                    .rotate(-90f)
                                    .size(24.dp),
                            )
                        },
                    )
                }
            }

            MyPageCard {
                MyPageItem(
                    iconRes = R.drawable.ic_logout,
                    title = "로그아웃",
                    iconColor = MomensTheme.colors.pointRed,
                    textColor = MomensTheme.colors.pointRed,
                    onClick = onLogoutItemClick,
                )
            }

            Text(
                text = "로그아웃은 이 기기의 세션만 종료하며 프로젝트 데이터와 다른 기기의 로그인은 유지됩니다.",
                style = MomensTheme.typography.captionM10,
                color = MomensTheme.colors.gray400,
            )
        }
    }

    when (state.logoutModalState) {
        LogoutModalState.HIDDEN -> Unit

        LogoutModalState.CONFIRM,
        LogoutModalState.LOADING -> MyPageLogoutModal(
            isLoading = state.logoutModalState == LogoutModalState.LOADING,
            onDismiss = onLogoutDismiss,
            onConfirm = onLogoutConfirm,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun MyPageScreenPreview() {
    MomensTheme {
        MyPageScreen(
            state = MyPageUiState(version = "1.0"),
            paddingValues = PaddingValues(),
            onBackClick = {},
            onAlarmChange = {},
            onPrivacyPolicyClick = {},
            onLogoutItemClick = {},
            onLogoutDismiss = {},
            onLogoutConfirm = {},
            onReLoadClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun MyPageScreenLogoutModalPreview() {
    MomensTheme {
        MyPageScreen(
            state = MyPageUiState(
                version = "1.0",
                logoutModalState = LogoutModalState.CONFIRM,
            ),
            paddingValues = PaddingValues(),
            onBackClick = {},
            onAlarmChange = {},
            onPrivacyPolicyClick = {},
            onLogoutItemClick = {},
            onLogoutDismiss = {},
            onLogoutConfirm = {},
            onReLoadClick = {}
        )
    }
}
