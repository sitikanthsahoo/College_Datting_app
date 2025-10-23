package com.example.campusconnect.ui.messages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.campusconnect.data.DummyData
import com.example.campusconnect.data.User

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewChatScreen(navController: NavController) {
    val users = DummyData.users
    val darkPurple = Color(0xFF1A001A)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("New Chat", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = darkPurple)
            )
        },
        containerColor = darkPurple
    ) {
        LazyColumn(modifier = Modifier.padding(it)) {
            items(users) {
                UserListItem(user = it, onClick = {
                    navController.navigate("chat/${it.id}") {
                        // Pop up to the main messages screen to avoid a long back stack
                        popUpTo("messages")
                    }
                })
            }
        }
    }
}

@Composable
fun UserListItem(user: User, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = user.profilePic),
            contentDescription = "Profile photo of ${user.name}",
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp)
        ) {
            Text(user.name, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(user.course, color = Color.Gray, maxLines = 1, fontSize = 16.sp)
        }
    }
}
