package com.raptorid.app.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.TravelExplore
import androidx.compose.ui.graphics.vector.ImageVector

sealed class RaptorDestination(val route: String, val label: String, val icon: ImageVector) {
    data object Identify : RaptorDestination("identify", "Identify", Icons.Filled.TravelExplore)
    data object FieldGuide : RaptorDestination("field_guide", "Field Guide", Icons.Filled.MenuBook)
    data object Compare : RaptorDestination("compare", "Compare", Icons.Filled.CompareArrows)

    companion object {
        val bottomBarDestinations = listOf(Identify, FieldGuide, Compare)
    }
}

const val ROUTE_RAPTOR_DETAIL = "raptor_detail/{raptorId}"

fun raptorDetailRoute(raptorId: String) = "raptor_detail/$raptorId"
