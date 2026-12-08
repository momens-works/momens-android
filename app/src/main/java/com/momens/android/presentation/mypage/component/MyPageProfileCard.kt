package com.momens.android.presentation.mypage.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.momens.android.R
import com.momens.android.core.common.extension.skeleton
import com.momens.android.core.common.state.UiState
import com.momens.android.core.designsystem.theme.MomensTheme
import com.momens.android.presentation.mypage.model.MyPageUserModel

@Composable
fun MyPageProfileCard(
    profile: UiState<MyPageUserModel>,
    modifier: Modifier = Modifier,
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
            UiState.Loading -> ProfileContent(user = null, isLoading = true)
            is UiState.Success -> ProfileContent(user = profile.data)
            UiState.Failure -> ProfileFailure()
            UiState.Empty -> Unit
        }
    }
}

@Composable
private fun ProfileContent(
    user: MyPageUserModel?,
    isLoading: Boolean = false,
) {
    val skeletonColor = MomensTheme.colors.gray100

    ProfileAvatar(imgUrl = user?.imgUrl, isLoading = isLoading)

    Column(
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Text(
            text = user?.name.orEmpty(),
            color = MomensTheme.colors.black,
            style = MomensTheme.typography.bodyB16,
            modifier = Modifier
                .then(if (isLoading) Modifier.width(80.dp) else Modifier)
                .skeleton(isVisible = isLoading, color = skeletonColor),
        )

        Text(
            text = user?.email.orEmpty(),
            color = MomensTheme.colors.gray500,
            style = MomensTheme.typography.bodyM12,
            modifier = Modifier
                .then(if (isLoading) Modifier.width(140.dp) else Modifier)
                .skeleton(isVisible = isLoading, color = skeletonColor),
        )
    }
}

@Composable
private fun ProfileAvatar(
    imgUrl: String?,
    isLoading: Boolean,
) {
    var isImageError by remember(imgUrl) { mutableStateOf(false) }
    val avatarModifier = Modifier
        .size(34.dp)
        .clip(CircleShape)

    when {
        isLoading -> Box(modifier = avatarModifier.background(color = MomensTheme.colors.gray100))

        imgUrl == null || isImageError -> Icon(
            painter = painterResource(id = R.drawable.ic_person),
            contentDescription = null,
            tint = MomensTheme.colors.primary50,
            modifier = avatarModifier
                .background(color = MomensTheme.colors.primary10)
                .padding(all = 5.dp),
        )

        else -> AsyncImage(
            model = imgUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            onError = { isImageError = true },
            modifier = avatarModifier.background(color = MomensTheme.colors.gray100),
        )
    }
}

@Composable
private fun ProfileFailure() {
    Text(text = "프로필을 불러오지 못했을 때 UI", color = MomensTheme.colors.gray500, style = MomensTheme.typography.bodyB16)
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
