package org.ttm.libraryapp.feature.main.mvi.actions

import org.ttm.libraryapp.feature.home.data.vos.BookVO
import org.ttm.libraryapp.feature.main.mvi.state.BottomNavTab

sealed class MainActions {

    data class TapMore(val categoryName: String): MainActions()
    data class TapBookItem(val bookVO: BookVO): MainActions()
    class TapSearch: MainActions()
    class TapCreateNew: MainActions()
    data class TapAddToShelves(val bookVO: BookVO):  MainActions()

    data class TapShelfItem(val detailId: Int): MainActions()
    data class TapBottomNavTab(val selectedTab: BottomNavTab): MainActions()

    class OnExitAppDialogDismissed(): MainActions()
}