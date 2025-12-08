package org.ttm.libraryapp.common.ui.book_item_card

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import libraryapp.composeapp.generated.resources.Res
import libraryapp.composeapp.generated.resources.book_sample
import libraryapp.composeapp.generated.resources.ic_more
import org.jetbrains.compose.resources.painterResource
import org.ttm.libraryapp.core.MARGIN_MEDIUM
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.core.TEXT_ON_PRIMARY
import org.ttm.libraryapp.core.TEXT_REGULAR
import org.ttm.libraryapp.core.TEXT_REGULAR_2X
import org.ttm.libraryapp.core.TEXT_TERTIARY

@Composable
fun BookItemCard(
    modifier: Modifier
) {
    Column(
        modifier = modifier,
        // verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM)
    ) {
        //Book Image + More Icon
        Box(modifier = Modifier.fillMaxWidth()) {
            Image(
                painterResource(Res.drawable.book_sample),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .height(300.dp)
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
        Spacer(modifier = Modifier.height(MARGIN_MEDIUM_2))

        //Book Title + Author
        Text(
            "THEY BOTH DIE AT THE END",
            color = TEXT_ON_PRIMARY,
            fontSize = TEXT_REGULAR_2X,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        //Spacer(modifier = Modifier.height(MARGIN_SMALL))
        Text(
            "Adam Silvera",
            color = TEXT_TERTIARY,
            fontSize = TEXT_REGULAR,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}