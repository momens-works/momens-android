package com.momens.android.presentation.signal.model

import androidx.compose.runtime.Composable
import com.momens.android.core.designsystem.component.type.MomensChipButtonType
import com.momens.android.core.designsystem.theme.MomensTheme

// 나중에 MomensChipButton을 사용하게 될 때 그 파일로 옮겨서 사용하기
@Composable
private fun signalChipButtonType(isSelected: Boolean) = MomensChipButtonType(
    containerColor = if (isSelected) MomensTheme.colors.primary100 else MomensTheme.colors.white,
    contentColor = if (isSelected) MomensTheme.colors.white else MomensTheme.colors.gray400,
    textStyle = MomensTheme.typography.bodyB12,
)
