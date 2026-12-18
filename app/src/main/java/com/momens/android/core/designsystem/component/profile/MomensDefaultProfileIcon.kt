package com.momens.android.core.designsystem.component.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.momens.android.R

@Composable
fun MomensDefaultProfileIcon(
    tint: Color,
    backgroundColor: Color,
    modifier: Modifier = Modifier,
) {
    Icon(
        painter = painterResource(id = R.drawable.ic_person),
        contentDescription = null,
        tint = tint,
        modifier = modifier
            .size(34.dp)
            .clip(CircleShape)
            .background(color = backgroundColor)
            .padding(all = 5.dp),
    )
}
