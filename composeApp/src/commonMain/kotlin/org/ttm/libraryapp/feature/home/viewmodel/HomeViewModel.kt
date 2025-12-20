package org.ttm.libraryapp.feature.home.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.ttm.libraryapp.feature.home.data.repository.HomeRepository
import org.ttm.libraryapp.feature.home.data.vos.BookVO
import org.ttm.libraryapp.feature.home.state.HomeState

class HomeViewModel(
    private val homeRepository : HomeRepository
): ViewModel() {

//    val homeRepository = HomeRepository

    private val _state = MutableStateFlow(HomeState())

  //  val homeState = _state.asStateFlow()
    val homeState = _state.onStart{
      getReadBooksFromDb()
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(100L),
        _state.value
    )

    init {
        getAllBookList()
        getReadBooksFromDb()
    }

    fun getAllBookList(){
        viewModelScope.launch {
            _state.update { it.copy(loading = true, errorDialogShowStatus = false, message = "") }

           homeRepository.getBookList(
               onSuccess = {bookListVOList, releasedDate ->
                   _state.update { it.copy(
                       bookListVO = bookListVOList,
                       loading = false,
                       message = "",
                       releasedDate = releasedDate
                   ) }

               },
               onFailure = { message, type ->
                  _state.update { it.copy(
                      loading = false,
                      message = message,
                      errorDialogShowStatus = true
                  ) }

               }
           )
        }
    }

    fun getReadBooksFromDb(){
        viewModelScope.launch {

            homeRepository.getReadBooksFromDb().collect { bookList ->
                _state.update { it.copy(
                    readBookList = bookList,
                    loading = false,
                    message = ""
                ) }
            }

        }
    }

     fun insertBook(bookVO: BookVO, categoryId: Int, categoryName: String, releasedDate: String){



         viewModelScope.launch {

            homeRepository.insertBook( bookVO.copy(
                categoryId = categoryId,
                categoryName = categoryName,
                releasedDate = releasedDate

            ))
         }

    }



}