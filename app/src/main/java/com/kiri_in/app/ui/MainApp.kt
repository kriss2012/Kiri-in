package com.kiri_in.app.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.hilt.navigation.compose.hiltViewModel
import com.kiri_in.feature.cart.ui.CartViewModel
import com.kiri_in.feature.catalog.ui.ProductListScreen
import com.kiri_in.feature.auth.ui.LoginScreen
import com.kiri_in.feature.splash.ui.SplashScreen
import com.kiri_in.feature.wishlist.ui.WishlistScreen
import com.kiri_in.feature.search.ui.SearchScreen
import com.kiri_in.feature.cart.ui.CartScreen
import com.kiri_in.feature.profile.ui.ProfileScreen
import com.kiri_in.feature.orders.ui.CheckoutScreen
import com.kiri_in.feature.orders.ui.OrderSuccessScreen
import com.kiri_in.feature.notifications.ui.NotificationScreen

sealed class Screen(val route: String, val title: String, val icon: androidx.compose.ui.graphics.vector.ImageVector? = null) {
    object Splash : Screen("splash", "Splash")
    object Login : Screen("login", "Login")
    object Home : Screen("home", "Home", Icons.Default.Home)
    object Search : Screen("search", "Search", Icons.Default.Search)
    object Wishlist : Screen("wishlist", "Wishlist", Icons.Default.Favorite)
    object Cart : Screen("cart", "Cart", Icons.Default.ShoppingCart)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)
    object Checkout : Screen("checkout", "Checkout")
    object OrderSuccess : Screen("order_success", "Success")
    object Notifications : Screen("notifications", "Notifications", Icons.Default.Notifications)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainApp(
    cartViewModel: CartViewModel = hiltViewModel()
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    
    val cartItems by cartViewModel.cartItems.collectAsState()
    val cartCount = cartItems.size

    val bottomNavItems = listOf(Screen.Home, Screen.Search, Screen.Wishlist, Screen.Cart, Screen.Profile)

    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
            if (currentRoute in bottomNavItems.map { it.route }) {
                NavigationBar {
                    bottomNavItems.forEach { screen ->
                        NavigationBarItem(
                            icon = { 
                                BadgedBox(
                                    badge = {
                                        if (screen == Screen.Cart && cartCount > 0) {
                                            Badge { Text(cartCount.toString()) }
                                        }
                                    }
                                ) {
                                    Icon(
                                        imageVector = screen.icon!!, 
                                        contentDescription = "Navigate to ${screen.title}"
                                    )
                                }
                            },
                            label = { Text(screen.title) },
                            selected = currentRoute == screen.route,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(Screen.Home.route) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(Screen.Splash.route) {
                SplashScreen(onTimeout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                })
            }
            composable(Screen.Login.route) {
                LoginScreen(
                    onLoginSuccess = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    },
                    onSignupClick = { /* Navigate to Signup */ }
                )
            }
            composable(Screen.Home.route) {
                ProductListScreen(
                    onProductClick = { /* Navigate to Details */ },
                    onNotificationClick = { navController.navigate(Screen.Notifications.route) }
                )
            }
            composable(Screen.Search.route) {
                SearchScreen(onProductClick = { /* Navigate to Details */ })
            }
            composable(Screen.Wishlist.route) {
                WishlistScreen(onProductClick = { /* Navigate to Details */ })
            }
            composable(Screen.Cart.route) {
                CartScreen(onCheckoutClick = { 
                    navController.navigate(Screen.Checkout.route)
                })
            }
            composable(Screen.Checkout.route) {
                CheckoutScreen(onOrderSuccess = {
                    navController.navigate(Screen.OrderSuccess.route) {
                        popUpTo(Screen.Home.route)
                    }
                })
            }
            composable(Screen.OrderSuccess.route) {
                OrderSuccessScreen(onContinueShopping = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                })
            }
            composable(Screen.Profile.route) {
                ProfileScreen(onLogoutClick = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                })
            }
            composable(Screen.Notifications.route) {
                NotificationScreen()
            }
        }
    }
}
