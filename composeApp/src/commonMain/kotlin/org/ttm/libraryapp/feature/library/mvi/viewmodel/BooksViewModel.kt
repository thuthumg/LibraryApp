package org.ttm.libraryapp.feature.library.mvi.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.ttm.libraryapp.common.ui.BookFilterChip
import org.ttm.libraryapp.feature.library.data.repository.BooksRepository
import org.ttm.libraryapp.feature.library.mvi.actions.BooksActions
import org.ttm.libraryapp.feature.library.mvi.events.BooksEvents
import org.ttm.libraryapp.feature.library.mvi.events.BooksEvents.NavigateToAddToShelves
import org.ttm.libraryapp.feature.library.mvi.state.BooksState

class BooksViewModel(
    private  val booksRepository: BooksRepository
) : ViewModel() {

    private val _state = MutableStateFlow(BooksState())

    val booksState = _state.asStateFlow()


    private val _navigationSharedFlow = MutableSharedFlow<BooksEvents>()
    val navigationSharedFlow = _navigationSharedFlow.asSharedFlow()



    init {
        getReadBooks(BookFilterChip.TITLE_AZ)
    }

    fun getReadBooks(filter: BookFilterChip) {

        when(filter){
            BookFilterChip.TITLE_AZ -> {
                viewModelScope.launch {
                    booksRepository.getReadBooksSortedByTitleAsc().collect { bookList ->
                        _state.update {
                            it.copy(
                                readBookList = bookList,
                                // titleFilterState = !selectedFilterState
                            )
                        }
                    }
                }
            }
            BookFilterChip.GENRE -> {
                viewModelScope.launch {
                    booksRepository.getReadBooksSortedByCategory().collect { bookList ->
                        _state.update {
                            it.copy(
                                readBookList = bookList,
                                //genreFilterState = !selectedFilterState
                            )
                        }
                    }
                }
            }
            BookFilterChip.AUTHOR ->{
                viewModelScope.launch {
                    booksRepository.getReadBooksSortedByAuthor().collect { bookList ->
                        _state.update { it.copy(
                            readBookList = bookList,
                            // authorFilterState = !selectedFilterState
                        ) }
                    }
                }

            }
            BookFilterChip.DEFAULT -> {
                viewModelScope.launch {
                    booksRepository.getAllBooksFromDb().collect { bookList ->
                        _state.update {
                            it.copy(
                                readBookList = bookList,
                                //titleFilterState = !selectedFilterState
                            )
                        }
                    }
                }

            }
        }

    }

    fun onAction(booksActions: BooksActions){
        when(booksActions){
            is BooksActions.SelectViewMode -> {
                _state.update { it.copy(
                    selectedViewMode = booksActions.viewMode
                ) }
            }
            is BooksActions.SelectFilter -> {
                _state.update {
                    it.copy(
                        selectedFilter = booksActions.filter
                    )
                }
                getReadBooks(booksActions.filter)



            }
            is BooksActions.TapAddToShelves -> {
                _state.update {
                    it.copy(
                        showMoreBottomSheet = false
                    )
                }
                viewModelScope.launch {
                    _navigationSharedFlow.emit(NavigateToAddToShelves(booksActions.bookVO))
                }

            }

            is BooksActions.TapLongPress -> {
                _state.update {
                    it.copy(
                        showMoreBottomSheet = true,
                        selectedBookItem = booksActions.bookVO
                    )
                }

            }

            is BooksActions.OnDialogDismissed -> {
                _state.update {
                    it.copy(
                        showMoreBottomSheet = false
                    )
                }
            }

        }
    }

}