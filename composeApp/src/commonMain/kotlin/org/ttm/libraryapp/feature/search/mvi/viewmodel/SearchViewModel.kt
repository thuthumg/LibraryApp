package org.ttm.libraryapp.feature.search.mvi.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.ttm.libraryapp.feature.home.data.vos.BookVO
import org.ttm.libraryapp.feature.search.data.repository.SearchRepository
import org.ttm.libraryapp.feature.search.mvi.actions.SearchActions
import org.ttm.libraryapp.feature.search.mvi.events.SearchEvents
import org.ttm.libraryapp.feature.search.mvi.state.SearchState

class SearchViewModel(
    val searchRepository: SearchRepository
): ViewModel() {


    private val _state = MutableStateFlow(SearchState())
    val searchState = _state.asStateFlow()

    private val _navigationSharedFlow: MutableSharedFlow<SearchEvents> = MutableSharedFlow()
    val navigationSharedFlow = _navigationSharedFlow.asSharedFlow()

    private val queryFlow = MutableStateFlow("")


    init {
        observeDebouncedSearch()
    }

    @OptIn(FlowPreview::class)
    private fun observeDebouncedSearch() {
        viewModelScope.launch {
            queryFlow
                .map { it.trim() }
                .distinctUntilChanged()
                .debounce(400)
                .collectLatest { query ->
                    if (query.isBlank()) {
                        _state.update {
                            it.copy(
                                loading = false,
                                message = "",
                                bookListVO = emptyList()
                            )
                        }
                        return@collectLatest
                    }

                    _state.update { it.copy(loading = true, message = "") }

                    searchRepository.getGoogleBookList(
                        query = query,
                        onSuccess = { list ->

                            val books = list.mapIndexed { index, item ->
                                val stableId = item.id?.hashCode() ?: index
                                item.convertToBookVO(position = stableId)
                            }


                            _state.update {
                                it.copy(
                                    loading = false,
                                    bookListVO = books,
                                    message = ""
                                )
                            }
                        },
                        onFailure = { msg, _ ->
                            _state.update {
                                it.copy(
                                    loading = false,
                                    message = msg
                                )
                            }
                        }
                    )
                }
        }
    }

    fun insertBook(bookVO: BookVO, categoryId: Int, categoryName: String, releasedDate: String){
        viewModelScope.launch {
            searchRepository.insertBook( bookVO.copy(
                categoryId = categoryId,
                categoryName = categoryName,
                releasedDate = releasedDate

            ))
        }

    }

    fun onAction(searchActions: SearchActions){
        when(searchActions){
            is SearchActions.OnErrorDialogDismissed -> {
                viewModelScope.launch {
                    _state.update {
                        it.copy(
                            loading = false,
                            message = ""
                        )
                    }
                }
            }
            is SearchActions.OnSearchTextChanged -> {
              //  viewModelScope.launch {
                    _state.update {
                        it.copy(
                            searchTxt = searchActions.txt
                        )
                    }

                    queryFlow.value = searchActions.txt

              //  }
            }
            is SearchActions.TapBack -> {
                viewModelScope.launch {
                    _navigationSharedFlow.emit(SearchEvents.NavigateToBack())
                }
            }
            is SearchActions.TapBookItem -> {

                viewModelScope.launch {
                    insertBook(
                        searchActions.bookVO,
                        categoryId = searchActions.bookVO.categoryId ?: 0,
                        categoryName = searchActions.bookVO.categoryName ?: "",
                        releasedDate = searchActions.bookVO.releasedDate ?: "",
                    )
                }


                viewModelScope.launch {
                    _navigationSharedFlow.emit(SearchEvents.NavigateToBookDetail(searchActions.bookVO))
                }
            }
            is SearchActions.TapSearch -> {
                queryFlow.value = _state.value.searchTxt.trim()
            }
        }
    }
}