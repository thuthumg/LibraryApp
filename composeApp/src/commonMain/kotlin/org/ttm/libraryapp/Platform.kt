package org.ttm.libraryapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform