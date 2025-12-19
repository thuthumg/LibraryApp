package org.ttm.libraryapp.feature.home.ui.ebooks

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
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
import libraryapp.composeapp.generated.resources.Res
import libraryapp.composeapp.generated.resources.ic_filter
import libraryapp.composeapp.generated.resources.ic_recent
import libraryapp.composeapp.generated.resources.sample_book_1
import libraryapp.composeapp.generated.resources.sample_book_2
import libraryapp.composeapp.generated.resources.sample_book_3
import libraryapp.composeapp.generated.resources.sample_book_4
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.ttm.libraryapp.common.ui.SearchRowSection
import org.ttm.libraryapp.common.ui.ViewMode
import org.ttm.libraryapp.common.ui.ViewModeDropDown
import org.ttm.libraryapp.core.BACKGROUND_DARK
import org.ttm.libraryapp.core.MARGIN_MEDIUM
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.core.MARGIN_MEDIUM_3
import org.ttm.libraryapp.core.TEXT_TERTIARY
import org.ttm.libraryapp.feature.home.state.CategoryDetailState
import org.ttm.libraryapp.feature.home.viewmodel.CategoryDetailViewModel

//data class Book(
//    val id: String,
//    val title: String,
//    val author: String,
//    val image: DrawableResource
//)


@Composable
fun CategoryDetailRoute(categoryDetailViewModel: CategoryDetailViewModel,
                        onTapAddToShelves: () -> Unit) {

    val categoryDetailState by categoryDetailViewModel.categoryDetailState.collectAsStateWithLifecycle()

    CategoryDetailScreen(
        categoryDetailState =categoryDetailState,
        onTapAddToShelves = {
            onTapAddToShelves()
        }
    )

}


@Composable
fun CategoryDetailScreen(
    categoryDetailState: CategoryDetailState,
    onTapAddToShelves: () -> Unit
) {

    // ---- View mode state ----
    var viewMode by remember { mutableStateOf(ViewMode.List) }

//    val books = remember {
//        listOf(
//            Book("1", "Kotlin Development Essentials", "Adam Jones",Res.drawable.sample_book_3),
//            Book("2", "Kotlin in Action", "Dmitry Jemerov",Res.drawable.sample_book_2),
//            Book("3", "Atomic Habits", "James Clear",Res.drawable.sample_book_1),
//            Book("4", "Kotlin 2.0 Crash Course", "Elara Drevyn",Res.drawable.sample_book_4),
//
//
//        )
//    }

    Scaffold(
        containerColor = BACKGROUND_DARK,
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            SearchRowSection()

            Row(
                modifier = Modifier.padding(start = MARGIN_MEDIUM_3),
                horizontalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2),
                verticalAlignment = Alignment.CenterVertically
            ) {

                // Filter Icon Box
                FilterIconSection()

                // Sort / Recent Box
                RecentSection()

                // View mode dropdown
                ViewModeDropDown(
                    selectedViewMode = viewMode,
                    onViewModeChange = { viewMode = it }
                )
            }

            Spacer(modifier = Modifier.height(MARGIN_MEDIUM_3))

            // ---- Book list section (changes with viewMode) ----
            BookListSection(
                books = categoryDetailState.bookListVO,
                viewMode = viewMode,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = MARGIN_MEDIUM_3),
                onTapAddToShelves = {
                    onTapAddToShelves()
                }
            )
        }
    }
}

@Composable
private fun RecentSection() {
    Box(
        modifier = Modifier
            .background(
                color = Color.Black,
                shape = RoundedCornerShape(8.dp)
            )
            .border(
                width = 1.dp,
                color = TEXT_TERTIARY,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM)
        ) {

            Icon(
                painterResource(Res.drawable.ic_recent),
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(15.dp)
            )

            Text(
                text = "Recent",
                color = Color.White,
                modifier = Modifier.padding(end = 4.dp)
            )

            Icon(
                imageVector = Icons.Default.ArrowDropDown,
                contentDescription = null,
                tint = Color.White
            )
        }
    }
}

@Composable
fun FilterIconSection() {
    Box(
        modifier = Modifier
            .background(
                color = Color.Black,
                shape = RoundedCornerShape(8.dp)
            )
            .border(
                width = 1.dp,
                color = TEXT_TERTIARY,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Icon(
            painterResource(Res.drawable.ic_filter),
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(25.dp)
        )
    }
}


@Preview
@Composable
fun CategoryDetailScreenPreview() {
    CategoryDetailScreen(
        onTapAddToShelves = {},
        categoryDetailState = CategoryDetailState()
    )
}