package org.ttm.libraryapp.feature.home.mvi.ui

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults.SecondaryIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.collectLatest
import libraryapp.composeapp.generated.resources.Res
import libraryapp.composeapp.generated.resources.read_book_empty
import org.jetbrains.compose.resources.painterResource
import org.ttm.libraryapp.common.ui.CommonAlertDialog
import org.ttm.libraryapp.common.ui.LoadingDialog
import org.ttm.libraryapp.common.ui.SearchRowSection
import org.ttm.libraryapp.common.ui.carousel_screen.ReadBooksCarouselSection
import org.ttm.libraryapp.core.BACKGROUND_DARK
import org.ttm.libraryapp.core.BANNER_HEIGHT
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.core.PRIMARY
import org.ttm.libraryapp.core.PRIMARY_DARK
import org.ttm.libraryapp.core.SURFACE_DARK
import org.ttm.libraryapp.core.TEXT_GRAY
import org.ttm.libraryapp.core.TEXT_REGULAR_3X
import org.ttm.libraryapp.core.TEXT_TERTIARY
import org.ttm.libraryapp.feature.home.data.vos.BookVO
import org.ttm.libraryapp.feature.home.mvi.actions.HomeActions
import org.ttm.libraryapp.feature.home.mvi.events.HomeEvents
import org.ttm.libraryapp.feature.home.mvi.state.HomeState
import org.ttm.libraryapp.feature.home.mvi.ui.audiobooks.AudiobooksScreen
import org.ttm.libraryapp.feature.home.mvi.ui.ebooks.BookCategorySection
import org.ttm.libraryapp.feature.home.mvi.viewmodel.HomeViewModel

@Composable
fun HomeRoute(
    homeViewModel: HomeViewModel,
    onNavigateToCategoryDetail: (String) -> Unit,
    onNavigateToBookDetail: (BookVO) -> Unit,
    onNavigateToSearch: () -> Unit,
) {

    val homeState by homeViewModel.homeState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        homeViewModel.navigationSharedFlow.collectLatest { events ->
            when (events) {
                is HomeEvents.NavigateToBookDetail -> {
                    onNavigateToBookDetail(events.bookVO)
                }

                is HomeEvents.NavigateToCategoryDetail -> {
                    onNavigateToCategoryDetail(events.categoryName)
                }

                is HomeEvents.NavigateToSearch -> {
                    onNavigateToSearch()
                }
            }
        }
    }


    HomeScreen(
        homeState = homeState,
        onAction = {actions ->
           homeViewModel.onAction(actions)
        }
    )
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeScreen(
    homeState: HomeState,
    onAction: (HomeActions) -> Unit) {

    /************ Loading *****************/
    if (homeState.loading) {
        LoadingDialog(
            onDismissRequest = {}
        )
    }
    /************ Api Fail *****************/
    if (homeState.message.isNotEmpty()) {
        CommonAlertDialog(
            title = "Error",
            message = homeState.message,
            onConfirm = {
                onAction(HomeActions.OnErrorDialogDismissed())
            }
        )
    }

    /******************** Home Screen *********************************/
    Scaffold(
        modifier = Modifier.padding(bottom = 85.dp),
        containerColor = BACKGROUND_DARK,
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)
        ) {

            //Search
            item {
                SearchRowSection(
                    onTapSearch = {
                        onAction(HomeActions.TapSearch())
                    }
                )
            }

            //Empty Read Books
            item {

                if (homeState.readBookList.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(BANNER_HEIGHT)
                    ) {
                        Column(
                            modifier = Modifier.align(Alignment.Center),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)
                        ) {
                            Icon(
                                painterResource(Res.drawable.read_book_empty),
                                contentDescription = null,
                                modifier = Modifier.size(100.dp),
                                tint = PRIMARY_DARK
                            )

                            Text(
                                "Let's find your next read",
                                fontSize = TEXT_REGULAR_3X,
                                color = TEXT_GRAY
                            )
                        }

                    }
                } else {
                    //Read Books carousel view
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(BANNER_HEIGHT)
                    ) {
                        ReadBooksCarouselSection(homeState.readBookList,
                            onTapCarouselItem = {bookVO ->
                                onAction(HomeActions.TapCarouselItem(
                                    bookVO = bookVO
                                ))
                            })
                    }
                }
            }


            //STICKY HEADER (Tabs)
            stickyHeader {
                Surface(
                    color = BACKGROUND_DARK,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    TabSection(
                        onTapTabItem = { selectedIndex ->
                            onAction(HomeActions.TapTitleTab(selectedIndex))

                        })
                }
            }

            // Content for each tab
            when (homeState.selectedTab) {
                0 -> {
                    //Ebooks Section
                    itemsIndexed(homeState.bookListVO) { index, bookListVOItem ->
                        BookCategorySection(
                            bookListVOItem = bookListVOItem,
                            onTapMore = { categoryName ->
                                onAction(HomeActions.TapMore(categoryName))
                            },
                            onTapBookItem = {bookVO ->
                                onAction(HomeActions.TapBookItem(
                                    bookVO = bookVO,
                                    categoryId = bookListVOItem.listId,
                                    categoryName = bookListVOItem.listName,
                                    releasedDate = homeState.releasedDate
                                ))

                            },
                            modifier = Modifier.padding(top = MARGIN_MEDIUM_2)
                        )

                    }

                }

                1 -> {
                    //AudioBooks Section
                    item { AudiobooksScreen() }
                }
            }


        }
    }
}


//@Preview
//@Composable
//fun HomeScreenPreview() {
//    HomeScreen(state = HomeState(), onTapCategory = {}, onTapBookItem = {})
//}

@Composable
fun TabSection(onTapTabItem: (Int) -> Unit) {
    val tabs = listOf("Ebooks", "Audiobooks")
    var selectedIndex by remember { mutableStateOf(0) }


    // Top Tabs
    SecondaryTabRow(
        selectedTabIndex = selectedIndex,
        containerColor = SURFACE_DARK,
        indicator = {

            SecondaryIndicator(
                Modifier.tabIndicatorOffset(
                    selectedIndex,
                    matchContentSize = true
                ),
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
