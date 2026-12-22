package com.momens.android.presentation.signal.component.filter

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.momens.android.R
import com.momens.android.core.common.extension.noRippleClickable
import com.momens.android.core.designsystem.theme.MomensTheme
import com.momens.android.presentation.signal.model.SignalSortType

@Composable
fun SignalSortButton(
    sortType: SignalSortType,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .noRippleClickable(onClick = onClick)
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = sortType.label,
            style = MomensTheme.typography.bodyB12,
            color = MomensTheme.colors.gray600,
        )

        Icon(
            painter = painterResource(id = R.drawable.ic_down),
            contentDescription = null,
            modifier = Modifier.size(16.dp),
            tint = MomensTheme.colors.gray600,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SignalSortButtonPreview() {
    MomensTheme {
        SignalSortButton(
            sortType = SignalSortType.URGENCY,
            onClick = {},
        )
    }
}
