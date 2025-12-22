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
import org.ttm.libraryapp.feature.library.data.repository.ShelvesRepository
import org.ttm.libraryapp.feature.library.mvi.actions.ShelfDetailActions
import org.ttm.libraryapp.feature.library.mvi.events.ShelfDetailEvents
import org.ttm.libraryapp.feature.library.mvi.events.ShelfDetailEvents.NavigateToShelves
import org.ttm.libraryapp.feature.library.mvi.state.ShelfDetailState

class ShelfDetailViewModel(
    val shelfId: Int,
   val shelvesRepository: ShelvesRepository
): ViewModel() {
    private val _state = MutableStateFlow(ShelfDetailState())

    val shelfDetailState = _state.asStateFlow()


    private val _navigationSharedFlow = MutableSharedFlow<ShelfDetailEvents>()
    val navigationSharedFlow = _navigationSharedFlow.asSharedFlow()


    init {
        getShelfBookList()
    }

    fun getShelfBookList() {
        viewModelScope.launch {
            shelvesRepository
                .getShelfById(shelfId)
                .collect { shelfWithBooks ->
                    val books = shelfWithBooks.firstOrNull()?.booksList.orEmpty()

                    _state.update { state ->
                        state.copy(
                            shelfBookList = books,
                            shelfVO = shelfWithBooks.firstOrNull()
                        )
                    }
                }
        }
    }


    fun getSortedBooks(filter: BookFilterChip) {

        when(filter){
            BookFilterChip.TITLE_AZ -> {
                viewModelScope.launch {

                    _state.update {
                        it.copy(
                            selectedFilter = filter,
                            shelfBookList = it.shelfBookList
                                .sortedBy { book -> book.title }
                        )
                    }

                }
            }
            BookFilterChip.GENRE -> {
                _state.update {
                    it.copy(
                        selectedFilter = filter,
                        shelfBookList = it.shelfBookList
                            .sortedBy { book -> book.categoryName ?: "" }
                    )
                }

            }
            BookFilterChip.AUTHOR ->{
                viewModelScope.launch {
                    _state.update {
                        it.copy(
                            selectedFilter = filter,
                            shelfBookList = it.shelfBookList
                                .sortedBy { book -> book.author }
                        )
                    }
                }

            }
            BookFilterChip.DEFAULT -> {
                _state.update {
                        it.copy(
                            selectedFilter = filter,
                            shelfBookList = it.shelfBookList
                        )
                    }
            }
        }

    }
    fun onAction(shelfDetailActions: ShelfDetailActions){
        when(shelfDetailActions){
            is ShelfDetailActions.TapBack -> {
                viewModelScope.launch {
                    _navigationSharedFlow.emit(NavigateToShelves())
                }
            }
            is ShelfDetailActions.TapDeleteShelf -> {
                viewModelScope.launch {
                    _state.update { it.copy(
                        showDeleteMsg  = true,
                        showShelfEditAlertDialog = false
                    ) }
                }

            }
            is ShelfDetailActions.TapNewShelfEdited -> {
                viewModelScope.launch {
                    _state.update { it.copy(
                       showShelfEditAlertDialog  = true
                    ) }
                }
            }
            is ShelfDetailActions.TapRenameShelf -> {

                viewModelScope.launch {
                    _state.update { it.copy(
                        isRenameShelf = true,
                        showShelfEditAlertDialog = false
                    ) }
                }
            }
            is ShelfDetailActions.TapViewMode -> {
                viewModelScope.launch {
                    _state.update { it.copy(
                        selectedViewMode  = shelfDetailActions.viewMode
                    ) }
                }
            }

            is ShelfDetailActions.OnDeleteDialogDismissed -> {
                //confirm
                viewModelScope.launch {
                    shelvesRepository.deleteByShelfId(shelfDetailActions.shelfId)
                }
                viewModelScope.launch {
                    _state.update { it.copy(
                        showDeleteMsg  = false
                    ) }
                }
                viewModelScope.launch {
                    _navigationSharedFlow.emit(NavigateToShelves())
                }
            }

            is ShelfDetailActions.TapCancel ->{
                viewModelScope.launch {
                    _state.update { it.copy(
                        showDeleteMsg  = false
                    ) }
                }
            }

            is ShelfDetailActions.TapDone -> {

                viewModelScope.launch {
                    _state.value.shelfVO?.let {shelfVO ->
                        shelvesRepository.insertShelves(shelfVO)
                    }

                }

                viewModelScope.launch {
                    _state.update { it.copy(
                        isRenameShelf = false
                    ) }
                }
            }

            is ShelfDetailActions.OnTextChanged -> {

                if(shelfDetailActions.txt.isEmpty()){
                    viewModelScope.launch {
                        _state.update { state ->
                            state.copy(
                                shelfVO = state.shelfVO?.copy(
                                    shelfName = shelfDetailActions.txt
                                ),
                                emptyStatus = true
                            )
                        }
                    }
                }else{
                    viewModelScope.launch {
                        _state.update { state ->
                            state.copy(
                                shelfVO = state.shelfVO?.copy(
                                    shelfName = shelfDetailActions.txt
                                ),
                                emptyStatus = false
                            )
                        }
                    }
                }
            }


            is ShelfDetailActions.SelectViewMode -> {
                _state.update { it.copy(
                    selectedViewMode = shelfDetailActions.viewMode
                ) }
            }
            is ShelfDetailActions.SelectFilter -> {


                getSortedBooks(shelfDetailActions.filter)


            }
            is ShelfDetailActions.TapAddToShelves -> {
                _state.update {
                    it.copy(
                        showMoreBottomSheet = false
                    )
                }
                viewModelScope.launch {
                    _navigationSharedFlow.emit(ShelfDetailEvents.NavigateToAddToShelves(shelfDetailActions.bookVO))
                }

            }

            is ShelfDetailActions.TapLongPress -> {
                _state.update {
                    it.copy(
                        showMoreBottomSheet = true,
                        selectedBookItem = shelfDetailActions.bookVO
                    )
                }

            }

            is ShelfDetailActions.OnDialogDismissed -> {
                _state.update {
                    it.copy(
                        showMoreBottomSheet = false
                    )
                }
            }
        }
    }

}