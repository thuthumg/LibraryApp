package org.ttm.libraryapp.feature.library.mvi.ui.shelves.detail

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.collectLatest
import libraryapp.composeapp.generated.resources.Res
import libraryapp.composeapp.generated.resources.ic_more
import org.jetbrains.compose.resources.painterResource
import org.ttm.libraryapp.common.ui.BookFilterChip
import org.ttm.libraryapp.common.ui.ShelfEditTextSection
import org.ttm.libraryapp.common.ui.view_mode.ViewModeDropDown
import org.ttm.libraryapp.core.MARGIN_MEDIUM
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.core.MARGIN_MEDIUM_3
import org.ttm.libraryapp.core.MARGIN_SMALL
import org.ttm.libraryapp.core.SURFACE_DARK
import org.ttm.libraryapp.core.TEXT_GRAY
import org.ttm.libraryapp.core.TEXT_ON_PRIMARY
import org.ttm.libraryapp.core.TEXT_REGULAR
import org.ttm.libraryapp.core.TEXT_REGULAR_3X
import org.ttm.libraryapp.core.TEXT_SMALL
import org.ttm.libraryapp.feature.home.data.vos.BookVO
import org.ttm.libraryapp.common.ui.view_mode.BookListSection
import org.ttm.libraryapp.feature.library.mvi.actions.ShelfDetailActions
import org.ttm.libraryapp.feature.library.mvi.events.ShelfDetailEvents
import org.ttm.libraryapp.feature.library.mvi.state.ShelfDetailState
import org.ttm.libraryapp.feature.library.mvi.ui.books.FilterSection
import org.ttm.libraryapp.feature.library.mvi.ui.shelves.dialog_alert_bottom_sheet.BookActionsBottomSheet
import org.ttm.libraryapp.feature.library.mvi.ui.shelves.dialog_alert_bottom_sheet.DeleteConfirmAlert
import org.ttm.libraryapp.feature.library.mvi.ui.shelves.dialog_alert_bottom_sheet.EditShelfBottomSheet
import org.ttm.libraryapp.feature.library.mvi.viewmodel.ShelfDetailViewModel


@Composable
fun ShelfDetailRoute(shelfDetailViewModel: ShelfDetailViewModel,
                     onNavigateToShelves: () -> Unit,
                     onNavigateToAddToShelves:(BookVO) -> Unit) {

    val shelfDetailState by shelfDetailViewModel.shelfDetailState.collectAsStateWithLifecycle()


    LaunchedEffect(Unit){
        shelfDetailViewModel.navigationSharedFlow.collectLatest {events ->

            when(events){
                is ShelfDetailEvents.NavigateToShelves -> {
                    onNavigateToShelves()
                }

                is ShelfDetailEvents.NavigateToAddToShelves -> {
                    onNavigateToAddToShelves(events.bookVO)
                }
            }
        }
    }


    ShelfDetailScreen(
        shelfDetailState = shelfDetailState,
        onAction = {
            shelfDetailViewModel.onAction(it)
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShelfDetailScreen(
    shelfDetailState: ShelfDetailState,
    onAction: (ShelfDetailActions) -> Unit) {


    if(shelfDetailState.showShelfEditAlertDialog){
        EditShelfBottomSheet(
            onDismiss = {
                onAction(ShelfDetailActions.TapCancel())
            },
            onTapDeleteShelf = {

                onAction(ShelfDetailActions.TapDeleteShelf())

            },
            onTapRenameShelf = {
                onAction(ShelfDetailActions.TapRenameShelf())
            }
        )
    }

    if(shelfDetailState.showDeleteMsg){
        DeleteConfirmAlert(
            shelfName = shelfDetailState.shelfVO?.shelfName.toString(),
            onConfirm = {
                shelfDetailState.shelfVO?.let {shelfVO ->
                    onAction(ShelfDetailActions.OnDeleteDialogDismissed(shelfVO.id))
                }
            },
            onDismiss = {
                onAction(ShelfDetailActions.TapCancel())
            }
        )
    }

    if(shelfDetailState.showMoreBottomSheet){
        shelfDetailState.selectedBookItem?.let {bookVO ->
            BookActionsBottomSheet(
                book =bookVO,
                onDismiss = {
                    onAction(ShelfDetailActions.OnDialogDismissed())
                },
                onTapAddToShelves = {
                    onAction(ShelfDetailActions.TapAddToShelves(it))
                }
            )
        }

    }





    Scaffold(
        containerColor = SURFACE_DARK,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SURFACE_DARK
                ),
                title = {
                    Text(
                        "Library",
                        color = TEXT_ON_PRIMARY,
                        fontSize = TEXT_REGULAR_3X,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                navigationIcon = {
                    Icon(
                        Icons.AutoMirrored.Default.KeyboardArrowLeft,
                        contentDescription = null,
                        modifier = Modifier.size(35.dp)
                            .padding(end = MARGIN_MEDIUM)
                            .clickable{
                                onAction(ShelfDetailActions.TapBack())
                            },
                        tint = Color.White

                    )
                },
                actions = {
                    if(shelfDetailState.isRenameShelf)
                    {
                        if(!shelfDetailState.emptyStatus)
                        {
                            Text(
                                "Done",
                                color = TEXT_ON_PRIMARY,
                                fontSize = TEXT_REGULAR,
                                modifier = Modifier.padding(end = MARGIN_MEDIUM_2)
                                    .clickable{
                                        //  onTapDone()
                                        //    isEnabled = false
                                        onAction(ShelfDetailActions.TapDone())
                                    },
                            )
                        }

                    }else{
                        Icon(
                            painterResource(Res.drawable.ic_more),
                            contentDescription = null,
                            modifier = Modifier.size(35.dp)
                                .padding(end = MARGIN_MEDIUM)
                                .clickable{
                                  //  showEditShelfBottomSheet = true
                                    onAction(ShelfDetailActions.TapNewShelfEdited())
                                },
                            tint = Color.White

                        )
                    }


                }
            )
        }
    ) { innerPadding ->

      Column (modifier = Modifier.padding(innerPadding)
          .fillMaxSize().padding(top = MARGIN_MEDIUM_3)){

            if(shelfDetailState.isRenameShelf){

                ShelfEditTextSection(
                    value = shelfDetailState.shelfVO?.shelfName.toString(),
                    onValueChange = {  onAction(ShelfDetailActions.OnTextChanged(it)) },
                    hint = "Shelf name",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                )

            }
          else{
                Text(
                    shelfDetailState.shelfVO?.shelfName.toString(),
                    fontSize = TEXT_REGULAR_3X,
                    color = TEXT_ON_PRIMARY,
                    modifier = Modifier.padding(start = MARGIN_MEDIUM_3)
                )
          }
          val count = shelfDetailState.shelfVO?.booksList?.size ?: 0
          "$count Book${if (count < 1) "" else "s"}"


          Text(
              "$count",
              fontSize = TEXT_SMALL,
              color = TEXT_GRAY,
              modifier = Modifier.padding(start = MARGIN_MEDIUM_3)
          )
          Spacer(modifier = Modifier.height(MARGIN_MEDIUM_3))
          HorizontalDivider(
              modifier = Modifier.fillMaxWidth(),
              color = TEXT_GRAY
          )
          if (shelfDetailState.shelfVO != null &&
              !shelfDetailState.shelfVO.booksList.isNullOrEmpty()
          ) {
              Spacer(modifier = Modifier.height(MARGIN_MEDIUM_3))

              LazyRow(
                  modifier = Modifier.padding(horizontal = MARGIN_MEDIUM_3),
                  horizontalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2),
                  verticalAlignment = Alignment.CenterVertically
              ) {
                  items(3){index ->
                      when(index){
                          0 ->   FilterSection(shelfDetailState.selectedFilter,BookFilterChip.TITLE_AZ, onTapFilter = {
                              onAction(ShelfDetailActions.SelectFilter(BookFilterChip.TITLE_AZ))
                          })
                          1 ->   FilterSection(shelfDetailState.selectedFilter,BookFilterChip.GENRE, onTapFilter = {
                              onAction(ShelfDetailActions.SelectFilter(BookFilterChip.GENRE))
                          })
                          2 ->   FilterSection(shelfDetailState.selectedFilter,BookFilterChip.AUTHOR,  onTapFilter = {
                              onAction(ShelfDetailActions.SelectFilter(BookFilterChip.AUTHOR))
                          })
                      }

                  }

                  item {
                      // View mode dropdown
                      ViewModeDropDown(
                          selectedViewMode = shelfDetailState.selectedViewMode,
                          onViewModeChange = {
                              //  viewMode = it
                              onAction(ShelfDetailActions.SelectViewMode(it))
                          },
                          modifier = Modifier.height(33.dp),
                          textSize = TEXT_REGULAR,
                          verticalSpacing = MARGIN_SMALL
                      )
                  }

              }

              Spacer(modifier = Modifier.height(MARGIN_MEDIUM_3))

              // ---- Book list section (changes with viewMode) ----
              BookListSection(
                  books = shelfDetailState.shelfBookList,
                  viewMode =  shelfDetailState.selectedViewMode,
                  modifier = Modifier
                      .fillMaxSize()
                      .padding(horizontal = MARGIN_MEDIUM_2),

                  onTapLongPress = {
                      onAction(ShelfDetailActions.TapLongPress(it))
                  },
                  onTapItem = {}

              )
          }

      }


    }
}


//@Preview
//@Composable
//fun ShelfDetailScreenPreview() {
//    ShelfDetailScreen(onTapAddToShelves = {})
//}
