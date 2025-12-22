package org.ttm.libraryapp.feature.home.mvi.ui.ebooks

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.SubcomposeAsyncImage
import kotlinx.coroutines.flow.collectLatest
import libraryapp.composeapp.generated.resources.Res
import libraryapp.composeapp.generated.resources.ic_ebook
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.ttm.libraryapp.common.ui.ShimmerBox
import org.ttm.libraryapp.core.MARGIN_MEDIUM
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.core.MARGIN_MEDIUM_3
import org.ttm.libraryapp.core.MARGIN_SMALL
import org.ttm.libraryapp.core.MARGIN_XLARGE
import org.ttm.libraryapp.core.PRIMARY
import org.ttm.libraryapp.core.SURFACE_DARK
import org.ttm.libraryapp.core.TEXT_GRAY
import org.ttm.libraryapp.core.TEXT_LARGE
import org.ttm.libraryapp.core.TEXT_ON_PRIMARY
import org.ttm.libraryapp.core.TEXT_REGULAR
import org.ttm.libraryapp.core.TEXT_REGULAR_2X
import org.ttm.libraryapp.core.TEXT_REGULAR_3X
import org.ttm.libraryapp.feature.home.mvi.actions.BookDetailActions
import org.ttm.libraryapp.feature.home.mvi.events.BookDetailEvents
import org.ttm.libraryapp.feature.home.mvi.state.BookDetailState
import org.ttm.libraryapp.feature.home.mvi.viewmodel.BookDetailViewModel

@Composable
fun BookDetailRoute(bookDetailViewModel: BookDetailViewModel,
                    onNavigateToBack: () -> Unit) {
    val bookDetailState by bookDetailViewModel.bookDetailState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit){
        bookDetailViewModel.navigationSharedFlow.collectLatest { events ->
            when(events){
                is BookDetailEvents.NavigateToBack -> {
                    onNavigateToBack()
                }
            }

        }
    }

    BookDetailScreen(
        bookDetailState = bookDetailState,
        onAction = {
            bookDetailViewModel.onAction(it)
        }
    )

}


@Composable
fun BookDetailScreen(
    bookDetailState: BookDetailState,
    onAction: (BookDetailActions) -> Unit) {

    val annotatedText = buildAnnotatedString {
        withStyle(
            SpanStyle(
                color = PRIMARY,
                fontWeight = FontWeight.Bold,
                textDecoration = TextDecoration.Underline
            )
        ) {
            append(bookDetailState.authorName)
        }
    }

    Scaffold(
        containerColor = SURFACE_DARK,
        topBar = {
            BookDetailScreenAppbar(
                onTapBack = {
                   onAction(BookDetailActions.TapBack())
                })
        }
    ) { innerPadding ->

        LazyColumn(modifier = Modifier.padding(innerPadding)) {
            item {
                Column(
                    modifier = Modifier.fillMaxSize().padding(MARGIN_MEDIUM_2)
                ) {


                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)
                    ) {
                        //Book Image
                        //painterResource(Res.drawable.sample_book_3),
                        SubcomposeAsyncImage(
                            model = bookDetailState.bookImage,
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .width(120.dp)
                                .height(180.dp)
                                .clip(RoundedCornerShape(MARGIN_MEDIUM)),
                            loading = {
                                ShimmerBox(modifier = Modifier.fillMaxSize())
                            }
                        )

                        //Book Info
                        Column(
                            verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM)
                        ) {
                            //Book Title + Author
                            Text(
                                bookDetailState.bookTitle,
                                color = TEXT_ON_PRIMARY,
                                fontSize = TEXT_LARGE,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                annotatedText,
                                fontSize = TEXT_REGULAR_2X
                            )
                            Text(
                                "Released 4 Nov 2024",
                                color = TEXT_ON_PRIMARY,
                                fontSize = TEXT_REGULAR_2X,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }

                    }
                    Spacer(modifier = Modifier.height(MARGIN_MEDIUM_2))

                    //BookOverviewRow
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)

                    ) {
                        Column {
                            BookOverviewRow()
                        }
                    }
                    Spacer(modifier = Modifier.height(MARGIN_MEDIUM_2))

                    //Description
                    BookDescriptionSection(
                        bookDetailState.desc
                    )

                    Spacer(modifier = Modifier.height(MARGIN_MEDIUM_2))

                    //Ratings
                    RatingSection()


                }
            }

            item {
                Spacer(Modifier.height(MARGIN_XLARGE))

            }
            item {

                //  "About ratings and reviews" row
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding( horizontal = MARGIN_MEDIUM_3)
                ) {
                    Text(
                        text = "About ratings and reviews",
                        color = TEXT_GRAY,
                        fontWeight = FontWeight.Bold,
                        fontSize = TEXT_REGULAR_2X
                    )
                    Spacer(Modifier.width(MARGIN_SMALL))
                    Icon(
                        imageVector = Icons.Outlined.Info,
                        contentDescription = null,
                        tint = TEXT_ON_PRIMARY,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            item {
                Spacer(Modifier.height(MARGIN_XLARGE))

            }
            //review list
            items(10) {
                ReviewItem(
                    name = "Johanna Holman",
                    rating = 2,
                    date = "24/03/2025",
                    reviewText = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Ut eget urna tellus. Quisque in arcu mauris. Aliquam sollicitudin dui velit, id posuere ligula sollicitudin tincidunt. Phasellus fermentum erat ac accumsan laoreet. Quisque efficitur lacus sed condimentum placerat. Aenean rutrum nibh feugiat metus mollis vulputate. "
                )
            }
        }


    }
}

@Composable
fun RatingSection(
    averageRating: Double = 4.6,
    totalRatings: Int = 2491,
    ratingCounts: List<Int> = listOf(1800, 400, 150, 80, 61), // 5→1 stars
) {

    val barBg = Color(0xFF1E2740)
    val barFg = Color(0xFF3E6BFF)

    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Ratings and reviews",
            fontSize = TEXT_REGULAR_3X,
            color = TEXT_ON_PRIMARY,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.weight(1f)
        )
        Icon(
            Icons.AutoMirrored.Default.KeyboardArrowRight,
            contentDescription = null,
            tint = TEXT_ON_PRIMARY,
            modifier = Modifier.size(35.dp)
        )

    }

    Spacer(Modifier.height(16.dp))

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Left: big rating
        Column(
            modifier = Modifier.weight(0.5f),
            horizontalAlignment = Alignment.Start
        ) {

            Text(
                text = "4.6",
                color = TEXT_GRAY,
                fontSize = 55.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(4.dp))


            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                val rating: Double = averageRating.coerceIn(0.0, 5.0)

                repeat(5) { index ->
                    val starValue = index + 1

                    when {
                        rating >= starValue -> {
                            Icon(
                                Icons.Filled.Star,
                                contentDescription = null,
                                tint = PRIMARY,
                                modifier = Modifier.size(17.dp)
                            )
                        }

                        else -> {
                            Icon(
                                Icons.Outlined.Star,
                                contentDescription = null,
                                tint = PRIMARY,
                                modifier = Modifier.size(17.dp)
                            )
                        }
                    }


                }
            }


            Spacer(Modifier.height(4.dp))

            Text(
                text = "$totalRatings ratings",
                fontSize = TEXT_REGULAR_2X,
                color = TEXT_GRAY
            )
        }

        // Right: distribution bars
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            val maxCount = ratingCounts.maxOrNull()?.coerceAtLeast(1) ?: 1
            (5 downTo 1).forEachIndexed { index, stars ->
                val count = ratingCounts[index]
                val ratio = count.toFloat() / maxCount.toFloat()

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = stars.toString(),
                        fontSize = TEXT_REGULAR,
                        modifier = Modifier.width(MARGIN_MEDIUM_2),
                        color = TEXT_ON_PRIMARY
                    )
                    Spacer(Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(MARGIN_MEDIUM))
                            .background(barBg)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .fillMaxWidth(ratio)
                                .background(barFg)
                        )
                    }
                }
            }
        }
    }

}



@Composable
fun ReviewItem(
    name: String,
    rating: Int,
    date: String,
    reviewText: String,
) {
    Column(modifier = Modifier.padding(start = MARGIN_MEDIUM_2, end = MARGIN_MEDIUM_2).fillMaxWidth()) {
        Row {
            // Avatar placeholder (replace with image loader if you want)
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF424242)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = name.firstOrNull()?.toString() ?: "",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.width(12.dp))

            Column {
                Text(
                    text = name,
                    color = TEXT_ON_PRIMARY,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(MARGIN_SMALL))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    repeat(5) { index ->
                        Icon(
                            imageVector = if (index < rating) Icons.Filled.Star else Icons.Outlined.Star,
                            contentDescription = null,
                            tint = PRIMARY,
                            modifier = Modifier.size(16.dp)
                        )
                    }

                    Spacer(Modifier.width(MARGIN_MEDIUM))

                    Text(
                        text = date,
                        color = TEXT_GRAY
                    )
                }
                Spacer(modifier = Modifier.height(MARGIN_MEDIUM))
                Text(
                    text = reviewText,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                    color = TEXT_GRAY
                )
            }
        }



    }
}

@Composable
fun BookDescriptionSection(description: String) {

    var toggleExpand by remember { mutableStateOf(false) }

    Column(
        verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM_2)
    ){
        Row(
            verticalAlignment = Alignment.CenterVertically
        )
        {

            Text(
                text = "About this eBook",
                fontSize = TEXT_REGULAR_3X,
                color = TEXT_ON_PRIMARY,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.weight(1f)
            )
            Icon(
                if (toggleExpand) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                contentDescription = null,
                modifier = Modifier.size(35.dp).padding(end = MARGIN_MEDIUM)
                    .clickable {
                        toggleExpand = !toggleExpand
                    },
                tint = Color.White

            )
        }

        Text(description,

            color = TEXT_GRAY,
            fontSize = TEXT_REGULAR,
            maxLines = if (toggleExpand) Int.MAX_VALUE else 3,
            overflow = TextOverflow.Ellipsis
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM),
            modifier = Modifier.clickable {
                toggleExpand = !toggleExpand
            }
        )
        {

            Icon(
                if (toggleExpand) Icons.Default.KeyboardArrowUp
                else Icons.Default.KeyboardArrowDown,
                contentDescription = null,
                modifier = Modifier.size(25.dp),
                tint = PRIMARY

            )
            Text(
                if (toggleExpand) "Read less" else "Read More",
                color = PRIMARY,
                fontSize = TEXT_REGULAR,
                fontWeight = FontWeight.Bold
            )

        }
    }
}


@Composable
fun BookOverviewRow(
    rating: Double = 4.6,
    reviewsText: String = "2K reviews",
    pages: Int = 432,
    modifier: Modifier = Modifier,
) {

    val dividerColor = Color(0x33FFFFFF)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Rating
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = rating.toString(),
                    fontSize = TEXT_REGULAR_3X,
                    color = TEXT_GRAY,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.width(MARGIN_MEDIUM))
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Rating",
                    tint = TEXT_GRAY,
                    modifier = Modifier.size(MARGIN_MEDIUM_2)
                )
            }
            Text(
                text = reviewsText,
                fontSize = TEXT_REGULAR,
                color = TEXT_GRAY
            )
        }

        VerticalDivider(
            color = dividerColor
        )

        // Ebook
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM)
        ) {
            Icon(
                painterResource(Res.drawable.ic_ebook), // or Icons.Outlined.BookmarkBorder
                contentDescription = "Ebook",
                tint = TEXT_GRAY,
                modifier = Modifier.size(25.dp)
            )
            Text(
                text = "Ebook",
                fontSize = TEXT_REGULAR,
                color = TEXT_GRAY
            )
        }

        VerticalDivider(
            color = dividerColor
        )

        // Pages
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM)
        ) {
            Text(
                text = pages.toString(),
                fontSize = TEXT_REGULAR_3X,
                color = TEXT_GRAY,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Pages",
                fontSize = TEXT_REGULAR,
                color = TEXT_GRAY
            )
        }
    }
}

@Composable
fun VerticalDivider(color: Color) {
    Box(
        modifier = Modifier
            .width(1.dp)
            .height(32.dp)
            .background(color)
    )
}

//
//@Preview
//@Composable
//fun BookDetailScreenPreview() {
//    BookDetailScreen(
//        bookDetailState = BookDetailState(),
//        onTapBack = {}
//    )
//}