package com.luneta.app.domain

import kotlinx.coroutines.flow.Flow

data class UserSession(
    val userId: String,
    val displayName: String,
)

interface AuthenticationGateway {
    fun observeSession(): Flow<UserSession?>

    suspend fun signIn()

    suspend fun signOut()
}
