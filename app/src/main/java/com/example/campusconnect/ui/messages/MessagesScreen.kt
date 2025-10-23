package com.example.campusconnect.ui.messages

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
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

@Composable
fun MessagesScreen(navController: NavController, searchQuery: String) {
    val darkPurple = Color(0xFF1A001A)
    val statuses = DummyData.users
    val allChats = DummyData.conversations

    // Filter chats based on the search query
    val filteredChats = if (searchQuery.isEmpty()) {
        allChats
    } else {
        allChats.filter { it.name.contains(searchQuery, ignoreCase = true) }
    }

    Box(modifier = Modifier.fillMaxSize().background(darkPurple)) {
        LazyColumn {
            item { StatusSection(statuses) }
            item { FilterChips() }
            item { SectionHeader("Chats") }
            items(filteredChats) {
                ChatListItem(user = it, onClick = { navController.navigate("chat/${it.id}") })
            }
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(title, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(16.dp))
}

@Composable
fun StatusSection(statuses: List<User>) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        SectionHeader("Status")
        LazyRow(contentPadding = PaddingValues(horizontal = 16.dp)) {
            item { // Add status button
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(end = 16.dp)) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.1f))
                            .clickable { /* TODO: Handle add status */ },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Add Status", tint = Color.White, modifier = Modifier.size(32.dp))
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Add", color = Color.White, fontSize = 14.sp)
                }
            }
            items(statuses) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(end = 16.dp)) {
                    Image(
                        painter = painterResource(id = it.profilePic),
                        contentDescription = "Status by ${it.name}",
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .background(Color.Gray),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(it.name, color = Color.White, fontSize = 14.sp)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterChips() {
    val filters = listOf("All", "Unread", "Groups", "Pinned", "Calls")
    var selectedFilter by remember { mutableStateOf("All") }

    LazyRow(contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp)) {
        items(filters) {
            FilterChip(
                selected = it == selectedFilter,
                onClick = { selectedFilter = it },
                label = { Text(it) },
                modifier = Modifier.padding(end = 8.dp),
                colors = FilterChipDefaults.filterChipColors(
                    containerColor = Color.White.copy(alpha = 0.1f),
                    labelColor = Color.White,
                    selectedContainerColor = Color(0xFFE91E63),
                    selectedLabelColor = Color.White
                ),
                border = BorderStroke(width = 0.dp, color = Color.Transparent)
            )
        }
    }
}


@Composable
fun ChatListItem(user: User, onClick: () -> Unit) {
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
                .padding(horizontal = 10.dp)
        ) {
            Text(user.name, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text("Hey, how are you?", color = Color.Gray, maxLines = 1, fontSize = 16.sp) // Placeholder
        }
        Column(horizontalAlignment = Alignment.End) {
            Text("11:42 AM", color = Color.Gray, fontSize = 14.sp) // Placeholder
            // Key the remember block to the user's ID for a consistent "random" value
            val unreadCount = remember(user.id) { (0..3).random() }
            if (unreadCount > 0) {
                Spacer(modifier = Modifier.height(4.dp))
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFE91E63)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(unreadCount.toString(), color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}