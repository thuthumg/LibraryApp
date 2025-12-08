package org.ttm.libraryapp.common.ui.carousel_screen

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.dp
import org.ttm.libraryapp.common.ui.book_item_card.BookItemCard
import org.ttm.libraryapp.core.MARGIN_MEDIUM


@Composable
fun CarouselCard(page: Int) {
//    Box(
//        modifier = Modifier
//            .width(160.dp)
//            .height(230.dp)
//            .shadow(12.dp, RoundedCornerShape(MARGIN_MEDIUM))
//            .clip(RoundedCornerShape(MARGIN_MEDIUM))
//            .background(Color.White)
//            .padding(MARGIN_MEDIUM_2)
//    ) {
//        Text(
//            "Card $page",
//            fontSize = 22.sp,
//            color = Color.DarkGray,
//            modifier = Modifier.align(Alignment.Center)
//        )
//
//    }

    BookItemCard( modifier = Modifier
        .width(160.dp)
        .height(230.dp)
        .shadow(12.dp, RoundedCornerShape(MARGIN_MEDIUM))
        .clip(RoundedCornerShape(MARGIN_MEDIUM)))
}

