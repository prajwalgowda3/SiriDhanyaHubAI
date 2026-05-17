package com.prajwal.siridhanyahub.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.prajwal.siridhanyahub.data.model.ProductData
import com.prajwal.siridhanyahub.firebase.FirebaseAuthManager
import com.prajwal.siridhanyahub.ui.components.BottomBar
import com.prajwal.siridhanyahub.ui.screens.auth.LoginScreen
import com.prajwal.siridhanyahub.ui.screens.auth.RegisterScreen
import com.prajwal.siridhanyahub.ui.screens.home.AiAssistantScreen
import com.prajwal.siridhanyahub.ui.screens.home.CartScreen
import com.prajwal.siridhanyahub.ui.screens.home.CheckoutScreen
import com.prajwal.siridhanyahub.ui.screens.home.HomeScreen
import com.prajwal.siridhanyahub.ui.screens.home.OrderSuccessScreen
import com.prajwal.siridhanyahub.ui.screens.home.ProductDetailScreen
import com.prajwal.siridhanyahub.ui.screens.profile.FavoritesScreen
import com.prajwal.siridhanyahub.ui.screens.profile.ProfileScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val startDestination =
        if (FirebaseAuthManager.isUserLoggedIn()) {
            BottomNav.Home.route
        } else {
            "login"
        }

    Scaffold(
        bottomBar = {
            BottomBar(navController)
        }
    ) { paddingValues ->

        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier.padding(paddingValues)
        ) {

            // LOGIN
            composable("login") {

                LoginScreen(
                    navController = navController
                )
            }

            // REGISTER
            composable("register") {

                RegisterScreen(
                    navController = navController
                )
            }

            // HOME
            composable(
                route = BottomNav.Home.route
            ) {

                HomeScreen(
                    navController = navController,
                    onProductClick = { product ->

                        navController.navigate(
                            "product_detail/${product.id}"
                        )
                    },

                    onAiAssistantClick = {

                        navController.navigate(
                            "ai_assistant"
                        )
                    }
                )
            }

            // FAVORITES
            composable(
                route = BottomNav.Favorites.route
            ) {

                FavoritesScreen()
            }

            // PROFILE
            composable(
                route = BottomNav.Profile.route
            ) {

                ProfileScreen(
                    navController = navController
                )
            }

            // PRODUCT DETAIL
            composable(
                route = "product_detail/{productId}",

                arguments = listOf(
                    navArgument("productId") {
                        type = NavType.IntType
                    }
                )
            ) { backStackEntry ->

                val productId =
                    backStackEntry.arguments?.getInt("productId")

                val product =
                    ProductData.products.find {
                        it.id == productId
                    }

                product?.let {

                    ProductDetailScreen(

                        product = product,

                        onCartClick = {

                            navController.navigate("cart")
                        }
                    )
                }
            }

            // CART
            composable("cart") {

                CartScreen(

                    onCheckout = {

                        navController.navigate(
                            "checkout"
                        )
                    }
                )
            }

            // CHECKOUT
            composable("checkout") {

                CheckoutScreen(

                    onPlaceOrder = {

                        navController.navigate(
                            "order_success"
                        )
                    }
                )
            }

            // SUCCESS
            composable("order_success") {

                OrderSuccessScreen(

                    onContinueShopping = {

                        navController.navigate(
                            BottomNav.Home.route
                        ) {

                            popUpTo(0)
                        }
                    }
                )
            }

            // AI ASSISTANT
            composable("ai_assistant") {

                AiAssistantScreen()
            }
        }
    }
}
