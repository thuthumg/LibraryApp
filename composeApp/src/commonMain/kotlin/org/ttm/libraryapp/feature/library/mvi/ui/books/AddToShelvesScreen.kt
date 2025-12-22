package org.ttm.libraryapp.feature.library.mvi.ui.books

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.SubcomposeAsyncImage
import kotlinx.coroutines.flow.collectLatest
import org.ttm.libraryapp.common.ui.ShimmerBox
import org.ttm.libraryapp.core.MARGIN_MEDIUM
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.core.MARGIN_MEDIUM_3
import org.ttm.libraryapp.core.MARGIN_SMALL
import org.ttm.libraryapp.core.SURFACE_DARK
import org.ttm.libraryapp.core.TEXT_GRAY
import org.ttm.libraryapp.core.TEXT_ON_PRIMARY
import org.ttm.libraryapp.core.TEXT_REGULAR_3X
import org.ttm.libraryapp.core.TEXT_SECONDARY
import org.ttm.libraryapp.feature.library.mvi.actions.AddToShelvesActions
import org.ttm.libraryapp.feature.library.mvi.events.AddToShelvesEvents
import org.ttm.libraryapp.feature.library.mvi.state.AddToShelvesState
import org.ttm.libraryapp.feature.library.mvi.viewmodel.AddToShelvesViewModel


@Composable
fun AddToShelvesRoute(addToShelvesViewModel: AddToShelvesViewModel,
                      onNavigateToShelves: () -> Unit,
                      onNavigateToBooks: () -> Unit) {

    val stateAddToShelves by addToShelvesViewModel.addToShelvesState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit){
        addToShelvesViewModel.navigationSharedFlow.collectLatest { addToShelvesEvents ->
            when(addToShelvesEvents){
                is AddToShelvesEvents.NavigateToBooks -> {
                    onNavigateToBooks()
                }
                is AddToShelvesEvents.NavigateToShelves ->{
                    onNavigateToShelves()
                }
            }
        }
    }


    AddToShelvesScreen(
        addToShelvesState = stateAddToShelves,
        onAction = {
            addToShelvesViewModel.onAction(it)
        }
    )

}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddToShelvesScreen(
    addToShelvesState : AddToShelvesState,
   onAction: (AddToShelvesActions) -> Unit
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
                        "Add to shelves",
                        color = TEXT_ON_PRIMARY,
                        fontSize = TEXT_REGULAR_3X,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },

                actions = {
                    val hasSelectedShelf = addToShelvesState.shelves.any { it.isSelected }
                    if (hasSelectedShelf) {
                        Text(
                            "Done",
                            color = TEXT_ON_PRIMARY,
                            fontSize = TEXT_REGULAR_3X,
                            modifier = Modifier.padding(end = MARGIN_MEDIUM_2).clickable{

                                onAction(AddToShelvesActions.TapDone())
                            },
                        )
                    } else {
                        Icon(
                            Icons.Default.Close,
                            contentDescription = null,
                            modifier = Modifier.size(35.dp).padding(end = MARGIN_MEDIUM).clickable{

                                onAction(AddToShelvesActions.TapClose())
                            },
                            tint = Color.White

                        )

                    }


                }
            )
        }
    ) { innerPadding ->

        LazyColumn(modifier = Modifier.padding(innerPadding)) {

            //review list
            itemsIndexed(addToShelvesState.shelves) { index, shelfItem ->
                Column(
                    modifier = Modifier.padding( vertical = MARGIN_MEDIUM_3
                    )
                ) {

                    Row(
                        modifier = Modifier.padding(horizontal = MARGIN_MEDIUM_3)
                            .height(55.dp),
                        horizontalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM),

                        ) {

                        shelfItem.booksList?.let {

                            if(it.isEmpty()){
                                Box(
                                    modifier = Modifier.width(85.dp).fillMaxHeight().clip(
                                        RoundedCornerShape(
                                            topStart = MARGIN_MEDIUM,
                                            topEnd = MARGIN_MEDIUM,
                                            bottomStart = 0.dp,
                                            bottomEnd = 0.dp
                                        )
                                    ).background(color = Color.Gray),


                                    )
                            }else{
                                SubcomposeAsyncImage(
                                    model = it.firstOrNull()?.bookImage,
                                    contentDescription = null,
                                    modifier = Modifier
                                        .width(85.dp)
                                        .fillMaxHeight()
                                        .clip(
                                            RoundedCornerShape(
                                                topStart = MARGIN_MEDIUM,
                                                topEnd = MARGIN_MEDIUM,
                                                bottomStart = 0.dp,
                                                bottomEnd = 0.dp
                                            )
                                        ),
                                    contentScale = ContentScale.Crop,
                                    loading = {
                                        ShimmerBox(modifier = Modifier.fillMaxSize())
                                    }
                                )

                            }


                        }

                        Spacer(Modifier.width(12.dp))

                                                //shelves name
                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = shelfItem.shelfName.toString(),
                                color = TEXT_ON_PRIMARY,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(MARGIN_SMALL))

                            val count = shelfItem.booksList?.size ?: 0
                            "$count Book${if (count < 1) "" else "s"}"

                            Text(
                                text = "$count",
                                color = TEXT_GRAY,
                            )
                        }

                        //checkbox
                        Checkbox(
                            checked = shelfItem.isSelected,
                            onCheckedChange = {
                                onAction(AddToShelvesActions.TapShelfItemCheckbox(shelfItem)) },
                            colors = CheckboxDefaults.colors(
                                uncheckedColor = TEXT_ON_PRIMARY
                            )

                        )

                    }


                    HorizontalDivider(
                        modifier = Modifier.padding( start = MARGIN_MEDIUM_3).fillMaxWidth(),
                        color = TEXT_SECONDARY
                    )
                }
//                Column(
//                    modifier = Modifier.padding(
//                        vertical = MARGIN_MEDIUM_3
//                    )
//                ) {
//
//                    Row(
//                        modifier = Modifier.padding(horizontal = MARGIN_MEDIUM_3),
//                        horizontalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM)
//                    ) {
//                        // Image
//                        sfsdf
//                        Image(
//                            painterResource(Res.drawable.sample_book_3),
//                            contentDescription = null,
//                            modifier = Modifier.width(85.dp)
//                                .height(50.dp),
//                            contentScale = ContentScale.Crop
//                        )
//
//                        Spacer(Modifier.width(12.dp))
//
//                        //shelves name
//                        Column(
//                            modifier = Modifier.weight(1f)
//                        ) {
//                            Text(
//                                text = shelfItem.shelfName.toString(),
//                                color = TEXT_ON_PRIMARY,
//                                fontWeight = FontWeight.Bold
//                            )
//                            Spacer(Modifier.height(MARGIN_SMALL))
//
//                            val count = shelfItem.booksList?.size ?: 0
//                            "$count Book${if (count < 1) "" else "s"}"
//
//                            Text(
//                                text = "$count",
//                                color = TEXT_GRAY,
//                            )
//                        }
//
//                        //checkbox
//                        Checkbox(
//                            checked = shelfItem.isSelected,
//                            onCheckedChange = {
//                                onAction(AddToShelvesActions.TapShelfItemCheckbox(shelfItem)) },
//                            colors = CheckboxDefaults.colors(
//                                uncheckedColor = TEXT_ON_PRIMARY
//                            )
//
//                        )
//
//                    }
//                    HorizontalDivider(
//                        modifier = Modifier.fillMaxWidth(),
//                        color = TEXT_GRAY
//                    )
//                }


            }

        }


    }

}
//
//
//@Preview
//@Composable
//fun AddToShelvesScreenPreview() {
//    AddToShelvesScreen()
//}