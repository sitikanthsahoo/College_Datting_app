package com.example.campusconnect.ui.onboarding

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.auth.ktx.actionCodeSettings
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

@Composable
fun AuthScreen() {
    var email by remember { mutableStateOf("") }
    var infoMessage by remember { mutableStateOf("") }
    var isLinkSent by remember { mutableStateOf(false) }
    val auth = Firebase.auth
    val context = LocalContext.current

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Campus Connect Login", fontSize = 24.sp, modifier = Modifier.padding(16.dp))
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("College Email") },
            modifier = Modifier.padding(8.dp),
            isError = infoMessage.isNotEmpty() && !isLinkSent
        )

        if (infoMessage.isNotEmpty()) {
            Text(
                infoMessage,
                color = if (isLinkSent) androidx.compose.material3.MaterialTheme.colorScheme.primary else androidx.compose.material3.MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }

        Button(
            onClick = {
                if (email.isNotBlank()) {
                    val actionCodeSettings = actionCodeSettings {
                        // This is the correct, working URL that does not use deprecated Dynamic Links.
                        url = "https://aiusingcollegedatting-app.firebaseapp.com/finishSignUp"
                        handleCodeInApp = true
                        setAndroidPackageName("com.example.aiusing_college_datting_app", true, null)
                    }

                    auth.sendSignInLinkToEmail(email, actionCodeSettings)
                        .addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                val sharedPref = context.getSharedPreferences("CampusConnectPrefs", Context.MODE_PRIVATE)
                                with(sharedPref.edit()) {
                                    putString("emailForSignIn", email)
                                    apply()
                                }
                                infoMessage = "Verification link sent. Please check your email."
                                isLinkSent = true
                            } else {
                                infoMessage = task.exception?.localizedMessage ?: "Failed to send verification."
                                isLinkSent = false
                            }
                        }
                } else {
                    infoMessage = "Please enter your email."
                    isLinkSent = false
                }
            },
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.padding(8.dp),
            enabled = !isLinkSent
        ) {
            Text(if (!isLinkSent) "Send Verification Link" else "Link Sent")
        }
    }
}
