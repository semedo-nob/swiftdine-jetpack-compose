package com.example.swiftdine.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.swiftdine.ui.auth.*
import com.example.swiftdine.ui.cart.CartScreen
import com.example.swiftdine.ui.home.HomeScreen
import com.example.swiftdine.ui.item.ItemDetailsScreen
import com.example.swiftdine.ui.menu.MenuScreen
import com.example.swiftdine.ui.order.OrdersScreen
import com.example.swiftdine.ui.order.PlaceOrderScreen
import com.example.swiftdine.ui.profile.ProfileScreen

@Composable
fun SwiftDineNavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            SplashScreen(
                onTimeout = { navController.navigate("onboarding1") { popUpTo("splash") { inclusive = true } } }
            )
        }
        composable("onboarding1") {
            OnboardingScreen1(
                onSkip = { navController.navigate("login") { popUpTo("onboarding1") { inclusive = true } } },
                onNext = { navController.navigate("onboarding2") }
            )
        }
        composable("onboarding2") {
            OnboardingScreen2(
                onBack = { navController.popBackStack() },
                onNext = { navController.navigate("onboarding3") }
            )
        }
        composable("onboarding3") {
            OnboardingScreen3(
                onBack = { navController.popBackStack() },
                onSignUp = { navController.navigate("signup") { popUpTo("onboarding1") { inclusive = true } } },
                onLogin = { navController.navigate("login") { popUpTo("onboarding1") { inclusive = true } } },
                onGuest = { navController.navigate("home") { popUpTo("onboarding1") { inclusive = true } } }
            )
        }
        composable("login") {
            LoginScreen(
                onLoginSuccess = { navController.navigate("home") { popUpTo("login") { inclusive = true } } },
                onForgotPassword = { navController.navigate("forgot_password") },
                onSignUp = { navController.navigate("signup") }
            )
        }
        composable("signup") {
            SignUpScreen(
                onSignUpSuccess = { navController.navigate("email_verification") },
                onBack = { navController.popBackStack() }
            )
        }
        composable("email_verification") {
            EmailVerificationScreen(
                onVerifySuccess = { navController.navigate("home") { popUpTo("email_verification") { inclusive = true } } },
                onResend = { /* Resend logic */ },
                onBackToLogin = { navController.navigate("login") }
            )
        }
        composable("forgot_password") {
            ForgotPasswordScreen(
                onSendResetLink = { navController.navigate("login") },
                onBack = { navController.popBackStack() }
            )
        }
        composable("new_password") {
            NewPasswordScreen(
                onSetPassword = { navController.navigate("password_reset_confirmation") },
                onBack = { navController.popBackStack() }
            )
        }
        composable("password_reset_confirmation") {
            PasswordResetConfirmationScreen(
                onContinue = { navController.navigate("login") { popUpTo("password_reset_confirmation") { inclusive = true } } }
            )
        }
        composable("home") {
            HomeScreen(
                onRestaurantClick = { restaurantId ->
                    navController.navigate("menu/$restaurantId")
                }
            )
        }
        composable("menu/{restaurantId}") { backStackEntry ->
            MenuScreen(
                restaurantId = backStackEntry.arguments?.getString("restaurantId") ?: "",
                onItemClick = { itemId ->
                    navController.navigate("item_details/$itemId")
                },
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("item_details/{itemId}") { backStackEntry ->
            ItemDetailsScreen(
                itemId = backStackEntry.arguments?.getString("itemId") ?: "",
                onAddToCart = { navController.navigate("cart") },
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("cart") {
            CartScreen(
                onCheckout = { navController.navigate("place_order") },
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("place_order") {
            PlaceOrderScreen(
                onPlaceOrder = { navController.navigate("orders") },
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("orders") {
            OrdersScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("profile") {
            ProfileScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}

@Composable
fun OnboardingScreen2(onBack: () -> Boolean, onNext: () -> Unit) {
    TODO("Not yet implemented")
}

@Composable
fun NewPasswordScreen(onSetPassword: () -> Unit, onBack: () -> Boolean) {
    TODO("Not yet implemented")
}