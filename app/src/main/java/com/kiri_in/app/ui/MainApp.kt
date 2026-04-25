package com.kiri_in.app.ui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.graphicsLayer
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
import androidx.compose.foundation.clickable
import androidx.navigation.compose.*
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

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF000000),
                        Color(0xFF0F172A),
                        Color(0xFF1E293B)
                    )
                )
            )
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
            if (currentRoute in bottomNavItems.map { it.route }) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(72.dp)
                            .clip(RoundedCornerShape(24.dp))
                            .background(
                                Brush.verticalGradient(
                                    listOf(
                                        Color.White.copy(alpha = 0.15f),
                                        Color.White.copy(alpha = 0.05f)
                                    )
                                )
                            )
                            .border(
                                width = 1.dp,
                                brush = Brush.verticalGradient(
                                    listOf(
                                        Color.White.copy(alpha = 0.3f),
                                        Color.White.copy(alpha = 0.1f)
                                    )
                                ),
                                shape = RoundedCornerShape(24.dp)
                            )
                            .padding(horizontal = 8.dp),
                        horizontalArrangement = Arrangement.SpaceAround,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        bottomNavItems.forEach { screen ->
                            val selected = currentRoute == screen.route
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier
                                    .clip(RoundedCornerShape(16.dp))
                                    .clickable {
                                        navController.navigate(screen.route) {
                                            popUpTo(Screen.Home.route) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    }
                                    .padding(8.dp)
                            ) {
                                BadgedBox(
                                    badge = {
                                        if (screen == Screen.Cart && cartCount > 0) {
                                            Badge(
                                                containerColor = MaterialTheme.colorScheme.primary,
                                                contentColor = Color.White
                                            ) { 
                                                Text(
                                                    cartCount.toString(),
                                                    style = MaterialTheme.typography.labelSmall
                                                ) 
                                            }
                                        }
                                    }
                                ) {
                                    Icon(
                                        imageVector = screen.icon!!,
                                        contentDescription = screen.title,
                                        tint = if (selected) Color.White else Color.White.copy(alpha = 0.5f),
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                                if (selected) {
                                    Box(
                                        modifier = Modifier
                                            .padding(top = 4.dp)
                                            .size(4.dp)
                                            .clip(RoundedCornerShape(2.dp))
                                            .background(Color.White)
                                    )
                                }
                            }
                        }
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
}
