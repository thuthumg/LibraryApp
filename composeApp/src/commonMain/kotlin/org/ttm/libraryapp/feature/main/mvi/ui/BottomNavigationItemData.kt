package org.ttm.libraryapp.feature.main.mvi.ui

import androidx.compose.ui.graphics.painter.Painter
import org.ttm.libraryapp.feature.main.mvi.state.BottomNavTab

data class BottomNavigationItemData(
    val name: BottomNavTab,
    val icon: Painter,
)
