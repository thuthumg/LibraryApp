package org.ttm.libraryapp.feature.search.mvi.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.collectLatest
import org.ttm.libraryapp.common.ui.view_mode.BookListItem
import org.ttm.libraryapp.core.BACKGROUND_DARK
import org.ttm.libraryapp.core.MARGIN_LARGE
import org.ttm.libraryapp.core.TEXT_ON_PRIMARY
import org.ttm.libraryapp.core.TEXT_REGULAR_2X
import org.ttm.libraryapp.core.TEXT_SECONDARY
import org.ttm.libraryapp.feature.home.data.vos.BookVO
import org.ttm.libraryapp.feature.search.mvi.actions.SearchActions
import org.ttm.libraryapp.feature.search.mvi.events.SearchEvents
import org.ttm.libraryapp.feature.search.mvi.state.SearchState
import org.ttm.libraryapp.feature.search.mvi.viewmodel.SearchViewModel


@Composable
fun SearchRoute(searchViewModel: SearchViewModel,
                onNavigateToBack: () -> Unit,
                onNavigateToBookDetail: (BookVO) -> Unit) {

    val searchState by searchViewModel.searchState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit){
        searchViewModel.navigationSharedFlow.collectLatest { events ->
            when(events){
                is SearchEvents.NavigateToBack -> {
                    onNavigateToBack()
                }
                is SearchEvents.NavigateToBookDetail -> {
                    onNavigateToBookDetail(events.bookVO)
                }
            }
        }
    }

    SearchScreen(
        searchState = searchState,
        onAction = {
            searchViewModel.onAction(it)
        }
    )

}


@Composable
fun SearchScreen(
    searchState: SearchState,
    onAction: (SearchActions) -> Unit

) {

    Scaffold(
        containerColor = BACKGROUND_DARK,
        topBar = {
            Column {
                SearchTopBar(
                    query = searchState.searchTxt,
                    onQueryChange = { //query = it
                                    onAction(SearchActions.OnSearchTextChanged(it))
                                    },
                    onBack = {
                        onAction(SearchActions.TapBack())
                    },
                    onSearchClick = { //onSearch(query)
                        onAction(SearchActions.OnSearchTextChanged(searchState.searchTxt))
                    }
                )
                HorizontalDivider(
                    thickness = 1.dp,
                    color = TEXT_SECONDARY
                )
            }

        }
    ) { innerPadding ->


        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(BACKGROUND_DARK)
        ) {
            // Empty state center text

            item {
                if(searchState.bookListVO.isEmpty()){
                    Text(
                        text = "No eBook results found",
                        color = TEXT_ON_PRIMARY,
                        fontSize = TEXT_REGULAR_2X,
                        modifier = Modifier.fillMaxSize().padding(top = MARGIN_LARGE),
                        textAlign = TextAlign.Center
                            //.align(Alignment.TopCenter).padding(top = 96.dp)
                    )

                }
            }



            itemsIndexed(searchState.bookListVO) { index,bookItem ->
                BookListItem(
                    book = bookItem,
                    onTapLongPress = {
                    },
                    onTapItem = {

                        onAction(SearchActions.TapBookItem(
                            bookVO = bookItem,
                            categoryId = bookItem.categoryId ?: 0,
                            categoryName = bookItem.categoryName ?: "",
                            releasedDate =bookItem.releasedDate ?: ""
                        ))
                    },
                    bookImageWidth = 60.dp,
                    bookImageHeight = 80.dp

                )
            }

        }
    }
}

@Composable
private fun SearchTopBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onBack: () -> Unit,
    onSearchClick: () -> Unit
) {
    val fieldBg = Color.Transparent

    Surface(color = BACKGROUND_DARK) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .height(56.dp)
                .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = TEXT_ON_PRIMARY)
            }

            TextField(
                value = query,
                onValueChange = onQueryChange,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                singleLine = true,
                placeholder = { Text("Search", color = TEXT_SECONDARY) },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = fieldBg,
                    unfocusedContainerColor = fieldBg,
                    disabledContainerColor = fieldBg,

                    focusedTextColor = TEXT_ON_PRIMARY,
                    unfocusedTextColor = TEXT_ON_PRIMARY,

                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent,

                    cursorColor = TEXT_ON_PRIMARY
                )
            )

            IconButton(onClick = onSearchClick) {
                Icon(Icons.Filled.Search, contentDescription = "Search", tint = TEXT_ON_PRIMARY)
            }

        }
    }
}
