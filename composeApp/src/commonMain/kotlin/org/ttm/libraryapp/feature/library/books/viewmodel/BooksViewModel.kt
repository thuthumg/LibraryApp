package org.ttm.libraryapp.feature.library.books.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.ttm.libraryapp.feature.library.books.data.BooksRepository
import org.ttm.libraryapp.feature.library.books.state.BooksState

class BooksViewModel(
    private  val booksRepository: BooksRepository
) : ViewModel() {



    private val _state = MutableStateFlow(BooksState())

    val booksState = _state.asStateFlow()

    init {
        getReadBooksSortedByTitleAsc(false)
    }


    fun getReadBooksSortedByTitleAsc(selectedFilterState: Boolean) {
        viewModelScope.launch {

            if(selectedFilterState){
                booksRepository.getAllBooksFromDb().collect { bookList ->
                    _state.update {
                        it.copy(
                            readBookList = bookList,
                            titleFilterState = !selectedFilterState
                        )
                    }
                }

            }else {

                booksRepository.getReadBooksSortedByTitleAsc().collect { bookList ->
                    _state.update {
                        it.copy(
                            readBookList = bookList,
                            titleFilterState = !selectedFilterState
                        )
                    }
                }

            }

        }
    }

    fun getReadBooksSortedByCategory(selectedFilterState: Boolean) {

        viewModelScope.launch {

            if(selectedFilterState){
                booksRepository.getReadBooksSortedByTitleAsc().collect { bookList ->
                    _state.update { it.copy(
                        readBookList = bookList,
                        titleFilterState = true,
                        genreFilterState = !selectedFilterState
                    ) }
                }

            }else {


                booksRepository.getReadBooksSortedByCategory().collect { bookList ->
                    _state.update {
                        it.copy(
                            readBookList = bookList,
                            genreFilterState = !selectedFilterState
                        )
                    }
                }
            }

        }
    }

    fun getReadBooksSortedByAuthor(selectedFilterState: Boolean) {
        viewModelScope.launch {

            if(selectedFilterState){
                booksRepository.getReadBooksSortedByTitleAsc().collect { bookList ->
                    _state.update { it.copy(
                        readBookList = bookList,
                        titleFilterState = true,
                        authorFilterState = !selectedFilterState
                    ) }
                }

            }else{
                booksRepository.getReadBooksSortedByAuthor().collect { bookList ->
                    _state.update { it.copy(
                        readBookList = bookList,
                        authorFilterState = !selectedFilterState
                    ) }
                }
            }




        }
    }



}