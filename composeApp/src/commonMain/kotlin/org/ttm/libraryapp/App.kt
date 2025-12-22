package org.ttm.libraryapp

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import org.ttm.libraryapp.core.LibraryAppTypography
import org.koin.core.parameter.parametersOf
import org.ttm.libraryapp.feature.home.mvi.ui.ebooks.BookDetailRoute
import org.ttm.libraryapp.feature.home.mvi.ui.ebooks.CategoryDetailRoute
import org.ttm.libraryapp.feature.home.mvi.viewmodel.BookDetailViewModel
import org.ttm.libraryapp.feature.home.mvi.viewmodel.CategoryDetailViewModel
import org.ttm.libraryapp.feature.library.mvi.ui.books.AddToShelvesRoute
import org.ttm.libraryapp.feature.library.mvi.ui.shelves.create.CreateShelfRoute
import org.ttm.libraryapp.feature.library.mvi.ui.shelves.detail.ShelfDetailRoute
import org.ttm.libraryapp.feature.library.mvi.viewmodel.AddToShelvesViewModel
import org.ttm.libraryapp.feature.library.mvi.viewmodel.CreateShelfViewModel
import org.ttm.libraryapp.feature.library.mvi.viewmodel.ShelfDetailViewModel
import org.ttm.libraryapp.feature.main.mvi.ui.MainRoute
import org.ttm.libraryapp.feature.main.mvi.viewmodel.MainViewModel
import org.ttm.libraryapp.feature.search.mvi.ui.SearchRoute
import org.ttm.libraryapp.feature.search.mvi.ui.SearchScreen
import org.ttm.libraryapp.feature.search.mvi.viewmodel.SearchViewModel

//App(databaseBuilder: RoomDatabase.Builder<AppDatabase>)
@OptIn(ExperimentalComposeUiApi::class)
@Composable
@Preview
fun App() {

    val navController = rememberNavController()


    MaterialTheme (
        typography = LibraryAppTypography()
    ){


        NavHost(
            navController = navController,
            startDestination = NavRoutes.MainNav()
        ){

            composable<NavRoutes.MainNav>{
                val mainViewModel = koinViewModel<MainViewModel>()


                MainRoute(
                    onTapCreateNew = {
                        navController.navigate(NavRoutes.CreateShelf())
                    },
                    onTapAddToShelves = {
                        navController.navigate(NavRoutes.AddToShelves(it.id))
                    },
                    onTapDetail = {
                        navController.navigate(NavRoutes.ShelfDetail(it))
                    },
                    onNavigateToCategoryDetail = { categoryName ->
                        navController.navigate(NavRoutes.CategoryDetail(categoryName))

                    },
                    onNavigateToBookDetail = { bookVO ->
                        navController.navigate(
                            NavRoutes.BookDetail(
                                bookTitle = bookVO.title ?: "",
                                authorName = bookVO.author ?: "",
                                bookImage = bookVO.bookImage ?: "",
                                desc = bookVO.description ?: ""
                            )
                        )
                    },
                    onNavigateToSearch = {
                        //need to setup search feature?????
                        navController.navigate(NavRoutes.Search())
                    },
                    mainViewModel = mainViewModel
                )
//                MainScreen(
//                    selectedNavItem = selectedNavItem,
//                    onSelectedChange = { selectedItem ->
//                        selectedNavItem = selectedItem
//                    },
//                    onTapCreateNew = {
//                        navController.navigate(NavRoutes.CreateShelf)
//                    },
//                    onTapAddToShelves = {
//                        navController.navigate(NavRoutes.AddToShelves)
//                    },
//                    onTapDetail = {
//                        navController.navigate(NavRoutes.ShelfDetail)
//                    },
//                    onNavigateToCategoryDetail = { categoryName ->
//                        navController.navigate(NavRoutes.CategoryDetail(categoryName))
//
//                    },
//                    onNavigateToBookDetail = {bookVO ->
//                        navController.navigate(
//                            NavRoutes.BookDetail(
//                                bookTitle = bookVO.title,
//                                authorName = bookVO.author,
//                                bookImage = bookVO.bookImage,
//                                desc = bookVO.description
//                            )
//                        )
//                    },
//                    onNavigateToSearch = {
//                        //need to setup search feature?????
//                    }
//                )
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
                    onNavigateToBookDetail = { bookVO ->
                        navController.navigate(
                            NavRoutes.BookDetail(
                                bookTitle = bookVO.title ?: "",
                                authorName = bookVO.author ?: "",
                                bookImage = bookVO.bookImage ?: "",
                                desc = bookVO.description ?: ""
                            )
                        )

                    },
                    onNavigateToSearch = {
                        navController.navigate(NavRoutes.Search())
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
                    bookDetailViewModel = bookDetailViewModel,
                    onNavigateToBack = {
                        navController.popBackStack()
                    }
                )
            }

            composable<NavRoutes.CreateShelf> {

                val viewModel = koinViewModel<CreateShelfViewModel>()


                CreateShelfRoute(
                    createShelfViewModel = viewModel,
                    onNavigateToShelves = { index ->

//                        navController.previousBackStackEntry
//                            ?.savedStateHandle
//                            ?.set("library_tab", 1) // 1 = Shelves tab

                        navController.popBackStack()
                    },
                )
            }

            composable<NavRoutes.AddToShelves> {backStackEntry ->
                val args = backStackEntry.toRoute<NavRoutes.AddToShelves>()
                val addToShelvesViewModel  = koinViewModel<AddToShelvesViewModel>(
                    parameters = {
                        parametersOf(
                            args.bookId
                        )
                    }
                )
                AddToShelvesRoute(
                    addToShelvesViewModel = addToShelvesViewModel,
                    onNavigateToShelves = {
                        navController.popBackStack()
                    },
                    onNavigateToBooks = {
                        navController.popBackStack()
//                        navController.navigate(NavRoutes.MainNav) {
//                            popUpTo(NavRoutes.AddToShelves::class) {
//                                inclusive = false
//                            }
//                        }
                    },
                )
            }
            
            composable<NavRoutes.ShelfDetail> { backStackEntry ->
                val args = backStackEntry.toRoute<NavRoutes.ShelfDetail>()
                val shelfDetailViewModel  = koinViewModel<ShelfDetailViewModel>(
                    parameters = {
                        parametersOf(
                            args.shelfId
                        )
                    }
                )


                ShelfDetailRoute(
                    shelfDetailViewModel = shelfDetailViewModel,
                    onNavigateToShelves = {
                        navController.popBackStack()
                    },
                    onNavigateToAddToShelves = {
                        navController.navigate(NavRoutes.AddToShelves(it.id))
                    }
                )

            }

            composable<NavRoutes.Search> {

                val searchViewModel = koinViewModel<SearchViewModel>()
                SearchRoute(
                    searchViewModel = searchViewModel,
                    onNavigateToBack = {
                        navController.popBackStack()
                    },
                    onNavigateToBookDetail = { bookVO ->
                        navController.navigate(
                            NavRoutes.BookDetail(
                                bookTitle = bookVO.title ?: "",
                                authorName = bookVO.author ?: "",
                                bookImage = bookVO.bookImage ?: "",
                                desc = bookVO.description ?: ""
                            )
                        )
                    }
                )
            }


        }





    }
}

@Serializable
sealed class NavRoutes{

    @Serializable
    class MainNav()
   // data class MainNav( val selectedPage: String)

    @Serializable
    data class CategoryDetail(val categoryName: String)

    @Serializable
    data class BookDetail(val bookTitle: String, val authorName: String,val bookImage: String,val desc: String)

    @Serializable
    class Search

    @Serializable
    class CreateShelf

    @Serializable
    data class AddToShelves(val bookId: Int)


    @Serializable
    data class ShelfDetail(val shelfId: Int)
}