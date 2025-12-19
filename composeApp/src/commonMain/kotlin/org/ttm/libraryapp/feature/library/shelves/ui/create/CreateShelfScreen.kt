package org.ttm.libraryapp.feature.library.shelves.ui.create

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.ttm.libraryapp.core.MARGIN_MEDIUM
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.core.MARGIN_MEDIUM_3
import org.ttm.libraryapp.core.SURFACE_DARK
import org.ttm.libraryapp.core.TEXT_ON_PRIMARY
import org.ttm.libraryapp.core.TEXT_REGULAR
import org.ttm.libraryapp.core.TEXT_REGULAR_3X
import org.ttm.libraryapp.feature.library.shelves.data.vos.ShelfVO
import org.ttm.libraryapp.feature.library.shelves.state.CreateShelfState
import org.ttm.libraryapp.feature.library.shelves.viewmodel.CreateShelfViewModel


@Composable
fun CreateShelfRoute(viewModel: CreateShelfViewModel,
                     onTapDone: () -> Unit,
                     onTapBack: () -> Unit) {


    val createShelfState by viewModel.createShelfState.collectAsStateWithLifecycle()

    CreateShelfScreen(
        createShelfState = createShelfState,
        onTapAddToShelves = {shelfVO ->
            viewModel.insertShelf(shelfVO)
            onTapDone()
        },
        onShelfNameChanged = {
            viewModel.onShelfNameChanged(it)
        },
        onTapBack = {
            onTapBack()
        }

    )

}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateShelfScreen(
    createShelfState: CreateShelfState,
    onTapAddToShelves: (ShelfVO) -> Unit,
    onShelfNameChanged: (String) -> Unit,
    onTapBack: () -> Unit) {


   // var text by rememberSaveable { mutableStateOf("") }
   // var isEnabled by rememberSaveable { mutableStateOf(false) }


    Scaffold(
        containerColor = SURFACE_DARK,
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SURFACE_DARK
                ),
                title = {
                    Text(
                        "Create shelf",
                        color = TEXT_ON_PRIMARY,
                        fontSize = TEXT_REGULAR_3X,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                navigationIcon = {
                    Icon(
                        Icons.AutoMirrored.Default.KeyboardArrowLeft,
                        contentDescription = null,
                        modifier = Modifier.size(35.dp).padding(end = MARGIN_MEDIUM).clickable{
                            onTapBack()
                        },
                        tint = Color.White

                    )
                },
                actions = {

                       Text(
                        "Done",
                        color = TEXT_ON_PRIMARY,
                        fontSize = TEXT_REGULAR,
                        modifier = Modifier.padding(end = MARGIN_MEDIUM_2)
                            .clickable{

                                val shelfVO = ShelfVO(
                                    shelfName = createShelfState.shelfName,
                                    booksList = listOf(),
                                    isSelected = false
                                )
                                onTapAddToShelves(shelfVO)

                                  //  isEnabled = false
                            },
                    )



                }
            )
        }
    ) { innerPadding ->

      Column (modifier = Modifier.padding(innerPadding)
          .fillMaxSize().padding(top = MARGIN_MEDIUM_3)){

          ShelfEditTextSection(
              value = createShelfState.shelfName,
              onValueChange = { onShelfNameChanged(it) },
              hint = "Shelf name",
              modifier = Modifier
                  .fillMaxWidth()
                  .padding(16.dp)
          )


      }


    }
}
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

//
//@Preview
//@Composable
//fun CreateShelfScreenPreview() {
//    CreateShelfScreen(onTapAddToShelves = {})
//}
