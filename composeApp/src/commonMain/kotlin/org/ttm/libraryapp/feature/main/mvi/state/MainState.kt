package org.ttm.libraryapp.feature.main.mvi.state

data class MainState(
    val currentBottomNavTab: BottomNavTab = BottomNavTab.HOME,
    val showAppExitDialog: Boolean = false
)