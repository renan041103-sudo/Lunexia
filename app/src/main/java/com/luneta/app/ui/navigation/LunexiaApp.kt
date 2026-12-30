
package com.luneta.app.ui.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.auth.FirebaseAuth
import com.luneta.app.data.SampleCatalogRepository
import com.luneta.app.domain.CatalogItem
import com.luneta.app.domain.CatalogRepository
import com.luneta.app.ui.details.DetailsScreen
import com.luneta.app.ui.home.HomeScreen
import com.luneta.app.ui.theme.LunexiaBackground
import com.luneta.app.ui.theme.LunexiaPurple
import com.luneta.app.ui.theme.LunexiaText

@Composable
fun LunexiaApp(
    isTelevision: Boolean,
    catalogRepository: CatalogRepository = SampleCatalogRepository(),
) {
    var navigationState by rememberSaveable(stateSaver = AppNavigationState.Saver) {
        mutableStateOf(AppNavigationState())
    }

    val selectedDestination = navigationState.destination

    val onDestinationSelected: (AppDestination) -> Unit = {
        navigationState = navigationState.selectDestination(it)
    }

    val onBackFromDetails = { navigationState = navigationState.goBack() }

    BackHandler(
        enabled = navigationState.selectedItem != null,
        onBack = onBackFromDetails
    )

    if (isTelevision) {
        Row(modifier = Modifier.fillMaxSize()) {
            NavigationRail(containerColor = LunexiaBackground) {
                Text(
                    text = "L",
                    color = LunexiaPurple,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(vertical = 18.dp)
                )

                AppDestination.entries.forEach { destination ->
                    NavigationRailItem(
                        selected = selectedDestination == destination,
                        onClick = { onDestinationSelected(destination) },
                        icon = {
                            Icon(destination.icon, destination.title)
                        },
                        label = { Text(destination.title) }
                    )
                }
            }

            DestinationContent(
                destination = selectedDestination,
                catalogRepository = catalogRepository,
                onExplore = { onDestinationSelected(AppDestination.SEARCH) },
                selectedItem = navigationState.selectedItem,
                onItemSelected = {
                    navigationState = navigationState.openDetails(it)
                },
                onBack = onBackFromDetails,
                modifier = Modifier.weight(1f)
            )
        }
    } else {
        Scaffold(
            containerColor = LunexiaBackground,
            bottomBar = {
                if (navigationState.selectedItem == null) {
                    NavigationBar(containerColor = LunexiaBackground) {
                        AppDestination.entries.forEach { destination ->
                            NavigationBarItem(
                                selected = selectedDestination == destination,
                                onClick = { onDestinationSelected(destination) },
                                icon = {
                                    Icon(destination.icon, destination.title)
                                },
                                label = { Text(destination.title) }
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            DestinationContent(
                destination = selectedDestination,
                catalogRepository = catalogRepository,
                onExplore = { onDestinationSelected(AppDestination.SEARCH) },
                selectedItem = navigationState.selectedItem,
                onItemSelected = {
                    navigationState = navigationState.openDetails(it)
                },
                onBack = onBackFromDetails,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
        }
    }
}

@Composable
private fun DestinationContent(
    destination: AppDestination,
    catalogRepository: CatalogRepository,
    onExplore: () -> Unit,
    selectedItem: CatalogItem?,
    onItemSelected: (CatalogItem) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    if (selectedItem != null) {
        DetailsScreen(
            item = selectedItem,
            onBack = onBack,
            modifier = modifier
        )
        return
    }

    when (destination) {
        AppDestination.HOME -> HomeScreen(
            catalogRepository = catalogRepository,
            onExplore = onExplore,
            onItemSelected = onItemSelected,
            modifier = modifier
        )

        AppDestination.SEARCH -> SearchScreen(
            catalogRepository = catalogRepository,
            onItemSelected = onItemSelected,
            modifier = modifier
        )

        AppDestination.MY_LIST -> MyListScreen(modifier)

        AppDestination.PROFILE -> ProfileScreen(modifier)
    }
}

@Composable
private fun MyListScreen(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize()) {
        Text(
            text = "Minha lista",
            color = LunexiaText,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 24.dp)
        )

        com.luneta.app.ui.components.EmptyState(
            title = "Sua lista está vazia",
            message = "Os títulos salvos por você vão aparecer aqui.",
            icon = Icons.Filled.Favorite
        )
    }
}

@Composable
private fun ProfileScreen(modifier: Modifier = Modifier) {
    val auth = remember { FirebaseAuth.getInstance() }
    val user = auth.currentUser
    var showProfileManagement by rememberSaveable {
        mutableStateOf(false)
    }

    if (showProfileManagement) {
        Column(modifier = modifier.fillMaxSize()) {
            TextButton(
                onClick = { showProfileManagement = false },
                modifier = Modifier.padding(start = 12.dp, top = 8.dp)
            ) {
                Text("← Voltar")
            }

            ProfileManagementScreen(
                modifier = Modifier.weight(1f)
            )
        }
        return
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Meu perfil",
            color = LunexiaText,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Icon(
            imageVector = Icons.Filled.Person,
            contentDescription = "Avatar",
            tint = LunexiaPurple,
            modifier = Modifier.size(64.dp)
        )

        Text(
            text = user?.displayName ?: "Usuário LUNEXIA",
            color = LunexiaText,
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = user?.email ?: "E-mail não disponível",
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        HorizontalDivider()

        Text(
            text = "Conta conectada",
            color = LunexiaPurple,
            fontWeight = FontWeight.Medium
        )

        Button(
            onClick = { showProfileManagement = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Gerenciar perfis")
        }

        Button(
            onClick = { auth.signOut() },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.error
            )
        ) {
            Text("Sair da conta")
        }
    }
}
