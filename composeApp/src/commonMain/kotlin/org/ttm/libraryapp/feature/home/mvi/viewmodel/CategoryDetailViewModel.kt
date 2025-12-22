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
import org.ttm.libraryapp.feature.home.mvi.actions.CategoryDetailActions
import org.ttm.libraryapp.feature.home.mvi.events.CategoryDetailEvents
import org.ttm.libraryapp.feature.home.mvi.events.CategoryDetailEvents.*
import org.ttm.libraryapp.feature.home.mvi.state.CategoryDetailState

class CategoryDetailViewModel(
    categoryName: String,
    private val homeRepository: HomeRepository,
) : ViewModel() {


    private val _state = MutableStateFlow(CategoryDetailState())

    val categoryDetailState = _state.asStateFlow()


    private val _navigationSharedFlow: MutableSharedFlow<CategoryDetailEvents> = MutableSharedFlow()
    val navigationSharedFlow = _navigationSharedFlow.asSharedFlow()


    init {
        getBooksByCategory(categoryName)
    }

    fun getBooksByCategory(categoryName: String) {
        viewModelScope.launch {
            _state.update { it.copy(loading = true, errorDialogShowStatus = false, message = "") }

            homeRepository.getBooksByCategory(
                categoryName,
                onSuccess = { bookListVOList ->
                    _state.update {
                        it.copy(
                            bookListVO = bookListVOList,
                            loading = false,
                            message = ""
                        )
                    }

                },
                onFailure = { message, type ->
                    _state.update {
                        it.copy(
                            loading = false,
                            message = message,
                            errorDialogShowStatus = true
                        )
                    }

                }
            )
        }
    }

    fun onAction(categoryDetailActions: CategoryDetailActions){
        when(categoryDetailActions){
            is CategoryDetailActions.SelectViewMode -> {
                _state.update { it.copy(
                    selectedViewMode = categoryDetailActions.viewMode
                ) }
            }

            is CategoryDetailActions.TapBookItem -> {
                viewModelScope.launch {
                    _navigationSharedFlow.emit(NavigateToBookDetail(categoryDetailActions.bookVO))
                }
            }

            is CategoryDetailActions.TapSearch -> {
                viewModelScope.launch {
                    _navigationSharedFlow.emit(NavigateToSearch())
                }
            }
        }
    }

}