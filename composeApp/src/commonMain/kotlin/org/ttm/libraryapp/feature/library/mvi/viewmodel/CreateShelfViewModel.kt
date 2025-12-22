package org.ttm.libraryapp.feature.library.mvi.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.ttm.libraryapp.feature.library.data.repository.ShelvesRepository
import org.ttm.libraryapp.feature.library.data.vos.ShelfVO
import org.ttm.libraryapp.feature.library.mvi.actions.CreateShelfActions
import org.ttm.libraryapp.feature.library.mvi.events.CreateShelfEvents
import org.ttm.libraryapp.feature.library.mvi.state.CreateShelfState

class CreateShelfViewModel(
    private val shelvesRepository: ShelvesRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(CreateShelfState())

    val createShelfState = _state.asStateFlow()

    private val _navigationSharedFlow = MutableSharedFlow<CreateShelfEvents>()
    val navigationSharedFlow = _navigationSharedFlow.asSharedFlow()


    fun insertShelf(shelfVO: ShelfVO) {
        viewModelScope.launch {
            shelvesRepository.insertShelf(shelfVO)
        }
    }

    fun onShelfNameChanged(shelfName: String) {
        viewModelScope.launch {
            _state.update { it.copy(shelfName = shelfName) }
        }
    }

    fun onAction(createShelfActions: CreateShelfActions) {
        when (createShelfActions) {
            is CreateShelfActions.OnShelfNameChanged -> {
                _state.update {
                    it.copy(
                        shelfName = createShelfActions.name
                    )
                }
            }

            is CreateShelfActions.TapBack -> {
                viewModelScope.launch {
                    _navigationSharedFlow.emit(CreateShelfEvents.NavigateToShelves())
                }
            }

            is CreateShelfActions.TapDone -> {
                viewModelScope.launch {
                    val shelfVO = ShelfVO(
                        shelfName = _state.value.shelfName,
                        booksList = listOf(),
                        isSelected = false
                    )
                    shelvesRepository.insertShelves(shelfVO)
                }

                viewModelScope.launch {
                    _navigationSharedFlow.emit(CreateShelfEvents.NavigateToShelves())
                }
            }
        }
    }
}