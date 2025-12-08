package org.ttm.libraryapp.feature.main

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import libraryapp.composeapp.generated.resources.Res
import libraryapp.composeapp.generated.resources.ic_home
import libraryapp.composeapp.generated.resources.ic_library
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.ttm.libraryapp.core.BACKGROUND_DARK
import org.ttm.libraryapp.core.BOTTOM_NAVIGATION_ICON_SIZE
import org.ttm.libraryapp.core.OUTLINE_TXT_FIELD_TXT_COLOR
import org.ttm.libraryapp.core.PRIMARY
import org.ttm.libraryapp.core.SCREEN_BG_COLOR
import org.ttm.libraryapp.core.SURFACE_DARK
import org.ttm.libraryapp.core.TEXT_SMALL
import org.ttm.libraryapp.core.TEXT_TERTIARY
import org.ttm.libraryapp.core.TITLE_BLACK_COLOR
import org.ttm.libraryapp.feature.home.HomeScreen
import org.ttm.libraryapp.feature.library.LibraryScreen

@Composable
fun LibraryAppBottomNavScreen(onSelectedChange: (String) -> Unit) {

    var selectedNavItem by remember { mutableStateOf("Home") }

    val bottomNavigationItems = listOf(
        BottomNavigationItemData(name = "Home", icon = painterResource(Res.drawable.ic_home)),
        BottomNavigationItemData(name = "Library", icon = painterResource(Res.drawable.ic_library)),
     )




    Scaffold(containerColor = BACKGROUND_DARK,
        bottomBar = {
            NavigationBar(
                containerColor = SURFACE_DARK
            ) {
                bottomNavigationItems.forEach {
                    NavigationBarItem(
                        selected = selectedNavItem == it.name,
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = PRIMARY,
                            selectedTextColor = PRIMARY,
                            unselectedIconColor = TEXT_TERTIARY,
                            unselectedTextColor = TEXT_TERTIARY,
                            indicatorColor = Color.Transparent
                        ),
                        icon = {
                            Icon(
                                it.icon,
                                contentDescription = null,
                                modifier = Modifier.size(BOTTOM_NAVIGATION_ICON_SIZE)
                            )
                        },
                        label = {
                            Text(
                                text = it.name,
                                fontSize = TEXT_SMALL
                            )
                        },
                        onClick = {
                           // onSelectedChange(it.name)
                            selectedNavItem = it.name
                        }
                    )
                }
            }
        }) {
            when(selectedNavItem){
                "Home" -> {
                    HomeScreen()
                }
                "Library" -> {
                    LibraryScreen()
                }
            }

    }
}

data class BottomNavigationItemData(
    val name: String,
    val icon: Painter,
)


@Preview
@Composable
fun LibraryAppBottomNavScreenPreview(modifier: Modifier = Modifier) {
    LibraryAppBottomNavScreen(onSelectedChange = {})
}