package com.luneta.app.data

import com.luneta.app.domain.CatalogCategory
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SampleCatalogRepositoryTest {
    @Test
    fun providesDemonstrationTitlesForFilmsSeriesAndAnimation() = runBlocking {
        val repository = SampleCatalogRepository()

        listOf(
            CatalogCategory.FILMS,
            CatalogCategory.SERIES,
            CatalogCategory.ANIMATION,
        ).forEach { category ->
            val items = repository.observeItems(category).first()
            assertEquals(3, items.size)
            assertTrue(items.all { it.category == category })
            assertTrue(items.all { it.title.isNotBlank() && it.synopsis.isNotBlank() })
            assertTrue(items.all { it.releaseYear != null && it.ageRating != null })
            assertTrue(items.all { it.genres.isNotEmpty() })
            assertTrue(items.all { it.posterUrl?.startsWith("https://") == true })
        }
    }

    @Test
    fun doesNotPopulateContinueWatchingWithFakePlayback() = runBlocking {
        assertTrue(
            SampleCatalogRepository()
                .observeItems(CatalogCategory.CONTINUE_WATCHING)
                .first()
                .isEmpty(),
        )
    }

    @Test
    fun includesHttpsFeaturedArtForEverySampleTitle() = runBlocking {
        val items = listOf(
            CatalogCategory.FILMS,
            CatalogCategory.SERIES,
            CatalogCategory.ANIMATION,
        ).flatMap { SampleCatalogRepository().observeItems(it).first() }

        assertFalse(items.any { it.featuredImageUrl?.startsWith("https://") != true })
    }
}
