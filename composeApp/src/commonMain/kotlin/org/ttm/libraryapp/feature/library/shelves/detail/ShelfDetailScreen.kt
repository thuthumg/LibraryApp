package org.ttm.libraryapp.feature.library.shelves.detail

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import libraryapp.composeapp.generated.resources.Res
import libraryapp.composeapp.generated.resources.ic_more
import libraryapp.composeapp.generated.resources.sample_book_1
import libraryapp.composeapp.generated.resources.sample_book_2
import libraryapp.composeapp.generated.resources.sample_book_3
import libraryapp.composeapp.generated.resources.sample_book_4
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.ttm.libraryapp.common.ui.ViewMode
import org.ttm.libraryapp.common.ui.ViewModeDropDown
import org.ttm.libraryapp.core.MARGIN_MEDIUM
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.core.MARGIN_MEDIUM_3
import org.ttm.libraryapp.core.MARGIN_SMALL
import org.ttm.libraryapp.core.SURFACE_DARK
import org.ttm.libraryapp.core.TEXT_GRAY
import org.ttm.libraryapp.core.TEXT_ON_PRIMARY
import org.ttm.libraryapp.core.TEXT_REGULAR
import org.ttm.libraryapp.core.TEXT_REGULAR_3X
import org.ttm.libraryapp.core.TEXT_SMALL
import org.ttm.libraryapp.feature.home.ebooks.Book
import org.ttm.libraryapp.feature.home.ebooks.BookListSection
import org.ttm.libraryapp.feature.library.books.FilterSection
import org.ttm.libraryapp.feature.library.shelves.DeleteConfirmAlert
import org.ttm.libraryapp.feature.library.shelves.EditShelfBottomSheet

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShelfDetailScreen(onTapAddToShelves: () -> Unit) {
    // ---- View mode state ----
    var viewMode by remember { mutableStateOf(ViewMode.List) }

    val books = remember {
        listOf(
            Book("1", "Kotlin Development Essentials", "Adam Jones",Res.drawable.sample_book_3),
            Book("2", "Kotlin in Action", "Dmitry Jemerov",Res.drawable.sample_book_2),
            Book("3", "Atomic Habits", "James Clear",Res.drawable.sample_book_1),
            Book("4", "Kotlin 2.0 Crash Course", "Elara Drevyn",Res.drawable.sample_book_4),
            Book("1", "Kotlin Development Essentials", "Adam Jones",Res.drawable.sample_book_3),
            Book("2", "Kotlin in Action", "Dmitry Jemerov",Res.drawable.sample_book_2),
            Book("3", "Atomic Habits", "James Clear",Res.drawable.sample_book_1),
            Book("4", "Kotlin 2.0 Crash Course", "Elara Drevyn",Res.drawable.sample_book_4),
            Book("1", "Kotlin Development Essentials", "Adam Jones",Res.drawable.sample_book_3),
            Book("2", "Kotlin in Action", "Dmitry Jemerov",Res.drawable.sample_book_2),
            Book("3", "Atomic Habits", "James Clear",Res.drawable.sample_book_1),
            Book("4", "Kotlin 2.0 Crash Course", "Elara Drevyn",Res.drawable.sample_book_4),


            )
    }

    var text by rememberSaveable { mutableStateOf("") }
    var isEnabled by rememberSaveable { mutableStateOf(false) }
    var showDeleteConfirm by remember { mutableStateOf(false) }

    var showEditShelfBottomSheet by rememberSaveable { mutableStateOf(false) }

    if(showEditShelfBottomSheet){
        EditShelfBottomSheet(
            onDismiss = {
                showEditShelfBottomSheet = false
            },
            onTapDeleteShelf = {
                showDeleteConfirm = true
                showEditShelfBottomSheet = false
            },
            onTapRenameShelf = {
                isEnabled = true
                showEditShelfBottomSheet = false
            }
        )
    }

    if(showDeleteConfirm){
        DeleteConfirmAlert(
            shelfName = "test",
            onConfirm = {
                // onTapDelete()
                showDeleteConfirm = false
            },
            onDismiss = {
                showDeleteConfirm = false
            }
        )
    }

    Scaffold(
        containerColor = SURFACE_DARK,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SURFACE_DARK
                ),
                title = {
                    Text(
                        "Library",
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
                        modifier = Modifier.size(35.dp).padding(end = MARGIN_MEDIUM),
                        tint = Color.White

                    )
                },
                actions = {
                    if(isEnabled)
                    {
                       Text(
                        "Done",
                        color = TEXT_ON_PRIMARY,
                        fontSize = TEXT_REGULAR,
                        modifier = Modifier.padding(end = MARGIN_MEDIUM_2)
                            .clickable{
                              //  onTapDone()
                                    isEnabled = false
                            },
                    )
                    }else{
                        Icon(
                            painterResource(Res.drawable.ic_more),
                            contentDescription = null,
                            modifier = Modifier.size(35.dp)
                                .padding(end = MARGIN_MEDIUM)
                                .clickable{
                                    showEditShelfBottomSheet = true
                                },
                            tint = Color.White

                        )
                    }


                }
            )
        }
    ) { innerPadding ->

      Column (modifier = Modifier.padding(innerPadding)
          .fillMaxSize().padding(top = MARGIN_MEDIUM_3)){

            if(isEnabled){

          ShelfEditTextSection(
              value = text,
              onValueChange = { text = it },
             // enabled = isEnabled,
              label = "New Shelf Edited"
          )

            }
          else{
                Text(
                    "New Shelf Edited",
                    fontSize = TEXT_REGULAR_3X,
                    color = TEXT_ON_PRIMARY,
                    modifier = Modifier.padding(start = MARGIN_MEDIUM_3)
                )
          }


          Text(
              "4 books",
              fontSize = TEXT_SMALL,
              color = TEXT_GRAY,
              modifier = Modifier.padding(start = MARGIN_MEDIUM_3)
          )
          Spacer(modifier = Modifier.height(MARGIN_MEDIUM_3))
          HorizontalDivider(
              modifier = Modifier.fillMaxWidth(),
              color = TEXT_GRAY
          )
          Spacer(modifier = Modifier.height(MARGIN_MEDIUM_3))

          LazyRow(
              modifier = Modifier.padding(horizontal = MARGIN_MEDIUM_3),
              horizontalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2),
              verticalAlignment = Alignment.CenterVertically
          ) {

              items(3){index ->
                  when(index){
                      0 ->   FilterSection("Title A-Z")
                      1 ->   FilterSection("Genre")
                      2 ->   FilterSection("Author")
                  }

              }

              item {
                  // View mode dropdown
                  ViewModeDropDown(
                      selectedViewMode = viewMode,
                      onViewModeChange = { viewMode = it },
                      modifier = Modifier.height(33.dp),
                      textSize = TEXT_REGULAR,
                      verticalSpacing = MARGIN_SMALL
                  )
              }

          }

          Spacer(modifier = Modifier.height(MARGIN_MEDIUM_3))

          // ---- Book list section (changes with viewMode) ----
          BookListSection(
              showCheckMarkIcon = true,
              books = books,
              viewMode = viewMode,
              modifier = Modifier
                  .fillMaxSize()
                  .padding(horizontal = MARGIN_MEDIUM_2),
              onTapAddToShelves = {
                  onTapAddToShelves()
              }
          )
      }


    }
}
@Composable
fun ShelfEditTextSection(
    value: String,
    onValueChange: (String) -> Unit,
   // enabled: Boolean,
    label: String = "Input"
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
       // enabled = enabled,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth(),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = SURFACE_DARK,
            unfocusedContainerColor = SURFACE_DARK,
            disabledContainerColor = SURFACE_DARK,

            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            disabledTextColor = Color.Gray,

            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent)
    )
}

@Preview
@Composable
fun ShelfDetailScreenPreview() {
    ShelfDetailScreen(onTapAddToShelves = {})
}
