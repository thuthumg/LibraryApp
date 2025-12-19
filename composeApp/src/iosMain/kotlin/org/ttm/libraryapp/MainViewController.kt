package org.ttm.libraryapp

import androidx.compose.ui.window.ComposeUIViewController
import org.ttm.libraryapp.core.persistence.getDatabaseBuilderIOS

fun MainViewController() = ComposeUIViewController {
    val databaseBuilder = getDatabaseBuilderIOS()
    App(databaseBuilder)
}