package com.prajwal.siridhanyahub.ui.navigation

sealed class BottomNav(

    val route: String,
    val title: String

) {

    object Home : BottomNav(
        "home",
        "Home"
    )

    object Favorites : BottomNav(
        "favorites",
        "Favorites"
    )

    object Profile : BottomNav(
        "profile",
        "Profile"
    )

    object ProductDetail : BottomNav(
        "product_detail",
        "Product Detail"
    )
}