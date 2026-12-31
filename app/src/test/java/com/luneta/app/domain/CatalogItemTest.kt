package com.luneta.app.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class CatalogItemTest {
    @Test
    fun optionalDetailsHaveSafeDefaults() {
        val item = CatalogItem("item-1", "Title", CatalogCategory.FILMS)

        assertEquals("", item.synopsis)
        assertNull(item.posterUrl)
        assertNull(item.featuredImageUrl)
        assertNull(item.releaseYear)
        assertEquals(emptyList<String>(), item.genres)
        assertNull(item.duration)
        assertNull(item.ageRating)
        assertNull(item.additionalDescription)
    }

    @Test
    fun storesAllAvailableCatalogDetails() {
        val item = CatalogItem(
            id = "item-1",
            title = "Title",
            category = CatalogCategory.ANIMATION,
            synopsis = "Synopsis",
            posterUrl = "poster-reference",
            featuredImageUrl = "featured-reference",
            releaseYear = 2025,
            genres = listOf("Drama", "Adventure"),
            duration = "120 min",
            ageRating = "12+",
            additionalDescription = "Additional description",
        )

        assertEquals("poster-reference", item.posterUrl)
        assertEquals("featured-reference", item.featuredImageUrl)
        assertEquals(2025, item.releaseYear)
        assertEquals(listOf("Drama", "Adventure"), item.genres)
        assertEquals("120 min", item.duration)
        assertEquals("12+", item.ageRating)
        assertEquals("Additional description", item.additionalDescription)
    }

    @Test
    fun categoriesRemainAvailable() {
        assertEquals(
            listOf("FILMS", "SERIES", "ANIMATION", "CONTINUE_WATCHING"),
            CatalogCategory.entries.map(CatalogCategory::name),
        )
    }
}
