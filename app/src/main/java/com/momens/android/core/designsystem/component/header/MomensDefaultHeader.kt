package com.momens.android.core.designsystem.component.header

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.momens.android.R
import com.momens.android.core.common.extension.noRippleClickable
import com.momens.android.core.designsystem.component.profile.MomensProfile
import com.momens.android.core.designsystem.theme.MomensTheme

@Composable
fun MomensDefaultHeader(
    onProfileClick: () -> Unit,
    modifier: Modifier = Modifier,
    backgroundColor: Color = Color.Transparent,
    avatarUrl: String? = null,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(backgroundColor)
            .padding(horizontal = 16.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_momens_logo),
            contentDescription = null,
            modifier = Modifier
                .size(width = 100.dp, height = 22.dp),
            tint = Color.Unspecified,
        )

        MomensProfile(
            imgUrl = avatarUrl,
            modifier = Modifier
                .noRippleClickable(onClick = onProfileClick)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun MomensDefaultHeaderPreview() {
    MomensTheme {
        Column {
            MomensDefaultHeader(
                onProfileClick = { },
            )
        }
    }
}
