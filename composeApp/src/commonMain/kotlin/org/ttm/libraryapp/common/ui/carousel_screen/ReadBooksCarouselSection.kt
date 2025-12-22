package org.ttm.libraryapp.common.ui.carousel_screen

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import androidx.compose.ui.zIndex
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.feature.home.data.vos.BookVO
import kotlin.math.absoluteValue

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ReadBooksCarouselSection(readBookList: List<BookVO>,
                             onTapCarouselItem: (BookVO) -> Unit) {
    val pageCount = readBookList.size
    val pagerState = rememberPagerState(pageCount = { pageCount })
    val pageWidth = 200.dp

    BoxWithConstraints(
        modifier = Modifier.fillMaxWidth()
    ) {
        val screenWidth = maxWidth
        // side padding so first/last page are centered
        val sidePadding = ((screenWidth - pageWidth) / 2).coerceAtLeast(0.dp)

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp),

                pageSize = PageSize.Fixed(pageWidth),

                //first & last page are centered
                contentPadding = PaddingValues(horizontal = sidePadding),

                // small gap between items
                pageSpacing = 0.dp
            ) { page ->

                // --- scaling & z-index ---
                val rawOffset =
                    (page - pagerState.currentPage) + pagerState.currentPageOffsetFraction
                val pageOffset = rawOffset.absoluteValue

                val scale = lerp(
                    start = 0.8f,   // side items slightly smaller
                    stop = 1.0f,    // center item full size
                    fraction = 1f - pageOffset.coerceIn(0f, 1f)
                )

                val zIndexValue = 1f - pageOffset.coerceIn(0f, 1f)

                Box(
                    modifier = Modifier
                        .graphicsLayer {
                            scaleX = scale
                            scaleY = scale
                        }
                        .zIndex(zIndexValue)
                ) {
                    CarouselCard(readBookList[page],
                        onTapCarouselItem = {
                            onTapCarouselItem(it)
                        })
                }
            }

            Spacer(Modifier.height(MARGIN_MEDIUM_2))

            PagerIndicator(
                pageCount = pageCount,
                currentPage = pagerState.currentPage
            )
        }
    }
}

//@Preview
//@Composable
//fun ReadBooksCarouselScreenPreview() {
//    ReadBooksCarouselSection(state.readBookList)
//}