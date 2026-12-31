package com.luneta.app.data

import com.luneta.app.domain.CatalogCategory
import com.luneta.app.domain.CatalogItem
import com.luneta.app.domain.CatalogRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class SampleCatalogRepository : CatalogRepository {
    private val catalog = listOf(
        CatalogItem(
            id = "mar-de-cobre",
            title = "Mar de Cobre",
            category = CatalogCategory.FILMS,
            synopsis = "Uma cartógrafa retorna à ilha onde cresceu e encontra mapas que apontam para um segredo esquecido.",
            posterUrl = "https://images.unsplash.com/photo-1500530855697-b586d89ba3ee?w=600&h=900&fit=crop",
            featuredImageUrl = "https://images.unsplash.com/photo-1500530855697-b586d89ba3ee?w=1600&h=900&fit=crop",
            releaseYear = 2024,
            genres = listOf("Aventura", "Drama"),
            duration = "1h 48min",
            ageRating = "12 anos",
        ),
        CatalogItem(
            id = "ultima-estacao",
            title = "A Última Estação",
            category = CatalogCategory.FILMS,
            synopsis = "Durante uma noite de inverno, passageiros presos numa estação aprendem a confiar uns nos outros.",
            posterUrl = "https://images.unsplash.com/photo-1473448912268-2022ce9509d8?w=600&h=900&fit=crop",
            featuredImageUrl = "https://images.unsplash.com/photo-1473448912268-2022ce9509d8?w=1600&h=900&fit=crop",
            releaseYear = 2023,
            genres = listOf("Drama", "Mistério"),
            duration = "1h 56min",
            ageRating = "10 anos",
        ),
        CatalogItem(
            id = "codigo-neblina",
            title = "Código Neblina",
            category = CatalogCategory.FILMS,
            synopsis = "Uma engenheira investiga sinais misteriosos que surgem em uma cidade coberta pela neblina.",
            posterUrl = "https://images.unsplash.com/photo-1519608487953-e999c86e7455?w=600&h=900&fit=crop",
            featuredImageUrl = "https://images.unsplash.com/photo-1519608487953-e999c86e7455?w=1600&h=900&fit=crop",
            releaseYear = 2025,
            genres = listOf("Ficção científica", "Suspense"),
            duration = "2h 04min",
            ageRating = "14 anos",
        ),
        CatalogItem(
            id = "jardim-das-horas",
            title = "O Jardim das Horas",
            category = CatalogCategory.SERIES,
            synopsis = "Em uma pequena cidade, um jardim antigo conecta as histórias de três gerações.",
            posterUrl = "https://images.unsplash.com/photo-1470252649378-9c29740c9fa8?w=600&h=900&fit=crop",
            featuredImageUrl = "https://images.unsplash.com/photo-1470252649378-9c29740c9fa8?w=1600&h=900&fit=crop",
            releaseYear = 2024,
            genres = listOf("Drama", "Família"),
            duration = "8 episódios",
            ageRating = "10 anos",
        ),
        CatalogItem(
            id = "rota-norte",
            title = "Rota Norte",
            category = CatalogCategory.SERIES,
            synopsis = "Uma equipe de resgate cruza paisagens remotas para ajudar comunidades isoladas.",
            posterUrl = "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?w=600&h=900&fit=crop",
            featuredImageUrl = "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?w=1600&h=900&fit=crop",
            releaseYear = 2025,
            genres = listOf("Aventura", "Drama"),
            duration = "6 episódios",
            ageRating = "12 anos",
        ),
        CatalogItem(
            id = "arquivo-azul",
            title = "Arquivo Azul",
            category = CatalogCategory.SERIES,
            synopsis = "Uma arquivista descobre mensagens escondidas em documentos de uma biblioteca costeira.",
            posterUrl = "https://images.unsplash.com/photo-1507842217343-583bb7270b66?w=600&h=900&fit=crop",
            featuredImageUrl = "https://images.unsplash.com/photo-1507842217343-583bb7270b66?w=1600&h=900&fit=crop",
            releaseYear = 2023,
            genres = listOf("Mistério", "Drama"),
            duration = "10 episódios",
            ageRating = "12 anos",
        ),
        CatalogItem(
            id = "lumi-e-o-vento",
            title = "Lumi e o Vento",
            category = CatalogCategory.ANIMATION,
            synopsis = "Uma pequena inventora embarca numa jornada para devolver o vento ao seu vale.",
            posterUrl = "https://images.unsplash.com/photo-1470770841072-f978cf4d019e?w=600&h=900&fit=crop",
            featuredImageUrl = "https://images.unsplash.com/photo-1470770841072-f978cf4d019e?w=1600&h=900&fit=crop",
            releaseYear = 2024,
            genres = listOf("Animação", "Aventura"),
            duration = "1h 32min",
            ageRating = "Livre",
        ),
        CatalogItem(
            id = "pequenos-planetas",
            title = "Pequenos Planetas",
            category = CatalogCategory.ANIMATION,
            synopsis = "Dois amigos exploram planetas coloridos enquanto aprendem sobre coragem e amizade.",
            posterUrl = "https://images.unsplash.com/photo-1462331940025-496dfbfc7564?w=600&h=900&fit=crop",
            featuredImageUrl = "https://images.unsplash.com/photo-1462331940025-496dfbfc7564?w=1600&h=900&fit=crop",
            releaseYear = 2025,
            genres = listOf("Animação", "Ficção científica"),
            duration = "1h 26min",
            ageRating = "Livre",
        ),
        CatalogItem(
            id = "bosque-de-papel",
            title = "Bosque de Papel",
            category = CatalogCategory.ANIMATION,
            synopsis = "Criaturas feitas de papel protegem a floresta de uma tempestade inesperada.",
            posterUrl = "https://images.unsplash.com/photo-1448375240586-882707db888b?w=600&h=900&fit=crop",
            featuredImageUrl = "https://images.unsplash.com/photo-1448375240586-882707db888b?w=1600&h=900&fit=crop",
            releaseYear = 2022,
            genres = listOf("Animação", "Fantasia"),
            duration = "1h 19min",
            ageRating = "Livre",
        ),
    )

    override fun observeItems(category: CatalogCategory): Flow<List<CatalogItem>> =
        flowOf(catalog.filter { it.category == category })
}
