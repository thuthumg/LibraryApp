package org.ttm.libraryapp.core.network

sealed interface LibraryAppResult<out D, out E> {
    data class Success<out D>(val data: D) : LibraryAppResult<D, Nothing>
    data class Failure<out E>(val error: E) : LibraryAppResult<Nothing,E>
}

inline fun< D, E> LibraryAppResult< D, E>.onSuccess(action: (D) -> Unit): LibraryAppResult<D,E>{
    return when(this){
        is LibraryAppResult.Failure -> this
        is LibraryAppResult.Success -> {
            action(this.data)
            this
        }
    }
}

inline fun< D, E> LibraryAppResult< D, E>.onError(errorAction: (E) -> Unit): LibraryAppResult<D,E>{
    return when(this){
        is LibraryAppResult.Failure -> {
            errorAction(this.error)
            this
        }
        is LibraryAppResult.Success -> this
    }
}