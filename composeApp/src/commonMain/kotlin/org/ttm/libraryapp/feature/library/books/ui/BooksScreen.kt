package org.ttm.libraryapp.feature.library.books.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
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
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.ttm.libraryapp.common.ui.ViewMode
import org.ttm.libraryapp.common.ui.ViewModeDropDown
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.core.MARGIN_MEDIUM_3
import org.ttm.libraryapp.core.MARGIN_SMALL
import org.ttm.libraryapp.core.PRIMARY
import org.ttm.libraryapp.core.TEXT_ON_PRIMARY
import org.ttm.libraryapp.core.TEXT_REGULAR
import org.ttm.libraryapp.feature.home.ui.ebooks.BookListSection
import org.ttm.libraryapp.feature.library.books.state.BooksState
import org.ttm.libraryapp.feature.library.books.viewmodel.BooksViewModel


@Composable
fun BooksRoute(viewModel: BooksViewModel,
              onTapAddToShelves: () -> Unit) {

    val booksState by viewModel.booksState.collectAsStateWithLifecycle()


    BooksScreen(
        booksState = booksState,
        onTapAddToShelves = {
            onTapAddToShelves()
        },
        onTapTitleFilter = {
            viewModel.getReadBooksSortedByTitleAsc(booksState.titleFilterState)
        },
        onTapGenreFilter = {
            viewModel.getReadBooksSortedByCategory(booksState.genreFilterState)
        },
        onTapAuthorFilter = {
            viewModel.getReadBooksSortedByAuthor(booksState.authorFilterState)
        }
    )


}


@Composable
fun BooksScreen(booksState: BooksState,
                onTapAddToShelves: () -> Unit,
                onTapTitleFilter: () -> Unit,
                onTapGenreFilter: () -> Unit,
                onTapAuthorFilter: () -> Unit) {


    // ---- View mode state ----
    var viewMode by remember { mutableStateOf(ViewMode.List) }


        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 88.dp)
        ) {

            LazyRow(
                modifier = Modifier.padding(horizontal = MARGIN_MEDIUM_3),
                horizontalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2),
                verticalAlignment = Alignment.CenterVertically
            ) {

                // Filter Icon Box
//                item {  FilterIconSection() }

                //Filter Section (Author , A-Z, Genre)

                items(3){index ->
                    when(index){
                        0 ->   FilterSection("Title A-Z",booksState.titleFilterState, onTapFilter = {
                            onTapTitleFilter()
                        })
                        1 ->   FilterSection("Genre", booksState.genreFilterState, onTapFilter = {
                            onTapGenreFilter()
                        })
                        2 ->   FilterSection("Author", booksState.authorFilterState, onTapFilter = {
                            onTapAuthorFilter()
                        })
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
                books = booksState.readBookList,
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

@Composable
fun FilterSection(
    filterName: String,
    selectedFilterState: Boolean,
    onTapFilter: () -> Unit) {

  //  var selected by remember { mutableStateOf(false) }

    FilterChip(
        selected = selectedFilterState,
        onClick = { onTapFilter() },
        label = { Text(filterName) },
        trailingIcon = if (selectedFilterState) {
            {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = null,
                    modifier = Modifier.size(FilterChipDefaults.IconSize),
                    tint = TEXT_ON_PRIMARY
                )
            }
        } else null,
        leadingIcon = null,
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = PRIMARY,
            selectedLabelColor = Color.White,
            labelColor = Color.White
            //containerColor = SURFACE_DARK,
        )
    )

}

//@Preview
//@Composable
//fun BookScreenPreview(modifier: Modifier = Modifier) {
//    BookScreen(onTapAddToShelves = {})
//}