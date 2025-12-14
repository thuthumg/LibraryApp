package org.ttm.libraryapp.feature.library.books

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
import libraryapp.composeapp.generated.resources.Res
import libraryapp.composeapp.generated.resources.sample_book_1
import libraryapp.composeapp.generated.resources.sample_book_2
import libraryapp.composeapp.generated.resources.sample_book_3
import libraryapp.composeapp.generated.resources.sample_book_4
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.ttm.libraryapp.common.ui.ViewMode
import org.ttm.libraryapp.common.ui.ViewModeDropDown
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.core.MARGIN_MEDIUM_3
import org.ttm.libraryapp.core.MARGIN_SMALL
import org.ttm.libraryapp.core.PRIMARY
import org.ttm.libraryapp.core.TEXT_ON_PRIMARY
import org.ttm.libraryapp.core.TEXT_REGULAR
import org.ttm.libraryapp.feature.home.ebooks.Book
import org.ttm.libraryapp.feature.home.ebooks.BookListSection

@Composable
fun BookScreen(modifier: Modifier = Modifier,
               onTapAddToShelves: () -> Unit) {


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

        Column(
            modifier = Modifier
                .fillMaxSize()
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

@Composable
fun FilterSection(filterName: String) {  var selected by remember { mutableStateOf(false) }

    FilterChip(
        selected = selected,
        onClick = { selected = !selected },
        label = { Text(filterName) },
        trailingIcon = if (selected) {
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

@Preview
@Composable
fun BookScreenPreview(modifier: Modifier = Modifier) {
    BookScreen(onTapAddToShelves = {})
}