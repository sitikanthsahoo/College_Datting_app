package com.example.campusconnect.ui.chat

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

@Composable
fun ChatScreen(matchUid: String) {
    val auth = Firebase.auth
    val db = Firebase.firestore
    val user = auth.currentUser
    var messages by remember { mutableStateOf(listOf<Map<String, Any>>()) }
    var message by remember { mutableStateOf("") }

    LaunchedEffect(matchUid) {
        if (user != null) {
            db.collection("chats")
                .document(chatId(user.uid, matchUid))
                .collection("messages")
                .orderBy("timestamp")
                .addSnapshotListener { snapshot, _ ->
                    if (snapshot != null) {
                        messages = snapshot.documents.mapNotNull { it.data }
                    }
                }
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Chat with your match", modifier = Modifier.padding(8.dp))
        Column(modifier = Modifier.weight(1f)) {
            messages.forEach { msg ->
                Text("${msg["sender"]}: ${msg["text"]}", modifier = Modifier.padding(4.dp))
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            BasicTextField(
                value = message,
                onValueChange = { message = it },
                modifier = Modifier.weight(1f).padding(8.dp)
            )
            Button(onClick = {
                if (user != null && message.isNotBlank()) {
                    db.collection("chats")
                        .document(chatId(user.uid, matchUid))
                        .collection("messages")
                        .add(mapOf(
                            "sender" to user.uid,
                            "text" to message,
                            "timestamp" to System.currentTimeMillis()
                        ))
                    message = ""
                }
            }) {
                Text("Send")
            }
        }
    }
}

private fun chatId(uid1: String, uid2: String): String = listOf(uid1, uid2).sorted().joinToString("_")
