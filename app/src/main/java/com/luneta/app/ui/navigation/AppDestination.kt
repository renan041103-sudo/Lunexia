package com.luneta.app.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.graphics.vector.ImageVector

enum class AppDestination(
    val title: String,
    val icon: ImageVector,
) {
    HOME("Início", Icons.Filled.Home),
    SEARCH("Buscar", Icons.Filled.Search),
    MY_LIST("Minha lista", Icons.Filled.Favorite),
    PROFILE("Perfil", Icons.Filled.Person),
}
