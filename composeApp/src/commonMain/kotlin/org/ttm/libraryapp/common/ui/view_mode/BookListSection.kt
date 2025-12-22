package org.ttm.libraryapp.common.ui.view_mode

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.ttm.libraryapp.feature.home.data.vos.BookVO

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun BookListSection(
    books: List<BookVO>,
    viewMode: ViewMode,
    modifier: Modifier = Modifier,
    onTapLongPress: (BookVO) -> Unit,
    onTapItem: (BookVO) -> Unit
) {
    when (viewMode) {
        ViewMode.LargeGrid -> {
            LazyVerticalGrid(
                modifier = modifier,
                columns = GridCells.Fixed(2),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                itemsIndexed(books){ _, bookItem ->
                    BookGridItem(
                        book = bookItem,
                        large = true,
                        onTapLongPress = {
                            onTapLongPress(bookItem)
                        },
                        onTapItem = {
                            onTapItem(bookItem)
                        }
                    )
                }
            }
        }

        ViewMode.SmallGrid -> {
            LazyVerticalGrid(
                modifier = modifier,
                columns = GridCells.Fixed(3),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                itemsIndexed(books) { _,bookItem ->
                    BookGridItem(
                        book = bookItem,
                        large = false,
                        onTapLongPress = {
                            onTapLongPress(bookItem)
                        },
                        onTapItem = {
                            onTapItem(bookItem)
                        }
                    )
                }
            }
        }

        ViewMode.List -> {
            LazyColumn(
                modifier = modifier,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                itemsIndexed(books) { index , bookItem->
                    BookListItem(
                        book = bookItem,
                        onTapLongPress = {
                            onTapLongPress(bookItem)
                        },
                        onTapItem = {
                            onTapItem(bookItem)
                        }
                    )
                }
            }
        }
    }
}

