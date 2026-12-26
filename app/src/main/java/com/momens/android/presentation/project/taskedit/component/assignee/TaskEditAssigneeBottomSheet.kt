package com.momens.android.presentation.project.taskedit.component.assignee

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.momens.android.core.common.extension.stayBehindIme
import com.momens.android.core.designsystem.component.bottomsheet.MomensBottomSheet
import com.momens.android.core.designsystem.component.button.MomensCtaButton
import com.momens.android.core.designsystem.component.input.MomensSearchInput
import com.momens.android.core.designsystem.component.type.MomensCtaType
import com.momens.android.core.designsystem.theme.MomensTheme
import com.momens.android.presentation.project.model.Assignee
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskEditAssigneeBottomSheet(
    state: TextFieldState,
    originalAssignee: Assignee?,
    assignees: ImmutableList<Assignee>,
    onDismiss: () -> Unit,
    onAssigneeChange: (Assignee?) -> Unit,
    onSearchClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    MomensBottomSheet(
        onDismiss = onDismiss,
        modifier = modifier,
    ) {
        var isSearched by remember { mutableStateOf(value = false) }
        var selectedAssignee by remember(originalAssignee) { mutableStateOf(originalAssignee) }

        Column(
            modifier = Modifier
                .padding(horizontal = 20.dp)
                .padding(top = 16.dp),
        ) {
            Text(
                text = "담당자 수정",
                style = MomensTheme.typography.bodyB16,
                color = MomensTheme.colors.black,
            )

            Spacer(modifier = Modifier.height(20.dp))

            TaskEditAssigneeSection(
                assignee = selectedAssignee,
                onDeleteClick = { selectedAssignee = null },
            )

            Spacer(modifier = Modifier.height(16.dp))

            MomensSearchInput(
                state = state,
                onSearch = {
                    isSearched = true
                    onSearchClick(state.text.toString())
                },
                placeholder = "담당자 선택",
            )

            Spacer(modifier = Modifier.height(32.dp))

            if (isSearched) {
                TaskEditAssigneeSearchSection(
                    assignees = assignees,
                    selectedAssignee = selectedAssignee,
                    onAssigneeClick = { selectedAssignee = it },
                    modifier = Modifier.weight(weight = 1f, fill = false),
                )
            }

            Row(
                modifier = Modifier
                    .stayBehindIme()
                    .padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                MomensCtaButton(
                    onClick = { selectedAssignee = null },
                    modifier = Modifier.weight(1f),
                    type = MomensCtaType.CANCEL,
                ) {
                    Text(
                        text = "미지정",
                        style = MomensTheme.typography.bodyB16,
                        color = MomensTheme.colors.white,
                    )
                }

                MomensCtaButton(
                    onClick = { onAssigneeChange(selectedAssignee) },
                    modifier = Modifier.weight(1f),
                    type = MomensCtaType.DEFAULT,
                ) {
                    Text(
                        text = "적용하기",
                        style = MomensTheme.typography.bodyB16,
                        color = MomensTheme.colors.white,
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
private fun TaskEditAssigneeBottomSheetSelectedPreview() {
    MomensTheme {
        val previewAssignees = persistentListOf(
            Assignee(id = "1", name = "강채원", url = null),
            Assignee(id = "2", name = "김민지", url = null),
            Assignee(id = "3", name = "이서준", url = null),
        )
        val previewAssignee = Assignee(id = "1", name = "강채원", url = null)

        Box(modifier = Modifier.fillMaxSize()) {
            TaskEditAssigneeBottomSheet(
                state = rememberTextFieldState(),
                originalAssignee = previewAssignee,
                assignees = previewAssignees,
                onDismiss = {},
                onAssigneeChange = {},
                onSearchClick = {},
            )
        }
    }
}
