package org.ttm.libraryapp.feature.home.mvi.ui.ebooks

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import libraryapp.composeapp.generated.resources.Res
import libraryapp.composeapp.generated.resources.ic_bookmark
import libraryapp.composeapp.generated.resources.ic_more
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.ttm.libraryapp.core.MARGIN_MEDIUM
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.core.SURFACE_DARK
import org.ttm.libraryapp.core.TEXT_ON_PRIMARY
import org.ttm.libraryapp.core.TEXT_REGULAR_3X

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookDetailScreenAppbar(onTapBack: () -> Unit) {
    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = SURFACE_DARK
        ),
        title = {
            Text(
                "Home",
                color = TEXT_ON_PRIMARY,
                fontSize = TEXT_REGULAR_3X,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        },
        navigationIcon = {
            Icon(
                Icons.AutoMirrored.Default.KeyboardArrowLeft,
                contentDescription = "Back button",
                tint = Color.White,
                modifier = Modifier.size(35.dp).clickable{
                    onTapBack()
                }
            )
        },
        actions = {
            Icon(
                painterResource(Res.drawable.ic_bookmark),
                contentDescription = null,
                modifier = Modifier.size(35.dp),
                tint = Color.White

            )
            Spacer(modifier = Modifier.width(MARGIN_MEDIUM_2))
            Icon(
                painterResource(Res.drawable.ic_more),
                contentDescription = null,
                modifier = Modifier.size(35.dp).padding(end = MARGIN_MEDIUM),
                tint = Color.White

            )
        }
    )
}

@Preview
@Composable
fun BookDetailScreenAppbarPreview(modifier: Modifier = Modifier) {
    BookDetailScreenAppbar(
        onTapBack = {}
    )
}