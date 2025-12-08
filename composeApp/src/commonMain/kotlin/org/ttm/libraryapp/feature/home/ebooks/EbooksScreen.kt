package org.ttm.libraryapp.feature.home.ebooks

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import libraryapp.composeapp.generated.resources.Res
import libraryapp.composeapp.generated.resources.book_sample
import libraryapp.composeapp.generated.resources.ic_more
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.ttm.libraryapp.core.BACKGROUND_DARK
import org.ttm.libraryapp.core.MARGIN_MEDIUM
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.core.MARGIN_MEDIUM_3
import org.ttm.libraryapp.core.TEXT_ON_PRIMARY
import org.ttm.libraryapp.core.TEXT_REGULAR
import org.ttm.libraryapp.core.TEXT_REGULAR_2X
import org.ttm.libraryapp.core.TEXT_REGULAR_3X
import org.ttm.libraryapp.core.TEXT_TERTIARY

@Composable
fun EbooksScreen(modifier: Modifier = Modifier) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = BACKGROUND_DARK
    ) {
        BookCategoryListSection()
    }
}

@Composable
private fun BookCategoryListSection() {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_3)
    ) {
        items(10) {
            BookCategorySection()

        }
    }
}

@Composable
fun BookCategorySection() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM)
    ) {

        //Category Title + More
        Row(
            modifier = Modifier.fillMaxWidth().padding(start = MARGIN_MEDIUM_2),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Young Adult Paperback",
                color = Color.White,
                modifier = Modifier.weight(1f),
                fontSize = TEXT_REGULAR_3X,
                fontWeight = FontWeight.Bold
            )
            Icon(
                Icons.AutoMirrored.Default.KeyboardArrowRight,
                contentDescription = null,
                modifier = Modifier.size(35.dp),
                tint = Color.White
            )

        }
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2),
            contentPadding = PaddingValues(horizontal = MARGIN_MEDIUM_2)

        ) {
            items(10) {
                BookItemCard()


            }
        }
    }
}

@Composable
private fun BookItemCard() {
    Column(
        modifier = Modifier.width(150.dp),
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

@Preview
@Composable
fun EbooksScreenPreview(modifier: Modifier = Modifier) {
    EbooksScreen()
}