package org.ttm.libraryapp.feature.home.mvi.actions

import org.ttm.libraryapp.feature.home.data.vos.BookVO

sealed class HomeActions {

    data class TapBookItem(val bookVO: BookVO, val categoryId: Int, val categoryName: String,
                           val releasedDate: String) : HomeActions()

    data class TapMore(val categoryName: String) : HomeActions()

    data class TapCarouselItem(val bookVO: BookVO) : HomeActions()

    class TapSearch : HomeActions()

    class OnErrorDialogDismissed() : HomeActions()

    data class TapTitleTab(val selectedTab: Int): HomeActions()
}