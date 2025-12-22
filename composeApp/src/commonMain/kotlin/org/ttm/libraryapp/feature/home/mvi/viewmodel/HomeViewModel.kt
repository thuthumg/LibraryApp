package org.ttm.libraryapp.feature.home.mvi.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.ttm.libraryapp.feature.home.data.repository.HomeRepository
import org.ttm.libraryapp.feature.home.data.vos.BookVO
import org.ttm.libraryapp.feature.home.mvi.actions.HomeActions
import org.ttm.libraryapp.feature.home.mvi.events.HomeEvents
import org.ttm.libraryapp.feature.home.mvi.events.HomeEvents.*
import org.ttm.libraryapp.feature.home.mvi.state.HomeState

class HomeViewModel(
    private val homeRepository : HomeRepository
): ViewModel() {

    private val _state = MutableStateFlow(HomeState())
    val homeState = _state.asStateFlow()

    private val _navigationSharedFlow: MutableSharedFlow<HomeEvents> = MutableSharedFlow()
    val navigationSharedFlow = _navigationSharedFlow.asSharedFlow()

    init {
        getAllBookList()
        getReadBooksFromDb()
    }

    fun getAllBookList(){
        viewModelScope.launch {
            _state.update { it.copy(loading = true, message = "") }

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

    fun onAction(action: HomeActions){
        when(action){
            is HomeActions.TapBookItem -> {
                viewModelScope.launch {
                    insertBook(action.bookVO,
                        action.categoryId,
                        action.categoryName,
                        action.releasedDate)
                    _navigationSharedFlow.emit(NavigateToBookDetail(action.bookVO))
                }
            }
            is HomeActions.TapCarouselItem -> {
                viewModelScope.launch {
                    _navigationSharedFlow.emit(NavigateToBookDetail(action.bookVO))
                }
            }
            is HomeActions.TapMore -> {
                viewModelScope.launch {
                    _navigationSharedFlow.emit(NavigateToCategoryDetail(action.categoryName))
                }
            }
            is HomeActions.TapSearch -> {
                viewModelScope.launch {
                    _navigationSharedFlow.emit(NavigateToSearch())
                }
            }

            is HomeActions.OnErrorDialogDismissed -> {
                _state.update { it.copy(
                    loading = false,
                    message = ""
                ) }
            }

            is HomeActions.TapTitleTab -> {
                viewModelScope.launch {
                    _state.update {
                        it.copy(
                            selectedTab = action.selectedTab
                        )
                    }
                }
            }
        }
    }



}