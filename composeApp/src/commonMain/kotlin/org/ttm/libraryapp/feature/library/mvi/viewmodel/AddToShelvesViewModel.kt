package org.ttm.libraryapp.feature.library.mvi.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.ttm.libraryapp.feature.library.data.repository.BooksRepository
import org.ttm.libraryapp.feature.library.mvi.actions.AddToShelvesActions
import org.ttm.libraryapp.feature.library.mvi.events.AddToShelvesEvents
import org.ttm.libraryapp.feature.library.mvi.events.AddToShelvesEvents.NavigateToBooks
import org.ttm.libraryapp.feature.library.mvi.events.AddToShelvesEvents.NavigateToShelves
import org.ttm.libraryapp.feature.library.mvi.state.AddToShelvesState

class AddToShelvesViewModel(
    val bookVOId: Int,
    private val booksRepository: BooksRepository
): ViewModel() {



    private val _state = MutableStateFlow(AddToShelvesState())

    val addToShelvesState = _state.asStateFlow()


    private val _navigationSharedFlow = MutableSharedFlow<AddToShelvesEvents>()
    val navigationSharedFlow = _navigationSharedFlow.asSharedFlow()


    init {
        getAllShelves()
    }

    fun getAllShelves(){
        viewModelScope.launch {
           booksRepository.getAllShelvesFromDb().collect { shelvesList ->
               _state.update { it.copy(
                   shelves = shelvesList.map { shelfVO ->
                       shelfVO.copy(
                           isSelected = false
                       )
                   }
               ) }
           }
        }
    }

    fun onAction(addToShelvesActions: AddToShelvesActions){
        when(addToShelvesActions){
            is AddToShelvesActions.TapClose -> {
                viewModelScope.launch {
                    _navigationSharedFlow.emit(NavigateToBooks())
                }

            }
            is AddToShelvesActions.TapShelfItemCheckbox -> {

                viewModelScope.launch {
                    val book = booksRepository.getBookById(bookVOId)
                        .first()
                        .firstOrNull()

                    if (book == null) return@launch

                    _state.update { current ->
                        current.copy(
                            shelves = current.shelves.map { shelf ->
                                if (shelf.id != addToShelvesActions.shelfVO.id) return@map shelf

                                // If you want toggle behavior:
                                val willSelect = !shelf.isSelected

                                val updatedBooks = if (willSelect) {
                                    // add book (avoid duplicates)
                                    shelf.booksList?.let { booksList ->
                                        if (booksList.any { it.id == book.id }) shelf.booksList
                                        else booksList + book
                                    }
                                } else {
                                    // remove book if unselected
                                    shelf.booksList?.filterNot { it.id == book.id }
                                }

                                shelf.copy(
                                    isSelected = willSelect,
                                    booksList = updatedBooks
                                )
                            }
                        )
                    }
                }
            }

            is AddToShelvesActions.TapDone -> {

                viewModelScope.launch {
                   booksRepository.insertAllShelves(
                        _state.value.shelves
                    )
                }

                viewModelScope.launch {
                    _navigationSharedFlow.emit(NavigateToShelves())
                }
            }
        }
    }

}