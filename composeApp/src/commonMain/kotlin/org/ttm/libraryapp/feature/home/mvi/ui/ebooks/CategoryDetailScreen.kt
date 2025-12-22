package org.ttm.libraryapp.feature.home.mvi.ui.ebooks

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.collectLatest
import libraryapp.composeapp.generated.resources.Res
import libraryapp.composeapp.generated.resources.ic_filter
import libraryapp.composeapp.generated.resources.ic_recent
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.ttm.libraryapp.common.ui.view_mode.BookListSection
import org.ttm.libraryapp.common.ui.SearchRowSection
import org.ttm.libraryapp.common.ui.view_mode.ViewMode
import org.ttm.libraryapp.common.ui.view_mode.ViewModeDropDown
import org.ttm.libraryapp.core.BACKGROUND_DARK
import org.ttm.libraryapp.core.MARGIN_MEDIUM
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.core.MARGIN_MEDIUM_3
import org.ttm.libraryapp.core.TEXT_TERTIARY
import org.ttm.libraryapp.feature.home.data.vos.BookVO
import org.ttm.libraryapp.feature.home.mvi.actions.CategoryDetailActions
import org.ttm.libraryapp.feature.home.mvi.events.CategoryDetailEvents
import org.ttm.libraryapp.feature.home.mvi.state.CategoryDetailState
import org.ttm.libraryapp.feature.home.mvi.viewmodel.CategoryDetailViewModel
import org.ttm.libraryapp.feature.library.mvi.actions.BooksActions
import org.ttm.libraryapp.feature.library.mvi.ui.shelves.dialog_alert_bottom_sheet.BookActionsBottomSheet

@Composable
fun CategoryDetailRoute(
    categoryDetailViewModel: CategoryDetailViewModel,
    onNavigateToBookDetail: (BookVO) -> Unit,
    onNavigateToSearch: () -> Unit,
) {

    val categoryDetailState by categoryDetailViewModel.categoryDetailState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        categoryDetailViewModel.navigationSharedFlow.collectLatest { events ->
            when (events) {
                is CategoryDetailEvents.NavigateToBookDetail -> {
                    onNavigateToBookDetail(events.bookVO)
                }

                is CategoryDetailEvents.NavigateToSearch -> {
                    onNavigateToSearch()
                }
            }
        }
    }


    CategoryDetailScreen(
        categoryDetailState = categoryDetailState,
        onAction = {
            categoryDetailViewModel.onAction(it)
        }
    )

}


@Composable
fun CategoryDetailScreen(
    categoryDetailState: CategoryDetailState,
    onAction: (CategoryDetailActions) -> Unit,
) {

//    if(categoryDetailState.showMoreBottomSheet){
//        categoryDetailState.selectedBookItem?.let {bookVO ->
//            BookActionsBottomSheet(
//                book =bookVO,
//                onDismiss = {
//                    onAction(CategoryDetailActions.OnDialogDismissed())
//                },
//                onTapAddToShelves = {
//                    onAction(CategoryDetailActions.TapAddToShelves(it))
//                }
//            )
//        }
//
//    }


    Scaffold(
        containerColor = BACKGROUND_DARK,
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            SearchRowSection(
                onTapSearch = {
                    onAction(CategoryDetailActions.TapSearch())
                }
            )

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
                    selectedViewMode = categoryDetailState.selectedViewMode,
                    onViewModeChange = {
                        //  viewMode = it
                        onAction(CategoryDetailActions.SelectViewMode(it))
                    },
                )
            }

            Spacer(modifier = Modifier.height(MARGIN_MEDIUM_3))

            // ---- Book list section (changes with viewMode) ----
            BookListSection(
                books = categoryDetailState.bookListVO,
                viewMode = categoryDetailState.selectedViewMode,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = MARGIN_MEDIUM_2),
                onTapLongPress = {

                },
                onTapItem = {
                    onAction(CategoryDetailActions.TapBookItem(it))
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

//
//@Preview
//@Composable
//fun CategoryDetailScreenPreview() {
//    CategoryDetailScreen(
//        onTapAddToShelves = {},
//        categoryDetailState = CategoryDetailState()
//    )
//}