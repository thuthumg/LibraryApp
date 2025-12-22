package org.ttm.libraryapp.common.ui

enum class BookFilterChip {
    DEFAULT,
    TITLE_AZ,
    GENRE,
    AUTHOR;

    fun label(): String = when (this) {
        TITLE_AZ -> "Title A-Z"
        GENRE -> "Genre"
        AUTHOR -> "Author"
        DEFAULT -> {
            "Default"
        }
    }
}