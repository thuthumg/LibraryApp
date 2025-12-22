package org.ttm.libraryapp.feature.library.mvi.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults.SecondaryIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel
import org.ttm.libraryapp.common.ui.SearchRowSection
import org.ttm.libraryapp.core.BACKGROUND_DARK
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.core.PRIMARY
import org.ttm.libraryapp.core.SURFACE_DARK
import org.ttm.libraryapp.core.TEXT_SECONDARY
import org.ttm.libraryapp.core.TEXT_TERTIARY
import org.ttm.libraryapp.feature.home.data.vos.BookVO
import org.ttm.libraryapp.feature.library.mvi.actions.LibraryActions
import org.ttm.libraryapp.feature.library.mvi.events.LibraryEvents
import org.ttm.libraryapp.feature.library.mvi.state.LibraryState
import org.ttm.libraryapp.feature.library.mvi.ui.books.BooksRoute
import org.ttm.libraryapp.feature.library.mvi.ui.shelves.list.ShelvesRoute
import org.ttm.libraryapp.feature.library.mvi.viewmodel.BooksViewModel
import org.ttm.libraryapp.feature.library.mvi.viewmodel.LibraryViewModel
import org.ttm.libraryapp.feature.library.mvi.viewmodel.ShelvesViewModel

@Composable
fun LibraryRoute(libraryViewModel: LibraryViewModel,
                 onNavigateToShelfCreate: ()-> Unit,
                 onNavigateToAddToShelves: (BookVO) -> Unit,
                 onNavigateToShelfDetail: (Int) -> Unit,
                 onNavigateToSearch: () -> Unit) {

    val libraryState by libraryViewModel.libraryState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit){
        libraryViewModel.navigationSharedFlow.collectLatest {libraryEvents ->
            when(libraryEvents){

                is LibraryEvents.NavigateToSearch -> {
                    onNavigateToSearch()
                }

                is LibraryEvents.NavigateToAddToShelves ->{
                    onNavigateToAddToShelves(libraryEvents.bookVO)
                }
                is LibraryEvents.NavigateToShelfCreate ->{
                    onNavigateToShelfCreate()
                }
                is LibraryEvents.NavigateToShelfDetail -> {
                    onNavigateToShelfDetail(libraryEvents.shelfId)
                }
            }
        }
    }

    LibraryScreen(
        libraryState = libraryState,
        onAction = {
            libraryViewModel.onAction(it)
        }
    )

}


@Composable
fun LibraryScreen(
    libraryState: LibraryState,
    onAction: (LibraryActions) -> Unit,
) {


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

                SearchRowSection(
                    onTapSearch = {
                        onAction(LibraryActions.TapSearch())
                    }
                )


            //STICKY HEADER (Tabs)

                Surface(
                    color = BACKGROUND_DARK,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    LibraryTabSection(
                        libraryState.selectedTab,
                        onTapTabItem = {selectedIndex ->
                        onAction(LibraryActions.TapTitleTab(selectedIndex))
                    })
                }


            // Content for each tab
            when (libraryState.selectedTab) {
                0 -> {

                    val viewModel = koinViewModel<BooksViewModel>()

                    BooksRoute(
                        booksViewModel = viewModel,
                        onTapAddToShelves = {
                            onAction(LibraryActions.TapAddToShelves(it))
                        }
                    )
                }
                1 -> {

                    val viewModel = koinViewModel<ShelvesViewModel>()

                    ShelvesRoute(
                        shelvesViewModel = viewModel,
                        onTapCreateNew = {
                            onAction(LibraryActions.TapCreateNew())
                        },
                        onTapDetail = {
                            onAction(LibraryActions.TapShelfDetail(it))
                        }
                    )
                }
            }


        }
    }
}
@Composable
fun LibraryTabSection(
    selectedTab : Int,
    onTapTabItem: (Int) -> Unit) {
    val tabs = listOf("Books", "Shelves")
    // Top Tabs
    SecondaryTabRow(
        selectedTabIndex = selectedTab,
        containerColor = SURFACE_DARK,
        indicator = {
            SecondaryIndicator(
                Modifier.tabIndicatorOffset(selectedTab,
                    matchContentSize = true),
                color = PRIMARY
            )
        },
        divider= {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(TEXT_SECONDARY)
            )
        }

    ) {
        tabs.forEachIndexed { index, title ->
            Tab(
                selected = selectedTab == index,
                onClick = {
                    onTapTabItem(index)
                },
                text = {
                    Text(
                        title,
                        color = if (selectedTab == index)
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