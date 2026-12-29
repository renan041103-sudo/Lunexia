package com.luneta.app.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.luneta.app.domain.CatalogCategory
import com.luneta.app.domain.CatalogItem
import com.luneta.app.domain.CatalogRepository
import com.luneta.app.ui.components.CinematicBanner
import com.luneta.app.ui.components.EmptyCatalogCard
import com.luneta.app.ui.components.SectionHeader
import com.luneta.app.ui.theme.LunexiaMuted
import com.luneta.app.ui.theme.LunexiaText

@Composable
fun HomeScreen(
    catalogRepository: CatalogRepository,
    onExplore: () -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        item {
            CinematicBanner(onExplore = onExplore)
        }
        item {
            Text(
                text = "Escolhas para a sua próxima sessão",
                color = LunexiaMuted,
                fontSize = 14.sp,
            )
        }
        items(CatalogCategory.entries, key = { it.name }) { category ->
            CatalogSection(category = category, catalogRepository = catalogRepository)
        }
    }
}

@Composable
private fun CatalogSection(
    category: CatalogCategory,
    catalogRepository: CatalogRepository,
) {
    val items by catalogRepository.observeItems(category).collectAsState(initial = emptyList())
    androidx.compose.foundation.layout.Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        SectionHeader(title = category.title)
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            if (items.isEmpty()) {
                item {
                    EmptyCatalogCard(
                        message = category.emptyMessage,
                        modifier = Modifier.fillParentMaxWidth(0.94f),
                    )
                }
            } else {
                items(items, key = CatalogItem::id) { catalogItem ->
                    CatalogItemCard(catalogItem)
                }
            }
        }
    }
}

@Composable
private fun CatalogItemCard(item: CatalogItem) {
    androidx.compose.material3.Card(
        modifier = Modifier
            .fillMaxWidth(0.72f)
            .padding(bottom = 2.dp),
    ) {
        androidx.compose.foundation.layout.Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(item.title, color = LunexiaText, fontSize = 16.sp)
            if (item.synopsis.isNotBlank()) {
                Text(item.synopsis, color = LunexiaMuted, fontSize = 13.sp)
            }
        }
    }
}
