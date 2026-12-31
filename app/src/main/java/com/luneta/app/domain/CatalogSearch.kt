package com.luneta.app.domain

fun searchCatalog(items: List<CatalogItem>, query: String): List<CatalogItem> {
    val normalizedQuery = query.trim()
    if (normalizedQuery.isEmpty()) return items

    return items.filter { item ->
        item.title.contains(normalizedQuery, ignoreCase = true) ||
            item.genres.any { genre -> genre.contains(normalizedQuery, ignoreCase = true) } ||
            item.synopsis.contains(normalizedQuery, ignoreCase = true)
    }
}
