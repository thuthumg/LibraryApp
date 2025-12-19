package org.ttm.libraryapp.feature.home.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import org.ttm.libraryapp.feature.home.state.BookDetailState

class BookDetailViewModel(
    val bookTitle: String,
    val authorName: String,
    val bookImage: String,
    val desc: String) : ViewModel() {

    private val _state = MutableStateFlow(BookDetailState())

    val bookDetailState = _state.asStateFlow()


    init {
        _state.update { it.copy(
            bookTitle = bookTitle,
            authorName = authorName,
            bookImage = bookImage,
            desc = desc
        ) }
    }



}