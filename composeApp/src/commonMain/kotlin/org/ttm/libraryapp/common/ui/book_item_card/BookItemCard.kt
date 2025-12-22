package org.ttm.libraryapp.common.ui.book_item_card

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.compose.SubcomposeAsyncImage
import libraryapp.composeapp.generated.resources.Res
import libraryapp.composeapp.generated.resources.sample_book_3
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.ttm.libraryapp.common.ui.ShimmerBox
import org.ttm.libraryapp.core.MARGIN_MEDIUM
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.core.TEXT_ON_PRIMARY
import org.ttm.libraryapp.core.TEXT_REGULAR
import org.ttm.libraryapp.core.TEXT_SMALL
import org.ttm.libraryapp.core.TEXT_TERTIARY
import org.ttm.libraryapp.feature.home.data.vos.BookVO

@Composable
fun BookItemCard(
    modifier: Modifier,
    onTapBookItem: () -> Unit,
    bookVOItem: BookVO
) {
    Column(
        modifier = modifier,
    ) {
        //Book Image + More Icon
        Box(modifier = Modifier.fillMaxWidth()
            .height(250.dp)
            .clickable{
                onTapBookItem()
            }) {
            SubcomposeAsyncImage(
                model = bookVOItem.bookImage,// painterResource(Res.drawable.sample_book_3),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(MARGIN_MEDIUM)),
                loading = {
                    ShimmerBox(Modifier.fillMaxSize())
                },
            )
//            Icon(
//                painterResource(Res.drawable.ic_more),
//                contentDescription = null,
//                modifier = Modifier.size(35.dp).align(
//                    Alignment.TopEnd
//                ).padding(end = MARGIN_MEDIUM),
//                tint = Color.White
//
//            )
        }
        Spacer(modifier = Modifier.height(MARGIN_MEDIUM_2))

        //Book Title + Author
        Text(
            bookVOItem.title ?: "",
            color = TEXT_ON_PRIMARY,
            fontSize = TEXT_REGULAR,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            bookVOItem.author ?: "",
            color = TEXT_TERTIARY,
            fontSize = TEXT_SMALL,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

//@Preview
//@Composable
//fun BookItemCardPreview(modifier: Modifier = Modifier) {
//    BookItemCard(
//        modifier = Modifier, onTapBookItem = {},
//        bookVOItem = BookVO(),
//    )
//}