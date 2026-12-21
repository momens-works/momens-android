package com.momens.android.presentation.onboarding.extension

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.onGloballyPositioned

@Composable
fun Modifier.coachmarkTarget(
    onPositioned: (Rect) -> Unit,
): Modifier {
    return onGloballyPositioned { coordinates ->
        onPositioned(coordinates.boundsInRoot())
    }
}
