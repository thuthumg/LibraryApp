package org.ttm.libraryapp.feature.main

import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.viewmodel.compose.viewModel
import libraryapp.composeapp.generated.resources.Res
import libraryapp.composeapp.generated.resources.ic_home
import libraryapp.composeapp.generated.resources.ic_library
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import org.ttm.libraryapp.core.BACKGROUND_DARK
import org.ttm.libraryapp.core.BOTTOM_NAVIGATION_ICON_SIZE
import org.ttm.libraryapp.core.PRIMARY
import org.ttm.libraryapp.core.SURFACE_DARK
import org.ttm.libraryapp.core.TEXT_SMALL
import org.ttm.libraryapp.core.TEXT_TERTIARY
import org.ttm.libraryapp.feature.home.data.vos.BookVO
import org.ttm.libraryapp.feature.home.ui.HomeRoute
import org.ttm.libraryapp.feature.home.ui.HomeScreen
import org.ttm.libraryapp.feature.home.viewmodel.HomeViewModel
import org.ttm.libraryapp.feature.library.LibraryScreen

@Composable
fun LibraryAppBottomNavScreen(
    selectedNavItem: String,
    onSelectedChange: (String) -> Unit,
    onTapCategory: (String) -> Unit,
    onTapBookItem: (BookVO) -> Unit,
    onTapCreateNew: ()-> Unit,
    onTapAddToShelves: () -> Unit,
    onTapDetail: (Int) -> Unit) {

   // var selectedNavItem by remember { mutableStateOf("Home") }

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
                                fontSize = TEXT_SMALL,
                                fontWeight = FontWeight.Bold
                            )
                        },
                        onClick = {
                            onSelectedChange(it.name)
                        }
                    )
                }
            }
        }) {
            when(selectedNavItem){
                "Home" -> {

                    val homeViewModel = koinViewModel<HomeViewModel>()
                    HomeRoute(
                        homeViewModel = homeViewModel,
                        onTapCategory = {
                            onTapCategory(it)
                        },
                        onTapBookItem = {
                            onTapBookItem(it)
                        }
                    )
                }
                "Library" -> {
                    LibraryScreen(
                        onTapCreateNew = {
                            onTapCreateNew()
                        },
                        onTapAddToShelves = {
                            onTapAddToShelves()
                        },
                        onTapDetail = {
                            onTapDetail(it)
                        }
                    )
                }
            }

    }
}

data class BottomNavigationItemData(
    val name: String,
    val icon: Painter,
)

//
//@Preview
//@Composable
//fun LibraryAppBottomNavScreenPreview() {
//    LibraryAppBottomNavScreen(onTapCategory = {}, onTapBookItem = {}, onTapCreateNew = {}, onTapAddToShelves = {})
//}