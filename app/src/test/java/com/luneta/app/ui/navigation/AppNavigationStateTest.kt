package com.luneta.app.ui.navigation

import com.luneta.app.domain.CatalogCategory
import com.luneta.app.domain.CatalogItem
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class AppNavigationStateTest {
    private val item = CatalogItem("series-1", "Series", CatalogCategory.SERIES)

    @Test
    fun openingAndReturningFromDetailsPreservesSelectedArea() {
        val initial = AppNavigationState(destination = AppDestination.SEARCH)

        val details = initial.openDetails(item)
        assertEquals(AppDestination.SEARCH, details.destination)
        assertEquals(item, details.selectedItem)

        val returned = details.goBack()
        assertEquals(AppDestination.SEARCH, returned.destination)
        assertNull(returned.selectedItem)
    }

    @Test
    fun selectingAnAreaClearsTheOpenDetailsItem() {
        val details = AppNavigationState().openDetails(item)

        val selected = details.selectDestination(AppDestination.MY_LIST)

        assertEquals(AppDestination.MY_LIST, selected.destination)
        assertNull(selected.selectedItem)
    }
}
