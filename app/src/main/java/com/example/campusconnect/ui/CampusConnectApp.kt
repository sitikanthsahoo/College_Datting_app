package com.example.campusconnect.ui

import android.content.Intent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.example.aiusing_college_datting_app.MainActivity
import com.example.campusconnect.ui.onboarding.OnboardingNav
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

@Composable
fun CampusConnectApp() {
    MaterialTheme {
        Surface {
            val auth = Firebase.auth
            val context = LocalContext.current
            var isSignedIn by remember { mutableStateOf(auth.currentUser != null && auth.currentUser!!.isEmailVerified) }

            // --- DEV MODE --- Set to true to bypass login
            val forceSignIn = false

            DisposableEffect(auth) {
                val listener = FirebaseAuth.AuthStateListener { firebaseAuth ->
                    val user = firebaseAuth.currentUser
                    isSignedIn = user != null && user.isEmailVerified
                }
                auth.addAuthStateListener(listener)
                onDispose {
                    auth.removeAuthStateListener(listener)
                }
            }

            // Handle the verification link click
            LaunchedEffect(Unit) {
                val mainActivity = context as? MainActivity
                mainActivity?.intent?.let { handleDeepLink(it, auth) }
            }

            if (isSignedIn || forceSignIn) {
                MainContent()
            } else {
                OnboardingNav()
            }
        }
    }
}

private fun handleDeepLink(intent: Intent, auth: FirebaseAuth) {
    val link = intent.data.toString()
    if (auth.isSignInWithEmailLink(link)) {
        // You can get the email from the link if you need it
        // For example, to prompt the user for their password to complete the sign-in.
    }
}
