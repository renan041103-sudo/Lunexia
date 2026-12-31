package com.luneta.app.ui.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.luneta.app.domain.CatalogCategory
import com.luneta.app.domain.CatalogItem
import com.luneta.app.domain.CatalogRepository
import com.luneta.app.domain.searchCatalog
import com.luneta.app.ui.components.CatalogItemCard
import com.luneta.app.ui.components.EmptyState
import com.luneta.app.ui.theme.LunexiaText
import kotlinx.coroutines.flow.combine

@Composable
fun SearchScreen(
    catalogRepository: CatalogRepository,
    onItemSelected: (CatalogItem) -> Unit,
    modifier: Modifier = Modifier,
) {
    val catalog by remember(catalogRepository) {
        combine(
            catalogRepository.observeItems(CatalogCategory.FILMS),
            catalogRepository.observeItems(CatalogCategory.SERIES),
            catalogRepository.observeItems(CatalogCategory.ANIMATION),
        ) { films, series, animations ->
            films + series + animations
        }
    }.collectAsState(initial = emptyList())
    var query by rememberSaveable { mutableStateOf("") }
    val results = remember(catalog, query) { searchCatalog(catalog, query) }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Text(
                text = "Buscar",
                color = LunexiaText,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
            )
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp),
                label = { Text("Filmes, séries e animações") },
                leadingIcon = { androidx.compose.material3.Icon(Icons.Filled.Search, contentDescription = null) },
                singleLine = true,
            )
        }

        if (query.isBlank()) {
            item {
                EmptyState(
                    title = "Encontre seu próximo título",
                    message = "Pesquise por nome, gênero ou sinopse.",
                    icon = Icons.Filled.Search,
                )
            }
        } else if (results.isEmpty()) {
            item {
                EmptyState(
                    title = "Nenhum título encontrado",
                    message = "Tente buscar por outro nome, gênero ou termo.",
                    icon = Icons.Filled.Search,
                )
            }
        } else {
            items(results, key = CatalogItem::id) { catalogItem ->
                CatalogItemCard(
                    item = catalogItem,
                    onClick = { onItemSelected(catalogItem) },
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}
