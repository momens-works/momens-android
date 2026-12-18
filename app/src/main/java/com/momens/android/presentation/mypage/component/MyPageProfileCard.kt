package com.momens.android.presentation.mypage.component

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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.momens.android.core.common.extension.skeleton
import com.momens.android.core.common.state.UiState
import com.momens.android.core.designsystem.theme.MomensTheme
import com.momens.android.presentation.mypage.model.MyPageUserModel

@Composable
fun MyPageProfileCard(
    profile: UiState<MyPageUserModel>,
    modifier: Modifier = Modifier,
    onReLoadClick: () -> Unit = {},
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(color = MomensTheme.colors.white, shape = RoundedCornerShape(8.dp))
            .padding(all = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        when (profile) {
            UiState.Loading -> ProfileSkeleton()
            is UiState.Success -> ProfileContent(user = profile.data)
            UiState.Failure -> ProfileFailure(onReLoadClick = onReLoadClick)
            UiState.Empty -> Unit
        }
    }
}

@Composable
private fun ProfileSkeleton() {
    Box(
        modifier = Modifier
            .size(34.dp)
            .skeleton(isVisible = true, shape = CircleShape),
    )

    Column(
        verticalArrangement = Arrangement.spacedBy(9.dp),
    ) {
        Box(
            modifier = Modifier
                .size(width = 94.dp, height = 12.dp)
                .skeleton(isVisible = true),
        )

        Box(
            modifier = Modifier
                .size(width = 130.dp, height = 12.dp)
                .skeleton(isVisible = true),
        )
    }
}

@Composable
private fun ProfileContent(
    user: MyPageUserModel,
) {
    ProfileAvatar(imgUrl = user.imgUrl)

    Column(
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Text(
            text = user.name,
            color = MomensTheme.colors.black,
            style = MomensTheme.typography.bodyB16,
        )

        Text(
            text = user.email,
            color = MomensTheme.colors.gray500,
            style = MomensTheme.typography.bodyM12,
        )
    }
}

@Composable
private fun ProfileAvatar(
    imgUrl: String?,
) {
    var isImageError by remember(imgUrl) { mutableStateOf(false) }

    if (imgUrl == null || isImageError) {
        DefaultProfileIcon(
            tint = MomensTheme.colors.primary50,
            backgroundColor = MomensTheme.colors.primary10,
        )
    } else {
        AsyncImage(
            model = imgUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            onError = { isImageError = true },
            modifier = Modifier
                .size(34.dp)
                .clip(CircleShape)
                .background(color = MomensTheme.colors.gray100),
        )
    }
}

@Composable
private fun DefaultProfileIcon(
    tint: Color,
    backgroundColor: Color,
) {
    Icon(
        painter = painterResource(id = R.drawable.ic_person),
        contentDescription = null,
        tint = tint,
        modifier = Modifier
            .size(34.dp)
            .clip(CircleShape)
            .background(color = backgroundColor)
            .padding(all = 5.dp),
    )
}

@Composable
private fun ProfileFailure(
    modifier: Modifier = Modifier,
    onReLoadClick: () -> Unit,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        DefaultProfileIcon(
            tint = MomensTheme.colors.gray400,
            backgroundColor = MomensTheme.colors.gray100,
        )

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = "프로필 정보를 불러오지 못했습니다",
            style = MomensTheme.typography.bodyB14,
            color = MomensTheme.colors.gray400,
        )

        Spacer(modifier = Modifier.weight(1f))

        Icon(
            painter = painterResource(id = R.drawable.ic_reload),
            contentDescription = null,
            tint = MomensTheme.colors.primary50,
            modifier = Modifier
                .noRippleClickable(onClick = onReLoadClick)
                .size(24.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun MyPageProfileCardPreview() {
    val user = MyPageUserModel(imgUrl = null, name = "모먼스", email = "momens@example.com")

    MomensTheme {
        Column(
            modifier = Modifier.background(color = MomensTheme.colors.black),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            MyPageProfileCard(profile = UiState.Loading)
            MyPageProfileCard(profile = UiState.Success(user))
            MyPageProfileCard(profile = UiState.Success(user.copy(imgUrl = "https://example.com/a.png")))
            MyPageProfileCard(profile = UiState.Failure)
        }
    }
}
