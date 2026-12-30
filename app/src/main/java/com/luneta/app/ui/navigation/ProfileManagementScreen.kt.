
package com.luneta.app.ui.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.luneta.app.data.FirestoreUserProfileRepository
import com.luneta.app.domain.UserProfile
import kotlinx.coroutines.launch

@Composable
fun ProfileManagementScreen(
    modifier: Modifier = Modifier,
    repository: FirestoreUserProfileRepository =
        remember { FirestoreUserProfileRepository() }
) {
    val scope = rememberCoroutineScope()

    var profiles by remember { mutableStateOf<List<UserProfile>>(emptyList()) }
    var loading by remember { mutableStateOf(true) }
    var saving by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf("") }

    var editingProfile by remember { mutableStateOf<UserProfile?>(null) }
    var showEditor by remember { mutableStateOf(false) }
    var deletingProfile by remember { mutableStateOf<UserProfile?>(null) }

    fun loadProfiles() {
        scope.launch {
            loading = true
            error = ""

            try {
                profiles = repository.getProfiles()
            } catch (exception: Exception) {
                error = exception.localizedMessage
                    ?: "Não foi possível carregar os perfis."
            } finally {
                loading = false
            }
        }
    }

    LaunchedEffect(Unit) {
        loadProfiles()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Gerenciar perfis",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "${profiles.size} de 5 perfis",
            color = MaterialTheme.colorScheme.primary
        )

        if (loading) {
            CircularProgressIndicator()
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    items = profiles,
                    key = { it.id }
                ) { profile ->
                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "${avatarEmoji(profile.avatarId)}  ${profile.name}",
                                style = MaterialTheme.typography.titleLarge
                            )

                            Text(
                                text = if (profile.isChild) {
                                    "Perfil infantil"
                                } else {
                                    "Perfil adulto"
                                }
                            )

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                OutlinedButton(
                                    onClick = {
                                        editingProfile = profile
                                        showEditor = true
                                    }
                                ) {
                                    Text("Editar")
                                }

                                OutlinedButton(
                                    onClick = {
                                        deletingProfile = profile
                                    }
                                ) {
                                    Text("Excluir")
                                }
                            }
                        }
                    }
                }
            }

            Button(
                onClick = {
                    editingProfile = null
                    showEditor = true
                },
                enabled = profiles.size < 5 && !saving,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Adicionar perfil")
            }
        }

        if (error.isNotBlank()) {
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error
            )

            TextButton(onClick = { loadProfiles() }) {
                Text("Tentar novamente")
            }
        }
    }

    if (showEditor) {
        ProfileEditorDialog(
            profile = editingProfile,
            saving = saving,
            onDismiss = {
                if (!saving) showEditor = false
            },
            onSave = { name, avatarId, isChild ->
                scope.launch {
                    saving = true
                    error = ""

                    try {
                        if (editingProfile == null) {
                            repository.createProfile(
                                name = name,
                                avatarId = avatarId,
                                isChild = isChild
                            )
                        } else {
                            repository.updateProfile(
                                editingProfile!!.copy(
                                    name = name.trim(),
                                    avatarId = avatarId,
                                    isChild = isChild
                                )
                            )
                        }

                        showEditor = false
                        profiles = repository.getProfiles()
                    } catch (exception: Exception) {
                        error = exception.localizedMessage
                            ?: "Não foi possível salvar o perfil."
                    } finally {
                        saving = false
                    }
                }
            }
        )
    }

    deletingProfile?.let { profile ->
        AlertDialog(
            onDismissRequest = { deletingProfile = null },
            title = {
                Text("Excluir perfil?")
            },
            text = {
                Text("O perfil ${profile.name} será excluído.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        scope.launch {
                            try {
                                repository.deleteProfile(profile.id)
                                profiles = repository.getProfiles()
                                deletingProfile = null
                                error = ""
                            } catch (exception: Exception) {
                                error = exception.localizedMessage
                                    ?: "Não foi possível excluir o perfil."
                                deletingProfile = null
                            }
                        }
                    }
                ) {
                    Text("Excluir")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { deletingProfile = null }
                ) {
                    Text("Cancelar")
                }
            }
        )
    }
}

@Composable
private fun ProfileEditorDialog(
    profile: UserProfile?,
    saving: Boolean,
    onDismiss: () -> Unit,
    onSave: (String, String, Boolean) -> Unit
) {
    var name by remember(profile?.id) {
        mutableStateOf(profile?.name ?: "")
    }

    var avatarId by remember(profile?.id) {
        mutableStateOf(profile?.avatarId ?: "avatar1")
    }

    var isChild by remember(profile?.id) {
        mutableStateOf(profile?.isChild ?: false)
    }

    var validationError by remember {
        mutableStateOf("")
    }

    val avatars = listOf(
        "avatar1",
        "avatar2",
        "avatar3",
        "avatar4",
        "avatar5"
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                if (profile == null) "Novo perfil"
                else "Editar perfil"
            )
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                        validationError = ""
                    },
                    label = { Text("Nome do perfil") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Text("Escolha um avatar")

                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    avatars.forEach { avatar ->
                        OutlinedButton(
                            onClick = { avatarId = avatar }
                        ) {
                            Text(
                                text = avatarEmoji(avatar) +
                                    if (avatarId == avatar) " ✓" else ""
                            )
                        }
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = isChild,
                        onCheckedChange = { isChild = it }
                    )

                    Text("Perfil infantil")
                }

                if (validationError.isNotBlank()) {
                    Text(
                        text = validationError,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        },
        confirmButton = {
            Button(
                enabled = !saving,
                onClick = {
                    val cleanName = name.trim()

                    when {
                        cleanName.isEmpty() -> {
                            validationError = "Digite um nome."
                        }

                        cleanName.length > 30 -> {
                            validationError =
                                "Use no máximo 30 caracteres."
                        }

                        else -> {
                            onSave(cleanName, avatarId, isChild)
                        }
                    }
                }
            ) {
                Text(if (saving) "Salvando..." else "Salvar")
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                enabled = !saving
            ) {
                Text("Cancelar")
            }
        }
    )
}

private fun avatarEmoji(avatarId: String): String {
    return when (avatarId) {
        "avatar1" -> "😀"
        "avatar2" -> "😎"
        "avatar3" -> "🦊"
        "avatar4" -> "🐼"
        "avatar5" -> "🚀"
        else -> "👤"
    }
}
