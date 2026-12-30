
package com.luneta.app.data

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.QuerySnapshot
import com.luneta.app.domain.UserProfile
import kotlinx.coroutines.suspendCancellableCoroutine
import java.util.concurrent.CancellationException
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

class FirestoreUserProfileRepository(
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance(),
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
) {

    private fun profilesCollection() =
        firestore.collection("users")
            .document(requireNotNull(auth.currentUser?.uid) {
                "Você precisa estar conectado para acessar os perfis."
            })
            .collection("profiles")

    suspend fun getProfiles(): List<UserProfile> {
        val snapshot = profilesCollection().get().awaitResult()
        return snapshot.toUserProfiles()
    }

    suspend fun createProfile(
        name: String,
        avatarId: String = "avatar1",
        isChild: Boolean = false
    ): UserProfile {
        val cleanName = name.trim()

        require(cleanName.isNotEmpty()) {
            "Digite um nome para o perfil."
        }

        require(cleanName.length <= 30) {
            "O nome pode ter no máximo 30 caracteres."
        }

        val collection = profilesCollection()

        return firestore.runTransaction { transaction ->
            val availableIds = (1..5).map { "profile$it" }

            val documents = availableIds.map { id ->
                val reference = collection.document(id)
                reference to transaction.get(reference)
            }

            val available = documents.firstOrNull { !it.second.exists() }
                ?: throw IllegalStateException(
                    "Você já possui os cinco perfis permitidos."
                )

            val profileId = available.first.id

            val data = hashMapOf<String, Any>(
                "name" to cleanName,
                "avatarId" to avatarId,
                "isChild" to isChild,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )

            transaction.set(available.first, data)

            profileId
        }.awaitResult().let { profileId ->
            getProfiles().first { it.id == profileId }
        }
    }

    suspend fun updateProfile(profile: UserProfile) {
        require(profile.id in (1..5).map { "profile$it" }) {
            "Perfil inválido."
        }

        val data = mapOf<String, Any>(
            "name" to profile.name.trim(),
            "avatarId" to profile.avatarId,
            "isChild" to profile.isChild,
            "preferences" to profile.preferences,
            "updatedAt" to FieldValue.serverTimestamp()
        )

        profilesCollection()
            .document(profile.id)
            .update(data)
            .awaitResult()
    }

    suspend fun deleteProfile(profileId: String) {
        require(profileId in (1..5).map { "profile$it" }) {
            "Perfil inválido."
        }

        profilesCollection()
            .document(profileId)
            .delete()
            .awaitResult()
    }

    private fun QuerySnapshot.toUserProfiles(): List<UserProfile> {
        return documents.map { document ->
            UserProfile(
                id = document.id,
                name = document.getString("name") ?: "",
                avatarId = document.getString("avatarId") ?: "avatar1",
                isChild = document.getBoolean("isChild") ?: false,
                createdAt = document.getTimestamp("createdAt"),
                updatedAt = document.getTimestamp("updatedAt"),
                preferences = document.get("preferences")
                    as? Map<String, Any> ?: emptyMap()
            )
        }.sortedBy { it.id }
    }

    private suspend fun <T> com.google.android.gms.tasks.Task<T>.awaitResult(): T {
        return suspendCancellableCoroutine { continuation ->
            addOnCompleteListener { task ->
                if (!continuation.isActive) {
                    return@addOnCompleteListener
                }

                if (task.isSuccessful) {
                    continuation.resume(task.result)
                } else {
                    continuation.resumeWithException(
                        task.exception ?: CancellationException(
                            "A operação no Firestore não foi concluída."
                        )
                    )
                }
            }
        }
    }
}
