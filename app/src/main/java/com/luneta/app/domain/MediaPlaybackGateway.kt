package com.luneta.app.domain

interface MediaPlaybackGateway {
    suspend fun startPlayback(item: CatalogItem)
}
