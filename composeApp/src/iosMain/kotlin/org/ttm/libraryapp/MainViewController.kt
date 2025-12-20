package org.ttm.libraryapp

import androidx.compose.ui.window.ComposeUIViewController
import org.ttm.libraryapp.core.persistence.getDatabaseBuilderIOS
import org.ttm.libraryapp.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) {
  //  val databaseBuilder = getDatabaseBuilderIOS()

    App()
}