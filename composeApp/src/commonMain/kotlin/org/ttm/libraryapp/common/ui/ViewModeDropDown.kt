package org.ttm.libraryapp.common.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.ttm.libraryapp.core.MARGIN_CARD_MEDIUM_2
import org.ttm.libraryapp.core.MARGIN_MEDIUM
import org.ttm.libraryapp.core.TEXT_REGULAR
import org.ttm.libraryapp.core.TEXT_REGULAR_2X
import org.ttm.libraryapp.core.TEXT_TERTIARY

enum class ViewMode(val label: String) {
    LargeGrid("Large grid"),
    SmallGrid("Small grid"),
    List("List")
}

@Composable
fun ViewModeDropDown(
    selectedViewMode: ViewMode,
    onViewModeChange: (ViewMode) -> Unit,
    modifier: Modifier = Modifier,
    textSize: TextUnit = TEXT_REGULAR_2X,
    verticalSpacing: Dp = MARGIN_MEDIUM
) {
    val items = ViewMode.entries
    var isExpanded by remember { mutableStateOf(false) }

    Box(modifier = modifier) {
        Box(
            modifier = Modifier
                .background(
                    color = Color.Black,
                    shape = RoundedCornerShape(MARGIN_MEDIUM)
                )
                .border(
                    width = 1.dp,
                    color = TEXT_TERTIARY,
                    shape = RoundedCornerShape(MARGIN_MEDIUM)
                )
                .padding(horizontal = MARGIN_CARD_MEDIUM_2, vertical = verticalSpacing)
                .clickable { isExpanded = !isExpanded }
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM)
            ) {
                Text(
                    text = selectedViewMode.label,
                    color = Color.White,
                    fontSize = textSize
                )
                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = null,
                    tint = Color.White
                )
            }

            DropdownMenu(
                expanded = isExpanded,
                onDismissRequest = { isExpanded = false },
                modifier = Modifier
                    .background(Color.Black)
                    .border(1.dp, Color.White)
            ) {
                items.forEach { mode ->
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = mode.label,
                                color = Color.White,
                                fontSize = textSize
                            )
                        },
                        onClick = {
                            onViewModeChange(mode)
                            isExpanded = false
                        }
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun ViewModeDropDownPreview() {
    ViewModeDropDown(
        selectedViewMode = ViewMode.List,
        onViewModeChange = {},
        modifier = Modifier
    )
    
}