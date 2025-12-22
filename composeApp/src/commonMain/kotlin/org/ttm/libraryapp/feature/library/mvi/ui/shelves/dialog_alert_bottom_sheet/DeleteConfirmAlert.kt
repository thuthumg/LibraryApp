package org.ttm.libraryapp.feature.library.mvi.ui.shelves.dialog_alert_bottom_sheet

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.ttm.libraryapp.core.MARGIN_MEDIUM

@Composable
fun DeleteConfirmAlert(
    shelfName: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
        AlertDialog(
            onDismissRequest = {
                onDismiss()
            },
            title = { Text(text = "Delete '$shelfName' ?") },
            text = { Text(text = "This shelf will be deleted from all of your devices.") },
            confirmButton = {
                TextButton(onClick = onConfirm) {
                    Text("Delete")
                }
            },
            dismissButton = {
                TextButton(onClick = onDismiss) {
                    Text("Cancel")
                }
            },
            shape = RoundedCornerShape(MARGIN_MEDIUM)
        )

}

@Preview
@Composable
fun DeleteConfirmAlertPreview() {
    DeleteConfirmAlert(
        shelfName = "Test",
        onConfirm = {},
        onDismiss = {}
    )
}