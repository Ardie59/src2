package com.raptorid.app.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.NavType
import com.raptorid.app.data.RaptorRepository
import com.raptorid.app.ui.screens.CompareScreen
import com.raptorid.app.ui.screens.FieldGuideScreen
import com.raptorid.app.ui.screens.IdentifyScreen
import com.raptorid.app.ui.screens.RaptorDetailScreen

@Composable
fun RaptorApp(navController: NavHostController = rememberNavController()) {
    Scaffold(
        bottomBar = { RaptorBottomBar(navController) },
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = RaptorDestination.Identify.route,
            modifier = Modifier.padding(padding),
        ) {
            composable(RaptorDestination.Identify.route) {
                IdentifyScreen(onOpenRaptor = { navController.navigate(raptorDetailRoute(it.id)) })
            }
            composable(RaptorDestination.FieldGuide.route) {
                FieldGuideScreen(onRaptorSelected = { navController.navigate(raptorDetailRoute(it.id)) })
            }
            composable(RaptorDestination.Compare.route) {
                CompareScreen()
            }
            composable(
                route = ROUTE_RAPTOR_DETAIL,
                arguments = listOf(navArgument("raptorId") { type = NavType.StringType }),
            ) { backStackEntry ->
                val raptorId = backStackEntry.arguments?.getString("raptorId")
                val raptor = raptorId?.let(RaptorRepository::byId)
                if (raptor != null) {
                    RaptorDetailScreen(
                        raptor = raptor,
                        onBack = { navController.popBackStack() },
                        onOpenSimilar = { navController.navigate(raptorDetailRoute(it.id)) },
                    )
                }
            }
        }
    }
}

@Composable
private fun RaptorBottomBar(navController: NavHostController) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    NavigationBar {
        RaptorDestination.bottomBarDestinations.forEach { destination ->
            NavigationBarItem(
                selected = currentRoute == destination.route,
                onClick = {
                    navController.navigate(destination.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = { Icon(destination.icon, contentDescription = destination.label) },
                label = { Text(destination.label) },
            )
        }
    }
}
