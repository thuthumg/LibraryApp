package org.ttm.libraryapp.common.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.ttm.libraryapp.core.SURFACE_DARK

@Composable
fun ShelfEditTextSection(
    value: String,
    onValueChange: (String) -> Unit,
    hint: String,
    maxLength: Int = 50,
    modifier: Modifier = Modifier
) {
    val focusManager = LocalFocusManager.current

    Column(modifier = modifier) {

        TextField(
            value = value,
            onValueChange = { newValue ->
                if (newValue.length <= maxLength) {
                    onValueChange(newValue)
                }
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            placeholder = {
                Text(
                    text = hint,
                    color = Color.Gray
                )
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(
                onDone = {
                    focusManager.clearFocus()

                }
            ),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = SURFACE_DARK,
                unfocusedContainerColor = SURFACE_DARK,
                disabledContainerColor = SURFACE_DARK,

                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                disabledTextColor = Color.Gray,

                focusedIndicatorColor = Color.White,
                unfocusedIndicatorColor = Color.White,
                disabledIndicatorColor = Color.Gray,

                cursorColor = Color.White
            ),

            )

        Text(
            text = "${value.length}/$maxLength",
            modifier = Modifier
                .align(Alignment.End)
                .padding(top = 4.dp, end = 4.dp),
            color = if (value.length == maxLength) Color.Red else Color.Gray,
            fontSize = 12.sp
        )
    }
}