package com.prajwal.siridhanyahub.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.prajwal.siridhanyahub.ui.navigation.BottomNav
import com.prajwal.siridhanyahub.ui.theme.CreamBackground
import com.prajwal.siridhanyahub.ui.theme.MilletGreen
import com.prajwal.siridhanyahub.ui.theme.PrimaryText

@Composable
fun BottomBar(
    navController: NavHostController
) {

    val items = listOf(

        BottomNav.Home,
        BottomNav.Favorites,
        BottomNav.Profile
    )

    NavigationBar(

        containerColor = CreamBackground

    ) {

        val navBackStackEntry =
            navController.currentBackStackEntryAsState()

        val currentRoute =
            navBackStackEntry.value?.destination?.route

        items.forEach { item ->

            val icon = when (item.route) {

                "home" -> Icons.Outlined.Home

                "favorites" ->
                    Icons.Outlined.FavoriteBorder

                else ->
                    Icons.Outlined.Person
            }

            NavigationBarItem(

                selected = currentRoute == item.route,

                onClick = {

                    navController.navigate(item.route) {

                        popUpTo(
                            navController.graph.startDestinationId
                        )

                        launchSingleTop = true
                    }
                },

                icon = {

                    Icon(
                        imageVector = icon,
                        contentDescription = item.title
                    )
                },

                label = {

                    Text(text = item.title)
                },

                colors = NavigationBarItemDefaults.colors(

                    selectedIconColor = MilletGreen,

                    selectedTextColor = MilletGreen,

                    indicatorColor =
                        MilletGreen.copy(alpha = 0.12f),

                    unselectedIconColor =
                        PrimaryText.copy(alpha = 0.7f),

                    unselectedTextColor =
                        PrimaryText.copy(alpha = 0.7f)
                )
            )
        }
    }
}