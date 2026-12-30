package com.luneta.app.domain

data class CatalogItem(
    val id: String,
    val title: String,
    val category: CatalogCategory,
    val synopsis: String = "",
    val posterUrl: String? = null,
    val featuredImageUrl: String? = null,
    val releaseYear: Int? = null,
    val genres: List<String> = emptyList(),
    val duration: String? = null,
    val ageRating: String? = null,
    val additionalDescription: String? = null,
)

enum class CatalogCategory(
    val title: String,
    val emptyMessage: String,
) {
    FILMS("Filmes", "Nenhum filme foi adicionado ao catálogo."),
    SERIES("Séries", "Nenhuma série foi adicionada ao catálogo."),
    ANIMATION("Animações", "Nenhuma animação foi adicionada ao catálogo."),
    CONTINUE_WATCHING("Continuar assistindo", "O que você assistir aparecerá aqui."),
}
