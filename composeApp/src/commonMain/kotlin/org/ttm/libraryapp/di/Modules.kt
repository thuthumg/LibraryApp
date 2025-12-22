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
import org.ttm.libraryapp.feature.home.mvi.viewmodel.BookDetailViewModel
import org.ttm.libraryapp.feature.home.mvi.viewmodel.CategoryDetailViewModel
import org.ttm.libraryapp.feature.home.mvi.viewmodel.HomeViewModel
import org.ttm.libraryapp.feature.home.network.api_service.HomeApiService
import org.ttm.libraryapp.feature.home.network.impls.HomeApiServiceImpl
import org.ttm.libraryapp.feature.library.data.repository.BooksRepository
import org.ttm.libraryapp.feature.library.data.repository.ShelvesRepository
import org.ttm.libraryapp.feature.library.mvi.viewmodel.AddToShelvesViewModel
import org.ttm.libraryapp.feature.library.mvi.viewmodel.BooksViewModel
import org.ttm.libraryapp.feature.library.mvi.viewmodel.CreateShelfViewModel
import org.ttm.libraryapp.feature.library.mvi.viewmodel.LibraryViewModel
import org.ttm.libraryapp.feature.library.mvi.viewmodel.ShelfDetailViewModel
import org.ttm.libraryapp.feature.library.mvi.viewmodel.ShelvesViewModel
import org.ttm.libraryapp.feature.main.mvi.viewmodel.MainViewModel
import org.ttm.libraryapp.feature.search.data.repository.SearchRepository
import org.ttm.libraryapp.feature.search.mvi.viewmodel.SearchViewModel
import org.ttm.libraryapp.feature.search.network.api_service.SearchApiService
import org.ttm.libraryapp.feature.search.network.impls.SearchApiServiceImpl

expect val platformModule: Module

val sharedModule: Module = module {

    //DB
    single<AppDatabase> {
        get<DatabaseFactory>()
            .create()
            .setDriver(BundledSQLiteDriver())
            .setQueryCoroutineContext(Dispatchers.IO)
            .build()
    }


    //API
    single<HomeApiService> {
        HomeApiServiceImpl()
    }

    single<SearchApiService> {
        SearchApiServiceImpl()
    }


    //Repository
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

    single<SearchRepository> {
        SearchRepository(
            searchApiService = get(),
            appDatabase = get()
        )
    }


    //ViewModel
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
    viewModelOf(::MainViewModel)
    viewModelOf(::LibraryViewModel)
    viewModelOf(::ShelvesViewModel)
    viewModel { params ->
        AddToShelvesViewModel(
            bookVOId = params.get(),
            booksRepository = get()
        )
    }

    viewModel { params ->
        ShelfDetailViewModel(
            shelfId = params.get(),
            shelvesRepository = get()
        )
    }

    viewModelOf(::SearchViewModel)

    //viewModelOf(::AddToShelvesViewModel)
}