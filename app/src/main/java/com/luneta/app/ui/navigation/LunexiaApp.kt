package com.luneta.app.ui.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.luneta.app.data.EmptyCatalogRepository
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
    catalogRepository: CatalogRepository = EmptyCatalogRepository(),
) {
    var navigationState by rememberSaveable(stateSaver = AppNavigationState.Saver) {
        mutableStateOf(AppNavigationState())
    }
    val selectedDestination = navigationState.destination
    val onDestinationSelected: (AppDestination) -> Unit = {
        navigationState = navigationState.selectDestination(it)
    }
    val onBackFromDetails = { navigationState = navigationState.goBack() }

    BackHandler(enabled = navigationState.selectedItem != null, onBack = onBackFromDetails)

    if (isTelevision) {
        Row(modifier = Modifier.fillMaxSize()) {
            NavigationRail(
                containerColor = LunexiaBackground,
            ) {
                Text(
                    text = "L",
                    color = LunexiaPurple,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(vertical = 18.dp),
                )
                AppDestination.entries.forEach { destination ->
                    NavigationRailItem(
                        selected = selectedDestination == destination,
                        onClick = { onDestinationSelected(destination) },
                        icon = { androidx.compose.material3.Icon(destination.icon, destination.title) },
                        label = { Text(destination.title) },
                    )
                }
            }
            DestinationContent(
                destination = selectedDestination,
                catalogRepository = catalogRepository,
                onExplore = { onDestinationSelected(AppDestination.SEARCH) },
                selectedItem = navigationState.selectedItem,
                onItemSelected = { navigationState = navigationState.openDetails(it) },
                onBack = onBackFromDetails,
                modifier = Modifier.weight(1f),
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
                                icon = { androidx.compose.material3.Icon(destination.icon, destination.title) },
                                label = { Text(destination.title) },
                            )
                        }
                    }
                }
            },
        ) { innerPadding ->
            DestinationContent(
                destination = selectedDestination,
                catalogRepository = catalogRepository,
                onExplore = { onDestinationSelected(AppDestination.SEARCH) },
                selectedItem = navigationState.selectedItem,
                onItemSelected = { navigationState = navigationState.openDetails(it) },
                onBack = onBackFromDetails,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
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
        DetailsScreen(item = selectedItem, onBack = onBack, modifier = modifier)
        return
    }

    when (destination) {
        AppDestination.HOME -> HomeScreen(
            catalogRepository = catalogRepository,
            onExplore = onExplore,
            onItemSelected = onItemSelected,
            modifier = modifier,
        )

        AppDestination.SEARCH -> SearchScreen(modifier)
        AppDestination.MY_LIST -> MyListScreen(modifier)
        AppDestination.PROFILE -> ProfileScreen(modifier)
    }
}

@Composable
private fun SearchScreen(modifier: Modifier = Modifier) {
    var query by rememberSaveable { mutableStateOf("") }
    androidx.compose.foundation.layout.Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 24.dp),
    ) {
        Text(
            text = "Buscar",
            color = LunexiaText,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
        )
        androidx.compose.material3.OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp),
            label = { Text("Filmes, séries e animações") },
            singleLine = true,
        )
    }
}

@Composable
private fun MyListScreen(modifier: Modifier = Modifier) {
    androidx.compose.foundation.layout.Column(modifier = modifier.fillMaxSize()) {
        Text(
            text = "Minha lista",
            color = LunexiaText,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 24.dp),
        )
        com.luneta.app.ui.components.EmptyState(
            title = "Sua lista está vazia",
            message = "Os títulos salvos por você vão aparecer aqui.",
            icon = Icons.Filled.Favorite,
        )
    }
}

@Composable
private fun ProfileScreen(modifier: Modifier = Modifier) {
    androidx.compose.foundation.layout.Column(modifier = modifier.fillMaxSize()) {
        Text(
            text = "Perfil",
            color = LunexiaText,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 24.dp),
        )
        com.luneta.app.ui.components.EmptyState(
            title = "Entre na sua conta",
            message = "A autenticação será adicionada em uma etapa futura.",
            icon = Icons.Filled.Person,
        )
    }
}
