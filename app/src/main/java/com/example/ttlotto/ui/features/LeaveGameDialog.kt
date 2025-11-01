package com.example.ttlotto.ui.features

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ttlotto.ui.theme.TTLottoTheme

@Composable
fun LeaveGameDialog(
    onStayClicked: () -> Unit,
    onExitClicked: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onStayClicked,
        title = { Text("Leave Game?") },
        text = { Text("Are you sure you want to exit to the Game Lobby? Your progress in this round will not be saved.") },
        confirmButton = {
            Button(onClick = onExitClicked) {
                Text("Exit")
            }
        },
        dismissButton = {
            Button(onClick = onStayClicked) {
                Text("Stay")
            }
        }
    )
}

@Preview
@Composable
fun LeaveGameDialogPreview() {
    TTLottoTheme {
        LeaveGameDialog({}, {})
    }
}