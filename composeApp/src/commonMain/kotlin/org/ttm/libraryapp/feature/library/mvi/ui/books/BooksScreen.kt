package org.ttm.libraryapp.feature.library.mvi.ui.books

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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.collectLatest
import org.ttm.libraryapp.common.ui.BookFilterChip
import org.ttm.libraryapp.common.ui.view_mode.ViewModeDropDown
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.core.MARGIN_MEDIUM_3
import org.ttm.libraryapp.core.MARGIN_SMALL
import org.ttm.libraryapp.core.PRIMARY
import org.ttm.libraryapp.core.TEXT_ON_PRIMARY
import org.ttm.libraryapp.core.TEXT_REGULAR
import org.ttm.libraryapp.feature.home.data.vos.BookVO
import org.ttm.libraryapp.common.ui.view_mode.BookListSection
import org.ttm.libraryapp.feature.library.mvi.actions.BooksActions
import org.ttm.libraryapp.feature.library.mvi.events.BooksEvents
import org.ttm.libraryapp.feature.library.mvi.state.BooksState
import org.ttm.libraryapp.feature.library.mvi.ui.shelves.dialog_alert_bottom_sheet.BookActionsBottomSheet
import org.ttm.libraryapp.feature.library.mvi.viewmodel.BooksViewModel


@Composable
fun BooksRoute(booksViewModel: BooksViewModel,
              onTapAddToShelves: (BookVO) -> Unit) {

    val booksState by booksViewModel.booksState.collectAsStateWithLifecycle()


    LaunchedEffect(Unit){
        booksViewModel.navigationSharedFlow.collectLatest {booksEvents ->
            when(booksEvents){
                is BooksEvents.NavigateToAddToShelves -> {
                    onTapAddToShelves(booksEvents.bookVO)
                }
            }
        }
    }


    BooksScreen(
        booksState = booksState,
        onAction = {
            booksViewModel.onAction(it)
        }
    )


}


@Composable
fun BooksScreen(booksState: BooksState,
                onAction: (BooksActions) -> Unit) {


    // ---- View mode state ----
  //  var viewMode by remember { mutableStateOf(ViewMode.List) }


    if(booksState.showMoreBottomSheet){
        booksState.selectedBookItem?.let {bookVO ->
            BookActionsBottomSheet(
                book =bookVO,
                onDismiss = {
                    onAction(BooksActions.OnDialogDismissed())
                },
                onTapAddToShelves = {
                    onAction(BooksActions.TapAddToShelves(it))
                }
            )
        }

    }


    if(booksState.readBookList.isNotEmpty()){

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

                items(3){index ->
                    when(index){
                        0 ->   FilterSection(booksState.selectedFilter,BookFilterChip.TITLE_AZ, onTapFilter = {
                            onAction(BooksActions.SelectFilter(BookFilterChip.TITLE_AZ))
                        })
                        1 ->   FilterSection(booksState.selectedFilter,BookFilterChip.GENRE, onTapFilter = {
                            onAction(BooksActions.SelectFilter(BookFilterChip.GENRE))
                        })
                        2 ->   FilterSection(booksState.selectedFilter,BookFilterChip.AUTHOR,  onTapFilter = {
                            onAction(BooksActions.SelectFilter(BookFilterChip.AUTHOR))
                        })
                    }

                }

                item {
                    // View mode dropdown
                    ViewModeDropDown(
                        selectedViewMode = booksState.selectedViewMode,
                        onViewModeChange = {
                            //  viewMode = it
                            onAction(BooksActions.SelectViewMode(it))
                        },
                        modifier = Modifier.height(33.dp),
                        textSize = TEXT_REGULAR,
                        verticalSpacing = MARGIN_SMALL
                    )
                }

            }

            Spacer(modifier = Modifier.height(MARGIN_MEDIUM_3))

            // ---- Book list section (changes with viewMode) ----
            BookListSection(
                books = booksState.readBookList,
                viewMode =  booksState.selectedViewMode,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = MARGIN_MEDIUM_2),
                onTapLongPress = {
                    onAction(BooksActions.TapLongPress(it))
                },
                onTapItem = {}
            )
        }
    }



}

@Composable
fun FilterSection(
    currentSelectedFilter: BookFilterChip,
    bookFilterChip: BookFilterChip,
    onTapFilter: () -> Unit
) {

    FilterChip(
        selected = currentSelectedFilter.label() == bookFilterChip.label(),
        onClick = { onTapFilter() },
        label = { Text(bookFilterChip.label()) },
        trailingIcon = if (currentSelectedFilter.label() == bookFilterChip.label()) {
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
        )
    )

}

//@Preview
//@Composable
//fun BookScreenPreview(modifier: Modifier = Modifier) {
//    BookScreen(onTapAddToShelves = {})
//}