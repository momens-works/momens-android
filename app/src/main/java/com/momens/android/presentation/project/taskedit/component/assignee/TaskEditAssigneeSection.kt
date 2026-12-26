package com.momens.android.presentation.project.taskedit.component.assignee

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.momens.android.core.designsystem.component.button.MomensButton
import com.momens.android.core.designsystem.component.type.MomensButtonType
import com.momens.android.core.designsystem.theme.MomensTheme
import com.momens.android.presentation.project.model.Assignee

@Composable
fun TaskEditAssigneeSection(
    assignee: Assignee?,
    onDeleteClick: () -> Unit,
    modifier: Modifier = Modifier
){
    Column(
        modifier = modifier.fillMaxWidth()
    ){
        Text(
            text = "현재 담당자",
            style = MomensTheme.typography.bodyB14,
            color = MomensTheme.colors.gray700,
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (assignee != null) {
            MomensButton(
                text = assignee.name,
                onClick = onDeleteClick,
                type = MomensButtonType.GRAY_DELETE
            )
        } else{
            MomensButton(
                text = "미지정",
                onClick = {},
                type = MomensButtonType.GRAY_EMPTY
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TaskEditAssigneeSectionPreview(){
    MomensTheme{
        Column(
            modifier = Modifier.padding(all = 20.dp)
        ){
            TaskEditAssigneeSection(
                assignee = Assignee(
                    id = "1",
                    name = "강채원",
                    url = null
                ),
                onDeleteClick = {},
            )

            Spacer(modifier = Modifier.height(20.dp))

            TaskEditAssigneeSection(
                assignee = null,
                onDeleteClick = {},
            )
        }
    }
}
