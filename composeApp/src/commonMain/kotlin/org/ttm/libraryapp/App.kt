package org.ttm.libraryapp

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.ttm.libraryapp.core.LibraryAppTypography
import org.ttm.libraryapp.feature.home.ebooks.BookDetailScreen
import org.ttm.libraryapp.feature.home.ebooks.CategoryDetailScreen
import org.ttm.libraryapp.feature.library.shelves.AddToShelvesScreen
import org.ttm.libraryapp.feature.library.shelves.create.CreateShelfScreen
import org.ttm.libraryapp.feature.main.LibraryAppBottomNavScreen

@Composable
@Preview
fun App() {


    val navController = rememberNavController()


    MaterialTheme (
        typography = LibraryAppTypography()
    ){


        NavHost(
            navController = navController,
            startDestination = NavRoutes.MainNav
        ){

            composable<NavRoutes.MainNav>{

                LibraryAppBottomNavScreen(
                    onTapCategory = {
                        navController.navigate(NavRoutes.CategoryDetail)
                    },
                    onTapBookItem = {
                        navController.navigate(NavRoutes.BookDetail)
                    },
                    onTapCreateNew = {
                        navController.navigate(NavRoutes.CreateShelf)
                    },
                    onTapAddToShelves = {
                        navController.navigate(NavRoutes.AddToShelves)
                    }
                )
            }

            composable<NavRoutes.CategoryDetail> {
                CategoryDetailScreen(
                    onTapAddToShelves = {
                        navController.navigate(NavRoutes.AddToShelves)
                    }
                )
            }

            composable<NavRoutes.BookDetail> {
                BookDetailScreen()
            }

            composable<NavRoutes.CreateShelf> {
                CreateShelfScreen(
                    onTapAddToShelves = {
                        navController.navigate(NavRoutes.AddToShelves)
                    }
                )
            }

            composable<NavRoutes.AddToShelves> {
                AddToShelvesScreen()
            }


        }





    }
}


@Serializable
sealed class NavRoutes{

    @Serializable
    object MainNav

    @Serializable
    object CategoryDetail

    @Serializable
    object BookDetail

    @Serializable
    object CreateShelf


    @Serializable
    object AddToShelves

}