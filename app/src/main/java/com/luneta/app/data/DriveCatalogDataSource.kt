package com.luneta.app.data

import com.luneta.app.domain.CatalogItem
import kotlinx.coroutines.flow.Flow

interface DriveCatalogDataSource {
    fun observeCatalog(): Flow<List<CatalogItem>>
}
