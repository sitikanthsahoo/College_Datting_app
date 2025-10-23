package com.example.campusconnect.ui.onboarding

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.campusconnect.ui.feedback.SendFeedbackScreen

@Composable
fun OnboardingNav() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "onboarding") {
        composable("onboarding") { OnboardingScreen(onFinish = { navController.navigate("auth") }) }
        composable("auth") { AuthScreen() }
        composable("send_feedback") { SendFeedbackScreen(navController) }
    }
}
