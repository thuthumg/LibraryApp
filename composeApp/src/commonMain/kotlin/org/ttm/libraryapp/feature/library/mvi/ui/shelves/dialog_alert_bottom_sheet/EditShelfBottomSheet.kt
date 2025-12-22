package org.ttm.libraryapp.feature.library.mvi.ui.shelves.dialog_alert_bottom_sheet

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.ttm.libraryapp.core.BOTTOM_SHEET_DIALOG_BG
import org.ttm.libraryapp.core.MARGIN_LARGE
import org.ttm.libraryapp.core.MARGIN_MEDIUM
import org.ttm.libraryapp.core.MARGIN_MEDIUM_3
import org.ttm.libraryapp.core.TEXT_GRAY
import org.ttm.libraryapp.core.TEXT_ON_PRIMARY
import org.ttm.libraryapp.core.TEXT_REGULAR_2X

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditShelfBottomSheet(
    onDismiss: () -> Unit,
    onTapDeleteShelf: () -> Unit,
    onTapRenameShelf: () -> Unit
) {

    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = false,
    )


    ModalBottomSheet(
        containerColor = BOTTOM_SHEET_DIALOG_BG,
        sheetState = sheetState,
        onDismissRequest = {
            onDismiss()
        },
        sheetGesturesEnabled = false,
        dragHandle = null,

        shape = RoundedCornerShape(
            topStart = MARGIN_MEDIUM,
            topEnd = MARGIN_MEDIUM
        ),
    )

    {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
        ) {
            Text("New Shelf Edited",
                color = TEXT_ON_PRIMARY,
                fontSize = TEXT_REGULAR_2X,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(MARGIN_MEDIUM_3))

            HorizontalDivider(modifier = Modifier.fillMaxWidth().padding(bottom = MARGIN_MEDIUM_3),
                color = TEXT_GRAY)

            Row(
                modifier = Modifier.padding(start = MARGIN_MEDIUM_3,
                    bottom = MARGIN_LARGE)
                    .fillMaxWidth()
                    .clickable{
                        onTapRenameShelf()
                    },
                horizontalArrangement = Arrangement.spacedBy(MARGIN_LARGE),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Outlined.Edit,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                    tint = TEXT_ON_PRIMARY
                )
                Text(
                    "Rename shelf",
                    fontSize = TEXT_REGULAR_2X,
                    color = TEXT_ON_PRIMARY
                )
            }

            Row(
                modifier = Modifier.padding(start = MARGIN_MEDIUM_3,
                    bottom = MARGIN_LARGE)
                    .fillMaxWidth()
                    .clickable{
                        onTapDeleteShelf()
                    },
                horizontalArrangement = Arrangement.spacedBy(MARGIN_LARGE),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Outlined.Delete,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                    tint = TEXT_ON_PRIMARY
                )
                Text(
                    "Delete shelf",
                    fontSize = TEXT_REGULAR_2X,
                    color = TEXT_ON_PRIMARY
                )
            }



        }
    }
}



@Preview
@Composable
fun EditShelfBottomSheetPreview() {
    EditShelfBottomSheet(
        onDismiss = {},
        onTapDeleteShelf = {},
        onTapRenameShelf = {}
    )
}