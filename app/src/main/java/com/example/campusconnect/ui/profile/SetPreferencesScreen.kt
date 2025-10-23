package com.example.campusconnect.ui.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SetPreferencesScreen(navController: NavController) {
    val darkPurple = Color(0xFF200521)
    val accentPink = Color(0xFFE81E63)
    var distance by remember { mutableStateOf(15f) }
    var selectedGender by remember { mutableStateOf("Male") }
    val relationshipTypes = listOf("Friendship", "Dating", "Casual", "Starting a family", "Don't know")
    var selectedRelationship by remember { mutableStateOf("Dating") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Set up your preferences", color = Color.White) },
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
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            // Location
            Text("Locations", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = "Camden, London",
                onValueChange = {},
                leadingIcon = { Icon(Icons.Default.LocationOn, contentDescription = "Location", tint = Color.White) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                     focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color.Transparent,
                    unfocusedContainerColor = Color(0xFF2C1C2C),
                    focusedContainerColor = Color(0xFF2C1C2C)
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Gender
            Text("Gender", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                GenderButton(text = "Male", isSelected = selectedGender == "Male") { selectedGender = "Male" }
                GenderButton(text = "Female", isSelected = selectedGender == "Female") { selectedGender = "Female" }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Distance
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text("Distance", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp, modifier = Modifier.weight(1f))
                Text("${distance.toInt()} km", color = Color.White, fontWeight = FontWeight.Bold)
            }
            Slider(
                value = distance,
                onValueChange = { distance = it },
                valueRange = 0f..100f,
                colors = SliderDefaults.colors(thumbColor = accentPink, activeTrackColor = accentPink)
            )
            Row(modifier = Modifier.fillMaxWidth()) {
                Text("0 km", color = Color.Gray, modifier = Modifier.weight(1f))
                Text("100 km", color = Color.Gray)
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Relationship Type
            Text("What are you looking for?", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(16.dp))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                relationshipTypes.forEach {
                    RelationshipChip(text = it, isSelected = selectedRelationship == it) { selectedRelationship = it }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = { /* Handle preferences submission */ navController.navigate("home") },
                modifier = Modifier.fillMaxWidth().height(50.dp).padding(bottom = 16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = accentPink),
                shape = RoundedCornerShape(50)
            ) {
                Text("Continue", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }
        }
    }
}

@Composable
fun GenderButton(text: String, isSelected: Boolean, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isSelected) Color(0xFFE81E63) else Color(0xFF2C1C2C),
            contentColor = if (isSelected) Color.White else Color(0xFFE81E63)
        ),
        modifier = Modifier.border(1.dp, if(isSelected) Color.Transparent else Color(0xFFE81E63), RoundedCornerShape(50))
    ) {
        Text(text)
    }
}

@Composable
fun RelationshipChip(text: String, isSelected: Boolean, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isSelected) Color(0xFFE81E63) else Color(0xFF2C1C2C),
            contentColor = if (isSelected) Color.White else Color(0xFFE81E63)
        ),
        modifier = Modifier.border(1.dp, if(isSelected) Color.Transparent else Color(0xFFE81E63), RoundedCornerShape(50))

    ) {
        Text(text)
    }
}
