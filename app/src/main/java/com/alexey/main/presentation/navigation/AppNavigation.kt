package com.alexey.main.presentation.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.alexey.main.presentation.details.VacancyDetailsScreen
import com.alexey.main.presentation.favorites.FavoritesScreen
import com.alexey.main.presentation.filters.FiltersScreen
import com.alexey.main.feature.profile.presentation.EditProfileScreen
import com.alexey.main.feature.profile.presentation.ProfileScreen
import com.alexey.main.presentation.vacancies.VacanciesScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route

    val openTab: (String) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo("vacancies")
            launchSingleTop = true
        }
    }

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = currentRoute == "vacancies",
                    onClick = { openTab("vacancies") },
                    icon = { Icon(Icons.Filled.Home, contentDescription = null) },
                    label = { Text("Вакансии") },
                )
                NavigationBarItem(
                    selected = currentRoute == "favorites",
                    onClick = { openTab("favorites") },
                    icon = { Icon(Icons.Filled.Favorite, contentDescription = null) },
                    label = { Text("Избранное") },
                )
                NavigationBarItem(
                    selected = currentRoute == "profile",
                    onClick = { openTab("profile") },
                    icon = { Icon(Icons.Filled.Person, contentDescription = null) },
                    label = { Text("Профиль") },
                )
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = "vacancies",
            modifier = Modifier.padding(padding),
        ) {
            composable("vacancies") {
                VacanciesScreen(
                    onVacancyClick = { id -> navController.navigate("details/$id") },
                    onFiltersClick = { navController.navigate("filters") },
                )
            }
            composable("details/{id}") {
                VacancyDetailsScreen()
            }
            composable("filters") {
                FiltersScreen(onDone = { navController.popBackStack() })
            }
            composable("favorites") {
                FavoritesScreen()
            }
            composable("profile") {
                ProfileScreen(onEditClick = { navController.navigate("profile_edit") })
            }
            composable("profile_edit") {
                EditProfileScreen(onDone = { navController.popBackStack() })
            }
        }
    }
}
