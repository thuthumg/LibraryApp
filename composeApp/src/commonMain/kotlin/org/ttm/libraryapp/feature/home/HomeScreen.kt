package org.ttm.libraryapp.feature.home

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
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
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.ttm.libraryapp.common.ui.SearchRowSection
import org.ttm.libraryapp.common.ui.carousel_screen.ReadBooksCarouselSection
import org.ttm.libraryapp.core.BACKGROUND_DARK
import org.ttm.libraryapp.core.BANNER_HEIGHT
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.core.PRIMARY
import org.ttm.libraryapp.core.SURFACE_DARK
import org.ttm.libraryapp.core.TEXT_TERTIARY
import org.ttm.libraryapp.feature.home.audiobooks.AudiobooksScreen
import org.ttm.libraryapp.feature.home.ebooks.BookCategorySection



@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeScreen(
    onTapCategory: () -> Unit,
    onTapBookItem: () -> Unit
) {
    var selectedTabIndex by remember { mutableStateOf(0) }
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

            //Read Books carousel view
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(BANNER_HEIGHT)
                ){
                    ReadBooksCarouselSection()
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
                        items(10) {
                            BookCategorySection(
                                onTapCategory = {
                                    onTapCategory()
                                },
                                onTapBookItem = {
                                    onTapBookItem()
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


@Preview
@Composable
fun HomeScreenPreview() {
    HomeScreen(onTapCategory = {}, onTapBookItem = {})
}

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
