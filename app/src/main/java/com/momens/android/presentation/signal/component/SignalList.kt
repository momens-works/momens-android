package com.momens.android.presentation.signal.component

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.momens.android.core.designsystem.component.type.SignalTagType
import com.momens.android.core.designsystem.theme.MomensTheme
import com.momens.android.presentation.signal.model.SignalCardUiModel
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

private val SIGNAL_LIST_BOTTOM_PADDING = 96.dp

@Composable
fun SignalList(
    signals: ImmutableList<SignalCardUiModel>,
    onSignalClick: (SignalCardUiModel) -> Unit,
    modifier: Modifier = Modifier,
    state: LazyListState = rememberLazyListState(),
    titleContent: @Composable () -> Unit = {},
    stickyHeaderContent: @Composable () -> Unit = {},
    emptyContent: @Composable () -> Unit = {},
) {
    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        state = state,
        contentPadding = PaddingValues(bottom = SIGNAL_LIST_BOTTOM_PADDING),
    ) {
        item {
            titleContent()
        }

        stickyHeader {
            stickyHeaderContent()
        }

        if (signals.isEmpty()) {
            item {
                emptyContent()
            }
        } else {
            item {
                Spacer(modifier = Modifier.height(8.dp))
            }

            items(
                items = signals,
                key = { it.id },
            ) { signal ->
                SignalCard(
                    type = signal.type,
                    title = signal.title,
                    impact = signal.impact,
                    onClick = { onSignalClick(signal) },
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .padding(bottom = 10.dp),
                    sources = signal.sources,
                    evidenceCount = signal.evidenceCount,
                    timeLabel = signal.timeLabel,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SignalListPreview() {
    MomensTheme {
        SignalList(
            signals = persistentListOf(
                SignalCardUiModel(
                    id = "1",
                    type = SignalTagType.RISK,
                    title = "Android 13+ 권한 요청 플로우에서 이탈 가능성 발견",
                    impact = "MVP 완료율과 온보딩 품질에 영향을 줄 수 있습니다.",
                    sources = persistentListOf("Slack", "Figma"),
                    evidenceCount = 3,
                    timeLabel = "2시간 전",
                ),
                SignalCardUiModel(
                    id = "2",
                    type = SignalTagType.CHANGE,
                    title = "Android 13+ 권한 요청 플로우에서 이탈 가능성 발견",
                    impact = "MVP 완료율과 온보딩 품질에 영향을 줄 수 있습니다.",
                ),
            ),
            onSignalClick = {},
        )
    }
}
