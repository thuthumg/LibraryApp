package org.ttm.libraryapp.feature.library.mvi.ui.shelves.dialog_alert_bottom_sheet

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil3.compose.SubcomposeAsyncImage
import libraryapp.composeapp.generated.resources.Res
import libraryapp.composeapp.generated.resources.ic_about_this_book
import libraryapp.composeapp.generated.resources.ic_add_to_shelves
import libraryapp.composeapp.generated.resources.ic_add_to_wishlist
import libraryapp.composeapp.generated.resources.ic_hide_book
import libraryapp.composeapp.generated.resources.ic_remove_download
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.ttm.libraryapp.common.ui.ShimmerBox
import org.ttm.libraryapp.core.BOTTOM_SHEET_DIALOG_BG
import org.ttm.libraryapp.core.MARGIN_LARGE
import org.ttm.libraryapp.core.MARGIN_MEDIUM
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.core.TEXT_GRAY
import org.ttm.libraryapp.core.TEXT_ON_PRIMARY
import org.ttm.libraryapp.core.TEXT_REGULAR
import org.ttm.libraryapp.core.TEXT_REGULAR_2X
import org.ttm.libraryapp.core.TEXT_REGULAR_3X
import org.ttm.libraryapp.feature.home.data.vos.BookVO

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookActionsBottomSheet(
    onDismiss: () -> Unit,
    onTapAddToShelves: (BookVO) -> Unit,
    book: BookVO
) {

  //  if (!show) return

    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = false
    )


    ModalBottomSheet(
        containerColor = BOTTOM_SHEET_DIALOG_BG,
        sheetState = sheetState,
        onDismissRequest = {
             onDismiss()
        },
        sheetGesturesEnabled = false,
        dragHandle = null,
        shape = RoundedCornerShape(
            topStart = MARGIN_MEDIUM,
            topEnd = MARGIN_MEDIUM
        ),
    )

    {
        Column(modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()) {

            Row(
                modifier = Modifier.fillMaxWidth().padding(MARGIN_MEDIUM),
                horizontalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2),
                verticalAlignment = Alignment.Top
            ) {
                Box(
                    modifier = Modifier.padding(top = MARGIN_MEDIUM, start = MARGIN_MEDIUM)
                        .width(60.dp)
                        .height(100.dp)
                ) {
                    SubcomposeAsyncImage(
                        model = book.bookImage,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(RoundedCornerShape(MARGIN_MEDIUM)),
                        loading = {
                            ShimmerBox(modifier = Modifier.fillMaxSize())
                        }
                    )
                }

                Column(
                    modifier = Modifier.padding(top = MARGIN_MEDIUM, start = MARGIN_MEDIUM),
                    verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM)
                ) {
                    Text(
                        book.title ?: "",
                        fontSize = TEXT_REGULAR_3X,
                        fontWeight = FontWeight.Bold,
                        color = TEXT_ON_PRIMARY
                    )
                    Text(
                        book.author ?: "",
                        fontSize = TEXT_REGULAR,
                        color = TEXT_GRAY
                    )
                }

            }

            Spacer(modifier = Modifier.padding(top = MARGIN_MEDIUM))

            HorizontalDivider(
                modifier = Modifier.fillMaxWidth().height(1.dp),
                color = TEXT_GRAY
            )
            Spacer(modifier = Modifier.padding(top = MARGIN_MEDIUM_2))

            ActionMenuSection(
                onTapAddToShelves = {
                    onTapAddToShelves(book)
                }
            )

        }
    }
}


data class MenuItem(
    val menuName: String,
    val menuIcon: DrawableResource,
)

@Composable
fun ActionMenuSection(
    onTapAddToShelves: () -> Unit
) {


    val menuItemList = listOf(
        MenuItem(
            menuName = "Remove Download",
            menuIcon = Res.drawable.ic_remove_download
        ),

        MenuItem(
            menuName = "Hide book",
            menuIcon = Res.drawable.ic_hide_book
        ),
        MenuItem(
            menuName = "Add to wishlist",
            menuIcon = Res.drawable.ic_add_to_wishlist
        ),
        MenuItem(
            menuName = "Add to shelves...",
            menuIcon = Res.drawable.ic_add_to_shelves
        ),
        MenuItem(
            menuName = "About this book",
            menuIcon = Res.drawable.ic_about_this_book
        )

    )

    LazyColumn {

        items(menuItemList.size) { index ->
            Row(
                modifier = Modifier.padding(start = MARGIN_MEDIUM_2,
                    bottom = MARGIN_LARGE)
                    .fillMaxWidth()
                    .clickable{
                        if(menuItemList[index].menuName == "Add to shelves..."){
                            onTapAddToShelves()
                        }
                    },
                horizontalArrangement = Arrangement.spacedBy(MARGIN_LARGE),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painterResource(menuItemList[index].menuIcon),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                    tint = TEXT_ON_PRIMARY
                )
                Text(
                    menuItemList[index].menuName,
                    fontSize = TEXT_REGULAR_2X,
                    color = TEXT_ON_PRIMARY
                )
            }
        }
    }
}
//
//@Preview()
//@Composable
//fun BookActionsBottomSheetPreview() {
//
//    BookActionsBottomSheet(
//        onDismiss = {},
//        onTapAddToShelves = {},
//    )
//
//}