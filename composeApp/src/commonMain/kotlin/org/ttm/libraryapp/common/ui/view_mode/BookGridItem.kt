package org.ttm.libraryapp.common.ui.view_mode

import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.SubcomposeAsyncImage
import org.ttm.libraryapp.common.ui.ShimmerBox
import org.ttm.libraryapp.core.TEXT_TERTIARY
import org.ttm.libraryapp.feature.home.data.vos.BookVO

@Composable
fun BookGridItem(
    large: Boolean,
    book: BookVO,
    modifier: Modifier = Modifier,
    onTapLongPress: () -> Unit,
    onTapItem: () -> Unit
) {
    val height = if (large) 300.dp else 200.dp

    Column(
        modifier = modifier
            .height(height)

    ) {
        // Placeholder for cover image
        SubcomposeAsyncImage(
            model = book.bookImage,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .clip(RoundedCornerShape(8.dp))
                .combinedClickable(
                    onClick = {
                        onTapItem()
                    },
                    onLongClick = {
                    onTapLongPress()

                    }
                ),
            loading = {
                ShimmerBox(modifier = Modifier.fillMaxSize())
            }
        )


        Spacer(Modifier.height(8.dp))

        Text(
            text = book.title ?: "",
            color = Color.White,
            fontSize = if (large) 14.sp else 12.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        Text(
            text = book.author ?: "",
            color = TEXT_TERTIARY,
            fontSize = 11.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}