package com.luneta.app.data

import com.luneta.app.domain.CatalogCategory
import com.luneta.app.domain.CatalogItem
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class DriveCatalogRepositoryTest {
    @Test
    fun observeItemsReturnsOnlyTheRequestedCategory() = runBlocking {
        val film = CatalogItem("film-1", "Film", CatalogCategory.FILMS)
        val series = CatalogItem("series-1", "Series", CatalogCategory.SERIES)
        val dataSource = object : DriveCatalogDataSource {
            override fun observeCatalog() = flowOf(listOf(film, series))
        }

        val result = DriveCatalogRepository(dataSource)
            .observeItems(CatalogCategory.FILMS)
            .first()

        assertEquals(listOf(film), result)
    }
}
