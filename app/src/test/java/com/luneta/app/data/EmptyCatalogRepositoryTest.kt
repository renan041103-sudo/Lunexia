package com.luneta.app.data

import com.luneta.app.domain.CatalogCategory
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertTrue
import org.junit.Test

class EmptyCatalogRepositoryTest {
    @Test
    fun observeItemsStaysEmptyForEveryCategory() = runBlocking {
        val repository = EmptyCatalogRepository()

        CatalogCategory.entries.forEach { category ->
            assertTrue(repository.observeItems(category).first().isEmpty())
        }
    }
}
