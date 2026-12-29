package com.luneta.app.data

import com.luneta.app.domain.CatalogCategory
import com.luneta.app.domain.CatalogItem
import com.luneta.app.domain.CatalogRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DriveCatalogRepository(
    private val dataSource: DriveCatalogDataSource,
) : CatalogRepository {
    override fun observeItems(category: CatalogCategory): Flow<List<CatalogItem>> =
        dataSource.observeCatalog().map { items ->
            items.filter { it.category == category }
        }
}
