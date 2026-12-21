package com.momens.android.core.designsystem.component.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.momens.android.core.designsystem.theme.MomensTheme

@Composable
fun MomensProfile(
    imgUrl: String?,
    modifier: Modifier = Modifier,
) {
    var isImageError by remember(imgUrl) { mutableStateOf(false) }

    if (imgUrl == null || isImageError) {
        MomensDefaultProfileIcon(
            tint = MomensTheme.colors.primary50,
            backgroundColor = MomensTheme.colors.primary10,
        )
    } else {
        AsyncImage(
            model = imgUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            onError = { isImageError = true },
            modifier = modifier
                .size(34.dp)
                .clip(CircleShape)
                .background(color = MomensTheme.colors.gray100),
        )
    }
}
