package com.example.campusconnect.ui.profile

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.aiusing_college_datting_app.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateProfileScreen(navController: NavController) {
    val darkPurple = Color(0xFF200521)
    val accentPink = Color(0xFFE81E63)
    var name by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("") }
    var aboutMe by remember { mutableStateOf("") }

    var profileImageUri by remember { mutableStateOf<Uri?>(null) }
    val profileImagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent())
    { uri: Uri? -> profileImageUri = uri }

    val additionalPhotosUris = remember { mutableStateListOf<Uri?>(null, null, null) }
    val additionalImagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        val firstEmptyIndex = additionalPhotosUris.indexOfFirst { it == null }
        if (firstEmptyIndex != -1) {
            additionalPhotosUris[firstEmptyIndex] = uri
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Create Your Profile", color = Color.White) },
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
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            // Profile Photo Section
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
                    .background(Color.DarkGray)
                    .clickable { profileImagePicker.launch("image/*") },
                contentAlignment = Alignment.Center
            ) {
                if (profileImageUri != null) {
                    Image(painter = rememberAsyncImagePainter(profileImageUri), contentDescription = "Profile Photo", modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                } else {
                    Icon(Icons.Default.Person, contentDescription = "Profile Placeholder", tint = Color.LightGray, modifier = Modifier.size(80.dp))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                additionalPhotosUris.forEachIndexed { index, uri ->
                    Box(
                        modifier = Modifier
                            .size(70.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color.DarkGray)
                            .clickable { additionalImagePicker.launch("image/*") },
                        contentAlignment = Alignment.Center
                    ) {
                        if (uri != null) {
                            Image(painter = rememberAsyncImagePainter(uri), contentDescription = "Additional Photo ${index + 1}", modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(24.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("Edit Profile", color = accentPink, textDecoration = TextDecoration.Underline)
                Text("Add Photos", color = Color.White, modifier = Modifier.clickable { additionalImagePicker.launch("image/*") })
                Text("Settings", color = Color.White, modifier = Modifier.clickable { navController.navigate("settings") })
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Input Fields
            ProfileTextField(label = "Name", value = name, onValueChange = { name = it })
            ProfileTextField(label = "Age", value = age, onValueChange = { age = it })
            ProfileTextField(label = "Location", value = location, onValueChange = { location = it })
            ProfileTextField(label = "Gender", value = gender, onValueChange = { gender = it })
            ProfileTextField(label = "About Me", value = aboutMe, onValueChange = { aboutMe = it }, singleLine = false, modifier = Modifier.height(120.dp))

            // Hobbies
            HobbiesDropdown()

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { navController.navigate("set_preferences") },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = accentPink),
                shape = RoundedCornerShape(50)
            ) {
                Text("Continue", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HobbiesDropdown() {
    val hobbies = listOf("Photography", "Reading", "Gaming", "Cooking", "Hiking", "Sports")
    var expanded by remember { mutableStateOf(false) }
    var selectedHobby by remember { mutableStateOf("Select your hobbies") }

    Text("Hobbies", color = Color.White, modifier = Modifier.fillMaxWidth().padding(top = 16.dp, bottom = 8.dp))
    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
        OutlinedTextField(
            value = selectedHobby,
            onValueChange = {},
            readOnly = true,
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier.fillMaxWidth().menuAnchor(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.Gray,
                unfocusedContainerColor = Color(0xFF2C1C2C),
                focusedContainerColor = Color(0xFF2C1C2C),
                 focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent
            ),
            shape = RoundedCornerShape(8.dp)
        )

        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            hobbies.forEach { hobby ->
                DropdownMenuItem(text = { Text(hobby) }, onClick = {
                    selectedHobby = hobby
                    expanded = false
                })
            }
        }
    }
}

@Composable
fun ProfileTextField(label: String, value: String, onValueChange: (String) -> Unit, singleLine: Boolean = true, modifier: Modifier = Modifier) {
    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Text(label, color = Color.White, modifier = Modifier.padding(bottom = 8.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = modifier.fillMaxWidth(),
            singleLine = singleLine,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                cursorColor = Color(0xFFE81E63),
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                unfocusedContainerColor = Color(0xFF2C1C2C),
                focusedContainerColor = Color(0xFF2C1C2C)
            ),
            shape = RoundedCornerShape(8.dp)
        )
    }
}
