package org.ttm.libraryapp.feature.library.shelves.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.ttm.libraryapp.feature.library.shelves.data.repository.ShelvesRepository
import org.ttm.libraryapp.feature.library.shelves.state.ShelvesState

class ShelvesViewModel(
   private val shelvesRepository: ShelvesRepository
): ViewModel(){



    private val _state = MutableStateFlow(ShelvesState())

    val shelvesState = _state.asStateFlow()

    init {
        getAllShelvesFromDb()
    }

    fun getAllShelvesFromDb(){
        viewModelScope.launch {
            shelvesRepository.getAllShelvesFromDb().collect {shelves ->
            _state.update {
                    it.copy(
                        shelves = shelves
                    )
                }
            }
        }
    }
}