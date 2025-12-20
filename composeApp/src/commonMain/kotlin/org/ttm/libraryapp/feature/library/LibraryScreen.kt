package org.ttm.libraryapp.feature.library

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults.SecondaryIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import org.ttm.libraryapp.common.ui.SearchRowSection
import org.ttm.libraryapp.core.BACKGROUND_DARK
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.core.PRIMARY
import org.ttm.libraryapp.core.SURFACE_DARK
import org.ttm.libraryapp.core.TEXT_TERTIARY
import org.ttm.libraryapp.feature.library.books.ui.BooksRoute
import org.ttm.libraryapp.feature.library.books.viewmodel.BooksViewModel
import org.ttm.libraryapp.feature.library.shelves.ui.list.ShelvesRoute
import org.ttm.libraryapp.feature.library.shelves.viewmodel.ShelvesViewModel

@Composable
fun LibraryScreen(
    onTapCreateNew: ()-> Unit,
    onTapAddToShelves: () -> Unit,
    onTapDetail: (Int) -> Unit) {

    var selectedTabIndex by remember { mutableStateOf(0) }

    Scaffold(
        containerColor = BACKGROUND_DARK,
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)
        ) {

            //Search

                SearchRowSection()


            //STICKY HEADER (Tabs)

                Surface(
                    color = BACKGROUND_DARK,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    LibraryTabSection(onTapTabItem = {selectedIndex ->
                        selectedTabIndex = selectedIndex

                    })
                }


            // Content for each tab
            when (selectedTabIndex) {
                0 -> {

                    val viewModel = koinViewModel<BooksViewModel>()

                    BooksRoute(
                        viewModel = viewModel,
                        onTapAddToShelves = {
                            onTapAddToShelves()
                        }
                    )
                }
                1 -> {

                    val viewModel = koinViewModel<ShelvesViewModel>()

                    ShelvesRoute(
                        shelvesViewModel = viewModel,
                        onTapCreateNew = {
                            onTapCreateNew()
                        },
                        onTapDetail = {
                            onTapDetail(it)
                        }
                    )
                }
            }


        }
    }
}
@Composable
fun LibraryTabSection( onTapTabItem: (Int) -> Unit) {
    val tabs = listOf("Books", "Shelves")
    var selectedIndex by remember { mutableStateOf(0) }


    // Top Tabs
    SecondaryTabRow(
        selectedTabIndex = selectedIndex,
        containerColor = SURFACE_DARK,
        indicator = {
            SecondaryIndicator(
                Modifier.tabIndicatorOffset(selectedIndex,
                    matchContentSize = true),
                color = PRIMARY
            )
        }

    ) {
        tabs.forEachIndexed { index, title ->
            Tab(
                selected = selectedIndex == index,
                onClick = {
                    selectedIndex = index
                    onTapTabItem(index)
                },
                text = {
                    Text(
                        title,
                        color = if (selectedIndex == index)
                            PRIMARY
                        else
                            TEXT_TERTIARY
                    )
                }
            )
        }
    }

}
//@Preview
//@Composable
//fun LibraryScreenPreview() {
//    LibraryScreen(onTapCreateNew = {}, onTapAddToShelves = {})
//}