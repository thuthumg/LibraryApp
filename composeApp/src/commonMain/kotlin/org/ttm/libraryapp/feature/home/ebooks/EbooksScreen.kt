package org.ttm.libraryapp.feature.home.ebooks

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.ttm.libraryapp.common.ui.book_item_card.BookItemCard
import org.ttm.libraryapp.core.BACKGROUND_DARK
import org.ttm.libraryapp.core.MARGIN_LARGE
import org.ttm.libraryapp.core.MARGIN_MEDIUM
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.core.MARGIN_MEDIUM_3
import org.ttm.libraryapp.core.MARGIN_XLARGE
import org.ttm.libraryapp.core.MARGIN_XXLARGE
import org.ttm.libraryapp.core.TEXT_REGULAR_2X
import org.ttm.libraryapp.core.TEXT_REGULAR_3X
//
//@Composable
//fun EbooksScreen( onTapCategory :() -> Unit,
//                  onTapBookItem :() -> Unit) {
//    Surface(
//        modifier = Modifier.fillMaxSize(),
//        color = BACKGROUND_DARK
//    ) {
//        BookCategoryListSection(
//            onTapCategory = {onTapCategory()},
//            onTapBookItem = {
//                onTapBookItem()
//            }
//        )
//    }
//}
//
//@Composable
//private fun BookCategoryListSection(
//    onTapCategory :() -> Unit,
//    onTapBookItem :() -> Unit
//) {
//    LazyColumn {
//        items(10) {
//            BookCategorySection(
//                onTapCategory = {onTapCategory()},
//                onTapBookItem = {onTapBookItem()},
//                modifier = Modifier
//            )
//
//        }
//    }
//}

@Composable
fun BookCategorySection(
    onTapCategory :() -> Unit,
    onTapBookItem :() -> Unit,
    modifier: Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM)
    ) {

        //Category Title + More
        Row(
            modifier = Modifier.fillMaxWidth().padding(start = MARGIN_MEDIUM_2),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Computers / Programming / Web Development",
                color = Color.White,
                modifier = Modifier.weight(1f),
                fontSize = TEXT_REGULAR_2X,
                fontWeight = FontWeight.Bold
            )
            Icon(
                Icons.AutoMirrored.Default.KeyboardArrowRight,
                contentDescription = null,
                modifier = Modifier.size(35.dp).clickable{
                    onTapCategory()
                },
                tint = Color.White
            )

        }
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2),
            contentPadding = PaddingValues(horizontal = MARGIN_MEDIUM_2)

        ) {
            items(10) {
                BookItemCard(
                  modifier  = Modifier.width(170.dp),
                    onTapBookItem = {
                        onTapBookItem()
                    }
                )
            }
        }
    }
}
//
//
//
//@Preview
//@Composable
//fun EbooksScreenPreview() {
//    EbooksScreen(onTapCategory = {}, onTapBookItem = {})
//}