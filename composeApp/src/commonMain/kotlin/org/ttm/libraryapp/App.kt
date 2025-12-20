package org.ttm.libraryapp

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import androidx.room.RoomDatabase
import kotlinx.serialization.Serializable
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import org.ttm.libraryapp.core.LibraryAppTypography
import org.ttm.libraryapp.core.persistence.AppDatabase
import org.ttm.libraryapp.core.persistence.AppDatabaseProvider
import org.ttm.libraryapp.feature.home.ui.ebooks.BookDetailRoute
import org.ttm.libraryapp.feature.home.ui.ebooks.CategoryDetailRoute
import org.ttm.libraryapp.feature.home.viewmodel.BookDetailViewModel
import org.ttm.libraryapp.feature.home.viewmodel.CategoryDetailViewModel
import org.ttm.libraryapp.feature.library.shelves.ui.AddToShelvesScreen
import org.ttm.libraryapp.feature.library.shelves.ui.create.CreateShelfRoute
import org.ttm.libraryapp.feature.library.shelves.ui.create.CreateShelfScreen
import org.ttm.libraryapp.feature.library.shelves.ui.detail.ShelfDetailScreen
import org.ttm.libraryapp.feature.library.shelves.viewmodel.CreateShelfViewModel
import org.ttm.libraryapp.feature.main.LibraryAppBottomNavScreen
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf
//App(databaseBuilder: RoomDatabase.Builder<AppDatabase>)
@Composable
@Preview
fun App() {

    val navController = rememberNavController()


    MaterialTheme (
        typography = LibraryAppTypography()
    ){


        NavHost(
            navController = navController,
            startDestination = NavRoutes.MainNav("Home")
        ){

            composable<NavRoutes.MainNav>{ backStackEntry ->
                val args = backStackEntry.toRoute<NavRoutes.MainNav>()
                var selectedNavItem by remember { mutableStateOf(args.selectedPage) }

                LibraryAppBottomNavScreen(
                    selectedNavItem = selectedNavItem,
                    onSelectedChange = { selectedItem ->
                        selectedNavItem = selectedItem
                    },
                    onTapCategory = {categoryName ->
                        navController.navigate(NavRoutes.CategoryDetail(categoryName))
                    },
                    onTapBookItem = {bookVO ->

                        navController.navigate(NavRoutes.BookDetail(
                            bookTitle = bookVO.title,
                            authorName = bookVO.author,
                            bookImage = bookVO.bookImage,
                            desc = bookVO.description
                        ))
                    },
                    onTapCreateNew = {
                        navController.navigate(NavRoutes.CreateShelf)
                    },
                    onTapAddToShelves = {
                        navController.navigate(NavRoutes.AddToShelves)
                    },
                    onTapDetail = {
                        navController.navigate(NavRoutes.ShelfDetail)
                    }
                )
            }

            composable<NavRoutes.CategoryDetail> { backStackEntry ->

                val args = backStackEntry.toRoute<NavRoutes.CategoryDetail>()

                val categoryDetailViewModel  = koinViewModel<CategoryDetailViewModel>(
                    parameters = {
                        parametersOf(args.categoryName)
                    }
                )

                CategoryDetailRoute(
                    categoryDetailViewModel = categoryDetailViewModel,
                    onTapAddToShelves = {
                        navController.navigate(NavRoutes.AddToShelves)
                    }
                )
            }

            composable<NavRoutes.BookDetail> { backStackEntry ->
                val args = backStackEntry.toRoute<NavRoutes.BookDetail>()

                val bookDetailViewModel  = koinViewModel<BookDetailViewModel>(
                    parameters = {
                        parametersOf(
                            args.bookTitle,
                            args.authorName,
                            args.bookImage,
                            args.desc
                        )
                    }
                )
                BookDetailRoute(
                    viewModel = bookDetailViewModel,
                    onTapBack = {
                        navController.navigateUp()
                    }
                )
            }

            composable<NavRoutes.CreateShelf> {

                val viewModel = koinViewModel<CreateShelfViewModel>()


                CreateShelfRoute(
//                    onTapAddToShelves = {
//                        navController.navigate(NavRoutes.AddToShelves)
//                    },
                    viewModel = viewModel,
                    onTapDone = {
                        navController.navigate( NavRoutes.MainNav("Library"))
                    },
                    onTapBack = {
                        navController.navigate(NavRoutes.MainNav("Library")) {
                            popUpTo(NavRoutes.MainNav::class) {
                                inclusive = true
                            }
                        }


                    }
                )
            }

            composable<NavRoutes.AddToShelves> {
                AddToShelvesScreen()
            }
            
            composable<NavRoutes.ShelfDetail> {
                ShelfDetailScreen(
                    onTapAddToShelves = {}
                )
            }


        }





    }
}


@Serializable
sealed class NavRoutes{

    @Serializable
    data class MainNav( val selectedPage: String)

    @Serializable
    data class CategoryDetail(val categoryName: String)

    @Serializable
    data class BookDetail(val bookTitle: String, val authorName: String,val bookImage: String,val desc: String)

    @Serializable
    object CreateShelf


    @Serializable
    object AddToShelves


    @Serializable
    object ShelfDetail
}