package org.ttm.libraryapp.common.ui.carousel_screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import libraryapp.composeapp.generated.resources.Res
import libraryapp.composeapp.generated.resources.ic_more
import libraryapp.composeapp.generated.resources.sample_book_1
import org.jetbrains.compose.resources.painterResource
import org.ttm.libraryapp.core.MARGIN_MEDIUM
import org.ttm.libraryapp.feature.home.data.vos.BookVO


@Composable
fun CarouselCard(vO: BookVO,
                 onTapCarouselItem:(BookVO) -> Unit) {

    Box(modifier = Modifier
        .width(170.dp)
        .height(250.dp)
        .shadow(12.dp, RoundedCornerShape(MARGIN_MEDIUM))
        .clip(RoundedCornerShape(MARGIN_MEDIUM))
        .clickable{
            onTapCarouselItem(vO)
        }) {
        AsyncImage(
            model = vO.bookImage,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(MARGIN_MEDIUM))
        )
        Icon(
            painterResource(Res.drawable.ic_more),
            contentDescription = null,
            modifier = Modifier.size(35.dp).align(
                Alignment.TopEnd
            ).padding(end = MARGIN_MEDIUM),
            tint = Color.White

        )
    }
}

