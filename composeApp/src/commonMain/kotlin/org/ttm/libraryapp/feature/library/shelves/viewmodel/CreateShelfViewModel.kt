package org.ttm.libraryapp.feature.library.shelves.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.ttm.libraryapp.feature.library.shelves.data.repository.ShelvesRepository
import org.ttm.libraryapp.feature.library.shelves.data.vos.ShelfVO
import org.ttm.libraryapp.feature.library.shelves.state.CreateShelfState
import org.ttm.libraryapp.feature.library.shelves.state.ShelvesState

class CreateShelfViewModel(
   private val shelvesRepository: ShelvesRepository
): ViewModel(){



    private val _state = MutableStateFlow(CreateShelfState())

    val createShelfState = _state.asStateFlow()


    fun insertShelf(shelfVO: ShelfVO) {
        viewModelScope.launch {
            shelvesRepository.insertShelf(shelfVO)
        }
    }

    fun onShelfNameChanged(shelfName: String){

        viewModelScope.launch {
            _state.update { it.copy(shelfName = shelfName) }
        }
    }
}