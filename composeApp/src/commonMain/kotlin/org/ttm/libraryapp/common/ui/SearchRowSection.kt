package org.ttm.libraryapp.common.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import libraryapp.composeapp.generated.resources.Res
import libraryapp.composeapp.generated.resources.profile_sample
import org.jetbrains.compose.resources.painterResource
import org.ttm.libraryapp.core.MARGIN_MEDIUM
import org.ttm.libraryapp.core.MARGIN_MEDIUM_2
import org.ttm.libraryapp.core.MARGIN_MEDIUM_3
import org.ttm.libraryapp.core.SURFACE_DARK
import org.ttm.libraryapp.core.TEXT_REGULAR_2X
import org.ttm.libraryapp.core.TEXT_TERTIARY


@Composable
fun SearchRowSection(
    onTapSearch: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth()
            .padding(MARGIN_MEDIUM_2)
            .clip(RoundedCornerShape(MARGIN_MEDIUM_3))
            .background(SURFACE_DARK)
            .padding(MARGIN_MEDIUM).clickable{
                onTapSearch()
            },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            Icons.Default.Search,
            contentDescription = "Search",
            tint = TEXT_TERTIARY,
            modifier = Modifier.padding(start = MARGIN_MEDIUM)
        )

        Text(
            text = "Search Play Books",
            color = TEXT_TERTIARY,
            fontSize = TEXT_REGULAR_2X,
            modifier = Modifier.weight(1f).padding(start = MARGIN_MEDIUM)
        )

        Image(
            painterResource(Res.drawable.profile_sample),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(35.dp)
                .padding(end = MARGIN_MEDIUM)
                .clip(CircleShape)
        )
    }
}