package com.luneta.app.data

import com.luneta.app.domain.CatalogCategory
import com.luneta.app.domain.CatalogItem
import com.luneta.app.domain.CatalogRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class EmptyCatalogRepository : CatalogRepository {
    override fun observeItems(category: CatalogCategory): Flow<List<CatalogItem>> =
        flowOf(emptyList())
}
