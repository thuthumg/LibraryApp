package org.ttm.libraryapp.common.ui.view_mode

import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.SubcomposeAsyncImage
import org.ttm.libraryapp.common.ui.ShimmerBox
import org.ttm.libraryapp.core.TEXT_TERTIARY
import org.ttm.libraryapp.feature.home.data.vos.BookVO

@Composable
fun BookListItem(
    book: BookVO,
    modifier: Modifier = Modifier,
    onTapLongPress: () -> Unit,
    onTapItem: () -> Unit,
    bookImageWidth: Dp = 90.dp,
    bookImageHeight: Dp = 130.dp
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(12.dp).combinedClickable(
                onClick = {
                    onTapItem()
                },
                onLongClick = {
                    // showSheet = true
                    onTapLongPress()
                }
            ),
        verticalAlignment = Alignment.Top
    ) {

        SubcomposeAsyncImage(
            model = book.bookImage,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .width(bookImageWidth)
                .height(bookImageHeight)
                .clip(RoundedCornerShape(8.dp))
                .background(Color.DarkGray)
              ,
            loading = {
                ShimmerBox(Modifier.fillMaxSize())
            }
        )



        Spacer(Modifier.width(12.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = book.title ?: "",
                color = Color.White,
                fontSize = 14.sp,
                maxLines = 2
            )
            Text(
                text = book.author ?: "",
                color = TEXT_TERTIARY,
                fontSize = 12.sp,
                maxLines = 1
            )

            Text(
                text = "Ebook",
                color = TEXT_TERTIARY,
                fontSize = 12.sp,
                maxLines = 1
            )
        }
    }
}