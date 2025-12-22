package org.ttm.libraryapp.feature.library.mvi.actions

sealed class CreateShelfActions {

    class TapBack() : CreateShelfActions()
    data class OnShelfNameChanged(val name: String) : CreateShelfActions()
    class TapDone() : CreateShelfActions()
}