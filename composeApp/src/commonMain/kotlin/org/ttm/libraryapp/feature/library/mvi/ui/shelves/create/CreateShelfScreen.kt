package org.ttm.libraryapp.feature.library.mvi.ui.shelves.create

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.collectLatest
import org.ttm.libraryapp.common.ui.ShelfEditTextSection
import org.ttm.libraryapp.core.MARGIN_MEDIUM
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.core.MARGIN_MEDIUM_3
import org.ttm.libraryapp.core.SURFACE_DARK
import org.ttm.libraryapp.core.TEXT_ON_PRIMARY
import org.ttm.libraryapp.core.TEXT_REGULAR
import org.ttm.libraryapp.core.TEXT_REGULAR_3X
import org.ttm.libraryapp.feature.library.mvi.actions.CreateShelfActions
import org.ttm.libraryapp.feature.library.mvi.events.CreateShelfEvents
import org.ttm.libraryapp.feature.library.mvi.state.CreateShelfState
import org.ttm.libraryapp.feature.library.mvi.viewmodel.CreateShelfViewModel


@Composable
fun CreateShelfRoute(createShelfViewModel: CreateShelfViewModel,
                     onNavigateToShelves: (Int) -> Unit) {


    val createShelfState by createShelfViewModel.createShelfState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit){
        createShelfViewModel.navigationSharedFlow.collectLatest {events ->
            when(events){
                is CreateShelfEvents.NavigateToShelves ->{
                    onNavigateToShelves(1)
                }
            }
        }
    }


    CreateShelfScreen(
        createShelfState = createShelfState,
        onAction = {
            createShelfViewModel.onAction(it)
        }

    )

}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateShelfScreen(
    createShelfState: CreateShelfState,
    onAction: (CreateShelfActions) -> Unit
) {

    Scaffold(
        containerColor = SURFACE_DARK,
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SURFACE_DARK
                ),
                title = {
                    Text(
                        "Create shelf",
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
                        modifier = Modifier.size(35.dp).padding(end = MARGIN_MEDIUM).clickable{

                            onAction(CreateShelfActions.TapBack())
                        },
                        tint = Color.White

                    )
                },
                actions = {
                        if(createShelfState.shelfName.isNotEmpty()){
                            Text(
                                "Done",
                                color = TEXT_ON_PRIMARY,
                                fontSize = TEXT_REGULAR,
                                modifier = Modifier.padding(end = MARGIN_MEDIUM_2)
                                    .clickable{
                                    onAction(CreateShelfActions.TapDone())
                                    },
                            )
                        }




                }
            )
        }
    ) { innerPadding ->

      Column (modifier = Modifier.padding(innerPadding)
          .fillMaxSize().padding(top = MARGIN_MEDIUM_3)){

          ShelfEditTextSection(
              value = createShelfState.shelfName,
              onValueChange = {
                  onAction(CreateShelfActions.OnShelfNameChanged(it)) },
              hint = "Shelf name",
              modifier = Modifier
                  .fillMaxWidth()
                  .padding(16.dp)
          )


      }


    }
}


//
//@Preview
//@Composable
//fun CreateShelfScreenPreview() {
//    CreateShelfScreen(onTapAddToShelves = {})
//}
