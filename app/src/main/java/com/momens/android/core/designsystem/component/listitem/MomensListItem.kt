package com.momens.android.core.designsystem.component.listitem

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.momens.android.R
import com.momens.android.core.common.extension.noRippleClickable
import com.momens.android.core.designsystem.component.type.MomensListItemType
import com.momens.android.core.designsystem.theme.MomensTheme

@Composable
fun MomensListItem(
    text: String,
    modifier: Modifier = Modifier,
    profileImageUrl: String? = null,
    type: MomensListItemType = MomensListItemType.DEFAULT,
    onListClick: () -> Unit = {},
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .noRippleClickable(onClick = onListClick)
            .clip(shape = RoundedCornerShape(8.dp))
            .background(color = type.backgroundColor())
            .padding(horizontal = 10.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        PeopleIcon(imageUrl = profileImageUrl)

        Spacer(modifier = Modifier.width(10.dp))

        Text(
            text = text,
            modifier = Modifier.weight(1f),
            color = type.textColor(),
            style = MomensTheme.typography.bodyB14,
        )
    }
}

@Composable
private fun PeopleIcon(
    imageUrl: String?,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .size(34.dp)
            .background(
                color = MomensTheme.colors.primary10,
                shape = CircleShape,
            ),
        contentAlignment = Alignment.Center,
    ) {
        if (imageUrl.isNullOrBlank()) {
            Icon(
                imageVector = ImageVector.vectorResource(id = R.drawable.ic_person),
                contentDescription = null,
                tint = MomensTheme.colors.primary50,
                modifier = Modifier.size(24.dp),
            )
        } else {
            AsyncImage(
                model = imageUrl,
                contentDescription = null,
                modifier = Modifier
                    .matchParentSize()
                    .clip(CircleShape),
                contentScale = ContentScale.Crop,
            )
        }
    }
}

@Preview(widthDp = 320)
@Composable
private fun MomensListItemPreview() {
    MomensTheme {
        Column(verticalArrangement = Arrangement.spacedBy(17.dp)) {
            MomensListItem(
                text = "강채원",
                profileImageUrl = "https://lh3.googleusercontent.com/a/example",
            )

            MomensListItem(
                text = "강채원",
            )

            MomensListItem(
                text = "강채원",
                type = MomensListItemType.ASSIGNED,
            )
        }
    }
}
