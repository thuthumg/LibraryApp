package org.ttm.libraryapp.feature.home.mvi.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.ttm.libraryapp.feature.home.mvi.actions.BookDetailActions
import org.ttm.libraryapp.feature.home.mvi.events.BookDetailEvents
import org.ttm.libraryapp.feature.home.mvi.state.BookDetailState

class BookDetailViewModel(
    val bookTitle: String,
    val authorName: String,
    val bookImage: String,
    val desc: String) : ViewModel() {

    private val _state = MutableStateFlow(BookDetailState())

    val bookDetailState = _state.asStateFlow()

    private val _navigationSharedFlow: MutableSharedFlow<BookDetailEvents> = MutableSharedFlow()
    val navigationSharedFlow = _navigationSharedFlow.asSharedFlow()



    init {
        _state.update { it.copy(
            bookTitle = bookTitle,
            authorName = authorName,
            bookImage = bookImage,
            desc = desc
        ) }
    }

    fun onAction(bookDetailActions: BookDetailActions){
        when(bookDetailActions){
            is BookDetailActions.TapBack -> {
                viewModelScope.launch {
                    _navigationSharedFlow.emit(BookDetailEvents.NavigateToBack())
                }

            }
        }
    }

}