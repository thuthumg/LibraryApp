package org.ttm.libraryapp.feature.main.mvi.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.ttm.libraryapp.feature.main.mvi.actions.MainActions
import org.ttm.libraryapp.feature.main.mvi.events.MainEvents
import org.ttm.libraryapp.feature.main.mvi.events.MainEvents.*
import org.ttm.libraryapp.feature.main.mvi.state.BottomNavTab
import org.ttm.libraryapp.feature.main.mvi.state.MainState

class MainViewModel: ViewModel() {

    private val _state = MutableStateFlow(MainState())
    val mainState = _state.asStateFlow()


    private val _navigationSharedFlow: MutableSharedFlow<MainEvents> = MutableSharedFlow()
    val navigationSharedFlow = _navigationSharedFlow.asSharedFlow()

    fun selectTab(tab: BottomNavTab) {
        _state.update {
            it.copy(
                currentBottomNavTab = tab
            )
        }
    }
    fun showExitAppDialog() {
        _state.update {
            it.copy(
                showAppExitDialog = true
            )
        }
    }
    fun onAction(actions: MainActions){
        when(actions){
            is MainActions.TapBookItem -> {
                viewModelScope.launch {
                    _navigationSharedFlow.emit(NavigateToBookDetail(actions.bookVO))
                }

            }
            is MainActions.TapMore -> {
                viewModelScope.launch {
                    _navigationSharedFlow.emit(NavigateToCategoryDetail(actions.categoryName))
                }
            }
            is MainActions.TapSearch -> {
                viewModelScope.launch {
                    _navigationSharedFlow.emit(NavigateToSearch())
                }
            }
            is MainActions.TapAddToShelves -> {
                viewModelScope.launch {
                    _navigationSharedFlow.emit(NavigateToAddToShelves(actions.bookVO))
                }
            }
            is MainActions.TapCreateNew -> {
                viewModelScope.launch {
                    _navigationSharedFlow.emit(NavigateToShelfCreate())
                }
            }
            is MainActions.TapShelfItem -> {
                viewModelScope.launch {
                    _navigationSharedFlow.emit(NavigateToShelfDetail(actions.detailId))
                }
            }
            is MainActions.TapBottomNavTab -> {
                viewModelScope.launch {
                    _state.update {
                        it.copy(
                            currentBottomNavTab = actions.selectedTab
                        )
                    }
                }
            }

            is MainActions.OnExitAppDialogDismissed ->{
                _state.update {
                    it.copy(
                       showAppExitDialog = false
                    )
                }
            }
        }
    }
}