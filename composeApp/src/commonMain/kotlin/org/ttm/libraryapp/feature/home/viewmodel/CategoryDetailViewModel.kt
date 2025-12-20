package org.ttm.libraryapp.feature.home.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.ttm.libraryapp.feature.home.data.repository.HomeRepository
import org.ttm.libraryapp.feature.home.state.CategoryDetailState

class CategoryDetailViewModel(
    categoryName: String,
    private val homeRepository: HomeRepository,
) : ViewModel() {


    private val _state = MutableStateFlow(CategoryDetailState())

    val categoryDetailState = _state.asStateFlow()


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

}