package org.ttm.libraryapp.feature.home.ui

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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import libraryapp.composeapp.generated.resources.Res
import libraryapp.composeapp.generated.resources.read_book_empty
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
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
import org.ttm.libraryapp.feature.home.state.HomeState
import org.ttm.libraryapp.feature.home.ui.audiobooks.AudiobooksScreen
import org.ttm.libraryapp.feature.home.ui.ebooks.BookCategorySection
import org.ttm.libraryapp.feature.home.viewmodel.HomeViewModel

@Composable
fun HomeRoute(homeViewModel: HomeViewModel,
              onTapCategory: (String) -> Unit,
              onTapBookItem: (BookVO) -> Unit) {

    val homeState by homeViewModel.homeState.collectAsStateWithLifecycle()
    HomeScreen(
        state = homeState,
        onTapCategory = {
            onTapCategory(it)
        },
        onTapBookItem = {bookVO, categoryId, categoryName ->
            homeViewModel.insertBook(bookVO = bookVO,
                categoryId = categoryId,
                categoryName = categoryName,
                releasedDate = homeState.releasedDate)
            onTapBookItem(bookVO)
        }
    )
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeScreen(
    state: HomeState,
    onTapCategory: (String) -> Unit,
    onTapBookItem: (BookVO, Int, String) -> Unit
) {
    var selectedTabIndex by remember { mutableStateOf(0) }

    if(state.loading){
        LoadingDialog(
            onDismissRequest = {}
        )
    }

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
                SearchRowSection()
            }

            //Empty Read Books
            item {

                if(state.readBookList.isEmpty()){
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(BANNER_HEIGHT)
                    ){
                        Column (modifier = Modifier.align(Alignment.Center),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)){
                            Icon(
                                painterResource(Res.drawable.read_book_empty),
                                contentDescription = null,
                                modifier = Modifier.size(100.dp),
                                tint = PRIMARY_DARK
                            )

                            Text("Let's find your next read",
                                fontSize = TEXT_REGULAR_3X,
                                color = TEXT_GRAY
                            )
                        }

                    }
                }else{


                    //Read Books carousel view

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(BANNER_HEIGHT)
                ){
                    ReadBooksCarouselSection(state.readBookList)
                }


                }


            }


            //STICKY HEADER (Tabs)

            stickyHeader {
                Surface(
                    color = BACKGROUND_DARK,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    TabSection(onTapTabItem = {selectedIndex ->
                        selectedTabIndex = selectedIndex

                    })
                }
            }

                // Content for each tab
                when (selectedTabIndex) {
                    0 -> {
                        //Ebooks Section
                        itemsIndexed(state.bookListVO) { index, bookListVOItem ->
                            BookCategorySection(
                                bookListVOItem = bookListVOItem,
                                onTapCategory = {
                                    onTapCategory(it)
                                },
                                onTapBookItem = {
                                    onTapBookItem(it,bookListVOItem.listId,bookListVOItem.listName)
                                },
                                modifier = Modifier.padding(top = MARGIN_MEDIUM_2)
                            )

                        }

                    }
                    1 -> {
                        //AudioBooks Section
                            item {  AudiobooksScreen() }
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
fun TabSection( onTapTabItem: (Int) -> Unit) {
    val tabs = listOf("Ebooks", "Audiobooks")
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
