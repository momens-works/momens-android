package com.momens.android.presentation.signal.component.detail

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.momens.android.R
import com.momens.android.core.designsystem.component.bottomsheet.MomensBottomSheet
import com.momens.android.core.designsystem.component.indicator.MomensLoadingIndicator
import com.momens.android.core.designsystem.component.textbox.MomensTextBox
import com.momens.android.core.designsystem.component.type.SignalTagType
import com.momens.android.core.designsystem.theme.MomensTheme
import com.momens.android.presentation.signal.model.SignalAccordionType
import com.momens.android.presentation.signal.model.SignalDetailUiModel
import com.momens.android.presentation.signal.model.SignalEvidenceUiModel
import kotlinx.collections.immutable.persistentListOf

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignalDetailBottomSheet(
    detail: SignalDetailUiModel?,
    onDismiss: () -> Unit,
    onDeleteClick: () -> Unit,
    onRegisterTaskClick: () -> Unit,
    modifier: Modifier = Modifier,
    onReviewedClick: () -> Unit = {},
) {
    var isDeleteDialogVisible by remember(detail?.id) { mutableStateOf(false) }

    var isLoadAnimationPending by remember { mutableStateOf(detail == null) }
    val loadAnimation = if (isLoadAnimationPending) {
        Modifier.animateContentSize(finishedListener = { _, _ -> isLoadAnimationPending = false })
    } else {
        Modifier
    }

    MomensBottomSheet(
        onDismiss = onDismiss,
        modifier = modifier,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .then(loadAnimation)
                .padding(horizontal = 20.dp, vertical = 24.dp),
        ) {
            if (detail == null) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(240.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    MomensLoadingIndicator()
                }
            } else {
                SignalDetailStatusRow(type = detail.type)

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = detail.title,
                    style = MomensTheme.typography.bodyB16,
                    color = MomensTheme.colors.black,
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = detail.impact,
                    style = MomensTheme.typography.bodyM14,
                    color = MomensTheme.colors.gray500,
                )

                if (detail.evidences.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(20.dp))

                    SignalDetailEvidenceSection(
                        evidences = detail.evidences,
                        modifier = Modifier.weight(1f, fill = false),
                    )
                }

                if (detail.minsuSuggestion.isNotBlank()) {
                    Spacer(modifier = Modifier.height(24.dp))

                    MomensTextBox(
                        text = detail.minsuSuggestion,
                        iconResId = R.drawable.ic_minsu,
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                SignalDetailActionButtons(
                    onDeleteClick = { isDeleteDialogVisible = true },
                    onReviewedClick = onReviewedClick,
                    onRegisterTaskClick = onRegisterTaskClick,
                )
            }
        }
    }

    if (isDeleteDialogVisible) {
        SignalDeleteDialog(
            onDismiss = { isDeleteDialogVisible = false },
            onConfirm = {
                isDeleteDialogVisible = false
                onDeleteClick()
            },
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SignalDetailBottomSheetPreview() {
    MomensTheme {
        SignalDetailBottomSheet(
            detail = SignalDetailUiModel(
                id = "1",
                type = SignalTagType.RISK,
                title = "Android 13+ 권한 요청 플로우에서 이탈 가능성 발견",
                impact = "MVP 완료율과 온보딩 품질에 영향을 줄 수 있습니다.",
                minsuSuggestion = "내용이 들어갈 공간입니다",
                evidences = persistentListOf(
                    SignalEvidenceUiModel(
                        sourceRefId = "1",
                        source = SignalAccordionType.FIGMA,
                        time = "00분 전",
                        target = "권한 요청 화면",
                        change = "권한 요청 단계 이탈률이 오른 것으로 보임",
                        impact = "회원가입 완료율이 떨어질 수 있음",
                    ),
                    SignalEvidenceUiModel(
                        sourceRefId = "2",
                        source = SignalAccordionType.FILE,
                        time = "00분 전",
                        target = "권한 요청 화면 기획서",
                        change = "권한 요청 문구가 변경됨",
                        impact = "요청 이해도에 영향을 줄 수 있음",
                    ),
                ),
            ),
            onDismiss = {},
            onDeleteClick = {},
            onRegisterTaskClick = {},
        )
    }
}

@Preview(showBackground = true, name = "근거 3개 이상 - 기본 접힘")
@Composable
private fun SignalDetailBottomSheetCollapsedPreview() {
    MomensTheme {
        SignalDetailBottomSheet(
            detail = SignalDetailUiModel(
                id = "1",
                type = SignalTagType.RISK,
                title = "Android 13+ 권한 요청 플로우에서 이탈 가능성 발견",
                impact = "MVP 완료율과 온보딩 품질에 영향을 줄 수 있습니다.",
                minsuSuggestion = "내용이 들어갈 공간입니다",
                evidences = persistentListOf(
                    SignalEvidenceUiModel(
                        sourceRefId = "1",
                        source = SignalAccordionType.FIGMA,
                        time = "00분 전",
                        target = "권한 요청 화면",
                        change = "권한 요청 단계 이탈률이 오른 것으로 보임",
                        impact = "회원가입 완료율이 떨어질 수 있음",
                    ),
                    SignalEvidenceUiModel(
                        sourceRefId = "2",
                        source = SignalAccordionType.FILE,
                        time = "00분 전",
                        target = "권한 요청 화면 기획서",
                        change = "권한 요청 문구가 변경됨",
                        impact = "요청 이해도에 영향을 줄 수 있음",
                    ),
                    SignalEvidenceUiModel(
                        sourceRefId = "3",
                        source = SignalAccordionType.GITHUB,
                        time = "00분 전",
                        target = "권한 요청 PR",
                        change = "런타임 권한 분기 로직 추가됨",
                        impact = "테스트 커버리지 확인 필요",
                    ),
                ),
            ),
            onDismiss = {},
            onDeleteClick = {},
            onRegisterTaskClick = {},
        )
    }
}

@Preview(showBackground = true, name = "불러오는 중")
@Composable
private fun SignalDetailBottomSheetLoadingPreview() {
    MomensTheme {
        SignalDetailBottomSheet(
            detail = null,
            onDismiss = {},
            onDeleteClick = {},
            onRegisterTaskClick = {},
        )
    }
}
