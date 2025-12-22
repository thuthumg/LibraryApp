package org.ttm.libraryapp.feature.library.mvi.ui.shelves.list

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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.SubcomposeAsyncImage
import libraryapp.composeapp.generated.resources.Res
import libraryapp.composeapp.generated.resources.ic_shelf
import org.jetbrains.compose.resources.painterResource
import org.ttm.libraryapp.common.ui.ShimmerBox
import org.ttm.libraryapp.core.MARGIN_MEDIUM
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.core.MARGIN_MEDIUM_3
import org.ttm.libraryapp.core.MARGIN_SMALL
import org.ttm.libraryapp.core.TEXT_GRAY
import org.ttm.libraryapp.core.TEXT_ON_PRIMARY
import org.ttm.libraryapp.core.TEXT_REGULAR
import org.ttm.libraryapp.core.TEXT_REGULAR_2X
import org.ttm.libraryapp.core.TEXT_SECONDARY
import org.ttm.libraryapp.feature.library.mvi.state.ShelvesState
import org.ttm.libraryapp.feature.library.mvi.viewmodel.ShelvesViewModel

@Composable
fun ShelvesRoute(shelvesViewModel: ShelvesViewModel,
                 onTapCreateNew: () -> Unit,
                 onTapDetail: (Int) -> Unit) {


    val shelvesState by shelvesViewModel.shelvesState.collectAsStateWithLifecycle()


    ShelvesScreen(
        shelvesState = shelvesState,
        onTapCreateNew = {
            onTapCreateNew()
        },
        onTapDetail = {
            onTapDetail(it)
        }
    )

}



@Composable
fun ShelvesScreen(
    shelvesState: ShelvesState,
    onTapCreateNew: () -> Unit,
    onTapDetail: (Int) -> Unit
) {

    Box(modifier = Modifier.fillMaxSize().padding(bottom = 85.dp)){

        if(shelvesState.shelves.isEmpty()){
            Column(
                modifier = Modifier.align(Alignment.Center),
                verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM)
            ) {
                Icon(
                    painterResource(Res.drawable.ic_shelf),
                    contentDescription = null,
                    tint = TEXT_GRAY,
                    modifier = Modifier.size(60.dp).align(Alignment.CenterHorizontally)
                )

                Text(
                    "No shelves",
                    fontSize = TEXT_REGULAR_2X,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    color = TEXT_GRAY,
                    modifier = Modifier.fillMaxWidth().align(Alignment.CenterHorizontally)

                )

                Text(
                    "Create shelves to match the way you think.",
                    fontSize = TEXT_REGULAR,
                    textAlign = TextAlign.Center,
                    color = TEXT_GRAY,
                    modifier = Modifier.fillMaxWidth().align(Alignment.CenterHorizontally)

                )
            }
        }else{
            LazyColumn(modifier = Modifier.fillMaxSize()) {

            itemsIndexed(shelvesState.shelves) { index, shelfItem ->

                Column(
                    modifier = Modifier.padding( vertical = MARGIN_MEDIUM_3
                    )
                ) {

                    Row(
                        modifier = Modifier.padding(horizontal = MARGIN_MEDIUM_3)
                            .height(55.dp)
                            .clickable{
                                onTapDetail(shelfItem.id)
                            },
                        horizontalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM),

                    ) {
                        // Image
//                        shelfItem.booksList?.let { books ->
//
//                            val maxVisible = 3
//                            val visibleBooks = books.take(maxVisible)
//
//                            Box(
//                                modifier = Modifier
//                                    .width(85.dp)
//                                    .fillMaxHeight()
//                            ) {
//                                if (visibleBooks.isEmpty()) {
//
//
//                                    Box(
//                                        modifier = Modifier
//                                            .matchParentSize()
//                                            .clip(
//                                                RoundedCornerShape(
//                                                    topStart = MARGIN_MEDIUM,
//                                                    topEnd = MARGIN_MEDIUM
//                                                )
//                                            )
//                                            .background(Color.Gray)
//                                    )
//
//                                } else {
//
//                                    visibleBooks.forEachIndexed { index, book ->
//
//                                        SubcomposeAsyncImage(
//                                            model = book.bookImage,
//                                            contentDescription = null,
//                                            modifier = Modifier
//                                                .matchParentSize()
//                                                .offset(x = (index * 10).dp) // horizontal stack
//                                                .zIndex(index.toFloat())
//                                                .clip(
//                                                    RoundedCornerShape(
//                                                        topStart = MARGIN_MEDIUM,
//                                                        topEnd = MARGIN_MEDIUM
//                                                    )
//                                                ),
//                                            contentScale = ContentScale.Crop,
//                                            loading = {
//                                                ShimmerBox(modifier = Modifier.fillMaxSize())
//                                            }
//                                        )
//                                    }
//                                }
//                            }
//                        }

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


                        Icon(
                            Icons.AutoMirrored.Default.KeyboardArrowRight,
                            contentDescription = null,
                            tint = TEXT_ON_PRIMARY,
                            modifier = Modifier.size(35.dp)
                        )

                    }
                    HorizontalDivider(
                        modifier = Modifier.padding( start = MARGIN_MEDIUM_3).fillMaxWidth(),
                        color = TEXT_SECONDARY
                    )
                }



            }

            }
        }






        Button(
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(39,74,157)
            ),
            onClick = { /* action */ },
            shape = RoundedCornerShape(MARGIN_MEDIUM_2),
            modifier = Modifier
                .padding(bottom = MARGIN_MEDIUM_3, end = MARGIN_MEDIUM_3)
                .height(50.dp)
                .align(Alignment.BottomEnd)


        ) {
            Row (

                horizontalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable{
                    onTapCreateNew()
                }

            ){
                Icon(
                    Icons.Outlined.Edit,
                    contentDescription = null,
                    tint = TEXT_ON_PRIMARY,
                    modifier = Modifier.size(15.dp)
                )
                Text("Create new",
                    fontSize = TEXT_REGULAR,

                )
            }

        }


    }


}

//@Preview
//@Composable
//fun ShelveScreenPreview(modifier: Modifier = Modifier) {
//    ShelvesScreen(
//        onTapCreateNew = {}
//    )
//}