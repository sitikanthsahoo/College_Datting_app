package com.example.campusconnect.ui.feedback

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SendFeedbackScreen(navController: NavController) {
    var feedbackText by remember { mutableStateOf("") }
    val darkPurple = Color(0xFF1A001A)
    val accentPink = Color(0xFFE91E63)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Send Feedback", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = darkPurple)
            )
        },
        containerColor = darkPurple
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "We would love to hear your thoughts, suggestions, concerns, or problems with anything so we can improve!",
                color = Color.White,
                fontSize = 16.sp,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            OutlinedTextField(
                value = feedbackText,
                onValueChange = { newText -> feedbackText = newText },
                label = { Text("Describe your experience or suggestion...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    cursorColor = accentPink,
                    focusedBorderColor = accentPink,
                    unfocusedBorderColor = Color.Gray,
                    unfocusedLabelColor = Color.Gray,
                    focusedLabelColor = accentPink,
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { /* Handle feedback submission */ navController.popBackStack() },
                colors = ButtonDefaults.buttonColors(containerColor = accentPink),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Send Feedback", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}
