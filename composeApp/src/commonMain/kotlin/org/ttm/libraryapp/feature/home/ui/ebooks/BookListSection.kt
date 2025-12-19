package org.ttm.libraryapp.feature.home.ui.ebooks

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.ttm.libraryapp.common.ui.BookGridItem
import org.ttm.libraryapp.common.ui.BookListItem
import org.ttm.libraryapp.common.ui.ViewMode
import org.ttm.libraryapp.feature.home.data.vos.BookVO

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun BookListSection(
    showCheckMarkIcon: Boolean = false,
    books: List<BookVO>,
    viewMode: ViewMode,
    modifier: Modifier = Modifier,
    onTapAddToShelves: () -> Unit
) {
    when (viewMode) {
        ViewMode.LargeGrid -> {
            LazyVerticalGrid(
                modifier = modifier,
                columns = GridCells.Fixed(2),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(books.size) { index ->
                    BookGridItem(
                        book = books[index],
                        large = true,
                        showCheckMarkIcon = showCheckMarkIcon,
                        onTapAddToShelves = {
                            onTapAddToShelves()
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
                items(books.size) { index ->
                    BookGridItem(
                        book = books[index],
                        large = false,
                        showCheckMarkIcon = showCheckMarkIcon,
                        onTapAddToShelves = {
                            onTapAddToShelves()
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
                items(books.size) { index ->
                    BookListItem(book = books[index],
                        onTapAddToShelves = {
                            onTapAddToShelves()
                        })
                }
            }
        }
    }
}

