package com.example.campusconnect.ui.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun OnboardingScreen(onFinish: () -> Unit) {
    val slides = listOf(
        "Campus Connect: Meet, Match, and Make Friends!",
        "Verified College Students Only: Safe & Fun!",
        "Swipe, Chat, Discover Events & Confessions!"
    )
    var currentSlide by remember { mutableStateOf(0) }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE3F2FD)),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = slides[currentSlide],
                fontSize = 24.sp,
                color = Color(0xFF1976D2),
                modifier = Modifier.padding(32.dp)
            )
            Spacer(Modifier.height(32.dp))
            Button(
                onClick = {
                    if (currentSlide < slides.size - 1) currentSlide++ else onFinish()
                },
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(if (currentSlide < slides.size - 1) "Next" else "Get Started")
            }
        }
    }
}

