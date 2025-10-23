package com.example.campusconnect.ui.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubscriptionScreen(navController: NavController) {
    val darkPurple = Color(0xFF1A001A)
    val accentPink = Color(0xFFE91E63)
    var selectedPlan by remember { mutableStateOf("Monthly") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Go Premium", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = darkPurple)
            )
        },
        containerColor = darkPurple
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                Icons.Default.Star,
                contentDescription = "Premium",
                tint = accentPink,
                modifier = Modifier.size(80.dp).padding(bottom = 16.dp)
            )
            Text(
                "Unlock Exclusive Features",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                "Upgrade to a premium plan to enjoy unlimited likes, super likes, and more!",
                textAlign = TextAlign.Center,
                color = Color.Gray,
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            SubscriptionPlan("Weekly", "$4.99/week", selectedPlan == "Weekly") { selectedPlan = "Weekly" }
            SubscriptionPlan("Monthly", "$14.99/month", selectedPlan == "Monthly") { selectedPlan = "Monthly" }
            SubscriptionPlan("Yearly", "$59.99/year", selectedPlan == "Yearly") { selectedPlan = "Yearly" }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = { /* Handle subscription action */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = accentPink)
            ) {
                Text("Continue", fontSize = 18.sp)
            }
        }
    }
}

@Composable
fun SubscriptionPlan(planName: String, price: String, isSelected: Boolean, onClick: () -> Unit) {
    val accentPink = Color(0xFFE91E63)
    val backgroundColor = if (isSelected) accentPink.copy(alpha = 0.2f) else Color.White.copy(alpha = 0.1f)
    val borderColor = if (isSelected) accentPink else Color.Transparent

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(backgroundColor)
            .border(2.dp, borderColor, RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(planName, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(price, color = Color.Gray, fontSize = 16.sp)
            }
            if (isSelected) {
                Icon(Icons.Default.CheckCircle, contentDescription = "Selected", tint = Color.White)
            }
        }
    }
}
