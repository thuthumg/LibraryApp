package org.ttm.libraryapp.feature.library.shelves.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import libraryapp.composeapp.generated.resources.Res
import libraryapp.composeapp.generated.resources.sample_book_3
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.ttm.libraryapp.core.MARGIN_MEDIUM
import org.ttm.libraryapp.core.MARGIN_MEDIUM_3
import org.ttm.libraryapp.core.MARGIN_SMALL
import org.ttm.libraryapp.core.SURFACE_DARK
import org.ttm.libraryapp.core.TEXT_GRAY
import org.ttm.libraryapp.core.TEXT_ON_PRIMARY
import org.ttm.libraryapp.core.TEXT_REGULAR_3X

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddToShelvesScreen() {
    Scaffold(
        containerColor = SURFACE_DARK,
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SURFACE_DARK
                ),
                title = {
                    Text(
                        "Add to shelves",
                        color = TEXT_ON_PRIMARY,
                        fontSize = TEXT_REGULAR_3X,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },

                actions = {
                   Icon(
                        Icons.Default.Close,
                        contentDescription = null,
                        modifier = Modifier.size(35.dp).padding(end = MARGIN_MEDIUM),
                        tint = Color.White

                    )

//                    Text(
//                        "Done",
//                        color = TEXT_ON_PRIMARY,
//                        fontSize = TEXT_REGULAR_3X,
//                        modifier = Modifier.padding(end = MARGIN_MEDIUM_2),
//                    )

                }
            )
        }
    ) { innerPadding ->

        LazyColumn(modifier = Modifier.padding(innerPadding)) {

            //review list
            items(10) {

                Column(
                    modifier = Modifier.padding( vertical = MARGIN_MEDIUM_3
                    )
                ) {

                    Row(
                        modifier = Modifier.padding(horizontal = MARGIN_MEDIUM_3),
                        horizontalArrangement = Arrangement.spacedBy(MARGIN_MEDIUM)
                    ) {
                        // Image
                        Image(
                            painterResource(Res.drawable.sample_book_3),
                            contentDescription = null,
                            modifier = Modifier.width(85.dp)
                                .height(50.dp),
                            contentScale = ContentScale.Crop
                        )

                        Spacer(Modifier.width(12.dp))

                        //shelves name
                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = "New Shelf Edited ",
                                color = TEXT_ON_PRIMARY,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(MARGIN_SMALL))

                            Text(
                                text = "1 Book",
                                color = TEXT_GRAY,
                            )
                        }

                        //checkbox
                        Checkbox(
                            checked = false,
                            onCheckedChange = { isChecked ->
                                              },
                            colors = CheckboxDefaults.colors(
                                uncheckedColor = TEXT_ON_PRIMARY
                            )

                            )

                        }
                    HorizontalDivider(
                        modifier = Modifier.fillMaxWidth(),
                        color = TEXT_GRAY
                    )
                    }



                }

        }


    }

}


@Preview
@Composable
fun AddToShelvesScreenPreview() {
    AddToShelvesScreen()
}