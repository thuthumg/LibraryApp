package org.ttm.libraryapp.common.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.painterResource
import org.ttm.libraryapp.core.TEXT_TERTIARY
import org.ttm.libraryapp.feature.home.ebooks.Book
import org.ttm.libraryapp.feature.library.shelves.BookActionsBottomSheet

@Composable
fun BookGridItem(
    book: Book,
    large: Boolean,
    modifier: Modifier = Modifier,
    showCheckMarkIcon: Boolean,
    onTapAddToShelves: () -> Unit
) {
    val height = if (large) 300.dp else 200.dp
    var showSheet by rememberSaveable { mutableStateOf(false) }

    if(showSheet){
        BookActionsBottomSheet(
            onDismiss = {
                showSheet = false
            },
            onTapAddToShelves = {
                onTapAddToShelves()
            }
        )
    }


    Column(
        modifier = modifier
            .height(height)
        //.clip(RoundedCornerShape(12.dp))
        // .background(CARD_BACKGROUND_DARK)
        // .padding(12.dp)
    ) {
        // Placeholder for cover image
        Image(
            painterResource(book.image),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .clip(RoundedCornerShape(8.dp))
                .combinedClickable(
                    onClick = {},
                    onLongClick = {
                       // println("onLongClick")
                        //show popup
                        showSheet = true


                    }
                )
            // .background(Color.DarkGray),
        )


        Spacer(Modifier.height(8.dp))

        Text(
            text = book.title,
            color = Color.White,
            fontSize = if (large) 14.sp else 12.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        Text(
            text = book.author,
            color = TEXT_TERTIARY,
            fontSize = 11.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}