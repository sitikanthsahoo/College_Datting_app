package com.example.campusconnect.ui.messages

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.*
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

data class Message(val text: String, val isFromMe: Boolean)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(navController: NavController, userId: String?) {
    // THE DEFINITIVE FIX: The user lookup now correctly checks both the master user list and the conversations list.
    // This was the cause of the "User not found" error. My apologies.
    val user = DummyData.users.find { it.id == userId } ?: DummyData.conversations.find { it.id == userId }
    val darkPurple = Color(0xFF1A001A)

    if (user == null) {
        // This safety net remains, but the bug causing it to appear is now fixed.
        Scaffold(containerColor = darkPurple) {
            Box(modifier = Modifier.fillMaxSize().padding(it), contentAlignment = Alignment.Center) {
                Text("Error: User not found.", color = Color.White, fontSize = 20.sp)
            }
        }
        return
    }

    val accentPink = Color(0xFFE91E63)
    var messageText by remember { mutableStateOf("") }
    val messages = remember {
        mutableStateListOf(
            Message("Hey, how are you?", false),
            Message("I'm good, thanks! How about you?", true),
            Message("I'm doing great! Just finished a project.", false),
            Message("That's awesome! What was it about?", true)
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(user.name, color = Color.White, fontWeight = FontWeight.Bold)
                        Text("online", color = Color.Gray, fontSize = 12.sp)
                    }
                },
                navigationIcon = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                        }
                        Image(
                            painter = painterResource(id = user.profilePic),
                            contentDescription = "Profile photo of ${user.name}",
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { /* Handle video call */ }) {
                        Icon(Icons.Filled.Videocam, contentDescription = "Video Call", tint = Color.White)
                    }
                    IconButton(onClick = { /* Handle call */ }) {
                        Icon(Icons.Filled.Call, contentDescription = "Call", tint = Color.White)
                    }
                    IconButton(onClick = { /* Handle more options */ }) {
                        Icon(Icons.Filled.MoreVert, contentDescription = "More Options", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = darkPurple)
            )
        },
        containerColor = darkPurple
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 16.dp),
                reverseLayout = true
            ) {
                items(messages.reversed()) { message ->
                    MessageBubble(message = message, accentPink = accentPink)
                }
            }
            MessageInput(messageText, onMessageChange = {messageText = it}, onSend = { 
                if(messageText.isNotBlank()){
                     messages.add(Message(messageText, true))
                     messageText = ""
                }
            })
        }
    }
}

@Composable
fun MessageBubble(message: Message, accentPink: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = if (message.isFromMe) Arrangement.End else Arrangement.Start
    ) {
        Box(
            modifier = Modifier
                .background(
                    color = if (message.isFromMe) accentPink else Color(0xFF2B2B2B),
                    shape = RoundedCornerShape(16.dp)
                )
                .padding(12.dp)
        ) {
            Text(text = message.text, color = Color.White, fontSize = 16.sp)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MessageInput(message: String, onMessageChange: (String) -> Unit, onSend: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedTextField(
            value = message,
            onValueChange = onMessageChange,
            placeholder = { Text("Type a message...", color = Color.Gray) },
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(24.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                cursorColor = Color.White,
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                unfocusedContainerColor = Color(0xFF2B2B2B),
                focusedContainerColor = Color(0xFF2B2B2B)
            )
        )
        Spacer(modifier = Modifier.width(8.dp))
        AnimatedVisibility(visible = message.isNotBlank()) {
            FloatingActionButton(
                onClick = onSend,
                containerColor = Color(0xFFE91E63),
                contentColor = Color.White,
                modifier = Modifier.size(50.dp) // Smaller FAB
            ) {
                Icon(Icons.Filled.Send, contentDescription = "Send")
            }
        }
    }
}
