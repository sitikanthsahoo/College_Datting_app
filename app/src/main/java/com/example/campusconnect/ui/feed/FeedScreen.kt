package com.example.campusconnect.ui.feed

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.launch

@Composable
fun FeedScreen() {
    val db = Firebase.firestore
    var profiles by remember { mutableStateOf(listOf<Map<String, Any>>()) }
    var filterCollege by remember { mutableStateOf("") }
    var filterGender by remember { mutableStateOf("") }
    var filterAge by remember { mutableStateOf("") }
    var filterBranch by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    fun loadProfiles() {
        scope.launch {
            var query: Query = db.collection("profiles")
            if (filterCollege.isNotBlank()) query = query.whereEqualTo("college", filterCollege)
            if (filterGender.isNotBlank()) query = query.whereEqualTo("gender", filterGender)
            if (filterAge.isNotBlank()) query = query.whereEqualTo("age", filterAge)
            if (filterBranch.isNotBlank()) query = query.whereEqualTo("course", filterBranch)
            val result = query.get().await()
            profiles = result.documents.mapNotNull { it.data }
        }
    }

    LaunchedEffect(filterCollege, filterGender, filterAge, filterBranch) {
        loadProfiles()
    }

    Column(modifier = Modifier.fillMaxSize().padding(8.dp)) {
        Text("Discover Students", modifier = Modifier.padding(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(value = filterCollege, onValueChange = { filterCollege = it }, label = { Text("College") }, modifier = Modifier.weight(1f).padding(4.dp))
            OutlinedTextField(value = filterGender, onValueChange = { filterGender = it }, label = { Text("Gender") }, modifier = Modifier.weight(1f).padding(4.dp))
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(value = filterAge, onValueChange = { filterAge = it }, label = { Text("Age") }, modifier = Modifier.weight(1f).padding(4.dp))
            OutlinedTextField(value = filterBranch, onValueChange = { filterBranch = it }, label = { Text("Branch") }, modifier = Modifier.weight(1f).padding(4.dp))
        }
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(profiles) { profile ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(),
                    modifier = Modifier.fillMaxWidth().padding(8.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if ((profile["photos"] as? List<*>)?.isNotEmpty() == true) {
                            val photoUrl = (profile["photos"] as List<*>)[0] as? String ?: ""
                            Image(
                                painter = rememberAsyncImagePainter(photoUrl),
                                contentDescription = null,
                                modifier = Modifier.size(64.dp).padding(8.dp)
                            )
                        }
                        Column(modifier = Modifier.padding(8.dp)) {
                            Text(profile["name"] as? String ?: "")
                            Text(profile["college"] as? String ?: "")
                            Text(profile["bio"] as? String ?: "")
                        }
                    }
                }
            }
        }
    }
}
