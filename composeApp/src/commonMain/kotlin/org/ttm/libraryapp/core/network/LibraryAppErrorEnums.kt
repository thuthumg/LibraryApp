package org.ttm.libraryapp.core.network

sealed interface LibraryAppErrorEnums {
    enum class Remote: LibraryAppErrorEnums{
        SERVER_ERROR,
        NOT_FOUND,
        BAD_REQUEST,
        UNAUTHORIZED,
        SOCKET_TIMEOUT,
        FORBIDDEN,
        REQUEST_TIMEOUT,
        TOO_MANY_REQUESTS,
        UNSUPPORTED_MEDIA_TYPE,
        BAD_GATEWAY,
        GATEWAY_TIMEOUT,
        NO_INTERNET,
        JSON_PARSE_ERROR,
        UNKNOWN,
        NETWORK_ERROR
    }

    enum class Local: LibraryAppErrorEnums{
        DISK_FULL,
        UNKNOWN
    }
}