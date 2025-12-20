package org.ttm.libraryapp.di

import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import org.ttm.libraryapp.core.persistence.AppDatabase
import org.ttm.libraryapp.core.persistence.DatabaseFactory
import org.ttm.libraryapp.feature.home.data.repository.HomeRepository
import org.ttm.libraryapp.feature.home.network.api_service.HomeApiService
import org.ttm.libraryapp.feature.home.network.impls.HomeApiServiceImpl
import org.ttm.libraryapp.feature.home.viewmodel.BookDetailViewModel
import org.ttm.libraryapp.feature.home.viewmodel.CategoryDetailViewModel
import org.ttm.libraryapp.feature.home.viewmodel.HomeViewModel
import org.ttm.libraryapp.feature.library.books.data.BooksRepository
import org.ttm.libraryapp.feature.library.books.viewmodel.BooksViewModel
import org.ttm.libraryapp.feature.library.shelves.data.repository.ShelvesRepository
import org.ttm.libraryapp.feature.library.shelves.viewmodel.CreateShelfViewModel
import org.ttm.libraryapp.feature.library.shelves.viewmodel.ShelvesViewModel

expect val platformModule: Module

val sharedModule: Module = module {
    single<AppDatabase> {
        get<DatabaseFactory>()
            .create()
            .setDriver(BundledSQLiteDriver())
            .setQueryCoroutineContext(Dispatchers.IO)
            .build()
    }

    single<HomeApiService> {
        HomeApiServiceImpl()
    }
    single<HomeRepository> {
        HomeRepository(
            homeApiService = get(),
            appDatabase = get()
        )
    }

    single<BooksRepository> {
        BooksRepository(
            appDatabase = get()
        )
    }

    single<ShelvesRepository> {
        ShelvesRepository(
            appDatabase = get()
        )
    }

    //viewModelOf(::HomeViewModel)
    viewModel {
        HomeViewModel(homeRepository = get())
    }

    viewModel { params ->
        BookDetailViewModel(
            bookTitle = params.get(),
            authorName = params.get(),
            bookImage = params.get(),
            desc = params.get()
        )
    }

    viewModel { params ->
        CategoryDetailViewModel(
            categoryName = params.get(),
            homeRepository = get()
        )
    }

    viewModelOf(::BooksViewModel)
    viewModelOf(::CreateShelfViewModel)
    viewModelOf(::ShelvesViewModel)
}