package org.ttm.libraryapp.feature.main.mvi.ui

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.backhandler.BackHandler
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.currentBackStackEntryAsState
import kotlinx.coroutines.flow.collectLatest
import libraryapp.composeapp.generated.resources.Res
import libraryapp.composeapp.generated.resources.ic_home
import libraryapp.composeapp.generated.resources.ic_library
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel
import org.ttm.libraryapp.common.ui.CommonAlertDialog
import org.ttm.libraryapp.core.BACKGROUND_DARK
import org.ttm.libraryapp.core.BOTTOM_NAVIGATION_ICON_SIZE
import org.ttm.libraryapp.core.PRIMARY
import org.ttm.libraryapp.core.SURFACE_DARK
import org.ttm.libraryapp.core.TEXT_SMALL
import org.ttm.libraryapp.core.TEXT_TERTIARY
import org.ttm.libraryapp.feature.home.data.vos.BookVO
import org.ttm.libraryapp.feature.home.mvi.actions.HomeActions
import org.ttm.libraryapp.feature.home.mvi.ui.HomeRoute
import org.ttm.libraryapp.feature.home.mvi.viewmodel.HomeViewModel
import org.ttm.libraryapp.feature.library.mvi.ui.LibraryRoute
import org.ttm.libraryapp.feature.library.mvi.viewmodel.LibraryViewModel
import org.ttm.libraryapp.feature.main.mvi.actions.MainActions
import org.ttm.libraryapp.feature.main.mvi.events.MainEvents
import org.ttm.libraryapp.feature.main.mvi.state.BottomNavTab
import org.ttm.libraryapp.feature.main.mvi.state.MainState
import org.ttm.libraryapp.feature.main.mvi.viewmodel.MainViewModel
import kotlin.time.Clock


@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun MainRoute(mainViewModel: MainViewModel,
              onNavigateToCategoryDetail: (String) -> Unit,
              onNavigateToBookDetail: (BookVO) -> Unit,
              onNavigateToSearch: () -> Unit,
              onTapCreateNew: ()-> Unit,
              onTapAddToShelves: (BookVO) -> Unit,
              onTapDetail: (Int) -> Unit) {

    val mainState by mainViewModel.mainState.collectAsStateWithLifecycle()
    var shouldExit by remember { mutableStateOf(false) }

    BackHandler(enabled = mainState.currentBottomNavTab != BottomNavTab.HOME) {
        mainViewModel.selectTab(BottomNavTab.HOME)
    }
//
//    BackHandler {
//        if (mainState.currentBottomNavTab != BottomNavTab.HOME) {
//            mainViewModel.selectTab(BottomNavTab.HOME)
//        }else{
//            if(!shouldExit){
//                shouldExit = true
//                mainViewModel.showExitAppDialog()
//            }else{
//
//            }
//        }
//
//
//    }



    LaunchedEffect(Unit){
        mainViewModel.navigationSharedFlow.collectLatest { mainEvents ->
            when(mainEvents){
                is MainEvents.NavigateToBookDetail -> {
                    onNavigateToBookDetail(mainEvents.bookVO)
                }
                is MainEvents.NavigateToCategoryDetail -> {
                    onNavigateToCategoryDetail(mainEvents.categoryName)
                }
                is MainEvents.NavigateToSearch -> {
                    onNavigateToSearch()
                }
                is MainEvents.NavigateToAddToShelves -> {
                    onTapAddToShelves(mainEvents.bookVO)
                }

                is MainEvents.NavigateToShelfCreate -> {
                    onTapCreateNew()
                }
                is MainEvents.NavigateToShelfDetail -> {
                    onTapDetail(mainEvents.detailId)
                }
            }
        }
    }


    MainScreen(
        mainState = mainState,
        onActions = {
            mainViewModel.onAction(it)
        },
    )

}


@Composable
fun MainScreen(
   // selectedNavItem: String,
   // onSelectedChange: (String) -> Unit,
    mainState: MainState,
    onActions:(MainActions) -> Unit
    ) {

    val bottomNavigationItems = listOf(
        BottomNavigationItemData(name = BottomNavTab.HOME, icon = painterResource(Res.drawable.ic_home)),
        BottomNavigationItemData(name = BottomNavTab.LIBRARY, icon = painterResource(Res.drawable.ic_library)),
     )

    if(mainState.showAppExitDialog){

        CommonAlertDialog(
            title = "",
            message ="Press back again to exit",
            onConfirm = {
                onActions(MainActions.OnExitAppDialogDismissed())
            }
        )
    }

    Scaffold(containerColor = BACKGROUND_DARK,
        bottomBar = {
            NavigationBar(
                containerColor = SURFACE_DARK
            ) {
                bottomNavigationItems.forEach {
                    NavigationBarItem(
                        selected = mainState.currentBottomNavTab == it.name,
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
                                text = it.name.name,
                                fontSize = TEXT_SMALL,
                                fontWeight = FontWeight.Bold
                            )
                        },
                        onClick = {
                            onActions(MainActions.TapBottomNavTab(it.name))
                        }
                    )
                }
            }
        }) {
            when(mainState.currentBottomNavTab){
                BottomNavTab.HOME -> {
                    val homeViewModel = koinViewModel<HomeViewModel>()
                   HomeRoute(
                        homeViewModel = homeViewModel,
                        onNavigateToCategoryDetail = { categoryName ->
                            onActions(MainActions.TapMore(categoryName))
                        },
                        onNavigateToBookDetail = {bookVO ->
                            onActions(MainActions.TapBookItem(bookVO))
                        },
                       onNavigateToSearch = {
                           onActions(MainActions.TapSearch())
                       }
                    )
                }
                BottomNavTab.LIBRARY -> {
                    val libraryViewModel = koinViewModel<LibraryViewModel>()


                    LibraryRoute(
                        libraryViewModel = libraryViewModel,
                        onNavigateToShelfCreate = {
                            onActions(MainActions.TapCreateNew())
                        },
                        onNavigateToAddToShelves = {
                            onActions(MainActions.TapAddToShelves(it))
                        },
                        onNavigateToShelfDetail = {
                            onActions(MainActions.TapShelfItem(it))
                        },
                        onNavigateToSearch = {
                            onActions(MainActions.TapSearch())
                        },

//                        onTapCreateNew = {
//                            onActions(MainActions.TapCreateNew())
//                        },
//                        onTapAddToShelves = {
//                            onActions(MainActions.TapAddToShelves())
//                        },
//                        onTapDetail = {
//                            onActions(MainActions.TapDetail(it))
//                        },
                    )
                }
            }

    }
}

//
//@Preview
//@Composable
//fun LibraryAppBottomNavScreenPreview() {
//    LibraryAppBottomNavScreen(onTapCategory = {}, onTapBookItem = {}, onTapCreateNew = {}, onTapAddToShelves = {})
//}