package org.ttm.libraryapp.feature.home

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import libraryapp.composeapp.generated.resources.Res
import libraryapp.composeapp.generated.resources.profile_sample
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.ttm.libraryapp.common.ui.carousel_screen.ReadBooksCarouselScreen
import org.ttm.libraryapp.core.BACKGROUND_DARK
import org.ttm.libraryapp.core.MARGIN_MEDIUM
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.core.MARGIN_MEDIUM_3
import org.ttm.libraryapp.core.PRIMARY
import org.ttm.libraryapp.core.SURFACE_DARK
import org.ttm.libraryapp.core.TEXT_REGULAR_2X
import org.ttm.libraryapp.core.TEXT_TERTIARY
import org.ttm.libraryapp.feature.home.audiobooks.AudiobooksScreen
import org.ttm.libraryapp.feature.home.ebooks.BookCategorySection
import org.ttm.libraryapp.feature.home.ebooks.EbooksScreen



@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeScreen() {
    var selectedTabIndex by remember { mutableStateOf(0) }
    Scaffold(
        containerColor = BACKGROUND_DARK,
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)
        ) {

            // ─── Search Row ─────────────────
            item {
                SearchRowSection()
            }

            // ─── banner  ─
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                ){
                    ReadBooksCarouselScreen()
                }
            }

            // ─── Tabs: STICKY HEADER (pinned) ─────────────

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
//            item {
//                TabContentSection()
//            }

                // Content for each tab
                when (selectedTabIndex) {
                    0 -> {
                        items(10) {
                            BookCategorySection()

                        }
                    }
                    1 -> {
                            item {  AudiobooksScreen() }
                       }
                }


        }
    }
}

@Composable
fun TabContentSection() {
    EbooksScreen()
//                when (selectedTabIndex) {
//                    0 -> EbooksScreen()
//                    1 -> AudiobooksScreen()
//                }
}

@Composable
fun SearchRowSection() {
    Row(
        modifier = Modifier.fillMaxWidth()
            .padding(MARGIN_MEDIUM_2)
            .clip(RoundedCornerShape(MARGIN_MEDIUM_3))
            .background(SURFACE_DARK)
            .padding(MARGIN_MEDIUM),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            Icons.Default.Search,
            contentDescription = "Search",
            tint = TEXT_TERTIARY,
            modifier = Modifier.padding(start = MARGIN_MEDIUM)
        )

        Text(
            text = "Search Play Books",
            color = TEXT_TERTIARY,
            fontSize = TEXT_REGULAR_2X,
            modifier = Modifier.weight(1f).padding(start = MARGIN_MEDIUM)
        )

        Image(
            painterResource(Res.drawable.profile_sample),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(35.dp)
                .padding(end = MARGIN_MEDIUM)
                .clip(CircleShape)
        )
    }
}
//@Composable
//fun HomeScreen(modifier: Modifier = Modifier) {
//    Scaffold(
//        containerColor = BACKGROUND_DARK,
//
//    ) { innerPadding ->
//
//        Column(modifier = Modifier
//            .fillMaxWidth()
//            .padding(innerPadding)
//        ) {
////
//
//
//
//            Box(modifier = Modifier.fillMaxWidth()
//                .height(200.dp))
//
//            TabSection()
//
//        }
//
//
//
//    }
//
//}

@Preview
@Composable
fun HomeScreenPreview(modifier: Modifier = Modifier) {
    HomeScreen()
}

@Composable
fun TabSection( onTapTabItem: (Int) -> Unit) {
    var selectedIndex by remember { mutableStateOf(0) }

    val tabs = listOf("Ebooks", "Audiobooks")

   // Column(modifier = Modifier.fillMaxSize()) {

        // Top Tabs
        SecondaryTabRow(
            selectedTabIndex = selectedIndex,
            containerColor = SURFACE_DARK,
            indicator = {
                SecondaryIndicator(
                    Modifier.tabIndicatorOffset(selectedIndex,
                        matchContentSize = false),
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


   // }
}
