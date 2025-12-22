package org.ttm.libraryapp.feature.library.mvi.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.ttm.libraryapp.feature.library.mvi.actions.LibraryActions
import org.ttm.libraryapp.feature.library.mvi.events.LibraryEvents
import org.ttm.libraryapp.feature.library.mvi.events.LibraryEvents.*
import org.ttm.libraryapp.feature.library.mvi.state.LibraryState

class LibraryViewModel: ViewModel() {

    private val _state = MutableStateFlow(LibraryState())

    val libraryState = _state.asStateFlow()

    private val _navigationSharedFlow: MutableSharedFlow<LibraryEvents> = MutableSharedFlow()
    val navigationSharedFlow = _navigationSharedFlow.asSharedFlow()


    fun onAction(libraryActions: LibraryActions) {
        when (libraryActions) {
            is LibraryActions.OnDialogOpened -> {}
            is LibraryActions.TapFilter -> {}

            is LibraryActions.TapSearch -> {
                viewModelScope.launch {
                    _navigationSharedFlow.emit(NavigateToSearch())
                }
            }

            is LibraryActions.TapTitleTab -> {
                viewModelScope.launch {
                    _state.update {
                        it.copy(
                            selectedTab = libraryActions.selectedTab
                        )
                    }


                }
            }

            is LibraryActions.TapAddToShelves -> {
                viewModelScope.launch {
                    _navigationSharedFlow.emit(NavigateToAddToShelves(libraryActions.bookVO))
                }
            }
            is LibraryActions.TapCreateNew -> {
                viewModelScope.launch {
                    _navigationSharedFlow.emit(NavigateToShelfCreate())
                }
            }
            is LibraryActions.TapShelfDetail -> {
                viewModelScope.launch {
                    _navigationSharedFlow.emit(NavigateToShelfDetail(libraryActions.shelfId))
                }
            }
        }
    }
}