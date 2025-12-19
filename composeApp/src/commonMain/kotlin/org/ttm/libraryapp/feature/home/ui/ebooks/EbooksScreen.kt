package org.ttm.libraryapp.feature.home.ui.ebooks

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.ttm.libraryapp.common.ui.book_item_card.BookItemCard
import org.ttm.libraryapp.core.MARGIN_MEDIUM
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.core.TEXT_REGULAR_2X
import org.ttm.libraryapp.feature.home.data.vos.BookListVO
import org.ttm.libraryapp.feature.home.data.vos.BookVO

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
    onTapCategory: (String) -> Unit,
    onTapBookItem: (BookVO) -> Unit,
    modifier: Modifier,
    bookListVOItem: BookListVO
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
                text = bookListVOItem.listName,
                color = Color.White,
                modifier = Modifier.weight(1f),
                fontSize = TEXT_REGULAR_2X,
                fontWeight = FontWeight.Bold
            )
            Icon(
                Icons.AutoMirrored.Default.KeyboardArrowRight,
                contentDescription = null,
                modifier = Modifier.size(35.dp).clickable{
                    onTapCategory(bookListVOItem.listNameEncoded)
                },
                tint = Color.White
            )

        }
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2),
            contentPadding = PaddingValues(horizontal = MARGIN_MEDIUM_2)

        ) {
            itemsIndexed(bookListVOItem.books) { index , bookVOItem ->
                BookItemCard(
                    bookVOItem = bookVOItem,
                  modifier  = Modifier.width(170.dp),
                    onTapBookItem = {
                        onTapBookItem(bookVOItem)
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