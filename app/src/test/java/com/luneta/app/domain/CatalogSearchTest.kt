package com.luneta.app.domain

import org.junit.Assert.assertEquals
import org.junit.Test

class CatalogSearchTest {
    private val items = listOf(
        CatalogItem(
            id = "film",
            title = "Mar de Cobre",
            category = CatalogCategory.FILMS,
            synopsis = "Uma cartógrafa investiga um mapa perdido.",
            genres = listOf("Aventura", "Drama"),
        ),
        CatalogItem(
            id = "series",
            title = "Arquivo Azul",
            category = CatalogCategory.SERIES,
            synopsis = "Mensagens escondidas numa biblioteca costeira.",
            genres = listOf("Mistério"),
        ),
    )

    @Test
    fun matchesTitleGenreAndSynopsisIgnoringCase() {
        assertEquals(listOf("film"), searchCatalog(items, "COBRE").map(CatalogItem::id))
        assertEquals(listOf("film"), searchCatalog(items, "aventura").map(CatalogItem::id))
        assertEquals(listOf("series"), searchCatalog(items, "biblioteca").map(CatalogItem::id))
    }

    @Test
    fun trimsQueryAndReturnsNoItemsWhenThereIsNoMatch() {
        assertEquals(listOf("series"), searchCatalog(items, "  arquivo ").map(CatalogItem::id))
        assertEquals(emptyList<String>(), searchCatalog(items, "inexistente").map(CatalogItem::id))
    }
}
