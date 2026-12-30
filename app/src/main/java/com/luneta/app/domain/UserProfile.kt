
package com.luneta.app.domain

import com.google.firebase.Timestamp

data class UserProfile(
    val id: String = "",
    val name: String = "",
    val avatarId: String = "avatar1",
    val isChild: Boolean = false,
    val createdAt: Timestamp? = null,
    val updatedAt: Timestamp? = null,
    val preferences: Map<String, Any> = emptyMap()
)
