package com.momens.android.presentation.signal

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.momens.android.core.common.extension.collectSideEffect
import com.momens.android.core.common.extension.rememberMinDurationUiState
import com.momens.android.core.common.state.UiState
import com.momens.android.core.designsystem.component.emptyview.MomensEmptyView
import com.momens.android.core.designsystem.component.header.MomensDefaultHeader
import com.momens.android.core.designsystem.component.pagetitle.MomensPageTitle
import com.momens.android.core.designsystem.component.snackbar.model.MomensSnackbarModel
import com.momens.android.core.designsystem.component.type.MomensSnackbarType
import com.momens.android.core.designsystem.theme.MomensTheme
import com.momens.android.core.designsystem.trigger.LocalGlobalUiEventTrigger
import com.momens.android.core.designsystem.trigger.SnackbarState
import com.momens.android.core.model.signal.SignalFilterType
import com.momens.android.presentation.loading.LoadingScreen
import com.momens.android.presentation.signal.component.SignalList
import com.momens.android.presentation.signal.component.detail.SignalDetailBottomSheet
import com.momens.android.presentation.signal.component.filter.SignalFilterHeader
import com.momens.android.presentation.signal.component.filter.SignalSortBottomSheet
import com.momens.android.presentation.signal.model.SignalSortType
import com.momens.android.presentation.signal.model.SignalTabStatus
import com.momens.android.presentation.signal.state.SignalSideEffect
import com.momens.android.presentation.signal.state.SignalState
import com.momens.android.presentation.signal.viewmodel.SignalViewModel
import kotlinx.coroutines.launch

@Composable
fun SignalRoute(
    paddingValues: PaddingValues,
    navigateToTaskDetail: (String) -> Unit,
    navigateToMyPage: () -> Unit,
    pendingSignalId: String? = null,
    onPendingSignalConsumed: () -> Unit = {},
    viewModel: SignalViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val projectContext by viewModel.projectContext.collectAsStateWithLifecycle()
    val globalTrigger = LocalGlobalUiEventTrigger.current

    LaunchedEffect(Unit) {
        viewModel.loadSignals()
    }

    var hasRetriedLoadForPendingSignal by remember(pendingSignalId) { mutableStateOf(false) }

    LaunchedEffect(state, pendingSignalId) {
        val signalId = pendingSignalId ?: return@LaunchedEffect
        val currentData = (state as? UiState.Success)?.data ?: return@LaunchedEffect

        val alreadyLoaded = currentData.signals.any { it.id == signalId }
        if (alreadyLoaded || hasRetriedLoadForPendingSignal) return@LaunchedEffect

        hasRetriedLoadForPendingSignal = true
        viewModel.loadSignals()
    }

    viewModel.sideEffect.collectSideEffect {
        when (it) {
            is SignalSideEffect.ShowActionSnackbar -> {
                globalTrigger.showSnackbar(
                    SnackbarState(
                        content = MomensSnackbarModel(
                            title = it.message,
                            description = it.description,
                            type = MomensSnackbarType.BUTTON,
                            onActionClick = { navigateToTaskDetail(it.taskId) },
                        ),
                    ),
                )
            }

            is SignalSideEffect.ShowSnackbar -> {
                globalTrigger.showSnackbar(
                    SnackbarState(
                        content = MomensSnackbarModel(title = it.message),
                    ),
                )
            }
        }
    }

    when (val renderState = rememberMinDurationUiState(state)) {
        UiState.Loading, UiState.Failure -> {
            LoadingScreen()
        }

        is UiState.Success -> {
            SignalScreen(
                state = renderState.data,
                avatarUrl = projectContext.avatarUrl,
                paddingValues = paddingValues,
                onProfileClick = navigateToMyPage,
                onSignalClick = viewModel::onSignalClick,
                onDetailDismiss = viewModel::onDetailDismiss,
                onTabClick = viewModel::onTabClick,
                onFilterClick = viewModel::onFilterClick,
                onSortSelect = viewModel::onSortSelect,
                onDeleteSignal = viewModel::deleteSignal,
                onRegisterTask = viewModel::registerTask,
                pendingSignalId = pendingSignalId,
                onPendingSignalConsumed = onPendingSignalConsumed,
            )
        }

        UiState.Empty -> Unit
    }
}

@Composable
private fun SignalScreen(
    state: SignalState,
    avatarUrl: String?,
    paddingValues: PaddingValues,
    onProfileClick: () -> Unit,
    onSignalClick: (String) -> Unit,
    onDetailDismiss: () -> Unit,
    onTabClick: (SignalTabStatus) -> Unit,
    onFilterClick: (SignalFilterType) -> Unit,
    onSortSelect: (SignalSortType) -> Unit,
    onDeleteSignal: (String) -> Unit,
    onRegisterTask: (String) -> Unit,
    modifier: Modifier = Modifier,
    pendingSignalId: String? = null,
    onPendingSignalConsumed: () -> Unit = {},
) {
    var isSortSheetVisible by remember { mutableStateOf(false) }
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    fun scrollToListStart() {
        if (listState.firstVisibleItemIndex > 0) {
            coroutineScope.launch { listState.scrollToItem(1) }
        }
    }

    LaunchedEffect(state.signals, pendingSignalId) {
        if (pendingSignalId == null) return@LaunchedEffect

        val target = state.signals.find { it.id == pendingSignalId } ?: return@LaunchedEffect

        onSignalClick(target.id)
        onPendingSignalConsumed()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(color = MomensTheme.colors.uiBg)
            .padding(paddingValues),
    ) {
        MomensDefaultHeader(
            onProfileClick = onProfileClick,
            avatarUrl = avatarUrl,
        )

        SignalList(
            signals = state.visibleSignals,
            onSignalClick = { onSignalClick(it.id) },
            modifier = Modifier.weight(1f),
            state = listState,
            titleContent = {
                MomensPageTitle(
                    title = state.pageTitle,
                    subtitle = state.pageDescription,
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .padding(top = 12.dp, bottom = 12.dp),
                )
            },
            stickyHeaderContent = {
                SignalFilterHeader(
                    selectedTab = state.selectedTab,
                    needsReviewCount = state.signals.size,
                    reviewedCount = 0,
                    sortType = state.sortType,
                    selectedFilterType = state.selectedFilterType,
                    onTabClick = {
                        onTabClick(it)
                        scrollToListStart()
                    },
                    onSortClick = { isSortSheetVisible = true },
                    onFilterClick = {
                        onFilterClick(it)
                        scrollToListStart()
                    },
                    modifier = Modifier.background(color = MomensTheme.colors.uiBg),
                )
            },
            emptyContent = {
                MomensEmptyView(
                    text = if (state.selectedFilterType == SignalFilterType.ALL) {
                        "시그널을 다 확인했어요."
                    } else {
                        "조건에 맞는 시그널이 없습니다."
                    },
                    modifier = Modifier.padding(top = 64.dp),
                )
            },
        )
    }

    if (isSortSheetVisible) {
        SignalSortBottomSheet(
            selectedSortType = state.sortType,
            onSortSelect = {
                onSortSelect(it)
                isSortSheetVisible = false
            },
            onDismiss = { isSortSheetVisible = false },
        )
    }

    state.selectedSignalId?.let { signalId ->
        SignalDetailBottomSheet(
            detail = state.detailsBySignalId[signalId],
            onDismiss = onDetailDismiss,
            onDeleteClick = {
                onDeleteSignal(signalId)
                onDetailDismiss()
            },
            onRegisterTaskClick = {
                onRegisterTask(signalId)
                onDetailDismiss()
            },
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SignalScreenPreview() {
    MomensTheme {
        SignalScreen(
            state = SignalState.Fake,
            avatarUrl = null,
            paddingValues = PaddingValues(),
            onProfileClick = {},
            onSignalClick = {},
            onDetailDismiss = {},
            onTabClick = {},
            onFilterClick = {},
            onSortSelect = {},
            onDeleteSignal = {},
            onRegisterTask = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SignalScreenEmptyPreview() {
    MomensTheme {
        SignalScreen(
            state = SignalState(),
            avatarUrl = null,
            paddingValues = PaddingValues(),
            onProfileClick = {},
            onSignalClick = {},
            onDetailDismiss = {},
            onTabClick = {},
            onFilterClick = {},
            onSortSelect = {},
            onDeleteSignal = {},
            onRegisterTask = {},
        )
    }
}

@Preview(showBackground = true, name = "필터 결과 없음")
@Composable
private fun SignalScreenFilteredEmptyPreview() {
    MomensTheme {
        SignalScreen(
            state = SignalState.Fake.copy(selectedFilterType = SignalFilterType.QUESTION),
            avatarUrl = null,
            paddingValues = PaddingValues(),
            onProfileClick = {},
            onSignalClick = {},
            onDetailDismiss = {},
            onTabClick = {},
            onFilterClick = {},
            onSortSelect = {},
            onDeleteSignal = {},
            onRegisterTask = {},
        )
    }
}
