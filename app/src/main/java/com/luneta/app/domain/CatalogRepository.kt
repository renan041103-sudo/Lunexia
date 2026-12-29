package com.luneta.app.domain

import kotlinx.coroutines.flow.Flow

interface CatalogRepository {
    fun observeItems(category: CatalogCategory): Flow<List<CatalogItem>>
}
