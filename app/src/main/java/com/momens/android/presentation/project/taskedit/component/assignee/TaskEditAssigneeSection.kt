package com.momens.android.presentation.project.taskedit.component.assignee

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.momens.android.core.designsystem.component.button.MomensButton
import com.momens.android.core.designsystem.component.type.MomensButtonType
import com.momens.android.core.designsystem.theme.MomensTheme
import com.momens.android.presentation.project.model.Assignee
import com.momens.android.presentation.project.taskedit.component.TaskEditPeopleListItem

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
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                MomensButton(
                    text = assignee.name,
                    onClick = onDeleteClick,
                    type = MomensButtonType.GRAY_DELETE
                )
            }
        } else{
            Text(
                text = "현재 담당자가 지정되어있지 않습니다.",
                style = MomensTheme.typography.bodyM14,
                color = MomensTheme.colors.gray300,
                modifier = Modifier.padding(bottom = 20.dp)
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
