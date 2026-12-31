package com.luneta.app.ui.navigation

import androidx.compose.runtime.saveable.mapSaver
import com.luneta.app.domain.CatalogCategory
import com.luneta.app.domain.CatalogItem

data class AppNavigationState(
    val destination: AppDestination = AppDestination.HOME,
    val selectedItem: CatalogItem? = null,
) {
    fun selectDestination(destination: AppDestination) =
        copy(destination = destination, selectedItem = null)

    fun openDetails(item: CatalogItem) = copy(selectedItem = item)

    fun goBack() = copy(selectedItem = null)

    companion object {
        val Saver = mapSaver(
            save = { state ->
                val item = state.selectedItem
                mapOf(
                    "destination" to state.destination.name,
                    "itemId" to item?.id,
                    "itemTitle" to item?.title,
                    "itemCategory" to item?.category?.name,
                    "itemSynopsis" to item?.synopsis,
                    "itemPosterUrl" to item?.posterUrl,
                    "itemFeaturedImageUrl" to item?.featuredImageUrl,
                    "itemReleaseYear" to item?.releaseYear,
                    "itemGenres" to item?.genres,
                    "itemDuration" to item?.duration,
                    "itemAgeRating" to item?.ageRating,
                    "itemAdditionalDescription" to item?.additionalDescription,
                )
            },
            restore = { saved ->
                val itemId = saved["itemId"] as? String
                val itemTitle = saved["itemTitle"] as? String
                val itemCategory = (saved["itemCategory"] as? String)
                    ?.let { name -> CatalogCategory.entries.firstOrNull { it.name == name } }
                val item = if (itemId != null && itemTitle != null && itemCategory != null) {
                    CatalogItem(
                        id = itemId,
                        title = itemTitle,
                        category = itemCategory,
                        synopsis = saved["itemSynopsis"] as? String ?: "",
                        posterUrl = saved["itemPosterUrl"] as? String,
                        featuredImageUrl = saved["itemFeaturedImageUrl"] as? String,
                        releaseYear = saved["itemReleaseYear"] as? Int,
                        genres = (saved["itemGenres"] as? List<*>)?.filterIsInstance<String>().orEmpty(),
                        duration = saved["itemDuration"] as? String,
                        ageRating = saved["itemAgeRating"] as? String,
                        additionalDescription = saved["itemAdditionalDescription"] as? String,
                    )
                } else {
                    null
                }
                AppNavigationState(
                    destination = (saved["destination"] as? String)
                        ?.let { name -> AppDestination.entries.firstOrNull { it.name == name } }
                        ?: AppDestination.HOME,
                    selectedItem = item,
                )
            },
        )
    }
}
